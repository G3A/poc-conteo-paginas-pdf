package com.example.pdf.controller;

import com.example.pdf.service.PdfService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(PdfController.class)
class PdfControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private PdfService pdfService;

    @Test
    void testDescargarReporte() throws Exception {
        byte[] fakePdf = "%PDF-1.4 test".getBytes();
        when(pdfService.generarPdf()).thenReturn(fakePdf);

        mockMvc.perform(get("/api/pdf/reporte"))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_PDF))
                .andExpect(header().string("Content-Disposition", "attachment; filename=reporte.pdf"))
                .andExpect(content().bytes(fakePdf));
    }
}
