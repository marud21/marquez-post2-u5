# Biblioteca API — Post-Contenido 2

API REST con Spring Boot que aplica **DTOs**, **manejo global de errores** con `@ControllerAdvice` y **documentación Swagger UI** mediante SpringDoc OpenAPI.

## Arquitectura

```
com.universidad.patrones/
├── model/          Entity JPA (Libro)
├── repository/     Patrón Repository (LibroRepository)
├── service/        Lógica de negocio (LibroService)
├── dto/            Contrato público de la API (LibroRequestDTO, LibroResponseDTO)
├── mapper/         Conversión Entity ↔ DTO (LibroMapper)
├── exception/      Manejo global de errores (GlobalExceptionHandler)
├── controller/     Endpoints REST v1 y v2
└── config/         Configuración de OpenAPI
```

## Dependencias

- Java 17
- Spring Boot 3.2.5
- Spring Data JPA + Hibernate
- H2 Database (embebida)
- Lombok
- Spring Validation
- SpringDoc OpenAPI 2.3.0

## Cómo ejecutar

```bash
mvn spring-boot:run
```

La aplicación arranca en `http://localhost:8080`.

## Endpoints disponibles

### v1 — entidad directa (`/api/libros`)

| Método | Ruta | Descripción |
|--------|------|-------------|
| GET | `/api/libros` | Listar todos |
| GET | `/api/libros/{id}` | Obtener por ID |
| POST | `/api/libros` | Crear libro |
| PUT | `/api/libros/{id}` | Actualizar libro |
| DELETE | `/api/libros/{id}` | Eliminar libro |
| GET | `/api/libros/buscar?q=palabra` | Buscar por título |

### v2 — con DTOs (`/api/v2/libros`)

| Método | Ruta | Descripción |
|--------|------|-------------|
| GET | `/api/v2/libros` | Listar todos (DTO) |
| GET | `/api/v2/libros/{id}` | Obtener por ID (DTO) |
| POST | `/api/v2/libros` | Crear libro (DTO) |
| PUT | `/api/v2/libros/{id}` | Actualizar libro (DTO) |
| DELETE | `/api/v2/libros/{id}` | Eliminar libro |
| GET | `/api/v2/libros/buscar?q=palabra` | Buscar por título (DTO) |

## Documentación Swagger UI

Accesible en: `http://localhost:8080/swagger-ui.html`

Spec OpenAPI en: `http://localhost:8080/api-docs`

## Consola H2

Accesible en: `http://localhost:8080/h2-console`

- JDBC URL: `jdbc:h2:mem:biblioteca_db`
- Usuario: `sa`
- Contraseña: *(vacío)*

## Manejo de errores

| Código | Causa |
|--------|-------|
| 400 | ISBN duplicado o campos inválidos (`@Valid`) |
| 404 | Libro no encontrado por ID |

Ejemplo de respuesta 404:
```json
{ "error": "Libro no encontrado: 999" }
```

Ejemplo de respuesta 400 (validación):
```json
{ "errores": ["titulo: El título es obligatorio"] }
```

## Ejemplo de uso

```bash
# Crear libro (v2 con DTO)
curl -X POST http://localhost:8080/api/v2/libros \
  -H "Content-Type: application/json" \
  -d '{"titulo":"Refactoring","autor":"Martin Fowler","isbn":"978-0201485677","anioPublicacion":1999}'

# Listar todos
curl http://localhost:8080/api/v2/libros

# Buscar por palabra
curl "http://localhost:8080/api/v2/libros/buscar?q=Refactoring"

# Eliminar
curl -X DELETE http://localhost:8080/api/v2/libros/1
```
