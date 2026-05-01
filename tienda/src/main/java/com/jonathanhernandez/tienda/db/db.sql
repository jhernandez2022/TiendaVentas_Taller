drop database tienda_db_in5bm;
create database tienda_db_in5bm;
use tienda_db_in5bm;

-- tabla clientes
create table clientes (
 dpi_cliente int primary key,
 nombre_cliente varchar(50),
 apellido_cliente varchar(50),
 direccion varchar(100),
 estado int
);

-- tabla usuarios
create table usuarios (
codigo_usuario int auto_increment primary key,
username varchar(45),
password varchar(45),
email varchar(60),
rol varchar(45),
estado int
);

-- tabla productos
create table productos (
codigo_producto int auto_increment primary key,
nombre_producto varchar(60),
precio decimal(10,2),
stock int,
estado int
);

-- tabla ventas
create table ventas (
codigo_venta int auto_increment primary key,
fecha_venta date,
total decimal(10,2),
estado int,
clientes_dpi_cliente int,
usuarios_codigo_usuario int,

constraint fk_venta_cliente
foreign key (clientes_dpi_cliente)
references clientes(dpi_cliente)
on delete cascade
on update cascade,

constraint fk_venta_usuario
foreign key (usuarios_codigo_usuario)
references usuarios(codigo_usuario)
on delete cascade
on update cascade
);

-- tabla detalle venta
create table detalleventa (
codigo_detalle_venta int auto_increment primary key,
cantidad int,
precio_unitario decimal(10,2),
subtotal decimal(10,2),
productos_codigo_producto int,
ventas_codigo_venta int,

constraint fk_detalle_producto
foreign key (productos_codigo_producto)
references productos(codigo_producto)
on delete cascade
on update cascade,
constraint fk_detalle_venta
foreign key (ventas_codigo_venta)
references ventas(codigo_venta)
on delete cascade
on update cascade
);