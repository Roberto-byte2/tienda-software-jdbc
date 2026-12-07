CREATE DATABASE if not exists tienda_software;
--
USE tienda_software;
--
CREATE TABLE IF NOT EXISTS creadores (
idcreador int auto_increment primary key,
nombre varchar(50) not null unique,
descripcion varchar(150) not null,
pais varchar(40),
fecha_fundacion date);
--
CREATE TABLE IF NOT EXISTS licencias (
idlicencia int auto_increment primary key,
nombre varchar(40) not null unique,
descripcion varchar(150) not null,
tipolicencia varchar(30) not null,
fechacreacion date);
--
CREATE TABLE IF NOT EXISTS software_libre (
idsoftwarelibre int auto_increment primary key,
nombre varchar(50) not null unique,
descripcion varchar(150) not null,
idcreador int not null,
idlicencia int not null,
sistemaoperativo varchar(30) not null,
tipoproducto varchar(30) not null,
fechapublicacion date);
--
CREATE TABLE IF NOT EXISTS software_privado (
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
alter table software_libre
add foreign key (idcreador) references creadores(idcreador),
add foreign key (idlicencia) references licencias(idlicencia);
--
alter table software_privado
add foreign key (idcreador) references creadores(idcreador),
add foreign key (idlicencia) references licencias(idlicencia);
--
create function existeNombreCreador (f_nombre varchar(50))
returns bit
deterministic
reads sql data
begin
	declare i int;
	set i=0;
	while (i<(select max(idcreador) from creadores)) do
	if ((select nombre from creadores
		 where idcreador=(i+1)) like f_nombre)
	then return 1;
	end if;
	set i=i+1;
	end while;
	return 0;
end;
--
create function existeNombreLicencia (f_nombre varchar(40))
returns bit
deterministic
reads sql data
begin
	declare i int;
	set i=0;
	while (i<(select max(idlicencia) from licencias)) do
	if ((select nombre from licencias
		 where idlicencia=(i+1)) like f_nombre)
	then return 1;
	end if;
	set i=i+1;
	end while;
	return 0;
end;
--
create function existeSoftwareLibre (f_nombre varchar(50))
returns bit
deterministic
reads sql data
begin
	declare i int;
	set i=0;
	while (i<(select max(idsoftwarelibre) from software_libre)) do
	if ((select nombre from software_libre
		 where idsoftwarelibre=(i+1)) like f_nombre)
	then return 1;
	end if;
	set i=i+1;
	end while;
	return 0;
end;
--
create function existeSoftwarePrivado (f_nombre varchar(50))
returns bit
deterministic
reads sql data
begin
	declare i int;
	set i=0;
	while (i<(select max(idsoftwareprivado) from software_privado)) do
	if ((select nombre from software_privado
		 where idsoftwareprivado=(i+1)) like f_nombre)
	then return 1;
	end if;
	set i=i+1;
	end while;
	return 0;
end;