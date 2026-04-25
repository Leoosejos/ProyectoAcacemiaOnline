USE academia_cursos;

SET FOREIGN_KEY_CHECKS = 0;

TRUNCATE TABLE progreso;
TRUNCATE TABLE tarjetas_credito;
TRUNCATE TABLE matriculas;
TRUNCATE TABLE alumnos;
TRUNCATE TABLE admins;
TRUNCATE TABLE usuarios;
TRUNCATE TABLE lecciones;
TRUNCATE TABLE cursos;
TRUNCATE TABLE categorias;

SET FOREIGN_KEY_CHECKS = 1;

-- Asegurar que la columna ruta_materia existe antes de insertar lecciones
ALTER TABLE lecciones ADD COLUMN IF NOT EXISTS ruta_materia VARCHAR(500);

-- ============================================================
-- CATEGORIAS (10)
-- ID 1: Programación
-- ID 2: Diseño
-- ID 3: Marketing
-- ID 4: Negocios
-- ID 5: Idiomas
-- ID 6: Fotografía
-- ID 7: Música
-- ID 8: Desarrollo Web
-- ID 9: Data Science
-- ID 10: Videojuegos
-- ============================================================
INSERT INTO categorias (nombre, descripcion, slug) VALUES
('Programación',  'Cursos de programación y desarrollo de software',              'programacion'),
('Diseño',        'Cursos de diseño gráfico, UI y UX',                            'diseno'),
('Marketing',     'Cursos de marketing digital y publicidad',                      'marketing'),
('Negocios',      'Cursos de negocios, finanzas y emprendimiento',                 'negocios'),
('Idiomas',       'Cursos de idiomas y comunicación',                              'idiomas'),
('Fotografía',    'Cursos de fotografía digital y edición de imagen',              'fotografia'),
('Música',        'Cursos de producción musical, instrumentos y teoría',           'musica'),
('Desarrollo Web','Cursos de desarrollo frontend, backend y frameworks modernos',  'desarrollo-web'),
('Data Science',  'Cursos de análisis de datos, ML e inteligencia artificial',    'data-science'),
('Videojuegos',   'Cursos de desarrollo de videojuegos y diseño de niveles',       'videojuegos');

