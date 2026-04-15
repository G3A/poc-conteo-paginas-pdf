package com.example.pdf.service;

import org.springframework.stereotype.Service;
import org.xhtmlrenderer.pdf.ITextRenderer;

import java.io.ByteArrayOutputStream;

@Service
public class PdfService {

    public byte[] generarPdf() {
        String html = buildHtml();

        try (ByteArrayOutputStream os = new ByteArrayOutputStream()) {
            ITextRenderer renderer = new ITextRenderer();
            renderer.setDocumentFromString(html);
            renderer.layout();
            renderer.createPDF(os);
            return os.toByteArray();
        } catch (Exception e) {
            throw new RuntimeException("Error al generar PDF", e);
        }
    }

    private String buildHtml() {
        return """
            <?xml version="1.0" encoding="UTF-8"?>
            <!DOCTYPE html PUBLIC "-//W3C//DTD XHTML 1.0 Strict//EN"
              "http://www.w3.org/TR/xhtml1/DTD/xhtml1-strict.dtd">
            <html xmlns="http://www.w3.org/1999/xhtml">
            <head>
                <style type="text/css">
                    /* ==============================
                       REGLA @page CON PIE DE PÁGINA
                       ============================== */
                    @page {
                        size: A4;
                        margin: 2cm 2cm 3cm 2cm; /* margen inferior más grande para el footer */

                        @bottom-right {
                            content: counter(page) " de " counter(pages);
                            font-family: Arial, Helvetica, sans-serif;
                            font-size: 9pt;
                            color: #555555;
                        }
                    }

                    /* ==============================
                       ESTILOS GENERALES DEL DOCUMENTO
                       ============================== */
                    body {
                        font-family: Arial, Helvetica, sans-serif;
                        font-size: 11pt;
                        color: #333333;
                        line-height: 1.5;
                    }

                    h1 {
                        color: #2c3e50;
                        border-bottom: 2px solid #2c3e50;
                        padding-bottom: 5px;
                    }

                    h2 {
                        color: #34495e;
                        margin-top: 20px;
                    }

                    table {
                        width: 100%%;
                        border-collapse: collapse;
                        margin-top: 10px;
                    }

                    th, td {
                        border: 1px solid #cccccc;
                        padding: 8px;
                        text-align: left;
                    }

                    th {
                        background-color: #2c3e50;
                        color: white;
                    }

                    tr:nth-child(even) {
                        background-color: #f2f2f2;
                    }

                    .page-break {
                        page-break-before: always;
                    }
                </style>
            </head>
            <body>

                <!-- ====== PÁGINA 1 ====== -->
                <h1>Reporte de Ventas - 2024</h1>
                <p>Este es un documento de ejemplo que demuestra el uso de
                   pie de página con numeración "N de M" alineado a la derecha.</p>

                <h2>Resumen Ejecutivo</h2>
                <p>Lorem ipsum dolor sit amet, consectetur adipiscing elit.
                   Sed do eiusmod tempor incididunt ut labore et dolore magna aliqua.
                   Ut enim ad minim veniam, quis nostrud exercitation ullamco laboris.</p>

                <table>
                    <thead>
                        <tr>
                            <th>Producto</th>
                            <th>Cantidad</th>
                            <th>Precio Unit.</th>
                            <th>Total</th>
                        </tr>
                    </thead>
                    <tbody>
                        <tr><td>Laptop HP</td><td>150</td><td>$1,200</td><td>$180,000</td></tr>
                        <tr><td>Monitor Dell</td><td>300</td><td>$450</td><td>$135,000</td></tr>
                        <tr><td>Teclado Mecánico</td><td>500</td><td>$85</td><td>$42,500</td></tr>
                        <tr><td>Mouse Ergonómico</td><td>450</td><td>$45</td><td>$20,250</td></tr>
                        <tr><td>Webcam HD</td><td>200</td><td>$120</td><td>$24,000</td></tr>
                    </tbody>
                </table>

                <!-- ====== PÁGINA 2 ====== -->
                <div class="page-break"></div>
                <h2>Detalle por Región</h2>
                <p>Análisis detallado del rendimiento de ventas por región geográfica
                   durante el período fiscal 2024.</p>

                <table>
                    <thead>
                        <tr>
                            <th>Región</th>
                            <th>Ventas Q1</th>
                            <th>Ventas Q2</th>
                            <th>Ventas Q3</th>
                            <th>Ventas Q4</th>
                        </tr>
                    </thead>
                    <tbody>
                        <tr><td>Norte</td><td>$45,000</td><td>$52,000</td><td>$48,000</td><td>$61,000</td></tr>
                        <tr><td>Sur</td><td>$38,000</td><td>$41,000</td><td>$39,500</td><td>$55,000</td></tr>
                        <tr><td>Este</td><td>$62,000</td><td>$58,000</td><td>$65,000</td><td>$72,000</td></tr>
                        <tr><td>Oeste</td><td>$55,000</td><td>$60,000</td><td>$57,000</td><td>$68,000</td></tr>
                        <tr><td>Centro</td><td>$70,000</td><td>$75,000</td><td>$72,000</td><td>$80,000</td></tr>
                    </tbody>
                </table>

                <!-- ====== PÁGINA 3 ====== -->
                <div class="page-break"></div>
                <h2>Conclusiones</h2>
                <p>Se observa un crecimiento sostenido en todas las regiones,
                   con un incremento promedio del 15%% respecto al año anterior.</p>
                <p>Se recomienda reforzar la estrategia comercial en la región Sur,
                   que presenta el menor rendimiento relativo.</p>

            </body>
            </html>
            """;
    }
}
