package com.example.attendancedesignathon.util;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.qrcode.QRCodeWriter;
import com.google.zxing.common.BitMatrix;

import java.io.ByteArrayOutputStream;

public class QRCodeGenerator {

    public static byte[] generateQR(String text) throws Exception {
        QRCodeWriter writer = new QRCodeWriter();
        BitMatrix matrix = writer.encode(text, BarcodeFormat.QR_CODE, 200, 200);

        ByteArrayOutputStream stream = new ByteArrayOutputStream();

        for (int x = 0; x < 200; x++) {
            for (int y = 0; y < 200; y++) {
                stream.write(matrix.get(x, y) ? 1 : 0);
            }
        }

        return stream.toByteArray();
    }
}