-- ============================================================
-- CURSOS (22)
-- Cursos 1-8: originales
-- Cursos 9-22: nuevos
-- ============================================================
INSERT INTO cursos (titulo, descripcion, precio, imagen, categoria_id) VALUES
-- ── Programación (cat 1) ──────────────────────────────────────
('Java desde cero',             'Aprende Java desde los fundamentos hasta POO y colecciones',          49.99, '/img/JavaDesdeCero.png',                  1),
('Python para principiantes',   'Introducción a Python con proyectos prácticos paso a paso',            39.99, '/img/PuthonParaPrincipiantes.png',         1),
('SQL y bases de datos',        'Domina SELECT, JOIN, subconsultas y diseño relacional desde cero',     34.99, '/img/SQLyBasesDeDatos.png',                1),
('JavaScript moderno',          'ES6+, DOM, fetch, promesas y módulos en proyectos reales',             44.99, '/img/JavaScriptModerno.png',               1),
-- ── Diseño (cat 2) ───────────────────────────────────────────
('Diseño UI con Figma',         'Diseña interfaces profesionales y prototipos interactivos con Figma',  44.99, '/img/UIConFigma.png',                      2),
('Adobe Photoshop completo',    'Retoque fotográfico, composición y diseño gráfico con Photoshop',      39.99, '/img/CursoAdobePhotoshop.png',             2),
('Edición de vídeo con Premiere','Corta, edita y exporta proyectos de vídeo con Adobe Premiere Pro',   24.99, '/img/EdicionDeVideoConPremiere.png',       2),
-- ── Marketing (cat 3) ────────────────────────────────────────
('Marketing Digital',           'Estrategias de marketing en el entorno digital y redes sociales',      34.99, '/img/MarketingDigital.png',                3),
('SEO y posicionamiento web',   'Domina el SEO on-page y off-page para atraer tráfico orgánico',       29.99, '/img/SEOyPosicionamientoWeb.png',          3),
('Google Ads y SEM',            'Crea y optimiza campañas de pago en Google Ads con ROI real',          34.99, '/img/GoogleADSySEM.png',                   3),
-- ── Negocios (cat 4) ─────────────────────────────────────────
('Excel avanzado de negocios',  'Funciones avanzadas, tablas dinámicas y gráficos profesionales',       24.99, '/img/ExcelAvancadoDeNegocio.png',          4),
('Emprendimiento digital',      'Valida tu idea, lanza tu MVP y consigue tus primeros clientes',        19.99, '/img/EmprendimientoDigital.png',            4),
-- ── Idiomas (cat 5) ──────────────────────────────────────────
('Inglés para viajeros',        'Vocabulario esencial, frases cotidianas y gramática básica de viaje',  19.99, '/img/InglesParaViajeros.png',              5),
('Francés para principiantes',  'Pronunciación, gramática y conversación básica en francés',            14.99, '/img/FrancesParaPrincipiantes.png',        5),
-- ── Fotografía (cat 6) ───────────────────────────────────────
('Fotografía digital básica',   'Controla la exposición, el encuadre y la luz con cualquier cámara',    9.99, '/img/FotografiasDigitalBasica.png',        6),
('Retrato fotográfico',         'Técnicas de iluminación y posado para fotografía de retrato',          12.99, '/img/RetratoFotografico.png',              6),
-- ── Música (cat 7) ───────────────────────────────────────────
('Producción musical con FL Studio','Crea beats, mezcla instrumentos y exporta tus propias canciones', 29.99, '/img/ProduccionMusicalConFLStudio.png',    7),
-- ── Desarrollo Web (cat 8) ───────────────────────────────────
('HTML y CSS desde cero',       'Crea tu primera página web con HTML5 y CSS3 modernos y responsive',    29.99, '/img/HTMLyCSSDEsde%20CEro.png',            8),
('React desde cero',            'Componentes, hooks, estado y React Router para apps modernas',          54.99, '/img/ReactDesdeCero.png',                  8),
-- ── Data Science (cat 9) ─────────────────────────────────────
('Data Science con Python',     'Pandas, NumPy, visualización y análisis estadístico de datos reales',  59.99, '/img/DataScienceConPython.png',            9),
('Machine Learning con Python', 'Scikit-learn, regresión, clasificación y redes neuronales básicas',    69.99, '/img/MachineLerningCOnPython.png',         9),
-- ── Videojuegos (cat 10) ─────────────────────────────────────
('Videojuegos con Unity',       'Crea tu primer videojuego 2D y 3D con Unity y C# desde cero',          54.99, '/img/VideojuegosConUnity.png',             10);

-- ============================================================
-- LECCIONES  (3 por curso × 22 cursos = 66 lecciones)
-- Curso  1 (Java):              IDs  1- 3
-- Curso  2 (Python):            IDs  4- 6
-- Curso  3 (SQL):               IDs  7- 9
-- Curso  4 (JavaScript):        IDs 10-12
-- Curso  5 (Figma):             IDs 13-15
-- Curso  6 (Photoshop):         IDs 16-18
-- Curso  7 (Premiere):          IDs 19-21
-- Curso  8 (Marketing):         IDs 22-24
-- Curso  9 (SEO):               IDs 25-27
-- Curso 10 (Google Ads):        IDs 28-30
-- Curso 11 (Excel):             IDs 31-33
-- Curso 12 (Emprendimiento):    IDs 34-36
-- Curso 13 (Inglés):            IDs 37-39
-- Curso 14 (Francés):           IDs 40-42
-- Curso 15 (Fotografía básica): IDs 43-45
-- Curso 16 (Retrato):           IDs 46-48
-- Curso 17 (FL Studio):         IDs 49-51
-- Curso 18 (HTML/CSS):          IDs 52-54
-- Curso 19 (React):             IDs 55-57
-- Curso 20 (Data Science):      IDs 58-60
-- Curso 21 (Machine Learning):  IDs 61-63
-- Curso 22 (Unity):             IDs 64-66
-- ============================================================

