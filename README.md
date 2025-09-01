# Pricing Service

**Hexagonal Architecture** | **Java 17** | **Spring Boot 3.5.4**

REST service that returns the applicable (unique) price for a product and brand on a given date.

## Technology Stack

- **Framework**: Spring Boot 3.5.4
- **Persistence**: Spring Data JPA + H2 (in-memory)
- **Validation**: Bean Validation
- **Documentation**: Springdoc OpenAPI
- **Quality**: Checkstyle + JaCoCo
- **Testing**: JUnit 5 + Mockito + MockMvc

## Architecture and Patterns

- **Hexagonal Architecture** (Ports & Adapters)
- **DDD** (Domain-Driven Design lightweight)
- **SOLID** principles
- **Clean Code**

## Requirements

- Java 17
- Maven 3.9+ (or use the wrapper `./mvnw`)
- cURL (for quick testing)

## How to Run

```bash
# Build + tests (unit + integration) + coverage + linter
./mvnw -B clean verify

# Start the application
./mvnw spring-boot:run
```

### Important URLs

- **Swagger UI**: http://localhost:8080/swagger-ui/index.html
- **H2 Console**: http://localhost:8080/h2-console
  - **JDBC URL**: `jdbc:h2:mem:ecommerce`
  - **User**: `sa` (no password)

## API Specification

### Endpoint

```
GET /api/v1/prices
```

### Query Parameters

| Name      | Type    | Required | Example             | Description                                   |
|-----------|---------|----------|---------------------|-----------------------------------------------|
| brandId   | integer | Yes      | 1                   | Brand identifier (1 = ZARA). @Positive       |
| productId | integer | Yes      | 35455               | Product identifier. @Positive                 |
| date      | string  | Yes      | 2020-06-14T16:00:00 | LocalDateTime ISO-8601 without timezone      |

### Response 200 - Example

```json
{
  "productId": 35455,
  "brandId": 1,
  "priceList": 2,
  "startDate": "2020-06-14T15:00:00",
  "endDate": "2020-06-14T18:30:00",
  "price": 25.45,
  "currency": "EUR"
}
```

### Error Codes

- **400 Bad Request**: Invalid or missing parameters (Bean Validation)
- **404 Not Found**: No applicable price for brandId + productId on date
- **500 Internal Server Error**: Unhandled error

> Managed with `@RestControllerAdvice` with clear client messages.

## Sample Data

Loaded at startup from `schema.sql` + `data.sql`.

### PRICES Table

| BRAND_ID | START_DATE          | END_DATE            | PRICE_LIST | PRODUCT_ID | PRIORITY | PRICE | CURR |
|----------|---------------------|---------------------|------------|------------|----------|-------|------|
| 1        | 2020-06-14 00:00:00 | 2020-12-31 23:59:59 | 1          | 35455      | 0        | 35.50 | EUR  |
| 1        | 2020-06-14 15:00:00 | 2020-06-14 18:30:00 | 2          | 35455      | 1        | 25.45 | EUR  |
| 1        | 2020-06-15 00:00:00 | 2020-06-15 11:00:00 | 3          | 35455      | 1        | 30.50 | EUR  |
| 1        | 2020-06-15 16:00:00 | 2020-12-31 23:59:59 | 4          | 35455      | 1        | 38.95 | EUR  |

**Business Rule**: If there is a price overlap on the date, apply the one with higher `priority` (and in case of tie, higher `priceList`).

## Test Cases (T1-T5)

| Case | Request                                                                     | priceList | price | startDate           | endDate             |
|------|-----------------------------------------------------------------------------|-----------|-------|---------------------|---------------------|
| T1   | `/api/v1/prices?brandId=1&productId=35455&date=2020-06-14T10:00:00`        | 1         | 35.50 | 2020-06-14T00:00:00 | 2020-12-31T23:59:59 |
| T2   | `/api/v1/prices?brandId=1&productId=35455&date=2020-06-14T16:00:00`        | 2         | 25.45 | 2020-06-14T15:00:00 | 2020-06-14T18:30:00 |
| T3   | `/api/v1/prices?brandId=1&productId=35455&date=2020-06-14T21:00:00`        | 1         | 35.50 | 2020-06-14T00:00:00 | 2020-12-31T23:59:59 |
| T4   | `/api/v1/prices?brandId=1&productId=35455&date=2020-06-15T10:00:00`        | 3         | 30.50 | 2020-06-15T00:00:00 | 2020-06-15T11:00:00 |
| T5   | `/api/v1/prices?brandId=1&productId=35455&date=2020-06-16T21:00:00`        | 4         | 38.95 | 2020-06-15T16:00:00 | 2020-12-31T23:59:59 |

