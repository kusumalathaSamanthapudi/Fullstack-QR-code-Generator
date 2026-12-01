package com.example.Qrgenerator.controller;


import com.example.Qrgenerator.service.QRCodeService;
import com.google.zxing.WriterException;
import org.springframework.boot.tomcat.RemoteIp;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.io.IOException;

import static java.awt.SystemColor.text;

@RestController

public class QRCodeController {
    private final QRCodeService qrCodeService;

    public QRCodeController(QRCodeService qrCodeService) {
        this.qrCodeService = qrCodeService;
    }

    @GetMapping("/hello")
    public String sayHello() {
        return "Welcome to QRCode Generator";
    }

    @GetMapping(value = "/generate", produces = "image/png")
    public ResponseEntity<byte[]> generateQR(@RequestParam("text") String text,
                                             @RequestParam(value = "width", defaultValue = "300") int width,
                                             @RequestParam(value = "height", defaultValue = "300") int height
    ) throws WriterException, IOException {

        byte[] qrCode = qrCodeService.GenerateQRCode(
                text, width, height
        );

        return ResponseEntity.ok()
                .contentType(MediaType.IMAGE_PNG)
                .body(qrCode);
    }

    @GetMapping(value = "/download", produces = "imapge/png")
    public ResponseEntity<byte[]> downloadQR(@RequestParam("text") String text,
                                             @RequestParam(value = "width", defaultValue = "300") int width,
                                             @RequestParam(value = "Height", defaultValue = "300") int height
    ) throws WriterException, IOException {
        byte[] qrcode = qrCodeService.GenerateQRCode(text, width, height);
          return ResponseEntity.ok()
                  .contentType(MediaType.IMAGE_PNG)
                  .header(HttpHeaders.CONTENT_DISPOSITION,
                          "attachment; filename=\"qrcode.png\""
                  )
                  .body(qrcode);

    }
}