-- Curso 1 — Java desde cero
INSERT INTO lecciones (titulo, orden, curso_id, ruta_materia) VALUES
('Introducción a Java',          1, 1, 'curso_01_java_desde_cero/leccion_01_introduccion_a_java'),
('Variables y tipos de datos',   2, 1, 'curso_01_java_desde_cero/leccion_02_variables_y_tipos_de_datos'),
('Estructuras de control',       3, 1, 'curso_01_java_desde_cero/leccion_03_estructuras_de_control');

-- Curso 2 — Python para principiantes
INSERT INTO lecciones (titulo, orden, curso_id, ruta_materia) VALUES
('Introducción a Python',        1, 2, 'curso_02_python_para_principiantes/leccion_01_introduccion_a_python'),
('Variables y operadores',       2, 2, 'curso_02_python_para_principiantes/leccion_02_variables_y_operadores'),
('Funciones y módulos',          3, 2, 'curso_02_python_para_principiantes/leccion_03_funciones_y_modulos');

-- Curso 3 — SQL y bases de datos
INSERT INTO lecciones (titulo, orden, curso_id, ruta_materia) VALUES
('SELECT y filtros básicos',          1, 3, 'curso_03_sql_y_bases_de_datos/leccion_01_select_y_filtros_basicos'),
('JOIN y relaciones entre tablas',    2, 3, 'curso_03_sql_y_bases_de_datos/leccion_02_join_y_relaciones_entre_tablas'),
('Diseño de esquemas relacionales',   3, 3, 'curso_03_sql_y_bases_de_datos/leccion_03_diseno_de_esquemas_relacionales');

-- Curso 4 — JavaScript moderno
INSERT INTO lecciones (titulo, orden, curso_id, ruta_materia) VALUES
('Variables, funciones y scope',      1, 4, 'curso_04_javascript_moderno/leccion_01_variables_funciones_y_scope'),
('DOM y eventos',                     2, 4, 'curso_04_javascript_moderno/leccion_02_dom_y_eventos'),
('Fetch, promesas y async/await',     3, 4, 'curso_04_javascript_moderno/leccion_03_fetch_promesas_y_async_await');

-- Curso 5 — Diseño UI con Figma
INSERT INTO lecciones (titulo, orden, curso_id, ruta_materia) VALUES
('Introducción a Figma',             1, 5, 'curso_05_diseno_ui_con_figma/leccion_01_introduccion_a_figma'),
('Wireframes y mockups',             2, 5, 'curso_05_diseno_ui_con_figma/leccion_02_wireframes_y_mockups'),
('Prototipado interactivo',          3, 5, 'curso_05_diseno_ui_con_figma/leccion_03_prototipado_interactivo');

-- Curso 6 — Adobe Photoshop completo
INSERT INTO lecciones (titulo, orden, curso_id, ruta_materia) VALUES
('Interfaz y capas',                 1, 6, 'curso_06_adobe_photoshop_completo/leccion_01_interfaz_y_capas'),
('Selecciones y máscaras',           2, 6, 'curso_06_adobe_photoshop_completo/leccion_02_selecciones_y_mascaras'),
('Retoque y exportación',            3, 6, 'curso_06_adobe_photoshop_completo/leccion_03_retoque_y_exportacion');

-- Curso 7 — Edición de vídeo con Premiere
INSERT INTO lecciones (titulo, orden, curso_id, ruta_materia) VALUES
('Interfaz de Premiere Pro',         1, 7, 'curso_07_edicion_de_video_con_premiere/leccion_01_interfaz_de_premiere_pro'),
('Corte y montaje de clips',         2, 7, 'curso_07_edicion_de_video_con_premiere/leccion_02_corte_y_montaje_de_clips'),
('Color y exportación final',        3, 7, 'curso_07_edicion_de_video_con_premiere/leccion_03_color_y_exportacion_final');

-- Curso 8 — Marketing Digital
INSERT INTO lecciones (titulo, orden, curso_id, ruta_materia) VALUES
('Fundamentos del marketing digital',1, 8, 'curso_08_marketing_digital/leccion_01_fundamentos_del_marketing_digital'),
('Redes sociales y contenido',       2, 8, 'curso_08_marketing_digital/leccion_02_redes_sociales_y_contenido'),
('Email marketing y automatización', 3, 8, 'curso_08_marketing_digital/leccion_03_email_marketing_y_automatizacion');

