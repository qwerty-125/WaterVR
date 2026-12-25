package com.limelight.utils;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.graphics.SurfaceTexture;
import android.opengl.GLES20;
import android.opengl.GLES30;
import android.opengl.GLSurfaceView;
import android.util.Log;
import android.view.Surface;
import com.limelight.LimeLog;
import com.limelight.preferences.PreferenceConfiguration;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.util.Arrays;
import java.util.Collections;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;
import org.opencv.android.OpenCVLoader;
import org.opencv.core.Core;
import org.opencv.core.CvType;
import org.opencv.core.Mat;
import org.opencv.core.MatOfFloat;
import org.opencv.core.MatOfInt;
import org.opencv.core.Scalar;
import org.opencv.imgproc.Imgproc;
import org.tensorflow.lite.Delegate;
import org.tensorflow.lite.Interpreter;
import org.tensorflow.lite.gpu.GpuDelegate;
import org.tensorflow.lite.nnapi.NnApiDelegate;

/* JADX INFO: loaded from: classes6.dex */
public class Stereo3DRenderer implements GLSurfaceView.Renderer, SurfaceTexture.OnFrameAvailableListener {
    private static final int GL_TEXTURE_EXTERNAL_OES = 36197;
    private int bilateralBlurProgram;
    private final Context context;
    private ByteBuffer currentlyRenderingMap;
    private int depthMapTextureId;
    private int dibr3dProgram;
    private ExecutorService executorService;
    private int fboHandle;
    private int fboTextureId;
    private BlockingQueue<InferenceResult> filledOutputBuffers;
    private int filterFboHandle;
    private int filteredDepthMapTextureId;
    private BlockingQueue<ByteBuffer> freeInputBuffers;
    private BlockingQueue<ByteBuffer> freeOutputBuffers;
    private BlockingQueue<ByteBuffer> freeSmoothedBuffers;
    private final GLSurfaceView glSurfaceView;
    private GpuDelegate gpuDelegate;
    private int intermediateFboHandle;
    private int intermediateTextureId;
    private NnApiDelegate nnApiDelegate;
    private final OnSurfaceReadyListener onSurfaceReadyListener;
    private PreferenceConfiguration prefConfig;
    private ByteBuffer previousFrameForComparison;
    private ByteBuffer previousPixelBuffer;
    private int simple3dProgram;
    private final FloatBuffer textureVertexBuffer;
    private Interpreter tflite;
    private ByteBuffer tfliteInputBuffer;
    private Surface videoSurface;
    private SurfaceTexture videoSurfaceTexture;
    private int videoTextureId;
    private static final float[] QUAD_VERTICES = {-1.0f, -1.0f, 1.0f, -1.0f, -1.0f, 1.0f, 1.0f, 1.0f};
    private static final float[] TEXTURE_VERTICES = {0.0f, 1.0f, 1.0f, 1.0f, 0.0f, 0.0f, 1.0f, 0.0f};
    public static boolean isMovieMode = true;
    public static volatile float fps = 0.0f;
    public static volatile float threeDFps = 0.0f;
    public static volatile float drawDelay = 0.0f;
    public static Boolean isDebugMode = false;
    public static Boolean isActive = false;
    public static String renderer = "CPU";
    private static float calcFps = 0.0f;
    private static int depthMapResultCount = 0;
    private static float calcThreeDFps = 0.0f;
    private final String AI_MODEL = "midas-midas-v2-w8a8.tflite";
    private final int modelInputHeight = 256;
    private final int modelInputWidth = 256;
    private final int NUM_BUFFERS = 6;
    private final int NUM_INPUT_BUFFERS = 10;
    private final int NUM_SMOOTHED_BUFFERS = 3;
    private final int[] pboHandles = new int[2];
    private int pboIndex = 0;
    private int PBO_SIZE = 262144;
    private final Object frameLock = new Object();
    private final AtomicBoolean frameAvailable = new AtomicBoolean(false);
    private final AtomicBoolean gpuDelegateFailed = new AtomicBoolean(false);
    private final AtomicBoolean isAiResultHandlingRunning = new AtomicBoolean(false);
    private final AtomicBoolean isAiRunning = new AtomicBoolean(false);
    private final AtomicReference<ByteBuffer> latestDepthMap = new AtomicReference<>(null);
    private long totalDrawTime = 0;
    private long lastFpsTime = 0;
    private BlockingQueue<RenderResult> inferenceInputQueue = new ArrayBlockingQueue(1);
    private float ON_DRAW_CHANGE_TRESHOLD = 2.0f;
    private volatile Boolean block = false;
    private final FloatBuffer quadVertexBuffer = ByteBuffer.allocateDirect(QUAD_VERTICES.length * 4).order(ByteOrder.nativeOrder()).asFloatBuffer();

    public interface OnSurfaceReadyListener {
        void onStereo3DSurfaceReady(Surface surface);
    }

    static {
        if (!OpenCVLoader.initLocal()) {
            LimeLog.severe("Internal OpenCV library not found. Using OpenCV Manager for initialization");
        } else {
            LimeLog.info("OpenCV library found inside package. Using it!");
        }
    }

    public Stereo3DRenderer(GLSurfaceView view, OnSurfaceReadyListener listener, Context context, PreferenceConfiguration prefConfig) {
        this.glSurfaceView = view;
        this.onSurfaceReadyListener = listener;
        this.context = context;
        this.prefConfig = prefConfig;
        this.quadVertexBuffer.put(QUAD_VERTICES).position(0);
        this.textureVertexBuffer = ByteBuffer.allocateDirect(TEXTURE_VERTICES.length * 4).order(ByteOrder.nativeOrder()).asFloatBuffer();
        this.textureVertexBuffer.put(TEXTURE_VERTICES).position(0);
    }

    public void setPrefConfig(PreferenceConfiguration prefConfig) {
        this.prefConfig = prefConfig;
    }

