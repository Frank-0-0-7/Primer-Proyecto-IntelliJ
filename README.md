# Primer-Proyecto-IntelliJ

# Spring Boot API - Gestión de Usuarios

Este proyecto es una implementación de una API REST técnica y profesional utilizando **Spring Boot 4**, siguiendo una arquitectura de diseño en capas (N-Tier Architecture) y persistencia de datos con **JPA/Hibernate**.

## 🚀 Tecnologías y Herramientas
* **Java 17** & **Spring Boot 4.0.6**
* **Spring Data JPA**: Gestión de persistencia.
* **H2 Database**: Base de datos en memoria para desarrollo.
* **IntelliJ HTTP Client**: Herramienta de testing integrada.
* **Maven**: Gestión de dependencias y construcción.

## 🏗️ Arquitectura del Proyecto
La solución se organiza en capas para garantizar la separación de responsabilidades:

*   **Controller**: Expone los endpoints REST y gestiona las peticiones HTTP.
*   **Service**: Contiene la lógica de negocio y mediación entre capas.
*   **Repository**: Abstracción de acceso a datos mediante `JpaRepository`.
*   **Model**: Definición de la entidad `User` con mapeo objeto-relacional (ORM).

## 🛠️ Endpoints Principales
| Método | Endpoint | Descripción |
| :--- | :--- | :--- |
| **GET** | `/api/users` | Obtener lista completa de usuarios (Status 200). |
| **GET** | `/api/users/{id}` | Obtener detalle de usuario por ID. |
| **POST** | `/api/users` | Crear un nuevo usuario (Status 201). |

## 🧪 Pruebas de Funcionamiento
El correcto funcionamiento de la API ha sido validado mediante peticiones HTTP, documentando los códigos de respuesta exitosos:

```bash
# Ejemplo de creación (POST)
curl -X POST -H "Content-Type: application/json" -d '{"name":"John Doe","email":"john@example.com"}' http://localhost:8080/api/users