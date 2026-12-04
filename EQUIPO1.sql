-- DULCE MARIA AYALA ORTEGA 25131000
-- PEDRO ALEJANDRO GARZA AGUILAR 25130754


CREATE DATABASE equipo1;
USE equipo1;

-- TABLAS ENTIDADES FERES
CREATE TABLE persona(
	id 			INTEGER PRIMARY KEY NOT NULL UNIQUE AUTO_INCREMENT,
    prNom 		VARCHAR(25) NOT NULL,
    sgNom 		VARCHAR(25),
    apPat 		VARCHAR(25) NOT NULL,
    apMat 		VARCHAR(25),
    fechaNac 	DATE NOT NULL
    CONSTRAINT chk_persona_fechaNac CHECK(YEAR(fechaNac) BETWEEN 1920 AND 2100)
);

CREATE TABLE membresia(
	id 				INTEGER PRIMARY KEY NOT NULL UNIQUE AUTO_INCREMENT,
    tipo 			VARCHAR(30) NOT NULL,
    costoMensual 	DOUBLE NOT NULL
);

CREATE TABLE sucursal(
	id 				INTEGER PRIMARY KEY NOT NULL UNIQUE,
    nombreSucursal 	VARCHAR(40) NOT NULL,
    calle			VARCHAR(30) NOT NULL,
    num				VARCHAR(7) NOT NULL,
    col				VARCHAR(30) NOT NULL,
    cd				VARCHAR(30) NOT NULL,
    cp				VARCHAR(5) NOT NULL,
    CONSTRAINT chk_sucursal_cp_1 CHECK(cp regexp '^[0-9]{5}$')
);

CREATE TABLE maquina(
	id			INTEGER PRIMARY KEY NOT NULL UNIQUE AUTO_INCREMENT,
    marca		VARCHAR(25) NOT NULL,
    modelo		VARCHAR(30) NOT NULL,
    idSucursal	INTEGER NOT NULL,
    numSala		INTEGER NOT NULL
);

CREATE TABLE clase(
	id				INTEGER PRIMARY KEY NOT NULL UNIQUE,
    nombreClase		VARCHAR(30) NOT NULL,
    horario			VARCHAR(15) NOT NULL,
    idInstructor	INTEGER NOT NULL,
    CONSTRAINT chk_clase_horario_1 CHECK(horario regexp '^([01][0-9]|2[0-3]):[0-5][0-9]-([01][0-9]|2[0-3]):[0-5][0-9]$')
);

CREATE TABLE certificacion(
	id		INTEGER PRIMARY KEY NOT NULL UNIQUE,
    nombre	VARCHAR(40) NOT NULL
);

-- TABLAS ENTIDADES HERENCIAS
CREATE TABLE cliente(
	id					INTEGER PRIMARY KEY NOT NULL UNIQUE,
    fechaRegistro		DATE NOT NULL,
    idMembresia			INTEGER NULL,
    duracion			INTEGER NULL,
    fechaAdquisicion 	DATE NULL,
    idReferente			INTEGER NULL,
    CONSTRAINT fk_cliente_persona1 FOREIGN KEY (id) REFERENCES persona(id) ON DELETE CASCADE,
    CONSTRAINT fk_cliente_membresia1 FOREIGN KEY (idMembresia) REFERENCES membresia(id) ON DELETE SET NULL,
    CONSTRAINT fk_cliente_cliente1 FOREIGN KEY (idReferente) REFERENCES cliente(id) ON DELETE SET NULL
);

CREATE TABLE empleado(
	id				INTEGER NOT NULL PRIMARY KEY UNIQUE,
    fechaContrato	DATE NOT NULL,
    idSupervisor	INTEGER NULL,
    CONSTRAINT fk_empleado_persona1 FOREIGN KEY (id) REFERENCES persona(id)  ON DELETE CASCADE,
    CONSTRAINT fk_empleado_empleado1 FOREIGN KEY (idSupervisor) REFERENCES empleado(id) ON DELETE SET NULL
);

