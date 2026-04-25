-- ============================================================
--  ACADEMIA CURSOS — schema.sql
--  Base de datos completamente reestructurada
--  Motor: MySQL 8+ / MariaDB 10.5+
-- ============================================================

CREATE DATABASE IF NOT EXISTS academia_cursos
  CHARACTER SET utf8mb4
  COLLATE utf8mb4_unicode_ci;

USE academia_cursos;

-- Desactivar comprobación de FK mientras creamos las tablas
SET FOREIGN_KEY_CHECKS = 0;

-- ------------------------------------------------------------
-- 1. CATEGORIAS
--    Sin dependencias externas → se crea primero
-- ------------------------------------------------------------
CREATE TABLE IF NOT EXISTS categorias (
    id          BIGINT       NOT NULL AUTO_INCREMENT,
    nombre      VARCHAR(100) NOT NULL,
    descripcion TEXT,
    slug        VARCHAR(100) NOT NULL,
    created_at  TIMESTAMP    NOT NULL DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT pk_categorias    PRIMARY KEY (id),
    CONSTRAINT uq_cat_nombre    UNIQUE (nombre),
    CONSTRAINT uq_cat_slug      UNIQUE (slug)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;


-- ------------------------------------------------------------
-- 2. CURSOS
--    FK → categorias(id)
-- ------------------------------------------------------------
CREATE TABLE IF NOT EXISTS cursos (
    id           BIGINT         NOT NULL AUTO_INCREMENT,
    titulo       VARCHAR(255)   NOT NULL,
    descripcion  TEXT,
    precio       DECIMAL(10,2)  NOT NULL DEFAULT 0.00,
    imagen       VARCHAR(255),
    categoria_id BIGINT,                          -- NULL permitido (curso sin categoría)
    created_at   TIMESTAMP      NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at   TIMESTAMP      NOT NULL DEFAULT CURRENT_TIMESTAMP
                                ON UPDATE CURRENT_TIMESTAMP,

    CONSTRAINT pk_cursos         PRIMARY KEY (id),
    CONSTRAINT fk_cursos_cat     FOREIGN KEY (categoria_id)
                                 REFERENCES categorias(id)
                                 ON DELETE SET NULL
                                 ON UPDATE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE INDEX idx_cursos_categoria ON cursos (categoria_id);


-- ------------------------------------------------------------
-- 3. LECCIONES
--    FK → cursos(id)  (CASCADE: si borra el curso, borran sus lecciones)
--    UQ  (curso_id, orden) → no puede haber dos lecciones con el mismo
--        orden dentro del mismo curso
-- ------------------------------------------------------------
CREATE TABLE IF NOT EXISTS lecciones (
    id        BIGINT       NOT NULL AUTO_INCREMENT,
    titulo    VARCHAR(255) NOT NULL,
    url_video VARCHAR(500),
    orden     INT          NOT NULL,
    curso_id  BIGINT       NOT NULL,
    created_at TIMESTAMP   NOT NULL DEFAULT CURRENT_TIMESTAMP,

    ruta_materia VARCHAR(500),

    CONSTRAINT pk_lecciones         PRIMARY KEY (id),
    CONSTRAINT fk_lecciones_curso   FOREIGN KEY (curso_id)
                                    REFERENCES cursos(id)
                                    ON DELETE CASCADE
                                    ON UPDATE CASCADE,
    CONSTRAINT uq_leccion_orden     UNIQUE (curso_id, orden)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE INDEX idx_lecciones_curso ON lecciones (curso_id);


-- ------------------------------------------------------------
-- 4. USUARIOS  (tabla base con herencia por tabla concreta)
--    Es la raíz de la jerarquía Admin / Alumno
-- ------------------------------------------------------------
CREATE TABLE IF NOT EXISTS usuarios (
    id         BIGINT       NOT NULL AUTO_INCREMENT,
    nombre     VARCHAR(100) NOT NULL,
    email      VARCHAR(100) NOT NULL,
    password   VARCHAR(255) NOT NULL,          -- guardar SIEMPRE con hash (BCrypt, etc.)
    tipo       ENUM('admin','alumno') NOT NULL DEFAULT 'alumno',
    created_at TIMESTAMP    NOT NULL DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT pk_usuarios   PRIMARY KEY (id),
    CONSTRAINT uq_usr_email  UNIQUE (email)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE INDEX idx_usuarios_tipo ON usuarios (tipo);


-- ------------------------------------------------------------
-- 5. ADMINS
--    Tabla concreta: hereda de usuarios mediante PK compartida
--    FK → usuarios(id)  CASCADE = si borra el usuario, borra el admin
-- ------------------------------------------------------------
CREATE TABLE IF NOT EXISTS admins (
    id BIGINT NOT NULL,

    CONSTRAINT pk_admins        PRIMARY KEY (id),
    CONSTRAINT fk_admins_usr    FOREIGN KEY (id)
                                REFERENCES usuarios(id)
                                ON DELETE CASCADE
                                ON UPDATE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;


-- ------------------------------------------------------------
-- 6. ALUMNOS
--    Tabla concreta: hereda de usuarios mediante PK compartida
--    FK → usuarios(id)  CASCADE
-- ------------------------------------------------------------
CREATE TABLE IF NOT EXISTS alumnos (
    id BIGINT NOT NULL,

    CONSTRAINT pk_alumnos       PRIMARY KEY (id),
    CONSTRAINT fk_alumnos_usr   FOREIGN KEY (id)
                                REFERENCES usuarios(id)
                                ON DELETE CASCADE
                                ON UPDATE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;


-- ------------------------------------------------------------
-- 7. MATRICULAS  ← TABLA DE UNIÓN (N:M)  alumnos ↔ cursos
--    Un alumno puede estar en muchos cursos y un curso puede
--    tener muchos alumnos.
--    UQ (alumno_id, curso_id) garantiza que no haya duplicados.
-- ------------------------------------------------------------
CREATE TABLE IF NOT EXISTS matriculas (
    id              BIGINT    NOT NULL AUTO_INCREMENT,
    alumno_id       BIGINT    NOT NULL,
    curso_id        BIGINT    NOT NULL,
    fecha_matricula TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT pk_matriculas         PRIMARY KEY (id),
    CONSTRAINT fk_mat_alumno         FOREIGN KEY (alumno_id)
                                     REFERENCES alumnos(id)
                                     ON DELETE CASCADE
                                     ON UPDATE CASCADE,
    CONSTRAINT fk_mat_curso          FOREIGN KEY (curso_id)
                                     REFERENCES cursos(id)
                                     ON DELETE CASCADE
                                     ON UPDATE CASCADE,
    CONSTRAINT uq_matricula          UNIQUE (alumno_id, curso_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE INDEX idx_mat_alumno ON matriculas (alumno_id);
CREATE INDEX idx_mat_curso  ON matriculas (curso_id);


-- ------------------------------------------------------------
-- 8. PROGRESO  ← TABLA DE UNIÓN (N:M)  alumnos ↔ lecciones
--    Registra qué lecciones ha completado cada alumno.
--    UQ (alumno_id, leccion_id) → una lección se completa una vez.
--    Nota: el alumno DEBE estar matriculado en el curso de esa
--    lección; se recomienda validarlo en la capa de servicio.
-- ------------------------------------------------------------
CREATE TABLE IF NOT EXISTS progreso (
    id               BIGINT    NOT NULL AUTO_INCREMENT,
    alumno_id        BIGINT    NOT NULL,
    leccion_id       BIGINT    NOT NULL,
    fecha_completada TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT pk_progreso          PRIMARY KEY (id),
    CONSTRAINT fk_prog_alumno       FOREIGN KEY (alumno_id)
                                    REFERENCES alumnos(id)
                                    ON DELETE CASCADE
                                    ON UPDATE CASCADE,
    CONSTRAINT fk_prog_leccion      FOREIGN KEY (leccion_id)
                                    REFERENCES lecciones(id)
                                    ON DELETE CASCADE
                                    ON UPDATE CASCADE,
    CONSTRAINT uq_progreso          UNIQUE (alumno_id, leccion_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE INDEX idx_prog_alumno  ON progreso (alumno_id);
CREATE INDEX idx_prog_leccion ON progreso (leccion_id);


-- ------------------------------------------------------------
-- 9. TARJETAS_CREDITO
--    FK → alumnos(id)  CASCADE
--    NOTA DE SEGURIDAD: almacenar solo los últimos 4 dígitos
--    en producción real; nunca el número completo ni el CVV.
-- ------------------------------------------------------------
CREATE TABLE IF NOT EXISTS tarjetas_credito (
    id               BIGINT       NOT NULL AUTO_INCREMENT,
    alumno_id        BIGINT       NOT NULL,
    numero_tarjeta   VARCHAR(16)  NOT NULL,
    nombre_titular   VARCHAR(100) NOT NULL,
    fecha_vencimiento VARCHAR(5)  NOT NULL,   -- formato MM/YY
    cvv              VARCHAR(4)   NOT NULL,
    created_at       TIMESTAMP    NOT NULL DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT pk_tarjetas          PRIMARY KEY (id),
    CONSTRAINT fk_tarj_alumno       FOREIGN KEY (alumno_id)
                                    REFERENCES alumnos(id)
                                    ON DELETE CASCADE
                                    ON UPDATE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE INDEX idx_tarj_alumno ON tarjetas_credito (alumno_id);


-- Reactivar comprobación de FK
SET FOREIGN_KEY_CHECKS = 1;

ALTER TABLE lecciones ADD COLUMN IF NOT EXISTS ruta_materia VARCHAR(500);