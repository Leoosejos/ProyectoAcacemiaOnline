# 🎓 AcademiaCursos - Plataforma de Cursos Online

Una plataforma completa de gestión de cursos online (mini academia) desarrollada con **Spring Boot** y **MySQL**.

## 📋 Características

### ✅ Funcionalidades Implementadas

1. **Gestión de Cursos**
   - CRUD completo de cursos
   - Relación con categorías
   - Gestión de precios
   - Imágenes y descripciones

2. **Gestión de Lecciones**
   - Lecciones ordenadas por curso
   - URLs de videos
   - Orden de presentación
   - CRUD completo

3. **Gestión de Categorías**
   - Estructura jerárquica
   - Slugs optimizados para SEO
   - Conteo de cursos por categoría
   - CRUD completo

4. **Sistema de Matrículas**
   - Inscripción de alumnos a cursos
   - Desmatriculación
   - Fecha de matriculación
   - Validación de duplicados

5. **Seguimiento de Progreso**
   - Marca lecciones completadas
   - Cálculo de porcentaje de avance
   - Historial de progreso
   - Por alumno y por curso

6. **Interfaz de Alumno**
   - Visualización de cursos inscritos
   - Lista de lecciones por curso
   - Reproductor de videos
   - Indicador de progreso
   - Marcar lecciones completadas

7. **Panel de Administración**
   - Gestión de cursos
   - Gestión de categorías
   - Gestión de lecciones
   - CRUD para todos los recursos

8. **SEO Optimizado**
   - URLs amigables (slugs)
   - Estructura jerárquica de categorías
   - Títulos descriptivos

## 🏗️ Estructura del Proyecto

```
src/main/java/com/ilerna/AcademiaCursos/
├── model/                          # Modelos de datos
│   ├── Usuario.java
│   ├── Alumno.java
│   ├── Admin.java
│   ├── Curso.java
│   ├── Leccion.java
│   └── Categoria.java
│
├── repository/                     # Capa de datos (DAOs)
│   ├── Conexion.java              # Singleton para conexión
│   ├── UsuarioDAO.java
│   ├── CursoDAO.java
│   ├── CursoDAOJdbc.java
│   ├── LeccionDAOJdbc.java
│   ├── CategoriaDAOJdbc.java
│   ├── MatriculaDAOJdbc.java
│   ├── ProgresoDAOJdbc.java
│   ├── AdminDAOJdbc.java
│   └── AlumnoDAOJdbc.java
│
├── service/                        # Capa de negocio
│   ├── CursoService.java          # Interfaz
│   ├── CursoServiceImpl.java       # Implementación
│   ├── CategoriaService.java
│   ├── CategoriaServiceImpl.java
│   ├── ProgresoService.java
│   ├── ProgresoServiceImpl.java
│   ├── UsuarioService.java
│   ├── AlumnoServiceImpl.java
│   └── AdminServiceImpl.java
│
├── controller/                     # Controladores Web
│   ├── CursoController.java
│   ├── AlumnoController.java
│   └── AdminController.java
│
├── config/                         # Configuración
│   └── WebConfig.java
│
└── AcademiaCursosApplication.java  # Punto de entrada

src/main/resources/
├── application.properties           # Configuración de aplicación
├── schema.sql                       # Script de base de datos
└── templates/                       # Vistas Thymeleaf
    ├── cursos/
    │   ├── index.html              # Catálogo de cursos
    │   └── detalle.html            # Detalle del curso
    ├── alumno/
    │   ├── miscursos.html          # Mis cursos
    │   └── lecciones.html          # Ver lecciones
    ├── admin/
    │   ├── cursos/
    │   │   ├── index.html
    │   │   └── form.html
    │   ├── categorias/
    │   │   ├── index.html
    │   │   └── form.html
    │   └── lecciones/
    │       ├── index.html
    │       └── form.html
    └── error.html
```

## 🗄️ Modelo de Base de Datos

### Tablas Principales

```sql
-- Categorías
categorias (id, nombre, descripcion, slug)

-- Cursos
cursos (id, titulo, descripcion, precio, imagen, categoria_id)

-- Lecciones
lecciones (id, titulo, url_video, orden, curso_id)

-- Usuarios (base)
usuarios (id, nombre, email, password, tipo)

-- Alumnos
alumnos (id) - FK a usuarios

-- Matrículas
matriculas (id, alumno_id, curso_id, fecha_matricula)

-- Progreso
progreso (id, alumno_id, leccion_id, fecha_completada)
```

### Requisitos Previos

- Java 21+
- Maven 3.8+
- MySQL 8.0+
- IDE (IntelliJ, Eclipse, VS Code)

1. **Acceder a la aplicación**
   - Cliente: http://localhost:8080
   - Admin: http://localhost:8080/admin

## 🛠️ Tecnologías Utilizadas

- **Backend**: Spring Boot 4.0.2
- **Base de Datos**: MySQL 8.0
- **Plantillas**: Thymeleaf
- **Construcción**: Maven
- **JDBC**: MySQL Connector Java 8.0.33
- **Pool de Conexiones**: HikariCP