    public void onSurfaceDestroyed() {
        LimeLog.info("Quit called. Shutting down 3dRenderer.");
        if (this.executorService != null) {
            this.executorService.shutdownNow();
            try {
                if (!this.executorService.awaitTermination(500L, TimeUnit.MILLISECONDS)) {
                    LimeLog.warning("Thread pool did not terminate in time.");
                }
            } catch (InterruptedException e) {
                this.executorService.shutdownNow();
                Thread.currentThread().interrupt();
            }
        }
        if (this.tflite != null) {
            this.tflite.close();
            this.tflite = null;
        }
        if (this.gpuDelegate != null) {
            this.gpuDelegate.close();
            this.gpuDelegate = null;
        }
        if (this.nnApiDelegate != null) {
            this.nnApiDelegate.close();
            this.nnApiDelegate = null;
        }
        if (this.videoSurface != null) {
            this.videoSurface.release();
            this.videoSurface = null;
        }
        if (this.videoSurfaceTexture != null) {
            this.videoSurfaceTexture.release();
            this.videoSurfaceTexture = null;
        }
        this.glSurfaceView.queueEvent(new Runnable() { // from class: com.limelight.utils.Stereo3DRenderer$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                Stereo3DRenderer.this.m236lambda$onSurfaceDestroyed$0$comlimelightutilsStereo3DRenderer();
            }
        });
        if (this.filledOutputBuffers != null) {
            this.filledOutputBuffers.clear();
        }
        this.previousPixelBuffer = null;
        this.currentlyRenderingMap = null;
        this.prefConfig = null;
        drawDelay = 0.0f;
        calcFps = 0.0f;
        calcThreeDFps = 0.0f;
        renderer = "CPU";
        isActive = false;
    }

    /* JADX INFO: renamed from: lambda$onSurfaceDestroyed$0$com-limelight-utils-Stereo3DRenderer, reason: not valid java name */
    /* synthetic */ void m236lambda$onSurfaceDestroyed$0$comlimelightutilsStereo3DRenderer() {
        GLES20.glDeleteProgram(this.simple3dProgram);
        GLES20.glDeleteProgram(this.bilateralBlurProgram);
        GLES20.glDeleteProgram(this.dibr3dProgram);
        int[] textures = {this.videoTextureId, this.depthMapTextureId, this.filteredDepthMapTextureId, this.fboTextureId, this.intermediateTextureId};
        GLES20.glDeleteTextures(textures.length, textures, 0);
        int[] fbos = {this.fboHandle, this.intermediateFboHandle, this.filterFboHandle};
        GLES20.glDeleteFramebuffers(fbos.length, fbos, 0);
    }

    public Surface getVideoSurface() {
        return this.videoSurface;
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public void onFrameAvailable(SurfaceTexture surfaceTexture) {
        synchronized (this.frameLock) {
            this.frameAvailable.set(true);
        }
        this.glSurfaceView.requestRender();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.opengl.GLSurfaceView.Renderer
    public void onSurfaceCreated(GL10 gl10, EGLConfig eGLConfig) {
        this.videoTextureId = createExternalOESTexture();
        this.videoSurfaceTexture = new SurfaceTexture(this.videoTextureId);
        this.videoSurfaceTexture.setOnFrameAvailableListener(this);
        this.videoSurface = new Surface(this.videoSurfaceTexture);
        this.depthMapTextureId = createEmptyTexture(256, 256);
        this.simple3dProgram = createProgram(ShaderUtils.SIMPLE_VERTEX_SHADER, ShaderUtils.SIMPLE_FRAGMENT_SHADER);
        this.bilateralBlurProgram = createProgram(ShaderUtils.VERTEX_SHADER, ShaderUtils.OPTIMIZED_SINGLE_PASS_GAUSSIAN_BLUR_SHADER);
        this.dibr3dProgram = createProgram(ShaderUtils.VERTEX_SHADER, ShaderUtils.FRAGMENT_SHADER_3D);
        initializeFilterFbo();
        initializeIntermediateFbo();
        initializeTfLite();
        initializeFbo();
        initBuffer();
        initializePBOs();
        this.freeSmoothedBuffers = new ArrayBlockingQueue(3);
        for (int i = 0; i < 3; i++) {
            this.freeSmoothedBuffers.offer(ByteBuffer.allocateDirect(65536).order(ByteOrder.nativeOrder()));
        }
        this.previousPixelBuffer = ByteBuffer.allocateDirect(262144).order(ByteOrder.nativeOrder());
        this.previousFrameForComparison = ByteBuffer.allocateDirect(262144).order(ByteOrder.nativeOrder());
        this.freeInputBuffers = new ArrayBlockingQueue(10);
        this.inferenceInputQueue = new ArrayBlockingQueue(1);
        for (int i2 = 0; i2 < 10; i2++) {
            this.freeInputBuffers.offer(ByteBuffer.allocateDirect(262144).order(ByteOrder.nativeOrder()));
        }
        this.executorService = Executors.newFixedThreadPool(2);
        if (this.onSurfaceReadyListener != null) {
            this.onSurfaceReadyListener.onStereo3DSurfaceReady(this.videoSurface);
        }
        if (!this.isAiResultHandlingRunning.get()) {
            this.isAiResultHandlingRunning.set(true);
            this.executorService.submit(new AiResultHandling());
        }
        if (!this.isAiRunning.get()) {
            this.isAiRunning.set(true);
            this.executorService.submit(new AiTask());
        }
        isActive = true;
    }

    private void initializeIntermediateFbo() {
        this.intermediateTextureId = createRgbaTexture(256, 256);
        int[] fbos = new int[1];
        GLES20.glGenFramebuffers(1, fbos, 0);
        this.intermediateFboHandle = fbos[0];
        GLES20.glBindFramebuffer(36160, this.intermediateFboHandle);
        GLES20.glFramebufferTexture2D(36160, 36064, 3553, this.intermediateTextureId, 0);
        if (GLES20.glCheckFramebufferStatus(36160) != 36053) {
            LimeLog.warning("Intermediate Framebuffer is not complete.");
        }
        GLES20.glBindFramebuffer(36160, 0);
    }

    private float getParallax() {
        return this.prefConfig.parallax_depth * 0.7f;
    }

    private void applyTwoPassGaussianBlur() {
        int blurProgram = this.bilateralBlurProgram;
        GLES20.glUseProgram(blurProgram);
        int posHandle = GLES20.glGetAttribLocation(blurProgram, "a_Position");
        int texHandle = GLES20.glGetAttribLocation(blurProgram, "a_TexCoord");
        int inputTextureHandle = GLES20.glGetUniformLocation(blurProgram, "s_InputTexture");
        int texelSizeHandle = GLES20.glGetUniformLocation(blurProgram, "u_texelSize");
        int directionHandle = GLES20.glGetUniformLocation(blurProgram, "u_blurDirection");
        int parallaxHandle = GLES20.glGetUniformLocation(blurProgram, "u_parallax");
        GLES20.glVertexAttribPointer(posHandle, 2, 5126, false, 0, (Buffer) this.quadVertexBuffer);
        GLES20.glVertexAttribPointer(texHandle, 2, 5126, false, 0, (Buffer) this.textureVertexBuffer);
        GLES20.glEnableVertexAttribArray(posHandle);
        GLES20.glEnableVertexAttribArray(texHandle);
        GLES20.glUniform1f(parallaxHandle, getParallax());
        GLES20.glUniform2f(texelSizeHandle, 0.00390625f, 0.00390625f);
        GLES20.glBindFramebuffer(36160, this.intermediateFboHandle);
        GLES20.glViewport(0, 0, 256, 256);
        GLES20.glUniform2f(directionHandle, 1.0f, 0.0f);
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(3553, this.depthMapTextureId);
        GLES20.glUniform1i(inputTextureHandle, 0);
        GLES20.glDrawArrays(5, 0, 4);
        GLES20.glBindFramebuffer(36160, this.filterFboHandle);
        GLES20.glViewport(0, 0, 256, 256);
        GLES20.glUniform2f(directionHandle, 0.0f, 1.0f);
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(3553, this.intermediateTextureId);
        GLES20.glUniform1i(inputTextureHandle, 0);
        GLES20.glDrawArrays(5, 0, 4);
        GLES20.glBindFramebuffer(36160, 0);
    }

    private void drawBothEyes(int dualBubble3dProgram, float convergence, float shift) {
        int viewWidth = this.glSurfaceView.getWidth();
        int viewHeight = this.glSurfaceView.getHeight();
        float parallax = getParallax() * 0.06f;
        GLES20.glViewport(0, 0, viewWidth / 2, viewHeight);
        drawEye(dualBubble3dProgram, -parallax, convergence, shift);
        GLES20.glViewport(viewWidth / 2, 0, viewWidth / 2, viewHeight);
        drawEye(dualBubble3dProgram, parallax, convergence, shift);
    }

    private void drawEye(int i, float f, float f2, float f3) {
        GLES20.glUseProgram(i);
        int iGlGetAttribLocation = GLES20.glGetAttribLocation(i, "a_Position");
        int iGlGetAttribLocation2 = GLES20.glGetAttribLocation(i, "a_TexCoord");
        int iGlGetUniformLocation = GLES20.glGetUniformLocation(i, "s_ColorTexture");
        int iGlGetUniformLocation2 = GLES20.glGetUniformLocation(i, "s_DepthTexture");
        int iGlGetUniformLocation3 = GLES20.glGetUniformLocation(i, "u_parallax");
        int iGlGetUniformLocation4 = GLES20.glGetUniformLocation(i, "u_convergence");
        int iGlGetUniformLocation5 = GLES20.glGetUniformLocation(i, "u_shift");
        int iGlGetUniformLocation6 = GLES20.glGetUniformLocation(i, "u_debugMode");
        GLES20.glVertexAttribPointer(iGlGetAttribLocation, 2, 5126, false, 0, (Buffer) this.quadVertexBuffer);
        GLES20.glVertexAttribPointer(iGlGetAttribLocation2, 2, 5126, false, 0, (Buffer) this.textureVertexBuffer);
        GLES20.glEnableVertexAttribArray(iGlGetAttribLocation);
        GLES20.glEnableVertexAttribArray(iGlGetAttribLocation2);
        GLES20.glUniform1i(iGlGetUniformLocation6, isDebugMode.booleanValue() ? 1 : 0);
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(GL_TEXTURE_EXTERNAL_OES, this.videoTextureId);
        GLES20.glUniform1i(iGlGetUniformLocation, 0);
        GLES20.glActiveTexture(33985);
        GLES20.glBindTexture(3553, this.filteredDepthMapTextureId);
        GLES20.glUniform1i(iGlGetUniformLocation2, 1);
        GLES20.glUniform1f(iGlGetUniformLocation3, f);
        GLES20.glUniform1f(iGlGetUniformLocation4, f2);
        GLES20.glUniform1f(iGlGetUniformLocation5, f3);
        GLES20.glDrawArrays(5, 0, 4);
    }

    private void drawWithShader() {
        if (this.prefConfig != null) {
            drawBothEyes(this.dibr3dProgram, this.prefConfig.convergence_ratio, this.prefConfig.balance_shift);
        }
    }

    private void initBuffer() {
        if (this.tflite != null) {
            this.tfliteInputBuffer = ByteBuffer.allocateDirect(196608).order(ByteOrder.nativeOrder());
            this.freeOutputBuffers = new ArrayBlockingQueue(6);
            this.filledOutputBuffers = new ArrayBlockingQueue(6);
            for (int i = 0; i < 6; i++) {
                this.freeOutputBuffers.offer(ByteBuffer.allocateDirect(65536).order(ByteOrder.nativeOrder()));
            }
        }
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public void onDrawFrame(GL10 gl) {
        ByteBuffer newMap;
        long startTime = System.nanoTime();
        synchronized (this.frameLock) {
            if (!this.frameAvailable.get()) {
                if (!isMovieMode) {
                    this.glSurfaceView.setRenderMode(1);
                } else {
                    this.glSurfaceView.setRenderMode(0);
                    return;
                }
            } else if (isMovieMode) {
                this.block = true;
            }
            this.frameAvailable.set(false);
        }
        try {
            this.videoSurfaceTexture.updateTexImage();
        } catch (Exception e2) {
            Log.w("Stereo3DRenderer", "updateTexImagse failed", e2);
            return;
        }
        if (this.currentlyRenderingMap != null) {
            this.freeSmoothedBuffers.offer(this.currentlyRenderingMap);
        }
        long startTimeAi = System.nanoTime();
        System.nanoTime();
        if (this.tflite != null) {
            if (this.block.booleanValue() || !isMovieMode) {
                ByteBuffer pixelBufferForAI = this.freeInputBuffers.poll();
                if (pixelBufferForAI != null) {
                    boolean success = readPixelsForAI(pixelBufferForAI).booleanValue();
                    if (success) {
                        double difference = hasSceneChangedFast(pixelBufferForAI, this.previousFrameForComparison);
                        pixelBufferForAI.rewind();
                        this.previousFrameForComparison.rewind();
                        this.previousFrameForComparison.put(pixelBufferForAI);
                        if (this.inferenceInputQueue.offer(new RenderResult(pixelBufferForAI, difference))) {
                            Log.d("AiTask", "Success: The AI will now process this buffer.");
                        } else {
                            this.freeInputBuffers.offer(pixelBufferForAI);
                        }
                    } else {
                        this.freeInputBuffers.offer(pixelBufferForAI);
                    }
                }
                if (this.block.booleanValue() && isMovieMode) {
                    while (true) {
                        ByteBuffer andSet = this.latestDepthMap.getAndSet(null);
                        newMap = andSet;
                        if (andSet != null) {
                            break;
                        } else {
                            try {
                                Thread.sleep(1L);
                            } catch (InterruptedException e) {
                            }
                        }
                    }
                } else {
                    newMap = this.latestDepthMap.getAndSet(null);
                }
                if (newMap != null) {
                    this.block = false;
                    this.currentlyRenderingMap = newMap;
                    depthMapResultCount++;
                    long endTimeAi = System.nanoTime();
                    Log.d("Stereo3DRenderer", "DepthMap OutputSpeed " + ((endTimeAi - startTimeAi) / 1000000) + " ms");
                }
            }
            if (this.currentlyRenderingMap != null) {
                uploadLatestDepthMapToGpu(this.currentlyRenderingMap);
            }
            GLES20.glClear(16384);
            applyTwoPassGaussianBlur();
            drawWithShader();
            long endTime = System.nanoTime();
            if (this.lastFpsTime == 0) {
                this.lastFpsTime = startTime;
            }
            this.totalDrawTime += endTime - this.lastFpsTime;
            if (endTime - this.lastFpsTime >= 1000000000) {
                if (fps > 0.0f) {
                    drawDelay = (this.totalDrawTime / fps) / 1.0E9f;
                }
                this.totalDrawTime = 0L;
                fps = calcFps;
                calcFps = 0.0f;
                depthMapResultCount = 0;
                threeDFps = calcThreeDFps;
                calcThreeDFps = 0.0f;
                this.lastFpsTime = endTime;
                int freeInputCap = this.freeInputBuffers.size() + this.freeInputBuffers.remainingCapacity();
                int aiInCap = this.inferenceInputQueue.size() + this.inferenceInputQueue.remainingCapacity();
                int aiOutCap = this.filledOutputBuffers.size() + this.filledOutputBuffers.remainingCapacity();
                int freeSmoothCap = this.freeSmoothedBuffers.size() + this.freeSmoothedBuffers.remainingCapacity();
                String queueStatus = String.format("Queues (Free/Cap) | FreeInput: %d/%d, To_AI: %d/%d, From_AI: %d/%d, Free_Smooth: %d/%d", Integer.valueOf(this.freeInputBuffers.remainingCapacity()), Integer.valueOf(freeInputCap), Integer.valueOf(this.inferenceInputQueue.remainingCapacity()), Integer.valueOf(aiInCap), Integer.valueOf(this.filledOutputBuffers.remainingCapacity()), Integer.valueOf(aiOutCap), Integer.valueOf(this.freeSmoothedBuffers.remainingCapacity()), Integer.valueOf(freeSmoothCap));
                Log.d("Stereo3DRenderer", queueStatus);
                return;
            }
            calcFps += 1.0f;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ByteBuffer createFlatDepthMap() {
        byte[] flatData = new byte[65536];
        Arrays.fill(flatData, (byte) -128);
        ByteBuffer flatMap = ByteBuffer.allocateDirect(65536).order(ByteOrder.nativeOrder());
        flatMap.put(flatData);
        flatMap.rewind();
        return flatMap;
    }

    private void uploadLatestDepthMapToGpu(ByteBuffer depthMap) {
        if (depthMap != null) {
            GLES20.glActiveTexture(33985);
            GLES20.glBindTexture(3553, this.depthMapTextureId);
            GLES20.glTexSubImage2D(3553, 0, 0, 0, 256, 256, 6409, 5121, depthMap);
        }
    }

    private void drawQuad(int program, float scale, float offset) {
        GLES20.glUseProgram(program);
        int posHandle = GLES20.glGetAttribLocation(program, "a_Position");
        int texHandle = GLES20.glGetAttribLocation(program, "a_TexCoord");
        int offsetHandle = GLES20.glGetUniformLocation(program, "u_xOffset");
        int scaleHandle = GLES20.glGetUniformLocation(program, "u_xScale");
        GLES20.glVertexAttribPointer(posHandle, 2, 5126, false, 0, (Buffer) this.quadVertexBuffer);
        GLES20.glVertexAttribPointer(texHandle, 2, 5126, false, 0, (Buffer) this.textureVertexBuffer);
        GLES20.glEnableVertexAttribArray(posHandle);
        GLES20.glEnableVertexAttribArray(texHandle);
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(GL_TEXTURE_EXTERNAL_OES, this.videoTextureId);
        if (scaleHandle != -1) {
            GLES20.glUniform1f(scaleHandle, scale);
        }
        if (offsetHandle != -1) {
            GLES20.glUniform1f(offsetHandle, offset);
        }
        GLES20.glDrawArrays(5, 0, 4);
    }

    private static class InferenceResult {
        final ByteBuffer pixelBuffer;
        final ByteBuffer rawDepthBuffer;

        InferenceResult(ByteBuffer pixelBuffer, ByteBuffer rawDepthBuffer) {
            this.pixelBuffer = pixelBuffer;
            this.rawDepthBuffer = rawDepthBuffer;
        }
    }

    private static class RenderResult {
        final double imageDifference;
        final ByteBuffer pixelBuffer;

        RenderResult(ByteBuffer pixelBuffer, double imageDifference) {
            this.pixelBuffer = pixelBuffer;
            this.imageDifference = imageDifference;
        }
    }

    public static void convertRgbaToRgb(ByteBuffer rgbaBuffer, ByteBuffer rgbBuffer, int width, int height) {
        Mat rgbaMat = null;
        Mat rgbMat = null;
        try {
            rgbaMat = new Mat(height, width, CvType.CV_8UC4, rgbaBuffer);
            rgbMat = new Mat(height, width, CvType.CV_8UC3, rgbBuffer);
            Imgproc.cvtColor(rgbaMat, rgbMat, 1);
            rgbaMat.release();
            rgbMat.release();
        } catch (Throwable th) {
            if (rgbaMat != null) {
                rgbaMat.release();
            }
            if (rgbMat != null) {
                rgbMat.release();
            }
            throw th;
        }
    }

    public static double calculateAverageDifferenceOCV(ByteBuffer buffer1, ByteBuffer buffer2, int width, int height) {
        if (buffer1 == null || buffer2 == null) {
            return 1.0d;
        }
        Mat mat1 = null;
        Mat mat2 = null;
        Mat diffMat = null;
        try {
            mat1 = new Mat(height, width, CvType.CV_8UC1, buffer1);
            mat2 = new Mat(height, width, CvType.CV_8UC1, buffer2);
            diffMat = new Mat();
            Core.absdiff(mat1, mat2, diffMat);
            Scalar meanDifference = Core.mean(diffMat);
            double d = meanDifference.val[0] / 255.0d;
            mat1.release();
            mat2.release();
            diffMat.release();
            return d;
        } catch (Throwable th) {
            if (mat1 != null) {
                mat1.release();
            }
            if (mat2 != null) {
                mat2.release();
            }
            if (diffMat != null) {
                diffMat.release();
            }
            throw th;
        }
    }

    private void initializePBOs() {
        this.PBO_SIZE = 262144;
        GLES30.glGenBuffers(2, this.pboHandles, 0);
        GLES30.glBindBuffer(35051, this.pboHandles[0]);
        GLES30.glBufferData(35051, this.PBO_SIZE, null, 35049);
        GLES30.glBindBuffer(35051, this.pboHandles[1]);
        GLES30.glBufferData(35051, this.PBO_SIZE, null, 35049);
        GLES30.glBindBuffer(35051, 0);
    }

    private Boolean readPixelsForAI(ByteBuffer destinationBuffer) {
        GLES20.glBindFramebuffer(36160, this.fboHandle);
        GLES20.glViewport(0, 0, 256, 256);
        drawQuad(this.simple3dProgram, 1.0f, 0.0f);
        destinationBuffer.rewind();
        GLES20.glReadPixels(0, 0, 256, 256, 6408, 5121, destinationBuffer);
        GLES20.glBindFramebuffer(36160, 0);
        return true;
    }

    private boolean readPixelsForAI_Async(ByteBuffer destinationBuffer) {
        GLES20.glBindFramebuffer(36160, this.fboHandle);
        GLES20.glViewport(0, 0, 256, 256);
        drawQuad(this.simple3dProgram, 1.0f, 0.0f);
        int writeIndex = this.pboIndex;
        int readIndex = (this.pboIndex + 1) % 2;
        GLES30.glBindBuffer(35051, this.pboHandles[writeIndex]);
        GLES30.glReadPixels(0, 0, 256, 256, 6408, 5121, 0);
        GLES30.glBindBuffer(35051, this.pboHandles[readIndex]);
        ByteBuffer mappedBuffer = (ByteBuffer) GLES30.glMapBufferRange(35051, 0, this.PBO_SIZE, 1);
        boolean success = false;
        if (mappedBuffer != null) {
            destinationBuffer.rewind();
            mappedBuffer.rewind();
            destinationBuffer.put(mappedBuffer);
            GLES30.glUnmapBuffer(35051);
            success = true;
        }
        GLES30.glBindBuffer(35051, 0);
        GLES20.glBindFramebuffer(36160, 0);
        this.pboIndex = readIndex;
        return success;
    }

    private void initializeTfLite() {
        Interpreter.Options options = new Interpreter.Options();
        try {
            GpuDelegate.Options gpuOptions = new GpuDelegate.Options();
            gpuOptions.setQuantizedModelsAllowed(true);
            gpuOptions.setPrecisionLossAllowed(true);
            gpuOptions.setInferencePreference(1);
            this.gpuDelegate = new GpuDelegate(gpuOptions);
            options.addDelegate((Delegate) this.gpuDelegate);
            LimeLog.info("GPU Delegate aktiviert");
            renderer = "GPU";
            this.tflite = new Interpreter(loadModelFile(this.context, "midas-midas-v2-w8a8.tflite"), options);
        } catch (Exception e) {
            LimeLog.info("GPU Delegate nicht verfügbar: " + e.getMessage());
            this.gpuDelegate.close();
            try {
                this.nnApiDelegate = new NnApiDelegate();
                options.addDelegate((Delegate) this.nnApiDelegate);
                this.tflite = new Interpreter(loadModelFile(this.context, "midas-midas-v2-w8a8.tflite"), options);
                LimeLog.info("NNAPI Delegate aktiviert");
                renderer = "NNAPI";
            } catch (Exception e2) {
                LimeLog.info("NNAPI Delegate nicht verfügbar: " + e.getMessage());
                this.nnApiDelegate.close();
                try {
                    LimeLog.info("Fallback: CPU");
                    this.tflite = new Interpreter(loadModelFile(this.context, "midas-midas-v2-w8a8.tflite"), options);
                    renderer = "CPU";
                } catch (Exception e3) {
                    reinitializeTfLiteOnCpu();
                }
            }
        }
    }

    private void reinitializeTfLiteOnCpu() {
        if (this.tflite != null) {
            this.tflite.close();
            this.tflite = null;
        }
        if (this.gpuDelegate != null) {
            this.gpuDelegate.close();
            this.gpuDelegate = null;
        }
        try {
            Interpreter.Options options = new Interpreter.Options();
            options.setUseNNAPI(true);
            options.setNumThreads(4);
            this.tflite = new Interpreter(loadModelFile(this.context, "midas-midas-v2-w8a8.tflite"), options);
            LimeLog.info("Successfully re-initialized TFLite interpreter on CPU.");
        } catch (IOException e) {
            LimeLog.severe("Failed to re-initialize TFLite model on CPU: " + e.getMessage());
        }
    }

    private MappedByteBuffer loadModelFile(Context context, String modelPath) throws IOException {
        AssetFileDescriptor fileDescriptor = context.getAssets().openFd(modelPath);
        FileInputStream inputStream = new FileInputStream(fileDescriptor.getFileDescriptor());
        FileChannel fileChannel = inputStream.getChannel();
        long startOffset = fileDescriptor.getStartOffset();
        long declaredLength = fileDescriptor.getDeclaredLength();
        return fileChannel.map(FileChannel.MapMode.READ_ONLY, startOffset, declaredLength);
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public void onSurfaceChanged(GL10 gl, int width, int height) {
        GLES20.glViewport(0, 0, width, height);
    }

    private void initializeFbo() {
        this.fboTextureId = createRgbaTexture(256, 256);
        int[] fbos = new int[1];
        GLES20.glGenFramebuffers(1, fbos, 0);
        this.fboHandle = fbos[0];
        GLES20.glBindFramebuffer(36160, this.fboHandle);
        GLES20.glFramebufferTexture2D(36160, 36064, 3553, this.fboTextureId, 0);
        if (GLES20.glCheckFramebufferStatus(36160) != 36053) {
            LimeLog.severe("Framebuffer is not complete.");
        }
        GLES20.glBindFramebuffer(36160, 0);
    }

    private void initializeFilterFbo() {
        this.filteredDepthMapTextureId = createRgbaTexture(256, 256);
        int[] fbos = new int[1];
        GLES20.glGenFramebuffers(1, fbos, 0);
        this.filterFboHandle = fbos[0];
        GLES20.glBindFramebuffer(36160, this.filterFboHandle);
        GLES20.glFramebufferTexture2D(36160, 36064, 3553, this.filteredDepthMapTextureId, 0);
        if (GLES20.glCheckFramebufferStatus(36160) != 36053) {
            LimeLog.severe("Filter Framebuffer is not complete.");
        }
        GLES20.glBindFramebuffer(36160, 0);
    }

    private int createExternalOESTexture() {
        int[] textures = new int[1];
        GLES20.glGenTextures(1, textures, 0);
        int textureId = textures[0];
        GLES20.glBindTexture(GL_TEXTURE_EXTERNAL_OES, textureId);
        GLES20.glTexParameteri(GL_TEXTURE_EXTERNAL_OES, 10242, 33071);
        GLES20.glTexParameteri(GL_TEXTURE_EXTERNAL_OES, 10243, 33071);
        GLES20.glTexParameteri(GL_TEXTURE_EXTERNAL_OES, 10241, 9729);
        GLES20.glTexParameteri(GL_TEXTURE_EXTERNAL_OES, 10240, 9729);
        return textureId;
    }

    private int createEmptyTexture(int width, int height) {
        int[] textures = new int[1];
        GLES20.glGenTextures(1, textures, 0);
        int textureId = textures[0];
        GLES20.glBindTexture(3553, textureId);
        GLES20.glTexImage2D(3553, 0, 6409, width, height, 0, 6409, 5121, null);
        GLES20.glTexParameteri(3553, 10242, 33071);
        GLES20.glTexParameteri(3553, 10243, 33071);
        GLES20.glTexParameteri(3553, 10241, 9729);
        GLES20.glTexParameteri(3553, 10240, 9729);
        return textureId;
    }

    private int createRgbaTexture(int width, int height) {
        int[] textures = new int[1];
        GLES20.glGenTextures(1, textures, 0);
        int textureId = textures[0];
        GLES20.glBindTexture(3553, textureId);
        GLES20.glTexImage2D(3553, 0, 6408, width, height, 0, 6408, 5121, null);
        GLES20.glTexParameteri(3553, 10242, 33071);
        GLES20.glTexParameteri(3553, 10243, 33071);
        GLES20.glTexParameteri(3553, 10241, 9729);
        GLES20.glTexParameteri(3553, 10240, 9729);
        return textureId;
    }

    private int loadShader(int type, String shaderCode) {
        int shader = GLES20.glCreateShader(type);
        GLES20.glShaderSource(shader, shaderCode);
        GLES20.glCompileShader(shader);
        int[] compiled = new int[1];
        GLES20.glGetShaderiv(shader, 35713, compiled, 0);
        if (compiled[0] == 0) {
            LimeLog.severe("Could not compile shader " + type + ":");
            LimeLog.severe(GLES20.glGetShaderInfoLog(shader));
            GLES20.glDeleteShader(shader);
            return 0;
        }
        return shader;
    }

    private int createProgram(String vertex, String fragment) {
        int fragmentShader;
        int vertexShader = loadShader(35633, vertex);
        if (vertexShader == 0 || (fragmentShader = loadShader(35632, fragment)) == 0) {
            return 0;
        }
        int program = GLES20.glCreateProgram();
        if (program != 0) {
            GLES20.glAttachShader(program, vertexShader);
            GLES20.glAttachShader(program, fragmentShader);
            GLES20.glLinkProgram(program);
            int[] linkStatus = new int[1];
            GLES20.glGetProgramiv(program, 35714, linkStatus, 0);
            if (linkStatus[0] != 1) {
                LimeLog.severe("Could not link program: ");
                LimeLog.severe(GLES20.glGetProgramInfoLog(program));
                GLES20.glDeleteProgram(program);
                return 0;
            }
            return program;
        }
        return program;
    }

    /* JADX INFO: Access modifiers changed from: private */
    private double hasFrameChangedSignificantlyOCV(ByteBuffer newPixelBuffer, ByteBuffer oldPixelBuffer) {
        if (newPixelBuffer == null || oldPixelBuffer == null || newPixelBuffer.capacity() != oldPixelBuffer.capacity()) {
            return 1.0d;
        }
        Mat mat1 = null;
        Mat mat2 = null;
        Mat gray1 = null;
        Mat gray2 = null;
        Mat edges1 = null;
        Mat edges2 = null;
        Mat histGray1 = null;
        Mat histGray2 = null;
        Mat histEdge1 = null;
        Mat histEdge2 = null;
        try {
            mat1 = new Mat(256, 256, CvType.CV_8UC4, newPixelBuffer);
            mat2 = new Mat(256, 256, CvType.CV_8UC4, oldPixelBuffer);
            gray1 = new Mat();
            gray2 = new Mat();
            Imgproc.cvtColor(mat1, gray1, 11);
            Imgproc.cvtColor(mat2, gray2, 11);
            edges1 = new Mat();
            edges2 = new Mat();
            Mat gradX1 = new Mat();
            Mat gradY1 = new Mat();
            Mat gradX2 = new Mat();
            Mat gradY2 = new Mat();
            Imgproc.Sobel(gray1, gradX1, 3, 1, 0);
            Imgproc.Sobel(gray1, gradY1, 3, 0, 1);
            Core.convertScaleAbs(gradX1, gradX1);
            Core.convertScaleAbs(gradY1, gradY1);
            Core.addWeighted(gradX1, 0.5d, gradY1, 0.5d, 0.0d, edges1);
            Imgproc.Sobel(gray2, gradX2, 3, 1, 0);
            Imgproc.Sobel(gray2, gradY2, 3, 0, 1);
            Core.convertScaleAbs(gradX2, gradX2);
            Core.convertScaleAbs(gradY2, gradY2);
            Core.addWeighted(gradX2, 0.5d, gradY2, 0.5d, 0.0d, edges2);
            gradX1.release();
            gradY1.release();
            gradX2.release();
            gradY2.release();
            histGray1 = new Mat();
            histGray2 = new Mat();
            Imgproc.calcHist(Collections.singletonList(gray1), new MatOfInt(0), new Mat(), histGray1, new MatOfInt(256), new MatOfFloat(0.0f, 256.0f));
            Imgproc.calcHist(Collections.singletonList(gray2), new MatOfInt(0), new Mat(), histGray2, new MatOfInt(256), new MatOfFloat(0.0f, 256.0f));
            histEdge1 = new Mat();
            histEdge2 = new Mat();
            Imgproc.calcHist(Collections.singletonList(edges1), new MatOfInt(0), new Mat(), histEdge1, new MatOfInt(256), new MatOfFloat(0.0f, 256.0f));
            Imgproc.calcHist(Collections.singletonList(edges2), new MatOfInt(0), new Mat(), histEdge2, new MatOfInt(256), new MatOfFloat(0.0f, 256.0f));
            double grayDiff = 1.0d - Imgproc.compareHist(histGray1, histGray2, 0);
            double edgeDiff = 1.0d - Imgproc.compareHist(histEdge1, histEdge2, 0);
            return (grayDiff * 0.5d) + (0.5d * edgeDiff);
        } finally {
            for (Mat m : new Mat[]{mat1, mat2, gray1, gray2, edges1, edges2, histGray1, histGray2, histEdge1, histEdge2}) {
                if (m != null) {
                    m.release();
                }
            }
        }
    }

    private double hasSceneChangedFast(ByteBuffer currentFrame, ByteBuffer previousFrame) {
        if (currentFrame == null || previousFrame == null || currentFrame.capacity() != previousFrame.capacity()) {
            return 0.0d;
        }
        currentFrame.rewind();
        previousFrame.rewind();
        long totalDifference = 0;
        int pixelsSampled = 0;
        for (int row = 0; row < currentFrame.capacity(); row += 32768) {
            for (int col = 0; col < 1024; col += 128) {
                int index = row + col;
                if (index + 2 >= currentFrame.capacity()) {
                    break;
                }
                totalDifference = totalDifference + ((long) Math.abs((currentFrame.get(index) & 255) - (previousFrame.get(index) & 255))) + ((long) Math.abs((currentFrame.get(index + 1) & 255) - (previousFrame.get(index + 1) & 255))) + ((long) Math.abs((currentFrame.get(index + 2) & 255) - (previousFrame.get(index + 2) & 255)));
                pixelsSampled++;
            }
        }
        if (pixelsSampled == 0) {
            return 0.0d;
        }
        double averageDifference = totalDifference / ((double) pixelsSampled);
        return averageDifference;
    }

    private class AiTask implements Runnable {
        private ByteBuffer previousRawMap;

        private AiTask() {
            this.previousRawMap = null;
        }

        /* JADX WARN: Code duplicated, block: B:34:0x012f A[Catch: all -> 0x00e0, Exception -> 0x00e7, InterruptedException -> 0x00ee, TRY_ENTER, TRY_LEAVE, TryCatch #12 {InterruptedException -> 0x00ee, Exception -> 0x00e7, all -> 0x00e0, blocks: (B:21:0x00ca, B:24:0x00cf, B:34:0x012f), top: B:110:0x00ca }] */
        /* JADX WARN: Code duplicated, block: B:74:0x0290  */
        /* JADX WARN: Code duplicated, block: B:84:0x031a  */
        /* JADX WARN: Code duplicated, block: B:91:0x0379  */
        @Override // java.lang.Runnable
        public void run() {
            ByteBuffer pixelBuffer = null;
            while (!Thread.currentThread().isInterrupted()) {
                long startTime = System.nanoTime();
                long waitTime = System.nanoTime();
                long aiTime = System.nanoTime();
                long aiTimeEnd = System.nanoTime();
                try {
                    if (Stereo3DRenderer.this.tflite == null) {
                        return;
                    }
                    RenderResult result = (RenderResult) Stereo3DRenderer.this.inferenceInputQueue.take();
                    pixelBuffer = result.pixelBuffer;
                    double imageDifference = result.imageDifference;
                    ByteBuffer outputBuffer = (ByteBuffer) Stereo3DRenderer.this.freeOutputBuffers.take();
                    waitTime = System.nanoTime();
                    outputBuffer.rewind();
                    if (imageDifference > Stereo3DRenderer.this.ON_DRAW_CHANGE_TRESHOLD || this.previousRawMap == null) {
                        Stereo3DRenderer.this.tfliteInputBuffer.rewind();
                        pixelBuffer.rewind();
                        Stereo3DRenderer.convertRgbaToRgb(pixelBuffer, Stereo3DRenderer.this.tfliteInputBuffer, 256, 256);
                        aiTime = System.nanoTime();
                        ReflectivePaddingInt8Minimal.applyReflectedPadding(Stereo3DRenderer.this.tfliteInputBuffer);
                        Stereo3DRenderer.this.tflite.run(Stereo3DRenderer.this.tfliteInputBuffer, outputBuffer);
                        if (this.previousRawMap == null) {
                            this.previousRawMap = ByteBuffer.allocateDirect(outputBuffer.capacity());
                        }
                        this.previousRawMap.clear();
                        outputBuffer.rewind();
                        this.previousRawMap.put(outputBuffer);
                        this.previousRawMap.rewind();
                    } else {
                        outputBuffer.clear();
                        this.previousRawMap.rewind();
                        outputBuffer.put(this.previousRawMap);
                        outputBuffer.rewind();
                    }
                    Stereo3DRenderer.calcThreeDFps += 1.0f;
                    aiTimeEnd = System.nanoTime();
                    Stereo3DRenderer.this.filledOutputBuffers.put(new InferenceResult(pixelBuffer, outputBuffer));
                    pixelBuffer = null;
                } catch (InterruptedException e) {
                    LimeLog.severe("AI inference failed: " + e.getMessage());
                    Thread.currentThread().interrupt();
                } catch (Exception e) {
                    LimeLog.severe("AI inference failed: " + e.getMessage());
                    Stereo3DRenderer.this.gpuDelegateFailed.set(true);
                } finally {
                    long duration = (System.nanoTime() - startTime) / 1000000;
                    long waitTimeText = (waitTime - startTime) / 1000000;
                    long aiTimeText = (aiTimeEnd - aiTime) / 1000000;
                    if (pixelBuffer != null) {
                        Stereo3DRenderer.this.freeInputBuffers.offer(pixelBuffer);
                    }
                    Log.d("Stereo3DRenderer", "CalculateTime AiDepthMap: " + duration + " ms " + Stereo3DRenderer.this.filledOutputBuffers.remainingCapacity() + " " + waitTimeText + " msaitime: " + aiTimeText);
                }
            }
            Stereo3DRenderer.this.isAiRunning.set(false);
        }
    }

    private class AiResultHandling implements Runnable {
        private static final double IMAGE_DIFFERENCE_MULTIPLIER = 100.0d;
        private static final double MAX_SMOOTHING_FACTOR = 1.0d;
        private static final double MIN_SMOOTHING_FACTOR = 0.005d;
        private boolean isFirstFrame;
        private Mat previousSmoothedMat;
        private final byte[] processedDataArray;

        private AiResultHandling() {
            this.processedDataArray = new byte[65536];
            this.isFirstFrame = true;
        }

        /* JADX WARN: Code duplicated, block: B:100:0x0392  */
        /* JADX WARN: Code duplicated, block: B:102:0x039d  */
        /* JADX WARN: Code duplicated, block: B:85:0x0314  */
        /* JADX WARN: Code duplicated, block: B:87:0x0319  */
        /* JADX WARN: Code duplicated, block: B:89:0x031e  */
        /* JADX WARN: Code duplicated, block: B:91:0x0329  */
        /* JADX WARN: Code duplicated, block: B:96:0x0388  */
        /* JADX WARN: Code duplicated, block: B:98:0x038d  */
        @Override // java.lang.Runnable
        public void run() {
            ByteBuffer resultBuffer = Stereo3DRenderer.this.createFlatDepthMap();
            InferenceResult result = null;
            while (!Thread.currentThread().isInterrupted()) {
                long startTime = System.nanoTime();
                long waitTime = System.nanoTime();
                Mat rawMat = null;
                Mat processedMat = null;
                try {
                    result = (InferenceResult) Stereo3DRenderer.this.filledOutputBuffers.take();
                    resultBuffer = (ByteBuffer) Stereo3DRenderer.this.freeSmoothedBuffers.take();
                    waitTime = System.nanoTime();
                    // Só o resultado mais recente interessa; os anteriores voltam para a fila livre.
                    InferenceResult intermediate;
                    while ((intermediate = (InferenceResult) Stereo3DRenderer.this.filledOutputBuffers.poll()) != null) {
                        Stereo3DRenderer.this.freeInputBuffers.offer(result.pixelBuffer);
                        Stereo3DRenderer.this.freeOutputBuffers.offer(result.rawDepthBuffer);
                        result = intermediate;
                    }
                    ByteBuffer rawDepthBuffer = result.rawDepthBuffer;
                    ByteBuffer currentPixelBuffer = result.pixelBuffer;
                    currentPixelBuffer.rewind();
                    double imageDifference = Stereo3DRenderer.this.hasFrameChangedSignificantlyOCV(currentPixelBuffer, Stereo3DRenderer.this.previousPixelBuffer) * IMAGE_DIFFERENCE_MULTIPLIER;
                    rawMat = new Mat(256, 256, CvType.CV_8UC1, rawDepthBuffer);
                    processedMat = new Mat();
                    Core.normalize(rawMat, processedMat, 0.0d, 255.0d, 32);
                    if (this.isFirstFrame) {
                        this.previousSmoothedMat = processedMat.clone();
                        this.isFirstFrame = false;
                    }
                    double smoothing = Math.max(Math.min((10.0d * imageDifference) / ((double) (Stereo3DRenderer.threeDFps * 3.0f)), MAX_SMOOTHING_FACTOR), MIN_SMOOTHING_FACTOR);
                    Mat diff = new Mat();
                    Core.absdiff(processedMat, this.previousSmoothedMat, diff);
                    Core.MinMaxLocResult mmr = Core.minMaxLoc(diff);
                    double thresholdValue = Math.max(MAX_SMOOTHING_FACTOR, mmr.maxVal * (MAX_SMOOTHING_FACTOR - smoothing) * 0.1d);
                    Mat validMask = new Mat();
                    Imgproc.threshold(diff, validMask, thresholdValue, 255.0d, 1);
                    processedMat.copyTo(this.previousSmoothedMat, validMask);
                    Mat blended = new Mat();
                    Core.addWeighted(processedMat, smoothing, this.previousSmoothedMat, MAX_SMOOTHING_FACTOR - smoothing, 0.0d, blended);
                    Mat inverseMask = new Mat();
                    Core.bitwise_not(validMask, inverseMask);
                    blended.copyTo(this.previousSmoothedMat, inverseMask);
                    diff.release();
                    validMask.release();
                    inverseMask.release();
                    blended.release();
                    this.previousSmoothedMat.get(0, 0, this.processedDataArray);
                    rawDepthBuffer.rewind();
                    rawDepthBuffer.put(this.processedDataArray);
                    rawDepthBuffer.rewind();
                    resultBuffer.rewind();
                    resultBuffer.put(rawDepthBuffer);
                    rawDepthBuffer.rewind();
                    resultBuffer.rewind();
                    Stereo3DRenderer.this.latestDepthMap.set(resultBuffer);
                    Stereo3DRenderer.this.previousPixelBuffer.rewind();
                    Stereo3DRenderer.this.previousPixelBuffer.put(currentPixelBuffer);
                } catch (Exception e) {
                    LimeLog.severe("AI exception " + e.getMessage());
                } finally {
                    if (rawMat != null) {
                        rawMat.release();
                    }
                    if (processedMat != null) {
                        processedMat.release();
                    }
                    if (resultBuffer != null) {
                        Stereo3DRenderer.this.freeSmoothedBuffers.offer(resultBuffer);
                    }
                    if (result != null) {
                        Stereo3DRenderer.this.freeInputBuffers.offer(result.pixelBuffer);
                        Stereo3DRenderer.this.freeOutputBuffers.offer(result.rawDepthBuffer);
                    }
                    long duration = (System.nanoTime() - startTime) / 1000000;
                    long waitTimeText = (waitTime - startTime) / 1000000;
                    Log.d("Stereo3DRenderer", "CalculateTime AiResult:    " + duration + " ms " + Stereo3DRenderer.this.freeOutputBuffers.remainingCapacity() + " " + waitTimeText + " ms ");
                }
            }
            Stereo3DRenderer.this.isAiResultHandlingRunning.set(false);
        }
    }
}
