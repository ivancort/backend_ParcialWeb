# TorneoHub — Backend (Spring Boot)

Sistema de gestión de torneos y equipos deportivos — Parcial Final.

## Tecnologías

- Java 17
- Spring Boot 3.2.5
- Spring Data JPA
- PostgreSQL
- Lombok
- ModelMapper
- Maven

## Estructura del proyecto

```
src/main/java/com/edu/javeriana/backend/
├── BackendApplication.java         # Clase principal
├── config/
│   ├── CorsConfig.java             # Configuración CORS (permite frontend)
│   └── ModelMapperConfig.java      # Bean de ModelMapper
├── controller/
│   └── TorneoController.java       # REST Controller de Torneo (CRUD completo)
├── dto/
│   └── TorneoDTO.java              # DTO para Torneo
├── exception/
│   ├── ResourceNotFoundException.java
│   └── GlobalExceptionHandler.java # Manejo global de errores
├── model/
│   ├── Torneo.java                 # Entidad padre (OneToMany → Equipo)
│   └── Equipo.java                 # Entidad hija (ManyToOne → Torneo)
├── repository/
│   ├── TorneoRepository.java
│   └── EquipoRepository.java
└── service/
    ├── TorneoService.java
    └── interfaces/
        └── ITorneoService.java
```

## Modelo ER

```
Torneo (1) ——— (N) Equipo
```

| Torneo | Equipo |
|--------|--------|
| id (PK) | id (PK) |
| nombre | nombre |
| deporte | entrenador |
| fechaInicio | categoria |
| ciudad | torneo_id (FK) |

## Endpoints REST — Torneo

| Método | Endpoint | Descripción |
|--------|----------|-------------|
| POST | `/api/torneos` | Crear nuevo torneo |
| GET | `/api/torneos` | Listar todos los torneos |
| GET | `/api/torneos/{id}` | Obtener torneo por ID |
| PUT | `/api/torneos/{id}` | Actualizar torneo |
| DELETE | `/api/torneos/{id}` | Eliminar torneo |

## Configuración de Base de Datos

En `src/main/resources/application.properties`:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/torneos_db
spring.datasource.username=postgres
spring.datasource.password=postgres
```

### Crear la base de datos PostgreSQL

```sql
CREATE DATABASE torneos_db;
```

## Ejecutar el proyecto

```bash
# Usando Maven Wrapper
./mvnw spring-boot:run

# O con el JAR generado
java -jar target/backend-0.0.1-SNAPSHOT.jar
```

El servidor arranca en `http://localhost:8080`

## Ejemplo de petición

```json
POST /api/torneos
Content-Type: application/json

{
  "nombre": "Copa América 2025",
  "deporte": "Fútbol",
  "fechaInicio": "2025-06-14",
  "ciudad": "Bogotá"
}
```