-- Curso 9 — SEO y posicionamiento web
INSERT INTO lecciones (titulo, orden, curso_id, ruta_materia) VALUES
('Qué es el SEO',                    1, 9, 'curso_09_seo_y_posicionamiento_web/leccion_01_que_es_el_seo'),
('Investigación de palabras clave',  2, 9, 'curso_09_seo_y_posicionamiento_web/leccion_02_investigacion_de_palabras_clave'),
('SEO técnico y on-page',            3, 9, 'curso_09_seo_y_posicionamiento_web/leccion_03_seo_tecnico_y_on_page');

-- Curso 10 — Google Ads y SEM
INSERT INTO lecciones (titulo, orden, curso_id, ruta_materia) VALUES
('Cómo funciona Google Ads',         1, 10, 'curso_10_google_ads_y_sem/leccion_01_como_funciona_google_ads'),
('Tipos de campaña y palabras clave',2, 10, 'curso_10_google_ads_y_sem/leccion_02_tipos_de_campana_y_palabras_clave'),
('Optimización y métricas de ROI',   3, 10, 'curso_10_google_ads_y_sem/leccion_03_optimizacion_y_metricas_de_roi');

-- Curso 11 — Excel avanzado de negocios
INSERT INTO lecciones (titulo, orden, curso_id, ruta_materia) VALUES
('Funciones básicas y avanzadas',    1, 11, 'curso_11_excel_avanzado_de_negocios/leccion_01_funciones_basicas_y_avanzadas'),
('Tablas dinámicas',                 2, 11, 'curso_11_excel_avanzado_de_negocios/leccion_02_tablas_dinamicas'),
('Gráficos y visualización de datos',3, 11, 'curso_11_excel_avanzado_de_negocios/leccion_03_graficos_y_visualizacion_de_datos');

-- Curso 12 — Emprendimiento digital
INSERT INTO lecciones (titulo, orden, curso_id, ruta_materia) VALUES
('Validar tu idea de negocio',       1, 12, 'curso_12_emprendimiento_digital/leccion_01_validar_tu_idea_de_negocio'),
('Crear tu MVP rápido',              2, 12, 'curso_12_emprendimiento_digital/leccion_02_crear_tu_mvp_rapido'),
('Conseguir tus primeros clientes',  3, 12, 'curso_12_emprendimiento_digital/leccion_03_conseguir_tus_primeros_clientes');

-- Curso 13 — Inglés para viajeros
INSERT INTO lecciones (titulo, orden, curso_id, ruta_materia) VALUES
('Saludos y presentaciones',         1, 13, 'curso_13_ingles_para_viajeros/leccion_01_saludos_y_presentaciones'),
('Vocabulario esencial de viaje',    2, 13, 'curso_13_ingles_para_viajeros/leccion_02_vocabulario_esencial_de_viaje'),
('Gramática básica',                 3, 13, 'curso_13_ingles_para_viajeros/leccion_03_gramatica_basica');

-- Curso 14 — Francés para principiantes
INSERT INTO lecciones (titulo, orden, curso_id, ruta_materia) VALUES
('Pronunciación y alfabeto',         1, 14, 'curso_14_frances_para_principiantes/leccion_01_pronunciacion_y_alfabeto'),
('Vocabulario cotidiano',            2, 14, 'curso_14_frances_para_principiantes/leccion_02_vocabulario_cotidiano'),
('Conversación básica',              3, 14, 'curso_14_frances_para_principiantes/leccion_03_conversacion_basica');

-- Curso 15 — Fotografía digital básica
INSERT INTO lecciones (titulo, orden, curso_id, ruta_materia) VALUES
('Exposición: ISO, apertura y velocidad', 1, 15, 'curso_15_fotografia_digital_basica/leccion_01_exposicion_iso_apertura_y_velocidad'),
('Encuadre y composición',               2, 15, 'curso_15_fotografia_digital_basica/leccion_02_encuadre_y_composicion'),
('Luz natural y artificial',             3, 15, 'curso_15_fotografia_digital_basica/leccion_03_luz_natural_y_artificial');

