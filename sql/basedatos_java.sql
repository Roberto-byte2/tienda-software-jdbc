CREATE DATABASE if not exists tienda_software;
--
USE tienda_software;
--
CREATE TABLE IF NOT EXISTS creadores (
idcreador int auto_increment primary key,
nombre varchar(50) not null unique,
descripcion varchar(150) not null,
pais varchar(40),
fechafundacion date);
--
CREATE TABLE IF NOT EXISTS licencias (
idlicencia int auto_increment primary key,
nombre varchar(40) not null unique,
descripcion varchar(150) not null,
tipolicencia varchar(30) not null,
fechacreacion date);
--
CREATE TABLE IF NOT EXISTS softwarelibre (
idsoftwarelibre int auto_increment primary key,
nombre varchar(50) not null unique,
descripcion varchar(150) not null,
idcreador int not null,
idlicencia int not null,
sistemaoperativo varchar(30) not null,
tipoproducto varchar(30) not null,
fechapublicacion date);
--
CREATE TABLE IF NOT EXISTS softwareprivado (
idsoftwareprivado int auto_increment primary key,
nombre varchar(50) not null unique,
descripcion varchar(150) not null,
idcreador int not null,
idlicencia int not null,
precio decimal(10,2) not null,
ram varchar(30) not null,
procesador varchar(30) not null,
tipoproducto varchar(30) not null,
sistemaoperativo varchar(30) not null,
fechapublicacion date);
--
alter table softwarelibre
add foreign key (idcreador) references creadores(idcreador),
add foreign key (idlicencia) references licencias(idlicencia);
--
alter table softwareprivado
add foreign key (idcreador) references creadores(idcreador),
add foreign key (idlicencia) references licencias(idlicencia);
--
create function existeNombreCreador (f_nombre varchar(50))
returns bit
deterministic
reads sql data
begin
	if exists (select 1 from creadores where nombre like f_nombre) then
		return 1;
	end if;
	return 0;
end;
--
create function existeNombreLicencia (f_nombre varchar(40))
returns bit
deterministic
reads sql data
begin
	if exists (select 1 from licencias where nombre like f_nombre) then
		return 1;
	end if;
	return 0;
end;
--
create function existeSoftwareLibre (f_nombre varchar(50))
returns bit
deterministic
reads sql data
begin
	if exists (select 1 from softwarelibre where nombre like f_nombre) then
		return 1;
	end if;
	return 0;
end;
--
create function existeSoftwarePrivado (f_nombre varchar(50))
returns bit
deterministic
reads sql data
begin
	if exists (select 1 from softwareprivado where nombre like f_nombre) then
		return 1;
	end if;
	return 0;
end;