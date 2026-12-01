
package com.example.Qrgenerator.controller;

import com.example.Qrgenerator.service.QRCodeService;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.Mock;
import org.mockito.InjectMocks;
import org.mockito.junit.jupiter.MockitoExtension;

import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class QRCodeControllerTest {

    @Mock
    private QRCodeService qrCodeService;

    @InjectMocks
    private QRCodeController qrCodeController;

    @Test
    void testHello() {

        String response = qrCodeController.sayHello();

        assertEquals(
                "Welcome to QRCode Generator",
                response
        );
    }

    @Test
    void testGenerateQR() throws Exception {

        // Arrange
        byte[] mockImage = {1, 2, 3, 4};

        when(qrCodeService.GenerateQRCode(
                "Google", 300, 300
        )).thenReturn(mockImage);

        // Act
        ResponseEntity<byte[]> response =
                qrCodeController.generateQR(
                        "Google", 300, 300
                );

        // Assert
        assertEquals(
                HttpStatus.OK,
                response.getStatusCode()
        );

        assertEquals(
                MediaType.IMAGE_PNG,
                response.getHeaders().getContentType()
        );

        assertArrayEquals(
                mockImage,
                response.getBody()
        );

        verify(qrCodeService).GenerateQRCode(
                "Google", 300, 300
        );
    }

    @Test
    void testDownloadQR() throws Exception {

        // Arrange
        byte[] mockImage = {1, 2, 3, 4};

        when(qrCodeService.GenerateQRCode(
                "Google", 300, 300
        )).thenReturn(mockImage);

        // Act
        ResponseEntity<byte[]> response =
                qrCodeController.downloadQR(
                        "Google", 300, 300
                );

        // Assert
        assertEquals(
                HttpStatus.OK,
                response.getStatusCode()
        );

        assertEquals(
                MediaType.IMAGE_PNG,
                response.getHeaders().getContentType()
        );

        assertEquals(
                "attachment; filename=\"qrcode.png\"",
                response.getHeaders().getFirst(
                        HttpHeaders.CONTENT_DISPOSITION
                )
        );

        assertArrayEquals(
                mockImage,
                response.getBody()
        );

        verify(qrCodeService).GenerateQRCode(
                "Google", 300, 300
        );
    }
}
