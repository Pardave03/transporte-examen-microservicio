# Transporte: examen de microservicios

Sistema de reservas de transporte construido con microservicios Spring Boot. Permite registrar clientes y destinos, programar viajes, reservar asientos y autenticar a los usuarios con JWT. Todas las llamadas externas pasan por un API Gateway.

## Tecnologías

- Java 17
- Spring Boot (3.2.5 en `ms-destino/pom.xml`) con Spring Cloud (Config Server, Gateway y registro de servicios)
- Spring Security y JWT (`jjwt`) en `ms-seguridad`
- PostgreSQL 16 (un contenedor por microservicio con datos)
- Docker Compose
- Maven

## Servicios

| Módulo | Puerto | Función |
| --- | --- | --- |
| `ms-lib-config-server` | 8888 | Configuración centralizada (`config-repo/`) |
| `ms-lib-registry-server` | 8761 | Registro de servicios |
| `ms-lib-api-gateway` | 8080 | Punto de entrada único |
| `ms-seguridad` | 8084 | Login, registro y validación de tokens JWT |
| `ms-reserva` | 8081 | Reservas (`/api/reservas`) |
| `ms-cliente` | 8082 | Clientes (`/api/clientes`) |
| `ms-programacion` | 8083 | Programación de viajes (`/api/programaciones`) |
| `ms-destino` | 8085 | Destinos (`/api/destinos`) |

## Estructura de carpetas

```text
transporte-examen-microservicio/
├── pom.xml                  # Proyecto padre con los módulos
├── docker-compose.yml       # Bases de datos PostgreSQL por servicio
├── config-repo/             # Configuración externa de cada servicio
├── ms-lib-config-server/
├── ms-lib-registry-server/
├── ms-lib-api-gateway/
├── ms-seguridad/
├── ms-reserva/
├── ms-cliente/
├── ms-programacion/
└── ms-destino/
```

## Requisitos

- JDK 17
- Maven
- Docker y Docker Compose

## Variables de entorno

No se han identificado variables de entorno en el código: la configuración de bases de datos y servicios está en `docker-compose.yml`, `application.yml` y `config-repo/`. Por completar: mover las credenciales de PostgreSQL y la clave JWT a variables de entorno.

## Cómo ejecutarlo

1. Levantar las bases de datos:

   ```bash
   docker compose up -d
   ```

2. Compilar el proyecto:

   ```bash
   mvn clean install
   ```

3. Arrancar en este orden: `ms-lib-config-server`, `ms-lib-registry-server`, `ms-lib-api-gateway` y después los microservicios de negocio (`ms-seguridad`, `ms-cliente`, `ms-destino`, `ms-programacion`, `ms-reserva`). Por ejemplo:

   ```bash
   mvn -pl ms-lib-config-server spring-boot:run
   ```

El gateway queda disponible en `http://localhost:8080`.

## Endpoints principales (vía gateway)

| Ruta | Métodos |
| --- | --- |
| `/auth/login`, `/auth/register`, `/auth/validar` | POST, POST, GET |
| `/api/clientes` y `/api/clientes/{codCli}` | GET, POST |
| `/api/destinos` y `/api/destinos/{codDest}` | GET, POST |
| `/api/programaciones` y `/api/programaciones/{idProg}` | GET, POST |
| `/api/reservas` y `/api/reservas/{nroReser}` | GET, POST, PUT, DELETE |

## Autor

**Pardave03**
