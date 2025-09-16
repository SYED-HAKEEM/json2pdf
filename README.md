# JSON to PDF Converter

A Spring Boot application that converts JSON data into filled PDF forms for IRS tax schedules. This service provides a REST API to populate tax form schedules (A through F) with data from JSON payloads.

## 🚀 Features

- **Multi-Schedule Support**: Handles IRS tax form schedules A, B, C, D, E, and F
- **REST API**: Simple HTTP endpoint for PDF form filling
- **JSON to PDF Conversion**: Takes structured JSON data and populates corresponding PDF form fields
- **Spring Boot**: Built with Spring Boot 3.5.5 for modern enterprise standards
- **PDF Processing**: Uses iText7 and Apache PDFBox for robust PDF manipulation
- **Configurable Paths**: File paths are configurable through application properties

## 📋 Supported Schedule Types

| Type  | Description | Form |
|-------|-------------|------|
| `schA` | Schedule A - Itemized Deductions | f1040sa.pdf |
| `schB` | Schedule B - Interest and Ordinary Dividends | f1040sb.pdf |
| `schC` | Schedule C - Profit or Loss from Business | f1040sc.pdf |
| `schD` | Schedule D - Capital Gains and Losses | f1040sd.pdf |
| `schE` | Schedule E - Rental Income and Expenses | f1040se.pdf |
| `schF` | Schedule F - Profit or Loss from Farming | f1040sf.pdf |

## 🛠️ Technology Stack

- **Java 21** - Latest LTS version
- **Spring Boot 3.5.5** - Enterprise application framework
- **Spring Web** - REST API capabilities
- **iText7** - PDF creation and manipulation
- **Apache PDFBox** - PDF document processing
- **Lombok** - Reduces boilerplate code
- **Gson** - JSON processing
- **Gradle** - Build automation

## 🏗️ Prerequisites

- Java 21 or higher
- Gradle 7.0+ (or use the included Gradle wrapper)
- IRS PDF forms placed in the configured input paths

## 🚀 Getting Started

### 1. Clone the Repository

```bash
git clone <repository-url>
cd json2pdf
```

### 2. Configure Application Properties

Update `src/main/resources/application.yaml` with your PDF file paths:

```yaml
schedule:
  a:
    input-path: /path/to/f1040sa.pdf
    output-path: /path/to/f1040sa-filled.pdf
  b:
    input-path: /path/to/f1040sb.pdf
    output-path: /path/to/f1040sb-filled.pdf
  # ... configure other schedules
```

### 3. Build the Application

```bash
./gradlew build
```

### 4. Run the Application

```bash
./gradlew bootRun
```

The application will start on `http://localhost:8080/json-pdf`

## 📖 API Usage

### Fill PDF Form

**Endpoint:** `POST /json-pdf/fill-pdf/type/{type}`

**Parameters:**
- `{type}` - Schedule type (schA, schB, schC, schD, schE, schF)

**Request Body:** Array of JSON objects containing form field data

**Example:**

```bash
curl -X POST http://localhost:8080/json-pdf/fill-pdf/type/schA \
  -H "Content-Type: application/json" \
  -d '[
    {
      "name": "John Doe",
      "ssn": "123-45-6789",
      "medicalExpenses": "5000.00",
      "stateAndLocalIncomeTax": "2500.00"
    }
  ]'
```

**Response:**
```json
{
  "status": "success"
}
```

### Error Response
```json
{
  "status": "error"
}
```

## 🏗️ Project Structure

```
src/main/java/com/syed/json2pdf/
├── JsonPdfApplication.java          # Main Spring Boot application
├── controller/
│   └── Json2PdfController.java      # REST API controller
├── forms/                           # Form data models
│   ├── scheduleA/
│   ├── scheduleB/
│   ├── scheduleC/
│   ├── scheduleD/
│   ├── scheduleE/
│   └── scheduleF/
├── formservices/                    # PDF processing services
│   ├── scheduleA/
│   ├── scheduleB/
│   ├── scheduleC/
│   ├── scheduleD/
│   ├── scheduleE/
│   ├── scheduleF/
│   └── schedules/
│       └── ScheduleService.java     # Main service orchestrator
├── config/
│   └── BeanConfig.java             # Spring configuration
└── utils/
    └── CommonUtils.java            # Utility functions
```

## 🔧 Configuration

### Application Properties

Key configuration options in `application.yaml`:

```yaml
server:
  port: 8080
  servlet:
    context-path: /json-pdf

spring:
  application:
    name: Json- Pdf

logging:
  level:
    com.syed.json2pdf: debug
```

### PDF File Paths

Configure input and output paths for each schedule type:

```yaml
schedule:
  a:
    input-path: path/to/input/f1040sa.pdf
    output-path: path/to/output/f1040sa-filled.pdf
```

## 🧪 Testing

Run the test suite:

```bash
./gradlew test
```

## 📝 Development

### Adding New Schedule Types

1. Create a new form model in `forms/schedule{X}/`
2. Implement field location service in `formservices/schedule{X}/`
3. Implement form filling service in `formservices/schedule{X}/`
4. Update `ScheduleService.java` to include the new schedule type
5. Add configuration for input/output paths

### Building

```bash
# Clean build
./gradlew clean build

# Build without tests
./gradlew build -x test

# Create executable JAR
./gradlew bootJar
```

## 🐳 Docker Support

Create a `Dockerfile`:

```dockerfile
FROM openjdk:21-jdk-slim
COPY build/libs/*.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "/app.jar"]
```

Build and run:

```bash
docker build -t json2pdf .
docker run -p 8080:8080 json2pdf
```

## 📋 Health Check

The application includes Spring Boot Actuator for monitoring:

```bash
# Health check
curl http://localhost:8080/json-pdf/actuator/health

# Application info
curl http://localhost:8080/json-pdf/actuator/info
```

## 🤝 Contributing

1. Fork the repository
2. Create a feature branch (`git checkout -b feature/new-schedule`)
3. Commit your changes (`git commit -am 'Add new schedule support'`)
4. Push to the branch (`git push origin feature/new-schedule`)
5. Create a Pull Request

## 📄 License

This project is licensed under the MIT License - see the LICENSE file for details.

## ⚠️ Important Notes

- Ensure you have the proper IRS PDF forms in the configured input paths
- The application expects specific field names in the PDF forms
- Output files will be created in the configured output paths
- Make sure the application has read/write permissions for the configured directories

## 🐛 Troubleshooting

### Common Issues

1. **File Not Found**: Verify PDF file paths in `application.yaml`
2. **Permission Denied**: Check file system permissions for input/output directories
3. **PDF Field Not Found**: Ensure PDF forms have the expected field names
4. **Type Not Supported**: Use only supported schedule types: schA, schB, schC, schD, schE, schF

### Logging

Enable debug logging for troubleshooting:

```yaml
logging:
  level:
    com.syed.json2pdf: debug
```

## 📞 Support

For support and questions, please create an issue in the repository.

---

Built with ❤️ using Spring Boot and Java 21
