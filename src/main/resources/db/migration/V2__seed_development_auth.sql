
-- =====================================================
-- DATOS DE PRUEBA - SISTEMA DE ASISTENCIA
-- Solo para entorno de desarrollo
-- Requiere V1__create_initial_schema.sql
-- =====================================================

-- 1. Identificadores UUID
SET @person_id = UUID();
SET @user_id = UUID();

-- 2. Persona ficticia
INSERT INTO person (
    person_id,
    name,
    last_name,
    dni,
    gender,
    type,
    occupation
)
VALUES (
           @person_id,
           'Alex',
           'Demo',
           '99999999',
           'M',
           'PERSONAL',
           'DESARROLLADOR'
       );

-- 3. Usuario
-- BCrypt: contraseña original 12345
INSERT INTO `user` (
    user_id,
    email,
    password,
    state,
    person_id
)
VALUES (
           @user_id,
           'alexito12399@gmail.com',
           '$2y$12$/DUH8s/XRXzGWIwWtCKPyuBE2M95IntUzkJJ2CwejCf55.cW/fF/i',
           TRUE,
           @person_id
       );

-- 4. Roles
INSERT INTO rol (
    rol_id,
    name,
    description,
    is_active
)
VALUES
    (
        UUID(),
        'ADMIN',
        'Administrador del sistema',
        TRUE
    ),
    (
        UUID(),
        'OPERADOR',
        'Operador del sistema de asistencia',
        TRUE
    );

-- 5. Permisos
INSERT INTO permission (
    permission_id,
    code,
    name,
    description,
    module,
    action,
    is_active
)
VALUES
    (
        UUID(),
        'USER_READ',
        'Consultar usuarios',
        'Permite consultar usuarios registrados',
        'USER',
        'READ',
        TRUE
    ),
    (
        UUID(),
        'USER_CREATE',
        'Registrar usuarios',
        'Permite registrar nuevos usuarios',
        'USER',
        'CREATE',
        TRUE
    ),
    (
        UUID(),
        'ATTENDANCE_READ',
        'Consultar asistencias',
        'Permite consultar registros de asistencia',
        'ATTENDANCE',
        'READ',
        TRUE
    ),
    (
        UUID(),
        'ATTENDANCE_CREATE',
        'Registrar asistencias',
        'Permite registrar asistencias',
        'ATTENDANCE',
        'CREATE',
        TRUE
    ),
    (
        UUID(),
        'REPORT_READ',
        'Consultar reportes',
        'Permite consultar reportes del sistema',
        'REPORT',
        'READ',
        TRUE
    );

-- 6. Asignar ambos roles al usuario
INSERT INTO user_rol (
    user_rol_id,
    user_id,
    rol_id
)
SELECT
    UUID(),
    @user_id,
    r.rol_id
FROM rol r
WHERE r.name IN ('ADMIN', 'OPERADOR');

-- 7. ADMIN recibe todos los permisos
INSERT INTO rol_permission (
    rol_permission_id,
    rol_id,
    permission_id
)
SELECT
    UUID(),
    r.rol_id,
    p.permission_id
FROM rol r
         CROSS JOIN permission p
WHERE r.name = 'ADMIN';

-- 8. OPERADOR recibe solo permisos de asistencia
INSERT INTO rol_permission (
    rol_permission_id,
    rol_id,
    permission_id
)
SELECT
    UUID(),
    r.rol_id,
    p.permission_id
FROM rol r
         CROSS JOIN permission p
WHERE r.name = 'OPERADOR'
  AND p.code IN (
                 'ATTENDANCE_READ',
                 'ATTENDANCE_CREATE'
    );