CREATE TABLE instructor(
	id				INTEGER NOT NULL PRIMARY KEY UNIQUE,
    telefono		VARCHAR(14) NOT NULL UNIQUE,
    correo			VARCHAR(55) NOT NULL UNIQUE,
    horario			VARCHAR(11) NOT NULL,
    CONSTRAINT fk_instructor_empleado1 FOREIGN KEY (id) REFERENCES empleado(id) ON DELETE CASCADE,
    CONSTRAINT chk_instructor_telefono_1 CHECK(telefono regexp '^\\+[0-9]{13}$'),
    CONSTRAINT chk_instructor_correo_1 CHECK(correo regexp '^[0-9a-zA-Z._%+-]+@[0-9a-zA-Z.-]+\\.[a-zA-Z]{2,}$'),
	CONSTRAINT chk_instructor_horario_1 CHECK(horario regexp '^([01][0-9]|2[0-3]):[0-5][0-9]-([01][0-9]|2[0-3]):[0-5][0-9]$')
);

CREATE TABLE recepcionista(
	id 				INTEGER NOT NULL PRIMARY KEY UNIQUE,
    turno			VARCHAR(1) NOT NULL, 
    correo			VARCHAR(55) NOT NULL,
    idSucursal		INTEGER NOT NULL,
    CONSTRAINT fk_recepcionista_empleado1 FOREIGN KEY (id) REFERENCES empleado(id) ON DELETE CASCADE,
    CONSTRAINT fk_recepcionista_sucursal1 FOREIGN KEY (idSucursal) REFERENCES sucursal(id) ON DELETE CASCADE,
    CONSTRAINT chk_recepcionista_turno_1 CHECK(turno in ('M', 'V')),
    CONSTRAINT chk_recepcionista_correo_1 CHECK(correo regexp '^[0-9a-zA-Z._%+-]+@[0-9a-zA-Z.-]+\\.[a-zA-Z]{2,}$')
);

-- TABLAS DE ENTIDADES DEBILES
CREATE TABLE historial_medico(
	idCliente		INTEGER NOT NULL,
    id				INTEGER NOT NULL,
    descripcion		VARCHAR(150) NULL,
    fechaUltimaAct	DATE NULL,
    prNom			VARCHAR(25) NOT NULL,
    sgNom			VARCHAR(25) NULL,
    apPat			VARCHAR(30) NOT NULL,
    apMat			VARCHAR(30) NULL,
    CONSTRAINT pk_historialMed1 PRIMARY KEY (idCliente, id),
    CONSTRAINT fk_hist_med_cliente1 FOREIGN KEY (idCliente) REFERENCES cliente(id) ON DELETE CASCADE,
    CONSTRAINT chk_historial_fechaAct CHECK(YEAR(fechaUltimaAct) BETWEEN 1920 AND 2100)
);

CREATE TABLE visita(
	idCliente		INTEGER NOT NULL,
    id				INTEGER NOT NULL,
    fechaVisita		DATE NOT NULL,
    duracion		DOUBLE NOT NULL,
    CONSTRAINT pk_visita1 PRIMARY KEY (idCliente, id),
    CONSTRAINT fk_visita_cliente1 FOREIGN KEY (idCliente) REFERENCES cliente(id) ON DELETE CASCADE,
    CONSTRAINT chk_visita_fechaVisita CHECK(YEAR(fechaVisita) BETWEEN 2020 AND 2100)
);

CREATE TABLE sala(
	idSucursal		INTEGER NOT NULL,
    num				INTEGER NOT NULL,
    estado			VARCHAR(20),
    ultimoUso		DATE NULL,
    CONSTRAINT pk_sala1 PRIMARY KEY (idSucursal, num),
    CONSTRAINT fk_sala_sucursal1 FOREIGN KEY (idSucursal) REFERENCES sucursal(id) ON DELETE CASCADE,
    CONSTRAINT chk_sala_ultimoUso CHECK(YEAR(ultimoUso) BETWEEN 2020 AND 2100)
);