### cURL Examples

```bash
# Test cases T1-T5
curl "http://localhost:8080/api/v1/prices?brandId=1&productId=35455&date=2020-06-14T10:00:00"
curl "http://localhost:8080/api/v1/prices?brandId=1&productId=35455&date=2020-06-14T16:00:00"
curl "http://localhost:8080/api/v1/prices?brandId=1&productId=35455&date=2020-06-14T21:00:00"
curl "http://localhost:8080/api/v1/prices?brandId=1&productId=35455&date=2020-06-15T10:00:00"
curl "http://localhost:8080/api/v1/prices?brandId=1&productId=35455&date=2020-06-16T21:00:00"

# Error examples
curl "http://localhost:8080/api/v1/prices?brandId=1&productId=35455"                       # 400
curl "http://localhost:8080/api/v1/prices?brandId=1&productId=35455&date=1999-01-01T00:00:00" # 404
```

## Hexagonal Architecture

### Layers and Responsibilities

#### Domain (DDD core)
- `Price` (domain model)
- `PriceRepositoryPort` (port)

#### Application
- `FindApplicablePriceUseCase` (use case) — doesn't know about JPA or web

#### Infrastructure
- **Persistence** (JPA/H2 Adapter): `PriceEntity`, `SpringDataPriceRepository`, `PriceRepositoryAdapter`
- **REST** (HTTP Adapter): `PriceController`, DTOs, `GlobalExceptionHandler`

### Applied Principles

- **Unidirectional dependency**: `infra → application → domain`
- **DIP** (Dependency Inversion): Application layer depends on domain port; concrete implementation (JPA) is injected from infrastructure
- **SRP** (Single Responsibility): Each class has a clear responsibility

## Code Quality

### SOLID Principles

- **SRP**: Controllers, use cases, mappers, repositories separated
- **OCP**: Support new data sources (another Adapter) without touching the use case
- **LSP**: No substitution violations, DTO/Entity don't expose broken contracts
- **ISP**: Minimal and specific repository port
- **DIP**: Application layer depends on abstractions (port) not on JPA

### Linting and Clean Code

- `maven-checkstyle-plugin` with basic rules
- Consistent naming (camelCase; expressive names)
- Executed in `verify` phase
- **0 violations** in build

## Testing and Coverage

### Test Types

- **Unit** (JUnit 5 + Mockito): Use case and mappings
- **Integration** (SpringBootTest + MockMvc/TestRestTemplate + H2): Real flow controller → use case → JPA → H2

### Coverage

- **JaCoCo**: See `target/site/jacoco/index.html`
- Price comparison with `BigDecimal` to avoid false negatives

### Testing Commands

```bash
./mvnw -B test          # unit tests
./mvnw -B verify        # + integration + checkstyle + jacoco
```

## Performance

### Optimized Indexes

```sql
-- Indexes on PRICES
(BRAND_ID, PRODUCT_ID, START_DATE, END_DATE)
(BRAND_ID, PRODUCT_ID, PRIORITY, PRICE_LIST)
```

### Efficient Query

- Filters by `brandId`, `productId`, and date range
- Orders by `priority` (desc) and `priceList` (desc)
- Gets only 1 result (top-1)
- Avoids fetching multiple unnecessary rows

## Error Handling

- **Validations** with Bean Validation (`@NotNull`, `@Positive`, `@DateTimeFormat`)
- **@RestControllerAdvice** unifies error format
- Clear messages with timestamp, path and validation details

---

**Clean architecture, maintainable code, robust testing**