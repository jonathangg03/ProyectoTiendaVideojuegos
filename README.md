# Level Up Store
### Plataforma Web para la Gestión y Venta de Videojuegos, Consolas y Accesorios

## Descripción del Proyecto

**Level Up Store** es una aplicación web transaccional diseñada para la gestión y comercialización de videojuegos, consolas y accesorios. La plataforma permite a los usuarios explorar productos, realizar compras y administrar su información, mientras que los administradores pueden gestionar inventarios, categorías y usuarios del sistema.

Este proyecto fue desarrollado como parte del curso universitario de desarrollo de aplicaciones web, aplicando de manera integrada tecnologías modernas y buenas prácticas de la ingeniería de software para resolver una necesidad realista dentro del sector del comercio electrónico de videojuegos.

---

## Objetivo

Desarrollar una solución web robusta y escalable para la venta y administración de productos relacionados con videojuegos, implementando una arquitectura empresarial basada en el patrón MVC y buenas prácticas de desarrollo colaborativo.

---

## Características Principales

- Gestión de videojuegos, consolas y accesorios.
- Catálogo de productos organizado por categorías.
- Registro e inicio de sesión de usuarios.
- Autenticación y autorización basada en roles.
- Carrito de compras.
- Gestión de inventario.
- Administración de usuarios.
- Interfaz web responsiva.
- Persistencia de datos mediante base de datos relacional.
- Internacionalización (i18n) con soporte para múltiples idiomas.
- Desarrollo colaborativo utilizando GitHub.

---

## Tecnologías Utilizadas

### Frontend
- HTML5
- CSS3
- Bootstrap
- Thymeleaf

### Backend
- Java
- Spring Boot
- Spring Security
- Hibernate / JPA

### Base de Datos
- MySQL

### Arquitectura y Diseño
- Arquitectura MVC (Model-View-Controller)
- Patrones de diseño
- Componentes transaccionales

### Herramientas de Desarrollo
- Git
- GitHub
- NetBeans

---

## Internacionalización

La aplicación incorpora mecanismos de internacionalización (i18n), permitiendo adaptar la interfaz del sistema a diferentes idiomas mediante el uso de archivos de recursos administrados por Spring Boot y Thymeleaf.

Esta funcionalidad mejora la experiencia de usuario y facilita la adaptación del sistema a distintos mercados y contextos lingüísticos.

Idiomas soportados:

- Español
- Inglés

---

## Seguridad

El sistema implementa mecanismos de autenticación y autorización mediante Spring Security, permitiendo controlar el acceso a las distintas funcionalidades según el rol asignado a cada usuario.

Roles implementados:

- Administrador
- Cliente

---

## Arquitectura del Proyecto

El proyecto sigue el patrón de arquitectura **MVC (Model-View-Controller)**:

- **Model:** Entidades y lógica de acceso a datos.
- **View:** Vistas desarrolladas con Thymeleaf y Bootstrap.
- **Controller:** Controladores encargados de gestionar las solicitudes de los usuarios.

---

## Integrantes

- Jonathan García González
- Lorna Hernández Muñoz
- Jean Carlo Loría Brenes
- Hillary Hernandez Chavarria

---

## Información Académica

**Universidad Fidélitas**

Proyecto desarrollado como parte del proceso de formación académica en el área de desarrollo de aplicaciones web empresariales, integrando conocimientos de:

- HTML5
- CSS3
- Spring Boot
- Thymeleaf
- Bootstrap
- Hibernate/JPA
- Bases de Datos
- Arquitectura MVC
- Autenticación y Autorización
- Internacionalización
- Componentes Transaccionales
- Git y GitHub
- Patrones de Diseño

---

## Requisitos del Sistema

- Java 21 o superior
- Maven 3.9 o superior
- MySQL 8.0 o superior
- Navegador web moderno

---

## Ejecución del Proyecto

1. Clonar el repositorio:

```bash
git clone <URL_DEL_REPOSITORIO>
```

2. Configurar la base de datos MySQL.

3. Actualizar las credenciales en el archivo de configuración o mediante variables de entorno.

4. Compilar el proyecto:

```bash
mvn clean install
```

5. Ejecutar la aplicación:

```bash
mvn spring-boot:run
```

6. Acceder desde el navegador:

```text
http://localhost:8080
```

---

## Licencia

Este proyecto fue desarrollado con fines académicos para la Universidad Fidélitas.