CREATE TABLE reservacion(
	idCliente			INTEGER NOT NULL,
    id					INTEGER NOT NULL,
    fechaReserva		DATE NOT NULL,
    horaInicio			VARCHAR(5) NOT NULL,
    horaFin				VARCHAR(5) NOT NULL,
	idSucursal			INTEGER NOT NULL,
    numSala				INTEGER NOT NULL,
    idClienteGenerador 	INTEGER NULL,
    idGenerador			INTEGER NULL,
    CONSTRAINT pk_reservacion1 PRIMARY KEY (idCliente, id),
    CONSTRAINT fk_reservacion_cliente1 FOREIGN KEY (idCliente) REFERENCES cliente(id) ON DELETE CASCADE,
    CONSTRAINT fk_reservacion_sala1 FOREIGN KEY (idSucursal, numSala) REFERENCES sala(idSucursal, num) ON DELETE CASCADE,
    CONSTRAINT fk_reservacion_reservacion1 FOREIGN KEY (idClienteGenerador, idGenerador) REFERENCES reservacion(idCliente, id) ON DELETE SET NULL,
    CONSTRAINT chk_rsv_hora_1 CHECK(horaInicio regexp '^([01][0-9]|2[0-3]):[0-5][0-9]$'),
    CONSTRAINT chk_rsv_hora_2 CHECK(horaFin regexp '^([01][0-9]|2[0-3]):[0-5][0-9]$'),
    CONSTRAINT chk_reservacion_fechaRes CHECK(YEAR(fechaReserva) BETWEEN 2020 AND 2100),
    CONSTRAINT chk_reservacion_horas CHECK(horaFin > horaInicio)
);

CREATE TABLE mantenimiento(
	idMaquina 			INTEGER NOT NULL,
    folio				INTEGER NOT NULL,
    fechaMantenimiento	DATE NOT NULL,
    horaInicio			VARCHAR(5) NOT NULL,
	horaFin				VARCHAR(5) NULL,
    CONSTRAINT pk_mantenimiento PRIMARY KEY (idMaquina, folio),
    CONSTRAINT fk_mantenimiento_maquina1 FOREIGN KEY (idMaquina) REFERENCES maquina(id) ON DELETE CASCADE,
    CONSTRAINT chk_mtto_hora_1 CHECK(horaInicio regexp '^([01][0-9]|2[0-3]):[0-5][0-9]$'),
    CONSTRAINT chk_mtto_hora_2 CHECK(horaFin regexp '^([01][0-9]|2[0-3]):[0-5][0-9]$'),
	CONSTRAINT chk_mtto_fechaMtto CHECK(YEAR(fechaMantenimiento) BETWEEN 2020 AND 2100),
    CONSTRAINT chk_mtto_horas CHECK(horaFin > horaInicio)
);

CREATE TABLE playlist(
	idSucursal			INTEGER NOT NULL,
    id					INTEGER NOT NULL,
    nombre				VARCHAR(25) NOT NULL,
    cantidadCanciones	INTEGER NOT NULL,
    fechaReproduccion	DATE NOT NULL,
    CONSTRAINT pk_playlist1 PRIMARY KEY (idSucursal, id),
    CONSTRAINT fk_playlist_sucursal1 FOREIGN KEY (idSucursal) REFERENCES sucursal(id) ON DELETE CASCADE,
	CONSTRAINT chk_playlist_fecha CHECK(YEAR(fechaReproduccion) BETWEEN 2020 AND 2100)
);

CREATE TABLE sesion(
	idClase			INTEGER NOT NULL,
    id				INTEGER NOT NULL,
    fecha 			DATE NOT NULL,
	numAsistentes	INTEGER NOT NULL,
    CONSTRAINT pk_sesion1 PRIMARY KEY (idClase, id),
    CONSTRAINT fk_sesion_clase1 FOREIGN KEY (idClase) REFERENCES clase(id) ON DELETE CASCADE,
    CONSTRAINT chk_sesion_asistentes_1 CHECK(numAsistentes > 0),
	CONSTRAINT chk_sesion_fecha CHECK(YEAR(fecha) BETWEEN 2020 AND 2100)
);

