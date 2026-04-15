# PoC - Conteo de Páginas PDF

Proof of Concept para generación de PDF con numeración de páginas "N de M" usando Flying Saucer PDF (OpenPDF) y Spring Boot 3.5.6.

## Tecnologías

- **Java 21**
- **Spring Boot 3.5.6**
- **Flying Saucer PDF 9.4.0** (relocated to `flying-saucer-pdf`)

## Cómo ejecutar

```bash
mvn spring-boot:run
```

## Cómo probar

Una vez iniciada la aplicación, accede a:

```
http://localhost:8080/api/pdf/reporte
```

Esto descargará un PDF de 3 páginas con numeración "1 de 3", "2 de 3", "3 de 3" en el pie de página.

## Estructura del proyecto

```
src/
├── main/
│   ├── java/
│   │   └── com/example/pdf/
│   │       ├── PdfApplication.java          # Clase principal
│   │       ├── controller/
│   │       │   └── PdfController.java       # Endpoint REST
│   │       └── service/
│   │           └── PdfService.java          # Lógica de generación de PDF
│   └── resources/
│       └── application.properties           # Configuración
└── test/
    └── java/
        └── com/example/pdf/
            ├── controller/
            │   └── PdfControllerTest.java   # Test del controller
            └── service/
                └── PdfServiceTest.java      # Test del servicio
```

## Características del PDF

- Formato A4
- Pie de página con numeración "N de M" alineado a la derecha
- Saltos de página manuales
- Tablas estilizadas
- Encabezados con colores

## CSS Clave

La numeración se logra con CSS Paged Media:

```css
@page {
    size: A4;
    margin: 2cm 2cm 3cm 2cm;

    @bottom-right {
        content: counter(page) " de " counter(pages);
        font-family: Arial, Helvetica, sans-serif;
        font-size: 9pt;
        color: #555555;
    }
}
```

## Tests

```bash
mvn test
```
