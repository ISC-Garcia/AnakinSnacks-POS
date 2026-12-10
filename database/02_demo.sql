-- Ejecutar una sola vez sobre una base recién creada.
-- Acceso de demostración: empleados 1 (gerente), 2 (encargado) y 3 (cajero).
-- Los tres usan SnacksDemo1234. Son cuentas ficticias para una instalación local.
USE tiendasnacks;
START TRANSACTION;
INSERT INTO empleado (IdEmpleado, Nombre, ApellidoPaterno, ApellidoMaterno, Permisos, Tipo, Contrasena) VALUES
    (1, 'Gerente', 'De', 'Prueba', '1', 'Gerente', '$2a$10$J8l25xeRegfxlvabu5sdWO8Z2f309Iy70qYlpx3cs.kt6adSWp4ie'),
    (2, 'Encargado', 'De', 'Prueba', '1', 'Encargado', '$2a$10$J8l25xeRegfxlvabu5sdWO8Z2f309Iy70qYlpx3cs.kt6adSWp4ie'),
    (3, 'Cajero', 'De', 'Prueba', '0', 'Cajero', '$2a$10$J8l25xeRegfxlvabu5sdWO8Z2f309Iy70qYlpx3cs.kt6adSWp4ie');
INSERT INTO cliente (IdCliente, Nombre, ApellidoPaterno, ApellidoMaterno, Correo)
VALUES (1, 'Público', 'En', 'General', '');
INSERT INTO producto (IdProducto, Nombre, PrecioEmpleado, PrecioInvitado, Stock, FechaCaducidad, Categoria) VALUES
    (1, 'Papas de prueba', 12.00, 15.00, 25, CURDATE() + INTERVAL 90 DAY, 'Botanas'),
    (2, 'Agua de prueba', 10.00, 12.00, 30, CURDATE() + INTERVAL 180 DAY, 'Bebidas');
COMMIT;
