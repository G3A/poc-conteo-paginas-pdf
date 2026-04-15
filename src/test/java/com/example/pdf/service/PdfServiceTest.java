package com.example.pdf.service;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class PdfServiceTest {

    @Autowired
    private PdfService pdfService;

    @Test
    void testGenerarPdf() {
        byte[] pdf = pdfService.generarPdf();
        
        assertNotNull(pdf);
        assertTrue(pdf.length > 0);
        // PDF files start with %PDF
        assertTrue(new String(pdf).startsWith("%PDF"), "Should be a valid PDF file");
    }
}
