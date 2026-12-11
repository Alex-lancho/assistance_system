-- ============================================================
-- V1__create_initial_schema.sql
-- ============================================================


-- ============================================================
-- 1. STUDENT
-- ============================================================

CREATE TABLE student (
     student_id VARCHAR(36) NOT NULL,

     career VARCHAR(60) NOT NULL,
     faculty VARCHAR(60),

     state ENUM('ESTUDIANTE', 'EGRESADO'),

     email VARCHAR(60) NOT NULL,
     code CHAR(6) NOT NULL,

     created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
     updated_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP
         ON UPDATE CURRENT_TIMESTAMP,

     CONSTRAINT pk_student
         PRIMARY KEY (student_id),

     CONSTRAINT uk_student_email
         UNIQUE (email),

     CONSTRAINT uk_student_code
         UNIQUE (code)
) ENGINE = InnoDB
  DEFAULT CHARSET = utf8mb4
  COLLATE = utf8mb4_unicode_ci;


-- ============================================================
-- 2. PERSON
-- ============================================================

CREATE TABLE person (
    person_id VARCHAR(36) NOT NULL,

    name VARCHAR(60) NOT NULL,
    last_name VARCHAR(60) NOT NULL,

    dni CHAR(8) NOT NULL,

    image_url TEXT,

    gender CHAR(1),

    phone_number VARCHAR(11),

    type VARCHAR(80) NOT NULL,

    occupation VARCHAR(60),

    student_id VARCHAR(36),

    created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP
        ON UPDATE CURRENT_TIMESTAMP,

    CONSTRAINT pk_person
        PRIMARY KEY (person_id),

    CONSTRAINT uk_person_dni
        UNIQUE (dni),

    CONSTRAINT fk_person_student
        FOREIGN KEY (student_id)
            REFERENCES student(student_id)
            ON DELETE SET NULL
            ON UPDATE CASCADE
) ENGINE = InnoDB
  DEFAULT CHARSET = utf8mb4
  COLLATE = utf8mb4_unicode_ci;


-- ============================================================
-- 3. USER
-- ============================================================

CREATE TABLE `user` (
    user_id VARCHAR(36) NOT NULL,

    email VARCHAR(60) NOT NULL,

    password VARCHAR(255) NOT NULL,

    state BOOLEAN NOT NULL DEFAULT TRUE,

    person_id VARCHAR(36) NOT NULL,

    created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP
        ON UPDATE CURRENT_TIMESTAMP,

    CONSTRAINT pk_user
        PRIMARY KEY (user_id),

    CONSTRAINT uk_user_email
        UNIQUE (email),

    CONSTRAINT uk_user_person
        UNIQUE (person_id),

    CONSTRAINT fk_user_person
        FOREIGN KEY (person_id)
            REFERENCES person(person_id)
            ON DELETE RESTRICT
            ON UPDATE CASCADE
) ENGINE = InnoDB
  DEFAULT CHARSET = utf8mb4
  COLLATE = utf8mb4_unicode_ci;


-- ============================================================
-- 4. READER
-- ============================================================

CREATE TABLE reader (
    reader_id VARCHAR(36) NOT NULL,

    name VARCHAR(80) NOT NULL,

    code VARCHAR(45) NOT NULL,

    status BOOLEAN NOT NULL DEFAULT TRUE,

    address VARCHAR(150) NOT NULL,

    type_of_reader ENUM(
        'ENTRADA',
        'SALIDA',
        'MIX'
    ) NOT NULL,

    created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP
        ON UPDATE CURRENT_TIMESTAMP,

    CONSTRAINT pk_reader
        PRIMARY KEY (reader_id),

    CONSTRAINT uk_reader_code
        UNIQUE (code)
) ENGINE = InnoDB
  DEFAULT CHARSET = utf8mb4
  COLLATE = utf8mb4_unicode_ci;


-- ============================================================
-- 5. ATTENDANCE
-- ============================================================

CREATE TABLE attendance (
    attendance_id VARCHAR(36) NOT NULL,

    type VARCHAR(45) NOT NULL,

    date_attendance DATETIME NOT NULL,

    day ENUM(
        'LUNES',
        'MARTES',
        'MIERCOLES',
        'JUEVES',
        'VIERNES',
        'SABADO',
        'DOMINGO'
    ),

    reader_id VARCHAR(36) NOT NULL,

    person_id VARCHAR(36) NOT NULL,

    created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP
        ON UPDATE CURRENT_TIMESTAMP,

    CONSTRAINT pk_attendance
        PRIMARY KEY (attendance_id),

    CONSTRAINT fk_attendance_reader
        FOREIGN KEY (reader_id)
            REFERENCES reader(reader_id)
            ON DELETE RESTRICT
            ON UPDATE CASCADE,

    CONSTRAINT fk_attendance_person
        FOREIGN KEY (person_id)
            REFERENCES person(person_id)
            ON DELETE RESTRICT
            ON UPDATE CASCADE,

    INDEX idx_attendance_person (person_id),

    INDEX idx_attendance_reader (reader_id),

    INDEX idx_attendance_date (date_attendance),

    INDEX idx_attendance_person_date (
        person_id,
        date_attendance
    )
) ENGINE = InnoDB
  DEFAULT CHARSET = utf8mb4
  COLLATE = utf8mb4_unicode_ci;


-- ============================================================
-- 6. NOTIFICATION
-- ============================================================

