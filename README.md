# 🚛 Sistema de Gestión Vehicular (Microservicios)

Backend distribuido desarrollado en **Java & Spring Boot** para la gestión de una flota de vehículos, pruebas de manejo y notificaciones.
Este proyecto implementa una arquitectura de **Microservicios** orquestada por un **API Gateway** centralizado, con seguridad basada en estándares modernos (OAuth2).

## 🏗️ Arquitectura del Sistema

El sistema está dividido en 3 servicios desacoplados:

1.  **🛡️ API Gateway:**
    * Punto de entrada único al sistema.
    * Enrutamiento inteligente de peticiones.
    * **Seguridad:** Validación de tokens JWT integrados con **Keycloak**.

2.  **🚗 API Pruebas (Core):**
    * Gestión de Vehículos, Marcas y Modelos.
    * Control de Pruebas de Manejo y Posicionamiento GPS.
    * Lógica de **Geolocalización** para validación de zonas restringidas y cálculo de kilometraje.
    * Generación de reportes de incidentes.

3.  **🔔 API Notificaciones:**
    * Servicio reactivo para el envío de alertas y promociones a los interesados.

## 🛠️ Stack Tecnológico

* **Lenguaje:** Java 17
* **Framework:** Spring Boot 3 (Web, Security, Data JPA)
* **Seguridad:** OAuth2 / OIDC con Keycloak
* **Base de Datos:** SQLite (Persistencia liviana para portabilidad)
* **Arquitectura:** REST Microservices + API Gateway

## 📊 Diseño de Datos
El modelo de datos relacional incluye entidades clave como `Vehiculos`, `Posiciones` (lat/lon), `Interesados` y `Pruebas`.


## 🚀 Instalación y Ejecución

El proyecto está configurado como un monorepo. Se requiere Java 17 y Maven.

1.  **Clonar el repositorio:**
    ```bash
    git clone [https://github.com/franarteta/microservicios-gestion-vehicular.git](https://github.com/franarteta/microservicios-gestion-vehicular.git)
    ```

2.  **Configuración de Keycloak:**
    * Se requiere una instancia de Keycloak corriendo localmente (puerto 8081 por defecto).
    * Importar el `realm-export.json` (si está disponible) o configurar el cliente `api-gateway`.

3.  **Levantar los servicios (en orden):**
    ```bash
    # 1. API Gateway
    cd api_gateway && mvn spring-boot:run
    
    # 2. API Pruebas
    cd ../api-pruebas && mvn spring-boot:run

    # 3. API Notificaciones
    cd ../api-notificaciones && mvn spring-boot:run
    ```

## 🔒 Seguridad y Roles
El sistema implementa control de acceso basado en roles (RBAC) mediante JWT:
* `ADMIN`: Acceso total a gestión de vehículos y empleados.
* `EMPLEADO`: Gestión de pruebas y seguimiento.
* `INVITADO`: Consulta de catálogo.