-- Curso 16 — Retrato fotográfico
INSERT INTO lecciones (titulo, orden, curso_id, ruta_materia) VALUES
('Iluminación para retratos',        1, 16, 'curso_16_retrato_fotografico/leccion_01_iluminacion_para_retratos'),
('Posado y dirección del modelo',    2, 16, 'curso_16_retrato_fotografico/leccion_02_posado_y_direccion_del_modelo'),
('Edición y retoque en Lightroom',   3, 16, 'curso_16_retrato_fotografico/leccion_03_edicion_y_retoque_en_lightroom');

-- Curso 17 — Producción musical con FL Studio
INSERT INTO lecciones (titulo, orden, curso_id, ruta_materia) VALUES
('Interfaz y patrones básicos',      1, 17, 'curso_17_produccion_musical_con_fl_studio/leccion_01_interfaz_y_patrones_basicos'),
('Instrumentos virtuales y samples', 2, 17, 'curso_17_produccion_musical_con_fl_studio/leccion_02_instrumentos_virtuales_y_samples'),
('Mezcla y exportación',             3, 17, 'curso_17_produccion_musical_con_fl_studio/leccion_03_mezcla_y_exportacion');

-- Curso 18 — HTML y CSS desde cero
INSERT INTO lecciones (titulo, orden, curso_id, ruta_materia) VALUES
('Estructura HTML5',                 1, 18, 'curso_18_html_y_css_desde_cero/leccion_01_estructura_html5'),
('Estilos con CSS3',                 2, 18, 'curso_18_html_y_css_desde_cero/leccion_02_estilos_con_css3'),
('Flexbox y Grid Layout',            3, 18, 'curso_18_html_y_css_desde_cero/leccion_03_flexbox_y_grid_layout');

-- Curso 19 — React desde cero
INSERT INTO lecciones (titulo, orden, curso_id, ruta_materia) VALUES
('Componentes y JSX',                1, 19, 'curso_19_react_desde_cero/leccion_01_componentes_y_jsx'),
('useState y useEffect',             2, 19, 'curso_19_react_desde_cero/leccion_02_usestate_y_useeffect'),
('React Router y navegación',        3, 19, 'curso_19_react_desde_cero/leccion_03_react_router_y_navegacion');

-- Curso 20 — Data Science con Python
INSERT INTO lecciones (titulo, orden, curso_id, ruta_materia) VALUES
('Pandas y manipulación de datos',   1, 20, 'curso_20_data_science_con_python/leccion_01_pandas_y_manipulacion_de_datos'),
('Visualización con Matplotlib',     2, 20, 'curso_20_data_science_con_python/leccion_02_visualizacion_con_matplotlib'),
('Estadística descriptiva',          3, 20, 'curso_20_data_science_con_python/leccion_03_estadistica_descriptiva');

-- Curso 21 — Machine Learning con Python  (sin carpetas estáticas)
INSERT INTO lecciones (titulo, orden, curso_id, ruta_materia) VALUES
('Regresión lineal y logística',     1, 21, NULL),
('Árboles de decisión y bosques',    2, 21, NULL),
('Evaluación y ajuste de modelos',   3, 21, NULL);

-- Curso 22 — Videojuegos con Unity  (sin carpetas estáticas)
INSERT INTO lecciones (titulo, orden, curso_id, ruta_materia) VALUES
('Introducción a Unity y C#',        1, 22, NULL),
('Físicas, colisiones y prefabs',    2, 22, NULL),
('Enemigos, puntuación y UI',        3, 22, NULL);

