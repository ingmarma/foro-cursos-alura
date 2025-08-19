# FORO CURSOS ALURA

![Licencia](https://img.shields.io/badge/license-MIT-blue.svg)

Una API RESTful para un foro de discusión, construida con Spring Boot 3, Java y JPA. Esta aplicación permite a los usuarios registrarse, autenticarse y gestionar tópicos y respuestas.

## 🚀 Características

-   **Autenticación segura**: Autenticación de usuarios con JSON Web Tokens (JWT).
-   **CRUD de tópicos**: Crear, leer, actualizar y eliminar tópicos.
-   **CRUD de respuestas**: Gestión de respuestas a los tópicos.
-   **Validación de datos**: Verificación de datos de entrada para garantizar la integridad de la información.
-   **Paginación y ordenamiento**: Listado eficiente de tópicos con soporte para paginación y ordenamiento.
-   **Autorización**: Solo los autores pueden modificar o eliminar sus propios tópicos.
-   **Documentación de la API**: Documentación interactiva generada con Swagger UI (SpringDoc).

## 🛠️ Tecnologías

-   **Java 23**
-   **Spring Boot 3.5.4**
-   **Maven**
-   **Spring Security**: Para autenticación y autorización.
-   **Spring Data JPA**: Para la capa de persistencia.
-   **MySQL**: Base de datos relacional.
-   **Lombok**: Para reducir el código boilerplate.
-   **JWT (java-jwt)**: Para la generación y validación de tokens.
-   **Flyway** (opcional): Para la gestión de migraciones de la base de datos.
-   **SpringDoc OpenAPI**: Para la documentación de la API.

## 📋 Requisitos

-   Java 23 o superior
-   Maven
-   MySQL

## ⚙️ Configuración del proyecto

1.  **Clonar el repositorio:**
    ```bash
    git clone [https://www.youtube.com/watch?v=3GymExBkKjE](https://www.youtube.com/watch?v=3GymExBkKjE)
    ```
2.  **Configurar la base de datos:**
    Crea una base de datos en MySQL llamada `foro-cursos`.
    Actualiza el archivo `src/main/resources/application.properties` con tus credenciales de MySQL:
    ```properties
    spring.datasource.url=jdbc:mysql://localhost:3306/foro-cursos
    spring.datasource.username=[tu_usuario]
    spring.datasource.password=[tu_contraseña]
    ```
3.  **Ejecutar la aplicación:**
    Puedes ejecutar la aplicación desde tu IDE o usando Maven:
    ```bash
    mvn spring-boot:run
    ```

## 🌐 Endpoints de la API

Una vez que la aplicación esté en marcha, puedes acceder a la documentación interactiva en:

`http://localhost:8080/swagger-ui.html`

Aquí tienes un resumen de los principales endpoints:

-   `POST /login`: Autentica un usuario y devuelve un token JWT.
-   `POST /usuarios`: Registra un nuevo usuario.
-   `POST /topicos`: Crea un nuevo tópico (requiere autenticación).
-   `GET /topicos`: Lista todos los tópicos (con paginación y ordenamiento).
-   `GET /topicos/{id}`: Obtiene los detalles de un tópico por ID.
-   `PUT /topicos/{id}`: Actualiza un tópico (solo el autor, requiere autenticación).
-   `DELETE /topicos/{id}`: Elimina un tópico (solo el autor, requiere autenticación).

## 📄 Licencia

Este proyecto está bajo la Licencia MIT.