-- TABLAS ATRIBUTOS MULTIVALUADOS
CREATE TABLE cliente_telefono(
	idCliente		INTEGER NOT NULL,
    telefono		VARCHAR(14) NOT NULL,
    CONSTRAINT pk_cliente_telefono1 PRIMARY KEY (idCliente, telefono),
    CONSTRAINT fk_telefono_cliente1 FOREIGN KEY (idCliente) REFERENCES cliente(id) ON DELETE CASCADE,
    CONSTRAINT chk_cliente_telefono_1 CHECK(telefono regexp '^\\+[0-9]{13}$')
);

CREATE TABLE clase_clasificacion(
	idClase 		INTEGER NOT NULL,
    clasificacion	VARCHAR(50) NOT NULL,
    CONSTRAINT pk_clase_clasificacion1 PRIMARY KEY (idClase, clasificacion),
    CONSTRAINT fk_clasificacion_clase1 FOREIGN KEY (idClase) REFERENCES clase(id) ON DELETE CASCADE
);

CREATE TABLE certificacion_clasificacion(
	idCertificacion		INTEGER NOT NULL,
	clasificacion		VARCHAR(50) NOT NULL,
    CONSTRAINT pk_certificacion_clasificacion1 PRIMARY KEY (idCertificacion, clasificacion),
    CONSTRAINT fk_clasificacion_certificacion1 FOREIGN KEY (idCertificacion) REFERENCES certificacion(id) ON DELETE CASCADE
);

CREATE TABLE historial_hospital(
	idCliente		INTEGER NOT NULL,
    idHistorial		INTEGER NOT NULL,
    hospital		VARCHAR(30) NOT NULL,
    CONSTRAINT pk_historial_hospital1 PRIMARY KEY (idCliente, idHistorial, hospital),
    CONSTRAINT fk_hospital_historial1 FOREIGN KEY (idCliente, idHistorial) REFERENCES historial_medico(idCliente, id) ON DELETE CASCADE
);

-- TABLAS DE RELACIONES N:M
CREATE TABLE cliente_sesion(
	idCliente	INTEGER NOT NULL,
    idClase 	INTEGER NOT NULL,
    idSesion	INTEGER NOT NULL,
    CONSTRAINT pk_cliente_sesion1 PRIMARY KEY (idCliente, idClase, idSesion),
    CONSTRAINT fk_cs_cliente1 FOREIGN KEY (idCliente) REFERENCES cliente(id) ON DELETE CASCADE,
    CONSTRAINT fk_cs_sesion1 FOREIGN KEY (idClase, idSesion) REFERENCES sesion(idClase, id) ON DELETE CASCADE
);

CREATE TABLE instructor_certificacion(
	idInstructor		INTEGER NOT NULL,
    idCertificacion		INTEGER NOT NULL,
    validez				INTEGER NOT NULL,
    fechaCertificacion	DATE NOT NULL,
    CONSTRAINT pk_instructor_certificacion1 PRIMARY KEY (idInstructor, idCertificacion),
    CONSTRAINT fk_ic_instructor1 FOREIGN KEY (idInstructor) REFERENCES instructor(id),
    CONSTRAINT fk_ic_certificacion1 FOREIGN KEY (idCertificacion) REFERENCES certificacion(id),
    CONSTRAINT chk_ins_cert_validez_1 CHECK(validez > 0),
	CONSTRAINT chk_cert_fechaCertificacion CHECK(YEAR(fechaCertificacion) BETWEEN 2020 AND 2100)
);

ALTER TABLE maquina
ADD CONSTRAINT fk_maquina_sala
FOREIGN KEY (idSucursal, numSala) REFERENCES sala(idSucursal, num); 

ALTER TABLE clase
ADD CONSTRAINT fk_clase_instructor
FOREIGN KEY (idInstructor) REFERENCES instructor(id);