-- ============================================================
-- USUARIOS — 4 admins (IDs 1-4) + 9 alumnos (IDs 5-13)
-- Contraseña de todos: 123
-- ============================================================
INSERT INTO usuarios (nombre, email, password, tipo) VALUES
('Carlos García',    'carlos@academia.com',    '123', 'admin'),
('María López',      'maria@academia.com',     '123', 'admin'),
('Pedro Martínez',   'pedro@academia.com',     '123', 'admin'),
('Ana Rodríguez',    'ana@academia.com',       '123', 'admin'),
('Juan Pérez',       'juan@alumno.com',        '123', 'alumno'),
('Laura Sánchez',    'laura@alumno.com',       '123', 'alumno'),
('Miguel Torres',    'miguel@alumno.com',      '123', 'alumno'),
('Carmen Ruiz',      'carmen@alumno.com',      '123', 'alumno'),
('Roberto Díaz',     'roberto@alumno.com',     '123', 'alumno'),
('Isabel Flores',    'isabel@alumno.com',      '123', 'alumno'),
('Francisco Molina', 'francisco@alumno.com',   '123', 'alumno'),
('Teresa Jiménez',   'teresa@alumno.com',      '123', 'alumno'),
('Alejandro Vega',   'alejandro@alumno.com',   '123', 'alumno');

-- ============================================================
-- TABLA CONCRETA: admins y alumnos
-- ============================================================
INSERT INTO admins  (id) VALUES (1), (2), (3), (4);
INSERT INTO alumnos (id) VALUES (5), (6), (7), (8), (9), (10), (11), (12), (13);

-- ============================================================
-- MATRICULAS
-- Juan (5):    Java (1), HTML/CSS (18)
-- Laura (6):   Python (2)
-- Miguel (7):  Marketing (8), Excel (11)
-- Carmen (8):  Java (1), Inglés (13)
-- Roberto (9): Figma (5)
-- ============================================================
INSERT INTO matriculas (alumno_id, curso_id) VALUES
(5, 1),
(5, 18),
(6, 2),
(7, 8),
(7, 11),
(8, 1),
(8, 13),
(9, 5);

-- ============================================================
-- PROGRESO
-- Lecciones de referencia (3 por curso, IDs renumerados):
--   Java L1=1, L2=2           (curso 1, IDs 1-3)
--   Python L1=4               (curso 2, IDs 4-6)
--   Marketing L1=22           (curso 8, IDs 22-24)
--   Excel L1=31               (curso 11, IDs 31-33)
--   Inglés L1=37              (curso 13, IDs 37-39)
--   HTML L1=52                (curso 18, IDs 52-54)
--   Figma L1=13, L2=14        (curso 5, IDs 13-15)
-- ============================================================
-- Juan (5): Java L1=1, L2=2 + HTML L1=52
INSERT INTO progreso (alumno_id, leccion_id) VALUES
(5, 1), (5, 2), (5, 52);

-- Laura (6): Python L1=4
INSERT INTO progreso (alumno_id, leccion_id) VALUES
(6, 4);

-- Miguel (7): Marketing L1=22 + Excel L1=31
INSERT INTO progreso (alumno_id, leccion_id) VALUES
(7, 22), (7, 31);

-- Carmen (8): Java L1=1 + Inglés L1=37
INSERT INTO progreso (alumno_id, leccion_id) VALUES
(8, 1), (8, 37);

-- Roberto (9): Figma L1=13, L2=14
INSERT INTO progreso (alumno_id, leccion_id) VALUES
(9, 13), (9, 14);

-- ============================================================
-- TARJETAS DE CRÉDITO
-- ============================================================
INSERT INTO tarjetas_credito (alumno_id, numero_tarjeta, nombre_titular, fecha_vencimiento, cvv) VALUES
(5,  '4111111111111111', 'Juan Pérez',       '12/27', '123'),
(6,  '5500005555555559', 'Laura Sánchez',    '08/26', '456'),
(7,  '4000000000000002', 'Miguel Torres',    '03/28', '789'),
(8,  '5200828282828210', 'Carmen Ruiz',      '11/27', '321'),
(9,  '4012888888881881', 'Roberto Díaz',     '06/29', '654'),
(10, '4111111111111112', 'Isabel Flores',    '09/26', '987'),
(11, '5500005555555560', 'Francisco Molina', '02/28', '147'),
(12, '4000000000000003', 'Teresa Jiménez',   '07/27', '258'),
(13, '5200828282828211', 'Alejandro Vega',   '12/29', '369');