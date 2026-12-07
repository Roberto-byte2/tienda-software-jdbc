CREATE DATABASE IF NOT EXISTS tienda_software;
USE tienda_software;

CREATE TABLE IF NOT EXISTS creadores (
    idcreador INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(50) NOT NULL UNIQUE,
    descripcion VARCHAR(150) NOT NULL,
    pais VARCHAR(40),
    fecha_fundacion DATE
);

CREATE TABLE IF NOT EXISTS licencias (
    idlicencia INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(40) NOT NULL UNIQUE,
    descripcion VARCHAR(150) NOT NULL,
    tipolicencia VARCHAR(30) NOT NULL,
    fechacreacion DATE
);

CREATE TABLE IF NOT EXISTS software_libre (
    idsoftwarelibre INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(50) NOT NULL UNIQUE,
    descripcion VARCHAR(150) NOT NULL,
    idcreador INT NOT NULL,
    idlicencia INT NOT NULL,
    sistemaoperativo VARCHAR(30) NOT NULL,
    tipoproducto VARCHAR(30) NOT NULL,
    fechapublicacion DATE,
    FOREIGN KEY (idcreador) REFERENCES creadores(idcreador),
    FOREIGN KEY (idlicencia) REFERENCES licencias(idlicencia)
);

CREATE TABLE IF NOT EXISTS software_privado (
    idsoftwareprivado INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(50) NOT NULL UNIQUE,
    descripcion VARCHAR(150) NOT NULL,
    idcreador INT NOT NULL,
    idlicencia INT NOT NULL,
    precio DECIMAL(10,2) NOT NULL,
    ram VARCHAR(30) NOT NULL,
    procesador VARCHAR(30) NOT NULL,
    tipoproducto VARCHAR(30) NOT NULL,
    sistemaoperativo VARCHAR(30) NOT NULL,
    fechapublicacion DATE,
    FOREIGN KEY (idcreador) REFERENCES creadores(idcreador),
    FOREIGN KEY (idlicencia) REFERENCES licencias(idlicencia)
);

DELIMITER //

CREATE FUNCTION existeNombreCreador(f_nombre VARCHAR(50))
RETURNS BIT
DETERMINISTIC
READS SQL DATA
BEGIN
    IF EXISTS (SELECT 1 FROM creadores WHERE nombre = f_nombre) THEN
        RETURN 1;
    END IF;
    RETURN 0;
END //

CREATE FUNCTION existeNombreLicencia(f_nombre VARCHAR(40))
RETURNS BIT
DETERMINISTIC
READS SQL DATA
BEGIN
    IF EXISTS (SELECT 1 FROM licencias WHERE nombre = f_nombre) THEN
        RETURN 1;
    END IF;
    RETURN 0;
END //

CREATE FUNCTION existeSoftwareLibre(f_nombre VARCHAR(50))
RETURNS BIT
DETERMINISTIC
READS SQL DATA
BEGIN
    IF EXISTS (SELECT 1 FROM software_libre WHERE nombre = f_nombre) THEN
        RETURN 1;
    END IF;
    RETURN 0;
END //

CREATE FUNCTION existeSoftwarePrivado(f_nombre VARCHAR(50))
RETURNS BIT
DETERMINISTIC
READS SQL DATA
BEGIN
    IF EXISTS (SELECT 1 FROM software_privado WHERE nombre = f_nombre) THEN
        RETURN 1;
    END IF;
    RETURN 0;
END //

DELIMITER ;