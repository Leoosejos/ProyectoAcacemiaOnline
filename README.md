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

### Índices de Optimización

- `idx_cursos_categoria` - Búsquedas por categoría
- `idx_lecciones_curso` - Búsquedas de lecciones
- `idx_matriculas_alumno` - Cursos de un alumno
- `idx_matriculas_curso` - Alumnos de un curso
- `idx_progreso_alumno` - Progreso del alumno
- `idx_progreso_leccion` - Uso de lecciones

## 🚀 Instalación y Configuración

### Requisitos Previos

- Java 21+
- Maven 3.8+
- MySQL 8.0+
- IDE (IntelliJ, Eclipse, VS Code)

### Pasos de Instalación

1. **Clonar/Descargar el proyecto**
   ```bash
   cd AcademiaCursos
   ```

2. **Configurar Base de Datos**
   ```sql
   # Ejecutar schema.sql en MySQL
   mysql -u root -p < src/main/resources/schema.sql
   ```

3. **Actualizar `application.properties`**
   ```properties
   spring.datasource.url=jdbc:mysql://localhost:3306/academia_cursos
   spring.datasource.username=root
   spring.datasource.password=
   ```

4. **Compilar y ejecutar**
   ```bash
   mvn clean install
   mvn spring-boot:run
   ```

5. **Acceder a la aplicación**
   - Cliente: http://localhost:8080
   - Admin: http://localhost:8080/admin

## 📁 Endpoints Principales

### Públicos (Cursos)
- `GET /` - Página de inicio
- `GET /cursos` - Catálogo de cursos
- `GET /cursos/{id}` - Detalle del curso

### Alumno
- `GET /alumno/mis-cursos` - Mis cursos inscritos
- `GET /alumno/curso/{cursoId}/lecciones` - Ver lecciones
- `POST /alumno/leccion/{leccionId}/completar` - Marcar completada
- `GET /alumno/progreso` - Ver progreso

### Admin
- `GET /admin/cursos` - Gestión de cursos
- `POST /admin/cursos/guardar` - Guardar/actualizar curso
- `GET /admin/cursos/{id}/eliminar` - Eliminar curso
- `GET /admin/cursos/{cursoId}/lecciones` - Gestión de lecciones
- `POST /admin/lecciones/guardar` - Guardar/actualizar lección
- `GET /admin/categorias` - Gestión de categorías
- `POST /admin/categorias/guardar` - Guardar/actualizar categoría

## 🛠️ Tecnologías Utilizadas

- **Backend**: Spring Boot 4.0.2
- **Base de Datos**: MySQL 8.0
- **Plantillas**: Thymeleaf
- **Construcción**: Maven
- **JDBC**: MySQL Connector Java 8.0.33
- **Pool de Conexiones**: HikariCP

## 💾 Validaciones Implementadas

### En Servicios
- Validación de campos nulos
- Validación de datos requeridos
- Manejo de excepciones SQL
- Logging de errores

### En Base de Datos
- Constraints de unicidad (email, slug, matrículas)
- Foreign Keys con cascadas
- Índices para optimización
- Timestamps automáticos

## 🔐 Seguridad

**Nota**: Actualmente la seguridad es básica. Para producción se recomienda:
- Implementar Spring Security
- Hash de contraseñas (BCrypt)
- Validación de tokens JWT
- HTTPS
- Rate limiting
- CSRF protection

## 📊 Ejemplos de Uso

### Crear un Curso
```java
Curso curso = new Curso();
curso.setTitulo("Java Avanzado");
curso.setDescripcion("Aprende Java a nivel profesional");
curso.setPrecio(49.99);
curso.setCategoriaId(1L);
cursoService.guardar(curso);
```

### Crear una Lección
```java
Leccion leccion = new Leccion();
leccion.setTitulo("Introducción a Streams");
leccion.setUrlVideo("https://youtube.com/embed/...");
leccion.setOrden(1);
leccion.setCursoId(1L);
leccionDAO.guardar(leccion);
```

### Matricular un Alumno
```java
matriculaDAO.matricular(alumnoId, cursoId);
```

### Marcar Progreso
```java
progresoService.marcarCompletada(alumnoId, leccionId);
double porcentaje = progresoService.obtenerPorcentajeProgreso(alumnoId, cursoId);
```

## 🎨 Características de UI/UX

- Diseño responsive (mobile-first)
- Interfaz moderna con gradientes
- Indicadores de progreso visuales
- Navegación intuitiva
- Cards para presentación de contenido
- Transiciones suaves
- Botones accesibles

## 📝 Mejoras Futuras

- [ ] Sistema de autenticación OAuth2
- [ ] Calificaciones y reviews
- [ ] Certificados de finalización
- [ ] Foros de discusión
- [ ] Notificaciones por email
- [ ] API REST completa
- [ ] Dashboard analítico
- [ ] Carrito de compras
- [ ] Sistema de pago (Stripe)
- [ ] Descargas de recursos
- [ ] Exámenes y cuestionarios
- [ ] Gamificación (badges, puntos)

## 📞 Soporte

Para reportar problemas o sugerencias, contacta con el equipo de desarrollo.

## 📄 Licencia

Este proyecto está bajo la licencia MIT.

---

**Versión**: 1.0.0  
**Última actualización**: 2024  
**Desarrollado con ❤️**

