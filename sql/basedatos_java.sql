CREATE DATABASE IF NOT EXISTS tienda_software;
--
USE tienda_software;
--
CREATE TABLE IF NOT EXISTS creadores (
    idcreador INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(50) NOT NULL UNIQUE,
    descripcion VARCHAR(150) NOT NULL,
    pais VARCHAR(40),
    fechafundacion DATE
);
--
CREATE TABLE IF NOT EXISTS licencias (
    idlicencia INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(40) NOT NULL UNIQUE,
    descripcion VARCHAR(150) NOT NULL,
    tipolicencia VARCHAR(30) NOT NULL,
    fechacreacion DATE
);
--
CREATE TABLE IF NOT EXISTS softwarelibre (
    idsoftwarelibre INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(50) NOT NULL UNIQUE,
    descripcion VARCHAR(150) NOT NULL,
    idcreador INT NOT NULL,
    idlicencia INT NOT NULL,
    sistemaoperativo VARCHAR(30) NOT NULL,
    tipoproducto VARCHAR(30) NOT NULL,
    fechapublicacion DATE
);
--
CREATE TABLE IF NOT EXISTS softwareprivado (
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
    fechapublicacion DATE
);
--
ALTER TABLE softwarelibre
    ADD FOREIGN KEY (idcreador) REFERENCES creadores(idcreador),
    ADD FOREIGN KEY (idlicencia) REFERENCES licencias(idlicencia);
--
ALTER TABLE softwareprivado
    ADD FOREIGN KEY (idcreador) REFERENCES creadores(idcreador),
    ADD FOREIGN KEY (idlicencia) REFERENCES licencias(idlicencia);
--
DROP FUNCTION IF EXISTS existeNombreCreador;
--
CREATE FUNCTION existeNombreCreador(f_nombre VARCHAR(50))
RETURNS TINYINT(1)
DETERMINISTIC
READS SQL DATA
BEGIN
    DECLARE existe INT DEFAULT 0;

    SELECT COUNT(*)
    INTO existe
    FROM creadores
    WHERE LOWER(TRIM(nombre)) = LOWER(TRIM(f_nombre))
    LIMIT 1;

    RETURN IF(existe > 0, 1, 0);
END;
--
DROP FUNCTION IF EXISTS existeNombreLicencia;
--
CREATE FUNCTION existeNombreLicencia(f_nombre VARCHAR(40))
RETURNS BIT
DETERMINISTIC
READS SQL DATA
BEGIN
    IF EXISTS (SELECT 1 FROM licencias WHERE nombre = f_nombre) THEN
        RETURN 1;
    END IF;
    RETURN 0;
END;
--
DROP FUNCTION IF EXISTS existeSoftwareLibre;
--
CREATE FUNCTION existeSoftwareLibre(f_nombre VARCHAR(50))
RETURNS BIT
DETERMINISTIC
READS SQL DATA
BEGIN
    IF EXISTS (SELECT 1 FROM softwarelibre WHERE nombre = f_nombre) THEN
        RETURN 1;
    END IF;
    RETURN 0;
END;
--
DROP FUNCTION IF EXISTS existeSoftwarePrivado;
--
CREATE FUNCTION existeSoftwarePrivado(f_nombre VARCHAR(50))
RETURNS BIT
DETERMINISTIC
READS SQL DATA
BEGIN
    IF EXISTS (SELECT 1 FROM softwareprivado WHERE nombre = f_nombre) THEN
        RETURN 1;
    END IF;
    RETURN 0;
END;