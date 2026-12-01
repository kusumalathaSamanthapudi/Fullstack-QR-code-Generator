
package com.example.Qrgenerator.service;

import com.example.Qrgenerator.exception.InvalidInputException;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class QRCodeServiceTest {

    private QRCodeService qrCodeService;

    @BeforeEach
    void setUp() {
        qrCodeService = new QRCodeService();
    }

    @Test
    void testGenerateQRCode() throws Exception {

        byte[] result = qrCodeService.GenerateQRCode(
                "Google", 300, 300
        );

        assertNotNull(result);
        assertTrue(result.length > 0);
    }

    @Test
    void testEmptyText() {

        assertThrows(
                InvalidInputException.class,
                () -> qrCodeService.GenerateQRCode("", 300, 300)
        );
    }

    @Test
    void testInvalidWidth() {

        assertThrows(
                InvalidInputException.class,
                () -> qrCodeService.GenerateQRCode("Google", 1001, 300)
        );
    }

    @Test
    void testInvalidHeight() {

        assertThrows(
                InvalidInputException.class,
                () -> qrCodeService.GenerateQRCode("Google", 300, -100)
        );
    }

    @Test
    void testBlankText() {

        assertThrows(
                InvalidInputException.class,
                () -> qrCodeService.GenerateQRCode("   ", 300, 300)
        );
    }

    @Test
    void testNullText() {

        assertThrows(
                InvalidInputException.class,
                () -> qrCodeService.GenerateQRCode(null, 300, 300)
        );
    }

    @Test
    void testLongText() {

        String text = "A".repeat(501);

        assertThrows(
                InvalidInputException.class,
                () -> qrCodeService.GenerateQRCode(text, 300, 300)
        );
    }
}
