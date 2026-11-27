# Nominas-Crud-Java (Unidad 4: Spring MVC)

Aplicación web de gestión de empleados y nóminas, refactorizada a **Spring MVC** (Spring Framework 5.3, sin Spring Boot).

## Requisitos
- Java 17 o superior (probado con JDK 21)
- Maven
- MariaDB

## Puesta en marcha
1. Crear la base de datos `nominas` en MariaDB con las tablas `empleados` y `nominas`.
2. Copiar `src/main/resources/db.properties.example` a `src/main/resources/db.properties` y poner la contraseña propia.
3. Arrancar con Tomcat 9 integrado (plugin Cargo):
   ```
   mvn clean package cargo:run
   ```
4. Abrir http://localhost:8080/Nominas-Crud-Java/

## Estructura
- `web`: controladores Spring MVC (`@Controller`) de inicio, empleados y nóminas
- `service`: capa de servicio (`@Service`, reglas de negocio)
- `dao` / `model`: acceso a datos (`@Repository`, JDBC con `DataSource`) y entidades
- `WEB-INF/web.xml`: declara el `DispatcherServlet` y el filtro de codificación UTF-8
- `WEB-INF/nominas-servlet.xml`: configuración de Spring (escaneo de componentes, `DataSource`, resolutor de vistas)
- `WEB-INF/views`: vistas JSP con JSTL