CREATE TABLE notification (
    notification_id VARCHAR(36) NOT NULL,

    title VARCHAR(100) NOT NULL,

    message VARCHAR(255) NOT NULL,

    type VARCHAR(45) NOT NULL,

    is_read BOOLEAN NOT NULL DEFAULT FALSE,

    attendance_id VARCHAR(36),

    created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP
      ON UPDATE CURRENT_TIMESTAMP,

    CONSTRAINT pk_notification
      PRIMARY KEY (notification_id),

    CONSTRAINT fk_notification_attendance
      FOREIGN KEY (attendance_id)
          REFERENCES attendance(attendance_id)
          ON DELETE SET NULL
          ON UPDATE CASCADE,

    INDEX idx_notification_attendance (attendance_id),

    INDEX idx_notification_created_at (created_at)
) ENGINE = InnoDB
  DEFAULT CHARSET = utf8mb4
  COLLATE = utf8mb4_unicode_ci;


-- ============================================================
-- 7. PERMISSION
-- ============================================================

CREATE TABLE permission (
    permission_id VARCHAR(36) NOT NULL,

    code VARCHAR(80) NOT NULL,

    name VARCHAR(80) NOT NULL,

    description VARCHAR(255),

    module VARCHAR(80),

    action VARCHAR(80),

    is_active BOOLEAN NOT NULL DEFAULT TRUE,

    created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP
        ON UPDATE CURRENT_TIMESTAMP,

    CONSTRAINT pk_permission
        PRIMARY KEY (permission_id),

    CONSTRAINT uk_permission_code
        UNIQUE (code)
) ENGINE = InnoDB
  DEFAULT CHARSET = utf8mb4
  COLLATE = utf8mb4_unicode_ci;


-- ============================================================
-- 8. ROL
-- ============================================================

CREATE TABLE rol (
    rol_id VARCHAR(36) NOT NULL,

    name VARCHAR(80) NOT NULL,

    description VARCHAR(250),

    is_active BOOLEAN NOT NULL DEFAULT TRUE,

    created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,

    CONSTRAINT pk_rol
     PRIMARY KEY (rol_id),

    CONSTRAINT uk_rol_name
     UNIQUE (name)
) ENGINE = InnoDB
  DEFAULT CHARSET = utf8mb4
  COLLATE = utf8mb4_unicode_ci;


-- ============================================================
-- 9. USER_ROL
-- ============================================================

CREATE TABLE user_rol (
    user_rol_id VARCHAR(36) NOT NULL,

    user_id VARCHAR(36) NOT NULL,

    rol_id VARCHAR(36) NOT NULL,

    CONSTRAINT pk_user_rol
      PRIMARY KEY (user_rol_id),

    CONSTRAINT uk_user_rol
      UNIQUE (user_id, rol_id),

    CONSTRAINT fk_user_rol_user
      FOREIGN KEY (user_id)
          REFERENCES `user`(user_id)
          ON DELETE CASCADE
          ON UPDATE CASCADE,

    CONSTRAINT fk_user_rol_rol
      FOREIGN KEY (rol_id)
          REFERENCES rol(rol_id)
          ON DELETE CASCADE
          ON UPDATE CASCADE,

    INDEX idx_user_rol_user (user_id),

    INDEX idx_user_rol_rol (rol_id)
) ENGINE = InnoDB
  DEFAULT CHARSET = utf8mb4
  COLLATE = utf8mb4_unicode_ci;


-- ============================================================
-- 10. ROL_PERMISSION
-- ============================================================

CREATE TABLE rol_permission (
    rol_permission_id VARCHAR(36) NOT NULL,

    rol_id VARCHAR(36) NOT NULL,

    permission_id VARCHAR(36) NOT NULL,

    CONSTRAINT pk_rol_permission
        PRIMARY KEY (rol_permission_id),

    CONSTRAINT uk_rol_permission
        UNIQUE (rol_id, permission_id),

    CONSTRAINT fk_rol_permission_rol
        FOREIGN KEY (rol_id)
            REFERENCES rol(rol_id)
            ON DELETE CASCADE
            ON UPDATE CASCADE,

    CONSTRAINT fk_rol_permission_permission
        FOREIGN KEY (permission_id)
            REFERENCES permission(permission_id)
            ON DELETE CASCADE
            ON UPDATE CASCADE,

    INDEX idx_rol_permission_rol (rol_id),

    INDEX idx_rol_permission_permission (permission_id)
) ENGINE = InnoDB
  DEFAULT CHARSET = utf8mb4
  COLLATE = utf8mb4_unicode_ci;


-- ============================================================
-- 11. NOTIFICATION_USER
-- ============================================================

CREATE TABLE notification_user (
    notification_user_id VARCHAR(36) NOT NULL,

    notification_id VARCHAR(36) NOT NULL,

    user_id VARCHAR(36) NOT NULL,

    CONSTRAINT pk_notification_user
       PRIMARY KEY (notification_user_id),

    CONSTRAINT uk_notification_user
       UNIQUE (notification_id, user_id),

    CONSTRAINT fk_notification_user_notification
       FOREIGN KEY (notification_id)
           REFERENCES notification(notification_id)
           ON DELETE CASCADE
           ON UPDATE CASCADE,

    CONSTRAINT fk_notification_user_user
       FOREIGN KEY (user_id)
           REFERENCES `user`(user_id)
           ON DELETE CASCADE
           ON UPDATE CASCADE,

    INDEX idx_notification_user_notification (notification_id),

    INDEX idx_notification_user_user (user_id)
) ENGINE = InnoDB
  DEFAULT CHARSET = utf8mb4
  COLLATE = utf8mb4_unicode_ci;


CREATE TABLE refresh_token (
    refresh_token_id CHAR(36) PRIMARY KEY,
    user_id CHAR(36) NOT NULL,
    token_hash VARCHAR(255) NOT NULL,
    expires_at DATETIME NOT NULL,
    revoked BOOLEAN NOT NULL DEFAULT FALSE,
    created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP
);