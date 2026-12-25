package com.stormvr.app.vrroom;

import android.os.SystemClock;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: VrState.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0014\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\b\u0004\n\u0002\u0010\u0018\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0017\n\u0002\u0010\t\n\u0003\b°\u0001\n\u0002\u0010\u0015\n\u0002\b'\n\u0002\u0010\u0016\n\u0002\b>\n\u0002\u0018\u0002\n\u0003\b\u0097\u0001\n\u0002\u0010\u0002\n\u0002\b\f\u0018\u0000 ö\u00032\u00020\u0001:\u0002ö\u0003B\u0005¢\u0006\u0002\u0010\u0002J\u0019\u0010Ô\u0003\u001a\u00020\n2\u0007\u0010Õ\u0003\u001a\u00020#2\u0007\u0010Ö\u0003\u001a\u00020#J\u0010\u0010×\u0003\u001a\u00020#2\u0007\u0010Ø\u0003\u001a\u00020\u0004J\u0010\u0010Ù\u0003\u001a\u00020#2\u0007\u0010Ø\u0003\u001a\u00020\u0004J\u0012\u0010Ú\u0003\u001a\u00020#2\u0007\u0010Û\u0003\u001a\u00020#H\u0002J\u0007\u0010Ü\u0003\u001a\u00020#J\u0007\u0010Ý\u0003\u001a\u00020#JH\u0010Þ\u0003\u001a\u00020\n2\u0007\u0010ß\u0003\u001a\u00020#2\u0007\u0010à\u0003\u001a\u00020#2\u0007\u0010á\u0003\u001a\u00020#2\u0007\u0010â\u0003\u001a\u00020#2\u0007\u0010ã\u0003\u001a\u00020#2\u0007\u0010ä\u0003\u001a\u00020#2\u0007\u0010å\u0003\u001a\u00020\u0010H\u0002JF\u0010æ\u0003\u001a\u00020\n2\u0007\u0010ß\u0003\u001a\u00020#2\u0007\u0010à\u0003\u001a\u00020#2\u0007\u0010á\u0003\u001a\u00020#2\u0007\u0010â\u0003\u001a\u00020#2\u0007\u0010ã\u0003\u001a\u00020#2\u0007\u0010ä\u0003\u001a\u00020#2\u0007\u0010å\u0003\u001a\u00020\u0010J\u001b\u0010ç\u0003\u001a\u00020\u00102\u0007\u0010è\u0003\u001a\u00020\u00102\u0007\u0010é\u0003\u001a\u00020\u0010H\u0002J\u0011\u0010ê\u0003\u001a\u00030ë\u00032\u0007\u0010ì\u0003\u001a\u00020#J\n\u0010í\u0003\u001a\u00030ë\u0003H\u0002J\u0012\u0010ý\u0002\u001a\u00020\u00102\u0007\u0010è\u0003\u001a\u00020#H\u0002J\u0012\u0010\u0080\u0003\u001a\u00020\u00102\u0007\u0010è\u0003\u001a\u00020#H\u0002J\u0012\u0010î\u0003\u001a\u00020\u00102\u0007\u0010è\u0003\u001a\u00020#H\u0002J\u0011\u0010ï\u0003\u001a\u00030ë\u00032\u0007\u0010å\u0003\u001a\u00020\u0010J\u0007\u0010ð\u0003\u001a\u00020\nJ\u001a\u0010ñ\u0003\u001a\u00030ë\u00032\u0007\u0010è\u0003\u001a\u00020\u00102\u0007\u0010é\u0003\u001a\u00020\u0010J.\u0010ò\u0003\u001a\u00030ë\u00032\u0007\u0010Õ\u0003\u001a\u00020#2\u0007\u0010Ö\u0003\u001a\u00020#2\u0007\u0010ó\u0003\u001a\u00020#2\u0007\u0010å\u0003\u001a\u00020\u0010H\u0002J,\u0010ô\u0003\u001a\u00030ë\u00032\u0007\u0010Õ\u0003\u001a\u00020#2\u0007\u0010Ö\u0003\u001a\u00020#2\u0007\u0010ó\u0003\u001a\u00020#2\u0007\u0010å\u0003\u001a\u00020\u0010J\b\u0010õ\u0003\u001a\u00030ë\u0003R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0013\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u0019\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00100\u0016¢\u0006\n\n\u0002\u0010\u0019\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u001a\u001a\u00020\u001b¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\u001e\u001a\u00020\u001f¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u001a\u0010\"\u001a\u00020#X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\u001a\u0010(\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010\f\"\u0004\b*\u0010\u000eR\u0011\u0010+\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b,\u0010\u0012R\u001a\u0010-\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010\f\"\u0004\b/\u0010\u000eR\u001a\u00100\u001a\u00020#X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u0010%\"\u0004\b2\u0010'R\u0011\u00103\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b4\u0010\u0012R\u001a\u00105\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b6\u0010\f\"\u0004\b7\u0010\u000eR\u0011\u00108\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b9\u0010\u0012R\u001a\u0010:\u001a\u00020;X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R\u0011\u0010@\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\bA\u0010\u0012R\u001a\u0010B\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bC\u0010\u0006\"\u0004\bD\u0010\bR\u0011\u0010E\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\bF\u0010\u0012R\u0011\u0010G\u001a\u00020\u001b¢\u0006\b\n\u0000\u001a\u0004\bH\u0010\u001dR\u001a\u0010I\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bJ\u0010\u0006\"\u0004\bK\u0010\bR\u001a\u0010L\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bM\u0010\f\"\u0004\bN\u0010\u000eR\u001a\u0010O\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bP\u0010\f\"\u0004\bQ\u0010\u000eR\u001a\u0010R\u001a\u00020#X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bS\u0010%\"\u0004\bT\u0010'R\u001a\u0010U\u001a\u00020#X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bV\u0010%\"\u0004\bW\u0010'R\u001a\u0010X\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bY\u0010\f\"\u0004\bZ\u0010\u000eR\u001a\u0010[\u001a\u00020#X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\\\u0010%\"\u0004\b]\u0010'R\u001a\u0010^\u001a\u00020#X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b_\u0010%\"\u0004\b`\u0010'R\u001a\u0010a\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bb\u0010\f\"\u0004\bc\u0010\u000eR\u001a\u0010d\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\be\u0010\f\"\u0004\bf\u0010\u000eR\u001a\u0010g\u001a\u00020#X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bh\u0010%\"\u0004\bi\u0010'R\u001a\u0010j\u001a\u00020#X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bk\u0010%\"\u0004\bl\u0010'R\u001a\u0010m\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bn\u0010\f\"\u0004\bo\u0010\u000eR\u001a\u0010p\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bq\u0010\f\"\u0004\br\u0010\u000eR\u001a\u0010s\u001a\u00020#X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bt\u0010%\"\u0004\bu\u0010'R\u001a\u0010v\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bw\u0010\u0006\"\u0004\bx\u0010\bR\u001a\u0010y\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bz\u0010\u0006\"\u0004\b{\u0010\bR\u001a\u0010|\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b}\u0010\f\"\u0004\b~\u0010\u000eR\u001c\u0010\u007f\u001a\u00020\nX\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0080\u0001\u0010\f\"\u0005\b\u0081\u0001\u0010\u000eR\u001d\u0010\u0082\u0001\u001a\u00020\nX\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0083\u0001\u0010\f\"\u0005\b\u0084\u0001\u0010\u000eR\u0013\u0010\u0085\u0001\u001a\u00020\u0010¢\u0006\t\n\u0000\u001a\u0005\b\u0086\u0001\u0010\u0012R\u001d\u0010\u0087\u0001\u001a\u00020\nX\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0088\u0001\u0010\f\"\u0005\b\u0089\u0001\u0010\u000eR\u001d\u0010\u008a\u0001\u001a\u00020\u0004X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u008b\u0001\u0010\u0006\"\u0005\b\u008c\u0001\u0010\bR\u001d\u0010\u008d\u0001\u001a\u00020\u0004X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u008e\u0001\u0010\u0006\"\u0005\b\u008f\u0001\u0010\bR\u001d\u0010\u0090\u0001\u001a\u00020\nX\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0091\u0001\u0010\f\"\u0005\b\u0092\u0001\u0010\u000eR\u0013\u0010\u0093\u0001\u001a\u00020\u001b¢\u0006\t\n\u0000\u001a\u0005\b\u0094\u0001\u0010\u001dR\u001d\u0010\u0095\u0001\u001a\u00020\u0004X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0096\u0001\u0010\u0006\"\u0005\b\u0097\u0001\u0010\bR\u001d\u0010\u0098\u0001\u001a\u00020\nX\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0099\u0001\u0010\f\"\u0005\b\u009a\u0001\u0010\u000eR\u001d\u0010\u009b\u0001\u001a\u00020\nX\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u009c\u0001\u0010\f\"\u0005\b\u009d\u0001\u0010\u000eR\u0014\u0010\u009e\u0001\u001a\u00020\u0001¢\u0006\n\n\u0000\u001a\u0006\b\u009f\u0001\u0010 \u0001R\u001d\u0010¡\u0001\u001a\u00020\u0004X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b¢\u0001\u0010\u0006\"\u0005\b£\u0001\u0010\bR\u001d\u0010¤\u0001\u001a\u00020\u0004X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b¥\u0001\u0010\u0006\"\u0005\b¦\u0001\u0010\bR\u001d\u0010§\u0001\u001a\u00020\nX\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b¨\u0001\u0010\f\"\u0005\b©\u0001\u0010\u000eR\u0013\u0010ª\u0001\u001a\u00020\u001b¢\u0006\t\n\u0000\u001a\u0005\b«\u0001\u0010\u001dR\u0013\u0010¬\u0001\u001a\u00020\u001b¢\u0006\t\n\u0000\u001a\u0005\b\u00ad\u0001\u0010\u001dR\u001d\u0010®\u0001\u001a\u00020\u0004X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b¯\u0001\u0010\u0006\"\u0005\b°\u0001\u0010\bR\u001b\u0010±\u0001\u001a\b\u0012\u0004\u0012\u00020\u00100\u0016¢\u0006\u000b\n\u0002\u0010\u0019\u001a\u0005\b²\u0001\u0010\u0018R\u0013\u0010³\u0001\u001a\u00020\u0010¢\u0006\t\n\u0000\u001a\u0005\b´\u0001\u0010\u0012R\u001d\u0010µ\u0001\u001a\u00020#X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b¶\u0001\u0010%\"\u0005\b·\u0001\u0010'R\u001d\u0010¸\u0001\u001a\u00020\u0004X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b¹\u0001\u0010\u0006\"\u0005\bº\u0001\u0010\bR\u001d\u0010»\u0001\u001a\u00020\u0004X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b¼\u0001\u0010\u0006\"\u0005\b½\u0001\u0010\bR\u001d\u0010¾\u0001\u001a\u00020\u0004X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b¿\u0001\u0010\u0006\"\u0005\bÀ\u0001\u0010\bR\u0013\u0010Á\u0001\u001a\u00020\u001b¢\u0006\t\n\u0000\u001a\u0005\bÂ\u0001\u0010\u001dR\u001d\u0010Ã\u0001\u001a\u00020\nX\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bÄ\u0001\u0010\f\"\u0005\bÅ\u0001\u0010\u000eR\u001d\u0010Æ\u0001\u001a\u00020\u0004X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bÇ\u0001\u0010\u0006\"\u0005\bÈ\u0001\u0010\bR\u001d\u0010É\u0001\u001a\u00020\nX\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bÊ\u0001\u0010\f\"\u0005\bË\u0001\u0010\u000eR\u0013\u0010Ì\u0001\u001a\u00020\u0010¢\u0006\t\n\u0000\u001a\u0005\bÍ\u0001\u0010\u0012R\u0013\u0010Î\u0001\u001a\u00020\u0010¢\u0006\t\n\u0000\u001a\u0005\bÏ\u0001\u0010\u0012R\u001d\u0010Ð\u0001\u001a\u00020\u0004X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bÑ\u0001\u0010\u0006\"\u0005\bÒ\u0001\u0010\bR\u001d\u0010Ó\u0001\u001a\u00020;X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bÔ\u0001\u0010=\"\u0005\bÕ\u0001\u0010?R\u001d\u0010Ö\u0001\u001a\u00020#X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b×\u0001\u0010%\"\u0005\bØ\u0001\u0010'R\u001d\u0010Ù\u0001\u001a\u00020#X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bÚ\u0001\u0010%\"\u0005\bÛ\u0001\u0010'R\u001d\u0010Ü\u0001\u001a\u00020#X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bÝ\u0001\u0010%\"\u0005\bÞ\u0001\u0010'R\u001d\u0010ß\u0001\u001a\u00020\nX\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bà\u0001\u0010\f\"\u0005\bá\u0001\u0010\u000eR\u0013\u0010â\u0001\u001a\u00020\u0010¢\u0006\t\n\u0000\u001a\u0005\bã\u0001\u0010\u0012R\u0013\u0010ä\u0001\u001a\u00020\u0010¢\u0006\t\n\u0000\u001a\u0005\bå\u0001\u0010\u0012R\u0013\u0010æ\u0001\u001a\u00020\u0010¢\u0006\t\n\u0000\u001a\u0005\bç\u0001\u0010\u0012R\u001d\u0010è\u0001\u001a\u00020#X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bé\u0001\u0010%\"\u0005\bê\u0001\u0010'R\u0015\u0010ë\u0001\u001a\u00030ì\u0001¢\u0006\n\n\u0000\u001a\u0006\bí\u0001\u0010î\u0001R\u0015\u0010ï\u0001\u001a\u00030ì\u0001¢\u0006\n\n\u0000\u001a\u0006\bð\u0001\u0010î\u0001R\u001d\u0010ñ\u0001\u001a\u00020\nX\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bò\u0001\u0010\f\"\u0005\bó\u0001\u0010\u000eR\u001d\u0010ô\u0001\u001a\u00020#X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bõ\u0001\u0010%\"\u0005\bö\u0001\u0010'R\u001d\u0010÷\u0001\u001a\u00020#X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bø\u0001\u0010%\"\u0005\bù\u0001\u0010'R\u001d\u0010ú\u0001\u001a\u00020#X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bû\u0001\u0010%\"\u0005\bü\u0001\u0010'R\u0013\u0010ý\u0001\u001a\u00020\u001f¢\u0006\t\n\u0000\u001a\u0005\bþ\u0001\u0010!R\u001d\u0010ÿ\u0001\u001a\u00020#X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0080\u0002\u0010%\"\u0005\b\u0081\u0002\u0010'R\u001d\u0010\u0082\u0002\u001a\u00020#X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0083\u0002\u0010%\"\u0005\b\u0084\u0002\u0010'R\u0013\u0010\u0085\u0002\u001a\u00020\u0010¢\u0006\t\n\u0000\u001a\u0005\b\u0086\u0002\u0010\u0012R\u001d\u0010\u0087\u0002\u001a\u00020#X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0088\u0002\u0010%\"\u0005\b\u0089\u0002\u0010'R\u000f\u0010\u008a\u0002\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010\u008b\u0002\u001a\u00020\nX\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u008c\u0002\u0010\f\"\u0005\b\u008d\u0002\u0010\u000eR\u001d\u0010\u008e\u0002\u001a\u00020#X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u008f\u0002\u0010%\"\u0005\b\u0090\u0002\u0010'R\u0013\u0010\u0091\u0002\u001a\u00020\u001b¢\u0006\t\n\u0000\u001a\u0005\b\u0092\u0002\u0010\u001dR\u0015\u0010\u0093\u0002\u001a\u00030\u0094\u0002¢\u0006\n\n\u0000\u001a\u0006\b\u0095\u0002\u0010\u0096\u0002R\u001d\u0010\u0097\u0002\u001a\u00020\nX\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0098\u0002\u0010\f\"\u0005\b\u0099\u0002\u0010\u000eR\u001d\u0010\u009a\u0002\u001a\u00020\u0004X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u009b\u0002\u0010\u0006\"\u0005\b\u009c\u0002\u0010\bR\u0013\u0010\u009d\u0002\u001a\u00020\u0010¢\u0006\t\n\u0000\u001a\u0005\b\u009e\u0002\u0010\u0012R\u0013\u0010\u009f\u0002\u001a\u00020\u0010¢\u0006\t\n\u0000\u001a\u0005\b \u0002\u0010\u0012R\u0013\u0010¡\u0002\u001a\u00020\u0010¢\u0006\t\n\u0000\u001a\u0005\b¢\u0002\u0010\u0012R\u001d\u0010£\u0002\u001a\u00020#X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b¤\u0002\u0010%\"\u0005\b¥\u0002\u0010'R\u001d\u0010¦\u0002\u001a\u00020#X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b§\u0002\u0010%\"\u0005\b¨\u0002\u0010'R\u001d\u0010©\u0002\u001a\u00020;X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bª\u0002\u0010=\"\u0005\b«\u0002\u0010?R\u001d\u0010¬\u0002\u001a\u00020#X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u00ad\u0002\u0010%\"\u0005\b®\u0002\u0010'R\u001d\u0010¯\u0002\u001a\u00020#X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b°\u0002\u0010%\"\u0005\b±\u0002\u0010'R\u001d\u0010²\u0002\u001a\u00020\nX\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b³\u0002\u0010\f\"\u0005\b´\u0002\u0010\u000eR\u0013\u0010µ\u0002\u001a\u00020\u0010¢\u0006\t\n\u0000\u001a\u0005\b¶\u0002\u0010\u0012R\u0013\u0010·\u0002\u001a\u00020\u0010¢\u0006\t\n\u0000\u001a\u0005\b¸\u0002\u0010\u0012R\u0013\u0010¹\u0002\u001a\u00020\u0010¢\u0006\t\n\u0000\u001a\u0005\bº\u0002\u0010\u0012R\u0013\u0010»\u0002\u001a\u00020\u0010¢\u0006\t\n\u0000\u001a\u0005\b¼\u0002\u0010\u0012R\u001d\u0010½\u0002\u001a\u00020\nX\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b¾\u0002\u0010\f\"\u0005\b¿\u0002\u0010\u000eR\u001d\u0010À\u0002\u001a\u00020\nX\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bÁ\u0002\u0010\f\"\u0005\bÂ\u0002\u0010\u000eR\u001d\u0010Ã\u0002\u001a\u00020\nX\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bÄ\u0002\u0010\f\"\u0005\bÅ\u0002\u0010\u000eR\u001d\u0010Æ\u0002\u001a\u00020\nX\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bÇ\u0002\u0010\f\"\u0005\bÈ\u0002\u0010\u000eR\u001d\u0010É\u0002\u001a\u00020\nX\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bÊ\u0002\u0010\f\"\u0005\bË\u0002\u0010\u000eR\u001d\u0010Ì\u0002\u001a\u00020#X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bÍ\u0002\u0010%\"\u0005\bÎ\u0002\u0010'R\u001d\u0010Ï\u0002\u001a\u00020;X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bÐ\u0002\u0010=\"\u0005\bÑ\u0002\u0010?R\u0015\u0010Ò\u0002\u001a\u00030Ó\u0002¢\u0006\n\n\u0000\u001a\u0006\bÔ\u0002\u0010 \u0001R\u001d\u0010Õ\u0002\u001a\u00020#X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bÖ\u0002\u0010%\"\u0005\b×\u0002\u0010'R\u0013\u0010Ø\u0002\u001a\u00020\u001b¢\u0006\t\n\u0000\u001a\u0005\bÙ\u0002\u0010\u001dR\u001d\u0010Ú\u0002\u001a\u00020#X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bÛ\u0002\u0010%\"\u0005\bÜ\u0002\u0010'R\u001d\u0010Ý\u0002\u001a\u00020\nX\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bÞ\u0002\u0010\f\"\u0005\bß\u0002\u0010\u000eR\u001d\u0010à\u0002\u001a\u00020\nX\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bá\u0002\u0010\f\"\u0005\bâ\u0002\u0010\u000eR\u001d\u0010ã\u0002\u001a\u00020\nX\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bä\u0002\u0010\f\"\u0005\bå\u0002\u0010\u000eR\u001d\u0010æ\u0002\u001a\u00020\nX\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bç\u0002\u0010\f\"\u0005\bè\u0002\u0010\u000eR\u001d\u0010é\u0002\u001a\u00020\nX\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bê\u0002\u0010\f\"\u0005\bë\u0002\u0010\u000eR\u0013\u0010ì\u0002\u001a\u00020\u0010¢\u0006\t\n\u0000\u001a\u0005\bí\u0002\u0010\u0012R\u001d\u0010î\u0002\u001a\u00020\u0004X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bï\u0002\u0010\u0006\"\u0005\bð\u0002\u0010\bR\u001d\u0010ñ\u0002\u001a\u00020\u0004X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bò\u0002\u0010\u0006\"\u0005\bó\u0002\u0010\bR\u001d\u0010ô\u0002\u001a\u00020\u0004X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bõ\u0002\u0010\u0006\"\u0005\bö\u0002\u0010\bR\u0013\u0010÷\u0002\u001a\u00020\u0010¢\u0006\t\n\u0000\u001a\u0005\bø\u0002\u0010\u0012R\u0013\u0010ù\u0002\u001a\u00020\u0010¢\u0006\t\n\u0000\u001a\u0005\bú\u0002\u0010\u0012R\u0013\u0010û\u0002\u001a\u00020\u0010¢\u0006\t\n\u0000\u001a\u0005\bü\u0002\u0010\u0012R\u001d\u0010ý\u0002\u001a\u00020#X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bþ\u0002\u0010%\"\u0005\bÿ\u0002\u0010'R\u001d\u0010\u0080\u0003\u001a\u00020#X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0081\u0003\u0010%\"\u0005\b\u0082\u0003\u0010'R\u001d\u0010\u0083\u0003\u001a\u00020\nX\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0084\u0003\u0010\f\"\u0005\b\u0085\u0003\u0010\u000eR\u001d\u0010\u0086\u0003\u001a\u00020#X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0087\u0003\u0010%\"\u0005\b\u0088\u0003\u0010'R\u001d\u0010\u0089\u0003\u001a\u00020#X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u008a\u0003\u0010%\"\u0005\b\u008b\u0003\u0010'R\u001d\u0010\u008c\u0003\u001a\u00020#X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u008d\u0003\u0010%\"\u0005\b\u008e\u0003\u0010'R\u001d\u0010\u008f\u0003\u001a\u00020#X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0090\u0003\u0010%\"\u0005\b\u0091\u0003\u0010'R\u001d\u0010\u0092\u0003\u001a\u00020#X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0093\u0003\u0010%\"\u0005\b\u0094\u0003\u0010'R\u001d\u0010\u0095\u0003\u001a\u00020#X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0096\u0003\u0010%\"\u0005\b\u0097\u0003\u0010'R\u001d\u0010\u0098\u0003\u001a\u00020\nX\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0099\u0003\u0010\f\"\u0005\b\u009a\u0003\u0010\u000eR\u001d\u0010\u009b\u0003\u001a\u00020#X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u009c\u0003\u0010%\"\u0005\b\u009d\u0003\u0010'R\u001d\u0010\u009e\u0003\u001a\u00020#X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u009f\u0003\u0010%\"\u0005\b \u0003\u0010'R\u001d\u0010¡\u0003\u001a\u00020\nX\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b¢\u0003\u0010\f\"\u0005\b£\u0003\u0010\u000eR\u001d\u0010¤\u0003\u001a\u00020\nX\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b¥\u0003\u0010\f\"\u0005\b¦\u0003\u0010\u000eR\u001d\u0010§\u0003\u001a\u00020\nX\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b¨\u0003\u0010\f\"\u0005\b©\u0003\u0010\u000eR\u001d\u0010ª\u0003\u001a\u00020\nX\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b«\u0003\u0010\f\"\u0005\b¬\u0003\u0010\u000eR\u0013\u0010\u00ad\u0003\u001a\u00020\u001f¢\u0006\t\n\u0000\u001a\u0005\b®\u0003\u0010!R\u001d\u0010¯\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b°\u0003\u0010\u0006\"\u0005\b±\u0003\u0010\bR\u001d\u0010²\u0003\u001a\u00020\nX\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b³\u0003\u0010\f\"\u0005\b´\u0003\u0010\u000eR\u001d\u0010µ\u0003\u001a\u00020\nX\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b¶\u0003\u0010\f\"\u0005\b·\u0003\u0010\u000eR\u001d\u0010¸\u0003\u001a\u00020\nX\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b¹\u0003\u0010\f\"\u0005\bº\u0003\u0010\u000eR\u001d\u0010»\u0003\u001a\u00020#X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b¼\u0003\u0010%\"\u0005\b½\u0003\u0010'R\u001d\u0010¾\u0003\u001a\u00020#X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b¿\u0003\u0010%\"\u0005\bÀ\u0003\u0010'R\u0013\u0010Á\u0003\u001a\u00020\u001f¢\u0006\t\n\u0000\u001a\u0005\bÂ\u0003\u0010!R\u0013\u0010Ã\u0003\u001a\u00020\u001f¢\u0006\t\n\u0000\u001a\u0005\bÄ\u0003\u0010!R\u001d\u0010Å\u0003\u001a\u00020\nX\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bÆ\u0003\u0010\f\"\u0005\bÇ\u0003\u0010\u000eR\u001d\u0010È\u0003\u001a\u00020#X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bÉ\u0003\u0010%\"\u0005\bÊ\u0003\u0010'R\u001d\u0010Ë\u0003\u001a\u00020#X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bÌ\u0003\u0010%\"\u0005\bÍ\u0003\u0010'R\u001d\u0010Î\u0003\u001a\u00020#X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bÏ\u0003\u0010%\"\u0005\bÐ\u0003\u0010'R\u001d\u0010Ñ\u0003\u001a\u00020#X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bÒ\u0003\u0010%\"\u0005\bÓ\u0003\u0010'¨\u0006÷\u0003"}, d2 = {"Lcom/stormvr/app/vrroom/VrState;", "", "()V", "arState", "", "getArState", "()I", "setArState", "(I)V", "autoKb", "", "getAutoKb", "()Z", "setAutoKb", "(Z)V", "ax", "", "getAx", "()[F", "az", "getAz", "ball", "", "getBall", "()[[F", "[[F", "ballOn", "", "getBallOn", "()[Z", "bar", "Lcom/stormvr/app/vrroom/Geom;", "getBar", "()Lcom/stormvr/app/vrroom/Geom;", "bgBright", "", "getBgBright", "()F", "setBgBright", "(F)V", "camFill", "getCamFill", "setCamFill", "cbFovTan", "getCbFovTan", "cbHud", "getCbHud", "setCbHud", "cbIld", "getCbIld", "setCbIld", "cbK", "getCbK", "cbOn", "getCbOn", "setCbOn", "cbScr", "getCbScr", "cbSplashUntil", "", "getCbSplashUntil", "()J", "setCbSplashUntil", "(J)V", "cbTex", "getCbTex", "clickFreezeMs", "getClickFreezeMs", "setClickFreezeMs", "ctlDir", "getCtlDir", "ctlFree", "getCtlFree", "cursorSmooth", "getCursorSmooth", "setCursorSmooth", "curved", "getCurved", "setCurved", "devMenu", "getDevMenu", "setDevMenu", "distance", "getDistance", "setDistance", "dotsDepthRaw", "getDotsDepthRaw", "setDotsDepthRaw", "dotsLeft", "getDotsLeft", "setDotsLeft", "dotsScreenH", "getDotsScreenH", "setDotsScreenH", "dotsScreenW", "getDotsScreenW", "setDotsScreenW", "dotsSeen", "getDotsSeen", "setDotsSeen", "dwell", "getDwell", "setDwell", "extraDrop", "getExtraDrop", "setExtraDrop", "extraLean", "getExtraLean", "setExtraLean", "extrasActive", "getExtrasActive", "setExtrasActive", "extrasSend", "getExtrasSend", "setExtrasSend", "fovDeg", "getFovDeg", "setFovDeg", "fpsCapEff", "getFpsCapEff", "setFpsCapEff", "fpsLimit", "getFpsLimit", "setFpsLimit", "freezeHead", "getFreezeHead", "setFreezeHead", "fsFill", "getFsFill", "setFsFill", "fullscreen", "getFullscreen", "setFullscreen", "gaze", "getGaze", "gesturesOff", "getGesturesOff", "setGesturesOff", "glFps", "getGlFps", "setGlFps", "handAim", "getHandAim", "setHandAim", "handAutoRes", "getHandAutoRes", "setHandAutoRes", "handClosing", "getHandClosing", "handDetectConf", "getHandDetectConf", "setHandDetectConf", "handHalfRes", "getHandHalfRes", "setHandHalfRes", "handLasers", "getHandLasers", "setHandLasers", "handLock", "getHandLock", "()Ljava/lang/Object;", "handMaxFps", "getHandMaxFps", "setHandMaxFps", "handMode", "getHandMode", "setHandMode", "handOutline", "getHandOutline", "setHandOutline", "handPalm", "getHandPalm", "handPinch", "getHandPinch", "handPrior", "getHandPrior", "setHandPrior", "handPts", "getHandPts", "handRatio", "getHandRatio", "handScale", "getHandScale", "setHandScale", "handSource", "getHandSource", "setHandSource", "handStabilize", "getHandStabilize", "setHandStabilize", "handState", "getHandState", "setHandState", "handValid", "getHandValid", "handsOn", "getHandsOn", "setHandsOn", "headHz", "getHeadHz", "setHeadHz", "headPosOk", "getHeadPosOk", "setHeadPosOk", "headPosSv", "getHeadPosSv", "headQ", "getHeadQ", "headRecenterCount", "getHeadRecenterCount", "setHeadRecenterCount", "headStampUs", "getHeadStampUs", "setHeadStampUs", "headX", "getHeadX", "setHeadX", "headY", "getHeadY", "setHeadY", "headZ", "getHeadZ", "setHeadZ", "hidden2", "getHidden2", "setHidden2", "hitX", "getHitX", "hitY", "getHitY", "hitZ", "getHitZ", "holdProg", "getHoldProg", "setHoldProg", "hoverIdx", "", "getHoverIdx", "()[I", "hoverKind", "getHoverKind", "imuPos", "getImuPos", "setImuPos", "ipdMm", "getIpdMm", "setIpdMm", "k1", "getK1", "setK1", "k2", "getK2", "setK2", "kb", "getKb", "kbAz", "getKbAz", "setKbAz", "kbEl", "getKbEl", "setKbEl", "kbRot", "getKbRot", "kbScale", "getKbScale", "setKbScale", "kbTmp", "kbVisible", "getKbVisible", "setKbVisible", "l2", "getL2", "setL2", "laserHand", "getLaserHand", "lastMove", "", "getLastMove", "()[J", "lite", "getLite", "setLite", "liveTex", "getLiveTex", "setLiveTex", "lox", "getLox", "loy", "getLoy", "loz", "getLoz", "lx", "getLx", "setLx", "ly", "getLy", "setLy", "noticeUntilMs", "getNoticeUntilMs", "setNoticeUntilMs", "offS", "getOffS", "setOffS", "offZ", "getOffZ", "setOffZ", "outlineFlip", "getOutlineFlip", "setOutlineFlip", "ovC", "getOvC", "ovR", "getOvR", "ovSize", "getOvSize", "ovU", "getOvU", "padMode", "getPadMode", "setPadMode", "passthrough", "getPassthrough", "setPassthrough", "pcMode", "getPcMode", "setPcMode", "pcSendPinch", "getPcSendPinch", "setPcSendPinch", "pcSendPos", "getPcSendPos", "setPcSendPos", "pinchSmooth", "getPinchSmooth", "setPinchSmooth", "poseCount", "getPoseCount", "setPoseCount", "poseLock", "Ljava/lang/Object;", "getPoseLock", "predMs", "getPredMs", "setPredMs", "pressed", "getPressed", "r2", "getR2", "setR2", "radialOn", "getRadialOn", "setRadialOn", "recenter", "getRecenter", "setRecenter", "rectBelow", "getRectBelow", "setRectBelow", "rectBright", "getRectBright", "setRectBright", "rectOn", "getRectOn", "setRectOn", "rectUV", "getRectUV", "resScale", "getResScale", "setResScale", "roomTheme", "getRoomTheme", "setRoomTheme", "rotation", "getRotation", "setRotation", "rox", "getRox", "roy", "getRoy", "roz", "getRoz", "rx", "getRx", "setRx", "ry", "getRy", "setRy", "sbs", "getSbs", "setSbs", "scrAz", "getScrAz", "setScrAz", "scrEl", "getScrEl", "setScrEl", "scrPitch", "getScrPitch", "setScrPitch", "scrRoll", "getScrRoll", "setScrRoll", "scrYaw", "getScrYaw", "setScrYaw", "screenAlpha", "getScreenAlpha", "setScreenAlpha", "screenHidden", "getScreenHidden", "setScreenHidden", "sepMm", "getSepMm", "setSepMm", "sepOffFrac", "getSepOffFrac", "setSepOffFrac", "sixDof", "getSixDof", "setSixDof", "stableAim", "getStableAim", "setStableAim", "stereo", "getStereo", "setStereo", "sustain", "getSustain", "setSustain", "tb", "getTb", "tolPct", "getTolPct", "setTolPct", "trackInFs", "getTrackInFs", "setTrackInFs", "trackOnly", "getTrackOnly", "setTrackOnly", "twoHands", "getTwoHands", "setTwoHands", "width", "getWidth", "setWidth", "width2", "getWidth2", "setWidth2", "win", "getWin", "win2", "getWin2", "win2On", "getWin2On", "setWin2On", "wx", "getWx", "setWx", "wx2", "getWx2", "setWx2", "wz", "getWz", "setWz", "wz2", "getWz2", "setWz2", "cornerHit", "s", "z", "cornerS", "i", "cornerZ", "curve", "x", "curveK", "handle", "intersectLocal", "ox", "oy", "oz", "dx", "dy", "dz", "out", "intersectSurface", "mm", "a", "b", "moveAim", "", "dt", "placeRectBelowBar", "rz", "screenCenter", "screenIdentity", "screenXf", "surfLocal", "depth", "surfPoint", "updateGeom", "Companion", "app_arcoreDebug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class VrState {
    public static final int KB_H = 610;
    public static final float KB_METERS = 2.2f;
    public static final int KB_W = 1400;
    public static final int TB_H = 200;
    public static final int TB_W = 3000;
    public static final int TEX_H = 900;
    public static final int TEX_W = 1600;
    private volatile int arState;
    private final float[] ax;
    private final float[] az;
    private final float[][] ball;
    private final boolean[] ballOn;
    private final Geom bar;
    private volatile float bgBright;
    private volatile boolean cbOn;
    private volatile long cbSplashUntil;
    private volatile int clickFreezeMs;
    private volatile int cursorSmooth;
    private volatile float distance;
    private volatile float dotsDepthRaw;
    private volatile boolean dotsLeft;
    private volatile boolean dotsSeen;
    private volatile boolean dwell;
    private volatile float extraDrop;
    private volatile float extraLean;
    private volatile boolean extrasActive;
    private volatile boolean extrasSend;
    private volatile int fpsCapEff;
    private volatile boolean freezeHead;
    private volatile boolean fsFill;
    private volatile boolean fullscreen;
    private volatile boolean gesturesOff;
    private volatile int glFps;
    private volatile int handAim;
    private volatile boolean handAutoRes;
    private final boolean[] handClosing;
    private volatile int handDetectConf;
    private volatile boolean handHalfRes;
    private volatile int handMaxFps;
    /** Teto do rastreamento das mãos imposto pelo calor; 0 = sem teto. */
    public volatile int handHeatCap;
    /** Opção: reduzir a carga e pausar a câmera quando o celular esquenta demais. */
    volatile boolean heatGuard = true;
    /** Opção: câmera e rastreamento das mãos mais leves. */
    volatile boolean lightTrack;
    /** Nível de HeadSteady; 0 = desligado. */
    volatile int headSteady;
    final HeadSteady steady = new HeadSteady();
    /** Níveis de EyeCare; 0 = desligado. */
    volatile int eyeGlare;
    final HandLoss handLoss = new HandLoss();
    volatile int eyeBlue;
    /** Procura devagar enquanto nenhuma mão aparece. */
    volatile boolean handSaver = true;
    /** Opção: cuidar da mão que está só em parte na imagem. */
    volatile boolean edgeHands;
    /** Opção: ler menos vezes enquanto as mãos estão paradas. */
    volatile boolean stillSaver;
    /** As mãos são o próprio controle do que está aberto (sabres, SteamVR): sempre na velocidade cheia. */
    volatile boolean handsNeeded;
    /** Opção: descansar as mãos com o gamepad em uso. */
    volatile boolean padRest;
    /** Agora mesmo a busca pelas mãos está parada por causa do gamepad. */
    volatile boolean handsRest;
    /** Câmera pausada agora pela proteção de calor. */
    volatile boolean heatPaused;
    /** Motivo que o ARCore dá para não medir a posição; "NONE" = ainda iniciando. */
    volatile String arFail = "NONE";
    /** Raio do limite de área em centímetros; 0 = desligado. */
    volatile int safeCm = SafeArea.DEFAULT_CM;
    volatile int safeWarn = SafeArea.DEFAULT_WARN;
    final SafeArea safeArea = new SafeArea();
    /** Distância do aviso de obstáculo em centímetros; 0 = desligado. */
    volatile int obstCm;
    /** O ARCore deste celular aceitou medir profundidade; sem isso, usa os pontos soltos da câmera. */
    volatile boolean obstDepth;
    final ObstacleSense obstacle = new ObstacleSense();
    private volatile int handMode;
    private volatile boolean handOutline;
    private final boolean[] handPinch;
    private volatile int handPrior;
    private final float[][] handPts;
    private final float[] handRatio;
    private volatile int handSource;
    private volatile int handStabilize;
    private volatile int handState;
    private final boolean[] handValid;
    private volatile int headHz;
    private volatile boolean headPosOk;
    private final float[] headPosSv;
    private final float[] headQ;
    private volatile int headRecenterCount;
    private volatile long headStampUs;
    private volatile float headX;
    private volatile float headY;
    private volatile float headZ;
    private volatile boolean hidden2;
    private final float[] hitX;
    private final float[] hitY;
    private final float[] hitZ;
    private volatile float holdProg;
    private final int[] hoverIdx;
    private final int[] hoverKind;
    private volatile float k1;
    private volatile float k2;
    private final Geom kb;
    private volatile float kbAz;
    private volatile float kbEl;
    private final float[] kbRot;
    private final float[] kbTmp;
    private volatile boolean kbVisible;
    private volatile float l2;
    private final boolean[] laserHand;
    private final long[] lastMove;
    private volatile boolean lite;
    private volatile int liveTex;
    private final float[] lox;
    private final float[] loy;
    private final float[] loz;
    private volatile float lx;
    private volatile float ly;
    private volatile long noticeUntilMs;
    private volatile float offS;
    private volatile float offZ;
    private volatile boolean outlineFlip;
    private final float[] ovSize;
    private volatile boolean padMode;
    private volatile boolean passthrough;
    private volatile boolean pcMode;
    private volatile float pinchSmooth;
    private volatile long poseCount;
    private final Object poseLock;
    private volatile float predMs;
    private final boolean[] pressed;
    private volatile float r2;
    private volatile boolean radialOn;
    private volatile boolean rectBelow;
    private volatile boolean rectBright;
    private volatile boolean rectOn;
    private volatile int roomTheme;
    private volatile int rotation;
    private final float[] rox;
    private final float[] roy;
    private final float[] roz;
    private volatile float rx;
    private volatile float ry;
    private volatile boolean sbs;
    private volatile float scrAz;
    private volatile float scrEl;
    private volatile float scrPitch;
    private volatile float scrRoll;
    private volatile float scrYaw;
    private volatile float screenAlpha;
    private volatile boolean screenHidden;
    private volatile float sepMm;
    private volatile float sepOffFrac;
    private volatile boolean sixDof;
    private volatile boolean stableAim;
    private final Geom tb;
    private volatile boolean trackInFs;
    private volatile boolean trackOnly;
    private volatile float width;
    private volatile float width2;
    private final Geom win;
    private final Geom win2;
    private volatile boolean win2On;
    private volatile float wx;
    private volatile float wx2;
    private volatile float wz;
    private volatile float wz2;
    private volatile boolean stereo = true;
    private volatile boolean recenter = true;
    private volatile boolean curved = true;
    private volatile boolean handsOn = true;
    private volatile boolean handLasers = true;
    private volatile boolean camFill = true;
    private volatile float camZoom = CamZoom.DEFAULT;
    private volatile int resScale = 100;
    private volatile int fpsLimit = 60;
    private volatile boolean sustain = true;
    private volatile float cbIld = 0.063f;
    private volatile boolean cbHud = true;
    private final float[] cbFovTan = new float[8];
    private final float[] cbScr = new float[8];
    private final float[] cbTex = new float[8];
    private final float[] cbK = new float[3];
    private volatile boolean devMenu = true;
    private final boolean[] ctlFree = new boolean[2];
    private final float[] ctlDir = new float[6];
    private final boolean[] handPalm = new boolean[2];
    private final float[] ovC = new float[3];
    private final float[] ovR = {1.0f, 0.0f, 0.0f};
    private final float[] ovU = {0.0f, 0.0f, 1.0f};
    private final float[] rectUV = new float[4];
    private volatile float kbScale = 1.3f;
    private volatile boolean autoKb = true;
    private volatile boolean twoHands = true;
    private volatile float handScale = 1.0f;
    private volatile float dotsScreenW = 71.0f;
    private volatile float dotsScreenH = 153.0f;
    private volatile boolean imuPos = true;
    private volatile float ipdMm = 64.0f;
    private volatile int tolPct = 50;
    private volatile float fovDeg = 90.0f;
    private volatile boolean pcSendPos = true;
    private volatile boolean pcSendPinch = true;
    private final float[] gaze = new float[3];
    private final Object handLock = new Object();

    public VrState() {
        float[][] fArr = new float[2][];
        for (int i = 0; i < 2; i++) {
            fArr[i] = new float[63];
        }
        this.handPts = fArr;
        this.handValid = new boolean[2];
        this.handPinch = new boolean[2];
        this.handRatio = new float[]{1.0f, 1.0f};
        this.handClosing = new boolean[2];
        float[][] fArr2 = new float[2][];
        for (int i2 = 0; i2 < 2; i2++) {
            fArr2[i2] = new float[3];
        }
        this.ball = fArr2;
        this.ballOn = new boolean[2];
        this.pressed = new boolean[2];
        this.lox = new float[]{-0.28f, 0.28f};
        this.loy = new float[]{0.45f, 0.45f};
        this.loz = new float[]{-0.4f, -0.4f};
        this.laserHand = new boolean[2];
        this.rox = new float[]{-0.28f, 0.28f};
        this.roy = new float[]{0.45f, 0.45f};
        this.roz = new float[]{-0.4f, -0.4f};
        this.screenAlpha = 1.0f;
        this.bgBright = 1.0f;
        this.handOutline = true;
        this.stableAim = true;
        this.extrasSend = true;
        this.poseLock = new Object();
        this.headQ = new float[]{1.0f, 0.0f, 0.0f, 0.0f};
        this.headPosSv = new float[3];
        this.handMaxFps = 45;
        this.clickFreezeMs = 120;
        this.headHz = 100;
        this.handMode = 1;
        this.handDetectConf = 45;
        this.handStabilize = 50;
        this.cursorSmooth = 65;
        this.pinchSmooth = 0.5f;
        this.predMs = 30.0f;
        this.width = 3.6f;
        this.distance = 3.0f;
        this.wz = 0.5f;
        this.kbRot = new float[]{1.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 1.0f};
        this.ax = new float[]{-0.7f, 0.7f};
        this.az = new float[]{0.5f, 0.5f};
        this.lastMove = new long[2];
        this.hitX = new float[]{-0.7f, 0.7f};
        this.hitY = new float[]{3.0f, 3.0f};
        this.hitZ = new float[]{0.5f, 0.5f};
        this.hoverKind = new int[2];
        int[] iArr = new int[2];
        for (int i3 = 0; i3 < 2; i3++) {
            iArr[i3] = -1;
        }
        this.hoverIdx = iArr;
        this.win = new Geom();
        this.width2 = 2.4f;
        this.win2 = new Geom();
        this.tb = new Geom();
        this.kb = new Geom();
        this.bar = new Geom();
        this.kbTmp = new float[3];
        this.ovSize = new float[]{1.05f, 0.6066667f};
        updateGeom();
    }

    public final boolean getStereo() {
        return this.stereo;
    }

    public final void setStereo(boolean z) {
        this.stereo = z;
    }

    public final boolean getRecenter() {
        return this.recenter;
    }

    public final void setRecenter(boolean z) {
        if (z) {
            // A sala gira para o olhar, e a tela vem junto; a altura escolhida fica.
            this.scrAz = 0.0f;
        }
        this.recenter = z;
    }

    /** Ao entrar, a tela só sai do lado em que foi deixada se ficaria fora de vista. */
    final void enterFront() {
        if (BodyFrame.lost(this.scrAz)) {
            this.scrAz = 0.0f;
        }
        this.recenter = true;
    }

    /** O laser deste lado está com o gamepad. */
    final boolean[] padAim = new boolean[2];

    public final int getRotation() {
        return this.rotation;
    }

    public final void setRotation(int i) {
        this.rotation = i;
    }

    public final boolean getCurved() {
        return this.curved;
    }

    public final void setCurved(boolean z) {
        this.curved = z;
    }

    public final boolean getSixDof() {
        return this.sixDof;
    }

    public final void setSixDof(boolean z) {
        this.sixDof = z;
    }

    public final int getArState() {
        return this.arState;
    }

    public final void setArState(int i) {
        this.arState = i;
    }

    public final boolean getHandsOn() {
        return this.handsOn;
    }

    public final void setHandsOn(boolean z) {
        this.handsOn = z;
    }

    public final boolean getHandLasers() {
        return this.handLasers;
    }

    public final void setHandLasers(boolean z) {
        this.handLasers = z;
    }

    public final int getHandState() {
        return this.handState;
    }

    public final void setHandState(int i) {
        this.handState = i;
    }

    public final float getCamZoom() {
        return this.camZoom;
    }

    public final void setCamZoom(float f) {
        this.camZoom = CamZoom.clamp(f);
    }

    public final boolean getCamFill() {
        return this.camFill;
    }

    public final void setCamFill(boolean z) {
        this.camFill = z;
    }

    public final boolean getPassthrough() {
        return this.passthrough;
    }

    public final void setPassthrough(boolean z) {
        this.passthrough = z;
    }

    public final int getHandAim() {
        return this.handAim;
    }

    public final void setHandAim(int i) {
        this.handAim = i;
    }

    public final boolean getLite() {
        return this.lite;
    }

    public final void setLite(boolean z) {
        this.lite = z;
    }

    public final int getResScale() {
        return this.resScale;
    }

    public final void setResScale(int i) {
        this.resScale = i;
    }

    public final int getFpsLimit() {
        return this.fpsLimit;
    }

    public final void setFpsLimit(int i) {
        this.fpsLimit = i;
    }

    public final boolean getSustain() {
        return this.sustain;
    }

    public final void setSustain(boolean z) {
        this.sustain = z;
    }

    public final long getNoticeUntilMs() {
        return this.noticeUntilMs;
    }

    public final void setNoticeUntilMs(long j) {
        this.noticeUntilMs = j;
    }

    public final int getRoomTheme() {
        return this.roomTheme;
    }

    public final void setRoomTheme(int i) {
        this.roomTheme = i;
    }

    public final boolean getCbOn() {
        return this.cbOn;
    }

    public final void setCbOn(boolean z) {
        this.cbOn = z;
    }

    public final float getCbIld() {
        return this.cbIld;
    }

    public final void setCbIld(float f) {
        this.cbIld = f;
    }

    public final boolean getCbHud() {
        return this.cbHud;
    }

    public final void setCbHud(boolean z) {
        this.cbHud = z;
    }

    public final long getCbSplashUntil() {
        return this.cbSplashUntil;
    }

    public final void setCbSplashUntil(long j) {
        this.cbSplashUntil = j;
    }

    public final float[] getCbFovTan() {
        return this.cbFovTan;
    }

    public final float[] getCbScr() {
        return this.cbScr;
    }

    public final float[] getCbTex() {
        return this.cbTex;
    }

    public final float[] getCbK() {
        return this.cbK;
    }

    public final boolean getDevMenu() {
        return this.devMenu;
    }

    public final void setDevMenu(boolean z) {
        this.devMenu = z;
    }

    public final float getHoldProg() {
        return this.holdProg;
    }

    public final void setHoldProg(float f) {
        this.holdProg = f;
    }

    public final boolean getRadialOn() {
        return this.radialOn;
    }

    public final void setRadialOn(boolean z) {
        this.radialOn = z;
    }

    public final boolean getRectOn() {
        return this.rectOn;
    }

    public final void setRectOn(boolean z) {
        this.rectOn = z;
    }

    public final boolean getRectBright() {
        return this.rectBright;
    }

    public final void setRectBright(boolean z) {
        this.rectBright = z;
    }

    public final boolean getRectBelow() {
        return this.rectBelow;
    }

    public final void setRectBelow(boolean z) {
        this.rectBelow = z;
    }

    public final boolean[] getCtlFree() {
        return this.ctlFree;
    }

    public final float[] getCtlDir() {
        return this.ctlDir;
    }

    public final boolean getGesturesOff() {
        return this.gesturesOff;
    }

    public final void setGesturesOff(boolean z) {
        this.gesturesOff = z;
    }

    public final boolean[] getHandPalm() {
        return this.handPalm;
    }

    public final float[] getOvC() {
        return this.ovC;
    }

    public final float[] getOvR() {
        return this.ovR;
    }

    public final float[] getOvU() {
        return this.ovU;
    }

    public final float[] getRectUV() {
        return this.rectUV;
    }

    public final float getKbScale() {
        return this.kbScale;
    }

    public final void setKbScale(float f) {
        this.kbScale = f;
    }

    public final boolean getAutoKb() {
        return this.autoKb;
    }

    public final void setAutoKb(boolean z) {
        this.autoKb = z;
    }

    public final int getFpsCapEff() {
        return this.fpsCapEff;
    }

    public final void setFpsCapEff(int i) {
        this.fpsCapEff = i;
    }

    public final boolean getTwoHands() {
        return this.twoHands;
    }

    public final void setTwoHands(boolean z) {
        this.twoHands = z;
    }

    public final float getHandScale() {
        return this.handScale;
    }

    public final void setHandScale(float f) {
        this.handScale = f;
    }

    public final int getHandSource() {
        return this.handSource;
    }

    public final void setHandSource(int i) {
        this.handSource = i;
    }

    public final boolean getDotsLeft() {
        return this.dotsLeft;
    }

    public final void setDotsLeft(boolean z) {
        this.dotsLeft = z;
    }

    public final float getDotsScreenW() {
        return this.dotsScreenW;
    }

    public final void setDotsScreenW(float f) {
        this.dotsScreenW = f;
    }

    public final float getDotsScreenH() {
        return this.dotsScreenH;
    }

    public final void setDotsScreenH(float f) {
        this.dotsScreenH = f;
    }

    public final float getDotsDepthRaw() {
        return this.dotsDepthRaw;
    }

    public final void setDotsDepthRaw(float f) {
        this.dotsDepthRaw = f;
    }

    public final boolean getDotsSeen() {
        return this.dotsSeen;
    }

    public final void setDotsSeen(boolean z) {
        this.dotsSeen = z;
    }

    public final boolean getImuPos() {
        return this.imuPos;
    }

    public final void setImuPos(boolean z) {
        this.imuPos = z;
    }

    public final float getIpdMm() {
        return this.ipdMm;
    }

    public final void setIpdMm(float f) {
        this.ipdMm = f;
    }

    public final float getSepMm() {
        return this.sepMm;
    }

    public final void setSepMm(float f) {
        this.sepMm = f;
    }

    public final float getSepOffFrac() {
        return this.sepOffFrac;
    }

    public final void setSepOffFrac(float f) {
        this.sepOffFrac = f;
    }

    public final int getTolPct() {
        return this.tolPct;
    }

    public final void setTolPct(int i) {
        this.tolPct = i;
    }

    public final float getFovDeg() {
        return this.fovDeg;
    }

    public final void setFovDeg(float f) {
        this.fovDeg = f;
    }

    public final float getK1() {
        return this.k1;
    }

    public final void setK1(float f) {
        this.k1 = f;
    }

    public final float getK2() {
        return this.k2;
    }

    public final void setK2(float f) {
        this.k2 = f;
    }

    public final boolean getSbs() {
        return this.sbs;
    }

    public final void setSbs(boolean z) {
        this.sbs = z;
    }

    public final boolean getPcMode() {
        return this.pcMode;
    }

    public final void setPcMode(boolean z) {
        this.pcMode = z;
    }

    public final boolean getPcSendPos() {
        return this.pcSendPos;
    }

    public final void setPcSendPos(boolean z) {
        this.pcSendPos = z;
    }

    public final boolean getPcSendPinch() {
        return this.pcSendPinch;
    }

    public final void setPcSendPinch(boolean z) {
        this.pcSendPinch = z;
    }

    public final boolean getFullscreen() {
        return this.fullscreen;
    }

    public final void setFullscreen(boolean z) {
        this.fullscreen = z;
    }

    public final boolean getFsFill() {
        return this.fsFill;
    }

    public final void setFsFill(boolean z) {
        this.fsFill = z;
    }

    public final boolean getDwell() {
        return this.dwell;
    }

    public final void setDwell(boolean z) {
        this.dwell = z;
    }

    public final float[] getGaze() {
        return this.gaze;
    }

    public final int getGlFps() {
        return this.glFps;
    }

    public final void setGlFps(int i) {
        this.glFps = i;
    }

    public final Object getHandLock() {
        return this.handLock;
    }

    public final float[][] getHandPts() {
        return this.handPts;
    }

    public final boolean[] getHandValid() {
        return this.handValid;
    }

    public final boolean[] getHandPinch() {
        return this.handPinch;
    }

    public final float[] getHandRatio() {
        return this.handRatio;
    }

    public final boolean[] getHandClosing() {
        return this.handClosing;
    }

    public final float[][] getBall() {
        return this.ball;
    }

    public final boolean[] getBallOn() {
        return this.ballOn;
    }

    public final boolean[] getPressed() {
        return this.pressed;
    }

    public final float[] getLox() {
        return this.lox;
    }

    public final float[] getLoy() {
        return this.loy;
    }

    public final float[] getLoz() {
        return this.loz;
    }

    public final boolean[] getLaserHand() {
        return this.laserHand;
    }

    public final float[] getRox() {
        return this.rox;
    }

    public final float[] getRoy() {
        return this.roy;
    }

    public final float[] getRoz() {
        return this.roz;
    }

    public final boolean getScreenHidden() {
        return this.screenHidden;
    }

    public final void setScreenHidden(boolean z) {
        this.screenHidden = z;
    }

    public final float getScreenAlpha() {
        return this.screenAlpha;
    }

    public final void setScreenAlpha(float f) {
        this.screenAlpha = f;
    }

    public final float getBgBright() {
        return this.bgBright;
    }

    public final void setBgBright(float f) {
        this.bgBright = f;
    }

    public final boolean getHandOutline() {
        return this.handOutline;
    }

    public final void setHandOutline(boolean z) {
        this.handOutline = z;
    }

    public final boolean getOutlineFlip() {
        return this.outlineFlip;
    }

    public final void setOutlineFlip(boolean z) {
        this.outlineFlip = z;
    }

    public final boolean getStableAim() {
        return this.stableAim;
    }

    public final void setStableAim(boolean z) {
        this.stableAim = z;
    }

    public final boolean getPadMode() {
        return this.padMode;
    }

    public final void setPadMode(boolean z) {
        this.padMode = z;
    }

    public final boolean getTrackInFs() {
        return this.trackInFs;
    }

    public final void setTrackInFs(boolean z) {
        this.trackInFs = z;
    }

    public final boolean getFreezeHead() {
        return this.freezeHead;
    }

    public final void setFreezeHead(boolean z) {
        this.freezeHead = z;
    }

    public final float getExtraLean() {
        return this.extraLean;
    }

    public final void setExtraLean(float f) {
        this.extraLean = f;
    }

    public final float getExtraDrop() {
        return this.extraDrop;
    }

    public final void setExtraDrop(float f) {
        this.extraDrop = f;
    }

    public final boolean getExtrasActive() {
        return this.extrasActive;
    }

    public final void setExtrasActive(boolean z) {
        this.extrasActive = z;
    }

    public final boolean getExtrasSend() {
        return this.extrasSend;
    }

    public final void setExtrasSend(boolean z) {
        this.extrasSend = z;
    }

    public final float getHeadX() {
        return this.headX;
    }

    public final void setHeadX(float f) {
        this.headX = f;
    }

    public final float getHeadY() {
        return this.headY;
    }

    public final void setHeadY(float f) {
        this.headY = f;
    }

    public final float getHeadZ() {
        return this.headZ;
    }

    public final void setHeadZ(float f) {
        this.headZ = f;
    }

    public final Object getPoseLock() {
        return this.poseLock;
    }

    public final float[] getHeadQ() {
        return this.headQ;
    }

    public final float[] getHeadPosSv() {
        return this.headPosSv;
    }

    public final boolean getHeadPosOk() {
        return this.headPosOk;
    }

    public final void setHeadPosOk(boolean z) {
        this.headPosOk = z;
    }

    public final long getHeadStampUs() {
        return this.headStampUs;
    }

    public final void setHeadStampUs(long j) {
        this.headStampUs = j;
    }

    public final int getHeadRecenterCount() {
        return this.headRecenterCount;
    }

    public final void setHeadRecenterCount(int i) {
        this.headRecenterCount = i;
    }

    public final long getPoseCount() {
        return this.poseCount;
    }

    public final void setPoseCount(long j) {
        this.poseCount = j;
    }

    public final int getHandMaxFps() {
        return this.handMaxFps;
    }

    public final void setHandMaxFps(int i) {
        this.handMaxFps = i;
    }

    public final int getClickFreezeMs() {
        return this.clickFreezeMs;
    }

    public final void setClickFreezeMs(int i) {
        this.clickFreezeMs = i;
    }

    public final int getHeadHz() {
        return this.headHz;
    }

    public final void setHeadHz(int i) {
        this.headHz = i;
    }

    public final int getHandMode() {
        return this.handMode;
    }

    public final void setHandMode(int i) {
        this.handMode = i;
    }

    public final int getHandPrior() {
        return this.handPrior;
    }

    public final void setHandPrior(int i) {
        this.handPrior = i;
    }

    public final int getHandDetectConf() {
        return this.handDetectConf;
    }

    public final void setHandDetectConf(int i) {
        this.handDetectConf = i;
    }

    public final boolean getHandHalfRes() {
        return this.handHalfRes;
    }

    public final void setHandHalfRes(boolean z) {
        this.handHalfRes = z;
    }

    public final boolean getHandAutoRes() {
        return this.handAutoRes;
    }

    public final void setHandAutoRes(boolean z) {
        this.handAutoRes = z;
    }

    public final int getHandStabilize() {
        return this.handStabilize;
    }

    public final void setHandStabilize(int i) {
        this.handStabilize = i;
    }

    public final int getCursorSmooth() {
        return this.cursorSmooth;
    }

    public final void setCursorSmooth(int i) {
        this.cursorSmooth = i;
    }

    public final float getPinchSmooth() {
        return this.pinchSmooth;
    }

    public final void setPinchSmooth(float f) {
        this.pinchSmooth = f;
    }

    public final float getPredMs() {
        return this.predMs;
    }

    public final void setPredMs(float f) {
        this.predMs = f;
    }

    public final boolean getTrackOnly() {
        return this.trackOnly;
    }

    public final void setTrackOnly(boolean z) {
        this.trackOnly = z;
    }

    public final float getWidth() {
        return this.width;
    }

    public final void setWidth(float f) {
        this.width = f;
    }

    public final float getDistance() {
        return this.distance;
    }

    public final void setDistance(float f) {
        this.distance = f;
    }

    public final float getWx() {
        return this.wx;
    }

    public final void setWx(float f) {
        this.wx = f;
    }

    public final float getWz() {
        return this.wz;
    }

    public final void setWz(float f) {
        this.wz = f;
    }

    public final boolean getKbVisible() {
        return this.kbVisible;
    }

    public final void setKbVisible(boolean z) {
        this.kbVisible = z;
    }

    public final float getScrAz() {
        return this.scrAz;
    }

    public final void setScrAz(float f) {
        this.scrAz = f;
    }

    public final float getScrEl() {
        return this.scrEl;
    }

    public final void setScrEl(float f) {
        this.scrEl = f;
    }

    public final float getScrYaw() {
        return this.scrYaw;
    }

    public final void setScrYaw(float f) {
        this.scrYaw = f;
    }

    public final float getScrPitch() {
        return this.scrPitch;
    }

    public final void setScrPitch(float f) {
        this.scrPitch = f;
    }

    public final float getScrRoll() {
        return this.scrRoll;
    }

    public final void setScrRoll(float f) {
        this.scrRoll = f;
    }

    public final float getKbAz() {
        return this.kbAz;
    }

    public final void setKbAz(float f) {
        this.kbAz = f;
    }

    public final float getKbEl() {
        return this.kbEl;
    }

    public final void setKbEl(float f) {
        this.kbEl = f;
    }

    public final float[] getKbRot() {
        return this.kbRot;
    }

    public final float getLx() {
        return this.lx;
    }

    public final void setLx(float f) {
        this.lx = f;
    }

    public final float getLy() {
        return this.ly;
    }

    public final void setLy(float f) {
        this.ly = f;
    }

    public final float getRx() {
        return this.rx;
    }

    public final void setRx(float f) {
        this.rx = f;
    }

    public final float getRy() {
        return this.ry;
    }

    public final void setRy(float f) {
        this.ry = f;
    }

    public final float getL2() {
        return this.l2;
    }

    public final void setL2(float f) {
        this.l2 = f;
    }

    public final float getR2() {
        return this.r2;
    }

    public final void setR2(float f) {
        this.r2 = f;
    }

    public final float[] getAx() {
        return this.ax;
    }

    public final float[] getAz() {
        return this.az;
    }

    public final long[] getLastMove() {
        return this.lastMove;
    }

    public final float[] getHitX() {
        return this.hitX;
    }

    public final float[] getHitY() {
        return this.hitY;
    }

    public final float[] getHitZ() {
        return this.hitZ;
    }

    public final int[] getHoverKind() {
        return this.hoverKind;
    }

    public final int[] getHoverIdx() {
        return this.hoverIdx;
    }

    public final Geom getWin() {
        return this.win;
    }

    public final boolean getWin2On() {
        return this.win2On;
    }

    public final void setWin2On(boolean z) {
        this.win2On = z;
    }

    public final int getLiveTex() {
        return this.liveTex;
    }

    public final void setLiveTex(int i) {
        this.liveTex = i;
    }

    public final boolean getHidden2() {
        return this.hidden2;
    }

    public final void setHidden2(boolean z) {
        this.hidden2 = z;
    }

    public final float getOffS() {
        return this.offS;
    }

    public final void setOffS(float f) {
        this.offS = f;
    }

    public final float getOffZ() {
        return this.offZ;
    }

    public final void setOffZ(float f) {
        this.offZ = f;
    }

    public final float getWx2() {
        return this.wx2;
    }

    public final void setWx2(float f) {
        this.wx2 = f;
    }

    public final float getWz2() {
        return this.wz2;
    }

    public final void setWz2(float f) {
        this.wz2 = f;
    }

    public final float getWidth2() {
        return this.width2;
    }

    public final void setWidth2(float f) {
        this.width2 = f;
    }

    public final Geom getWin2() {
        return this.win2;
    }

    public final Geom getTb() {
        return this.tb;
    }

    public final Geom getKb() {
        return this.kb;
    }

    public final Geom getBar() {
        return this.bar;
    }

    public final float[] getOvSize() {
        return this.ovSize;
    }

    public final float handle() {
        return this.width * 0.045f;
    }

    public final float cornerS(int i) {
        return this.wx + ((i % 2 == 0 ? -1.0f : 1.0f) * ((this.win.getW() / 2.0f) + (handle() * 0.35f)));
    }

    public final float cornerZ(int i) {
        return this.win.getCz() + ((i < 2 ? 1.0f : -1.0f) * ((this.win.getH() / 2.0f) + (handle() * 0.35f)));
    }

    public final boolean cornerHit(float s, float z) {
        float h = handle();
        float right = this.win.getCx() + (this.win.getW() / 2.0f);
        float bottom = this.win.getCz() - (this.win.getH() / 2.0f);
        float m = 0.9f * h;
        boolean inRight = s > right && s <= ((h * 0.4f) + right) + m && z >= (bottom - (0.3f * h)) - m && z <= ((h * 1.2f) + bottom) + m;
        boolean inBelow = z < bottom && z >= bottom - (this.width * 0.012f) && s >= (right - (1.2f * h)) - m && s <= ((0.4f * h) + right) + m;
        return inRight || inBelow;
    }

    public final float curveK() {
        if (this.curved) {
            return 1.0f / (this.distance * 1.5f);
        }
        return 0.0f;
    }

    private final float[] rx(float a) {
        float c = (float) Math.cos(a);
        float s = (float) Math.sin(a);
        return new float[]{1.0f, 0.0f, 0.0f, 0.0f, c, -s, 0.0f, s, c};
    }

    private final float[] ry(float a) {
        float c = (float) Math.cos(a);
        float s = (float) Math.sin(a);
        return new float[]{c, 0.0f, s, 0.0f, 1.0f, 0.0f, -s, 0.0f, c};
    }

    private final float[] rz(float a) {
        float c = (float) Math.cos(a);
        float s = (float) Math.sin(a);
        return new float[]{c, -s, 0.0f, s, c, 0.0f, 0.0f, 0.0f, 1.0f};
    }

    private final float[] mm(float[] a, float[] b) {
        float[] o = new float[9];
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                o[(i * 3) + j] = (a[i * 3] * b[j]) + (a[(i * 3) + 1] * b[j + 3]) + (a[(i * 3) + 2] * b[j + 6]);
            }
        }
        return o;
    }

    public final boolean screenIdentity() {
        if (this.scrAz == 0.0f) {
            if (this.scrEl == 0.0f) {
                if (this.scrYaw == 0.0f) {
                    if (this.scrPitch == 0.0f) {
                        if (this.scrRoll == 0.0f) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    public final void screenXf(float[] a, float[] b) {
        Intrinsics.checkNotNullParameter(a, "a");
        Intrinsics.checkNotNullParameter(b, "b");
        float[] rs = mm(mm(rz(this.scrYaw * 0.017453292f), rx(this.scrPitch * 0.017453292f)), ry(this.scrRoll * 0.017453292f));
        float[] o = mm(rz((-this.scrAz) * 0.017453292f), rx(this.scrEl * 0.017453292f));
        float cx = this.wx;
        float cy = this.distance;
        float cz = this.wz;
        float rcx = (rs[0] * cx) + (rs[1] * cy) + (rs[2] * cz);
        float rcy = (rs[3] * cx) + (rs[4] * cy) + (rs[5] * cz);
        float rcz = (rs[6] * cx) + (rs[7] * cy) + (rs[8] * cz);
        float tx = cx - rcx;
        float ty = cy - rcy;
        float tz = cz - rcz;
        float[] am = mm(o, rs);
        for (int i = 0; i < 9; i++) {
            a[i] = am[i];
        }
        b[0] = (o[0] * tx) + (o[1] * ty) + (o[2] * tz);
        b[1] = (o[3] * tx) + (o[4] * ty) + (o[5] * tz);
        b[2] = (o[6] * tx) + (o[7] * ty) + (o[8] * tz);
    }

    public final void screenCenter(float[] out) {
        Intrinsics.checkNotNullParameter(out, "out");
        float[] a = new float[9];
        float[] b = new float[3];
        screenXf(a, b);
        out[0] = (a[0] * this.wx) + (a[1] * this.distance) + (a[2] * this.wz) + b[0];
        out[1] = (a[3] * this.wx) + (a[4] * this.distance) + (a[5] * this.wz) + b[1];
        out[2] = (a[6] * this.wx) + (a[7] * this.distance) + (a[8] * this.wz) + b[2];
    }

    public final void surfPoint(float s, float z, float depth, float[] out) {
        Intrinsics.checkNotNullParameter(out, "out");
        surfLocal(s, z, depth, out);
        if (screenIdentity()) {
            return;
        }
        float[] a = new float[9];
        float[] b = new float[3];
        screenXf(a, b);
        float x = out[0];
        float y = out[1];
        float zz = out[2];
        out[0] = (a[0] * x) + (a[1] * y) + (a[2] * zz) + b[0];
        out[1] = (a[3] * x) + (a[4] * y) + (a[5] * zz) + b[1];
        out[2] = (a[6] * x) + (a[7] * y) + (a[8] * zz) + b[2];
    }

    private final void surfLocal(float s, float z, float depth, float[] out) {
        float k = curveK();
        if (k < 1.0E-4f) {
            out[0] = s;
            out[1] = this.distance - depth;
            out[2] = z;
        } else {
            float phi = (s - this.wx) * k;
            out[0] = (this.wx + (((float) Math.sin(phi)) / k)) - (((float) Math.sin(phi)) * depth);
            out[1] = (this.distance - ((1.0f - ((float) Math.cos(phi))) / k)) - (((float) Math.cos(phi)) * depth);
            out[2] = z;
        }
    }

    public final boolean intersectSurface(float ox, float oy, float oz, float dx, float dy, float dz, float[] out) {
        Intrinsics.checkNotNullParameter(out, "out");
        if (screenIdentity()) {
            return intersectLocal(ox, oy, oz, dx, dy, dz, out);
        }
        float[] a = new float[9];
        float[] b = new float[3];
        screenXf(a, b);
        float px = ox - b[0];
        float py = oy - b[1];
        float pz = oz - b[2];
        float lox = (a[0] * px) + (a[3] * py) + (a[6] * pz);
        float loy = (a[1] * px) + (a[4] * py) + (a[7] * pz);
        float loz = (a[2] * px) + (a[5] * py) + (a[8] * pz);
        float ldx = (a[0] * dx) + (a[3] * dy) + (a[6] * dz);
        float ldy = (a[1] * dx) + (a[4] * dy) + (a[7] * dz);
        float ldz = (a[2] * dx) + (a[5] * dy) + (a[8] * dz);
        return intersectLocal(lox, loy, loz, ldx, ldy, ldz, out);
    }

    private final boolean intersectLocal(float ox, float oy, float oz, float dx, float dy, float dz, float[] out) {
        float k = curveK();
        if (k < 1.0E-4f) {
            if (dy < 0.05f) {
                return false;
            }
            float t = (this.distance - oy) / dy;
            if (t <= 0.0f) {
                return false;
            }
            out[0] = ox + (t * dx);
            out[1] = oz + (t * dz);
            return true;
        }
        float r = 1.0f / k;
        float px = ox - this.wx;
        float py = oy - (this.distance - r);
        float a = (dx * dx) + (dy * dy);
        if (a < 1.0E-6f) {
            return false;
        }
        float b = ((px * dx) + (py * dy)) * 2.0f;
        float c = ((px * px) + (py * py)) - (r * r);
        float disc = (b * b) - ((4.0f * a) * c);
        if (disc < 0.0f) {
            return false;
        }
        float t2 = ((-b) + ((float) Math.sqrt(disc))) / (2.0f * a);
        if (t2 <= 0.0f) {
            return false;
        }
        float x = (t2 * dx) + px;
        float y = (t2 * dy) + py;
        if (y < 0.1f * r) {
            return false;
        }
        float phi = (float) Math.atan2(x, y);
        if (Math.abs(phi) > 1.4f) {
            return false;
        }
        out[0] = this.wx + (phi * r);
        out[1] = oz + (t2 * dz);
        return true;
    }

    private final void placeRectBelowBar() {
        float cw0 = RangesKt.coerceIn(this.width * 0.45f, 0.9f, 2.4f);
        surfPoint(this.bar.getCx(), ((this.bar.getCz() - (this.bar.getH() / 2.0f)) - (this.width * 0.012f)) - (((cw0 * 300.0f) / 900.0f) / 2.0f), 0.0f, this.kbTmp);
        float px = this.kbTmp[0];
        float py = this.kbTmp[1];
        float pz = this.kbTmp[2];
        float dist = RangesKt.coerceAtLeast((float) Math.sqrt((px * px) + (py * py) + (pz * pz)), 1.0f);
        float dc = RangesKt.coerceAtLeast(dist - 1.15f, 0.9f);
        float k = dc / dist;
        float cw = cw0 * k;
        this.ovSize[0] = cw;
        this.ovSize[1] = (300.0f * cw) / 900.0f;
        this.ovC[0] = px * k;
        this.ovC[1] = py * k;
        this.ovC[2] = pz * k;
        float az = (float) Math.atan2(px, py);
        this.ovR[0] = (float) Math.cos(az);
        this.ovR[1] = -((float) Math.sin(az));
        this.ovR[2] = 0.0f;
        this.ovU[0] = 0.0f;
        this.ovU[1] = 0.0f;
        this.ovU[2] = 1.0f;
    }

    public final void updateGeom() {
        float w = this.width;
        float f = 900;
        float f2 = 1600;
        float h = (w * f) / f2;
        this.win.set(this.wx + this.offS, this.distance, this.wz + this.offZ, w, h);
        if (this.win2On) {
            this.width2 = this.width;
        }
        this.win2.set(this.wx + this.wx2, this.distance, this.wz + this.wz2, this.width2, (this.width2 * f) / f2);
        float tbH = (200 * w) / 3000;
        float gap = w * 0.012f;
        this.tb.set(this.win.getCx(), this.distance, ((this.win.getCz() - (h / 2.0f)) - gap) - (tbH / 2.0f), w, tbH);
        float barH = 0.022f * w;
        this.bar.set(this.win.getCx(), this.distance, ((this.tb.getCz() - (tbH / 2.0f)) - gap) - (barH / 2.0f), w * 0.25f, barH);
        float kw = this.kbScale * 2.2f;
        float f3 = KB_H;
        float f4 = 1400;
        float kh = (kw * f3) / f4;
        surfPoint(this.bar.getCx(), this.bar.getCz() - (this.bar.getH() / 2.0f), 0.0f, this.kbTmp);
        float rpx = this.kbTmp[0];
        float rpy = this.kbTmp[1];
        float rpz = this.kbTmp[2];
        float dh = RangesKt.coerceAtLeast((float) Math.sqrt((rpx * rpx) + (rpy * rpy)), 0.5f);
        float azBase = (float) Math.atan2(rpx, rpy);
        float rk = RangesKt.coerceAtLeast(dh - 0.8f, 1.0f);
        float topZ = (rk / dh) * rpz;
        float kz0 = RangesKt.coerceIn((topZ - (kh / 2.0f)) - 0.04f, -2.8f, 2.0f);
        float[] fArrRz = rz(-((this.kbAz * 0.017453292f) + azBase));
        float kh2 = this.kbEl;
        float[] o = mm(fArrRz, rx(kh2 * 0.017453292f));
        int i = 0;
        while (true) {
            float azBase2 = azBase;
            if (i >= 9) {
                break;
            }
            this.kbRot[i] = o[i];
            i++;
            azBase = azBase2;
        }
        float kx = (o[1] * rk) + (o[2] * kz0);
        float kyy = (o[4] * rk) + (o[5] * kz0);
        float kz = (o[7] * rk) + (o[8] * kz0);
        this.kb.set(kx, kyy, kz, kw, (f3 * kw) / f4);
        if (!this.rectOn || !this.rectBelow) {
            return;
        }
        placeRectBelowBar();
    }


    /* JADX WARN: Code duplicated, block: B:24:0x0038  */
    public final void moveAim(float dt) {
        if (this.padMode) {
            return;
        }
        float speed = this.width * 0.55f;
        int pct = com.stormvr.app.GamepadMap.INSTANCE.getAimSpeed();
        boolean fixed = com.stormvr.app.GamepadMap.INSTANCE.isAimFixed();
        int i = 0;
        while (i < 2) {
            float x = i == 0 ? this.lx : this.rx;
            float y = i == 0 ? this.ly : this.ry;
            float sx = com.stormvr.app.AimSpeed.axis(x, y, pct, fixed);
            float sy = com.stormvr.app.AimSpeed.axis(y, x, pct, fixed);
            if (sx == 0.0f) {
                if (!(sy == 0.0f)) {
                    this.lastMove[i] = SystemClock.uptimeMillis();
                }
            } else {
                this.lastMove[i] = SystemClock.uptimeMillis();
            }
            this.ax[i] = RangesKt.coerceIn(this.ax[i] + (sx * speed * dt), -7.0f, 7.0f);
            this.az[i] = RangesKt.coerceIn(this.az[i] - ((sy * speed) * dt), -3.0f, 3.6f);
            i++;
        }
    }
}
