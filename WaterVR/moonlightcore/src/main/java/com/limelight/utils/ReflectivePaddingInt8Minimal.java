package com.limelight.utils;

import java.nio.ByteBuffer;
import org.opencv.core.Core;
import org.opencv.core.CvType;
import org.opencv.core.Mat;
import org.opencv.core.Size;
import org.opencv.imgproc.Imgproc;

/* JADX INFO: loaded from: classes6.dex */
public class ReflectivePaddingInt8Minimal {
    public static void applyReflectedPadding(ByteBuffer buffer) {
        buffer.rewind();
        byte[] arr = new byte[196608];
        buffer.get(arr);
        Mat mat = new Mat(256, 256, CvType.CV_8UC3);
        mat.put(0, 0, arr);
        Mat topBand = mat.submat(38, 76, 0, 256);
        Mat tmp = new Mat();
        Core.flip(topBand, tmp, 0);
        Imgproc.GaussianBlur(tmp, tmp, new Size(7.0d, 7.0d), 0.0d);
        blendInt8Minimal(mat.submat(0, 38, 0, 256), tmp, 38, 12);
        tmp.release();
        topBand.release();
        Mat botBand = mat.submat(180, 218, 0, 256);
        Mat tmp2 = new Mat();
        Core.flip(botBand, tmp2, 0);
        Imgproc.GaussianBlur(tmp2, tmp2, new Size(7.0d, 7.0d), 0.0d);
        blendInt8Minimal(mat.submat(218, 256, 0, 256), tmp2, 38, 12);
        tmp2.release();
        botBand.release();
        Core.flip(mat, mat, 0);
        mat.get(0, 0, arr);
        buffer.rewind();
        buffer.put(arr);
        buffer.rewind();
        mat.release();
    }

    private static void blendInt8Minimal(Mat dst, Mat padded, int band, int featherPx) {
        int width = dst.cols();
        int channels = dst.channels();
        byte[] dstRow = new byte[width * channels];
        byte[] padRow = new byte[width * channels];
        for (int y = 0; y < band; y++) {
            int alpha = Math.min(255, (y * 255) / featherPx);
            int invAlpha = 255 - alpha;
            dst.get(y, 0, dstRow);
            padded.get(y, 0, padRow);
            for (int i = 0; i < dstRow.length; i++) {
                int val = (((padRow[i] & 255) * alpha) + ((dstRow[i] & 255) * invAlpha)) / 255;
                dstRow[i] = (byte) val;
            }
            dst.put(y, 0, dstRow);
        }
    }
}
