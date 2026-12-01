package com.example.Qrgenerator.service;

import com.example.Qrgenerator.exception.InvalidInputException;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.WriterException;
import com.google.zxing.client.j2se.MatrixToImageWriter;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.qrcode.QRCodeWriter;
import org.springframework.stereotype.Service;

import java.io.ByteArrayOutputStream;
import java.io.IOException;

@Service
public class QRCodeService {

    public byte[] GenerateQRCode(String text, int width, int height) throws WriterException, IOException {

        ValidateInput(text, width, height);
        QRCodeWriter qrCodeWriter = new QRCodeWriter();

        BitMatrix bitMatrix = qrCodeWriter.encode(
                text,
                BarcodeFormat.QR_CODE,
                width,
                height
        );

        ByteArrayOutputStream outputStream =
                new ByteArrayOutputStream();

        MatrixToImageWriter.writeToStream(
                bitMatrix,
                "PNG",
                outputStream
        );

        return outputStream.toByteArray();
    }

    private void ValidateInput(String text, int width, int height) {
        if (text == null || text.isBlank()) {
            throw new InvalidInputException(
                    "Text should not be Empty or Null");
        }

        if (text.length() > 500) {
            throw new InvalidInputException(
                    "Text length should be 500");
        }

        if (width < 100 || width > 1000) {
            throw new InvalidInputException(
                    "width must be between 100 to 1000 pixels"
            );
        }

        if (height < 100 || height > 1000) {
            throw new InvalidInputException(
                    "Height must be between 100 to 1000 pixels"
            );
        }

    }
}
