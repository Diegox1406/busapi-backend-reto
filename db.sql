CREATE DATABASE busesbd;

--Tabla de marcas de bus
CREATE TABLE marca (
    idmar SERIAL PRIMARY KEY,
    nombre VARCHAR(50) NOT NULL UNIQUE
);

--Tabla de buses
CREATE TABLE bus (
    idbus SERIAL PRIMARY KEY,
    numero_bus VARCHAR(50) NOT NULL UNIQUE,
    placa VARCHAR(10) NOT NULL UNIQUE,
    fecha_creacion TIMESTAMP WITH TIME ZONE DEFAULT NOW(),
    caracteristicas TEXT,
    idmar INTEGER NOT NULL REFERENCES marca(idmar),
    activo BOOLEAN NOT NULL DEFAULT TRUE
);

--Insertar datos en la tabla marca
INSERT INTO marca (nombre)
VALUES ('Volvo'),('Scania'),('Fiat'),('Hyundai'),('JAC');

--Insertar datos en la tabla buse
INSERT INTO bus (numero_bus, placa, caracteristicas, idmar, activo)
VALUES ('0001','AAA-000','Bus de color rojo, con dos pisos y 100 asientos',1,true),
       ('0002','BBB-111','Bus de color amarillo, con internet y 50 asientos',2,true),
       ('0003','CCC-222','Bus de color azul, con 30 ruedas y 40 asientos',3,true),
       ('0004','DDD-333','Bus de color verde, con dos pisos y 120 asientos',4,true),
       ('0005','EEE-444','Bus de color naranaja, con 7 puertas y 70 asientos',5,true);