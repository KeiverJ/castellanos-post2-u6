# Autenticación, Validaciones e i18n con MVC — Post-Contenido 2 Unidad 6

> **Post-Contenido 2 — Unidad 6**

Extensión de la aplicación MVC del Post-Contenido 1 que incorpora autenticación de usuarios con HttpSession, validaciones robustas en el servidor con retroalimentación por campo, e internacionalización (i18n) con soporte para español e inglés persistido en sesión.

## Tecnologías utilizadas

- **Java 21**
- **Jakarta Servlet API 6.0**
- **JSTL 3.0**
- **Apache Tomcat 10.1.52**
- **Maven 3.9.12**
- **ResourceBundle** para internacionalización

## Estructura del proyecto

```text
src/
└── main/
    ├── java/
    │   └── com/universidad/mvc/
    │       ├── model/
    │       │   ├── Producto.java
    │       │   ├── ProductoDAO.java
    │       │   └── Usuario.java
    │       ├── service/
    │       │   └── ProductoService.java
    │       └── controller/
    │           ├── LoginServlet.java
    │           ├── LogoutServlet.java
    │           ├── IdiomaServlet.java
    │           └── ProductoServlet.java
    ├── resources/
    │   ├── messages.properties
    │   └── messages_es.properties
    └── webapp/
        ├── WEB-INF/
        │   ├── views/
        │   │   ├── login.jsp
        │   │   ├── lista.jsp
        │   │   ├── formulario.jsp
        │   │   └── error.jsp
        │   └── web.xml
        ├── css/
        │   └── estilos.css
        └── index.jsp
```

## Requisitos previos

- **Java 17** o superior
- **Apache Tomcat 10.x**
- **Maven 3.8+**

## Instrucciones de ejecución

1. **Clonar el repositorio**

```bash
   git clone https://github.com/tu-usuario/castellanos-post2-u6.git
   cd castellanos-post2-u6
```

2. **Compilar el proyecto**

```bash
   mvn clean package
```

3. **Desplegar en Tomcat**

```cmd
   copy target\mvc-productos-v2.war C:\tomcat10\webapps\
```

4. **Iniciar Tomcat**

```cmd
   C:\tomcat10\bin\startup.bat
```

5. **Acceder a la aplicación**

   [http://localhost:8080/mvc-productos-v2/login](http://localhost:8080/mvc-productos-v2/login)

## Credenciales de acceso

| Usuario | Contraseña | Rol    |
| ------- | ---------- | ------ |
| admin   | Admin123!  | ADMIN  |
| viewer  | View456!   | VIEWER |

## Funcionalidades implementadas

- **Autenticación:** login con credenciales en memoria y sesión HTTP
- **Protección de rutas:** redirige a /login si no hay sesión activa
- **Cierre de sesión:** invalida la sesión y redirige al login
- **CRUD completo:** listar, crear, editar y eliminar productos
- **Validaciones robustas:** errores por campo con repoblación del formulario
- **i18n:** selector de idioma español/inglés persistido en sesión
- **Patrón PRG:** redirige después de cada POST

## Capturas de pantalla

### Formulario de login

![Login](capturas/captura1.png)

### Error de credenciales

![Error login](capturas/captura2.png)

### Inventario en español

![Inventario ES](capturas/captura3.png)

### Inventario en inglés

![Inventario EN](capturas/captura4.png)

### Validación de formulario

![Errores](capturas/captura5.png)
