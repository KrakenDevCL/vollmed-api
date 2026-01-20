# 🏥 API Voll.med

![Java](https://img.shields.io/badge/Java-17-orange?style=for-the-badge&logo=java)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-3.3.9-green?style=for-the-badge&logo=spring-boot)
![MySQL](https://img.shields.io/badge/MySQL-8.0-blue?style=for-the-badge&logo=mysql)
![Swagger](https://img.shields.io/badge/Swagger-UI-85EA2D?style=for-the-badge&logo=swagger)
![Status](https://img.shields.io/badge/Status-Terminado-brightgreen?style=for-the-badge)

> API REST completa para la gestión de una clínica médica, incluyendo médicos, pacientes y reserva de consultas.

## � Descripción

**Voll.med API** es una aplicación backend robusta construida con las mejores prácticas de **Spring Boot**. Su objetivo es administrar el flujo de trabajo de una clínica médica, permitiendo:

- 👨‍⚕️ **Doctores**: Registro, actualización y listado.
- 😷 **Pacientes**: Gestión completa de información.
- 📅 **Consultas**: Sistema inteligente de reserva de citas con validaciones de negocio.
- 🔒 **Seguridad**: Autenticación Stateless con JWT.

## 🛠️ Stack Tecnológico

Proyecto creado con:

- **Java 17** - Lenguaje principal.
- **Spring Boot 3** - Framework backend.
- **Spring Data JPA** - Persistencia de datos.
- **MySQL** - Base de datos relacional.
- **Flyway** - Control de versiones de base de datos.
- **Lombok** - Reducción de código boilerplate.
- **Spring Security + JWT** - Seguridad y autorización.
- **SpringDoc OpenAPI** - Documentación interactiva.
- **Maven** - Gestión de dependencias.

## 🚀 Comenzando

### Prerrequisitos

- Java JDK 17
- Maven (o usar el wrapper incluido)
- MySQL

### � Instalación

1.  **Clonar el repositorio**

    ```bash
    git clone https://github.com/KrakenDevCL/api-voll-med.git
    cd api-voll-med
    ```

2.  **Configurar Variables de Entorno**
    Crea las variables en tu sistema o edita `application.properties`:
    - `DATASOURCE_URL`: url de conexión a MySQL
    - `DATASOURCE_USERNAME`: usuario db
    - `DATASOURCE_PASSWORD`: password db
    - `JWT_SECRET`: secreto para firma de tokens

3.  **Ejecutar Migraciones y App**
    ```bash
    ./mvnw spring-boot:run
    ```

## 🧪 Ejecutando las Pruebas

El sistema cuenta con pruebas automatizadas para garantizar la integridad de las reservas.

```bash
./mvnw clean test
```

## 📦 Despliegue

Para generar el artefacto de producción:

```bash
./mvnw clean package -DskipTests
java -jar target/api-0.0.1-SNAPSHOT.jar
```

## � Documentación API

Explora y prueba los endpoints directamente desde tu navegador:

🔗 **[Swagger UI](http://localhost:8080/swagger-ui.html)**

---

Desarrollado con ❤️ por **[KrakenDevCL](https://github.com/KrakenDevCL)**
