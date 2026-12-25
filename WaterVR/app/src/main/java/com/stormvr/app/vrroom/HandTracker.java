package com.stormvr.app.vrroom;

import com.stormvr.app.util.KtDefaults;

import android.content.Context;
import android.graphics.Bitmap;
import android.media.Image;
import android.os.Process;
import android.util.Log;
import com.google.mediapipe.framework.image.BitmapImageBuilder;
import com.google.mediapipe.framework.image.MPImage;
import com.google.mediapipe.tasks.components.containers.Category;
import com.google.mediapipe.tasks.components.containers.Landmark;
import com.google.mediapipe.tasks.components.containers.NormalizedLandmark;
import com.google.mediapipe.tasks.core.BaseOptions;
import com.google.mediapipe.tasks.core.Delegate;
import com.google.mediapipe.tasks.vision.core.RunningMode;
import com.google.mediapipe.tasks.vision.handlandmarker.HandLandmarker;
import com.google.mediapipe.tasks.vision.handlandmarker.HandLandmarkerResult;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.nio.ByteBuffer;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Semaphore;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: HandTracker.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000Ð\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0018\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0014\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u0016\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\u0018\u0000 ¹\u00012\u00020\u0001:\u0006¹\u0001º\u0001»\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\u0002\u0010\nJ\u0012\u0010\u0098\u0001\u001a\u00020\t2\u0007\u0010\u0099\u0001\u001a\u00020\u0012H\u0002J\u0013\u0010\u009a\u0001\u001a\u00020@2\b\u0010\u009b\u0001\u001a\u00030\u008e\u0001H\u0002J\u0012\u0010\u009c\u0001\u001a\u00020\u00142\u0007\u0010\u009d\u0001\u001a\u00020\u0014H\u0002J\u0013\u0010\u009e\u0001\u001a\u00020\u00142\b\u0010\u009f\u0001\u001a\u00030 \u0001H\u0002J\u0012\u0010¡\u0001\u001a\u00020\u00182\u0007\u0010¢\u0001\u001a\u00020\u001bH\u0002J\u0012\u0010£\u0001\u001a\u00020\u00182\u0007\u0010¢\u0001\u001a\u00020\u001bH\u0002J\u000b\u0010¤\u0001\u001a\u0004\u0018\u00010@H\u0002J\u001e\u0010¥\u0001\u001a\u00030¦\u00012\b\u0010§\u0001\u001a\u00030¨\u00012\b\u0010©\u0001\u001a\u00030¨\u0001H\u0002J\u0007\u0010ª\u0001\u001a\u00020\bJ\u001e\u0010«\u0001\u001a\u00030¦\u00012\b\u0010§\u0001\u001a\u00030 \u00012\b\u0010©\u0001\u001a\u00030 \u0001H\u0002J\u0013\u0010¬\u0001\u001a\u00020\u00142\b\u0010\u009f\u0001\u001a\u00030 \u0001H\u0002J\u001e\u0010\u00ad\u0001\u001a\u00030¦\u00012\b\u0010§\u0001\u001a\u00030 \u00012\b\u0010©\u0001\u001a\u00030 \u0001H\u0002J\u000b\u0010®\u0001\u001a\u0004\u0018\u00010XH\u0002J\u001e\u0010¯\u0001\u001a\u00030¦\u00012\b\u0010§\u0001\u001a\u00030 \u00012\b\u0010©\u0001\u001a\u00030 \u0001H\u0002J\u0012\u0010°\u0001\u001a\u00020\t2\u0007\u0010¢\u0001\u001a\u00020\u001bH\u0002J\u0012\u0010±\u0001\u001a\u00020\t2\u0007\u0010¢\u0001\u001a\u00020\u001bH\u0002J\t\u0010²\u0001\u001a\u00020\tH\u0002J\t\u0010³\u0001\u001a\u00020\tH\u0002J\u0007\u0010´\u0001\u001a\u00020\tJ\u0007\u0010µ\u0001\u001a\u00020\tJ\u001c\u0010¶\u0001\u001a\u00020\t2\u0013\u0010·\u0001\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\t0\u0007J\u0007\u0010¸\u0001\u001a\u00020\u0010R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001aX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u001cR\u000e\u0010\u001d\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u001e\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u001a\u0010#\u001a\u00020\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\u000e\u0010(\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010*\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\u000e\u0010/\u001a\u000200X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00102\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00103\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00104\u001a\u000205X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00106\u001a\u000205X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00107\u001a\u000205X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00108\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00109\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010:\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010;\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010<\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010=\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010>\u001a\u000205X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010?\u001a\u0004\u0018\u00010@X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010A\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bB\u0010,\"\u0004\bC\u0010.R\u001a\u0010D\u001a\u00020\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bE\u0010%\"\u0004\bF\u0010'R\u001a\u0010G\u001a\u00020\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010KR\u000e\u0010L\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010M\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010N\u001a\u000205X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010O\u001a\u00020PX\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010Q\u001a\u0004\u0018\u00010RX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bS\u0010T\"\u0004\bU\u0010VR\u0010\u0010W\u001a\u0004\u0018\u00010XX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010Y\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010Z\u001a\b\u0012\u0004\u0012\u00020[0\u001aX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\\R\u000e\u0010]\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010^\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010_\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010`\u001a\u000205X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010a\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010b\u001a\b\u0012\u0004\u0012\u0002050\u001aX\u0082\u0004¢\u0006\u0004\n\u0002\u0010cR\u0016\u0010d\u001a\b\u0012\u0004\u0012\u0002050\u001aX\u0082\u0004¢\u0006\u0004\n\u0002\u0010cR\u000e\u0010e\u001a\u000205X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010f\u001a\b\u0012\u0004\u0012\u00020g0\u001aX\u0082\u0004¢\u0006\u0004\n\u0002\u0010hR\u000e\u0010i\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010j\u001a\u00020\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bk\u0010%\"\u0004\bl\u0010'R\u001a\u0010m\u001a\u00020\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bn\u0010%\"\u0004\bo\u0010'R\u000e\u0010p\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010q\u001a\u000205X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010r\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bs\u0010 \"\u0004\bt\u0010\"R\u000e\u0010u\u001a\u000205X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010v\u001a\b\u0012\u0004\u0012\u0002000\u001aX\u0082\u0004¢\u0006\u0004\n\u0002\u0010wR\u000e\u0010x\u001a\u000205X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010y\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010z\u001a\u000205X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010{\u001a\u00020|X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010}\u001a\b\u0012\u0004\u0012\u00020~0\u001aX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u007fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010\u0080\u0001\u001a\t\u0012\u0005\u0012\u00030\u0081\u00010\u001aX\u0082\u0004¢\u0006\u0005\n\u0003\u0010\u0082\u0001R\u001d\u0010\u0083\u0001\u001a\u00020\bX\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0084\u0001\u0010,\"\u0005\b\u0085\u0001\u0010.R\u000f\u0010\u0086\u0001\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000f\u0010\u0087\u0001\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010\u0088\u0001\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u001d\u0010\u0089\u0001\u001a\u00020\u0014X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u008a\u0001\u0010%\"\u0005\b\u008b\u0001\u0010'R\u000f\u0010\u008c\u0001\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u008d\u0001\u001a\u0005\u0018\u00010\u008e\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u008f\u0001\u001a\u0005\u0018\u00010\u0090\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010\u0091\u0001\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0017\u0010\u0092\u0001\u001a\b\u0012\u0004\u0012\u0002050\u001aX\u0082\u0004¢\u0006\u0004\n\u0002\u0010cR\u001d\u0010\u0093\u0001\u001a\u00020\u0014X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0094\u0001\u0010%\"\u0005\b\u0095\u0001\u0010'R\u0017\u0010\u0096\u0001\u001a\b\u0012\u0004\u0012\u0002000\u001aX\u0082\u0004¢\u0006\u0004\n\u0002\u0010wR\u000f\u0010\u0097\u0001\u001a\u000205X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006¼\u0001"}, d2 = {"Lcom/stormvr/app/vrroom/HandTracker;", "", "ctx", "Landroid/content/Context;", "st", "Lcom/stormvr/app/vrroom/VrState;", "onMessage", "Lkotlin/Function1;", "", "", "(Landroid/content/Context;Lcom/stormvr/app/vrroom/VrState;Lkotlin/jvm/functions/Function1;)V", "active", "", "argb", "", "autoHalf", "", "avg0", "", "benchN", "", "benchPhase", "benchSum", "bmp", "Landroid/graphics/Bitmap;", "buffers", "", "Lcom/stormvr/app/vrroom/HandTracker$Job;", "[Lcom/stormvr/app/vrroom/HandTracker$Job;", "builtHands", "busy", "getBusy", "()Z", "setBusy", "(Z)V", "camFps", "getCamFps", "()I", "setCamFps", "(I)V", "closingS", "conf", "delegateName", "getDelegateName", "()Ljava/lang/String;", "setDelegateName", "(Ljava/lang/String;)V", "dotFilter", "Lcom/stormvr/app/vrroom/OneEuro;", "dotInit", "dotLastNs", "dotLastSeenNs", "dotPrev", "", "dotPts", "dotVel", "dueNs", "errorShown", "flipHold", "fpsCnt", "fpsT", "fromAssets", "labEv", "landmarker", "Lcom/google/mediapipe/tasks/vision/handlandmarker/HandLandmarker;", "lastError", "getLastError", "setLastError", "lastHands", "getLastHands", "setLastHands", "lastMs", "getLastMs", "()J", "setLastMs", "(J)V", "lastSeenNs", "lastTsMs", "lastZc", "lastZcT", "", "latest", "Lcom/stormvr/app/vrroom/HandsFrame;", "getLatest", "()Lcom/stormvr/app/vrroom/HandsFrame;", "setLatest", "(Lcom/stormvr/app/vrroom/HandsFrame;)V", "modelBuf", "Ljava/nio/ByteBuffer;", "offCount", "palmG", "Lcom/stormvr/app/vrroom/PalmPinky;", "[Lcom/stormvr/app/vrroom/PalmPinky;", "palmOut", "pend", "phase", "pinchMin", "pinchState", "prevPts", "[[F", "prevRootF", "prevT", "priors", "Lcom/stormvr/app/vrroom/HandPrior;", "[Lcom/stormvr/app/vrroom/HandPrior;", "proc", "procFps", "getProcFps", "setProcFps", "processed", "getProcessed", "setProcessed", "qLock", "ratioOut", "ready", "getReady", "setReady", "relTmp", "rootF", "[Lcom/stormvr/app/vrroom/OneEuro;", "rootTmp", "running", "rvF", "sem", "Ljava/util/concurrent/Semaphore;", "simple", "Lcom/stormvr/app/vrroom/SimpleHand;", "[Lcom/stormvr/app/vrroom/SimpleHand;", "stab", "Lcom/stormvr/app/vrroom/HandStabilizer;", "[Lcom/stormvr/app/vrroom/HandStabilizer;", "stage", "getStage", "setStage", "startNs", "subCnt", "subT", "submitted", "getSubmitted", "setSubmitted", "swapVotes", "switchTo", "Lcom/google/mediapipe/tasks/core/Delegate;", "thread", "Ljava/lang/Thread;", "usingGpu", "vel", "wantHands", "getWantHands", "setWantHands", "zF", "zTmp", "autoTune", "avg", "buildLandmarker", "delegate", "c8", "x", "contSlot", "d", "Lcom/stormvr/app/vrroom/HandTracker$Det;", "convert", "j", "convertHalf", "createLandmarker", "dist3", "", "a", "Lcom/google/mediapipe/tasks/components/containers/Landmark;", "b", "info", "iou", "labelSlot", "landmarkGap", "modelBuffer", "overlapMin", "process", "processDots", "rebuild", "run", "start", "stop", "submit", "fill", "wantsFrame", "Companion", "Det", "Job", "app_arcoreDebug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class HandTracker {
    private static final float HAND_SIZE_SCALE = 1.0f;
    private static final String MODEL_FILE = "hand_landmarker.task";
    private static final String MODEL_URL = "https://storage.googleapis.com/mediapipe-models/hand_landmarker/hand_landmarker/float16/1/hand_landmarker.task";
    private static final float PINCH_ON = 0.4f;
    private static final float PINCH_REL_MAX = 0.58f;
    private static final float PINCH_REL_MIN = 0.46f;
    private static final boolean USE_GPU = true;
    private final boolean[] active;
    private int[] argb;
    private volatile boolean autoHalf;
    private long avg0;
    private int benchN;
    private int benchPhase;
    private long benchSum;
    private Bitmap bmp;
    private final Job[] buffers;
    private int builtHands;
    private volatile boolean busy;
    private volatile int camFps;
    private final boolean[] closingS;
    private final int[] conf;
    private final Context ctx;
    private volatile String delegateName;
    private final OneEuro dotFilter;
    private boolean dotInit;
    private long dotLastNs;
    private long dotLastSeenNs;
    private final float[] dotPrev;
    private final float[] dotPts;
    private final float[] dotVel;
    private volatile long dueNs;
    private volatile boolean errorShown;
    private final int[] flipHold;
    private int fpsCnt;
    private long fpsT;
    private boolean fromAssets;
    private final float[] labEv;
    private HandLandmarker landmarker;
    private volatile String lastError;
    private volatile int lastHands;
    private volatile long lastMs;
    private final TrackHold hold = new TrackHold();
    private long lastTsMs;
    private final float[] lastZc;
    private final long[] lastZcT;
    private volatile HandsFrame latest;
    private ByteBuffer modelBuf;
    private final int[] offCount;
    private final Function1<String, Unit> onMessage;
    private final PalmPinky[] palmG;
    private final boolean[] palmOut;
    private int pend;
    private volatile String phase;
    private final float[] pinchMin;
    private final boolean[] pinchState;
    private final float[][] prevPts;
    private final float[][] prevRootF;
    private final float[] prevT;
    private final HandPrior[] priors;
    private int proc;
    private volatile int procFps;
    private volatile int targetFps;
    private volatile long lastSeenNs;
    private volatile int processed;
    private final Object qLock;
    private final float[] ratioOut;
    private volatile boolean ready;
    private final float[] relTmp;
    private final OneEuro[] rootF;
    private final float[] rootTmp;
    private volatile boolean running;
    private final float[] rvF;
    private final Semaphore sem;
    private final SimpleHand[] simple;
    private final VrState st;
    private final HandStabilizer[] stab;
    private volatile String stage;
    private final long startNs;
    private int subCnt;
    private long subT;
    private volatile int submitted;
    private int swapVotes;
    private Delegate switchTo;
    private Thread thread;
    private boolean usingGpu;
    private final float[][] vel;
    private volatile int wantHands;
    private final OneEuro[] zF;
    private final float[] zTmp;

    /* JADX WARN: Multi-variable type inference failed */
    public HandTracker(Context ctx, VrState st, Function1<? super String, Unit> onMessage) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(st, "st");
        Intrinsics.checkNotNullParameter(onMessage, "onMessage");
        this.ctx = ctx;
        this.st = st;
        this.onMessage = (Function1) onMessage;
        this.buffers = new Job[]{new Job(), new Job()};
        this.qLock = new Object();
        this.proc = -1;
        this.pend = -1;
        this.stage = "aguardando";
        this.delegateName = "?";
        this.lastError = "";
        this.phase = "";
        this.busy = true;
        this.sem = new Semaphore(0);
        this.wantHands = 1;
        this.offCount = new int[2];
        this.pinchMin = new float[2];
        this.conf = new int[2];
        this.argb = new int[0];
        OneEuro[] oneEuroArr = new OneEuro[2];
        for (int i = 0; i < 2; i++) {
            oneEuroArr[i] = new OneEuro(3, 1.6f, 14.0f, 1.0f);
        }
        this.rootF = oneEuroArr;
        HandStabilizer[] handStabilizerArr = new HandStabilizer[2];
        for (int i2 = 0; i2 < 2; i2++) {
            handStabilizerArr[i2] = new HandStabilizer();
        }
        this.stab = handStabilizerArr;
        SimpleHand[] simpleHandArr = new SimpleHand[2];
        for (int i3 = 0; i3 < 2; i3++) {
            simpleHandArr[i3] = new SimpleHand();
        }
        this.simple = simpleHandArr;
        OneEuro[] oneEuroArr2 = new OneEuro[2];
        for (int i4 = 0; i4 < 2; i4++) {
            oneEuroArr2[i4] = new OneEuro(1, 1.2f, 10.0f, 1.0f);
        }
        this.zF = oneEuroArr2;
        this.zTmp = new float[1];
        this.lastZc = new float[2];
        this.lastZcT = new long[2];
        this.rootTmp = new float[3];
        float[][] fArr = new float[2][];
        for (int i5 = 0; i5 < 2; i5++) {
            fArr[i5] = new float[3];
        }
        this.prevRootF = fArr;
        this.relTmp = new float[63];
        HandPrior[] handPriorArr = new HandPrior[2];
        for (int i6 = 0; i6 < 2; i6++) {
            handPriorArr[i6] = new HandPrior();
        }
        this.priors = handPriorArr;
        this.active = new boolean[2];
        this.pinchState = new boolean[2];
        PalmPinky[] palmPinkyArr = new PalmPinky[2];
        for (int i7 = 0; i7 < 2; i7++) {
            palmPinkyArr[i7] = new PalmPinky();
        }
        this.palmG = palmPinkyArr;
        this.palmOut = new boolean[2];
        float[][] fArr2 = new float[2][];
        for (int i8 = 0; i8 < 2; i8++) {
            fArr2[i8] = new float[63];
        }
        this.prevPts = fArr2;
        this.prevT = new float[2];
        float[][] fArr3 = new float[2][];
        for (int i9 = 0; i9 < 2; i9++) {
            fArr3[i9] = new float[3];
        }
        this.vel = fArr3;
        float[] fArr4 = new float[2];
        for (int i10 = 0; i10 < 2; i10++) {
            fArr4[i10] = 1.0f;
        }
        this.ratioOut = fArr4;
        this.startNs = System.nanoTime();
        this.closingS = new boolean[2];
        this.rvF = new float[2];
        this.swapVotes = 12;
        this.labEv = new float[2];
        this.flipHold = new int[2];
        this.dotPts = new float[63];
        this.dotPrev = new float[63];
        this.dotVel = new float[3];
        this.dotFilter = new OneEuro(63, 2.2f, 28.0f, 1.0f);
    }

    /* JADX INFO: compiled from: HandTracker.kt */
    @Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0014\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0010\u0012\n\u0002\b\u0017\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u000e\u0010@\u001a\u00020A2\u0006\u0010B\u001a\u00020CJ\u0018\u0010D\u001a\u00020)2\u0006\u0010E\u001a\u00020F2\u0006\u0010G\u001a\u00020)H\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR\u001a\u0010\f\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u0006\"\u0004\b\u000e\u0010\bR\u001a\u0010\u000f\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0006\"\u0004\b\u0011\u0010\bR\u001a\u0010\u0012\u001a\u00020\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0018\u001a\u00020\u0019¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u001a\u0010\u001c\u001a\u00020\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0015\"\u0004\b\u001e\u0010\u0017R\u001a\u0010\u001f\u001a\u00020 X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u001a\u0010%\u001a\u00020 X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\"\"\u0004\b'\u0010$R\u001a\u0010(\u001a\u00020)X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\u001a\u0010.\u001a\u00020\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u0010\u0015\"\u0004\b0\u0010\u0017R\u001a\u00101\u001a\u00020\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u0010\u0015\"\u0004\b3\u0010\u0017R\u001a\u00104\u001a\u00020)X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b5\u0010+\"\u0004\b6\u0010-R\u001a\u00107\u001a\u00020\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b8\u0010\u0015\"\u0004\b9\u0010\u0017R\u001a\u0010:\u001a\u00020)X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b;\u0010+\"\u0004\b<\u0010-R\u001a\u0010=\u001a\u00020\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b>\u0010\u0015\"\u0004\b?\u0010\u0017¨\u0006H"}, d2 = {"Lcom/stormvr/app/vrroom/HandTracker$Job;", "", "()V", "cx", "", "getCx", "()F", "setCx", "(F)V", "cy", "getCy", "setCy", "fx", "getFx", "setFx", "fy", "getFy", "setFy", "h", "", "getH", "()I", "setH", "(I)V", "pose", "", "getPose", "()[F", "rot", "getRot", "setRot", "submitNs", "", "getSubmitNs", "()J", "setSubmitNs", "(J)V", "tsNs", "getTsNs", "setTsNs", "u", "", "getU", "()[B", "setU", "([B)V", "uvPix", "getUvPix", "setUvPix", "uvRow", "getUvRow", "setUvRow", "v", "getV", "setV", "w", "getW", "setW", "y", "getY", "setY", "yRow", "getYRow", "setYRow", "copyFrom", "", "img", "Landroid/media/Image;", "fill", "b", "Ljava/nio/ByteBuffer;", "arr", "app_arcoreDebug"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Job {
        private float cx;
        private float cy;
        private float fx;
        private float fy;
        private int h;
        private int rot;
        private long submitNs;
        private long tsNs;
        private int uvPix;
        private int uvRow;
        private int w;
        private int yRow;
        private byte[] y = new byte[0];
        private byte[] u = new byte[0];
        private byte[] v = new byte[0];
        private final float[] pose = new float[16];

        public final byte[] getY() {
            return this.y;
        }

        public final void setY(byte[] bArr) {
            Intrinsics.checkNotNullParameter(bArr, "<set-?>");
            this.y = bArr;
        }

        public final byte[] getU() {
            return this.u;
        }

        public final void setU(byte[] bArr) {
            Intrinsics.checkNotNullParameter(bArr, "<set-?>");
            this.u = bArr;
        }

        public final byte[] getV() {
            return this.v;
        }

        public final void setV(byte[] bArr) {
            Intrinsics.checkNotNullParameter(bArr, "<set-?>");
            this.v = bArr;
        }

        public final int getW() {
            return this.w;
        }

        public final void setW(int i) {
            this.w = i;
        }

        public final int getH() {
            return this.h;
        }

        public final void setH(int i) {
            this.h = i;
        }

        public final int getYRow() {
            return this.yRow;
        }

        public final void setYRow(int i) {
            this.yRow = i;
        }

        public final int getUvRow() {
            return this.uvRow;
        }

        public final void setUvRow(int i) {
            this.uvRow = i;
        }

        public final int getUvPix() {
            return this.uvPix;
        }

        public final void setUvPix(int i) {
            this.uvPix = i;
        }

        public final int getRot() {
            return this.rot;
        }

        public final void setRot(int i) {
            this.rot = i;
        }

        public final float[] getPose() {
            return this.pose;
        }

        public final float getCx() {
            return this.cx;
        }

        public final float getCy() {
            return this.cy;
        }

        public final float getFx() {
            return this.fx;
        }

        public final float getFy() {
            return this.fy;
        }

        public final void setCx(float f) {
            this.cx = f;
        }

        public final void setCy(float f) {
            this.cy = f;
        }

        public final void setFx(float f) {
            this.fx = f;
        }

        public final void setFy(float f) {
            this.fy = f;
        }

        public final long getTsNs() {
            return this.tsNs;
        }

        public final void setTsNs(long j) {
            this.tsNs = j;
        }

        public final long getSubmitNs() {
            return this.submitNs;
        }

        public final void setSubmitNs(long j) {
            this.submitNs = j;
        }

        public final void copyFrom(Image img) {
            Intrinsics.checkNotNullParameter(img, "img");
            this.w = img.getWidth();
            this.h = img.getHeight();
            Image.Plane[] p = img.getPlanes();
            this.yRow = p[0].getRowStride();
            this.uvRow = p[1].getRowStride();
            this.uvPix = p[1].getPixelStride();
            ByteBuffer buffer = p[0].getBuffer();
            Intrinsics.checkNotNullExpressionValue(buffer, "getBuffer(...)");
            this.y = fill(buffer, this.y);
            ByteBuffer buffer2 = p[1].getBuffer();
            Intrinsics.checkNotNullExpressionValue(buffer2, "getBuffer(...)");
            this.u = fill(buffer2, this.u);
            ByteBuffer buffer3 = p[2].getBuffer();
            Intrinsics.checkNotNullExpressionValue(buffer3, "getBuffer(...)");
            this.v = fill(buffer3, this.v);
        }

        private final byte[] fill(ByteBuffer b, byte[] arr) {
            b.position(0);
            int n = b.remaining();
            byte[] a = arr.length >= n ? arr : new byte[n];
            b.get(a, 0, n);
            return a;
        }
    }

    public final String getStage() {
        return this.stage;
    }

    public final void setStage(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.stage = str;
    }

    public final String getDelegateName() {
        return this.delegateName;
    }

    public final void setDelegateName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.delegateName = str;
    }

    public final int getSubmitted() {
        return this.submitted;
    }

    public final void setSubmitted(int i) {
        this.submitted = i;
    }

    public final int getProcessed() {
        return this.processed;
    }

    public final void setProcessed(int i) {
        this.processed = i;
    }

    public final long getLastMs() {
        return this.lastMs;
    }

    public final void setLastMs(long j) {
        this.lastMs = j;
    }

    public final int getLastHands() {
        return this.lastHands;
    }

    public final void setLastHands(int i) {
        this.lastHands = i;
    }

    public final String getLastError() {
        return this.lastError;
    }

    public final void setLastError(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.lastError = str;
    }

    /** Leituras por segundo pedidas agora, já com calor e economia. */
    int getTargetFps() {
        return this.targetFps;
    }

    public final int getProcFps() {
        return this.procFps;
    }

    public final void setProcFps(int i) {
        this.procFps = i;
    }

    public final int getCamFps() {
        return this.camFps;
    }

    public final void setCamFps(int i) {
        this.camFps = i;
    }

    public final String info() {
        String str = this.stage;
        String str2 = this.delegateName;
        String str3 = "";
        String str4 = (this.st.getHandHalfRes() || this.autoHalf || this.st.lightTrack) ? " ½res" : "";
        int i = this.lastHands;
        int i2 = this.builtHands;
        int i3 = this.procFps;
        int i4 = this.camFps;
        long j = this.lastMs;
        int i5 = this.submitted;
        if (this.lastError.length() > 0) {
            str3 = " | erro: " + this.lastError;
        }
        return "modelo: " + str + " [" + str2 + str4 + "] | mãos: " + i + "/" + i2 + " | " + i3 + "/" + i4 + " fps | " + j + " ms | enviados: " + i5 + str3;
    }

    public final boolean getReady() {
        return this.ready;
    }

    public final void setReady(boolean z) {
        this.ready = z;
    }

    public final boolean getBusy() {
        return this.busy;
    }

    public final void setBusy(boolean z) {
        this.busy = z;
    }

    public final HandsFrame getLatest() {
        return this.latest;
    }

    public final void setLatest(HandsFrame handsFrame) {
        this.latest = handsFrame;
    }

    public final int getWantHands() {
        return this.wantHands;
    }

    private final HandEdge edge = new HandEdge();
    private final boolean[] partial = new boolean[2];

    /** Parte da mão está fora da imagem? */
    final boolean isPartial(int hand) {
        return this.partial[hand];
    }

    private final HandStill handStill = new HandStill();
    private volatile boolean still;

    final boolean isStill() {
        return this.still;
    }

    public final void setWantHands(int i) {
        this.wantHands = i;
    }

    public final void start() {
        if (this.running) {
            return;
        }
        this.sem.drainPermits();
        synchronized (this.qLock) {
            this.pend = -1;
            this.proc = -1;
            Unit unit = Unit.INSTANCE;
        }
        this.errorShown = false;
        this.lastError = "";
        this.running = true;
        this.ready = false;
        this.busy = true;
        Thread it = new Thread(new Runnable() { // from class: com.stormvr.app.vrroom.HandTracker$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                HandTracker.start$lambda$1(HandTracker.this);
            }
        }, "hand-tracker");
        it.start();
        this.thread = it;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void start$lambda$1(HandTracker this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.run();
    }

    public final void stop() {
        this.running = false;
        this.sem.release();
        try {
            Thread thread = this.thread;
            if (thread != null) {
                thread.join(RadialController.LOST_CLOSE_MS);
            }
        } catch (Exception e) {
        }
        this.thread = null;
        this.ready = false;
        this.latest = null;
    }

    public final boolean wantsFrame() {
        return this.running && this.ready && System.nanoTime() >= this.dueNs - 36000000;
    }

    public final void submit(Function1<? super Job, Unit> fill) {
        int target;
        Intrinsics.checkNotNullParameter(fill, "fill");
        synchronized (this.qLock) {
            if (this.pend >= 0) {
                target = this.pend;
            } else {
                target = this.proc == 0 ? 1 : 0;
            }
            fill.invoke(this.buffers[target]);
            this.pend = target;
            Unit unit = Unit.INSTANCE;
        }
        this.submitted++;
        this.subCnt++;
        long tc = System.nanoTime();
        if (tc - this.subT > 1000000000) {
            this.camFps = this.subCnt;
            this.subCnt = 0;
            this.subT = tc;
        }
        this.sem.drainPermits();
        this.sem.release();
    }

    /* JADX WARN: Code duplicated, block: B:145:0x00ec A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:170:0x022a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:171:0x021f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:172:0x0222 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:173:0x0216 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:40:0x00be A[Catch: all -> 0x0244, TryCatch #1 {all -> 0x0244, blocks: (B:7:0x0016, B:9:0x001d, B:11:0x0025, B:20:0x0045, B:22:0x004c, B:25:0x0054, B:26:0x0070, B:27:0x007b, B:29:0x007f, B:32:0x00a1, B:36:0x00aa, B:38:0x00ba, B:42:0x00c9, B:44:0x00d7, B:46:0x00db, B:47:0x00dd, B:50:0x00e7, B:94:0x0202, B:95:0x0204, B:98:0x020b, B:99:0x020c, B:101:0x0214, B:102:0x0215, B:67:0x0149, B:70:0x015b, B:79:0x01b0, B:84:0x01bf, B:86:0x01c6, B:88:0x01ca, B:90:0x01ce, B:93:0x01e2, B:106:0x021d, B:107:0x021e, B:40:0x00be, B:21:0x0048, B:97:0x0207, B:49:0x00df), top: B:144:0x0016, inners: #10, #12 }] */
    /* JADX WARN: Code duplicated, block: B:42:0x00c9 A[Catch: all -> 0x0244, TryCatch #1 {all -> 0x0244, blocks: (B:7:0x0016, B:9:0x001d, B:11:0x0025, B:20:0x0045, B:22:0x004c, B:25:0x0054, B:26:0x0070, B:27:0x007b, B:29:0x007f, B:32:0x00a1, B:36:0x00aa, B:38:0x00ba, B:42:0x00c9, B:44:0x00d7, B:46:0x00db, B:47:0x00dd, B:50:0x00e7, B:94:0x0202, B:95:0x0204, B:98:0x020b, B:99:0x020c, B:101:0x0214, B:102:0x0215, B:67:0x0149, B:70:0x015b, B:79:0x01b0, B:84:0x01bf, B:86:0x01c6, B:88:0x01ca, B:90:0x01ce, B:93:0x01e2, B:106:0x021d, B:107:0x021e, B:40:0x00be, B:21:0x0048, B:97:0x0207, B:49:0x00df), top: B:144:0x0016, inners: #10, #12 }] */
    /* JADX WARN: Code duplicated, block: B:44:0x00d7 A[Catch: all -> 0x0244, TryCatch #1 {all -> 0x0244, blocks: (B:7:0x0016, B:9:0x001d, B:11:0x0025, B:20:0x0045, B:22:0x004c, B:25:0x0054, B:26:0x0070, B:27:0x007b, B:29:0x007f, B:32:0x00a1, B:36:0x00aa, B:38:0x00ba, B:42:0x00c9, B:44:0x00d7, B:46:0x00db, B:47:0x00dd, B:50:0x00e7, B:94:0x0202, B:95:0x0204, B:98:0x020b, B:99:0x020c, B:101:0x0214, B:102:0x0215, B:67:0x0149, B:70:0x015b, B:79:0x01b0, B:84:0x01bf, B:86:0x01c6, B:88:0x01ca, B:90:0x01ce, B:93:0x01e2, B:106:0x021d, B:107:0x021e, B:40:0x00be, B:21:0x0048, B:97:0x0207, B:49:0x00df), top: B:144:0x0016, inners: #10, #12 }] */
    /* JADX WARN: Code duplicated, block: B:46:0x00db A[Catch: all -> 0x0244, TryCatch #1 {all -> 0x0244, blocks: (B:7:0x0016, B:9:0x001d, B:11:0x0025, B:20:0x0045, B:22:0x004c, B:25:0x0054, B:26:0x0070, B:27:0x007b, B:29:0x007f, B:32:0x00a1, B:36:0x00aa, B:38:0x00ba, B:42:0x00c9, B:44:0x00d7, B:46:0x00db, B:47:0x00dd, B:50:0x00e7, B:94:0x0202, B:95:0x0204, B:98:0x020b, B:99:0x020c, B:101:0x0214, B:102:0x0215, B:67:0x0149, B:70:0x015b, B:79:0x01b0, B:84:0x01bf, B:86:0x01c6, B:88:0x01ca, B:90:0x01ce, B:93:0x01e2, B:106:0x021d, B:107:0x021e, B:40:0x00be, B:21:0x0048, B:97:0x0207, B:49:0x00df), top: B:144:0x0016, inners: #10, #12 }] */
    /* JADX WARN: Code duplicated, block: B:48:0x00de  */
    /* JADX WARN: Code duplicated, block: B:57:0x011d A[Catch: all -> 0x0143, TryCatch #0 {all -> 0x0143, blocks: (B:55:0x00ff, B:57:0x011d, B:58:0x0125, B:60:0x0137), top: B:142:0x00ff }] */
    /* JADX WARN: Code duplicated, block: B:60:0x0137 A[Catch: all -> 0x0143, TRY_LEAVE, TryCatch #0 {all -> 0x0143, blocks: (B:55:0x00ff, B:57:0x011d, B:58:0x0125, B:60:0x0137), top: B:142:0x00ff }] */
    /* JADX WARN: Code duplicated, block: B:96:0x0205  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v46, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v48, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private final void run() {
        try {
            Process.setThreadPriority(-4);
        } catch (Throwable ignored) {
        }
        this.st.setHandState(1);
        this.stage = "baixando/carregando…";
        int consecutiveErrors = 0;
        try {
            HandLandmarker lm = createLandmarker();
            if (lm == null && this.st.getHandSource() != 1) {
                this.st.setHandState(0);
                this.running = false;
                return;
            }
            if (lm != null) {
                this.landmarker = lm;
            } else {
                this.builtHands = this.wantHands;
            }
            this.stage = "pronto";
            for (int h = 0; h < 2; h++) {
                this.rootF[h].reset();
                this.stab[h].reset();
                this.simple[h].reset();
                this.active[h] = false;
            }
            this.ready = true;
            this.busy = false;
            this.st.setHandState(2);
            this.lastSeenNs = System.nanoTime();
            long lastProcNs = 0;
            boolean rested = false;
            while (this.running) {
                if (this.st.handsRest) {
                    // Adiar o próximo quadro também poupa a cópia e a redução da imagem da câmera.
                    rested = true;
                    long now = System.nanoTime();
                    this.dueNs = now + 500000000L;
                    this.lastSeenNs = now;
                    this.procFps = 0;
                    this.fpsCnt = 0;
                    this.fpsT = now;
                    this.still = false;
                    this.handStill.reset();
                    this.st.setHandState(2);
                    try {
                        Thread.sleep(50L);
                    } catch (InterruptedException ignored) {
                        break;
                    }
                    continue;
                }
                if (rested) {
                    rested = false;
                    // A imagem que ficou na fila é de antes do descanso.
                    this.sem.drainPermits();
                    synchronized (this.qLock) {
                        this.pend = -1;
                    }
                    for (int h = 0; h < 2; h++) {
                        this.rootF[h].reset();
                        this.stab[h].reset();
                        this.simple[h].reset();
                        this.active[h] = false;
                    }
                    lastProcNs = 0;
                }
                long quietMs = (System.nanoTime() - this.lastSeenNs) / 1000000;
                int targetFps = RangesKt.coerceIn(HandPace.fps(ThermalGovernor.handFps(ThermalGovernor.handFps(this.st.getHandMaxFps(), this.st.handHeatCap), this.st.lightTrack ? ThermalGovernor.LIGHT_HAND_FPS : 0), this.st.handSaver, quietMs), 10, 120);
                targetFps = HandStill.fps(targetFps, this.st.stillSaver && !this.st.handsNeeded, this.still);
                this.targetFps = targetFps;
                long gapNs = 1000000000L / targetFps;
                long waitNs = gapNs - (System.nanoTime() - lastProcNs);
                if (waitNs > 1000000) {
                    try {
                        Thread.sleep(waitNs / 1000000);
                    } catch (InterruptedException ignored) {
                        break;
                    }
                }
                lastProcNs = System.nanoTime();
                this.dueNs = lastProcNs + gapNs;
                if (this.builtHands != this.wantHands || this.switchTo != null) {
                    this.busy = true;
                    rebuild();
                    this.busy = false;
                    if (!this.running) {
                        break;
                    }
                }
                if (!this.sem.tryAcquire(200L, TimeUnit.MILLISECONDS)) {
                    continue;
                }
                if (!this.running) {
                    break;
                }
                int i;
                synchronized (this.qLock) {
                    i = this.pend;
                    this.pend = -1;
                    this.proc = i;
                }
                if (i < 0) {
                    continue;
                }
                try {
                    long t0 = System.nanoTime();
                    process(this.buffers[i]);
                    this.lastMs = (System.nanoTime() - t0) / 1000000;
                    this.processed++;
                    consecutiveErrors = 0;
                    this.fpsCnt++;
                    long tn = System.nanoTime();
                    if (tn - this.fpsT > 1000000000) {
                        this.procFps = this.fpsCnt;
                        this.fpsCnt = 0;
                        this.fpsT = tn;
                    }
                    this.benchSum += this.lastMs;
                    this.benchN++;
                    if (this.benchN >= 40) {
                        autoTune(this.benchSum / ((long) this.benchN));
                    }
                } catch (Throwable e) {
                    String message = e.getMessage() == null ? "" : e.getMessage();
                    this.lastError = "[" + this.phase + "] " + e.getClass().getSimpleName() + " " + message;
                    Log.e("VRRoom", "erro nas mãos na fase " + this.phase, e);
                    consecutiveErrors++;
                    if (this.usingGpu && consecutiveErrors >= 2) {
                        // Dois erros seguidos na GPU: recria o detector na CPU.
                        try {
                            HandLandmarker old = this.landmarker;
                            if (old != null) {
                                old.close();
                            }
                        } catch (Throwable ignored) {
                        }
                        this.usingGpu = false;
                        this.delegateName = "CPU (fallback)";
                        HandLandmarker cpu;
                        try {
                            cpu = buildLandmarker(Delegate.CPU);
                        } catch (Throwable ignored) {
                            cpu = null;
                        }
                        this.landmarker = cpu;
                        consecutiveErrors = 0;
                        if (this.landmarker == null) {
                            this.running = false;
                        }
                    }
                    if (!this.errorShown) {
                        this.errorShown = true;
                        this.onMessage.invoke("Erro no rastreamento de mãos: " + e.getClass().getSimpleName() + " " + message);
                    }
                }
                synchronized (this.qLock) {
                    this.proc = -1;
                }
                this.busy = false;
            }
        } catch (Throwable e) {
            this.stage = "FALHA: " + e.getClass().getSimpleName();
            String message = e.getMessage() == null ? "" : e.getMessage();
            this.lastError = e.getClass().getSimpleName() + " " + message;
            this.onMessage.invoke("Rastreamento de mãos não iniciou: " + e.getClass().getSimpleName() + " " + message);
        } finally {
            try {
                HandLandmarker last = this.landmarker;
                if (last != null) {
                    last.close();
                }
            } catch (Exception ignored) {
            }
            this.landmarker = null;
            this.ready = false;
            this.running = false;
            this.st.setHandState(0);
        }
    }

    private final ByteBuffer modelBuffer() {
        try {
            File f = new File(this.ctx.getFilesDir(), MODEL_FILE);
            if (!f.exists() || f.length() <= 1000000) {
                try {
                    this.onMessage.invoke("Baixando o modelo de mãos (~8 MB), só na primeira vez…");
                    File tmp = new File(this.ctx.getFilesDir(), "hand_landmarker.task.part");
                    URLConnection uRLConnectionOpenConnection = new URL(MODEL_URL).openConnection();
                    Intrinsics.checkNotNull(uRLConnectionOpenConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
                    HttpURLConnection c = (HttpURLConnection) uRLConnectionOpenConnection;
                    c.setConnectTimeout(15000);
                    c.setReadTimeout(30000);
                    InputStream inputStream = c.getInputStream();
                    try {
                        InputStream i = inputStream;
                        FileOutputStream fileOutputStream = new FileOutputStream(tmp);
                        try {
                            FileOutputStream o = fileOutputStream;
                            Intrinsics.checkNotNull(i);
                            KtDefaults.copyTo(i, o, 0, 2, null);
                            CloseableKt.closeFinally(fileOutputStream, null);
                        } catch (Throwable th) {
                            try {
                                throw th;
                            } catch (Throwable th2) {
                                CloseableKt.closeFinally(fileOutputStream, th);
                                throw th2;
                            }
                        }
                    } catch (Throwable th3) {
                        try {
                            throw th3;
                        } catch (Throwable th4) {
                            CloseableKt.closeFinally(inputStream, th3);
                            throw th4;
                        }
                    }
                    CloseableKt.closeFinally(inputStream, null);
                    if (tmp.length() < 1000000) {
                        throw new RuntimeException("arquivo incompleto");
                    }
                    tmp.renameTo(f);
                } catch (Exception e) {
                    this.stage = "FALHA no download";
                    String simpleName = e.getClass().getSimpleName();
                    String message = e.getMessage();
                    if (message == null) {
                        message = "";
                    }
                    this.lastError = simpleName + " " + message;
                    this.onMessage.invoke("Não consegui baixar o modelo de mãos. Coloque o arquivo hand_landmarker.task em app/src/main/assets/ (veja o LEIA-ME.txt).");
                    return null;
                }
            }
            FileInputStream fileInputStream = new FileInputStream(f);
            try {
                FileInputStream fis = fileInputStream;
                MappedByteBuffer map = fis.getChannel().map(FileChannel.MapMode.READ_ONLY, 0L, f.length());
                CloseableKt.closeFinally(fileInputStream, null);
                return map;
            } catch (Throwable th5) {
                try {
                    throw th5;
                } catch (Throwable th6) {
                    CloseableKt.closeFinally(fileInputStream, th5);
                    throw th6;
                }
            }
        } catch (java.io.IOException verificada) {
            throw KtDefaults.sneaky(verificada);
        }
    }

    private final HandLandmarker buildLandmarker(Delegate delegate) {
        BaseOptions.Builder bb = BaseOptions.builder();
        if (this.fromAssets) {
            bb.setModelAssetPath(MODEL_FILE);
        } else {
            ByteBuffer byteBuffer = this.modelBuf;
            Intrinsics.checkNotNull(byteBuffer);
            bb.setModelAssetBuffer(byteBuffer);
        }
        BaseOptions base = bb.setDelegate(delegate).build();
        float detConf = RangesKt.coerceIn(this.st.getHandDetectConf() / 100.0f, 0.2f, 0.8f);
        HandLandmarker.HandLandmarkerOptions opts = HandLandmarker.HandLandmarkerOptions.builder().setBaseOptions(base).setNumHands(Integer.valueOf(this.wantHands)).setMinHandDetectionConfidence(Float.valueOf(detConf)).setMinHandPresenceConfidence(Float.valueOf(detConf)).setMinTrackingConfidence(Float.valueOf(detConf)).setRunningMode(RunningMode.VIDEO).build();
        HandLandmarker lmk = HandLandmarker.createFromOptions(this.ctx, opts);
        this.builtHands = this.wantHands;
        Intrinsics.checkNotNull(lmk);
        return lmk;
    }

    private final void rebuild() {
        Delegate target = this.switchTo;
        if (target == null) {
            target = this.usingGpu ? Delegate.GPU : Delegate.CPU;
        }
        try {
            HandLandmarker handLandmarker = this.landmarker;
            if (handLandmarker != null) {
                handLandmarker.close();
            }
        } catch (Throwable th) {
        }
        this.landmarker = null;
        try {
            this.landmarker = buildLandmarker(target);
            this.usingGpu = target == Delegate.GPU;
            this.delegateName = this.usingGpu ? "GPU" : "CPU";
        } catch (Throwable th2) {
            try {
                this.landmarker = buildLandmarker(Delegate.CPU);
                this.usingGpu = false;
                this.delegateName = "CPU";
            } catch (Throwable t) {
                String simpleName = t.getClass().getSimpleName();
                String message = t.getMessage();
                if (message == null) {
                    message = "";
                }
                this.lastError = "[rebuild] " + simpleName + " " + message;
                this.running = false;
            }
        }
        this.switchTo = null;
        for (int h = 0; h < 2; h++) {
            this.rootF[h].reset();
            this.stab[h].reset();
            this.simple[h].reset();
            this.active[h] = false;
            this.conf[h] = 0;
            this.pinchState[h] = false;
        }
        this.benchSum = 0L;
        this.benchN = 0;
    }

    private final void autoTune(long avg) {
        this.benchSum = 0L;
        this.benchN = 0;
        switch (this.benchPhase) {
            case 0:
                this.avg0 = avg;
                if (avg > 60) {
                    this.switchTo = this.usingGpu ? Delegate.CPU : Delegate.GPU;
                    this.benchPhase = 1;
                } else {
                    this.benchPhase = 3;
                }
                break;
            case 1:
                this.benchPhase = 3;
                if (avg >= this.avg0 * 0.85f) {
                    this.switchTo = this.usingGpu ? Delegate.CPU : Delegate.GPU;
                }
                break;
            default:
                if (this.st.getHandAutoRes() && avg > 30 && !this.autoHalf && !this.st.getHandHalfRes()) {
                    this.autoHalf = true;
                    break;
                }
                break;
        }
    }

    private final HandLandmarker createLandmarker() {
        boolean z;
        try {
            this.ctx.getAssets().open(MODEL_FILE).close();
            z = true;
        } catch (Exception e) {
            z = false;
        }
        this.fromAssets = z;
        if (!this.fromAssets) {
            ByteBuffer byteBufferModelBuffer = modelBuffer();
            if (byteBufferModelBuffer == null) {
                return null;
            }
            this.modelBuf = byteBufferModelBuffer;
        }
        try {
            HandLandmarker l = buildLandmarker(Delegate.GPU);
            this.usingGpu = true;
            this.delegateName = "GPU";
            return l;
        } catch (Throwable th) {
            try {
                this.usingGpu = false;
                this.delegateName = "CPU";
                return buildLandmarker(Delegate.CPU);
            } catch (Throwable e2) {
                this.stage = "FALHA ao criar";
                String simpleName = e2.getClass().getSimpleName();
                String message = e2.getMessage();
                if (message == null) {
                    message = "";
                }
                this.lastError = simpleName + " " + message;
                Function1<String, Unit> function1 = this.onMessage;
                String simpleName2 = e2.getClass().getSimpleName();
                String message2 = e2.getMessage();
                function1.invoke("Falha ao iniciar o rastreamento de mãos: " + simpleName2 + " " + (message2 != null ? message2 : ""));
                return null;
            }
        }
    }

    private final int c8(int x) {
        if (x < 0) {
            return 0;
        }
        if (x > 255) {
            return 255;
        }
        return x;
    }

    private final Bitmap convert(Job j) {
        int ow;
        int i;
        int d;
        int d2;
        int w = j.getW();
        int h = j.getH();
        int yy = j.getRot();
        switch (yy) {
            case 90 /* 90 */:
            case 270:
                ow = h;
                break;
            default:
                ow = w;
                break;
        }
        switch (yy) {
            case 90 /* 90 */:
            case 270:
                i = w;
                break;
            default:
                i = h;
                break;
        }
        int oh = i;
        if (this.argb.length != ow * oh) {
            this.argb = new int[ow * oh];
        }
        int[] out = this.argb;
        byte[] yArr = j.getY();
        byte[] uArr = j.getU();
        byte[] vArr = j.getV();
        int gv = uArr.length - 1;
        int rv = vArr.length - 1;
        int uvPix = j.getUvPix();
        int sy = 0;
        while (sy < h) {
            int yBase = j.getYRow() * sy;
            int uvBase = (sy >> 1) * j.getUvRow();
            switch (yy) {
                case 90 /* 90 */:
                    int d3 = h - 1;
                    d = d3 - sy;
                    d2 = ow;
                    break;
                case 180 /* 180 */:
                    int d4 = h - 1;
                    d = ((d4 - sy) * ow) + (w - 1);
                    d2 = -1;
                    break;
                case 270:
                    int d5 = w - 1;
                    d = sy + (d5 * ow);
                    d2 = -ow;
                    break;
                default:
                    d = sy * ow;
                    d2 = 1;
                    break;
            }
            int h2 = h;
            int h3 = 0;
            while (h3 < w) {
                int rot = yy;
                int rot2 = uvBase + ((h3 >> 1) * uvPix);
                int uvBase2 = uvBase;
                int uvBase3 = uArr[rot2 > gv ? gv : rot2];
                int uu = (uvBase3 & 255) - 128;
                int ci = vArr[rot2 > rv ? rv : rot2];
                int vv = (ci & 255) - 128;
                int vMax = rv;
                int vMax2 = vv * 1436;
                int rv2 = vMax2 >> 10;
                int uMax = gv;
                int uMax2 = uu * 352;
                byte[] vArr2 = vArr;
                int gv2 = (uMax2 + (vv * 731)) >> 10;
                int bu = (uu * 1814) >> 10;
                int yy2 = yArr[yBase + h3] & 255;
                byte[] uArr2 = uArr;
                out[d] = (c8(yy2 + rv2) << 16) | -16777216 | (c8(yy2 - gv2) << 8) | c8(yy2 + bu);
                d += d2;
                if (h3 + 1 < w) {
                    int yy3 = yArr[yBase + h3 + 1] & 255;
                    out[d] = (c8(yy3 + rv2) << 16) | -16777216 | (c8(yy3 - gv2) << 8) | c8(yy3 + bu);
                    d += d2;
                }
                h3 += 2;
                rv = vMax;
                yy = rot;
                uvBase = uvBase2;
                gv = uMax;
                vArr = vArr2;
                uArr = uArr2;
            }
            sy++;
            h = h2;
        }
        Bitmap bm = this.bmp;
        if (bm == null || bm.isRecycled() || bm.getWidth() != ow || bm.getHeight() != oh) {
            bm = Bitmap.createBitmap(ow, oh, Bitmap.Config.ARGB_8888);
            this.bmp = bm;
        }
        Intrinsics.checkNotNull(bm);
        bm.setPixels(out, 0, ow, 0, 0, ow, oh);
        return bm;
    }

    private final float dist3(Landmark a, Landmark b) {
        float dx = a.x() - b.x();
        float dy = a.y() - b.y();
        float dz = a.z() - b.z();
        return (float) Math.sqrt((dx * dx) + (dy * dy) + (dz * dz));
    }

    private final Bitmap convertHalf(Job j) {
        int ow;
        int i;
        int d;
        int step;
        int w2 = j.getW() / 2;
        int h2 = j.getH() / 2;
        int rot = j.getRot();
        switch (rot) {
            case 90 /* 90 */:
            case 270:
                ow = h2;
                break;
            default:
                ow = w2;
                break;
        }
        switch (rot) {
            case 90 /* 90 */:
            case 270:
                i = w2;
                break;
            default:
                i = h2;
                break;
        }
        int oh = i;
        if (this.argb.length != ow * oh) {
            this.argb = new int[ow * oh];
        }
        int[] out = this.argb;
        byte[] yArr = j.getY();
        byte[] uArr = j.getU();
        byte[] vArr = j.getV();
        int uMax = uArr.length - 1;
        int vMax = vArr.length - 1;
        int uy = 0;
        while (uy < h2) {
            int sy = uy * 2;
            int yBase = j.getYRow() * sy;
            int uvBase = j.getUvRow() * uy;
            switch (rot) {
                case 90 /* 90 */:
                    d = (h2 - 1) - uy;
                    step = ow;
                    break;
                case 180 /* 180 */:
                    d = (((h2 - 1) - uy) * ow) + (w2 - 1);
                    step = -1;
                    break;
                case 270:
                    int d2 = w2 - 1;
                    d = uy + (d2 * ow);
                    step = -ow;
                    break;
                default:
                    d = uy * ow;
                    step = 1;
                    break;
            }
            int h3 = h2;
            int h4 = 0;
            while (h4 < w2) {
                int w3 = w2;
                int w4 = uvBase + (j.getUvPix() * h4);
                int sy2 = sy;
                int uu = (uArr[w4 > uMax ? uMax : w4] & 255) - 128;
                int ci = vArr[w4 > vMax ? vMax : w4];
                int vv = (ci & 255) - 128;
                int yBase2 = yBase;
                int yy = yArr[yBase + (h4 * 2)] & 255;
                int uvBase2 = uvBase;
                int uvBase3 = vv * 1436;
                int vMax2 = vMax;
                int vMax3 = uu * 352;
                int uMax2 = uMax;
                int uMax3 = vv * 731;
                out[d] = (c8((uvBase3 >> 10) + yy) << 16) | -16777216 | (c8(yy - ((vMax3 + uMax3) >> 10)) << 8) | c8(((uu * 1814) >> 10) + yy);
                d += step;
                h4++;
                uvBase = uvBase2;
                w2 = w3;
                sy = sy2;
                yBase = yBase2;
                vMax = vMax2;
                uMax = uMax2;
            }
            uy++;
            h2 = h3;
            rot = rot;
        }
        Bitmap bm = this.bmp;
        if (bm == null || bm.isRecycled() || bm.getWidth() != ow || bm.getHeight() != oh) {
            bm = Bitmap.createBitmap(ow, oh, Bitmap.Config.ARGB_8888);
            this.bmp = bm;
        }
        Intrinsics.checkNotNull(bm);
        bm.setPixels(out, 0, ow, 0, 0, ow, oh);
        return bm;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: HandTracker.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0014\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u001b\b\u0002\u0018\u00002\u00020\u0001Ba\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\u0005\u0012\u0006\u0010\u000b\u001a\u00020\u0005\u0012\u0006\u0010\f\u001a\u00020\u0005\u0012\u0006\u0010\r\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0003¢\u0006\u0002\u0010\u0010R\u0011\u0010\u0011\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0014\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0013R\u0011\u0010\u000e\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0013R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u000f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001aR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0013R\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0013R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0013R\u0011\u0010\n\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0013R\u0011\u0010\f\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0013R\u0011\u0010\u000b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0013R\u0011\u0010\r\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0013¨\u0006#"}, d2 = {"Lcom/stormvr/app/vrroom/HandTracker$Det;", "", "pts", "", "wristU", "", "ratio", "label", "", "score", "x0", "y0", "x1", "y1", "depth", "n2d", "([FFFLjava/lang/String;FFFFFF[F)V", "cx", "getCx", "()F", "cy", "getCy", "getDepth", "getLabel", "()Ljava/lang/String;", "getN2d", "()[F", "getPts", "getRatio", "getScore", "getWristU", "getX0", "getX1", "getY0", "getY1", "app_arcoreDebug"}, k = 1, mv = {1, 9, 0}, xi = 48)
    static final class Det {
        private final float depth;
        private final String label;
        private final float[] n2d;
        private final float[] pts;
        private final float ratio;
        private final float score;
        private final float wristU;
        private final float x0;
        private final float x1;
        private final float y0;
        private final float y1;

        public Det(float[] pts, float wristU, float ratio, String label, float score, float x0, float y0, float x1, float y1, float depth, float[] n2d) {
            Intrinsics.checkNotNullParameter(pts, "pts");
            Intrinsics.checkNotNullParameter(label, "label");
            Intrinsics.checkNotNullParameter(n2d, "n2d");
            this.pts = pts;
            this.wristU = wristU;
            this.ratio = ratio;
            this.label = label;
            this.score = score;
            this.x0 = x0;
            this.y0 = y0;
            this.x1 = x1;
            this.y1 = y1;
            this.depth = depth;
            this.n2d = n2d;
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public /* synthetic */ Det(float[] fArr, float f, float f2, String str, float f3, float f4, float f5, float f6, float f7, float f8, float[] fArr2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(fArr, f, f2, str, f3, f4, f5, f6, f7, (i & 512) == 0 ? f8 : 0.0f, (i & 1024) == 0 ? fArr2 : new float[0]);
        }

        public final float[] getPts() {
            return this.pts;
        }

        public final float getWristU() {
            return this.wristU;
        }

        public final float getRatio() {
            return this.ratio;
        }

        public final String getLabel() {
            return this.label;
        }

        public final float getScore() {
            return this.score;
        }

        public final float getX0() {
            return this.x0;
        }

        public final float getX1() {
            return this.x1;
        }

        public final float getY0() {
            return this.y0;
        }

        public final float getY1() {
            return this.y1;
        }

        public final float getDepth() {
            return this.depth;
        }

        public final float[] getN2d() {
            return this.n2d;
        }

        public final float getCx() {
            return (this.x0 + this.x1) * 0.5f;
        }

        public final float getCy() {
            return (this.y0 + this.y1) * 0.5f;
        }
    }

    private final float overlapMin(Det a, Det b) {
        float ix = RangesKt.coerceAtLeast(Math.min(a.getX1(), b.getX1()) - Math.max(a.getX0(), b.getX0()), 0.0f);
        float iy = RangesKt.coerceAtLeast(Math.min(a.getY1(), b.getY1()) - Math.max(a.getY0(), b.getY0()), 0.0f);
        float m = Math.min((a.getX1() - a.getX0()) * (a.getY1() - a.getY0()), (b.getX1() - b.getX0()) * (b.getY1() - b.getY0()));
        if (m <= 1.0E-6f) {
            return 0.0f;
        }
        return (ix * iy) / m;
    }

    private final float landmarkGap(Det a, Det b) {
        if (a.getN2d().length < 42 || b.getN2d().length < 42) {
            return 1.0f;
        }
        float t = 0.0f;
        for (int i = 0; i < 21; i++) {
            float dx = a.getN2d()[i * 2] - b.getN2d()[i * 2];
            float dy = a.getN2d()[(i * 2) + 1] - b.getN2d()[(i * 2) + 1];
            t += (float) Math.sqrt((dx * dx) + (dy * dy));
        }
        return t / 21.0f;
    }

    private final float iou(Det a, Det b) {
        float ix = RangesKt.coerceAtLeast(Math.min(a.getX1(), b.getX1()) - Math.max(a.getX0(), b.getX0()), 0.0f);
        float iy = RangesKt.coerceAtLeast(Math.min(a.getY1(), b.getY1()) - Math.max(a.getY0(), b.getY0()), 0.0f);
        float inter = ix * iy;
        float ua = (((a.getX1() - a.getX0()) * (a.getY1() - a.getY0())) + ((b.getX1() - b.getX0()) * (b.getY1() - b.getY0()))) - inter;
        if (ua <= 1.0E-6f) {
            return 0.0f;
        }
        return inter / ua;
    }

    private final int contSlot(Det d) {
        int best = -1;
        float bd = 0.25f;
        for (int h = 0; h < 2; h++) {
            if (this.active[h]) {
                float dx = d.getPts()[0] - this.prevPts[h][0];
                float dy = d.getPts()[1] - this.prevPts[h][1];
                float dz = d.getPts()[2] - this.prevPts[h][2];
                float dd = (float) Math.sqrt((dx * dx) + (dy * dy) + (dz * dz));
                if (dd < bd) {
                    bd = dd;
                    best = h;
                }
            }
        }
        return best;
    }

    private final int labelSlot(Det d) {
        boolean realRight;
        if (d.getLabel().length() == 0) {
            return -1;
        }
        boolean labelRight = Intrinsics.areEqual(d.getLabel(), "Right");
        if (this.swapVotes >= 0) {
            realRight = !labelRight;
        } else {
            realRight = labelRight;
        }
        return realRight ? 1 : 0;
    }

    private final void processDots(Job j) {
        int i;
        float[] fArrCopyOf;
        float[] fArrCopyOf2;
        long jNanoTime = System.nanoTime();
        DotDetector.Result resultDetect = DotDetector.INSTANCE.detect(j, this.st.getDotsScreenW(), this.st.getDotsScreenH(), this.st.getHandScale());
        this.st.setDotsSeen(resultDetect != null);
        int i2 = !this.st.getDotsLeft() ? 1 : 0;
        if (resultDetect != null) {
            this.st.setDotsDepthRaw(resultDetect.getDepthRaw());
            float f = (jNanoTime - this.startNs) / 1.0E9f;
            System.arraycopy(resultDetect.getPts(), 0, this.dotPts, 0, 63);
            if (!this.dotInit) {
                this.dotFilter.reset();
                this.dotInit = true;
                this.dotLastNs = 0L;
                KtDefaults.fill(this.dotVel, 0.0f, 0, 0, 6, (Object) null);
            }
            this.dotFilter.apply(this.dotPts, f);
            if (this.dotLastNs != 0) {
                float fCoerceAtLeast = RangesKt.coerceAtLeast((jNanoTime - this.dotLastNs) / 1.0E9f, 0.001f);
                for (int i3 = 0; i3 < 3; i3++) {
                    this.dotVel[i3] = RangesKt.coerceIn((this.dotVel[i3] * 0.5f) + (((this.dotPts[i3] - this.dotPrev[i3]) / fCoerceAtLeast) * 0.5f), -3.0f, 3.0f);
                }
            }
            System.arraycopy(this.dotPts, 0, this.dotPrev, 0, 63);
            this.dotLastNs = jNanoTime;
            this.dotLastSeenNs = jNanoTime;
        } else if (jNanoTime - this.dotLastSeenNs > 250000000) {
            this.dotInit = false;
        }
        boolean z = this.dotInit && jNanoTime - this.dotLastSeenNs <= 250000000;
        boolean[] zArr = new boolean[2];
        zArr[i2] = z;
        float[][] fArr = new float[2][];
        for (int i4 = 0; i4 < 2; i4++) {
            if (i4 == i2) {
                float[] fArr2 = this.dotPts;
                fArrCopyOf2 = Arrays.copyOf(fArr2, fArr2.length);
                Intrinsics.checkNotNullExpressionValue(fArrCopyOf2, "copyOf(...)");
            } else {
                fArrCopyOf2 = new float[63];
            }
            fArr[i4] = fArrCopyOf2;
        }
        float[][] fArr3 = new float[2][];
        for (int i5 = 0; i5 < 2; i5++) {
            if (i5 == i2) {
                float[] fArr4 = this.dotVel;
                fArrCopyOf = Arrays.copyOf(fArr4, fArr4.length);
                Intrinsics.checkNotNullExpressionValue(fArrCopyOf, "copyOf(...)");
            } else {
                fArrCopyOf = new float[3];
            }
            fArr3[i5] = fArrCopyOf;
        }
        float[] fArr5 = new float[2];
        for (int i6 = 0; i6 < 2; i6++) {
            fArr5[i6] = 1.0f;
        }
        this.latest = new HandsFrame(zArr, fArr, fArr3, new boolean[2], fArr5, new boolean[2], RangesKt.coerceIn(System.nanoTime() - j.getSubmitNs(), 0L, 400000000L), jNanoTime, null, 256, null);
        VrState vrState = this.st;
        if (z) {
            i = 3;
        } else {
            i = 2;
        }
        vrState.setHandState(i);
    }

    /* JADX WARN: Code duplicated, block: B:97:0x04cf  */
    private final void process(Job j) {
        float fx0;
        float fy0;
        float cx0;
        float cy0;
        int ls;
        boolean flip;
        int h0;
        long now;
        String str;
        Iterator di;
        int ow;
        float tSec;
        int sa;
        int sb;
        float tSec2;
        float cx1;
        float fx;
        float cy1;
        int n;
        ArrayList raw;
        float zc;
        Category cat;
        if (this.st.getHandSource() == 1) {
            processDots(j);
            return;
        }
        HandLandmarker lm = this.landmarker;
        if (lm == null) {
            return;
        }
        if (j.getW() <= 0 || j.getH() <= 0) {
            return;
        }
        if (j.getY().length == 0) {
            return;
        }
        this.phase = "converter";
        boolean half = this.st.getHandHalfRes() || this.autoHalf || this.st.lightTrack;
        Bitmap bm = half ? convertHalf(j) : convert(j);
        int ow2 = bm.getWidth();
        int oh = bm.getHeight();
        float sc = half ? 0.5f : 1.0f;
        switch (j.getRot()) {
            case 90 /* 90 */:
                fx0 = j.getFy();
                fy0 = j.getFx();
                cx0 = j.getH() - j.getCy();
                cy0 = j.getCx();
                Unit unit = Unit.INSTANCE;
                break;
            case 180 /* 180 */:
                fx0 = j.getFx();
                fy0 = j.getFy();
                cx0 = j.getW() - j.getCx();
                cy0 = j.getH() - j.getCy();
                Unit unit2 = Unit.INSTANCE;
                break;
            case 270:
                fx0 = j.getFy();
                fy0 = j.getFx();
                cx0 = j.getCy();
                cy0 = j.getW() - j.getCx();
                Unit unit3 = Unit.INSTANCE;
                break;
            default:
                fx0 = j.getFx();
                fy0 = j.getFy();
                cx0 = j.getCx();
                cy0 = j.getCy();
                Unit unit4 = Unit.INSTANCE;
                break;
        }
        float fx2 = fx0 * sc;
        float fy = fy0 * sc;
        float cx = cx0 * sc;
        float cy = cy0 * sc;
        long ts = j.getTsNs() / 1000000;
        float sc2 = sc;
        if (ts <= this.lastTsMs) {
            ts = this.lastTsMs + 1;
        }
        long ts2 = ts;
        this.lastTsMs = ts2;
        this.phase = "detectar";
        MPImage mp = new BitmapImageBuilder(bm).build();
        HandLandmarkerResult res = lm.detectForVideo(mp, ts2);
        this.phase = "3D";
        long now2 = System.nanoTime();
        Bitmap bm2 = bm;
        float tSec3 = (now2 - this.startNs) / 1.0E9f;
        int n2 = res.landmarks().size();
        this.lastHands = n2;
        ArrayList raw2 = new ArrayList();
        float[] pose = j.getPose();
        List<List<Category>> listHandednesses = res.handednesses();
        int k = 0;
        while (true) {
            boolean half2 = half;
            String str2 = "get(...)";
            Bitmap bm3 = bm2;
            if (k < n2) {
                List<NormalizedLandmark> list = res.landmarks().get(k);
                int n3 = n2;
                List<Landmark> list2 = res.worldLandmarks().get(k);
                float fx1 = fx0;
                float fy1 = fy0;
                if (list.size() < 21) {
                    tSec2 = tSec3;
                    now2 = now2;
                    cx1 = cx0;
                    fx = fx2;
                    cy1 = cy0;
                    n = n3;
                    raw = raw2;
                } else if (list2.size() < 21) {
                    tSec2 = tSec3;
                    now2 = now2;
                    cx1 = cx0;
                    fx = fx2;
                    cy1 = cy0;
                    n = n3;
                    raw = raw2;
                } else {
                    int[] pairs = {0, 5, 0, 9, 0, 13, 0, 17, 5, 9, 9, 13, 13, 17};
                    float sumW = 0.0f;
                    float sumP = 0.0f;
                    boolean[] use = null;
                    if (this.st.edgeHands) {
                        float[] flat = new float[42];
                        for (int p = 0; p < 21; p++) {
                            flat[p * 2] = list.get(p).x();
                            flat[(p * 2) + 1] = list.get(p).y();
                        }
                        use = HandEdge.palmPairs(flat, pairs);
                    }
                    int q = 0;
                    while (true) {
                        cx1 = cx0;
                        if (q < pairs.length) {
                            int a = pairs[q];
                            float cy2 = cy0;
                            int b = pairs[q + 1];
                            float dwx = list2.get(a).x() - list2.get(b).x();
                            float dwy = list2.get(a).y() - list2.get(b).y();
                            List<Landmark> list3 = list2;
                            float dpx = (list.get(a).x() - list.get(b).x()) * ow2;
                            float dpy = (list.get(a).y() - list.get(b).y()) * oh;
                            if (use == null || use[q / 2]) {
                                sumW += (float) Math.sqrt((dwx * dwx) + (dwy * dwy));
                                sumP += (float) Math.sqrt((dpx * dpx) + (dpy * dpy));
                            }
                            q += 2;
                            cx0 = cx1;
                            cy0 = cy2;
                            list2 = list3;
                            pairs = pairs;
                        } else {
                            List<Landmark> list4 = list2;
                            cy1 = cy0;
                            if (sumP < 4.0f) {
                                tSec2 = tSec3;
                                now2 = now2;
                                fx = fx2;
                                n = n3;
                                raw = raw2;
                            } else if (sumW < 1.0E-4f) {
                                tSec2 = tSec3;
                                now2 = now2;
                                fx = fx2;
                                n = n3;
                                raw = raw2;
                            } else {
                                float zc0 = RangesKt.coerceIn((fx2 + fy) * 0.5f * (sumW / sumP) * this.st.getHandScale(), 0.1f, 1.4f);
                                long nowZ = System.nanoTime();
                                int nearZ = Math.abs(zc0 - this.lastZc[0]) <= Math.abs(zc0 - this.lastZc[1]) ? 0 : 1;
                                n = n3;
                                if (this.lastZc[nearZ] > 0.0f && nowZ - this.lastZcT[nearZ] < 250000000) {
                                    float lim = this.lastZc[nearZ] * 0.25f;
                                    zc = RangesKt.coerceIn(zc0, this.lastZc[nearZ] - lim, this.lastZc[nearZ] + lim);
                                } else {
                                    zc = zc0;
                                }
                                if (this.lastZc[nearZ] <= 0.0f || nowZ - this.lastZcT[nearZ] > 250000000) {
                                    this.zF[nearZ].reset();
                                }
                                this.zTmp[0] = zc;
                                this.zF[nearZ].setMinCutoff(2.4f - (RangesKt.coerceIn(this.st.getHandStabilize() / 100.0f, 0.0f, 1.0f) * 1.6f));
                                this.zF[nearZ].apply(this.zTmp, tSec3);
                                float zc2 = RangesKt.coerceIn(this.zTmp[0], 0.1f, 1.4f);
                                this.lastZc[nearZ] = zc2;
                                this.lastZcT[nearZ] = nowZ;
                                float[] out = new float[63];
                                float[] n4 = new float[42];
                                float bx0 = 1.0f;
                                float by0 = 1.0f;
                                float bx1 = 0.0f;
                                float by1 = 0.0f;
                                int nearZ2 = 0;
                                while (true) {
                                    tSec2 = tSec3;
                                    if (nearZ2 < 21) {
                                        float nx = list.get(nearZ2).x();
                                        float ny = list.get(nearZ2).y();
                                        n4[nearZ2 * 2] = nx;
                                        n4[(nearZ2 * 2) + 1] = ny;
                                        if (nx < bx0) {
                                            bx0 = nx;
                                        }
                                        if (ny < by0) {
                                            by0 = ny;
                                        }
                                        if (nx > bx1) {
                                            bx1 = nx;
                                        }
                                        if (ny > by1) {
                                            by1 = ny;
                                        }
                                        float u = ow2 * nx;
                                        float bx2 = bx0;
                                        float bx3 = oh;
                                        float by2 = by0;
                                        float by3 = zc2 + list4.get(nearZ2).z();
                                        float[] n5 = n4;
                                        float zi = RangesKt.coerceAtLeast(by3, 0.05f);
                                        float xc = ((u - cx) / fx2) * zi;
                                        float u2 = (((bx3 * ny) - cy) / fy) * zi;
                                        float v = -u2;
                                        float yc = -zi;
                                        out[nearZ2 * 3] = (pose[0] * xc) + (pose[4] * v) + (pose[8] * yc) + pose[12];
                                        out[(nearZ2 * 3) + 1] = (pose[1] * xc) + (pose[5] * v) + (pose[9] * yc) + pose[13];
                                        out[(nearZ2 * 3) + 2] = (pose[2] * xc) + (pose[6] * v) + (pose[10] * yc) + pose[14];
                                        nearZ2++;
                                        bx0 = bx2;
                                        by0 = by2;
                                        tSec3 = tSec2;
                                        n4 = n5;
                                    } else {
                                        float[] n6 = n4;
                                        Landmark landmark = list4.get(0);
                                        Intrinsics.checkNotNullExpressionValue(landmark, "get(...)");
                                        Landmark landmark2 = list4.get(9);
                                        Intrinsics.checkNotNullExpressionValue(landmark2, "get(...)");
                                        float size = RangesKt.coerceAtLeast(dist3(landmark, landmark2), 1.0E-4f);
                                        Landmark landmark3 = list4.get(4);
                                        Intrinsics.checkNotNullExpressionValue(landmark3, "get(...)");
                                        fx = fx2;
                                        Landmark landmark4 = list4.get(8);
                                        Intrinsics.checkNotNullExpressionValue(landmark4, "get(...)");
                                        float r3 = dist3(landmark3, landmark4) / size;
                                        float size2 = RangesKt.coerceAtLeast(Math.max(process$d2(list, ow2, oh, 0, 9), process$d2(list, ow2, oh, 5, 17)), 0.001f);
                                        if (process$d2(list, ow2, oh, 0, 9) >= 12.0f * sc2) {
                                            float r2 = process$d2(list, ow2, oh, 4, 8) / size2;
                                            float ratioMix = (Math.min(r2, r3) * 0.3f) + (Math.max(r2, r3) * 0.7f);
                                            if (k < listHandednesses.size()) {
                                                List<Category> list5 = listHandednesses.get(k);
                                                Intrinsics.checkNotNullExpressionValue(list5, "get(...)");
                                                if (!list5.isEmpty()) {
                                                    cat = listHandednesses.get(k).get(0);
                                                } else {
                                                    cat = null;
                                                }
                                            } else {
                                                cat = null;
                                            }
                                            float fX = list.get(0).x();
                                            String strCategoryName = cat != null ? cat.categoryName() : null;
                                            if (strCategoryName == null) {
                                                strCategoryName = "";
                                            }
                                            String str3 = strCategoryName;
                                            raw = raw2;
                                            raw.add(new Det(out, fX, ratioMix, str3, cat != null ? cat.score() : 0.0f, bx0, by0, bx1, by1, zc2, n6));
                                        } else {
                                            raw = raw2;
                                        }
                                        break;
                                    }
                                }
                            }
                            break;
                        }
                    }
                }
                k++;
                raw2 = raw;
                half = half2;
                bm2 = bm3;
                fx0 = fx1;
                fy0 = fy1;
                cx0 = cx1;
                cy0 = cy1;
                n2 = n;
                now2 = now2;
                tSec3 = tSec2;
                fx2 = fx;
                listHandednesses = listHandednesses;
            } else {
                float tSec4 = tSec3;
                long now3 = now2;
                Iterable hands = raw2;
                ArrayList<Det> dets = new ArrayList();
                Iterable $this$sortedByDescending$iv = hands;
                for (Det d : (List<Det>) CollectionsKt.sortedWith((Iterable<Det>) $this$sortedByDescending$iv, new Comparator() { // from class: com.stormvr.app.vrroom.HandTracker$process$$inlined$sortedByDescending$1
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // java.util.Comparator
                    public final int compare(Object t, Object t2) {
                        HandTracker.Det it = (HandTracker.Det) t2;
                        HandTracker.Det it2 = (HandTracker.Det) t;
                        return ComparisonsKt.compareValues(Float.valueOf(it.getScore()), Float.valueOf(it2.getScore()));
                    }
                })) {
                    boolean dup = false;
                for (Det e : dets) {
                    if (landmarkGap(d, e) < 0.045f || (Intrinsics.areEqual(d.getLabel(), e.getLabel()) && iou(d, e) > 0.6f)) {
                        dup = true;
                        break;
                    }
                }
                if (!dup && dets.size() < this.wantHands) {
                    dets.add(d);
                }
            }
            Iterator it = dets.iterator();
                Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                Iterator di2 = it;
                while (di2.hasNext()) {
                    Object next = di2.next();
                    Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                    Det d2 = (Det) next;
                    if (d2.getDepth() > 0.8f && contSlot(d2) < 0) {
                        di2.remove();
                    }
                }
                int size3 = dets.size();
                int[] slot = new int[size3];
                for (int i = 0; i < size3; i++) {
                    slot[i] = -1;
                }
                if (dets.size() == 2) {
                    Object obj = dets.get(0);
                    Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
                    Det a2 = (Det) obj;
                    Object obj2 = dets.get(1);
                    Intrinsics.checkNotNullExpressionValue(obj2, "get(...)");
                    Det b2 = (Det) obj2;
                    int ca = contSlot(a2);
                    int cb = contSlot(b2);
                    if (ca >= 0 && cb >= 0 && ca != cb) {
                        sa = ca;
                        sb = cb;
                    } else if (ca >= 0 && cb < 0) {
                        sa = ca;
                        sb = 1 - ca;
                    } else if (cb < 0 || ca >= 0) {
                        int la = labelSlot(a2);
                        int lb = labelSlot(b2);
                        if (la < 0 || lb < 0 || la == lb || Math.abs(a2.getWristU() - b2.getWristU()) >= 0.15f) {
                            sa = a2.getWristU() <= b2.getWristU() ? 0 : 1;
                            sb = 1 - sa;
                        } else {
                            sa = la;
                            sb = lb;
                        }
                    } else {
                        sb = cb;
                        sa = 1 - cb;
                    }
                    slot[0] = sa;
                    slot[1] = sb;
                    float ua = a2.getWristU();
                    float ub = b2.getWristU();
                    boolean uncrossed = (slot[0] == 0) == ((ua > ub ? 1 : (ua == ub ? 0 : -1)) <= 0);
                    if (Math.abs(ua - ub) > 0.35f && uncrossed && this.conf[0] >= 6 && this.conf[1] >= 6) {
                        Det leftDet = ua <= ub ? a2 : b2;
                        if (leftDet.getLabel().length() > 0) {
                            this.swapVotes = RangesKt.coerceIn(this.swapVotes + (Intrinsics.areEqual(leftDet.getLabel(), "Right") ? 1 : -1), -30, 30);
                        }
                    }
                } else if (dets.size() == 1) {
                    Object obj3 = dets.get(0);
                    Intrinsics.checkNotNullExpressionValue(obj3, "get(...)");
                    Det d3 = (Det) obj3;
                    int c = contSlot(d3);
                    if (c >= 0) {
                        ls = c;
                    } else {
                        ls = labelSlot(d3);
                        if (ls < 0) {
                            ls = d3.getWristU() < 0.5f ? 0 : 1;
                        }
                    }
                    slot[0] = ls;
                }
                int size4 = dets.size();
                for (int i2 = 0; i2 < size4; i2++) {
                    int h = slot[i2];
                    if (h < 0 || !this.active[h]) {
                        if (h >= 0) {
                            this.labEv[h] = 0.0f;
                            this.flipHold[h] = 0;
                        }
                    } else {
                        Object obj4 = dets.get(i2);
                        Intrinsics.checkNotNullExpressionValue(obj4, "get(...)");
                        int ls2 = labelSlot((Det) obj4);
                        if (ls2 >= 0) {
                            float w = RangesKt.coerceIn(((Det) dets.get(i2)).getScore(), 0.3f, 1.0f) * 0.18f;
                            this.labEv[h] = (this.labEv[h] * (1.0f - w)) + ((ls2 == h ? 1.0f : -1.0f) * w);
                            this.flipHold[h] = this.labEv[h] < -0.5f ? this.flipHold[h] + 1 : 0;
                        }
                    }
                }
                HandTracker $this$process_u24lambda_u2410 = this;
                if (dets.size() == 2) {
                    int h1 = slot[0];
                    int h2 = slot[1];
                    flip = h1 >= 0 && h2 >= 0 && $this$process_u24lambda_u2410.flipHold[h1] >= 3 && $this$process_u24lambda_u2410.flipHold[h2] >= 3;
                } else {
                    flip = dets.size() == 1 && (h0 = slot[0]) >= 0 && $this$process_u24lambda_u2410.flipHold[h0] >= 4;
                }
                if (flip) {
                    int size5 = dets.size();
                    for (int i3 = 0; i3 < size5; i3++) {
                        if (slot[i3] >= 0) {
                            slot[i3] = 1 - slot[i3];
                        }
                    }
                    for (int h3 = 0; h3 < 2; h3++) {
                        $this$process_u24lambda_u2410.active[h3] = false;
                        $this$process_u24lambda_u2410.conf[h3] = 0;
                        $this$process_u24lambda_u2410.labEv[h3] = 0.0f;
                        $this$process_u24lambda_u2410.flipHold[h3] = 0;
                    }
                }
                Unit unit5 = Unit.INSTANCE;
                boolean[] seen = new boolean[2];
                int i4 = 0;
                int size6 = dets.size();
                while (i4 < size6) {
                    int h4 = slot[i4];
                    if (h4 >= 0) {
                        seen[h4] = true;
                        Object obj5 = dets.get(i4);
                        Intrinsics.checkNotNullExpressionValue(obj5, str2);
                        Det d4 = (Det) obj5;
                        if (!this.active[h4]) {
                            this.rootF[h4].reset();
                            this.stab[h4].reset();
                            this.simple[h4].reset();
                            this.pinchState[h4] = false;
                            KtDefaults.fill(this.vel[h4], 0.0f, 0, 0, 6, (Object) null);
                            this.ratioOut[h4] = 1.0f;
                            this.closingS[h4] = false;
                            this.rvF[h4] = 0.0f;
                            this.palmG[h4].reset();
                            this.palmOut[h4] = false;
                            this.conf[h4] = 0;
                            this.offCount[h4] = 0;
                            this.edge.reset(h4);
                        }
                        if (this.conf[h4] < 10) {
                            int[] iArr = this.conf;
                            iArr[h4] = iArr[h4] + 1;
                        }
                        float dtH = RangesKt.coerceAtLeast(tSec4 - this.prevT[h4], 0.001f);
                        boolean cut = HandEdge.partial(d4.getN2d());
                        this.partial[h4] = cut;
                        float ratioIn = this.st.edgeHands ? this.edge.ratio(h4, HandEdge.pinchOut(d4.getN2d()), d4.getRatio(), this.ratioOut[h4], now3) : d4.getRatio();
                        this.priors[h4].enforce(d4.getPts(), d4.getScore() > 0.6f && d4.getRatio() > 0.55f && !(this.st.edgeHands && cut), this.st.getHandPrior());
                        this.stab[h4].setStrength(this.st.getHandStabilize() / 100.0f);
                        tSec = tSec4;
                        this.stab[h4].apply(d4.getPts(), tSec);
                        for (int c2 = 0; c2 < 3; c2++) {
                            this.rootTmp[c2] = d4.getPts()[c2];
                        }
                        this.rootF[h4].apply(this.rootTmp, tSec);
                        if (!this.active[h4]) {
                            str = str2;
                            di = di2;
                            ow = ow2;
                        } else {
                            int c3 = 0;
                            while (c3 < 3) {
                                float nv = (this.rootTmp[c3] - this.prevRootF[h4][c3]) / dtH;
                                this.vel[h4][c3] = RangesKt.coerceIn((this.vel[h4][c3] * 0.6f) + (nv * PINCH_ON), -2.5f, 2.5f);
                                c3++;
                                str2 = str2;
                                di2 = di2;
                                ow2 = ow2;
                            }
                            str = str2;
                            di = di2;
                            ow = ow2;
                        }
                        for (int c4 = 0; c4 < 3; c4++) {
                            this.prevRootF[h4][c4] = this.rootTmp[c4];
                        }
                        System.arraycopy(d4.getPts(), 0, this.prevPts[h4], 0, 63);
                        this.st.handLoss.seen(h4, d4.getX0(), d4.getY0(), d4.getX1(), d4.getY1(), now3);
                        this.prevT[h4] = tSec;
                        this.palmOut[h4] = this.palmG[h4].update(this.prevPts[h4]);
                        float oldR = this.ratioOut[h4];
                        this.ratioOut[h4] = (ratioIn * 0.7f) + (oldR * 0.3f);
                        if (this.active[h4]) {
                            this.rvF[h4] = (this.rvF[h4] * 0.5f) + (((this.ratioOut[h4] - oldR) / dtH) * 0.5f);
                        }
                        float rr = this.ratioOut[h4];
                        if (this.pinchState[h4]) {
                            if (rr < this.pinchMin[h4]) {
                                this.pinchMin[h4] = rr;
                            }
                            float thr = RangesKt.coerceIn(this.pinchMin[h4] + 0.15f, PINCH_REL_MIN, PINCH_REL_MAX);
                            if (rr > thr) {
                                int[] iArr2 = this.offCount;
                                iArr2[h4] = iArr2[h4] + 1;
                                int need = this.rvF[h4] > PINCH_ON ? 1 : 2;
                                if (this.offCount[h4] >= need) {
                                    this.pinchState[h4] = false;
                                }
                            } else {
                                this.offCount[h4] = 0;
                            }
                        } else {
                            this.offCount[h4] = 0;
                            if (rr < PINCH_ON) {
                                this.pinchState[h4] = true;
                                this.pinchMin[h4] = rr;
                            }
                        }
                        if (this.closingS[h4]) {
                            if (this.ratioOut[h4] > 0.9f || this.rvF[h4] > 0.8f) {
                                this.closingS[h4] = false;
                            }
                        } else if (this.ratioOut[h4] < 0.95f && this.rvF[h4] < -0.9f) {
                            this.closingS[h4] = true;
                        }
                        if (this.st.getHandMode() == 0) {
                            this.simple[h4].apply(this.prevPts[h4], this.pinchState[h4], tSec);
                        }
                        this.active[h4] = true;
                    } else {
                        str = str2;
                        di = di2;
                        ow = ow2;
                        tSec = tSec4;
                    }
                    i4++;
                    tSec4 = tSec;
                    str2 = str;
                    dets = dets;
                    di2 = di;
                    ow2 = ow;
                }
                now = now3;
                for (int h5 = 0; h5 < 2; h5++) {
                    if (seen[h5]) {
                        this.hold.seen(h5, now);
                    }
                    long holdNs = (this.pinchState[h5] || this.ratioOut[h5] < 0.55f) ? 450000000L : 200000000L;
                    holdNs = HandEdge.hold(holdNs, this.st.edgeHands && this.st.handLoss.atEdge(h5));
                    if (!seen[h5] && this.active[h5] && this.hold.expired(h5, now, holdNs)) {
                        this.st.handLoss.lost(h5, HandLoss.luma(j.getY(), j.getW(), j.getH(), j.getYRow()));
                        this.active[h5] = false;
                        this.partial[h5] = false;
                        this.conf[h5] = 0;
                        this.pinchState[h5] = false;
                        this.closingS[h5] = false;
                        KtDefaults.fill(this.vel[h5], 0.0f, 0, 0, 6, (Object) null);
                        this.ratioOut[h5] = 1.0f;
                        this.labEv[h5] = 0.0f;
                        this.flipHold[h5] = 0;
                        this.palmG[h5].reset();
                        this.palmOut[h5] = false;
                    }
                }
                int h6 = 2;
                boolean[] valid = new boolean[2];
                int i5 = 0;
                while (i5 < h6) {
                    valid[i5] = this.active[i5] && this.conf[i5] >= h6;
                    i5++;
                    h6 = 2;
                }
                float[][] pts = new float[2][];
                int i6 = 0;
                for (int i7 = 2; i6 < i7; i7 = 2) {
                    float[] fArr = this.prevPts[i6];
                    float[] fArrCopyOf = Arrays.copyOf(fArr, fArr.length);
                    Intrinsics.checkNotNullExpressionValue(fArrCopyOf, "copyOf(...)");
                    pts[i6] = fArrCopyOf;
                    i6++;
                }
                float[][] vels = new float[2][];
                int i8 = 0;
                for (int i9 = 2; i8 < i9; i9 = 2) {
                    float[] fArr2 = this.vel[i8];
                    float[] fArrCopyOf2 = Arrays.copyOf(fArr2, fArr2.length);
                    Intrinsics.checkNotNullExpressionValue(fArrCopyOf2, "copyOf(...)");
                    vels[i8] = fArrCopyOf2;
                    i8++;
                }
                boolean[] pinch = new boolean[2];
                int i10 = 0;
                for (int i11 = 2; i10 < i11; i11 = 2) {
                    pinch[i10] = valid[i10] && this.pinchState[i10];
                    i10++;
                }
                float[] ratios = new float[2];
                for (int i12 = 0; i12 < 2; i12++) {
                    ratios[i12] = this.ratioOut[i12];
                }
                boolean[] closing = new boolean[2];
                int i13 = 0;
                for (int i14 = 2; i13 < i14; i14 = 2) {
                    closing[i13] = valid[i13] && this.closingS[i13];
                    i13++;
                }
                long latNs = RangesKt.coerceIn(System.nanoTime() - j.getSubmitNs(), 0L, 400000000L);
                boolean[] palm = new boolean[2];
                for (int i15 = 0; i15 < 2; i15++) {
                    palm[i15] = valid[i15] && this.palmOut[i15];
                }
                this.latest = new HandsFrame(valid, pts, vels, pinch, ratios, closing, latNs, now, palm);
                this.still = this.handStill.tick(valid, pts, pinch[0] || pinch[1] || closing[0] || closing[1], now);
                this.st.setHandState((valid[0] || valid[1]) ? 3 : 2);
                if (valid[0] || valid[1]) {
                    this.lastSeenNs = System.nanoTime();
                }
                return;
            }
        }
    }

    private static final float process$d2(List<NormalizedLandmark> list, int ow, int oh, int a, int b) {
        float ddx = (list.get(a).x() - list.get(b).x()) * ow;
        float ddy = (list.get(a).y() - list.get(b).y()) * oh;
        return (float) Math.sqrt((ddx * ddx) + (ddy * ddy));
    }
}
