package com.stormvr.app.vrroom;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.media.Image;
import android.opengl.GLES20;
import android.opengl.GLSurfaceView;
import android.opengl.Matrix;
import android.os.Process;
import android.os.SystemClock;
import android.util.Log;
import android.view.Surface;
import com.google.ar.core.Camera;
import com.google.ar.core.CameraIntrinsics;
import com.google.ar.core.Coordinates2d;
import com.google.ar.core.Frame;
import com.google.ar.core.PointCloud;
import com.google.ar.core.Pose;
import com.google.ar.core.Session;
import com.google.ar.core.TrackingState;
import com.limelight.nvstream.http.NvHTTP;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.LockSupport;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: VrRenderer.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000ü\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0014\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0018\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0015\n\u0002\b7\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u0016\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u0000\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\b+\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\bl\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u0000 ´\u00032\u00020\u00012\u00020\u0002:\u0004´\u0003µ\u0003B3\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0014\u0010\t\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0012\u0004\u0012\u00020\f0\n¢\u0006\u0002\u0010\rJ\t\u0010¦\u0002\u001a\u00020\fH\u0002J\u0087\u0001\u0010§\u0002\u001a\u00020\f2\u0007\u0010¨\u0002\u001a\u00020\u00112\u0007\u0010©\u0002\u001a\u00020\u00112\u0007\u0010ª\u0002\u001a\u00020\u00112\u0007\u0010«\u0002\u001a\u00020\u00112\u0007\u0010¬\u0002\u001a\u00020\u00112\u0007\u0010\u00ad\u0002\u001a\u00020\u00112\u0007\u0010®\u0002\u001a\u00020\u00112\u0007\u0010¯\u0002\u001a\u00020\u00112\u0007\u0010°\u0002\u001a\u00020\u00112\u0007\u0010±\u0002\u001a\u00020\u00112\u0007\u0010²\u0002\u001a\u00020\u00112\u0007\u0010³\u0002\u001a\u00020\u00112\u0007\u0010´\u0002\u001a\u00020\u00112\u0007\u0010µ\u0002\u001a\u00020\u0011H\u0002JS\u0010¶\u0002\u001a\u00020\f2\u0007\u0010·\u0002\u001a\u00020\u00112\u0007\u0010¸\u0002\u001a\u00020\u00112\u0007\u0010¹\u0002\u001a\u00020\u00112\u0007\u0010º\u0002\u001a\u00020\u00112\u0007\u0010»\u0002\u001a\u00020\u00112\u0007\u0010¼\u0002\u001a\u00020\u00112\u0007\u0010½\u0002\u001a\u00020\u001e2\t\b\u0002\u0010¾\u0002\u001a\u00020\u0011H\u0002J\t\u0010¿\u0002\u001a\u000208H\u0002J\t\u0010À\u0002\u001a\u000208H\u0002J\t\u0010Á\u0002\u001a\u000208H\u0002J\u001b\u0010Â\u0002\u001a\u00020,2\u0007\u0010Ã\u0002\u001a\u00020,2\u0007\u0010Ä\u0002\u001a\u00020\u0016H\u0002J\t\u0010Å\u0002\u001a\u00020\fH\u0002JQ\u0010Æ\u0002\u001a\u00020\f2\u0007\u0010Ç\u0002\u001a\u00020\u00112\u0007\u0010È\u0002\u001a\u00020\u00112\u0007\u0010É\u0002\u001a\u00020\u00112\u0007\u0010±\u0002\u001a\u00020\u00112\u0007\u0010²\u0002\u001a\u00020\u00112\u0007\u0010³\u0002\u001a\u00020\u00112\u0007\u0010Ê\u0002\u001a\u00020\u00112\u0007\u0010Ë\u0002\u001a\u00020\u001eH\u0002JQ\u0010Ì\u0002\u001a\u00020\f2\u0007\u0010Í\u0002\u001a\u00020\u00112\u0007\u0010Î\u0002\u001a\u00020\u00112\u0007\u0010Ï\u0002\u001a\u00020\u00112\u0007\u0010Ð\u0002\u001a\u00020\u00112\u0007\u0010Ñ\u0002\u001a\u00020\u00112\u0007\u0010Ò\u0002\u001a\u00020\u00112\u0007\u0010Ó\u0002\u001a\u00020\u00112\u0007\u0010Ô\u0002\u001a\u00020\u0011H\u0002J\t\u0010Õ\u0002\u001a\u00020\fH\u0002J\t\u0010Ö\u0002\u001a\u00020\fH\u0002J\t\u0010×\u0002\u001a\u00020\fH\u0002J\u0014\u0010Ø\u0002\u001a\u00020\f2\t\b\u0002\u0010Ù\u0002\u001a\u00020\u000fH\u0002J$\u0010Ú\u0002\u001a\u00020\f2\u0007\u0010Û\u0002\u001a\u00020,2\u0007\u0010Ü\u0002\u001a\u00020\u00112\u0007\u0010Ý\u0002\u001a\u00020\u000fH\u0002J\t\u0010Þ\u0002\u001a\u00020\fH\u0002J\t\u0010ß\u0002\u001a\u00020\fH\u0002J\u001b\u0010à\u0002\u001a\u00020\f2\u0007\u0010á\u0002\u001a\u0002082\u0007\u0010â\u0002\u001a\u00020,H\u0002J\u0012\u0010ã\u0002\u001a\u00020\f2\u0007\u0010ä\u0002\u001a\u00020,H\u0002J\u0012\u0010å\u0002\u001a\u00020\f2\u0007\u0010æ\u0002\u001a\u00020\u001eH\u0002J\t\u0010ç\u0002\u001a\u00020\fH\u0002Ju\u0010è\u0002\u001a\u00020\f2\u0007\u0010é\u0002\u001a\u00020,2\u0007\u0010·\u0002\u001a\u00020\u00112\u0007\u0010¸\u0002\u001a\u00020\u00112\u0007\u0010¹\u0002\u001a\u00020\u00112\u0007\u0010ê\u0002\u001a\u00020\u00112\u0007\u0010ë\u0002\u001a\u00020\u00112\u0007\u0010ì\u0002\u001a\u00020\u00112\u0007\u0010¨\u0002\u001a\u00020\u00112\u0007\u0010©\u0002\u001a\u00020\u00112\u0007\u0010ª\u0002\u001a\u00020\u00112\u0007\u0010Ê\u0002\u001a\u00020\u00112\u0007\u0010Û\u0002\u001a\u00020\u0011H\u0002J\t\u0010í\u0002\u001a\u00020\fH\u0002J\t\u0010î\u0002\u001a\u00020\fH\u0002J\t\u0010ï\u0002\u001a\u00020\fH\u0002J-\u0010ð\u0002\u001a\u00020\f2\u0007\u0010ñ\u0002\u001a\u00020\u00112\u0007\u0010ò\u0002\u001a\u00020\u00112\u0007\u0010ó\u0002\u001a\u00020\u00112\u0007\u0010ô\u0002\u001a\u00020\u0011H\u0002JD\u0010õ\u0002\u001a\u00020\f2\f\u0010ö\u0002\u001a\u00070ü\u0001R\u00020\u00002\u0007\u0010÷\u0002\u001a\u00020\u00112\u0007\u0010ø\u0002\u001a\u00020\u00112\u0007\u0010Ê\u0002\u001a\u00020\u00112\u0007\u0010Û\u0002\u001a\u00020\u00112\u0007\u0010ù\u0002\u001a\u00020\u0011H\u0002J\u0012\u0010ú\u0002\u001a\u00020\f2\u0007\u0010û\u0002\u001a\u00020\u001eH\u0002J\t\u0010ü\u0002\u001a\u00020\fH\u0002J\u0013\u0010ý\u0002\u001a\u00020,2\b\u0010þ\u0002\u001a\u00030ÿ\u0002H\u0002J\t\u0010\u0080\u0003\u001a\u00020\fH\u0002J\u001b\u0010\u0081\u0003\u001a\u00020\f2\u0007\u0010Ê\u0002\u001a\u00020,2\u0007\u0010Û\u0002\u001a\u00020,H\u0002J\u001d\u0010\u0082\u0003\u001a\u00020\f2\t\u0010\u0083\u0003\u001a\u0004\u0018\u00010\u00132\u0007\u0010\u0084\u0003\u001a\u00020,H\u0016J\u0015\u0010\u0085\u0003\u001a\u00020\f2\n\u0010\u0086\u0003\u001a\u0005\u0018\u00010\u0087\u0003H\u0016J\u0015\u0010\u0088\u0003\u001a\u00020\f2\n\u0010\u0086\u0003\u001a\u0005\u0018\u00010\u0087\u0003H\u0002J\u0013\u0010\u0089\u0003\u001a\u00020\f2\b\u0010\u008a\u0003\u001a\u00030\u008b\u0003H\u0016J'\u0010\u008c\u0003\u001a\u00020\f2\n\u0010\u0086\u0003\u001a\u0005\u0018\u00010\u0087\u00032\u0007\u0010Ê\u0002\u001a\u00020,2\u0007\u0010Û\u0002\u001a\u00020,H\u0016J!\u0010\u008d\u0003\u001a\u00020\f2\n\u0010\u0086\u0003\u001a\u0005\u0018\u00010\u0087\u00032\n\u0010\u008e\u0003\u001a\u0005\u0018\u00010\u008f\u0003H\u0016J\t\u0010\u0090\u0003\u001a\u00020\fH\u0002J\u0012\u0010\u0091\u0003\u001a\u00020\f2\u0007\u0010ô\u0002\u001a\u00020\u001eH\u0002J\u001b\u0010\u0092\u0003\u001a\u00020,2\u0007\u0010\u0093\u0003\u001a\u00020\u00162\u0007\u0010\u0094\u0003\u001a\u00020\u0016H\u0002J-\u0010\u0095\u0003\u001a\u00020\f2\u0007\u0010\u0096\u0003\u001a\u00020\u00112\u0007\u0010\u0097\u0003\u001a\u00020\u00112\u0007\u0010\u0098\u0003\u001a\u00020\u00112\u0007\u0010\u0099\u0003\u001a\u00020\u000fH\u0002J-\u0010\u009a\u0003\u001a\u00020\f2\u0007\u0010½\u0002\u001a\u00020\u001e2\u0007\u0010¾\u0002\u001a\u00020\u00112\u0007\u0010º\u0002\u001a\u00020\u00112\u0007\u0010»\u0002\u001a\u00020\u0011H\u0002J?\u0010\u009b\u0003\u001a\u00020\f2\u0007\u0010ñ\u0002\u001a\u00020,2\u0007\u0010ò\u0002\u001a\u00020,2\u0007\u0010Ê\u0002\u001a\u00020,2\u0007\u0010Û\u0002\u001a\u00020,2\u0007\u0010\u009c\u0003\u001a\u00020\u00112\u0007\u0010\u009d\u0003\u001a\u00020\u0011H\u0002J\u001b\u0010\u009e\u0003\u001a\u00020\f2\u0007\u0010\u009f\u0003\u001a\u00020\u001c2\u0007\u0010û\u0002\u001a\u00020\u001eH\u0002J\t\u0010 \u0003\u001a\u00020\fH\u0002J\u001b\u0010¡\u0003\u001a\u00020\u001e2\u0007\u0010½\u0002\u001a\u00020\u001e2\u0007\u0010¢\u0003\u001a\u00020\u0011H\u0002J\t\u0010£\u0003\u001a\u00020\fH\u0002J\u0007\u0010¤\u0003\u001a\u00020\fJ\t\u0010¥\u0003\u001a\u00020\fH\u0002J\u0007\u0010¦\u0003\u001a\u00020\fJ0\u0010§\u0003\u001a\u00020\f2\b\u0010þ\u0002\u001a\u00030ÿ\u00022\b\u0010¨\u0003\u001a\u00030©\u00032\b\u0010\u0090\u0002\u001a\u00030\u0092\u00022\u0007\u0010ª\u0003\u001a\u00020\u000fH\u0002J\u0012\u0010«\u0003\u001a\u0002082\u0007\u0010\u0084\u0003\u001a\u00020\u001eH\u0002J\u001b\u0010¬\u0003\u001a\u00020\f2\u0007\u0010\u00ad\u0003\u001a\u00020\u00112\u0007\u0010®\u0003\u001a\u00020\u0011H\u0002J\t\u0010¯\u0003\u001a\u00020\fH\u0002J\t\u0010°\u0003\u001a\u00020\fH\u0002J\u001b\u0010±\u0003\u001a\u00020\f2\u0007\u0010²\u0003\u001a\u00020\u001e2\u0007\u0010û\u0002\u001a\u00020\u001eH\u0002J\u0012\u0010³\u0003\u001a\u00020\u00112\u0007\u0010\u0084\u0003\u001a\u00020\u0011H\u0002R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082D¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0015\u001a\u00020\u0016X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u000e\u0010\u001b\u001a\u00020\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010 \u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u001c\u0010%\u001a\u0004\u0018\u00010&X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\u000e\u0010+\u001a\u00020,X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u00020\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u000201X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u00102\u001a\b\u0012\u0004\u0012\u00020\u001e03X\u0082\u0004¢\u0006\u0004\n\u0002\u00104R\u000e\u00105\u001a\u00020\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00106\u001a\u00020,X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00107\u001a\u000208X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00109\u001a\u000208X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010:\u001a\u00020,X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010;\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010<\u001a\u00020,X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010=\u001a\u00020\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010>\u001a\u000208X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010?\u001a\u00020,X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010@\u001a\u00020AX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010B\u001a\u00020\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010C\u001a\u00020\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010D\u001a\u00020\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010E\u001a\u00020\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010F\u001a\u00020\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010G\u001a\u00020\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010H\u001a\u00020\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010I\u001a\u00020\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010J\u001a\u00020\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010K\u001a\u00020\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010L\u001a\u00020\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010M\u001a\u00020\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010N\u001a\u00020\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010O\u001a\u00020\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010P\u001a\u00020\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010Q\u001a\u00020\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010R\u001a\u00020\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010S\u001a\u00020\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010T\u001a\u00020\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010U\u001a\u00020\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010V\u001a\u00020\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010W\u001a\u00020\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010X\u001a\u00020\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010Y\u001a\u00020\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010Z\u001a\u00020\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010[\u001a\u00020\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\\\u001a\u00020\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010]\u001a\u00020\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010^\u001a\u00020\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010_\u001a\u00020\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010`\u001a\u00020\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010a\u001a\u00020\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010b\u001a\u00020\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010c\u001a\u00020\u0016X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bd\u0010\u0018\"\u0004\be\u0010\u001aR\u001a\u0010f\u001a\u00020\u001eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bg\u0010h\"\u0004\bi\u0010jR\u000e\u0010k\u001a\u00020,X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010l\u001a\u00020\u0011X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010m\u001a\u00020,X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010n\u001a\u000208X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010o\u001a\u00020,X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010p\u001a\u00020,X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010q\u001a\u00020,X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010r\u001a\u00020\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010s\u001a\u00020\u0011X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010t\u001a\u00020\u0011X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010u\u001a\u00020\u0011X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010v\u001a\u00020,X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010w\u001a\u00020\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010x\u001a\u00020yX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010z\u001a\u00020yX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010{\u001a\u00020,X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010|\u001a\u00020,X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010}\u001a\u00020,X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010~\u001a\u00020,X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u007f\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010\u0080\u0001\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u0081\u0001\u001a\u0004\u0018\u00010\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000f\u0010\u0082\u0001\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010\u0083\u0001\u001a\u00020,X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010\u0084\u0001\u001a\u00020,X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010\u0085\u0001\u001a\u00020,X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010\u0086\u0001\u001a\u00020,X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010\u0087\u0001\u001a\u00020,X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010\u0088\u0001\u001a\u00020,X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010\u0089\u0001\u001a\u00020,X\u0082D¢\u0006\u0002\n\u0000R\u000f\u0010\u008a\u0001\u001a\u00020,X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010\u008b\u0001\u001a\u00020,X\u0082\u000e¢\u0006\u0002\n\u0000R\u0017\u0010\u008c\u0001\u001a\b\u0012\u0004\u0012\u00020\u001e03X\u0082\u0004¢\u0006\u0004\n\u0002\u00104R\u0017\u0010\u008d\u0001\u001a\b\u0012\u0004\u0012\u00020\u001e03X\u0082\u0004¢\u0006\u0004\n\u0002\u00104R\u000f\u0010\u008e\u0001\u001a\u000201X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u008f\u0001\u001a\b\u0012\u0004\u0012\u00020\u001e03X\u0082\u0004¢\u0006\u0004\n\u0002\u00104R\u0010\u0010\u0090\u0001\u001a\u00030\u0091\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u000f\u0010\u0092\u0001\u001a\u00020,X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010\u0093\u0001\u001a\u00020,X\u0082\u000e¢\u0006\u0002\n\u0000R\u0017\u0010\u0094\u0001\u001a\b\u0012\u0004\u0012\u00020\u001e03X\u0082\u0004¢\u0006\u0004\n\u0002\u00104R\u000f\u0010\u0095\u0001\u001a\u000201X\u0082\u0004¢\u0006\u0002\n\u0000R\u000f\u0010\u0096\u0001\u001a\u000201X\u0082\u0004¢\u0006\u0002\n\u0000R\u000f\u0010\u0097\u0001\u001a\u00020,X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010\u0098\u0001\u001a\u00020\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0013\u0010\u0099\u0001\u001a\u00020\u000f8F¢\u0006\u0007\u001a\u0005\b\u009a\u0001\u0010\"R\u000f\u0010\u009b\u0001\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010\u009c\u0001\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010\u009d\u0001\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u009e\u0001\u001a\u0005\u0018\u00010\u009f\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010 \u0001\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010¡\u0001\u001a\u00020,X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010¢\u0001\u001a\u00020\u0011X\u0082D¢\u0006\u0002\n\u0000R\u000f\u0010£\u0001\u001a\u00020\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000f\u0010¤\u0001\u001a\u00020\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010¥\u0001\u001a\u00020\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010¦\u0001\u001a\u00020\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010§\u0001\u001a\u00020\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010¨\u0001\u001a\u00020\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000f\u0010©\u0001\u001a\u00020\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010ª\u0001\u001a\u00020,X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010«\u0001\u001a\u00020,X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010¬\u0001\u001a\u00020,X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010\u00ad\u0001\u001a\u000208X\u0082\u0004¢\u0006\u0002\n\u0000R\u000f\u0010®\u0001\u001a\u00020,X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010¯\u0001\u001a\u00020\u001e8BX\u0082\u0004¢\u0006\u0007\u001a\u0005\b°\u0001\u0010hR\u0017\u0010±\u0001\u001a\u00020,8BX\u0082\u0004¢\u0006\b\u001a\u0006\b²\u0001\u0010³\u0001R\u0010\u0010´\u0001\u001a\u00030µ\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u000f\u0010¶\u0001\u001a\u00020\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000f\u0010·\u0001\u001a\u00020\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000f\u0010¸\u0001\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010¹\u0001\u001a\u00020,X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010º\u0001\u001a\u00020,X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010»\u0001\u001a\u00020,X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010¼\u0001\u001a\u000201X\u0082\u0004¢\u0006\u0002\n\u0000R\u000f\u0010½\u0001\u001a\u00020AX\u0082\u0004¢\u0006\u0002\n\u0000R\u000f\u0010¾\u0001\u001a\u00020,X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010¿\u0001\u001a\u00020,X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010À\u0001\u001a\u00020\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000f\u0010Á\u0001\u001a\u00020\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000f\u0010Â\u0001\u001a\u00020\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000f\u0010Ã\u0001\u001a\u00020,X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010Ä\u0001\u001a\u00020,X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010Å\u0001\u001a\u00020\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000f\u0010Æ\u0001\u001a\u00020,X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010Ç\u0001\u001a\u00020,X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010È\u0001\u001a\u00020AX\u0082\u0004¢\u0006\u0002\n\u0000R5\u0010É\u0001\u001a\u0018\u0012\u0004\u0012\u00020\u0016\u0012\u0005\u0012\u00030Ë\u0001\u0012\u0004\u0012\u00020\f\u0018\u00010Ê\u0001X\u0086\u000e¢\u0006\u0012\n\u0000\u001a\u0006\bÌ\u0001\u0010Í\u0001\"\u0006\bÎ\u0001\u0010Ï\u0001R\u001c\u0010\t\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0012\u0004\u0012\u00020\f0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010Ð\u0001\u001a\u00020\u001e8BX\u0082\u0004¢\u0006\u0007\u001a\u0005\bÑ\u0001\u0010hR\u0017\u0010Ò\u0001\u001a\u00020,8BX\u0082\u0004¢\u0006\b\u001a\u0006\bÓ\u0001\u0010³\u0001R\u000f\u0010Ô\u0001\u001a\u00020\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010Õ\u0001\u001a\u00020AX\u0082\u0004¢\u0006\u0002\n\u0000R\u000f\u0010Ö\u0001\u001a\u000208X\u0082\u0004¢\u0006\u0002\n\u0000R\u000f\u0010×\u0001\u001a\u00020\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000f\u0010Ø\u0001\u001a\u00020AX\u0082\u0004¢\u0006\u0002\n\u0000R\u000f\u0010Ù\u0001\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010Ú\u0001\u001a\u00020\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000f\u0010Û\u0001\u001a\u00020\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0018\u0010Ü\u0001\u001a\u000b Ý\u0001*\u0004\u0018\u00010808X\u0082\u0004¢\u0006\u0002\n\u0000R\u000f\u0010Þ\u0001\u001a\u00020,X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010ß\u0001\u001a\u00020,X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010à\u0001\u001a\u00020,X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010á\u0001\u001a\u00020,X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010â\u0001\u001a\u00020,X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010ã\u0001\u001a\u00020,X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010ä\u0001\u001a\u00020,X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010å\u0001\u001a\u00020,X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010æ\u0001\u001a\u00020\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000f\u0010ç\u0001\u001a\u00020,X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010è\u0001\u001a\u00020\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000f\u0010é\u0001\u001a\u00020\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000f\u0010ê\u0001\u001a\u00020\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000f\u0010ë\u0001\u001a\u00020\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000f\u0010ì\u0001\u001a\u00020\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000f\u0010í\u0001\u001a\u00020\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000f\u0010î\u0001\u001a\u00020\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000f\u0010ï\u0001\u001a\u00020\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000f\u0010ð\u0001\u001a\u00020,X\u0082D¢\u0006\u0002\n\u0000R\u0011\u0010ñ\u0001\u001a\u0004\u0018\u00010\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u001f\u0010ò\u0001\u001a\u00020,X\u0086\u000e¢\u0006\u0012\n\u0000\u001a\u0006\bó\u0001\u0010³\u0001\"\u0006\bô\u0001\u0010õ\u0001R\u0010\u0010ö\u0001\u001a\u00030÷\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u000f\u0010ø\u0001\u001a\u000208X\u0082\u0004¢\u0006\u0002\n\u0000R\u000f\u0010ù\u0001\u001a\u00020,X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0018\u0010ú\u0001\u001a\u000b Ý\u0001*\u0004\u0018\u00010808X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010û\u0001\u001a\u00070ü\u0001R\u00020\u0000X\u0082.¢\u0006\u0002\n\u0000R\u0014\u0010ý\u0001\u001a\u00070ü\u0001R\u00020\u0000X\u0082.¢\u0006\u0002\n\u0000R\u0014\u0010þ\u0001\u001a\u00070ü\u0001R\u00020\u0000X\u0082.¢\u0006\u0002\n\u0000R\u0011\u0010ÿ\u0001\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R!\u0010\u0080\u0002\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b\u0081\u0002\u0010\u0082\u0002\"\u0006\b\u0083\u0002\u0010\u0084\u0002R\u0012\u0010\u0085\u0002\u001a\u0005\u0018\u00010\u0086\u0002X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0087\u0002\u001a\u0005\u0018\u00010\u0086\u0002X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010\u0088\u0002\u001a\u00020\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000f\u0010\u0089\u0002\u001a\u00020\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000f\u0010\u008a\u0002\u001a\u00020,X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010\u008b\u0002\u001a\u00020,X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010\u008c\u0002\u001a\u00020\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000f\u0010\u008d\u0002\u001a\u00020\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000f\u0010\u008e\u0002\u001a\u00020\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000f\u0010\u008f\u0002\u001a\u00020\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000f\u0010\u0090\u0002\u001a\u00020\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\"\u0010\u0091\u0002\u001a\u0005\u0018\u00010\u0092\u0002X\u0086\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b\u0093\u0002\u0010\u0094\u0002\"\u0006\b\u0095\u0002\u0010\u0096\u0002R\u000f\u0010\u0097\u0002\u001a\u00020,X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010\u0098\u0002\u001a\u00020,X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010\u0099\u0002\u001a\u00020,X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000f\u0010\u009a\u0002\u001a\u00020,X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010\u009b\u0002\u001a\u00020\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000f\u0010\u009c\u0002\u001a\u00020\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000f\u0010\u009d\u0002\u001a\u00020\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000f\u0010\u009e\u0002\u001a\u00020\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000f\u0010\u009f\u0002\u001a\u00020\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000f\u0010 \u0002\u001a\u00020,X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010¡\u0002\u001a\u00020\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000f\u0010¢\u0002\u001a\u00020\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000f\u0010£\u0002\u001a\u00020\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000f\u0010¤\u0002\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010¥\u0002\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006¶\u0003"}, d2 = {"Lcom/stormvr/app/vrroom/VrRenderer;", "Landroid/opengl/GLSurfaceView$Renderer;", "Landroid/hardware/SensorEventListener;", "context", "Landroid/content/Context;", "st", "Lcom/stormvr/app/vrroom/VrState;", "ui", "Lcom/stormvr/app/vrroom/VrUi;", "onSurface", "Lkotlin/Function1;", "Landroid/view/Surface;", "", "(Landroid/content/Context;Lcom/stormvr/app/vrroom/VrState;Lcom/stormvr/app/vrroom/VrUi;Lkotlin/jvm/functions/Function1;)V", "FOREARM", "", "OUTLINE_MARGIN", "", "accelSensor", "Landroid/hardware/Sensor;", "angSpeed", "arErr", "", "getArErr", "()Ljava/lang/String;", "setArErr", "(Ljava/lang/String;)V", "arLatNs", "", "arM", "", "arProj", "arRunning", "getArRunning", "()Z", "setArRunning", "(Z)V", "arSession", "Lcom/google/ar/core/Session;", "getArSession", "()Lcom/google/ar/core/Session;", "setArSession", "(Lcom/google/ar/core/Session;)V", "arTexId", "", "arTexSet", "arrivalNs", "ballColor", "ballInit", "", "ballS", "", "[[F", "bgNdc", "bgPos", "bgPosBuf", "Ljava/nio/FloatBuffer;", "bgPosCb", "bgProg", "bgReady", "bgSampler", "bgUv", "bgUvBuf", "bgUvLoc", "bones", "", "cConsole", "cDark", "cEmber", "cFlame", "cFrame", "cGlow", "cGround", "cHandL", "cHandR", "cHandle", "cHandleHot", "cLampHead", "cLaserL", "cLaserR", "cLog", "cMoon", "cOutline", "cPinch", "cPole", "cPressed", "cReticle", "cRock", "cSkyA", "cSkyB", "cSkyC", "cSofa", "cSpeaker", "cWall", "cWall2", "cWand", "cWhite", "cWindowFrame", "cWood", "camErr", "getCamErr", "setCamErr", "camPose", "getCamPose", "()[F", "setCamPose", "([F)V", "cbLensProg", "ceilZ", "curEye", "cylBuf", "dimA", "dimPos", "dimProg", "eyeView", "fireX", "fireY", "floorZ", "fpsCount", "fpsT", "frameAvailable", "Ljava/util/concurrent/atomic/AtomicBoolean;", "frameAvailable2", "fsProg", "geomH", "geomRot", "geomW", "gx", "gy", "gyroSensor", "gz", "hColor", "hCount", "hEye", "hFlat", "hHead", "hModel", "hN", "hNrm", "hPos", "hR", "hRender", "hRenderInit", "hRoot", "hT", "", "hTaper", "hVP", "handCopy", "handOk", "handPin", "handProg", "handRat", "hasSensor", "getHasSensor", "haveRaw", "haveRaw0", "headRun", "headThread", "Ljava/lang/Thread;", "heading0", "height", "ipd", "jointR", "lastAccT", "lastArTs", "lastBallNs", "lastHandsNs", "lastRaw", "lastTrackedNs", "lensDepth", "lensFbo", "lensProg", "lensQuad", "lensTex", "liveMat", "getLiveMat", "liveTexId", "getLiveTexId", "()I", "lock", "", "model", "mvp", "needP0", "olColU", "olLineU", "olNU", "olOk", "olPairs", "olPos", "olProg", "olPx", "olRad", "olRadM", "olRadU", "olRect", "olSeg", "olSegU", "olView", "olVpBuf", "onSoftError", "Lkotlin/Function2;", "", "getOnSoftError", "()Lkotlin/jvm/functions/Function2;", "setOnSoftError", "(Lkotlin/jvm/functions/Function2;)V", "otherMat", "getOtherMat", "otherTexId", "getOtherTexId", "paceNext", "palmBones", "palmBuf", "palmC", "palmIdx", "posInit", "posS", "proj", "quad", "kotlin.jvm.PlatformType", "rColor", "rLight", "rLite", "rMode", "rModel", "rPos", "rScale", "rVP", "raw0", "roomProg", "rotMap", "rotRaw", "rotTmp", "sMap", "sQ", "sRot", "sView", "sbsTex", "segs", "sensor", "sensorOrientation", "getSensorOrientation", "setSensorOrientation", "(I)V", "sm", "Landroid/hardware/SensorManager;", "sphBuf", "sphVerts", "strip", "surfColor", "Lcom/stormvr/app/vrroom/VrRenderer$SurfProg;", "surfExt", "surfUi", "surface", "surface2", "getSurface2", "()Landroid/view/Surface;", "setSurface2", "(Landroid/view/Surface;)V", "surfaceTex", "Landroid/graphics/SurfaceTexture;", "surfaceTex2", "tcIn", "tcOut", "texId", "texId2", "texMat", "texMat2", "tmpC", "tmpTexMat", "tr", "tracker", "Lcom/stormvr/app/vrroom/HandTracker;", "getTracker", "()Lcom/stormvr/app/vrroom/HandTracker;", "setTracker", "(Lcom/stormvr/app/vrroom/HandTracker;)V", "uMvp", "uPos", "uSampler", "uiProg", "vel", "velI", "view", "vp", "vpMono", "width", "xfA", "xfB", "xfM", "yawInit", "yawOff", "baseGlState", "basis", "ux", "uy", "uz", "vx", "vy", "vz", "nx", "ny", "nz", "tx", "ty", "tz", "su", "sv", "box", "cx", "cy", "cz", "sx", "sy", "sz", "c", "mode", "buildCylinder", "buildSphere", "cameraQuadForVisor", "compile", "type", "src", "drawBackground", "drawBeam", "ox", "oy", "oz", "w", "color", "drawBone", "ax", "ay", "az", "bx", "by", "bz", "r0", "r1", "drawBrowserWindow", "drawCbHud", "drawDim", "drawFullscreen", "toLensFbo", "drawHandBody", "h", "infl", "flat", "drawHands", "drawLasers", "drawMesh", "buf", "count", "drawNight", "theme", "drawOutline2D", "vpm", "drawOverlays", "drawPanelQuad", "tex", "rx", "ry", "rz", "drawRoom", "drawScene", "drawSecondWindow", "drawSphere", "x", "y", "z", "r", "drawSurf", "p", "s0", "z0", "depth", "eyeToSceneFromAr", "out", "headLoop", "imageRotation", "frame", "Lcom/google/ar/core/Frame;", "lensPass", "makeLensTarget", "onAccuracyChanged", "s", "a", "onDrawFrame", "gl", "Ljavax/microedition/khronos/opengles/GL10;", "onDrawFrameInner", "onSensorChanged", "e", "Landroid/hardware/SensorEvent;", "onSurfaceChanged", "onSurfaceCreated", "config", "Ljavax/microedition/khronos/egl/EGLConfig;", "pace", "predictRotation", "program", "vs", "fs", "publishHeadPose", "px", "py", "pz", "posOk", "quadRoom", "renderEye", "shift", "fov", "rotationAt", "tNs", "sampleHead", "shade", "f", "startHeadSampler", "startSensors", "stopHeadSampler", "stopSensors", "submitHandFrame", "intr", "Lcom/google/ar/core/CameraIntrinsics;", "useArPose", "toBuf", "updateAr", "imuFx", "imuFy", "updateHands", "updateHead", "viewToHeadQuat", "v", "wrap", "Companion", "SurfProg", "app_arcoreDebug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class VrRenderer implements GLSurfaceView.Renderer, SensorEventListener {
    private static final String BG_FS = "\n            #extension GL_OES_EGL_image_external : require\n            precision mediump float;\n            uniform samplerExternalOES uTexture;\n            varying vec2 vUV;\n            void main() { gl_FragColor = texture2D(uTexture, vUV); }\n        ";
    private static final String BG_VS = "\n            attribute vec2 aPos;\n            attribute vec2 aUV;\n            varying vec2 vUV;\n            void main() {\n                vUV = aUV;\n                gl_Position = vec4(aPos, 0.0, 1.0);\n            }\n        ";
    private static final String EXT_FS = "\n            #extension GL_OES_EGL_image_external : require\n            #ifdef GL_FRAGMENT_PRECISION_HIGH\n            precision highp float;\n            #else\n            precision mediump float;\n            #endif\n            uniform samplerExternalOES uTexture;\n            uniform vec4 uRound;      // x,y = largura/altura da tela (m); z = raio dos cantos (m); w = opacidade (0 = usar 1)\n            varying vec2 vUV;\n            varying vec2 vUI;\n            void main() {\n                vec4 c = texture2D(uTexture, vUV);\n                if (uRound.z > 0.0) {\n                    vec2 sz = uRound.xy;\n                    vec2 q = abs(vUI - 0.5) * sz - (sz * 0.5 - vec2(uRound.z));\n                    float d = length(max(q, 0.0)) - uRound.z;\n                    c.a = 1.0 - smoothstep(-0.004, 0.001, d);\n                    if (c.a < 0.01) discard;\n                }\n                if (uRound.w > 0.0) c.a *= uRound.w;\n                gl_FragColor = c;\n            }\n        ";
    private static final String HAND_FS = "\n            precision mediump float;\n            uniform vec4 uColor;\n            uniform float uFlat;      // 1 = cor chapada (contorno), sem iluminação\n            uniform vec3 uEye;\n            varying vec3 vN;\n            varying vec3 vW;\n            void main() {\n                if (uFlat > 1.5) {                                   // preenchimento translúcido com brilho na borda (mão em contorno)\n                    vec3 n0 = normalize(vN); vec3 v0 = normalize(uEye - vW);\n                    float rim = 1.0 - clamp(abs(dot(n0, v0)), 0.0, 1.0);\n                    float a0 = 0.15 + 0.55 * smoothstep(0.30, 0.95, rim);\n                    gl_FragColor = vec4(uColor.rgb, a0); return;\n                }\n                if (uFlat > 0.5) { gl_FragColor = uColor; return; }\n                vec3 n = normalize(vN);\n                vec3 v = normalize(uEye - vW);\n                if (dot(n, v) < 0.0) n = -n;\n                vec3 l = normalize(vec3(0.3, -0.5, 0.8));\n                float diff = 0.42 + 0.58 * max(dot(n, l), 0.0);\n                float rim = pow(1.0 - clamp(dot(n, v), 0.0, 1.0), 2.5);\n                vec3 col = uColor.rgb * diff + vec3(0.35, 0.70, 1.0) * rim * 0.65;\n                gl_FragColor = vec4(col, uColor.a);\n            }\n        ";
    private static final String HAND_VS = "\n            uniform mat4 uVP;\n            uniform mat4 uModel;\n            uniform float uTaper;\n            attribute vec3 aPos;\n            attribute vec3 aNrm;\n            varying vec3 vN;\n            varying vec3 vW;\n            void main() {\n                float k = mix(1.0, uTaper, clamp(aPos.z, 0.0, 1.0));\n                vec4 w = uModel * vec4(aPos.xy * k, aPos.z, 1.0);\n                vW = w.xyz;\n                vN = (uModel * vec4(aNrm, 0.0)).xyz;\n                gl_Position = uVP * w;\n            }\n        ";
    private static final String OL_FS = "\n            #ifdef GL_FRAGMENT_PRECISION_HIGH\n            precision highp float;\n            #else\n            precision mediump float;\n            #endif\n            const int N = 48;\n            uniform vec4 uSeg[N];     // segmentos (x0,y0,x1,y1) em pixels (origem no centro)\n            uniform float uRad[N];    // raio de cada segmento em pixels\n            uniform int uN;\n            uniform vec2 uLine;       // x = meia espessura da linha (px), y = largura do halo (px)\n            uniform vec3 uCol;\n            varying vec2 vPx;\n            void main() {\n                float d = 100000.0;\n                for (int i = 0; i < N; i++) {\n                    if (i >= uN) break;\n                    vec2 a = uSeg[i].xy;\n                    vec2 ba = uSeg[i].zw - a;\n                    vec2 pa = vPx - a;\n                    float h = clamp(dot(pa, ba) / max(dot(ba, ba), 0.0001), 0.0, 1.0);\n                    d = min(d, length(pa - ba * h) - uRad[i]);\n                }\n                float ad = abs(d);\n                float line = 1.0 - smoothstep(uLine.x - 0.8, uLine.x + 0.8, ad);\n                float glow = (1.0 - smoothstep(0.0, uLine.y, ad)) * 0.16;\n                float a = max(line * 0.96, glow);\n                if (a < 0.01) discard;\n                gl_FragColor = vec4(uCol, a);\n            }\n        ";
    public static final int OL_N = 48;
    private static final String OL_VS = "\n            attribute vec2 aPos;\n            uniform vec4 uRect;       // x0,y0,x1,y1 em NDC (retângulo em volta das mãos)\n            uniform vec2 uView;       // largura/altura do viewport em pixels\n            varying vec2 vPx;\n            void main() {\n                vec2 ndc = mix(uRect.xy, uRect.zw, aPos * 0.5 + 0.5);\n                vPx = ndc * uView * 0.5;\n                gl_Position = vec4(ndc, 0.0, 1.0);\n            }\n        ";
    private static final String ROOM_FS = "\n            #ifdef GL_FRAGMENT_PRECISION_HIGH\n            precision highp float;\n            #else\n            precision mediump float;\n            #endif\n            uniform vec4 uColor;\n            uniform float uMode;\n            uniform vec2 uScale;\n            uniform vec4 uLight;\n            uniform float uLite;\n            varying vec2 vPos;\n            varying vec3 vW;\n\n            float hash(vec2 p) { return fract(sin(dot(p, vec2(127.1, 311.7))) * 43758.5453); }\n\n            float vnoise(vec2 p) {\n                vec2 i = floor(p); vec2 f = fract(p);\n                f = f * f * (3.0 - 2.0 * f);\n                return mix(mix(hash(i), hash(i + vec2(1.0, 0.0)), f.x), mix(hash(i + vec2(0.0, 1.0)), hash(i + vec2(1.0, 1.0)), f.x), f.y);\n            }\n\n            void main() {\n                vec2 m = (vPos + 0.5) * uScale;\n                vec3 col = uColor.rgb;\n                float alpha = uColor.a;\n                int mode = int(uMode + 0.5);\n\n                if (mode == 8) { gl_FragColor = uColor; return; }\n\n                if (mode == 4) {                       // brilho radial (ambilight)\n                    float r = length(vPos * 2.0);\n                    float a = pow(clamp(1.0 - r, 0.0, 1.0), 2.0) * uColor.a;\n                    gl_FragColor = vec4(uColor.rgb, a);\n                    return;\n                }\n\n                if (mode == 20) {                      // CÉU NOTURNO ESTRELADO (uColor.r: 0 = lua, 1 = aurora)\n                    vec3 d = normalize(vW);\n                    float el = d.z;\n                    float az = atan(d.x, d.y);\n                    float lun = uColor.r > 1.5 ? 1.0 : 0.0;                       // 2 = superfície da LUA: vácuo, céu totalmente preto e cheio de estrelas\n                    float aur = (uColor.r > 0.5 && lun < 0.5) ? 1.0 : 0.0;\n                    vec3 sky = mix(vec3(0.012, 0.016, 0.040), vec3(0.000, 0.001, 0.014), clamp(el * 1.5, 0.0, 1.0));\n                    sky += vec3(0.035, 0.045, 0.095) * pow(clamp(1.0 - abs(el) * 2.5, 0.0, 1.0), 2.0);\n                    sky *= 1.0 - 0.92 * lun;\n                    vec2 sp = vec2(az, asin(clamp(el, -1.0, 1.0)));\n                    for (int k = 0; k < 3; k++) {\n                        float kf = float(k);\n                        float sc = 38.0 + 66.0 * kf;\n                        float th = 0.9925 - 0.006 * kf;\n                        vec2 g = sp * sc * vec2(1.0, 1.6);\n                        vec2 cell = floor(g);\n                        float h = hash(cell + kf * 17.0);\n                        if (h > th) {\n                            vec2 f = fract(g) - vec2(0.5);\n                            float br = 0.35 + 0.65 * hash(cell + 3.7);\n                            float s = br * smoothstep(0.42, 0.0, length(f));\n                            vec3 tint = mix(vec3(0.75, 0.85, 1.0), vec3(1.0, 0.90, 0.70), hash(cell + 9.1));\n                            sky += tint * s * (1.4 - 0.35 * kf) * (1.0 + 0.7 * lun);\n                        }\n                    }\n                    float bm = dot(d, normalize(vec3(0.45, -0.35, 0.82)));\n                    sky += vec3(0.075, 0.085, 0.14) * exp(-bm * bm * 16.0) * (0.55 + 0.45 * vnoise(sp * vec2(14.0, 22.0)));\n                    float cm = max(dot(d, normalize(vec3(-0.45, 0.75, 0.50))), 0.0);\n                    sky += (1.0 - aur) * (1.0 - lun) * vec3(0.22, 0.27, 0.42) * (pow(cm, 24.0) * 0.55 + pow(cm, 6.0) * 0.10);\n                    if (aur > 0.5) {\n                        float t = az * 2.2 + sin(el * 6.0 + az * 1.7) * 0.7 + vnoise(vec2(az * 3.0, el * 4.0)) * 1.2;\n                        float ribbon = pow(0.5 + 0.5 * sin(t * 3.0), 5.0);\n                        float vert = smoothstep(0.10, 0.34, el) * smoothstep(0.92, 0.45, el);\n                        vec3 ac = mix(vec3(0.10, 0.95, 0.55), vec3(0.45, 0.30, 0.95), smoothstep(0.25, 0.75, el));\n                        sky += ac * ribbon * vert * 0.55;\n                    }\n                    float ridge = mix(0.040 + 0.055 * sin(az * 3.0 + 1.0) + 0.030 * sin(az * 7.0 + 2.0) + 0.018 * sin(az * 19.0) + 0.010 * hash(vec2(floor(az * 70.0), 1.0)), 0.006 + 0.010 * sin(az * 5.0) + 0.006 * sin(az * 13.0 + 1.0), lun);\n                    if (el < ridge) {\n                        float rim = smoothstep(ridge - 0.012, ridge, el);\n                        sky = (vec3(0.004, 0.006, 0.013) + rim * (0.02 + 0.03 * aur) * vec3(0.6, 0.8, 1.0)) * (1.0 - 0.6 * lun) + lun * vec3(0.05, 0.05, 0.05);\n                    }\n                    gl_FragColor = vec4(sky, 1.0);\n                    return;\n                }\n\n                if (mode == 21) {                      // LUA (fora de escala) com halo\n                    vec2 p0 = vPos * 2.0;\n                    float rr = length(p0);\n                    float R = 0.26;\n                    if (rr > R) {\n                        float halo = exp(-(rr - R) * 6.5) * 0.55;\n                        gl_FragColor = vec4(0.55, 0.64, 0.90, halo * smoothstep(1.0, 0.55, rr));\n                        return;\n                    }\n                    vec2 p = p0 / R;\n                    float zz = sqrt(max(1.0 - dot(p, p), 0.0));\n                    vec3 nn = vec3(p.x, p.y, zz);\n                    float diff = 0.60 + 0.40 * clamp(dot(nn, normalize(vec3(-0.45, 0.35, 0.80))), 0.0, 1.0);\n                    float mare = smoothstep(0.50, 0.66, vnoise(p * 2.3 + 3.0) * 0.65 + vnoise(p * 5.5) * 0.35);\n                    float crater = smoothstep(0.74, 0.84, vnoise(p * 13.0)) * 0.14;\n                    float alb = mix(0.98, 0.58, mare) - crater;\n                    gl_FragColor = vec4(vec3(0.96, 0.94, 0.86) * alb * diff, smoothstep(1.0, 0.975, length(p)));\n                    return;\n                }\n\n                if (mode == 24) {                      // CHÃO DA LUA: regolito cinza com crateras e brilho azulado da Terra\n                    vec2 w = vW.xy;\n                    float dist = length(w);\n                    float n1 = vnoise(w * 0.35) * 0.5 + vnoise(w * 1.7) * 0.3 + vnoise(w * 7.0) * 0.2;\n                    vec2 cg = w * 0.55;\n                    vec2 ci = floor(cg);\n                    vec2 cf = fract(cg) - 0.5 - (vec2(hash(ci), hash(ci + 7.0)) - 0.5) * 0.5;\n                    float cr = length(cf);\n                    float cs = 0.16 + 0.20 * hash(ci + 3.0);\n                    float has = step(0.55, hash(ci));\n                    float bowl = smoothstep(cs, cs * 0.55, cr) * has;\n                    float rimz = smoothstep(cs * 1.30, cs, cr) * (1.0 - smoothstep(cs, cs * 0.82, cr)) * has;\n                    vec3 col = vec3(0.46, 0.45, 0.43) * (0.50 + 0.80 * n1);\n                    col *= 1.0 - 0.38 * bowl;\n                    col += vec3(0.12) * rimz;\n                    col += vec3(0.008, 0.016, 0.034);\n                    col *= 1.0 - 0.55 * smoothstep(8.0, 38.0, dist);\n                    gl_FragColor = vec4(col, 1.0);\n                    return;\n                }\n\n                if (mode == 25) {                      // TERRA no céu (fora de escala): oceano, terra, nuvens e atmosfera\n                    vec2 p0 = vPos * 2.0;\n                    float rr = length(p0);\n                    float R = 0.30;\n                    if (rr > R) {\n                        float halo = exp(-(rr - R) * 9.0) * 0.35;\n                        gl_FragColor = vec4(0.35, 0.55, 1.0, halo * smoothstep(1.0, 0.5, rr));\n                        return;\n                    }\n                    vec2 p = p0 / R;\n                    float zz = sqrt(max(1.0 - dot(p, p), 0.0));\n                    vec3 nn = vec3(p.x, p.y, zz);\n                    float light = clamp(dot(nn, normalize(vec3(-0.6, 0.4, 0.7))) * 0.9 + 0.25, 0.0, 1.0);\n                    float land = smoothstep(0.52, 0.62, vnoise(p * 3.0 + 1.7) * 0.65 + vnoise(p * 7.0) * 0.35);\n                    float cloud = smoothstep(0.55, 0.75, vnoise(p * 4.0 + 9.0) * 0.7 + vnoise(p * 11.0) * 0.3);\n                    vec3 c = mix(vec3(0.05, 0.20, 0.55), vec3(0.22, 0.40, 0.18), land);\n                    c = mix(c, vec3(0.95), cloud * 0.75);\n                    c *= 0.15 + 0.85 * light;\n                    c += vec3(0.2, 0.4, 0.9) * pow(1.0 - zz, 3.0) * 0.6 * light;\n                    gl_FragColor = vec4(c, smoothstep(1.0, 0.975, length(p)));\n                    return;\n                }\n\n                if (mode == 22) {                      // CHÃO do ambiente aberto (uColor.r: 0 = grama escura, 1 = neve; uColor.a = tremida da fogueira)\n                    vec2 w = vW.xy;\n                    float aur = uColor.r;\n                    float dist = length(w);\n                    float n1 = vnoise(w * 0.5) * 0.55 + vnoise(w * 2.2) * 0.30 + vnoise(w * 8.0) * 0.15;\n                    vec3 base = mix(vec3(0.060, 0.085, 0.070), vec3(0.28, 0.34, 0.44), aur);\n                    vec3 col = base * (0.45 + 0.9 * n1);\n                    col += mix(vec3(0.010, 0.016, 0.040), vec3(0.020, 0.040, 0.050), aur);\n                    vec2 fp = w - vec2(-2.3, 1.9);\n                    float fd = length(fp);\n                    float glow = 1.0 / (1.0 + 2.2 * fd * fd);\n                    col += vec3(1.0, 0.46, 0.14) * glow * 0.95 * uColor.a;\n                    float ang = atan(fp.y, fp.x);\n                    float stones = smoothstep(0.09, 0.03, abs(fd - 0.62)) * step(0.45, hash(vec2(floor(ang * 9.0), 4.0)));\n                    col = mix(col, vec3(0.07, 0.065, 0.06) * (0.6 + glow), stones);\n                    float fog = smoothstep(14.0, 38.0, dist);\n                    col = mix(col, vec3(0.004, 0.006, 0.013) + aur * vec3(0.03, 0.04, 0.05), fog);\n                    gl_FragColor = vec4(col, 1.0);\n                    return;\n                }\n\n                if (mode == 23) {                      // CHAMA da fogueira\n                    float h = vPos.y + 0.5;\n                    float hw = 0.44 * (1.0 - pow(h, 1.4)) * (0.65 + 0.35 * sin(h * 10.0 + vW.x * 5.0 + vW.y * 5.0));\n                    float xr = abs(vPos.x) / max(hw, 0.001);\n                    float inten = smoothstep(1.0, 0.55, xr) * smoothstep(1.0, 0.05, h) * smoothstep(0.0, 0.06, h);\n                    float a = inten * uColor.a;\n                    if (a < 0.03) discard;\n                    vec3 c = mix(vec3(1.0, 0.22, 0.04), vec3(1.0, 0.88, 0.40), clamp(1.0 - h * 1.25 - xr * 0.35, 0.0, 1.0));\n                    gl_FragColor = vec4(c, a);\n                    return;\n                }\n\n                if (uLite > 0.5) {                     // modo leve: cores lisas, sem padrões procedurais\n                    vec3 b = uColor.rgb;\n                    if (mode == 1) b = vec3(0.30, 0.18, 0.10);\n                    else if (mode == 5) b = vec3(0.16, 0.20, 0.38);\n                    else if (mode == 6) { gl_FragColor = vec4(0.04, 0.06, 0.16, 1.0); return; }\n                    else if (mode == 7) b = vec3(0.22, 0.14, 0.09);\n                    else if (mode == 3) b = vec3(0.07, 0.07, 0.09);\n                    vec3 dv0 = vW - uLight.xyz;\n                    float lt = uLight.w / (1.0 + 0.18 * dot(dv0, dv0));\n                    gl_FragColor = vec4(b * (0.42 + lt * vec3(0.75, 0.90, 1.10)), alpha);\n                    return;\n                }\n\n                if (mode == 6) {                       // janela noturna com cidade\n                    vec3 sky = mix(vec3(0.10, 0.12, 0.30), vec3(0.01, 0.02, 0.08), vPos.y + 0.5);\n                    float stars = step(0.993, hash(floor(m * 45.0))) * step(0.0, vPos.y);\n                    sky += vec3(stars);\n                    float col_i = floor(m.x * 3.0);\n                    float bh = -0.5 + 0.12 + 0.32 * hash(vec2(col_i, 3.0));\n                    if (vPos.y < bh) {\n                        vec2 cell = floor(m * vec2(14.0, 9.0));\n                        vec2 f = fract(m * vec2(14.0, 9.0));\n                        float lit = step(0.55, hash(cell)) * step(0.2, f.x) * step(f.x, 0.8) * step(0.25, f.y) * step(f.y, 0.75);\n                        sky = vec3(0.015, 0.015, 0.04) + lit * vec3(1.0, 0.82, 0.45);\n                    }\n                    float d = abs(fract(vPos.x * 3.0) - 0.5);\n                    if (d > 0.485 || abs(vPos.y) < 0.012) sky = vec3(0.02);\n                    gl_FragColor = vec4(sky, 1.0);\n                    return;\n                }\n\n                if (mode == 1) {                       // piso de madeira\n                    float pw = 0.2;\n                    float pi = floor(m.x / pw);\n                    float off = hash(vec2(pi, 1.0)) * 1.7;\n                    float seg = floor((m.y + off) / 1.6);\n                    float h = hash(vec2(pi, seg));\n                    col = mix(vec3(0.20, 0.11, 0.06), vec3(0.38, 0.23, 0.12), h);\n                    float grain = 0.5 + 0.5 * sin(m.x * 60.0 + h * 20.0 + sin(m.y * 4.0 + h * 9.0) * 2.0);\n                    col *= 0.88 + 0.22 * grain;\n                    float seam = step(fract(m.x / pw), 0.02);\n                    float joint = step(fract((m.y + off) / 1.6), 0.005);\n                    col *= 1.0 - 0.55 * max(seam, joint);\n                } else if (mode == 5) {                // tapete\n                    vec2 q = abs(vPos) * 2.0;\n                    float edge = max(q.x, q.y);\n                    float border = step(0.90, edge);\n                    float border2 = step(0.82, edge) - border;\n                    col = mix(vec3(0.10, 0.15, 0.32), vec3(0.30, 0.12, 0.15), border2);\n                    float dm = q.x + q.y;\n                    float pat = step(0.5, fract(dm * 4.0));\n                    col = mix(col, col * 1.45, pat * (1.0 - border - border2));\n                    col = mix(col, vec3(0.78, 0.62, 0.36), border);\n                } else if (mode == 3) {                // teto com luminárias\n                    vec2 f = fract(m / 2.5);\n                    float inside = step(0.3, f.x) * step(f.x, 0.7) * step(0.3, f.y) * step(f.y, 0.7);\n                    if (inside > 0.5) { gl_FragColor = vec4(1.0, 0.93, 0.80, 1.0); return; }\n                    col = vec3(0.05, 0.05, 0.07);\n                } else if (mode == 2) {                // parede ripada + rodapé + luz de teto\n                    float f = fract(m.x / 0.16);\n                    float slat = smoothstep(0.0, 0.2, f) * smoothstep(1.0, 0.8, f);\n                    col *= 0.55 + 0.6 * slat;\n                    if (vW.z < -1.8) col = vec3(0.05, 0.05, 0.07);\n                    if (vW.z > 2.86) {\n                        float wv = 0.65 + 0.35 * sin(vW.x * 1.2 + vW.y * 1.2);\n                        gl_FragColor = vec4(vec3(0.30, 0.50, 1.0) * wv, 1.0);\n                        return;\n                    }\n                } else if (mode == 7) {                // estante com livros\n                    float rows = 6.0;\n                    float ry = (vPos.y + 0.5) * rows;\n                    float row = floor(ry);\n                    float fy = fract(ry);\n                    float bx = m.x * 7.0;\n                    float bi = floor(bx);\n                    float bw = fract(bx);\n                    float h = hash(vec2(bi, row));\n                    vec3 book = 0.30 + 0.65 * vec3(hash(vec2(bi, row + 1.0)), hash(vec2(bi, row + 2.0)), hash(vec2(bi, row + 3.0)));\n                    float bookH = 0.50 + 0.42 * h;\n                    col = vec3(0.04, 0.03, 0.025);\n                    if (fy > 0.07 && fy < 0.07 + bookH * 0.9 && bw > 0.08 && bw < 0.92) col = book;\n                    if (fy < 0.07) col = vec3(0.30, 0.19, 0.10);\n                }\n\n                // luz da tela iluminando a sala\n                vec3 dv = vW - uLight.xyz;\n                float lit = uLight.w / (1.0 + 0.18 * dot(dv, dv));\n                col = col * (0.42 + lit * vec3(0.75, 0.90, 1.10));\n                gl_FragColor = vec4(col, alpha);\n            }\n        ";
    private static final String ROOM_VS = "\n            uniform mat4 uVP;\n            uniform mat4 uModel;\n            attribute vec4 aPos;\n            varying vec2 vPos;\n            varying vec3 vW;\n            void main() {\n                vPos = aPos.xy;\n                vec4 w = uModel * aPos;\n                vW = w.xyz;\n                gl_Position = uVP * w;\n            }\n        ";
    private static final String SURF_COLOR_FS = "\n            #ifdef GL_FRAGMENT_PRECISION_HIGH\n            precision highp float;\n            #else\n            precision mediump float;\n            #endif\n            uniform vec4 uColor;\n            uniform vec4 uRound;      // x,y = largura/altura (m); z = raio (m): retângulo de cantos redondos (z = 0: retângulo normal)\n            varying vec2 vUV;\n            varying vec2 vUI;\n            void main() {\n                vec4 c = uColor;\n                if (uRound.z > 0.0) {\n                    vec2 sz = uRound.xy;\n                    vec2 q = abs(vUI - 0.5) * sz - (sz * 0.5 - vec2(uRound.z));\n                    float d = length(max(q, 0.0)) - uRound.z;\n                    c.a *= 1.0 - smoothstep(-0.0025, 0.0008, d);\n                    if (c.a < 0.01) discard;\n                }\n                gl_FragColor = c;\n            }\n        ";
    private static final String SURF_UI_FS = "\n            precision mediump float;\n            uniform sampler2D uTexture;\n            varying vec2 vUV;\n            varying vec2 vUI;\n            void main() { gl_FragColor = texture2D(uTexture, vUI); }\n        ";
    private static final String SURF_VS = "\n            uniform mat4 uVP;\n            uniform vec4 uRect;    // x: s do centro, y: z do centro, z: largura, w: altura\n            uniform vec3 uOrg;     // x: s da origem (wx), y: distância, z: curvatura K\n            uniform mat3 uSA;      // giro/órbita da tela\n            uniform vec3 uSB;\n            uniform float uDepth;  // deslocamento para o usuário\n            uniform mat4 uTex;\n            attribute vec2 aPos;\n            varying vec2 vUV;\n            varying vec2 vUI;\n            void main() {\n                float s = uRect.x + aPos.x * uRect.z;\n                float z = uRect.y + aPos.y * uRect.w;\n                float k = uOrg.z;\n                vec3 p;\n                vec3 n;\n                if (k < 0.0001) {\n                    p = vec3(s, uOrg.y, z);\n                    n = vec3(0.0, -1.0, 0.0);\n                } else {\n                    float phi = (s - uOrg.x) * k;\n                    p = vec3(uOrg.x + sin(phi) / k, uOrg.y - (1.0 - cos(phi)) / k, z);\n                    n = vec3(-sin(phi), -cos(phi), 0.0);\n                }\n                p += n * uDepth;\n                p = uSA * p + uSB;\n                vUV = (uTex * vec4(aPos.x + 0.5, aPos.y + 0.5, 0.0, 1.0)).xy;\n                vUI = vec2(aPos.x + 0.5, 0.5 - aPos.y);\n                gl_Position = uVP * vec4(p, 1.0);\n            }\n        ";
    private static final String UI_FS = "\n            precision mediump float;\n            uniform sampler2D uTexture;\n            varying vec2 vUV;\n            void main() { gl_FragColor = texture2D(uTexture, vUV); }\n        ";
    private static final String UI_VS = "\n            uniform mat4 uMVP;\n            attribute vec4 aPos;\n            varying vec2 vUV;\n            void main() {\n                vUV = vec2(aPos.x + 0.5, 0.5 - aPos.y);\n                gl_Position = uMVP * aPos;\n            }\n        ";
    private final boolean FOREARM = false;
    private final float OUTLINE_MARGIN;
    private final Sensor accelSensor;
    private volatile float angSpeed;
    private volatile String arErr;
    private volatile long arLatNs;
    private final float[] arM;
    private final float[] arProj;
    private volatile boolean arRunning;
    private volatile Session arSession;
    private int arTexId;
    private boolean arTexSet;
    private long arrivalNs;
    private final float[] ballColor;
    private final boolean[] ballInit;
    private final float[][] ballS;
    private final float[] bgNdc;
    private int bgPos;
    private final FloatBuffer bgPosBuf;
    private float camZoomNow = CamZoom.DEFAULT;
    private long camZoomNs;
    private float camOx;
    private float camOy;
    private float camK = 1.0f;
    private final FloatBuffer bgPosCb;
    private int bgProg;
    private volatile boolean bgReady;
    private int bgSampler;
    private final float[] bgUv;
    private final FloatBuffer bgUvBuf;
    private int bgUvLoc;
    private final int[] bones;
    private final float[] cConsole;
    private final float[] cDark;
    private final float[] cEmber;
    private final float[] cFlame;
    private final float[] cFrame;
    private final float[] cGlow;
    private final float[] cGround;
    private final float[] cHandL;
    private final float[] cHandR;
    private final float[] cHandle;
    private final float[] cHandleHot;
    private final float[] cLampHead;
    private final float[] cLaserL;
    private final float[] cLaserR;
    private final float[] cLog;
    private final float[] cMoon;
    private final float[] cOutline;
    private final float[] cPinch;
    private final float[] cPole;
    private final float[] cPressed;
    private final float[] cReticle;
    private final float[] cRock;
    private final float[] cSkyA;
    private final float[] cSkyB;
    private final float[] cSkyC;
    private final float[] cSofa;
    private final float[] cSpeaker;
    private final float[] cWall;
    private final float[] cWall2;
    private final float[] cWand;
    private final float[] cWhite;
    private final float[] cWindowFrame;
    private final float[] cWood;
    private volatile String camErr;
    private volatile float[] camPose;
    private int cbLensProg;
    private final float ceilZ;
    private int curEye;
    private final FloatBuffer cylBuf;
    private int dimA;
    private int safeProg;
    private int safePos;
    private int safeLv;
    private FloatBuffer safeQuad;
    private int dimPos;
    private int dimProg;
    private final float[] eyeView;
    private final float fireX;
    private final float fireY;
    private final float floorZ;
    private int fpsCount;
    private long fpsT;
    private final AtomicBoolean frameAvailable;
    private final AtomicBoolean frameAvailable2;
    private int fsProg;
    private int geomH;
    private int geomRot;
    private int geomW;
    private volatile float gx;
    private volatile float gy;
    private final Sensor gyroSensor;
    private volatile float gz;
    private int hColor;
    private int hCount;
    private int hEye;
    private int hFlat;
    private int hHead;
    private int hModel;
    private final int hN;
    private int hNrm;
    private int hPos;
    private final float[][] hR;
    private final float[][] hRender;
    private final boolean[] hRenderInit;
    private final float[][] hRoot;
    private final long[] hT;
    private int hTaper;
    private int hVP;
    private final float[][] handCopy;
    private final boolean[] handOk;
    private final boolean[] handPin;
    private int handProg;
    private final float[] handRat;
    private boolean haveRaw;
    private boolean haveRaw0;
    private volatile boolean headRun;
    private Thread headThread;
    private volatile float heading0;
    private int height;
    private final float ipd;
    private final float[] jointR;
    private long lastAccT;
    private long lastArTs;
    private long lastBallNs;
    private long lastHandsNs;
    private final float[] lastRaw;
    private long lastTrackedNs;
    private int lensDepth;
    private int lensFbo;
    private int lensProg;
    private final FloatBuffer lensQuad;
    private int lensTex;
    private final Object lock;
    private final float[] model;
    private final float[] mvp;
    private boolean needP0;
    private int olColU;
    private int olLineU;
    private int olNU;
    private final boolean[] olOk;
    private final int[] olPairs;
    private int olPos;
    private int olProg;
    private final float[] olPx;
    private final float[] olRad;
    private final float[] olRadM;
    private int olRadU;
    private int olRect;
    private final float[] olSeg;
    private int olSegU;
    private int olView;
    private final int[] olVpBuf;
    private Function2<? super String, ? super Throwable, Unit> onSoftError;
    private final Function1<Surface, Unit> onSurface;
    private long paceNext;
    private final int[] palmBones;
    private final FloatBuffer palmBuf;
    private final float[] palmC;
    private final int[] palmIdx;
    private boolean posInit;
    private final float[] posS;
    private final float[] proj;
    private final FloatBuffer quad;
    private int rColor;
    private int rLight;
    private int rLite;
    private int rMode;
    private int rModel;
    private int rPos;
    private int rScale;
    private int rVP;
    private final float[] raw0;
    private int roomProg;
    private final float[] rotMap;
    private final float[] rotRaw;
    private final float[] rotTmp;
    private final float[] sMap;
    private final float[] sQ;
    private final float[] sRot;
    private final float[] sView;
    private final float[] sbsTex;
    private final int segs;
    private final Sensor sensor;
    private volatile int sensorOrientation;
    private final SensorManager sm;
    private final FloatBuffer sphBuf;
    private final int sphVerts;
    private final VrState st;
    private final FloatBuffer strip;
    private SurfProg surfColor;
    private SurfProg surfExt;
    private SurfProg surfUi;
    private Surface surface;
    private volatile Surface surface2;
    private SurfaceTexture surfaceTex;
    private SurfaceTexture surfaceTex2;
    private final float[] tcIn;
    private final float[] tcOut;
    private int texId;
    private int texId2;
    private final float[] texMat;
    private final float[] texMat2;
    private final float[] tmpC;
    private final float[] tmpTexMat;
    private final float[] tr;
    private volatile HandTracker tracker;
    private int uMvp;
    private int uPos;
    private int uSampler;
    private final VrUi ui;
    private int uiProg;
    private final float[] vel;
    private final float[] velI;
    private final float[] view;
    private final float[] vp;
    private final float[] vpMono;
    private int width;
    private final float[] xfA;
    private final float[] xfB;
    private final float[] xfM;
    private boolean yawInit;
    private volatile float yawOff;

    /* JADX WARN: Multi-variable type inference failed */
    public VrRenderer(Context context, VrState st, VrUi ui, Function1<? super Surface, Unit> onSurface) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(st, "st");
        Intrinsics.checkNotNullParameter(ui, "ui");
        Intrinsics.checkNotNullParameter(onSurface, "onSurface");
        this.st = st;
        this.ui = ui;
        this.onSurface = (Function1) onSurface;
        Object systemService = context.getSystemService("sensor");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.hardware.SensorManager");
        this.sm = (SensorManager) systemService;
        Sensor defaultSensor = this.sm.getDefaultSensor(15);
        this.sensor = defaultSensor == null ? this.sm.getDefaultSensor(11) : defaultSensor;
        this.lock = new Object();
        float[] it = new float[16];
        Matrix.setIdentityM(it, 0);
        this.rotRaw = it;
        this.rotTmp = new float[16];
        this.rotMap = new float[16];
        this.gyroSensor = this.sm.getDefaultSensor(4);
        this.accelSensor = this.sm.getDefaultSensor(10);
        this.hN = 64;
        this.hT = new long[this.hN];
        int i = this.hN;
        float[][] fArr = new float[i][];
        for (int i2 = 0; i2 < i; i2++) {
            fArr[i2] = new float[9];
        }
        this.hR = fArr;
        this.velI = new float[3];
        this.arLatNs = 45000000L;
        this.sRot = new float[16];
        this.sMap = new float[16];
        this.sView = new float[16];
        this.sQ = new float[4];
        this.sensorOrientation = 90;
        this.geomRot = -1;
        this.arM = new float[16];
        this.needP0 = true;
        this.lastRaw = new float[3];
        this.vel = new float[3];
        this.posS = new float[3];
        this.raw0 = new float[3];
        this.arErr = "";
        this.camErr = "";
        this.bgNdc = new float[]{-1.0f, -1.0f, 1.0f, -1.0f, -1.0f, 1.0f, 1.0f, 1.0f};
        this.bgUv = new float[8];
        this.arProj = new float[16];
        FloatBuffer $this$bgPosBuf_u24lambda_u2412 = ByteBuffer.allocateDirect(32).order(ByteOrder.nativeOrder()).asFloatBuffer();
        $this$bgPosBuf_u24lambda_u2412.put(new float[]{-1.0f, -1.0f, 1.0f, -1.0f, -1.0f, 1.0f, 1.0f, 1.0f});
        $this$bgPosBuf_u24lambda_u2412.position(0);
        Intrinsics.checkNotNullExpressionValue($this$bgPosBuf_u24lambda_u2412, "apply(...)");
        this.bgPosBuf = $this$bgPosBuf_u24lambda_u2412;
        FloatBuffer floatBufferAsFloatBuffer = ByteBuffer.allocateDirect(32).order(ByteOrder.nativeOrder()).asFloatBuffer();
        Intrinsics.checkNotNullExpressionValue(floatBufferAsFloatBuffer, "asFloatBuffer(...)");
        this.bgUvBuf = floatBufferAsFloatBuffer;
        this.curEye = -1;
        this.sbsTex = new float[16];
        this.tmpTexMat = new float[16];
        FloatBuffer it2 = ByteBuffer.allocateDirect(32).order(ByteOrder.nativeOrder()).asFloatBuffer();
        it2.put(new float[]{-1.0f, -1.0f, 1.0f, -1.0f, -1.0f, 1.0f, 1.0f, 1.0f});
        it2.position(0);
        Intrinsics.checkNotNullExpressionValue(it2, "also(...)");
        this.lensQuad = it2;
        this.tcIn = new float[]{0.5f, 0.5f, 0.6f, 0.5f, 0.5f, 0.6f};
        this.tcOut = new float[6];
        this.view = new float[16];
        float[] it3 = new float[16];
        Matrix.setIdentityM(it3, 0);
        this.camPose = it3;
        this.proj = new float[16];
        this.eyeView = new float[16];
        this.vp = new float[16];
        this.vpMono = new float[16];
        this.mvp = new float[16];
        this.model = new float[16];
        this.tr = new float[16];
        float[] it4 = new float[16];
        Matrix.setIdentityM(it4, 0);
        this.texMat = it4;
        FloatBuffer $this$quad_u24lambda_u2417 = ByteBuffer.allocateDirect(48).order(ByteOrder.nativeOrder()).asFloatBuffer();
        $this$quad_u24lambda_u2417.put(new float[]{-0.5f, -0.5f, 0.0f, 0.5f, -0.5f, 0.0f, -0.5f, 0.5f, 0.0f, 0.5f, 0.5f, 0.0f});
        $this$quad_u24lambda_u2417.position(0);
        this.quad = $this$quad_u24lambda_u2417;
        this.segs = 48;
        FloatBuffer $this$strip_u24lambda_u2418 = ByteBuffer.allocateDirect((this.segs + 1) * 2 * 2 * 4).order(ByteOrder.nativeOrder()).asFloatBuffer();
        int i3 = 0;
        int i4 = this.segs;
        if (0 <= i4) {
            while (true) {
                float x = ((float) i3 / this.segs) - 0.5f;
                $this$strip_u24lambda_u2418.put(x);
                $this$strip_u24lambda_u2418.put(-0.5f);
                $this$strip_u24lambda_u2418.put(x);
                $this$strip_u24lambda_u2418.put(0.5f);
                if (i3 == i4) {
                    break;
                } else {
                    i3++;
                }
            }
        }
        $this$strip_u24lambda_u2418.position(0);
        this.strip = $this$strip_u24lambda_u2418;
        this.olSeg = new float[192];
        this.olRad = new float[48];
        this.olPx = new float[63];
        this.olOk = new boolean[21];
        this.olVpBuf = new int[4];
        this.cylBuf = buildCylinder();
        this.sphBuf = buildSphere();
        FloatBuffer floatBufferAsFloatBuffer2 = ByteBuffer.allocateDirect(576).order(ByteOrder.nativeOrder()).asFloatBuffer();
        Intrinsics.checkNotNullExpressionValue(floatBufferAsFloatBuffer2, "asFloatBuffer(...)");
        this.palmBuf = floatBufferAsFloatBuffer2;
        float[][] fArr2 = new float[2][];
        for (int i5 = 0; i5 < 2; i5++) {
            fArr2[i5] = new float[63];
        }
        this.handCopy = fArr2;
        this.handOk = new boolean[2];
        this.handPin = new boolean[2];
        this.handRat = new float[2];
        this.ballColor = new float[4];
        this.frameAvailable = new AtomicBoolean(false);
        this.frameAvailable2 = new AtomicBoolean(false);
        float[] it5 = new float[16];
        Matrix.setIdentityM(it5, 0);
        this.texMat2 = it5;
        this.width = 1;
        this.height = 1;
        this.ipd = 0.064f;
        this.floorZ = -2.0f;
        this.ceilZ = 3.0f;
        this.cWand = new float[]{0.25f, 0.25f, 0.28f, 1.0f};
        this.cLaserL = new float[]{0.2f, 0.6f, 1.0f, 1.0f};
        this.cLaserR = new float[]{1.0f, 0.35f, 0.2f, 1.0f};
        this.cPressed = new float[]{1.0f, 1.0f, 1.0f, 1.0f};
        this.cHandle = new float[]{0.85f, 0.85f, 0.92f, 0.55f};
        this.cHandleHot = new float[]{0.3f, 0.65f, 1.0f, 1.0f};
        this.cFrame = new float[]{0.02f, 0.02f, 0.03f, 1.0f};
        float[][] fArr3 = new float[2][];
        for (int i6 = 0; i6 < 2; i6++) {
            fArr3[i6] = new float[63];
        }
        this.hRender = fArr3;
        this.hRenderInit = new boolean[2];
        float[][] fArr4 = new float[2][];
        for (int i7 = 0; i7 < 2; i7++) {
            fArr4[i7] = new float[3];
        }
        this.hRoot = fArr4;
        FloatBuffer floatBufferAsFloatBuffer3 = ByteBuffer.allocateDirect(32).order(ByteOrder.nativeOrder()).asFloatBuffer();
        Intrinsics.checkNotNullExpressionValue(floatBufferAsFloatBuffer3, "asFloatBuffer(...)");
        this.bgPosCb = floatBufferAsFloatBuffer3;
        this.sphVerts = 288;
        this.bones = new int[]{0, 1, 1, 2, 2, 3, 3, 4, 0, 5, 5, 6, 6, 7, 7, 8, 9, 10, 10, 11, 11, 12, 13, 14, 14, 15, 15, 16, 17, 18, 18, 19, 19, 20};
        this.palmBones = new int[]{5, 9, 9, 13, 13, 17, 0, 17};
        float[] it6 = {0.012f, 0.0125f, 0.0112f, 0.01f, 0.009f, 0.0112f, 0.01f, 0.0088f, 0.0078f, 0.0112f, 0.01f, 0.0088f, 0.0078f, 0.0105f, 0.0094f, 0.0083f, 0.0074f, 0.0098f, 0.0088f, 0.0078f, 0.0069f};
        int length = it6.length;
        for (int i8 = 0; i8 < length; i8++) {
            it6[i8] = it6[i8] * 0.88f;
        }
        this.jointR = it6;
        this.cHandL = new float[]{0.55f, 0.82f, 1.0f, 1.0f};
        this.cHandR = new float[]{1.0f, 0.7f, 0.62f, 1.0f};
        this.cPinch = new float[]{0.3f, 1.0f, 0.55f, 1.0f};
        this.cReticle = new float[]{1.0f, 1.0f, 1.0f, 1.0f};
        float[][] fArr5 = new float[2][];
        for (int i9 = 0; i9 < 2; i9++) {
            fArr5[i9] = new float[3];
        }
        this.ballS = fArr5;
        this.ballInit = new boolean[2];
        this.palmIdx = new int[]{0, 1, 5, 0, 5, 9, 0, 9, 13, 0, 13, 17};
        this.cOutline = new float[]{0.5f, 0.72f, 1.0f, 1.0f};
        this.palmC = new float[3];
        this.olPairs = new int[]{1, 2, 2, 3, 3, 4, 5, 6, 6, 7, 7, 8, 9, 10, 10, 11, 11, 12, 13, 14, 14, 15, 15, 16, 17, 18, 18, 19, 19, 20, 0, 5, 0, 9, 0, 13, 0, 17, 5, 9, 9, 13, 13, 17, 0, 1};
        this.olRadM = new float[]{0.0115f, 0.0105f, 0.0098f, 0.01f, 0.0092f, 0.0085f, 0.0102f, 0.0094f, 0.0086f, 0.0098f, 0.009f, 0.0082f, 0.009f, 0.0082f, 0.0075f, 0.022f, 0.022f, 0.021f, 0.02f, 0.019f, 0.019f, 0.018f, 0.018f};
        this.OUTLINE_MARGIN = 0.0025f;
        this.xfA = new float[9];
        this.xfB = new float[3];
        this.xfM = new float[9];
        this.cWood = new float[]{1.0f, 1.0f, 1.0f, 1.0f};
        this.cWall = new float[]{0.17f, 0.19f, 0.3f, 1.0f};
        this.cWall2 = new float[]{0.22f, 0.17f, 0.26f, 1.0f};
        this.cWhite = new float[]{1.0f, 1.0f, 1.0f, 1.0f};
        this.cGlow = new float[]{0.25f, 0.55f, 1.0f, 0.45f};
        this.cDark = new float[]{0.06f, 0.06f, 0.08f, 1.0f};
        this.cWindowFrame = new float[]{0.03f, 0.03f, 0.04f, 1.0f};
        this.cSofa = new float[]{0.3f, 0.13f, 0.14f, 1.0f};
        this.cSpeaker = new float[]{0.1f, 0.1f, 0.12f, 1.0f};
        this.cConsole = new float[]{0.2f, 0.12f, 0.08f, 1.0f};
        this.cLampHead = new float[]{1.0f, 0.85f, 0.55f, 1.0f};
        this.cPole = new float[]{0.12f, 0.12f, 0.14f, 1.0f};
        this.tmpC = new float[4];
        this.cSkyA = new float[]{0.0f, 0.0f, 0.0f, 1.0f};
        this.cSkyB = new float[]{1.0f, 0.0f, 0.0f, 1.0f};
        this.cMoon = new float[]{1.0f, 1.0f, 1.0f, 1.0f};
        this.cGround = new float[]{0.0f, 0.0f, 0.0f, 1.0f};
        this.cFlame = new float[]{1.0f, 1.0f, 1.0f, 1.0f};
        this.cLog = new float[]{0.2f, 0.11f, 0.06f, 1.0f};
        this.cEmber = new float[]{1.0f, 0.42f, 0.1f, 1.0f};
        this.fireX = -2.3f;
        this.fireY = 1.9f;
        this.cSkyC = new float[]{2.0f, 0.0f, 0.0f, 1.0f};
        this.cRock = new float[]{0.3f, 0.29f, 0.28f, 1.0f};
    }

    public final boolean getHasSensor() {
        return this.sensor != null;
    }

    public final void startSensors() {
        Sensor it = this.sensor;
        if (it != null) {
            this.sm.registerListener(this, it, 10000);
        }
        Sensor it2 = this.gyroSensor;
        if (it2 != null) {
            this.sm.registerListener(this, it2, NvHTTP.LONG_CONNECTION_TIMEOUT);
        }
        Sensor it3 = this.accelSensor;
        if (it3 != null) {
            this.sm.registerListener(this, it3, 10000);
        }
        startHeadSampler();
    }

    private final void rotationAt(long tNs, float[] out) {
        if (this.hCount == 0) {
            System.arraycopy(this.rotRaw, 0, out, 0, 16);
            return;
        }
        int found = ((this.hHead - 1) + this.hN) % this.hN;
        int i = this.hCount;
        for (int k = 0; k < i; k++) {
            int i2 = (((this.hHead - 1) - k) + this.hN) % this.hN;
            found = i2;
            if (this.hT[i2] <= tNs) {
                break;
            }
        }
        float[] r = this.hR[found];
        Arrays.fill(out, 0.0f);
        out[0] = r[0];
        out[1] = r[1];
        out[2] = r[2];
        out[4] = r[3];
        out[5] = r[4];
        out[6] = r[5];
        out[8] = r[6];
        out[9] = r[7];
        out[10] = r[8];
        out[15] = 1.0f;
    }

    public final void stopSensors() {
        this.sm.unregisterListener(this);
        stopHeadSampler();
    }

    private final void startHeadSampler() {
        if (this.headRun) {
            return;
        }
        this.headRun = true;
        Thread it = new Thread(new Runnable() { // from class: com.stormvr.app.vrroom.VrRenderer$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                VrRenderer.startHeadSampler$lambda$4(VrRenderer.this);
            }
        }, "StormVR-HeadSampler");
        it.start();
        this.headThread = it;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void startHeadSampler$lambda$4(VrRenderer this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.headLoop();
    }

    private final void stopHeadSampler() {
        this.headRun = false;
        Thread thread = this.headThread;
        if (thread != null) {
            thread.interrupt();
        }
        this.headThread = null;
    }

    private final void headLoop() {
        try {
            Process.setThreadPriority(-8);
        } catch (Throwable th) {
        }
        long next = System.nanoTime();
        while (this.headRun) {
            try {
                if (this.hCount > 0) {
                    sampleHead();
                }
                long period = 1000000000 / ((long) RangesKt.coerceIn(this.st.getHeadHz(), 30, 200));
                next += period;
                long wait = next - System.nanoTime();
                if (wait > 0) {
                    Thread.sleep(wait / 1000000, (int) (wait % 1000000));
                } else if (wait < (-period) * ((long) 5)) {
                    next = System.nanoTime();
                }
            } catch (InterruptedException e) {
                return;
            } catch (Throwable th) {
            }
        }
    }

    private final void sampleHead() {
        boolean ok;
        synchronized (this.lock) {
            System.arraycopy(this.rotRaw, 0, this.sRot, 0, 16);
            Unit unit = Unit.INSTANCE;
        }
        switch (this.st.getRotation()) {
            case 1:
                ok = SensorManager.remapCoordinateSystem(this.sRot, 2, 129, this.sMap);
                break;
            case 2:
                ok = SensorManager.remapCoordinateSystem(this.sRot, 129, 130, this.sMap);
                break;
            case 3:
                ok = SensorManager.remapCoordinateSystem(this.sRot, 130, 1, this.sMap);
                break;
            default:
                ok = false;
                break;
        }
        if (!ok) {
            System.arraycopy(this.sRot, 0, this.sMap, 0, 16);
        }
        System.arraycopy(this.sMap, 0, this.sView, 0, 16);
        Matrix.rotateM(this.sView, 0, -((float) Math.toDegrees(this.heading0)), 0.0f, 0.0f, 1.0f);
        viewToHeadQuat(this.sView, this.sQ);
        synchronized (this.st.getPoseLock()) {
            this.st.getHeadQ()[0] = this.sQ[0];
            this.st.getHeadQ()[1] = this.sQ[1];
            this.st.getHeadQ()[2] = this.sQ[2];
            this.st.getHeadQ()[3] = this.sQ[3];
            this.st.setHeadStampUs(SystemClock.elapsedRealtimeNanos() / 1000);
            VrState vrState = this.st;
            vrState.setPoseCount(vrState.getPoseCount() + 1);
            this.st.getPoseLock().notifyAll();
            Unit unit2 = Unit.INSTANCE;
        }
    }

    private final void predictRotation(float[] r) {
        float wx = this.gx;
        float wy = this.gy;
        float wz = this.gz;
        float mag = (float) Math.sqrt((wx * wx) + (wy * wy) + (wz * wz));
        this.angSpeed = mag;
        if (mag < 0.03f) {
            return;
        }
        float horizon = RangesKt.coerceIn(this.st.getPredMs() / 1000.0f, 0.0f, 0.08f);
        if (horizon <= 0.0f) {
            return;
        }
        float th = RangesKt.coerceAtMost(mag * horizon, 0.12f);
        float ax = wx / mag;
        float ay = wy / mag;
        float az = wz / mag;
        float c = (float) Math.cos(th);
        float sn = (float) Math.sin(th);
        float t = 1.0f - c;
        float r00 = (t * ax * ax) + c;
        float r01 = ((t * ax) * ay) - (sn * az);
        float r02 = (t * ax * az) + (sn * ay);
        float r10 = (t * ax * ay) + (sn * az);
        float r11 = (t * ay * ay) + c;
        float r12 = ((t * ay) * az) - (sn * ax);
        float r20 = ((t * ax) * az) - (sn * ay);
        float r21 = (t * ay * az) + (sn * ax);
        float r22 = (t * az * az) + c;
        int i = 0;
        while (true) {
            float wx2 = wx;
            if (i < 3) {
                float a0 = r[i * 4];
                float a1 = r[(i * 4) + 1];
                float a2 = r[(i * 4) + 2];
                r[i * 4] = (a0 * r00) + (a1 * r10) + (a2 * r20);
                r[(i * 4) + 1] = (a0 * r01) + (a1 * r11) + (a2 * r21);
                r[(i * 4) + 2] = (a0 * r02) + (a1 * r12) + (a2 * r22);
                i++;
                wx = wx2;
            } else {
                return;
            }
        }
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent e) {
        float[] v;
        float wx;
        float wy;
        float wz;
        Intrinsics.checkNotNullParameter(e, "e");
        if (e.sensor.getType() == 4) {
            this.gx = e.values[0];
            this.gy = e.values[1];
            this.gz = e.values[2];
            return;
        }
        if (e.sensor.getType() == 10) {
            if (!this.st.getImuPos()) {
                return;
            }
            long t = e.timestamp;
            float dt = this.lastAccT == 0 ? 0.01f : RangesKt.coerceIn((t - this.lastAccT) / 1.0E9f, 0.001f, 0.05f);
            this.lastAccT = t;
            float ax = e.values[0];
            float ay = e.values[1];
            float az = e.values[2];
            if ((ax * ax) + (ay * ay) + (az * az) < 0.0064f) {
                ax = 0.0f;
                ay = 0.0f;
                az = 0.0f;
            }
            float ay2 = ay;
            float ay3 = az;
            float az2 = ax;
            synchronized (this.lock) {
                wx = (this.rotRaw[0] * az2) + (this.rotRaw[1] * ay2) + (this.rotRaw[2] * ay3);
                wy = (this.rotRaw[4] * az2) + (this.rotRaw[5] * ay2) + (this.rotRaw[6] * ay3);
                wz = (this.rotRaw[8] * az2) + (this.rotRaw[9] * ay2) + (this.rotRaw[10] * ay3);
                Unit unit = Unit.INSTANCE;
            }
            float yo = this.yawOff;
            float c = (float) Math.cos(yo);
            float s = (float) Math.sin(yo);
            float rx = (wx * c) - (wy * s);
            float ry = (wy * c) + (wx * s);
            synchronized (this.velI) {
                float leak = 1.0f - (1.5f * dt);
                this.velI[0] = RangesKt.coerceIn((this.velI[0] + (rx * dt)) * leak, -3.0f, 3.0f);
                this.velI[1] = RangesKt.coerceIn((this.velI[1] + (ry * dt)) * leak, -3.0f, 3.0f);
                this.velI[2] = RangesKt.coerceIn((this.velI[2] + (wz * dt)) * leak, -3.0f, 3.0f);
            }
        } else {
            if (e.values.length > 4) {
                float[] values = e.values;
                Intrinsics.checkNotNullExpressionValue(values, "values");
                v = Arrays.copyOf(values, 4);
                Intrinsics.checkNotNullExpressionValue(v, "copyOf(...)");
            } else {
                v = e.values;
            }
            synchronized (this.lock) {
                SensorManager.getRotationMatrixFromVector(this.rotRaw, v);
                int i = this.hHead;
                this.hT[i] = e.timestamp;
                float[] r = this.hR[i];
                r[0] = this.rotRaw[0];
                r[1] = this.rotRaw[1];
                r[2] = this.rotRaw[2];
                r[3] = this.rotRaw[4];
                r[4] = this.rotRaw[5];
                r[5] = this.rotRaw[6];
                r[6] = this.rotRaw[8];
                r[7] = this.rotRaw[9];
                r[8] = this.rotRaw[10];
                this.hHead = (this.hHead + 1) % this.hN;
                if (this.hCount < this.hN) {
                    this.hCount++;
                }
                Unit unit3 = Unit.INSTANCE;
            }
        }
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor s, int a) {
    }

    public final Session getArSession() {
        return this.arSession;
    }

    public final void setArSession(Session session) {
        this.arSession = session;
    }

    public final boolean getArRunning() {
        return this.arRunning;
    }

    public final void setArRunning(boolean z) {
        this.arRunning = z;
    }

    public final HandTracker getTracker() {
        return this.tracker;
    }

    public final void setTracker(HandTracker handTracker) {
        this.tracker = handTracker;
    }

    public final int getSensorOrientation() {
        return this.sensorOrientation;
    }

    public final void setSensorOrientation(int i) {
        this.sensorOrientation = i;
    }

    private final float wrap(float a) {
        float x = a;
        while (x > 3.141592653589793d) {
            x -= 6.2831855f;
        }
        while (x < -3.141592653589793d) {
            x += 6.2831855f;
        }
        return x;
    }

    private final void updateAr(float imuFx, float imuFy) {
        Session s = this.arSession;
        if ((!this.st.getSixDof() && !this.st.getHandsOn() && !this.st.getPassthrough()) || s == null || !this.arRunning) {
            this.st.setArState(0);
            this.haveRaw0 = false;
            this.needP0 = true;
            // Sem câmera, a última posição e a velocidade não valem mais para quando ela voltar.
            this.haveRaw = false;
            this.posInit = false;
            // Nunca deixar o último quadro congelado: pareceria a visão real.
            this.bgReady = false;
            synchronized (this.velI) {
                for (int k = 0; k < 3; k++) {
                    this.vel[k] = 0.0f;
                    this.velI[k] = 0.0f;
                }
            }
            return;
        }
        try {
            if (!this.arTexSet) {
                try {
                    s.setCameraTextureName(this.arTexId);
                    this.arTexSet = true;
                } catch (Exception e) {
                    this.st.setArState(1);
                    String simpleName = e.getClass().getSimpleName();
                    Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
                    this.arErr = simpleName;
                    return;
                }
            }
            int gw = this.st.getStereo() ? this.width / 2 : this.width;
            if (this.geomRot != this.st.getRotation() || this.geomW != gw || this.geomH != this.height) {
                s.setDisplayGeometry(this.st.getRotation(), gw, this.height);
                this.geomRot = this.st.getRotation();
                this.geomW = gw;
                this.geomH = this.height;
            }
            Frame frame = s.update();
            Intrinsics.checkNotNullExpressionValue(frame, "update(...)");
            Camera cam = frame.getCamera();
            Intrinsics.checkNotNullExpressionValue(cam, "getCamera(...)");
            boolean tracking = cam.getTrackingState() == TrackingState.TRACKING;
            this.st.setArState(tracking ? 2 : 1);
            this.st.arFail = tracking ? "NONE" : cam.getTrackingFailureReason().name();
            boolean newFrame = frame.getTimestamp() != this.lastArTs;
            if (newFrame) {
                this.lastArTs = frame.getTimestamp();
            }
            if (this.st.getPassthrough() && frame.getTimestamp() != 0) {
                try {
                    frame.transformCoordinates2d(Coordinates2d.OPENGL_NORMALIZED_DEVICE_COORDINATES, this.bgNdc, Coordinates2d.TEXTURE_NORMALIZED, this.bgUv);
                    this.bgUvBuf.position(0);
                    this.bgUvBuf.put(this.bgUv);
                    this.bgUvBuf.position(0);
                    cam.getProjectionMatrix(this.arProj, 0, 0.05f, 60.0f);
                    this.bgReady = true;
                } catch (Exception e2) {
                }
            }
            if (tracking && newFrame) {
                this.lastTrackedNs = System.nanoTime();
                long latNs = SystemClock.elapsedRealtimeNanos() - frame.getTimestamp();
                if (3000000 <= latNs && latNs < 250000001) {
                    this.arLatNs = (long) ((this.arLatNs * 0.8f) + (latNs * 0.2f));
                }
                Pose pose = cam.getDisplayOrientedPose();
                float[] t = pose.getTranslation();
                pose.toMatrix(this.arM, 0);
                float rx = t[0];
                float ry = -t[2];
                float rz = t[1];
                float wfx = -this.arM[8];
                float wfy = this.arM[10];
                if (this.angSpeed < 0.6f) {
                    try {
                        if (((float) Math.sqrt((wfx * wfx) + (wfy * wfy))) > 0.4f && ((float) Math.sqrt((imuFx * imuFx) + (imuFy * imuFy))) > 0.4f) {
                            float delta = wrap(((float) Math.atan2(imuFx, imuFy)) - ((float) Math.atan2(wfx, wfy)));
                            if (!this.yawInit) {
                                this.yawOff = delta;
                                this.yawInit = true;
                            } else {
                                this.yawOff += wrap(delta - this.yawOff) * 0.08f;
                            }
                        }
                    } catch (Exception e) {
                        this.st.setArState(1);
                        String simpleName2 = e.getClass().getSimpleName();
                        Intrinsics.checkNotNullExpressionValue(simpleName2, "getSimpleName(...)");
                        this.arErr = simpleName2;
                        return;
                    }
                }
                long now = System.nanoTime();
                if (this.haveRaw) {
                    float dt = (now - this.arrivalNs) / 1.0E9f;
                    if (dt > 0.005f && dt < 0.25f) {
                        this.vel[0] = RangesKt.coerceIn((this.vel[0] * 0.5f) + (((rx - this.lastRaw[0]) * 0.5f) / dt), -3.0f, 3.0f);
                        this.vel[1] = RangesKt.coerceIn((this.vel[1] * 0.5f) + (((ry - this.lastRaw[1]) * 0.5f) / dt), -3.0f, 3.0f);
                        this.vel[2] = RangesKt.coerceIn((this.vel[2] * 0.5f) + (((rz - this.lastRaw[2]) * 0.5f) / dt), -3.0f, 3.0f);
                    }
                }
                synchronized (this.velI) {
                    int i = 0;
                    int k = 0;
                    while (k < 3) {
                        this.velI[k] = (this.velI[k] * 0.5f) + (this.vel[k] * 0.5f);
                        k++;
                        i = i;
                    }
                    Unit unit = Unit.INSTANCE;
                }
                this.lastRaw[0] = rx;
                this.lastRaw[1] = ry;
                this.lastRaw[2] = rz;
                this.arrivalNs = now;
                this.st.safeArea.moved(rx, ry, this.st.safeCm, this.st.safeWarn, now);
                this.haveRaw = true;
                if (!this.posInit) {
                    this.posS[0] = rx;
                    this.posS[1] = ry;
                    this.posS[2] = rz;
                    this.posInit = true;
                }
                if (!this.haveRaw0 || this.needP0) {
                    this.posS[0] = rx;
                    this.posS[1] = ry;
                    this.posS[2] = rz;
                    this.raw0[0] = rx;
                    this.raw0[1] = ry;
                    this.raw0[2] = rz;
                    this.haveRaw0 = true;
                    this.needP0 = false;
                }
            }
            HandTracker tr = this.tracker;
            if (tracking && newFrame && this.st.obstCm > 0) {
                senseObstacles(frame, cam);
            }
            if (newFrame && this.st.getHandsOn() && tr != null && tr.getReady()) {
                CameraIntrinsics imageIntrinsics = cam.getImageIntrinsics();
                Intrinsics.checkNotNullExpressionValue(imageIntrinsics, "getImageIntrinsics(...)");
                submitHandFrame(frame, imageIntrinsics, tr, tracking && this.haveRaw0 && this.st.getSixDof());
            }
        } catch (Exception e) {
            this.st.setArState(1);
            this.arErr = e.getClass().getSimpleName();
        }
    }

    public final String getArErr() {
        return this.arErr;
    }

    public final void setArErr(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.arErr = str;
    }

    public final String getCamErr() {
        return this.camErr;
    }

    public final void setCamErr(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.camErr = str;
    }

    private final int imageRotation(Frame frame) {
        int rotDeg = 270;
        try {
            frame.transformCoordinates2d(Coordinates2d.IMAGE_NORMALIZED, this.tcIn, Coordinates2d.VIEW_NORMALIZED, this.tcOut);
            float vx = this.tcOut[2] - this.tcOut[0];
            float vy = this.tcOut[3] - this.tcOut[1];
            if (Math.abs(vx) < Math.abs(vy)) {
                return vy > 0.0f ? 90 : 270;
            }
            if (vx >= 0.0f) {
                return 0;
            }
            return 180;
        } catch (Exception e) {
            switch (this.st.getRotation()) {
                case 1:
                    rotDeg = 90;
                    break;
                case 2:
                    rotDeg = 180;
                    break;
                case 3:
                    break;
                default:
                    rotDeg = 0;
                    break;
            }
            return (((this.sensorOrientation - rotDeg) % 360) + 360) % 360;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void eyeToSceneFromAr(float[] out) {
        float a = this.heading0 - this.yawOff;
        float c = (float) Math.cos(a);
        float sn = (float) Math.sin(a);
        for (int col = 0; col < 3; col++) {
            float mx = this.arM[col * 4];
            float my = -this.arM[(col * 4) + 2];
            float mz = this.arM[(col * 4) + 1];
            out[col * 4] = (mx * c) - (my * sn);
            out[(col * 4) + 1] = (mx * sn) + (my * c);
            out[(col * 4) + 2] = mz;
            out[(col * 4) + 3] = 0.0f;
        }
        float dx = this.arM[12] - this.raw0[0];
        float dy = (-this.arM[14]) - this.raw0[1];
        float dz = this.arM[13] - this.raw0[2];
        out[12] = (dx * c) - (dy * sn);
        out[13] = (dx * sn) + (dy * c);
        out[14] = dz;
        out[15] = 1.0f;
    }

    private static final long OBST_EVERY_NS = 150000000L;
    private long obstNs;
    private long obstDepthTs;
    private long obstLogNs;
    private static final int DEPTH_NONE = 0;
    private static final int DEPTH_OK = 1;
    /** A profundidade ainda é a da leitura anterior: não conta como leitura nova. */
    private static final int DEPTH_SAME = 2;

    /** Alimenta o aviso de obstáculo com o que o ARCore já mede, sem abrir a câmera de novo. */
    private void senseObstacles(Frame frame, Camera cam) {
        long now = System.nanoTime();
        if (now - this.obstNs < OBST_EVERY_NS) {
            return;
        }
        this.obstNs = now;
        ObstacleSense o = this.st.obstacle;
        startObstacles(o);
        int depth = DEPTH_NONE;
        if (this.st.obstDepth) {
            try {
                depth = addDepth(frame, cam, o);
            } catch (Exception e) {
                // Sem profundidade neste quadro: os pontos soltos assumem.
            }
        }
        if (depth == DEPTH_SAME) {
            return;
        }
        if (depth == DEPTH_NONE) {
            startObstacles(o);
            try (PointCloud cloud = frame.acquirePointCloud()) {
                FloatBuffer p = cloud.getPoints();
                for (int i = p.position(); i + 3 < p.limit(); i += 4) {
                    if (p.get(i + 3) >= 0.25f) {
                        o.add(p.get(i), p.get(i + 1), p.get(i + 2));
                    }
                }
            } catch (Exception e) {
                return;
            }
        }
        o.finish(this.st.obstCm, now);
        if (now - this.obstLogNs > 1000000000L) {
            this.obstLogNs = now;
            Log.i("VRRoom", "obstáculo: " + (depth == DEPTH_OK ? "profundidade" : "pontos") + ", " + o.seen() + " vistos, "
                    + (o.distance() < 100.0f ? Math.round(o.distance() * 100.0f) + " cm" : "nada perto") + ", alerta " + Math.round(o.level() * 100.0f) + "%");
        }
    }

    private void startObstacles(ObstacleSense o) {
        o.start(this.arM[12], this.arM[13], this.arM[14]);
        if (!this.st.getHandsOn()) {
            return;
        }
        synchronized (this.st.getHandLock()) {
            for (int i = 0; i < 2; i++) {
                if (this.st.getHandValid()[i]) {
                    o.hand(i, handToAr(this.st.getHandPts()[i]));
                }
            }
        }
    }

    /** Da cena da sala para as coordenadas do ARCore. */
    private float[] handToAr(float[] pts) {
        float[] out = new float[pts.length];
        boolean scene = this.haveRaw0 && this.st.getSixDof();
        float a = this.heading0 - this.yawOff;
        float c = (float) Math.cos(a);
        float sn = (float) Math.sin(a);
        float[] v = new float[8];
        float[] eye = new float[4];
        for (int k = 0; k + 2 < pts.length; k += 3) {
            if (scene) {
                out[k] = pts[k] * c + pts[k + 1] * sn + this.raw0[0];
                out[k + 1] = pts[k + 2] + this.raw0[2];
                out[k + 2] = -(pts[k + 1] * c - pts[k] * sn + this.raw0[1]);
            } else {
                v[0] = pts[k];
                v[1] = pts[k + 1];
                v[2] = pts[k + 2];
                v[3] = 1.0f;
                Matrix.multiplyMV(eye, 0, this.view, 0, v, 0);
                Matrix.multiplyMV(v, 4, this.arM, 0, eye, 0);
                out[k] = v[4];
                out[k + 1] = v[5];
                out[k + 2] = v[6];
            }
        }
        return out;
    }

    private int addDepth(Frame frame, Camera cam, ObstacleSense o) throws Exception {
        try (Image depth = frame.acquireRawDepthImage16Bits(); Image conf = frame.acquireRawDepthConfidenceImage()) {
            if (depth.getTimestamp() == this.obstDepthTs) {
                return DEPTH_SAME;
            }
            this.obstDepthTs = depth.getTimestamp();
            CameraIntrinsics in = cam.getTextureIntrinsics();
            int w = depth.getWidth();
            int h = depth.getHeight();
            float sx = (float) w / in.getImageDimensions()[0];
            float sy = (float) h / in.getImageDimensions()[1];
            float fx = in.getFocalLength()[0] * sx;
            float fy = in.getFocalLength()[1] * sy;
            float cx = in.getPrincipalPoint()[0] * sx;
            float cy = in.getPrincipalPoint()[1] * sy;
            float[] m = new float[16];
            cam.getPose().toMatrix(m, 0);
            Image.Plane dp = depth.getPlanes()[0];
            Image.Plane cp = conf.getPlanes()[0];
            ByteBuffer db = dp.getBuffer().order(ByteOrder.nativeOrder());
            ByteBuffer cb = cp.getBuffer();
            int step = Math.max(2, w / 40);
            for (int y = step / 2; y < h; y += step) {
                for (int x = step / 2; x < w; x += step) {
                    int mm = db.getShort(y * dp.getRowStride() + x * dp.getPixelStride()) & 0xffff;
                    if (mm == 0 || (cb.get(y * cp.getRowStride() + x * cp.getPixelStride()) & 0xff) < 128) {
                        continue;
                    }
                    float d = mm / 1000.0f;
                    float px = (x - cx) * d / fx;
                    float py = (cy - y) * d / fy;
                    o.add(m[0] * px + m[4] * py - m[8] * d + m[12],
                            m[1] * px + m[5] * py - m[9] * d + m[13],
                            m[2] * px + m[6] * py - m[10] * d + m[14]);
                }
            }
        }
        return o.seen() >= ObstacleSense.MIN_SEEN ? DEPTH_OK : DEPTH_NONE;
    }

    private final void submitHandFrame(final Frame frame, final CameraIntrinsics intr, HandTracker tr, final boolean useArPose) {
        if (tr.wantsFrame()) {
            Image img = null;
            try {
                try {
                    final Image im = frame.acquireCameraImage();
                    Intrinsics.checkNotNullExpressionValue(im, "acquireCameraImage(...)");
                    img = im;
                    final int rot = imageRotation(frame);
                    tr.submit(new Function1<HandTracker.Job, Unit>() { // from class: com.stormvr.app.vrroom.VrRenderer.submitHandFrame.1
                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(HandTracker.Job job) {
                            invoke2(job);
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(HandTracker.Job j) {
                            Intrinsics.checkNotNullParameter(j, "j");
                            j.copyFrom(im);
                            if (useArPose) {
                                VrRenderer.this.eyeToSceneFromAr(j.getPose());
                            } else {
                                Matrix.invertM(j.getPose(), 0, VrRenderer.this.view, 0);
                            }
                            j.setFx(intr.getFocalLength()[0]);
                            j.setFy(intr.getFocalLength()[1]);
                            j.setCx(intr.getPrincipalPoint()[0]);
                            j.setCy(intr.getPrincipalPoint()[1]);
                            j.setRot(rot);
                            j.setTsNs(frame.getTimestamp());
                            j.setSubmitNs(System.nanoTime());
                        }
                    });
                    this.camErr = "";
                } catch (Exception e3) {
                    this.camErr = "câmera: " + e3.getClass().getSimpleName();
                }
            } finally {
                if (img != null) {
                    try {
                        img.close();
                    } catch (Exception e4) {
                    }
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0066  */
    /* JADX WARN: Code duplicated, block: B:32:0x0084  */
    /* JADX WARN: Code duplicated, block: B:43:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:49:0x00ca  */
    private final void updateHands() throws Throwable {
        Throwable th;
        boolean ok;
        boolean z;
        float f;
        boolean z2;
        boolean z3;
        int i;
        HandTracker handTracker;
        HandsFrame f2 = null;
        if (this.st.getHandsOn() && (handTracker = this.tracker) != null) {
            f2 = handTracker.getLatest();
        }
        long now = System.nanoTime();
        float f3 = 1.0E9f;
        float fCoerceIn = this.lastHandsNs == 0 ? 0.016f : RangesKt.coerceIn((now - this.lastHandsNs) / 1.0E9f, 0.001f, 0.1f);
        this.lastHandsNs = now;
        synchronized (this.st.getHandLock()) {
            int i2 = 0;
            int h = 0;
            while (h < 2) {
                if (f2 != null) {
                    try {
                        if (!f2.getValid()[h] || now - f2.getArrivalNs() >= 300000000) {
                            ok = false;
                        } else {
                            ok = true;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        throw th;
                    }
                } else {
                    ok = false;
                }
                try {
                    this.st.getHandValid()[h] = ok;
                    boolean[] handPinch = this.st.getHandPinch();
                    if (ok) {
                        Intrinsics.checkNotNull(f2);
                        if (f2.getPinch()[h]) {
                            z = true;
                        } else {
                            z = false;
                        }
                    } else {
                        z = false;
                    }
                    handPinch[h] = z;
                    float[] handRatio = this.st.getHandRatio();
                    if (ok) {
                        Intrinsics.checkNotNull(f2);
                        f = f2.getRatio()[h];
                    } else {
                        f = 1.0f;
                    }
                    handRatio[h] = f;
                    boolean[] handClosing = this.st.getHandClosing();
                    if (ok) {
                        Intrinsics.checkNotNull(f2);
                        if (f2.getClosing()[h]) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                    } else {
                        z2 = false;
                    }
                    handClosing[h] = z2;
                    boolean[] handPalm = this.st.getHandPalm();
                    if (ok) {
                        Intrinsics.checkNotNull(f2);
                        if (f2.getPalmPinky()[h]) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                    } else {
                        z3 = false;
                    }
                    handPalm[h] = z3;
                    if (ok) {
                        float camLat = this.st.getPassthrough() ? 0.0f : this.arLatNs / f3;
                        Intrinsics.checkNotNull(f2);
                        float age = RangesKt.coerceIn(((((now - f2.getArrivalNs()) + f2.getLatNs()) / f3) + camLat) * 0.85f, 0.0f, 0.12f);
                        float[] src = f2.getPts()[h];
                        float[] v = f2.getVel()[h];
                        float[] dst = this.st.getHandPts()[h];
                        float[] r = this.hRender[h];
                        float[] ro = this.hRoot[h];
                        float sp = (float) Math.sqrt((v[0] * v[0]) + (v[1] * v[1]) + (v[2] * v[2]));
                        float pk = sp < 0.04f ? 0.0f : RangesKt.coerceIn((sp - 0.04f) / 0.15f, 0.0f, 1.0f) * 0.85f * (2.0f / Math.max(sp, 2.0f));
                        int c = 0;
                        while (true) {
                            float sp2 = sp;
                            i = 3;
                            if (c >= 3) {
                                break;
                            }
                            float t = src[c] + (v[c] * age * pk);
                            float pk2 = pk;
                            if (this.hRenderInit[h]) {
                                ro[c] = ro[c] + ((t - ro[c]) * 1.0f);
                            } else {
                                ro[c] = t;
                            }
                            c++;
                            sp = sp2;
                            pk = pk2;
                        }
                        int i3 = 0;
                        while (i3 < 21) {
                            int c2 = 0;
                            while (c2 < i) {
                                int k = (i3 * 3) + c2;
                                float rel = src[k] - src[c2];
                                if (this.hRenderInit[h]) {
                                    r[k] = r[k] + ((rel - r[k]) * 1.0f);
                                } else {
                                    r[k] = rel;
                                }
                                dst[k] = ro[c2] + r[k];
                                c2++;
                                i = 3;
                            }
                            i3++;
                            i = 3;
                        }
                        this.hRenderInit[h] = true;
                    } else {
                        this.hRenderInit[h] = false;
                    }
                    try {
                        h++;
                        i2 = i2;
                        f2 = f2;
                        now = now;
                        f3 = 1.0E9f;
                    } catch (Throwable th3) {
                        th = th3;
                        throw th;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    throw th;
                }
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    public final float[] getCamPose() {
        return this.camPose;
    }

    public final void setCamPose(float[] fArr) {
        Intrinsics.checkNotNullParameter(fArr, "<set-?>");
        this.camPose = fArr;
    }

    /* JADX INFO: compiled from: VrRenderer.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0019\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\n\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0011\u0010\f\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\tR\u0011\u0010\u000e\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\tR\u0011\u0010\u0010\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\tR\u0011\u0010\u0012\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\tR\u0011\u0010\u0014\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\tR\u0011\u0010\u0016\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\tR\u0011\u0010\u0018\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\tR\u0011\u0010\u001a\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\tR\u0011\u0010\u001c\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\tR\u0011\u0010\u001e\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\t¨\u0006 "}, d2 = {"Lcom/stormvr/app/vrroom/VrRenderer$SurfProg;", "", "vs", "", "fs", "(Lcom/stormvr/app/vrroom/VrRenderer;Ljava/lang/String;Ljava/lang/String;)V", "aPos", "", "getAPos", "()I", "p", "getP", "uColor", "getUColor", "uDepth", "getUDepth", "uOrg", "getUOrg", "uRect", "getURect", "uRound", "getURound", "uSA", "getUSA", "uSB", "getUSB", "uTex", "getUTex", "uTexture", "getUTexture", "uVP", "getUVP", "app_arcoreDebug"}, k = 1, mv = {1, 9, 0}, xi = 48)
    private final class SurfProg {
        private final int aPos;
        private final int p;
        final /* synthetic */ VrRenderer this$0;
        private final int uColor;
        private final int uDepth;
        private final int uOrg;
        private final int uRect;
        private final int uRound;
        private final int uSA;
        private final int uSB;
        private final int uTex;
        private final int uTexture;
        private final int uVP;

        public SurfProg(VrRenderer this$0, String vs, String fs) {
            Intrinsics.checkNotNullParameter(vs, "vs");
            Intrinsics.checkNotNullParameter(fs, "fs");
            this.this$0 = this$0;
            this.p = this.this$0.program(vs, fs);
            this.aPos = GLES20.glGetAttribLocation(this.p, "aPos");
            this.uVP = GLES20.glGetUniformLocation(this.p, "uVP");
            this.uRect = GLES20.glGetUniformLocation(this.p, "uRect");
            this.uOrg = GLES20.glGetUniformLocation(this.p, "uOrg");
            this.uSA = GLES20.glGetUniformLocation(this.p, "uSA");
            this.uSB = GLES20.glGetUniformLocation(this.p, "uSB");
            this.uDepth = GLES20.glGetUniformLocation(this.p, "uDepth");
            this.uTex = GLES20.glGetUniformLocation(this.p, "uTex");
            this.uColor = GLES20.glGetUniformLocation(this.p, "uColor");
            this.uTexture = GLES20.glGetUniformLocation(this.p, "uTexture");
            this.uRound = GLES20.glGetUniformLocation(this.p, "uRound");
        }

        public final int getP() {
            return this.p;
        }

        public final int getAPos() {
            return this.aPos;
        }

        public final int getUVP() {
            return this.uVP;
        }

        public final int getURect() {
            return this.uRect;
        }

        public final int getUOrg() {
            return this.uOrg;
        }

        public final int getUSA() {
            return this.uSA;
        }

        public final int getUSB() {
            return this.uSB;
        }

        public final int getUDepth() {
            return this.uDepth;
        }

        public final int getUTex() {
            return this.uTex;
        }

        public final int getUColor() {
            return this.uColor;
        }

        public final int getUTexture() {
            return this.uTexture;
        }

        public final int getURound() {
            return this.uRound;
        }
    }

    public final Surface getSurface2() {
        return this.surface2;
    }

    public final void setSurface2(Surface surface) {
        this.surface2 = surface;
    }

    private final float[] getLiveMat() {
        return this.st.getLiveTex() == 0 ? this.texMat : this.texMat2;
    }

    private final int getLiveTexId() {
        return this.st.getLiveTex() == 0 ? this.texId : this.texId2;
    }

    private final float[] getOtherMat() {
        return this.st.getLiveTex() == 0 ? this.texMat2 : this.texMat;
    }

    private final int getOtherTexId() {
        return this.st.getLiveTex() == 0 ? this.texId2 : this.texId;
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public void onSurfaceCreated(GL10 gl, EGLConfig config) {
        int iProgram;
        this.roomProg = program(ROOM_VS, ROOM_FS);
        this.rPos = GLES20.glGetAttribLocation(this.roomProg, "aPos");
        this.rVP = GLES20.glGetUniformLocation(this.roomProg, "uVP");
        this.rModel = GLES20.glGetUniformLocation(this.roomProg, "uModel");
        this.rColor = GLES20.glGetUniformLocation(this.roomProg, "uColor");
        this.rMode = GLES20.glGetUniformLocation(this.roomProg, "uMode");
        this.rScale = GLES20.glGetUniformLocation(this.roomProg, "uScale");
        this.rLight = GLES20.glGetUniformLocation(this.roomProg, "uLight");
        this.rLite = GLES20.glGetUniformLocation(this.roomProg, "uLite");
        this.surfExt = new SurfProg(this, SURF_VS, EXT_FS);
        this.surfUi = new SurfProg(this, SURF_VS, SURF_UI_FS);
        this.surfColor = new SurfProg(this, SURF_VS, SURF_COLOR_FS);
        this.bgProg = program(BG_VS, BG_FS);
        this.lensProg = program("\nattribute vec2 aPos;\nvarying vec2 vUV;\nvoid main() {\n  vUV = aPos * 0.5 + 0.5;\n  gl_Position = vec4(aPos, 0.0, 1.0);\n}\n", "\nprecision highp float;\nuniform sampler2D uTex;\nuniform float uK1;\nuniform vec3 uTint;\nuniform float uGlare;\nuniform float uK2;\nuniform float uAspect;\nuniform float uSep;\nvarying vec2 vUV;\nvoid main() {\n  float eye = step(0.5, vUV.x);\n  vec2 e = vec2((vUV.x - eye * 0.5) * 2.0, vUV.y);\n  e.x = e.x + (eye < 0.5 ? uSep : -uSep);\n  vec2 p = (e - 0.5) * 2.0;\n  p.x = p.x * uAspect;\n  float r2 = dot(p, p);\n  float sc = 1.0 + uK1 * r2 + uK2 * r2 * r2;\n  vec2 s = 0.5 + (e - 0.5) * sc;\n  if (s.x < 0.0 || s.x > 1.0 || s.y < 0.0 || s.y > 1.0) {\n    gl_FragColor = vec4(0.0, 0.0, 0.0, 1.0);\n  } else {\n    vec3 c = texture2D(uTex, vec2(s.x * 0.5 + eye * 0.5, s.y)).rgb;\n    gl_FragColor = vec4(c * uTint / (1.0 + uGlare * max(c.r, max(c.g, c.b))), 1.0);\n  }\n}\n");
        try {
            iProgram = program("\nattribute vec2 aPos;\nvarying vec2 vUV;\nvoid main() {\n  vUV = aPos * 0.5 + 0.5;\n  gl_Position = vec4(aPos, 0.0, 1.0);\n}\n", "\nprecision highp float;\nuniform sampler2D uTex;\nuniform vec3 uK;\nuniform vec3 uTint;\nuniform float uGlare;\nuniform vec4 uScrL;\nuniform vec4 uScrR;\nuniform vec4 uTexL;\nuniform vec4 uTexR;\nvarying vec2 vUV;\nvoid main() {\n  float eye = step(0.5, vUV.x);\n  vec4 sp = eye < 0.5 ? uScrL : uScrR;\n  vec4 tp = eye < 0.5 ? uTexL : uTexR;\n  vec2 t = vec2(vUV.x * sp.x - sp.z, vUV.y * sp.y - sp.w);\n  float r2 = dot(t, t);\n  float f = 1.0 + uK.x * r2 + uK.y * r2 * r2 + uK.z * r2 * r2 * r2;\n  vec2 d = t * f;\n  vec2 s = vec2((d.x + tp.z) / tp.x, (d.y + tp.w) / tp.y);\n  if (s.x < 0.0 || s.x > 1.0 || s.y < 0.0 || s.y > 1.0) {\n    gl_FragColor = vec4(0.0, 0.0, 0.0, 1.0);\n  } else {\n    vec3 c = texture2D(uTex, vec2(s.x * 0.5 + eye * 0.5, s.y)).rgb;\n    gl_FragColor = vec4(c * uTint / (1.0 + uGlare * max(c.r, max(c.g, c.b))), 1.0);\n  }\n}\n");
        } catch (Throwable th) {
            iProgram = 0;
        }
        this.cbLensProg = iProgram;
        this.eyeProg = program("attribute vec2 aPos;\nvoid main() { gl_Position = vec4(aPos, 0.0, 1.0); }\n",
                "precision mediump float;\nuniform vec4 uColor;\nvoid main() { gl_FragColor = uColor; }\n");
        this.fsProg = program("\nattribute vec2 aPos;\nuniform mat4 uTex;\nuniform vec2 uScale;\nvarying vec2 vUV;\nvoid main() {\n  vUV = (uTex * vec4(aPos.x * 0.5 + 0.5, aPos.y * 0.5 + 0.5, 0.0, 1.0)).xy;\n  gl_Position = vec4(aPos * uScale, 0.0, 1.0);\n}\n", "\n#extension GL_OES_EGL_image_external : require\nprecision mediump float;\nuniform samplerExternalOES uTexture;\nvarying vec2 vUV;\nvoid main() { gl_FragColor = texture2D(uTexture, vUV); }\n");
        this.lensFbo = 0;
        this.lensTex = 0;
        this.lensDepth = 0;
        this.bgPos = GLES20.glGetAttribLocation(this.bgProg, "aPos");
        this.bgUvLoc = GLES20.glGetAttribLocation(this.bgProg, "aUV");
        this.bgSampler = GLES20.glGetUniformLocation(this.bgProg, "uTexture");
        this.bgReady = false;
        this.handProg = program(HAND_VS, HAND_FS);
        this.dimProg = program("attribute vec2 aPos; void main() { gl_Position = vec4(aPos, 0.0, 1.0); }", "precision mediump float; uniform float uA; void main() { gl_FragColor = vec4(0.0, 0.0, 0.0, uA); }");
        this.dimPos = GLES20.glGetAttribLocation(this.dimProg, "aPos");
        this.dimA = GLES20.glGetUniformLocation(this.dimProg, "uA");
        // Limite de área: âmbar nas bordas ao chegar perto, vermelho na tela toda ao passar.
        this.safeProg = program("attribute vec2 aPos; varying vec2 vP; void main() { vP = aPos; gl_Position = vec4(aPos, 0.0, 1.0); }",
                "precision mediump float; varying vec2 vP; uniform float uL; void main() { "
                        + "float edge = smoothstep(0.35, 1.1, length(vP)); "
                        + "vec3 col = mix(vec3(1.0, 0.7, 0.1), vec3(0.95, 0.1, 0.1), uL); "
                        + "gl_FragColor = vec4(col, uL * mix(0.35 * uL, 0.85, edge)); }");
        this.safePos = GLES20.glGetAttribLocation(this.safeProg, "aPos");
        this.safeLv = GLES20.glGetUniformLocation(this.safeProg, "uL");
        this.safeQuad = java.nio.ByteBuffer.allocateDirect(32).order(java.nio.ByteOrder.nativeOrder()).asFloatBuffer();
        this.safeQuad.put(new float[]{-1.0f, -1.0f, 1.0f, -1.0f, -1.0f, 1.0f, 1.0f, 1.0f});
        this.olProg = program(OL_VS, OL_FS);
        this.olPos = GLES20.glGetAttribLocation(this.olProg, "aPos");
        this.olRect = GLES20.glGetUniformLocation(this.olProg, "uRect");
        this.olView = GLES20.glGetUniformLocation(this.olProg, "uView");
        this.olSegU = GLES20.glGetUniformLocation(this.olProg, "uSeg");
        this.olRadU = GLES20.glGetUniformLocation(this.olProg, "uRad");
        this.olNU = GLES20.glGetUniformLocation(this.olProg, "uN");
        this.olLineU = GLES20.glGetUniformLocation(this.olProg, "uLine");
        this.olColU = GLES20.glGetUniformLocation(this.olProg, "uCol");
        this.hTaper = GLES20.glGetUniformLocation(this.handProg, "uTaper");
        this.hFlat = GLES20.glGetUniformLocation(this.handProg, "uFlat");
        this.hPos = GLES20.glGetAttribLocation(this.handProg, "aPos");
        this.hNrm = GLES20.glGetAttribLocation(this.handProg, "aNrm");
        this.hVP = GLES20.glGetUniformLocation(this.handProg, "uVP");
        this.hModel = GLES20.glGetUniformLocation(this.handProg, "uModel");
        this.hColor = GLES20.glGetUniformLocation(this.handProg, "uColor");
        this.hEye = GLES20.glGetUniformLocation(this.handProg, "uEye");
        this.uiProg = program(UI_VS, UI_FS);
        this.uPos = GLES20.glGetAttribLocation(this.uiProg, "aPos");
        this.uMvp = GLES20.glGetUniformLocation(this.uiProg, "uMVP");
        this.uSampler = GLES20.glGetUniformLocation(this.uiProg, "uTexture");
        this.ui.getToolbar().initTexture();
        this.ui.getKeyboard().initTexture();
        this.ui.getStatus().initTexture();
        this.ui.getNotice().initTexture();
        this.ui.getRadial().initTexture();
        this.ui.getRect().initTexture();
        this.ui.getBright().initTexture();
        this.ui.getCbHud().initTexture();
        this.ui.getCbSplash().initTexture();
        this.ui.getRing().initTexture();
        int[] t = new int[3];
        GLES20.glGenTextures(3, t, 0);
        this.texId = t[0];
        this.arTexId = t[1];
        this.texId2 = t[2];
        this.arTexSet = false;
        for (int id : t) {
            GLES20.glBindTexture(36197, id);
            GLES20.glTexParameteri(36197, 10241, 9729);
            GLES20.glTexParameteri(36197, 10240, 9729);
            GLES20.glTexParameteri(36197, 10242, 33071);
            GLES20.glTexParameteri(36197, 10243, 33071);
        }
        try {
            Surface surface = this.surface;
            if (surface != null) {
                surface.release();
            }
        } catch (Exception e) {
        }
        try {
            SurfaceTexture surfaceTexture = this.surfaceTex;
            if (surfaceTexture != null) {
                surfaceTexture.release();
            }
        } catch (Exception e2) {
        }
        SurfaceTexture stex = new SurfaceTexture(this.texId);
        stex.setDefaultBufferSize(1600, 900);
        stex.setOnFrameAvailableListener(new SurfaceTexture.OnFrameAvailableListener() { // from class: com.stormvr.app.vrroom.VrRenderer$$ExternalSyntheticLambda0
            @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
            public final void onFrameAvailable(SurfaceTexture surfaceTexture2) {
                VrRenderer.onSurfaceCreated$lambda$20(VrRenderer.this, surfaceTexture2);
            }
        });
        this.surfaceTex = stex;
        this.surface = new Surface(stex);
        this.onSurface.invoke(this.surface);
        try {
            Surface surface2 = this.surface2;
            if (surface2 != null) {
                surface2.release();
            }
        } catch (Exception e3) {
        }
        try {
            SurfaceTexture surfaceTexture2 = this.surfaceTex2;
            if (surfaceTexture2 != null) {
                surfaceTexture2.release();
            }
        } catch (Exception e4) {
        }
        SurfaceTexture stex2 = new SurfaceTexture(this.texId2);
        stex2.setDefaultBufferSize(1600, 900);
        stex2.setOnFrameAvailableListener(new SurfaceTexture.OnFrameAvailableListener() { // from class: com.stormvr.app.vrroom.VrRenderer$$ExternalSyntheticLambda1
            @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
            public final void onFrameAvailable(SurfaceTexture surfaceTexture3) {
                VrRenderer.onSurfaceCreated$lambda$21(VrRenderer.this, surfaceTexture3);
            }
        });
        this.surfaceTex2 = stex2;
        this.surface2 = new Surface(stex2);
        GLES20.glEnable(2929);
        GLES20.glEnable(3042);
        GLES20.glBlendFunc(770, 771);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onSurfaceCreated$lambda$20(VrRenderer this$0, SurfaceTexture it) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.frameAvailable.set(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onSurfaceCreated$lambda$21(VrRenderer this$0, SurfaceTexture it) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.frameAvailable2.set(true);
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public void onSurfaceChanged(GL10 gl, int w, int h) {
        this.width = w;
        this.height = h;
        makeLensTarget(w, h);
    }

    private final void makeLensTarget(int w, int h) {
        if (this.lensFbo != 0) {
            GLES20.glDeleteFramebuffers(1, new int[]{this.lensFbo}, 0);
            GLES20.glDeleteTextures(1, new int[]{this.lensTex}, 0);
            GLES20.glDeleteRenderbuffers(1, new int[]{this.lensDepth}, 0);
            this.lensFbo = 0;
            this.lensTex = 0;
            this.lensDepth = 0;
        }
        if (w < 2 || h < 2) {
            return;
        }
        int[] t = new int[1];
        GLES20.glGenTextures(1, t, 0);
        this.lensTex = t[0];
        GLES20.glBindTexture(3553, this.lensTex);
        GLES20.glTexImage2D(3553, 0, 6408, w, h, 0, 6408, 5121, null);
        GLES20.glTexParameteri(3553, 10241, 9729);
        GLES20.glTexParameteri(3553, 10240, 9729);
        GLES20.glTexParameteri(3553, 10242, 33071);
        GLES20.glTexParameteri(3553, 10243, 33071);
        int[] rb = new int[1];
        GLES20.glGenRenderbuffers(1, rb, 0);
        this.lensDepth = rb[0];
        GLES20.glBindRenderbuffer(36161, this.lensDepth);
        GLES20.glRenderbufferStorage(36161, 33189, w, h);
        int[] fb = new int[1];
        GLES20.glGenFramebuffers(1, fb, 0);
        this.lensFbo = fb[0];
        GLES20.glBindFramebuffer(36160, this.lensFbo);
        GLES20.glFramebufferTexture2D(36160, 36064, 3553, this.lensTex, 0);
        GLES20.glFramebufferRenderbuffer(36160, 36096, 36161, this.lensDepth);
        boolean ok = GLES20.glCheckFramebufferStatus(36160) == 36053;
        GLES20.glBindFramebuffer(36160, 0);
        if (!ok) {
            this.lensFbo = 0;
        }
    }

    static /* synthetic */ void drawFullscreen$default(VrRenderer vrRenderer, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        vrRenderer.drawFullscreen(z);
    }

    private final void drawFullscreen(boolean toLensFbo) {
        GLES20.glBindFramebuffer(36160, toLensFbo ? this.lensFbo : 0);
        GLES20.glDisable(3089);
        GLES20.glDisable(2929);
        GLES20.glDisable(3042);
        GLES20.glViewport(0, 0, this.width, this.height);
        GLES20.glClearColor(0.0f, 0.0f, 0.0f, 1.0f);
        GLES20.glClear(16384);
        float sx = 1.0f;
        float sy = 1.0f;
        if (!this.st.getFsFill() && this.width > 0 && this.height > 0) {
            float sa = (float) this.width / this.height;
            if (sa > 1.7777778f) {
                sx = 1.7777778f / sa;
            } else {
                sy = sa / 1.7777778f;
            }
        }
        GLES20.glUseProgram(this.fsProg);
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(36197, getLiveTexId());
        GLES20.glUniform1i(GLES20.glGetUniformLocation(this.fsProg, "uTexture"), 0);
        GLES20.glUniformMatrix4fv(GLES20.glGetUniformLocation(this.fsProg, "uTex"), 1, false, getLiveMat(), 0);
        GLES20.glUniform2f(GLES20.glGetUniformLocation(this.fsProg, "uScale"), sx, sy);
        int aPos = GLES20.glGetAttribLocation(this.fsProg, "aPos");
        this.lensQuad.position(0);
        GLES20.glVertexAttribPointer(aPos, 2, 5126, false, 8, (Buffer) this.lensQuad);
        GLES20.glEnableVertexAttribArray(aPos);
        GLES20.glDrawArrays(5, 0, 4);
        GLES20.glDisableVertexAttribArray(aPos);
        GLES20.glEnable(2929);
        GLES20.glEnable(3042);
    }

    private final void lensPass() {
        GLES20.glBindFramebuffer(36160, 0);
        GLES20.glViewport(0, 0, this.width, this.height);
        GLES20.glDisable(2929);
        GLES20.glDisable(3042);
        GLES20.glDisable(3089);
        GLES20.glClearColor(0.0f, 0.0f, 0.0f, 1.0f);
        GLES20.glClear(16384);
        if (this.st.getCbOn() && this.cbLensProg != 0) {
            GLES20.glUseProgram(this.cbLensProg);
            eyeCare(this.cbLensProg);
            GLES20.glActiveTexture(33984);
            GLES20.glBindTexture(3553, this.lensTex);
            GLES20.glUniform1i(GLES20.glGetUniformLocation(this.cbLensProg, "uTex"), 0);
            GLES20.glUniform3f(GLES20.glGetUniformLocation(this.cbLensProg, "uK"), this.st.getCbK()[0], this.st.getCbK()[1], this.st.getCbK()[2]);
            GLES20.glUniform4f(GLES20.glGetUniformLocation(this.cbLensProg, "uScrL"), this.st.getCbScr()[0], this.st.getCbScr()[1], this.st.getCbScr()[2], this.st.getCbScr()[3]);
            GLES20.glUniform4f(GLES20.glGetUniformLocation(this.cbLensProg, "uScrR"), this.st.getCbScr()[4], this.st.getCbScr()[5], this.st.getCbScr()[6], this.st.getCbScr()[7]);
            float t0 = this.st.getCbTex()[0];
            float t1 = this.st.getCbTex()[1];
            float t2 = this.st.getCbTex()[2];
            float t3 = this.st.getCbTex()[3];
            float t4 = this.st.getCbTex()[4];
            float t5 = this.st.getCbTex()[5];
            float t6 = this.st.getCbTex()[6];
            float t7 = this.st.getCbTex()[7];
            GLES20.glUniform4f(GLES20.glGetUniformLocation(this.cbLensProg, "uTexL"), t0, t1, t2, t3);
            GLES20.glUniform4f(GLES20.glGetUniformLocation(this.cbLensProg, "uTexR"), t4, t5, t6, t7);
            int aPosCb = GLES20.glGetAttribLocation(this.cbLensProg, "aPos");
            this.lensQuad.position(0);
            GLES20.glVertexAttribPointer(aPosCb, 2, 5126, false, 8, (Buffer) this.lensQuad);
            GLES20.glEnableVertexAttribArray(aPosCb);
            GLES20.glDrawArrays(5, 0, 4);
            GLES20.glDisableVertexAttribArray(aPosCb);
            GLES20.glEnable(2929);
            GLES20.glEnable(3042);
            return;
        }
        GLES20.glUseProgram(this.lensProg);
        eyeCare(this.lensProg);
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(3553, this.lensTex);
        GLES20.glUniform1i(GLES20.glGetUniformLocation(this.lensProg, "uTex"), 0);
        GLES20.glUniform1f(GLES20.glGetUniformLocation(this.lensProg, "uK1"), this.st.getK1());
        GLES20.glUniform1f(GLES20.glGetUniformLocation(this.lensProg, "uK2"), this.st.getK2());
        GLES20.glUniform1f(GLES20.glGetUniformLocation(this.lensProg, "uAspect"), (this.width / 2.0f) / this.height);
        GLES20.glUniform1f(GLES20.glGetUniformLocation(this.lensProg, "uSep"), this.st.getSepOffFrac() * 2.0f);
        int aPos = GLES20.glGetAttribLocation(this.lensProg, "aPos");
        this.lensQuad.position(0);
        GLES20.glVertexAttribPointer(aPos, 2, 5126, false, 8, (Buffer) this.lensQuad);
        GLES20.glEnableVertexAttribArray(aPos);
        GLES20.glDrawArrays(5, 0, 4);
        GLES20.glDisableVertexAttribArray(aPos);
        GLES20.glEnable(2929);
        GLES20.glEnable(3042);
    }

    private boolean eyeCareDone;
    private int eyeProg;

    private void eyeCare(int prog) {
        this.eyeCareDone = true;
        GLES20.glUniform1f(GLES20.glGetUniformLocation(prog, "uGlare"), EyeCare.glare(this.st.eyeGlare));
        GLES20.glUniform3f(GLES20.glGetUniformLocation(prog, "uTint"), 1.0f, EyeCare.green(this.st.eyeBlue), EyeCare.blue(this.st.eyeBlue));
    }

    /** Sem a passagem das lentes (tela cheia, 2D) não há textura para corrigir: escurece por multiplicação. */
    private void eyeCareOverlay() {
        if ((this.st.eyeGlare == 0 && this.st.eyeBlue == 0) || this.eyeProg == 0) {
            return;
        }
        float g = 1.0f / (1.0f + EyeCare.glare(this.st.eyeGlare));
        GLES20.glBindFramebuffer(36160, 0);
        GLES20.glViewport(0, 0, this.width, this.height);
        GLES20.glDisable(2929);
        GLES20.glDisable(3089);
        GLES20.glEnable(3042);
        GLES20.glBlendFunc(GLES20.GL_ZERO, GLES20.GL_SRC_COLOR);
        GLES20.glUseProgram(this.eyeProg);
        GLES20.glUniform4f(GLES20.glGetUniformLocation(this.eyeProg, "uColor"), g, g * EyeCare.green(this.st.eyeBlue), g * EyeCare.blue(this.st.eyeBlue), 1.0f);
        int pos = GLES20.glGetAttribLocation(this.eyeProg, "aPos");
        this.lensQuad.position(0);
        GLES20.glVertexAttribPointer(pos, 2, 5126, false, 8, (Buffer) this.lensQuad);
        GLES20.glEnableVertexAttribArray(pos);
        GLES20.glDrawArrays(5, 0, 4);
        GLES20.glDisableVertexAttribArray(pos);
        GLES20.glBlendFunc(770, 771);
        GLES20.glEnable(2929);
    }

    private final void pace() {
        int cap = this.st.getFpsCapEff();
        if (cap <= 0) {
            this.paceNext = 0L;
            return;
        }
        long step = 1000000000 / ((long) cap);
        long now = System.nanoTime();
        long next = this.paceNext == 0 ? now : this.paceNext + step;
        if (next < now - step) {
            next = now;
        }
        long wait = (next - now) - 1500000;
        if (wait > 0) {
            LockSupport.parkNanos(wait);
        }
        this.paceNext = next;
    }

    public final Function2<String, Throwable, Unit> getOnSoftError() {
        return (Function2) this.onSoftError;
    }

    public final void setOnSoftError(Function2<? super String, ? super Throwable, Unit> function2) {
        this.onSoftError = function2;
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public void onDrawFrame(GL10 gl) {
        try {
            this.eyeCareDone = false;
            onDrawFrameInner(gl);
            if (!this.eyeCareDone && !this.st.getTrackOnly()) {
                eyeCareOverlay();
            }
        } catch (Throwable t) {
            Function2<? super String, ? super Throwable, Unit> function2 = this.onSoftError;
            if (function2 != null) {
                function2.invoke("onDrawFrame", t);
            }
        }
    }

    private final void onDrawFrameInner(GL10 gl) throws Throwable {
        SurfaceTexture surfaceTexture;
        if (this.st.getTrackOnly()) {
            if (this.frameAvailable.getAndSet(false) && (surfaceTexture = this.surfaceTex) != null) {
                surfaceTexture.updateTexImage();
            }
            updateHead();
            GLES20.glClearColor(0.02f, 0.02f, 0.03f, 1.0f);
            GLES20.glClear(16384);
            return;
        }
        pace();
        this.fpsCount++;
        long nowNs = System.nanoTime();
        stepCamZoom(nowNs);
        if (nowNs - this.fpsT > 1000000000) {
            this.st.setGlFps(this.fpsCount);
            this.fpsCount = 0;
            this.fpsT = nowNs;
        }
        if (this.frameAvailable.getAndSet(false)) {
            SurfaceTexture surfaceTexture2 = this.surfaceTex;
            if (surfaceTexture2 != null) {
                surfaceTexture2.updateTexImage();
            }
            SurfaceTexture surfaceTexture3 = this.surfaceTex;
            if (surfaceTexture3 != null) {
                surfaceTexture3.getTransformMatrix(this.texMat);
            }
        }
        if (this.frameAvailable2.getAndSet(false)) {
            SurfaceTexture surfaceTexture4 = this.surfaceTex2;
            if (surfaceTexture4 != null) {
                surfaceTexture4.updateTexImage();
            }
            SurfaceTexture surfaceTexture5 = this.surfaceTex2;
            if (surfaceTexture5 != null) {
                surfaceTexture5.getTransformMatrix(this.texMat2);
            }
        }
        this.ui.getToolbar().uploadIfDirty();
        this.ui.getStatus().uploadIfDirty();
        this.ui.getNotice().uploadIfDirty();
        if (this.st.getRadialOn()) {
            this.ui.getRadial().uploadIfDirty();
        }
        if (this.st.getRectOn()) {
            (this.st.getRectBright() ? this.ui.getBright() : this.ui.getRect()).uploadIfDirty();
        }
        if (this.st.getCbOn()) {
            this.ui.getCbHud().uploadIfDirty();
            this.ui.getCbSplash().uploadIfDirty();
        }
        if (this.st.getHoldProg() > 0.0f) {
            this.ui.getRing().uploadIfDirty();
        }
        if (this.st.getKbVisible()) {
            this.ui.getKeyboard().uploadIfDirty();
        }
        if (this.st.getFullscreen()) {
            if (this.st.getPcMode() || this.st.getTrackInFs()) {
                updateHead();
            }
            if (!this.st.getPcMode() || !this.st.getStereo() || !this.st.getCbOn() || this.cbLensProg == 0 || this.lensFbo == 0) {
                drawFullscreen$default(this, false, 1, null);
                drawSafeAreaFullscreen();
                return;
            }
            drawFullscreen(true);
            lensPass();
            drawSafeAreaFullscreen();
            if (this.st.getCbHud()) {
                drawCbHud();
                return;
            }
            return;
        }
        updateHead();
        boolean lens = this.st.getStereo() && this.lensFbo != 0 && ((this.st.getCbOn() && this.cbLensProg != 0) || this.st.getK1() > 0.005f || this.st.getK2() > 0.005f);
        GLES20.glBindFramebuffer(36160, lens ? this.lensFbo : 0);
        GLES20.glEnable(2929);
        GLES20.glEnable(3042);
        GLES20.glBlendFunc(770, 771);
        GLES20.glDepthMask(true);
        GLES20.glDisable(3089);
        GLES20.glViewport(0, 0, this.width, this.height);
        GLES20.glClearColor(0.0f, 0.0f, 0.0f, 1.0f);
        GLES20.glClear(16640);
        if (this.st.getStereo()) {
            int w = this.width / 2;
            float half = this.st.getIpdMm() / 2000.0f;
            int off = lens ? 0 : (int) (this.st.getSepOffFrac() * this.width);
            float fov = this.st.getFovDeg();
            GLES20.glEnable(3089);
            GLES20.glScissor(0, 0, w, this.height);
            this.curEye = 0;
            renderEye(-off, 0, w, this.height, half, fov);
            GLES20.glScissor(w, 0, this.width - w, this.height);
            this.curEye = 1;
            renderEye(w + off, 0, w, this.height, -half, fov);
            this.curEye = -1;
            GLES20.glDisable(3089);
            if (lens) {
                lensPass();
            }
            if (!this.st.getCbOn() || !this.st.getCbHud()) {
                return;
            }
            drawCbHud();
            return;
        }
        this.curEye = -1;
        renderEye(0, 0, this.width, this.height, 0.0f, 75.0f);
    }

    private final void drawCbHud() {
        boolean splash = System.currentTimeMillis() < this.st.getCbSplashUntil();
        GLES20.glBindFramebuffer(36160, 0);
        GLES20.glViewport(0, 0, this.width, this.height);
        GLES20.glDisable(2929);
        GLES20.glEnable(3042);
        GLES20.glUseProgram(this.uiProg);
        Matrix.setIdentityM(this.mvp, 0);
        Matrix.scaleM(this.mvp, 0, 2.0f, 2.0f, 1.0f);
        GLES20.glUniformMatrix4fv(this.uMvp, 1, false, this.mvp, 0);
        GLES20.glActiveTexture(33984);
        VrUi vrUi = this.ui;
        GLES20.glBindTexture(3553, (splash ? vrUi.getCbSplash() : vrUi.getCbHud()).getTexId());
        GLES20.glUniform1i(this.uSampler, 0);
        GLES20.glEnableVertexAttribArray(this.uPos);
        GLES20.glVertexAttribPointer(this.uPos, 3, 5126, false, 12, (Buffer) this.quad);
        GLES20.glDrawArrays(5, 0, 4);
        GLES20.glEnable(2929);
    }

    private final void updateHead() throws Throwable {
        boolean ok;
        float a;
        float[] vu;
        boolean syncPass = this.st.getPassthrough() && this.bgReady && this.haveRaw0 && System.nanoTime() - this.lastTrackedNs < 200000000;
        if (syncPass) {
            long target = (SystemClock.elapsedRealtimeNanos() - this.arLatNs) - 12000000;
            synchronized (this.lock) {
                rotationAt(target, this.rotTmp);
                Unit unit = Unit.INSTANCE;
            }
        } else {
            synchronized (this.lock) {
                System.arraycopy(this.rotRaw, 0, this.rotTmp, 0, 16);
                Unit unit2 = Unit.INSTANCE;
            }
            predictRotation(this.rotTmp);
        }
        switch (this.st.getRotation()) {
            case 1:
                ok = SensorManager.remapCoordinateSystem(this.rotTmp, 2, 129, this.rotMap);
                break;
            case 2:
                ok = SensorManager.remapCoordinateSystem(this.rotTmp, 129, 130, this.rotMap);
                break;
            case 3:
                ok = SensorManager.remapCoordinateSystem(this.rotTmp, 130, 1, this.rotMap);
                break;
            default:
                ok = false;
                break;
        }
        if (!ok) {
            System.arraycopy(this.rotTmp, 0, this.rotMap, 0, 16);
        }
        float imuFx = -this.rotMap[2];
        float imuFy = -this.rotMap[6];
        updateAr(imuFx, imuFy);
        if (this.st.getRecenter() && Math.abs(imuFx) + Math.abs(imuFy) > 0.1f) {
            this.heading0 = (float) Math.atan2(imuFx, imuFy);
            this.st.setRecenter(false);
            VrState vrState = this.st;
            vrState.setHeadRecenterCount(vrState.getHeadRecenterCount() + 1);
            if (this.haveRaw) {
                this.raw0[0] = this.lastRaw[0];
                this.raw0[1] = this.lastRaw[1];
                this.raw0[2] = this.lastRaw[2];
                this.haveRaw0 = true;
                // Recentrou com o rastreamento perdido: o centro é refeito na primeira posição nova.
                this.needP0 = !TrackHold.fresh(System.nanoTime() - this.arrivalNs);
            } else {
                this.needP0 = true;
            }
        }
        float dsy = 0.0f;
        float dsz = 0.0f;
        if (this.st.getSixDof() && this.haveRaw && this.haveRaw0) {
            float fCoerceIn = 0.0f;
            if (!syncPass) {
                fCoerceIn = TrackHold.aheadSec(System.nanoTime() - this.arrivalNs, this.arLatNs);
            }
            float age = fCoerceIn;
            synchronized (this.velI) {
                if (this.st.getImuPos()) {
                    vu = this.velI;
                } else {
                    vu = this.vel;
                }
                for (int k = 0; k < 3; k++) {
                    float target2 = this.lastRaw[k] + (vu[k] * age);
                    if (syncPass) {
                        this.posS[k] = target2;
                    } else {
                        float[] fArr = this.posS;
                        fArr[k] = fArr[k] + ((target2 - this.posS[k]) * 0.5f);
                    }
                }
                Unit unit3 = Unit.INSTANCE;
                float[] seenPos = this.posS;
                if (syncPass) {
                    // Com a visão real, a posição precisa bater com a imagem da câmera.
                    this.st.steady.reset();
                } else {
                    long posNs = System.nanoTime();
                    seenPos = this.st.steady.apply(this.posS, this.st.headSteady, TrackHold.fresh(posNs - this.arrivalNs), posNs);
                }
                float dx = seenPos[0] - this.raw0[0];
                float dy = seenPos[1] - this.raw0[1];
                float dz = seenPos[2] - this.raw0[2];
                float a2 = this.heading0 - this.yawOff;
                float c = (float) Math.cos(a2);
                float s = (float) Math.sin(a2);
                float dsx = RangesKt.coerceIn((dx * c) - (dy * s), -1.6f, 1.6f);
                dsy = RangesKt.coerceIn((dx * s) + (dy * c), -1.6f, 1.9f);
                dsz = RangesKt.coerceIn(dz, -0.9f, 0.9f);
                a = dsx;
            }
        } else {
            a = 0.0f;
        }
        if (!this.st.getSixDof() && this.st.getExtrasActive()) {
            float gx = this.st.getGaze()[0];
            float gy = this.st.getGaze()[1];
            float gn = (float) Math.sqrt((gx * gx) + (gy * gy));
            if (gn > 0.25f) {
                a += (this.st.getExtraLean() * gy) / gn;
                dsy += ((-this.st.getExtraLean()) * gx) / gn;
            }
            dsz += this.st.getExtraDrop();
        }
        this.st.setHeadX(a);
        this.st.setHeadY(dsy);
        this.st.setHeadZ(dsz);
        if (this.st.getFreezeHead()) {
            double az = Math.toRadians(this.st.getScrAz());
            Matrix.setLookAtM(this.view, 0, 0.0f, 0.0f, 0.0f, (float) Math.sin(az), (float) Math.cos(az), 0.0f, 0.0f, 0.0f, 1.0f);
        } else {
            System.arraycopy(this.rotMap, 0, this.view, 0, 16);
            Matrix.rotateM(this.view, 0, -((float) Math.toDegrees(this.heading0)), 0.0f, 0.0f, 1.0f);
        }
        Matrix.translateM(this.view, 0, -a, -dsy, -dsz);
        VrRenderer $this$updateHead_u24lambda_u2425 = this;
        float[] cp = new float[16];
        if (Matrix.invertM(cp, 0, $this$updateHead_u24lambda_u2425.view, 0)) {
            $this$updateHead_u24lambda_u2425.camPose = cp;
        }
        this.st.getGaze()[0] = -this.view[2];
        this.st.getGaze()[1] = -this.view[6];
        this.st.getGaze()[2] = -this.view[10];
        publishHeadPose(a, dsy, dsz, this.st.getSixDof() && this.haveRaw && this.haveRaw0);
        updateHands();
    }

    private final void publishHeadPose(float px, float py, float pz, boolean posOk) {
        synchronized (this.st.getPoseLock()) {
            this.st.getHeadPosSv()[0] = px;
            this.st.getHeadPosSv()[1] = pz;
            this.st.getHeadPosSv()[2] = -py;
            this.st.setHeadPosOk(posOk);
            Unit unit = Unit.INSTANCE;
        }
    }

    private final void viewToHeadQuat(float[] v, float[] out) {
        float w;
        float w2;
        float x;
        float y;
        float m00 = v[0];
        float m01 = v[1];
        float m02 = v[2];
        float m10 = v[8];
        float m11 = v[9];
        float m12 = v[10];
        float m20 = -v[4];
        float m21 = -v[5];
        float m22 = -v[6];
        float tr = m00 + m11 + m22;
        if (tr > 0.0f) {
            float sq = ((float) Math.sqrt(tr + 1.0f)) * 2.0f;
            w = 0.25f * sq;
            w2 = (m21 - m12) / sq;
            x = (m02 - m20) / sq;
            y = (m10 - m01) / sq;
        } else if (m00 > m11 && m00 > m22) {
            float sq2 = ((float) Math.sqrt(((m00 + 1.0f) - m11) - m22)) * 2.0f;
            float w3 = (m21 - m12) / sq2;
            float x2 = sq2 * 0.25f;
            float y2 = (m01 + m10) / sq2;
            w = w3;
            w2 = x2;
            x = y2;
            y = (m02 + m20) / sq2;
        } else if (m11 > m22) {
            float sq3 = ((float) Math.sqrt(((m11 + 1.0f) - m00) - m22)) * 2.0f;
            float w4 = (m02 - m20) / sq3;
            float x3 = (m01 + m10) / sq3;
            float y3 = sq3 * 0.25f;
            w = w4;
            w2 = x3;
            x = y3;
            y = (m12 + m21) / sq3;
        } else {
            float sq4 = ((float) Math.sqrt(((m22 + 1.0f) - m00) - m11)) * 2.0f;
            float w5 = (m10 - m01) / sq4;
            float x4 = (m02 + m20) / sq4;
            float y4 = (m12 + m21) / sq4;
            w = w5;
            w2 = x4;
            x = y4;
            y = sq4 * 0.25f;
        }
        float n = RangesKt.coerceAtLeast((float) Math.sqrt((w * w) + (w2 * w2) + (x * x) + (y * y)), 1.0E-6f);
        out[0] = w / n;
        out[1] = w2 / n;
        out[2] = x / n;
        out[3] = y / n;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0041  */
    /* JADX WARN: Code duplicated, block: B:21:0x0049  */
    /* JADX WARN: Code duplicated, block: B:25:0x0050  */
    /* JADX WARN: Code duplicated, block: B:30:0x008a  */
    private final void renderEye(int x, int y, int w, int h, float shift, float fov) {
        GLES20.glViewport(x, y, w, h);
        boolean lente = this.st.getCbOn() && this.curEye >= 0 && this.curEye < 2 && this.cbLensProg != 0;
        if (this.st.getPassthrough() && this.bgReady && !(lente && this.st.getStereo())) {
            System.arraycopy(this.arProj, 0, this.proj, 0, 16);
        } else if (lente) {
            float[] t = this.st.getCbFovTan();
            int o = this.curEye * 4;
            Matrix.frustumM(this.proj, 0, (-t[o]) * 0.05f, t[o + 1] * 0.05f, (-t[o + 2]) * 0.05f, t[o + 3] * 0.05f, 0.05f, 60.0f);
        } else {
            Matrix.perspectiveM(this.proj, 0, fov, (float) w / (float) h, 0.05f, 60.0f);
        }
        Matrix.setIdentityM(this.tr, 0);
        this.tr[12] = shift;
        Matrix.multiplyMM(this.eyeView, 0, this.tr, 0, this.view, 0);
        Matrix.multiplyMM(this.vp, 0, this.proj, 0, this.eyeView, 0);
        baseGlState();
        drawScene();
    }

    private final void baseGlState() {
        GLES20.glEnable(2929);
        GLES20.glDepthMask(true);
        GLES20.glEnable(3042);
        GLES20.glBlendFunc(770, 771);
        GLES20.glColorMask(true, true, true, true);
    }

    /** Leva o zoom mostrado até o escolhido, sem salto. */
    private final void stepCamZoom(long nowNs) {
        float alvo = this.st.getCamZoom();
        this.camZoomNow = this.camZoomNs == 0 ? alvo : CamZoom.approach(this.camZoomNow, alvo, (nowNs - this.camZoomNs) / 1.0E9f);
        this.camZoomNs = nowNs;
    }

    private final FloatBuffer cameraQuadForVisor() {
        float z = this.camZoomNow;
        this.camOx = 0.0f;
        this.camOy = 0.0f;
        this.camK = z;
        if (this.st.getCbOn() && this.st.getStereo()) {
            int i = this.curEye;
            if ((i >= 0 && i < 2) && this.cbLensProg != 0 && this.arProj[0] >= 0.01f && this.arProj[5] >= 0.01f) {
                float cx = 1.0f / this.arProj[0];
                float cy = 1.0f / this.arProj[5];
                int o = this.curEye * 4;
                float l = this.st.getCbFovTan()[o];
                float r = this.st.getCbFovTan()[o + 1];
                float b = this.st.getCbFovTan()[o + 2];
                float t = this.st.getCbFovTan()[o + 3];
                float hx = RangesKt.coerceAtLeast((l + r) / 2.0f, 0.01f);
                float hy = RangesKt.coerceAtLeast((b + t) / 2.0f, 0.01f);
                float c0x = (r - l) / 2.0f;
                float c0y = (t - b) / 2.0f;
                float m = (this.st.getCamFill() ? Math.max(Math.max(l, r) / cx, Math.max(b, t) / cy) * 1.02f : 1.0f) * z;
                this.camOx = (-c0x) / hx;
                this.camOy = (-c0y) / hy;
                this.camK = m;
                float x0 = (((-m) * cx) - c0x) / hx;
                float x1 = ((m * cx) - c0x) / hx;
                float y0 = (((-m) * cy) - c0y) / hy;
                float y1 = ((m * cy) - c0y) / hy;
                this.bgPosCb.position(0);
                this.bgPosCb.put(new float[]{x0, y0, x1, y0, x0, y1, x1, y1});
                this.bgPosCb.position(0);
                return this.bgPosCb;
            }
        }
        if (z != 1.0f) {
            // bgPosBuf também cobre a tela no escurecimento e no contorno; por isso o zoom usa o outro.
            this.bgPosCb.position(0);
            this.bgPosCb.put(new float[]{-z, -z, z, -z, -z, z, z, z});
            this.bgPosCb.position(0);
            return this.bgPosCb;
        }
        this.bgPosBuf.position(0);
        return this.bgPosBuf;
    }

    private final void drawBackground() {
        if (this.bgReady) {
            GLES20.glDisable(2929);
            GLES20.glDepthMask(false);
            GLES20.glUseProgram(this.bgProg);
            GLES20.glActiveTexture(33984);
            GLES20.glBindTexture(36197, this.arTexId);
            GLES20.glUniform1i(this.bgSampler, 0);
            GLES20.glEnableVertexAttribArray(this.bgPos);
            GLES20.glEnableVertexAttribArray(this.bgUvLoc);
            GLES20.glVertexAttribPointer(this.bgPos, 2, 5126, false, 8, (Buffer) cameraQuadForVisor());
            this.bgUvBuf.position(0);
            GLES20.glVertexAttribPointer(this.bgUvLoc, 2, 5126, false, 8, (Buffer) this.bgUvBuf);
            GLES20.glDrawArrays(5, 0, 4);
            GLES20.glDepthMask(true);
            GLES20.glEnable(2929);
        }
    }

    /** Em tela cheia a cena da sala não é desenhada: no 3D, repete o alerta em cada olho. */
    private void drawSafeAreaFullscreen() {
        if (this.st.getStereo()) {
            GLES20.glViewport(0, 0, this.width / 2, this.height);
            drawSafeArea();
            GLES20.glViewport(this.width / 2, 0, this.width - this.width / 2, this.height);
            drawSafeArea();
        } else {
            drawSafeArea();
        }
        GLES20.glViewport(0, 0, this.width, this.height);
    }

    private void drawSafeArea() {
        float level = Math.max(this.st.safeCm > 0 ? this.st.safeArea.level() : 0.0f, this.st.obstCm > 0 ? this.st.obstacle.level() : 0.0f);
        if (level <= 0.01f) {
            return;
        }
        GLES20.glDisable(2929);
        GLES20.glDepthMask(false);
        GLES20.glEnable(3042);
        GLES20.glBlendFunc(770, 771);
        GLES20.glUseProgram(this.safeProg);
        GLES20.glUniform1f(this.safeLv, level);
        GLES20.glEnableVertexAttribArray(this.safePos);
        this.safeQuad.position(0);
        GLES20.glVertexAttribPointer(this.safePos, 2, 5126, false, 8, (Buffer) this.safeQuad);
        GLES20.glDrawArrays(5, 0, 4);
        GLES20.glDepthMask(true);
        GLES20.glEnable(2929);
    }

    private final void drawDim() {
        GLES20.glDisable(2929);
        GLES20.glDepthMask(false);
        GLES20.glEnable(3042);
        GLES20.glBlendFunc(770, 771);
        GLES20.glUseProgram(this.dimProg);
        GLES20.glUniform1f(this.dimA, 1.0f - this.st.getBgBright());
        GLES20.glEnableVertexAttribArray(this.dimPos);
        this.bgPosBuf.position(0);
        GLES20.glVertexAttribPointer(this.dimPos, 2, 5126, false, 8, (Buffer) this.bgPosBuf);
        GLES20.glDrawArrays(5, 0, 4);
        GLES20.glDepthMask(true);
        GLES20.glEnable(2929);
    }

    private final void drawScene() {
        if (this.st.getPassthrough() && !this.st.heatPaused) {
            drawBackground();
        } else if (this.st.getRoomTheme() == 1 || this.st.getRoomTheme() == 2) {
            drawNight(this.st.getRoomTheme());
        } else {
            drawRoom();
        }
        if (this.st.getBgBright() < 0.999f) {
            drawDim();
        }
        drawBrowserWindow();
        if (this.st.getKbVisible()) {
            GLES20.glUseProgram(this.uiProg);
            Geom g = this.st.getKb();
            float[] kr = this.st.getKbRot();
            basis(kr[0], kr[3], kr[6], kr[2], kr[5], kr[8], -kr[1], -kr[4], -kr[7], g.getCx(), g.getCy(), g.getCz(), g.getW(), g.getH());
            Matrix.multiplyMM(this.mvp, 0, this.vp, 0, this.model, 0);
            GLES20.glUniformMatrix4fv(this.uMvp, 1, false, this.mvp, 0);
            GLES20.glActiveTexture(33984);
            GLES20.glBindTexture(3553, this.ui.getKeyboard().getTexId());
            GLES20.glUniform1i(this.uSampler, 0);
            GLES20.glEnableVertexAttribArray(this.uPos);
            GLES20.glVertexAttribPointer(this.uPos, 3, 5126, false, 12, (Buffer) this.quad);
            GLES20.glDrawArrays(5, 0, 4);
        }
        if (this.st.getRadialOn() || this.st.getRectOn() || this.st.getHoldProg() > 0.0f) {
            drawOverlays();
        }
        drawHands();
        drawLasers();
        drawSafeArea();
    }

    private final FloatBuffer toBuf(float[] a) {
        FloatBuffer b = ByteBuffer.allocateDirect(a.length * 4).order(ByteOrder.nativeOrder()).asFloatBuffer();
        b.put(a);
        b.position(0);
        Intrinsics.checkNotNull(b);
        return b;
    }

    private final FloatBuffer buildCylinder() {
        float[] a = new float[8 * 6 * 6];
        Ref.IntRef k = new Ref.IntRef();
        for (int i = 0; i < 8; i++) {
            float t0 = (float) ((((double) i) * 6.283185307179586d) / ((double) 8));
            float t1 = (float) ((((double) (i + 1)) * 6.283185307179586d) / ((double) 8));
            float c0 = (float) Math.cos(t0);
            float s0 = (float) Math.sin(t0);
            float c1 = (float) Math.cos(t1);
            float s1 = (float) Math.sin(t1);
            buildCylinder$v(a, k, c0, s0, 0.0f, c0, s0);
            buildCylinder$v(a, k, c1, s1, 0.0f, c1, s1);
            buildCylinder$v(a, k, c0, s0, 1.0f, c0, s0);
            buildCylinder$v(a, k, c1, s1, 0.0f, c1, s1);
            buildCylinder$v(a, k, c1, s1, 1.0f, c1, s1);
            buildCylinder$v(a, k, c0, s0, 1.0f, c0, s0);
        }
        return toBuf(a);
    }

    private static final void buildCylinder$v(float[] a, Ref.IntRef k, float x, float y, float z, float nx, float ny) {
        int i = k.element;
        k.element = i + 1;
        a[i] = x;
        int i2 = k.element;
        k.element = i2 + 1;
        a[i2] = y;
        int i3 = k.element;
        k.element = i3 + 1;
        a[i3] = z;
        int i4 = k.element;
        k.element = i4 + 1;
        a[i4] = nx;
        int i5 = k.element;
        k.element = i5 + 1;
        a[i5] = ny;
        int i6 = k.element;
        k.element = i6 + 1;
        a[i6] = 0.0f;
    }

    private final FloatBuffer buildSphere() {
        float[] a = new float[6 * 8 * 6 * 6];
        Ref.IntRef k = new Ref.IntRef();
        float[] p00 = new float[3];
        float[] p10 = new float[3];
        float[] p01 = new float[3];
        float[] p11 = new float[3];
        for (int i = 0; i < 6; i++) {
            for (int j = 0; j < 8; j++) {
                buildSphere$pt(6, 8, i, j, p00);
                buildSphere$pt(6, 8, i + 1, j, p10);
                buildSphere$pt(6, 8, i, j + 1, p01);
                buildSphere$pt(6, 8, i + 1, j + 1, p11);
                buildSphere$put(a, k, p00);
                buildSphere$put(a, k, p10);
                buildSphere$put(a, k, p01);
                buildSphere$put(a, k, p10);
                buildSphere$put(a, k, p11);
                buildSphere$put(a, k, p01);
            }
        }
        return toBuf(a);
    }

    private static final void buildSphere$pt(int lat, int lon, int i, int j, float[] out) {
        float th = (float) ((((double) i) * 3.141592653589793d) / ((double) lat));
        float ph = (float) ((((double) j) * 6.283185307179586d) / ((double) lon));
        out[0] = ((float) Math.sin(th)) * ((float) Math.cos(ph));
        out[1] = ((float) Math.sin(th)) * ((float) Math.sin(ph));
        out[2] = (float) Math.cos(th);
    }

    private static final void buildSphere$put(float[] a, Ref.IntRef k, float[] p) {
        int i = k.element;
        k.element = i + 1;
        a[i] = p[0];
        int i2 = k.element;
        k.element = i2 + 1;
        a[i2] = p[1];
        int i3 = k.element;
        k.element = i3 + 1;
        a[i3] = p[2];
        int i4 = k.element;
        k.element = i4 + 1;
        a[i4] = p[0];
        int i5 = k.element;
        k.element = i5 + 1;
        a[i5] = p[1];
        int i6 = k.element;
        k.element = i6 + 1;
        a[i6] = p[2];
    }

    private final void drawPanelQuad(int tex, float cx, float cy, float cz, float rx, float ry, float rz, float ux, float uy, float uz, float w, float h) {
        float nx = (ry * uz) - (rz * uy);
        float ny = (rz * ux) - (rx * uz);
        float nz = (rx * uy) - (ry * ux);
        basis(rx, ry, rz, ux, uy, uz, nx, ny, nz, cx, cy, cz, w, h);
        Matrix.multiplyMM(this.mvp, 0, this.vp, 0, this.model, 0);
        GLES20.glUniformMatrix4fv(this.uMvp, 1, false, this.mvp, 0);
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(3553, tex);
        GLES20.glUniform1i(this.uSampler, 0);
        GLES20.glEnableVertexAttribArray(this.uPos);
        GLES20.glVertexAttribPointer(this.uPos, 3, 5126, false, 12, (Buffer) this.quad);
        GLES20.glDrawArrays(5, 0, 4);
    }

    private final void drawOverlays() {
        float fx;
        float fy;
        float fz;
        float rx;
        float ry;
        GLES20.glUseProgram(this.uiProg);
        GLES20.glDisable(2929);
        GLES20.glDepthMask(false);
        float[] c = this.st.getOvC();
        float[] r = this.st.getOvR();
        float[] u = this.st.getOvU();
        if (this.st.getRadialOn()) {
            drawPanelQuad(this.ui.getRadial().getTexId(), c[0], c[1], c[2], r[0], r[1], r[2], u[0], u[1], u[2], 1.0f, 1.0f);
        }
        if (this.st.getRectOn()) {
            drawPanelQuad((this.st.getRectBright() ? this.ui.getBright() : this.ui.getRect()).getTexId(), c[0], c[1], c[2], r[0], r[1], r[2], u[0], u[1], u[2], this.st.getOvSize()[0], this.st.getOvSize()[1]);
        }
        if (this.st.getHoldProg() > 0.0f) {
            if (this.st.getRadialOn()) {
                drawPanelQuad(this.ui.getRing().getTexId(), c[0], c[1], c[2] + 0.0f, r[0], r[1], r[2], u[0], u[1], u[2], 0.22f, 0.22f);
            } else {
                float[] g = this.st.getGaze();
                float fx2 = g[0];
                float fy2 = g[1];
                float fz2 = g[2];
                float fl = (float) Math.sqrt((fx2 * fx2) + (fy2 * fy2) + (fz2 * fz2));
                if (fl > 0.001f) {
                    fx = fx2 / fl;
                    fy = fy2 / fl;
                    fz = fz2 / fl;
                } else {
                    fx = 0.0f;
                    fy = 1.0f;
                    fz = 0.0f;
                }
                float fx3 = fx;
                float fy3 = fy;
                float fz3 = fz;
                float ry2 = -fx3;
                float rl = (float) Math.sqrt((fy3 * fy3) + (ry2 * ry2));
                if (rl < 0.2f) {
                    rx = 1.0f;
                    ry = 0.0f;
                } else {
                    rx = fy3 / rl;
                    ry = ry2 / rl;
                }
                float rx2 = rx;
                float ry3 = ry;
                float ux = ry3 * fz3;
                float uy = (-rx2) * fz3;
                float uz = (rx2 * fy3) - (ry3 * fx3);
                drawPanelQuad(this.ui.getRing().getTexId(), (fx3 * 1.3f) + this.st.getHeadX(), (fy3 * 1.3f) + this.st.getHeadY(), this.st.getHeadZ() + (1.3f * fz3), rx2, ry3, 0.0f, ux, uy, uz, 0.22f, 0.22f);
            }
        }
        GLES20.glDepthMask(true);
        GLES20.glEnable(2929);
    }

    private final void drawMesh(FloatBuffer buf, int count) {
        GLES20.glUniformMatrix4fv(this.hModel, 1, false, this.model, 0);
        buf.position(0);
        GLES20.glVertexAttribPointer(this.hPos, 3, 5126, false, 24, (Buffer) buf);
        buf.position(3);
        GLES20.glVertexAttribPointer(this.hNrm, 3, 5126, false, 24, (Buffer) buf);
        GLES20.glDrawArrays(4, 0, count);
        buf.position(0);
    }

    private final void drawSphere(float x, float y, float z, float r) {
        GLES20.glUniform1f(this.hTaper, 1.0f);
        basis(r, 0.0f, 0.0f, 0.0f, r, 0.0f, 0.0f, 0.0f, r, x, y, z, 1.0f, 1.0f);
        drawMesh(this.sphBuf, this.sphVerts);
    }

    private final void drawBone(float ax, float ay, float az, float bx, float by, float bz, float r0, float r1) {
        float xx;
        float xy;
        float dx = bx - ax;
        float dy = by - ay;
        float dz = bz - az;
        float len = (float) Math.sqrt((dx * dx) + (dy * dy) + (dz * dz));
        if (len < 1.0E-4f) {
            return;
        }
        float zx = dx / len;
        float zy = dy / len;
        float zz = dz / len;
        float xx2 = -zy;
        float xl = (float) Math.sqrt((xx2 * xx2) + (zx * zx));
        if (xl < 0.001f) {
            xx = 1.0f;
            xy = 0.0f;
        } else {
            xx = xx2 / xl;
            xy = zx / xl;
        }
        float yx = (zy * 0.0f) - (zz * xy);
        float yy = (zz * xx) - (zx * 0.0f);
        float yz = (zx * xy) - (zy * xx);
        this.model[0] = xx * r0;
        this.model[1] = xy * r0;
        this.model[2] = 0.0f * r0;
        this.model[3] = 0.0f;
        this.model[4] = yx * r0;
        this.model[5] = yy * r0;
        this.model[6] = yz * r0;
        this.model[7] = 0.0f;
        this.model[8] = zx * len;
        this.model[9] = zy * len;
        this.model[10] = zz * len;
        this.model[11] = 0.0f;
        this.model[12] = ax;
        this.model[13] = ay;
        this.model[14] = az;
        this.model[15] = 1.0f;
        GLES20.glUniform1f(this.hTaper, r1 / r0);
        drawMesh(this.cylBuf, 48);
        GLES20.glUniform1f(this.hTaper, 1.0f);
    }

    private final void drawHandBody(int h, float infl, boolean flat) {
        float f;
        float f2;
        float[] p = this.handCopy[h];
        boolean culled = GLES20.glIsEnabled(2884);
        if (culled) {
            GLES20.glDisable(2884);
        }
        float f3 = 0.0f;
        int i = 0;
        int i2 = 2;
        if (infl > 0.0f) {
            this.palmC[0] = ((((p[0] + p[15]) + p[27]) + p[39]) + p[51]) / 5.0f;
            this.palmC[1] = ((((p[1] + p[16]) + p[28]) + p[40]) + p[52]) / 5.0f;
            this.palmC[2] = ((((p[2] + p[17]) + p[29]) + p[41]) + p[53]) / 5.0f;
        }
        float grow = infl > 0.0f ? 1.12f : 1.0f;
        this.palmBuf.position(0);
        int layer = 0;
        while (layer < i2) {
            float sgn = layer == 0 ? 1.0f : -1.0f;
            int q = 0;
            while (q < this.palmIdx.length) {
                int i3 = 3;
                int ia = this.palmIdx[q] * 3;
                int ib = this.palmIdx[q + 1] * 3;
                int ic = this.palmIdx[q + 2] * 3;
                float ux = p[ib] - p[ia];
                float uy = p[ib + 1] - p[ia + 1];
                float uz = p[ib + 2] - p[ia + 2];
                float vx = p[ic] - p[ia];
                float vy = p[ic + 1] - p[ia + 1];
                float vz = p[ic + 2] - p[ia + 2];
                float nx = (uy * vz) - (uz * vy);
                float ny = (uz * vx) - (ux * vz);
                float nz = (ux * vy) - (uy * vx);
                int layer2 = layer;
                float nl = RangesKt.coerceAtLeast((float) Math.sqrt((nx * nx) + (ny * ny) + (nz * nz)), 1.0E-6f);
                float nx2 = nx / nl;
                float ny2 = ny / nl;
                float nz2 = nz / nl;
                float off = (infl > f3 ? 0.0052f : 0.0075f) * sgn;
                int[] iArr = {ia, ib, ic};
                int i4 = i;
                while (i4 < i3) {
                    int i5 = iArr[i4];
                    float vx3 = infl > f3 ? this.palmC[i] + ((p[i5] - this.palmC[i]) * grow) : p[i5];
                    float vy3 = infl > f3 ? this.palmC[1] + ((p[i5 + 1] - this.palmC[1]) * grow) : p[i5 + 1];
                    float vz3 = infl > f3 ? this.palmC[2] + ((p[i5 + 2] - this.palmC[2]) * grow) : p[i5 + 2];
                    this.palmBuf.put(vx3 + (nx2 * off));
                    this.palmBuf.put((ny2 * off) + vy3);
                    this.palmBuf.put((nz2 * off) + vz3);
                    this.palmBuf.put(nx2 * sgn);
                    this.palmBuf.put(ny2 * sgn);
                    this.palmBuf.put(nz2 * sgn);
                    i4++;
                    nl = nl;
                    i = 0;
                    i3 = 3;
                    f3 = 0.0f;
                }
                q += 3;
                layer = layer2;
                i = 0;
                f3 = 0.0f;
            }
            layer++;
            i2 = 2;
            i = 0;
            f3 = 0.0f;
        }
        boolean z = false;
        this.palmBuf.position(0);
        Matrix.setIdentityM(this.model, 0);
        drawMesh(this.palmBuf, 24);
        if (culled) {
            GLES20.glEnable(2884);
        }
        int b = 0;
        while (b < this.bones.length) {
            int a0 = this.bones[b];
            int b0 = this.bones[b + 1];
            drawBone(p[a0 * 3], p[(a0 * 3) + 1], p[(a0 * 3) + 2], p[b0 * 3], p[(b0 * 3) + 1], p[(b0 * 3) + 2], this.jointR[a0] + infl, this.jointR[b0] + infl);
            b += 2;
            culled = culled;
            z = false;
        }
        for (int b2 = 0; b2 < this.palmBones.length; b2 += 2) {
            int a1 = this.palmBones[b2];
            int b1 = this.palmBones[b2 + 1];
            drawBone(p[a1 * 3], p[(a1 * 3) + 1], p[(a1 * 3) + 2], p[b1 * 3], p[(b1 * 3) + 1], p[(b1 * 3) + 2], infl + 0.0115f, infl + 0.0115f);
        }
        for (int i6 = 1; i6 < 21; i6++) {
            if (flat || !this.handPin[h] || (i6 != 4 && i6 != 8)) {
                if (flat || (i6 != 12 && i6 != 16 && i6 != 20)) {
                    float f4 = p[i6 * 3];
                    float f5 = p[(i6 * 3) + 1];
                    float f6 = p[(i6 * 3) + 2];
                    if (infl <= 0.0f || (i6 != 4 && i6 != 8 && i6 != 12 && i6 != 16 && i6 != 20)) {
                        f = this.jointR[i6];
                        f2 = 1.06f;
                    } else {
                        f = this.jointR[i6];
                        f2 = 0.9f;
                    }
                    drawSphere(f4, f5, f6, (f * f2) + infl);
                }
            }
        }
        if (flat && this.FOREARM) {
            float ux2 = ((((p[15] + p[27]) + p[39]) + p[51]) / 4.0f) - p[0];
            float uy2 = ((((p[16] + p[28]) + p[40]) + p[52]) / 4.0f) - p[1];
            float uz2 = ((((p[17] + p[29]) + p[41]) + p[53]) / 4.0f) - p[2];
            float ul = RangesKt.coerceAtLeast((float) Math.sqrt((ux2 * ux2) + (uy2 * uy2) + (uz2 * uz2)), 1.0E-5f);
            float ex = p[0] - ((ux2 / ul) * 0.32f);
            float ey = p[1] - ((uy2 / ul) * 0.32f);
            float ez = p[2] - (0.32f * (uz2 / ul));
            drawBone(p[0], p[1], p[2], ex, ey, ez, infl + 0.031f, infl + 0.041f);
            drawSphere(ex, ey, ez, infl + 0.041f);
        }
        if (!flat && this.handPin[h]) {
            GLES20.glUniform4fv(this.hColor, 1, this.cPinch, 0);
            drawSphere(p[12], p[13], p[14], this.jointR[4] * 1.25f);
            drawSphere(p[24], p[25], p[26], this.jointR[8] * 1.25f);
        }
    }

    private final void drawOutline2D(float[] vpm) {
        // No modo câmera, o contorno segue a imagem ampliada ou reduzida para continuar sobre a mão real.
        boolean camAlign = this.st.getPassthrough() && this.bgReady;
        int i;
        float f;
        char c;
        float f2;
        int i2;
        boolean z = false;
        GLES20.glGetIntegerv(2978, this.olVpBuf, 0);
        int i3 = 2;
        float f3 = this.olVpBuf[2];
        char c2 = 3;
        float f4 = this.olVpBuf[3];
        if (f3 > 0.0f && f4 > 0.0f) {
            float f5 = this.proj[5] * 0.5f * f4;
            int i4 = 0;
            float f6 = 1.0E9f;
            float fMin = 1.0E9f;
            float f7 = -1.0E9f;
            float fMax = -1.0E9f;
            int i5 = 0;
            while (true) {
                char c3 = 4;
                if (i5 >= i3) {
                    break;
                }
                if (!this.handOk[i5]) {
                    i = i3;
                    f = f4;
                    c = c2;
                    f2 = f5;
                } else {
                    float[] fArr = this.handCopy[i5];
                    int i6 = 0;
                    while (i6 < 21) {
                        float f8 = fArr[i6 * 3];
                        float f9 = fArr[(i6 * 3) + 1];
                        float f10 = fArr[(i6 * 3) + 2];
                        float f11 = (vpm[z ? 1 : 0] * f8) + (vpm[c3] * f9) + (vpm[8] * f10) + vpm[12];
                        float f12 = (vpm[1] * f8) + (vpm[5] * f9) + (vpm[9] * f10) + vpm[13];
                        float f13 = (vpm[3] * f8) + (vpm[7] * f9) + (vpm[11] * f10) + vpm[15];
                        if (f13 < 0.05f) {
                            this.olOk[i6] = z;
                        } else {
                            this.olOk[i6] = true;
                            float nx = f11 / f13;
                            float ny = f12 / f13;
                            if (camAlign) {
                                nx = this.camOx + ((nx - this.camOx) * this.camK);
                                ny = this.camOy + ((ny - this.camOy) * this.camK);
                            }
                            this.olPx[i6 * 3] = nx * f3 * 0.5f;
                            this.olPx[(i6 * 3) + 1] = ny * f4 * 0.5f;
                            this.olPx[(i6 * 3) + 2] = f13;
                        }
                        i6++;
                        c3 = 4;
                    }
                    if (this.olOk[z ? 1 : 0]) {
                        if (this.olOk[9]) {
                            float f14 = this.olPx[27] - this.olPx[z ? 1 : 0];
                            float f15 = this.olPx[28] - this.olPx[1];
                            f = f4;
                            float fSqrt = ((float) Math.sqrt((f14 * f14) + (f15 * f15))) / 0.095f;
                            if (fSqrt < 20.0f) {
                                i = i3;
                                f2 = f5;
                                c = 3;
                            } else {
                                int i7 = 0;
                                while (i7 < this.olPairs.length && i4 < 48) {
                                    int i8 = this.olPairs[i7];
                                    int i9 = this.olPairs[i7 + 1];
                                    float f16 = f14;
                                    if (this.olOk[i8] && this.olOk[i9]) {
                                        float f17 = (this.olRadM[i7 / 2] + this.OUTLINE_MARGIN) * fSqrt;
                                        float f18 = this.olPx[i8 * 3];
                                        float f19 = this.olPx[(i8 * 3) + 1];
                                        float f20 = this.olPx[i9 * 3];
                                        float f21 = this.olPx[(i9 * 3) + 1];
                                        this.olSeg[i4 * 4] = f18;
                                        this.olSeg[(i4 * 4) + 1] = f19;
                                        i2 = 2;
                                        this.olSeg[(i4 * 4) + 2] = f20;
                                        this.olSeg[(i4 * 4) + 3] = f21;
                                        this.olRad[i4] = f17;
                                        float fMin2 = Math.min(f6, Math.min(f18, f20) - f17);
                                        float fMax2 = Math.max(f7, Math.max(f18, f20) + f17);
                                        fMin = Math.min(fMin, Math.min(f19, f21) - f17);
                                        i4++;
                                        fMax = Math.max(fMax, Math.max(f19, f21) + f17);
                                        f7 = fMax2;
                                        f6 = fMin2;
                                    } else {
                                        i2 = 2;
                                    }
                                    i7 += 2;
                                    i3 = i2;
                                    f14 = f16;
                                    f5 = f5;
                                    fSqrt = fSqrt;
                                    f15 = f15;
                                    fArr = fArr;
                                }
                                i = i3;
                                f2 = f5;
                                c = 3;
                            }
                        } else {
                            i = i3;
                            f = f4;
                            f2 = f5;
                            c = 3;
                        }
                    } else {
                        i = i3;
                        f = f4;
                        f2 = f5;
                        c = 3;
                    }
                }
                i5++;
                c2 = c;
                f4 = f;
                i3 = i;
                f5 = f2;
                z = false;
            }
            float f22 = f4;
            if (i4 == 0) {
                return;
            }
            float fCoerceIn = RangesKt.coerceIn((f6 - 18.0f) / (f3 * 0.5f), -1.0f, 1.0f);
            float fCoerceIn2 = RangesKt.coerceIn((f7 + 18.0f) / (f3 * 0.5f), -1.0f, 1.0f);
            float fCoerceIn3 = RangesKt.coerceIn((fMin - 18.0f) / (f22 * 0.5f), -1.0f, 1.0f);
            float fCoerceIn4 = RangesKt.coerceIn((fMax + 18.0f) / (0.5f * f22), -1.0f, 1.0f);
            if (fCoerceIn2 > fCoerceIn && fCoerceIn4 > fCoerceIn3) {
                GLES20.glDisable(2929);
                GLES20.glDepthMask(false);
                GLES20.glEnable(3042);
                GLES20.glBlendFunc(770, 771);
                GLES20.glUseProgram(this.olProg);
                GLES20.glUniform4f(this.olRect, fCoerceIn, fCoerceIn3, fCoerceIn2, fCoerceIn4);
                GLES20.glUniform2f(this.olView, f3, f22);
                GLES20.glUniform4fv(this.olSegU, i4, this.olSeg, 0);
                GLES20.glUniform1fv(this.olRadU, i4, this.olRad, 0);
                GLES20.glUniform1i(this.olNU, i4);
                GLES20.glUniform2f(this.olLineU, 1.6f, 7.0f);
                GLES20.glUniform3f(this.olColU, 0.97f, 0.99f, 1.0f);
                GLES20.glEnableVertexAttribArray(this.olPos);
                this.bgPosBuf.position(0);
                GLES20.glVertexAttribPointer(this.olPos, 2, 5126, false, 8, (Buffer) this.bgPosBuf);
                GLES20.glDrawArrays(5, 0, 4);
                GLES20.glDepthMask(true);
                GLES20.glEnable(2929);
            }
        }
    }

    private final void drawHands() {
        float[] vpUse;
        synchronized (this.st.getHandLock()) {
            for (int h = 0; h < 2; h++) {
                this.handOk[h] = this.st.getHandValid()[h];
                this.handPin[h] = this.st.getHandPinch()[h];
                this.handRat[h] = this.st.getHandRatio()[h];
                if (this.handOk[h]) {
                    System.arraycopy(this.st.getHandPts()[h], 0, this.handCopy[h], 0, 63);
                }
            }
            Unit unit = Unit.INSTANCE;
        }
        if (this.handOk[0] || this.handOk[1]) {
            GLES20.glUseProgram(this.handProg);
            if (this.st.getPassthrough() && this.bgReady) {
                Matrix.multiplyMM(this.vpMono, 0, this.proj, 0, this.view, 0);
                vpUse = this.vpMono;
            } else {
                vpUse = this.vp;
            }
            GLES20.glUniformMatrix4fv(this.hVP, 1, false, vpUse, 0);
            GLES20.glUniform3f(this.hEye, this.st.getHeadX(), this.st.getHeadY(), this.st.getHeadZ());
            GLES20.glUniform1f(this.hTaper, 1.0f);
            GLES20.glUniform1f(this.hFlat, 0.0f);
            GLES20.glEnableVertexAttribArray(this.hPos);
            GLES20.glEnableVertexAttribArray(this.hNrm);
            if (this.st.getPassthrough() || this.st.getHandOutline()) {
                drawOutline2D(vpUse);
                return;
            }
            int h2 = 0;
            while (h2 < 2) {
                if (this.handOk[h2]) {
                    GLES20.glUniform4fv(this.hColor, 1, h2 == 0 ? this.cHandL : this.cHandR, 0);
                    drawHandBody(h2, 0.0f, false);
                }
                h2++;
            }
        }
    }

    /** Altura do aviso na tela; NaN quando não há aviso. */
    private float noticeZ = Float.NaN;
    private final float[] noticeHit = new float[3];

    private final void drawSurf(SurfProg p, float s0, float z0, float w, float h, float depth) {
        GLES20.glUniformMatrix4fv(p.getUVP(), 1, false, this.vp, 0);
        GLES20.glUniform4f(p.getURect(), s0, z0, w, h);
        GLES20.glUniform3f(p.getUOrg(), this.st.getWx(), this.st.getDistance(), this.st.curveK());
        this.st.screenXf(this.xfA, this.xfB);
        for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 3; c++) {
                this.xfM[(c * 3) + r] = this.xfA[(r * 3) + c];
            }
        }
        int r2 = p.getUSA();
        GLES20.glUniformMatrix3fv(r2, 1, false, this.xfM, 0);
        GLES20.glUniform3f(p.getUSB(), this.xfB[0], this.xfB[1], this.xfB[2]);
        GLES20.glUniform1f(p.getUDepth(), depth);
        GLES20.glEnableVertexAttribArray(p.getAPos());
        GLES20.glVertexAttribPointer(p.getAPos(), 2, 5126, false, 8, (Buffer) this.strip);
        GLES20.glDrawArrays(5, 0, (this.segs + 1) * 2);
    }

    private final void drawSecondWindow() {
        SurfProg surfProg;
        if (this.st.getHidden2()) {
            return;
        }
        Geom g = this.st.getWin2();
        SurfProg surfProg2 = this.surfExt;
        if (surfProg2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("surfExt");
            surfProg2 = null;
        }
        GLES20.glUseProgram(surfProg2.getP());
        SurfProg surfProg3 = this.surfExt;
        if (surfProg3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("surfExt");
            surfProg3 = null;
        }
        GLES20.glUniformMatrix4fv(surfProg3.getUTex(), 1, false, getOtherMat(), 0);
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(36197, getOtherTexId());
        SurfProg surfProg4 = this.surfExt;
        if (surfProg4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("surfExt");
            surfProg4 = null;
        }
        GLES20.glUniform1i(surfProg4.getUTexture(), 0);
        SurfProg surfProg5 = this.surfExt;
        if (surfProg5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("surfExt");
            surfProg5 = null;
        }
        GLES20.glUniform4f(surfProg5.getURound(), g.getW(), g.getH(), g.getW() * 0.018f, this.st.getScreenAlpha());
        boolean blendWas = GLES20.glIsEnabled(3042);
        GLES20.glEnable(3042);
        GLES20.glBlendFunc(770, 771);
        SurfProg surfProg6 = this.surfExt;
        if (surfProg6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("surfExt");
            surfProg = null;
        } else {
            surfProg = surfProg6;
        }
        drawSurf(surfProg, g.getCx(), g.getCz(), g.getW(), g.getH(), 0.0f);
        if (!blendWas) {
            GLES20.glDisable(3042);
        }
    }

    private final void drawBrowserWindow() {
        if (this.st.getWin2On()) {
            drawSecondWindow();
        }
        Geom win = this.st.getWin();
        boolean hidden = this.st.getScreenHidden();
        if (!hidden) {
            GLES20.glUseProgram(this.surfExt.getP());
            if (this.st.getSbs() && this.curEye >= 0) {
                // 3D lado a lado: cada olho vê a sua metade do conteúdo.
                Matrix.setIdentityM(this.sbsTex, 0);
                this.sbsTex[0] = 0.5f;
                this.sbsTex[12] = this.curEye * 0.5f;
                Matrix.multiplyMM(this.tmpTexMat, 0, getLiveMat(), 0, this.sbsTex, 0);
                GLES20.glUniformMatrix4fv(this.surfExt.getUTex(), 1, false, this.tmpTexMat, 0);
            } else {
                GLES20.glUniformMatrix4fv(this.surfExt.getUTex(), 1, false, getLiveMat(), 0);
            }
            GLES20.glActiveTexture(33984);
            GLES20.glBindTexture(36197, getLiveTexId());
            GLES20.glUniform1i(this.surfExt.getUTexture(), 0);
            GLES20.glUniform4f(this.surfExt.getURound(), win.getW(), win.getH(), win.getW() * 0.018f, this.st.getScreenAlpha());
            boolean blendWas = GLES20.glIsEnabled(3042);
            GLES20.glEnable(3042);
            GLES20.glBlendFunc(770, 771);
            drawSurf(this.surfExt, win.getCx(), win.getCz(), win.getW(), win.getH(), 0.0f);
            if (!blendWas) {
                GLES20.glDisable(3042);
            }
        }
        GLES20.glUseProgram(this.surfColor.getP());
        float handle = this.st.handle();
        int[] hover = this.st.getHoverKind();
        boolean near = !hidden && (this.ui.getMenuOpen() || hover[0] == 1 || hover[1] == 1 || hover[0] == 5 || hover[1] == 5 || hover[0] == 4 || hover[1] == 4);
        boolean blendWas = GLES20.glIsEnabled(3042);
        GLES20.glEnable(3042);
        GLES20.glBlendFunc(770, 771);
        if (near) {
            // Canto de redimensionar: um "L" arredondado fora da quina inferior direita.
            boolean hot = hover[0] == 5 || hover[1] == 5;
            GLES20.glUniform4fv(this.surfColor.getUColor(), 1, hot ? this.cHandleHot : this.cHandle, 0);
            float thick = handle * (hot ? 0.2f : 0.15f);
            float len = handle * 0.8f;
            float gap = handle * 0.07f;
            float right = win.getCx() + (win.getW() / 2.0f);
            float bottom = win.getCz() - (win.getH() / 2.0f);
            GLES20.glUniform4f(this.surfColor.getURound(), thick, len, thick / 2.0f, 0.0f);
            drawSurf(this.surfColor, right + gap + (thick / 2.0f), ((bottom + (len / 2.0f)) - (thick / 2.0f)) - gap, thick, len, 0.006f);
            GLES20.glUniform4f(this.surfColor.getURound(), len, thick, thick / 2.0f, 0.0f);
            drawSurf(this.surfColor, ((right + gap) + thick) - (len / 2.0f), (bottom - gap) - (thick / 2.0f), len, thick, 0.006f);
        }
        if (!hidden) {
            Geom bar = this.st.getBar();
            boolean barHot = hover[0] == 4 || hover[1] == 4;
            GLES20.glUniform4fv(this.surfColor.getUColor(), 1, barHot ? this.cHandleHot : this.cHandle, 0);
            GLES20.glUniform4f(this.surfColor.getURound(), bar.getW(), bar.getH(), Math.min(bar.getW(), bar.getH()) / 2.0f, 0.0f);
            drawSurf(this.surfColor, bar.getCx(), bar.getCz(), bar.getW(), bar.getH(), 0.006f);
        }
        GLES20.glUniform4f(this.surfColor.getURound(), 0.0f, 0.0f, 0.0f, 0.0f);
        if (!blendWas) {
            GLES20.glDisable(3042);
        }
        GLES20.glUseProgram(this.surfUi.getP());
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(3553, this.ui.getToolbar().getTexId());
        GLES20.glUniform1i(this.surfUi.getUTexture(), 0);
        Geom tb = this.st.getTb();
        drawSurf(this.surfUi, tb.getCx(), tb.getCz(), tb.getW(), tb.getH(), 0.002f);
        if (SystemClock.uptimeMillis() < this.st.getNoticeUntilMs()) {
            GLES20.glActiveTexture(33984);
            GLES20.glBindTexture(3553, this.ui.getNotice().getTexId());
            float w = hidden ? Math.min(tb.getW(), 3.0f) : Math.min(win.getW() * 0.8f, 3.6f);
            float h = (200.0f * w) / 1400.0f;
            float x = hidden ? tb.getCx() : win.getCx();
            float z = hidden ? tb.getCz() + (tb.getH() / 2.0f) + (h / 2.0f) + 0.05f : ((win.getCz() + (win.getH() / 2.0f)) - (h / 2.0f)) - (win.getH() * 0.04f);
            if (!hidden) {
                // Parte do topo da tela, mas desce até onde a pessoa olha: preso no topo, some para quem olha a barra.
                float[] g = this.st.getGaze();
                float from = Float.isNaN(this.noticeZ) ? z : this.noticeZ;
                this.noticeZ = this.st.intersectSurface(this.st.getHeadX(), this.st.getHeadY(), this.st.getHeadZ(), g[0], g[1], g[2], this.noticeHit)
                        ? NoticeSpot.follow(from, this.noticeHit[1], 0.2f * this.st.getDistance(), win.getCz() - (win.getH() / 2.0f) + (h / 2.0f), z)
                        : from;
                z = this.noticeZ;
            }
            boolean noticeBlendWas = GLES20.glIsEnabled(3042);
            GLES20.glEnable(3042);
            GLES20.glBlendFunc(770, 771);
            drawSurf(this.surfUi, x, z, w, h, 0.008f);
            if (!noticeBlendWas) {
                GLES20.glDisable(3042);
            }
        } else {
            this.noticeZ = Float.NaN;
        }
        if (this.st.getHandsOn() && this.ui.getMenuOpen() && !hidden) {
            GLES20.glBindTexture(3553, this.ui.getStatus().getTexId());
            float w = Math.min(win.getW(), 3.2f);
            float h = (120.0f * w) / 1400.0f;
            drawSurf(this.surfUi, win.getCx(), win.getCz() + (win.getH() / 2.0f) + (h / 2.0f) + 0.05f, w, h, 0.002f);
        }
    }

    private final void drawLasers() {
        float[] fArr;
        float f;
        char ny;
        char c;
        GLES20.glUseProgram(this.roomProg);
        char c2 = 0;
        char c3 = 1;
        boolean handsVisible = this.st.getHandsOn() && (this.st.getHandValid()[0] || this.st.getHandValid()[1]);
        int i = 0;
        while (i < 2) {
            char c4 = i == 0 ? c3 : c2;
            boolean pressed = this.st.getPressed()[i];
            float ox = this.st.getLox()[i];
            float oy = this.st.getLoy()[i];
            float oz = this.st.getLoz()[i];
            float tx = this.st.getHitX()[i];
            float ty = this.st.getHitY()[i];
            float tz = this.st.getHitZ()[i];
            if (pressed) {
                fArr = this.cPressed;
            } else {
                fArr = c4 != 0 ? this.cLaserL : this.cLaserR;
            }
            float[] color = fArr;
            if (!this.st.getLaserHand()[i] && (!handsVisible || this.st.padAim[i])) {
                drawBeam(ox, oy, oz, tx, ty, tz, pressed ? 0.012f : 0.006f, color);
            }
            if (!this.st.getLaserHand()[i] && (!handsVisible || this.st.padAim[i])) {
                float dx = tx - ox;
                float dy = ty - oy;
                float dz = tz - oz;
                float l = (float) Math.sqrt((dx * dx) + (dy * dy) + (dz * dz));
                drawBeam(ox - ((dx / l) * 0.18f), oy - ((dy / l) * 0.18f), oz - ((dz / l) * 0.18f), ox, oy, oz, 0.03f, this.cWand);
            }
            if (this.st.getLaserHand()[i]) {
                f = pressed ? 0.05f : 0.03f;
            } else {
                f = pressed ? 0.07f : 0.045f;
            }
            float ds = f;
            if (this.st.getHoverKind()[i] == 3 || this.st.getHoverKind()[i] == 6) {
                char c5 = c3;
                char c6 = c2;
                float[] kr = this.st.getKbRot();
                c = c5;
                ny = 0;
                basis(kr[c6], kr[3], kr[6], kr[2], kr[5], kr[8], -kr[c5], -kr[4], -kr[7], tx + (kr[c5] * 0.01f), ty + (kr[4] * 0.01f), tz + (kr[7] * 0.01f), ds * 0.6f, ds * 0.6f);
                quadRoom(color, 8.0f, 1.0f, 1.0f);
            } else if (this.st.getHoverKind()[i] != 8) {
                i = i;
                if (this.st.getCtlFree()[i]) {
                    c = 1;
                    ny = 0;
                } else {
                    SurfProg surfProg = this.surfColor;
                    SurfProg surfProg2 = null;
                    if (surfProg == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("surfColor");
                        surfProg = null;
                    }
                    GLES20.glUseProgram(surfProg.getP());
                    SurfProg surfProg3 = this.surfColor;
                    if (surfProg3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("surfColor");
                        surfProg3 = null;
                    }
                    GLES20.glUniform4fv(surfProg3.getUColor(), 1, color, 0);
                    SurfProg surfProg4 = this.surfColor;
                    if (surfProg4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("surfColor");
                    } else {
                        surfProg2 = surfProg4;
                    }
                    drawSurf(surfProg2, this.st.getAx()[i], this.st.getAz()[i], ds, ds, 0.012f);
                    GLES20.glUseProgram(this.roomProg);
                    c = 1;
                    ny = 0;
                }
            } else {
                float[] rr = this.st.getOvR();
                float[] ru = this.st.getOvU();
                float nx = (rr[c3] * ru[2]) - (rr[2] * ru[c3]);
                float ny2 = (rr[2] * ru[c2]) - (rr[c2] * ru[2]);
                float nz = (rr[c2] * ru[c3]) - (rr[c3] * ru[c2]);
                GLES20.glDisable(2929);
                i = i;
                basis(rr[c2], rr[c3], rr[2], ru[c2], ru[c3], ru[2], nx, ny2, nz, tx + (nx * 0.01f), ty + (ny2 * 0.01f), tz + (0.01f * nz), ds * 0.6f, ds * 0.6f);
                quadRoom(color, 8.0f, 1.0f, 1.0f);
                GLES20.glEnable(2929);
                c = 1;
                ny = 0;
            }
            i++;
            c3 = c;
            c2 = ny;
        }
    }

    private final void drawBeam(float ox, float oy, float oz, float tx, float ty, float tz, float w, float[] color) {
        float ax;
        float ay;
        float dx = tx - ox;
        float dy = ty - oy;
        float dz = tz - oz;
        float len = (float) Math.sqrt((dx * dx) + (dy * dy) + (dz * dz));
        if (len < 1.0E-4f) {
            return;
        }
        float dx2 = dx / len;
        float dy2 = dy / len;
        float dz2 = dz / len;
        float ay2 = -dx2;
        float al = (float) Math.sqrt((dy2 * dy2) + (ay2 * ay2));
        if (al < 1.0E-4f) {
            ax = 1.0f;
            ay = 0.0f;
        } else {
            ax = dy2 / al;
            ay = ay2 / al;
        }
        float ax2 = ax;
        float ay3 = ay;
        float ax3 = -dz2;
        float bx = ax3 * ay3;
        float by = dz2 * ax2;
        float bz = (dx2 * ay3) - (dy2 * ax2);
        float f = 2;
        float mx = (ox + tx) / f;
        float my = (oy + ty) / f;
        float mz = (oz + tz) / f;
        basis(ax2, ay3, 0.0f, dx2, dy2, dz2, bx, by, bz, mx, my, mz, w, len);
        quadRoom(color, 8.0f, 1.0f, 1.0f);
        basis(bx, by, bz, dx2, dy2, dz2, ax2, ay3, 0.0f, mx, my, mz, w, len);
        quadRoom(color, 8.0f, 1.0f, 1.0f);
    }

    private final float[] shade(float[] c, float f) {
        this.tmpC[0] = c[0] * f;
        this.tmpC[1] = c[1] * f;
        this.tmpC[2] = c[2] * f;
        this.tmpC[3] = c[3];
        return this.tmpC;
    }

    static /* synthetic */ void box$default(VrRenderer vrRenderer, float f, float f2, float f3, float f4, float f5, float f6, float[] fArr, float f7, int i, Object obj) {
        vrRenderer.box(f, f2, f3, f4, f5, f6, fArr, (i & 128) != 0 ? 0.0f : f7);
    }

    private final void box(float cx, float cy, float cz, float sx, float sy, float sz, float[] c, float mode) {
        float f = 2;
        basis(1.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 1.0f, cx, cy, cz + (sz / f), sx, sy);
        quadRoom(shade(c, 1.0f), mode, sx, sy);
        basis(1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, -1.0f, 0.0f, cx, cy - (sy / f), cz, sx, sz);
        quadRoom(shade(c, 0.8f), mode, sx, sz);
        basis(1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 1.0f, 0.0f, cx, cy + (sy / f), cz, sx, sz);
        quadRoom(shade(c, 0.55f), mode, sx, sz);
        basis(0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 1.0f, 1.0f, 0.0f, 0.0f, cx - (sx / f), cy, cz, sy, sz);
        quadRoom(shade(c, 0.65f), mode, sy, sz);
        basis(0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 1.0f, -1.0f, 0.0f, 0.0f, cx + (sx / f), cy, cz, sy, sz);
        quadRoom(shade(c, 0.65f), mode, sy, sz);
    }

    private final void drawNight(int theme) {
        float[] fArr;
        GLES20.glUseProgram(this.roomProg);
        float v = theme == 2 ? 1.0f : 0.0f;
        switch (theme) {
            case 1:
                fArr = this.cSkyC;
                break;
            case 2:
                fArr = this.cSkyB;
                break;
            default:
                fArr = this.cSkyA;
                break;
        }
        float[] sky = fArr;
        float sz = 30.0f * 2.0f;
        GLES20.glDisable(2929);
        GLES20.glDepthMask(false);
        basis(1.0f, 0.0f, 0.0f, 0.0f, -1.0f, 0.0f, 0.0f, 0.0f, -1.0f, 0.0f, 0.0f, 30.0f, sz, sz);
        quadRoom(sky, 20.0f, 1.0f, 1.0f);
        basis(1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, -1.0f, 0.0f, 0.0f, 30.0f, 0.0f, sz, sz);
        quadRoom(sky, 20.0f, 1.0f, 1.0f);
        basis(-1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 1.0f, 0.0f, 0.0f, -30.0f, 0.0f, sz, sz);
        quadRoom(sky, 20.0f, 1.0f, 1.0f);
        basis(0.0f, -1.0f, 0.0f, 0.0f, 0.0f, 1.0f, -1.0f, 0.0f, 0.0f, 30.0f, 0.0f, 0.0f, sz, sz);
        quadRoom(sky, 20.0f, 1.0f, 1.0f);
        basis(0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 1.0f, 1.0f, 0.0f, 0.0f, -30.0f, 0.0f, 0.0f, sz, sz);
        quadRoom(sky, 20.0f, 1.0f, 1.0f);
        if (theme == 1) {
            float ml = (float) Math.sqrt(((-0.45f) * (-0.45f)) + (0.75f * 0.75f) + (0.5f * 0.5f));
            float fx = (-0.45f) / ml;
            float fy = 0.75f / ml;
            float fz = 0.5f / ml;
            float ry = -fx;
            float rl = (float) Math.sqrt((fy * fy) + (ry * ry));
            float rx = fy / rl;
            float ry2 = ry / rl;
            float ux = ry2 * fz;
            float uy = (-rx) * fz;
            float uz = (rx * fy) - (ry2 * fx);
            basis(rx, ry2, 0.0f, ux, uy, uz, -fx, -fy, -fz, fx * 25.0f, fy * 25.0f, fz * 25.0f, 17.0f, 17.0f);
            quadRoom(this.cMoon, 25.0f, 1.0f, 1.0f);
        }
        GLES20.glDepthMask(true);
        GLES20.glEnable(2929);
        if (theme == 1) {
            basis(1.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, this.floorZ, 80.0f, 80.0f);
            quadRoom(this.cGround, 24.0f, 80.0f, 80.0f);
            box$default(this, -1.6f, 1.4f, this.floorZ, 0.55f, 0.45f, 0.3f, this.cRock, 0.0f, 128, null);
            box$default(this, 1.9f, 2.2f, this.floorZ, 0.8f, 0.6f, 0.42f, this.cRock, 0.0f, 128, null);
            box$default(this, 0.6f, 3.6f, this.floorZ, 0.35f, 0.3f, 0.2f, this.cRock, 0.0f, 128, null);
            box$default(this, -2.8f, 3.1f, this.floorZ, 1.1f, 0.8f, 0.55f, this.cRock, 0.0f, 128, null);
            box$default(this, 3.2f, 0.9f, this.floorZ, 0.45f, 0.38f, 0.25f, this.cRock, 0.0f, 128, null);
            box$default(this, -0.9f, 5.5f, this.floorZ, 1.4f, 1.0f, 0.7f, this.cRock, 0.0f, 128, null);
            return;
        }
        float tMs = System.nanoTime() / 1000000;
        float flick = (((float) Math.sin(0.017f * tMs)) * 0.1f) + 0.9f + (((float) Math.sin((0.043f * tMs) + 1.3f)) * 0.05f);
        this.cGround[0] = v;
        this.cGround[3] = flick;
        basis(1.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, this.floorZ, 80.0f, 80.0f);
        quadRoom(this.cGround, 22.0f, 80.0f, 80.0f);
        basis(1.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.2f, this.floorZ + 0.006f, 2.6f, 2.2f);
        quadRoom(this.cWhite, 5.0f, 2.6f, 2.2f);
        box$default(this, this.fireX, this.fireY - 0.22f, this.floorZ, 0.12f, 0.62f, 0.12f, this.cLog, 0.0f, 128, null);
        box$default(this, this.fireX, 0.22f + this.fireY, this.floorZ, 0.12f, 0.62f, 0.12f, this.cLog, 0.0f, 128, null);
        box$default(this, this.fireX - 0.22f, this.fireY, 0.12f + this.floorZ, 0.62f, 0.12f, 0.12f, this.cLog, 0.0f, 128, null);
        box(this.fireX, this.fireY, this.floorZ, 0.34f, 0.34f, 0.1f, this.cEmber, 8.0f);
        float fh = ((0.3f * flick) + 0.8f) * 0.95f;
        this.cFlame[3] = RangesKt.coerceAtMost((0.25f * flick) + 0.85f, 1.0f);
        basis(1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, -1.0f, 0.0f, this.fireX, this.fireY, this.floorZ + (fh / 2.0f), 0.62f, fh);
        quadRoom(this.cFlame, 23.0f, 1.0f, 1.0f);
        basis(0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 1.0f, -1.0f, 0.0f, 0.0f, this.fireX, this.fireY, this.floorZ + (fh / 2.0f), 0.62f, fh);
        quadRoom(this.cFlame, 23.0f, 1.0f, 1.0f);
    }

    private final void drawRoom() {
        GLES20.glUseProgram(this.roomProg);
        float midZ = (this.floorZ + this.ceilZ) / 2;
        float hZ = this.ceilZ - this.floorZ;
        basis(1.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, this.floorZ, 10.0f, 10.0f);
        quadRoom(this.cWood, 1.0f, 10.0f, 10.0f);
        basis(1.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.3f, this.floorZ + 0.006f, 5.4f, 4.2f);
        quadRoom(this.cWhite, 5.0f, 5.4f, 4.2f);
        basis(1.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, -1.0f, 0.0f, 0.0f, this.ceilZ, 10.0f, 10.0f);
        quadRoom(this.cDark, 3.0f, 10.0f, 10.0f);
        basis(1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, -1.0f, 0.0f, 0.0f, 5.0f, midZ, 10.0f, hZ);
        quadRoom(this.cWall, 2.0f, 10.0f, hZ);
        basis(1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 1.0f, 0.0f, 0.0f, -5.0f, midZ, 10.0f, hZ);
        quadRoom(this.cWall, 2.0f, 10.0f, hZ);
        basis(0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 1.0f, -1.0f, 0.0f, 0.0f, 5.0f, 0.0f, midZ, 10.0f, hZ);
        quadRoom(this.cWall2, 2.0f, 10.0f, hZ);
        basis(0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 1.0f, 1.0f, 0.0f, 0.0f, -5.0f, 0.0f, midZ, 10.0f, hZ);
        quadRoom(this.cWall2, 2.0f, 10.0f, hZ);
        basis(1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, -1.0f, 0.0f, this.st.getWx(), 4.97f, this.st.getWz(), 9.5f, 5.0f);
        quadRoom(this.cGlow, 4.0f, 1.0f, 1.0f);
        basis(0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 1.0f, -1.0f, 0.0f, 0.0f, 4.985f, 0.4f, 0.7f, 5.0f, 2.7f);
        quadRoom(this.cWindowFrame, 8.0f, 1.0f, 1.0f);
        basis(0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 1.0f, -1.0f, 0.0f, 0.0f, 4.97f, 0.4f, 0.7f, 4.8f, 2.5f);
        quadRoom(this.cWhite, 6.0f, 4.8f, 2.5f);
        basis(0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 1.0f, 1.0f, 0.0f, 0.0f, -4.97f, 0.2f, 0.4f, 7.0f, 3.6f);
        quadRoom(this.cWhite, 7.0f, 7.0f, 3.6f);
        box$default(this, 0.0f, 4.55f, this.floorZ, 5.2f, 0.7f, 0.75f, this.cConsole, 0.0f, 128, null);
        box$default(this, -3.4f, 4.5f, this.floorZ, 0.55f, 0.5f, 2.3f, this.cSpeaker, 0.0f, 128, null);
        box$default(this, 3.4f, 4.5f, this.floorZ, 0.55f, 0.5f, 2.3f, this.cSpeaker, 0.0f, 128, null);
        box$default(this, 0.0f, -3.7f, this.floorZ, 3.2f, 1.0f, 0.55f, this.cSofa, 0.0f, 128, null);
        box$default(this, 0.0f, -4.15f, this.floorZ + 0.55f, 3.2f, 0.25f, 0.75f, this.cSofa, 0.0f, 128, null);
        box$default(this, -1.55f, -3.7f, this.floorZ + 0.55f, 0.25f, 1.0f, 0.3f, this.cSofa, 0.0f, 128, null);
        box$default(this, 1.55f, -3.7f, this.floorZ + 0.55f, 0.25f, 1.0f, 0.3f, this.cSofa, 0.0f, 128, null);
        float[] fArr = {-4.3f, 4.3f};
        for (int i = 0; i < 2; i++) {
            float sx = fArr[i];
            box$default(this, sx, 3.6f, this.floorZ, 0.07f, 0.07f, 2.1f, this.cPole, 0.0f, 128, null);
            box(sx, 3.6f, this.floorZ + 2.1f, 0.38f, 0.38f, 0.38f, this.cLampHead, 8.0f);
        }
    }

    private final void quadRoom(float[] c, float mode, float sx, float sy) {
        GLES20.glUniformMatrix4fv(this.rVP, 1, false, this.vp, 0);
        GLES20.glUniformMatrix4fv(this.rModel, 1, false, this.model, 0);
        GLES20.glUniform4fv(this.rColor, 1, c, 0);
        GLES20.glUniform1f(this.rMode, mode);
        GLES20.glUniform2f(this.rScale, sx, sy);
        GLES20.glUniform4f(this.rLight, this.st.getWx(), this.st.getDistance() - 0.5f, this.st.getWz(), 1.7f);
        GLES20.glUniform1f(this.rLite, this.st.getLite() ? 1.0f : 0.0f);
        GLES20.glEnableVertexAttribArray(this.rPos);
        GLES20.glVertexAttribPointer(this.rPos, 3, 5126, false, 12, (Buffer) this.quad);
        GLES20.glDrawArrays(5, 0, 4);
    }

    private final void basis(float ux, float uy, float uz, float vx, float vy, float vz, float nx, float ny, float nz, float tx, float ty, float tz, float su, float sv) {
        this.model[0] = ux * su;
        this.model[1] = uy * su;
        this.model[2] = uz * su;
        this.model[3] = 0.0f;
        this.model[4] = vx * sv;
        this.model[5] = vy * sv;
        this.model[6] = vz * sv;
        this.model[7] = 0.0f;
        this.model[8] = nx;
        this.model[9] = ny;
        this.model[10] = nz;
        this.model[11] = 0.0f;
        this.model[12] = tx;
        this.model[13] = ty;
        this.model[14] = tz;
        this.model[15] = 1.0f;
    }

    private final int compile(int type, String src) {
        int s = GLES20.glCreateShader(type);
        GLES20.glShaderSource(s, src);
        GLES20.glCompileShader(s);
        int[] ok = new int[1];
        GLES20.glGetShaderiv(s, 35713, ok, 0);
        if (ok[0] == 0) {
            throw new RuntimeException("Shader: " + GLES20.glGetShaderInfoLog(s));
        }
        return s;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int program(String vs, String fs) {
        int p = GLES20.glCreateProgram();
        GLES20.glAttachShader(p, compile(35633, vs));
        GLES20.glAttachShader(p, compile(35632, fs));
        GLES20.glLinkProgram(p);
        return p;
    }
}
