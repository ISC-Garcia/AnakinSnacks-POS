CREATE DATABASE IF NOT EXISTS tiendasnacks CHARACTER SET utf8mb4;
USE tiendasnacks;

-- MySQL dump 10.13  Distrib 8.4.4, for Win64 (x86_64)
--
-- ------------------------------------------------------
-- Server version	8.4.4

/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!50503 SET NAMES utf8mb4 */;
/*!40103 SET @OLD_TIME_ZONE=@@TIME_ZONE */;
/*!40103 SET TIME_ZONE='+00:00' */;
/*!40014 SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0 */;
/*!40014 SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0 */;
/*!40101 SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='NO_AUTO_VALUE_ON_ZERO' */;
/*!40111 SET @OLD_SQL_NOTES=@@SQL_NOTES, SQL_NOTES=0 */;

--
-- Table structure for table `cliente`
--

/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `cliente` (
  `IdCliente` smallint unsigned NOT NULL AUTO_INCREMENT,
  `Nombre` varchar(25) NOT NULL,
  `ApellidoPaterno` varchar(15) NOT NULL,
  `ApellidoMaterno` varchar(15) NOT NULL,
  `NumeroTelefono` char(10) DEFAULT NULL,
  `Correo` varchar(255) NOT NULL DEFAULT '',
  PRIMARY KEY (`IdCliente`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Table structure for table `compra`
--

/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `compra` (
  `IdCompra` smallint unsigned NOT NULL AUTO_INCREMENT,
  `IdProveedor` smallint unsigned DEFAULT NULL,
  `IdEmpleado` smallint unsigned DEFAULT NULL,
  `Direccion` varchar(100) NOT NULL,
  `FechaCompra` date DEFAULT NULL,
  `HoraCompra` time DEFAULT NULL,
  PRIMARY KEY (`IdCompra`),
  KEY `IdProveedor` (`IdProveedor`),
  KEY `IdEmpleado` (`IdEmpleado`),
  CONSTRAINT `compra_ibfk_1` FOREIGN KEY (`IdProveedor`) REFERENCES `proveedor` (`IdProveedor`) ON DELETE CASCADE ON UPDATE CASCADE,
  CONSTRAINT `compra_ibfk_2` FOREIGN KEY (`IdEmpleado`) REFERENCES `empleado` (`IdEmpleado`) ON DELETE CASCADE ON UPDATE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Table structure for table `detallecompra`
--

/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `detallecompra` (
  `IdDetalleCompra` smallint unsigned NOT NULL AUTO_INCREMENT,
  `IdProducto` smallint unsigned DEFAULT NULL,
  `IdCompra` smallint unsigned DEFAULT NULL,
  `Precio` float(5,2) NOT NULL,
  `Cantidad` tinyint unsigned NOT NULL,
  PRIMARY KEY (`IdDetalleCompra`),
  KEY `IdProducto` (`IdProducto`),
  KEY `IdCompra` (`IdCompra`),
  CONSTRAINT `detallecompra_ibfk_1` FOREIGN KEY (`IdProducto`) REFERENCES `producto` (`IdProducto`) ON DELETE CASCADE ON UPDATE CASCADE,
  CONSTRAINT `detallecompra_ibfk_2` FOREIGN KEY (`IdCompra`) REFERENCES `compra` (`IdCompra`) ON DELETE CASCADE ON UPDATE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Table structure for table `detalleventa`
--

/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `detalleventa` (
  `IdDetalleVenta` smallint unsigned NOT NULL AUTO_INCREMENT,
  `IdProducto` smallint unsigned DEFAULT NULL,
  `IdTicket` smallint unsigned DEFAULT NULL,
  `Precio` float(5,2) NOT NULL,
  `Cantidad` tinyint unsigned NOT NULL,
  PRIMARY KEY (`IdDetalleVenta`),
  KEY `IdProducto` (`IdProducto`),
  KEY `IdTicket` (`IdTicket`),
  CONSTRAINT `detalleventa_ibfk_1` FOREIGN KEY (`IdProducto`) REFERENCES `producto` (`IdProducto`) ON DELETE CASCADE ON UPDATE CASCADE,
  CONSTRAINT `detalleventa_ibfk_2` FOREIGN KEY (`IdTicket`) REFERENCES `ticket` (`IdTicket`) ON DELETE CASCADE ON UPDATE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;
/*!50003 SET @saved_cs_client      = @@character_set_client */ ;
/*!50003 SET @saved_cs_results     = @@character_set_results */ ;
/*!50003 SET @saved_col_connection = @@collation_connection */ ;
/*!50003 SET character_set_client  = utf8mb4 */ ;
/*!50003 SET character_set_results = utf8mb4 */ ;
/*!50003 SET collation_connection  = utf8mb4_0900_ai_ci */ ;
/*!50003 SET @saved_sql_mode       = @@sql_mode */ ;
/*!50003 SET sql_mode              = 'ONLY_FULL_GROUP_BY,STRICT_TRANS_TABLES,NO_ZERO_IN_DATE,NO_ZERO_DATE,ERROR_FOR_DIVISION_BY_ZERO,NO_ENGINE_SUBSTITUTION' */ ;
DELIMITER ;;
/*!50003 CREATE*/ /*!50003 TRIGGER `actualizar_stock` AFTER INSERT ON `detalleventa` FOR EACH ROW BEGIN
    -- Actualizamos el stock del producto
    UPDATE Producto
    SET Stock = Stock - NEW.Cantidad
    WHERE IdProducto = NEW.IdProducto;
END */;;
DELIMITER ;
/*!50003 SET sql_mode              = @saved_sql_mode */ ;
/*!50003 SET character_set_client  = @saved_cs_client */ ;
/*!50003 SET character_set_results = @saved_cs_results */ ;
/*!50003 SET collation_connection  = @saved_col_connection */ ;

--
-- Table structure for table `empleado`
--

/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `empleado` (
  `IdEmpleado` smallint unsigned NOT NULL AUTO_INCREMENT,
  `Nombre` varchar(25) NOT NULL,
  `ApellidoPaterno` varchar(15) NOT NULL,
  `ApellidoMaterno` varchar(15) NOT NULL,
  `Permisos` char(1) NOT NULL,
  `Tipo` varchar(15) DEFAULT NULL,
  `contrasena` varchar(60) DEFAULT NULL,
  PRIMARY KEY (`IdEmpleado`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Table structure for table `generarticket`
--

/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `generarticket` (
  `IdTicket` smallint unsigned DEFAULT NULL,
  `IdEmpleado` smallint unsigned DEFAULT NULL,
  KEY `IdTicket` (`IdTicket`),
  KEY `IdEmpleado` (`IdEmpleado`),
  CONSTRAINT `generarticket_ibfk_1` FOREIGN KEY (`IdTicket`) REFERENCES `ticket` (`IdTicket`) ON DELETE CASCADE ON UPDATE CASCADE,
  CONSTRAINT `generarticket_ibfk_2` FOREIGN KEY (`IdEmpleado`) REFERENCES `empleado` (`IdEmpleado`) ON DELETE CASCADE ON UPDATE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Table structure for table `generarventa`
--

/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `generarventa` (
  `IdTicket` smallint unsigned DEFAULT NULL,
  `IdDetalleVenta` smallint unsigned DEFAULT NULL,
  `IdProducto` smallint unsigned DEFAULT NULL,
  KEY `IdTicket` (`IdTicket`),
  KEY `IdDetalleVenta` (`IdDetalleVenta`),
  KEY `IdProducto` (`IdProducto`),
  CONSTRAINT `generarventa_ibfk_1` FOREIGN KEY (`IdTicket`) REFERENCES `ticket` (`IdTicket`) ON DELETE CASCADE ON UPDATE CASCADE,
  CONSTRAINT `generarventa_ibfk_2` FOREIGN KEY (`IdDetalleVenta`) REFERENCES `detalleventa` (`IdDetalleVenta`) ON DELETE CASCADE ON UPDATE CASCADE,
  CONSTRAINT `generarventa_ibfk_3` FOREIGN KEY (`IdProducto`) REFERENCES `producto` (`IdProducto`) ON DELETE CASCADE ON UPDATE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Table structure for table `obtiene`
--

/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `obtiene` (
  `IdCompra` smallint unsigned DEFAULT NULL,
  `IdEmpleado` smallint unsigned DEFAULT NULL,
  KEY `IdCompra` (`IdCompra`),
  KEY `IdEmpleado` (`IdEmpleado`),
  CONSTRAINT `obtiene_ibfk_1` FOREIGN KEY (`IdCompra`) REFERENCES `compra` (`IdCompra`) ON DELETE CASCADE ON UPDATE CASCADE,
  CONSTRAINT `obtiene_ibfk_2` FOREIGN KEY (`IdEmpleado`) REFERENCES `empleado` (`IdEmpleado`) ON DELETE CASCADE ON UPDATE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Table structure for table `operacioncaja`
--

/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `operacioncaja` (
  `IdOperacionCaja` smallint unsigned NOT NULL AUTO_INCREMENT,
  `NombreOperacion` varchar(20) NOT NULL,
  `Fecha` date NOT NULL,
  `Hora` time NOT NULL,
  `Cantidad` float(6,2) NOT NULL,
  PRIMARY KEY (`IdOperacionCaja`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Table structure for table `producto`
--

/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `producto` (
  `IdProducto` smallint unsigned NOT NULL AUTO_INCREMENT,
  `nombre` varchar(30) DEFAULT NULL,
  `PrecioEmpleado` float(6,2) NOT NULL,
  `PrecioInvitado` float(6,2) NOT NULL,
  `Stock` smallint unsigned NOT NULL,
  `FechaCaducidad` date DEFAULT NULL,
  `Categoria` varchar(20) DEFAULT NULL,
  PRIMARY KEY (`IdProducto`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Table structure for table `proveedor`
--

/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `proveedor` (
  `IdProveedor` smallint unsigned NOT NULL AUTO_INCREMENT,
  `Nombre` varchar(25) NOT NULL,
  `ApellidoPaterno` varchar(15) NOT NULL,
  `ApellidoMaterno` varchar(15) NOT NULL,
  `Correo` varchar(50) NOT NULL,
  PRIMARY KEY (`IdProveedor`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Table structure for table `realiza`
--

/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `realiza` (
  `IdEmpleado` smallint unsigned DEFAULT NULL,
  `IdOperacionCaja` smallint unsigned DEFAULT NULL,
  KEY `IdEmpleado` (`IdEmpleado`),
  KEY `IdOperacionCaja` (`IdOperacionCaja`),
  CONSTRAINT `realiza_ibfk_1` FOREIGN KEY (`IdEmpleado`) REFERENCES `empleado` (`IdEmpleado`) ON DELETE CASCADE ON UPDATE CASCADE,
  CONSTRAINT `realiza_ibfk_2` FOREIGN KEY (`IdOperacionCaja`) REFERENCES `operacioncaja` (`IdOperacionCaja`) ON DELETE CASCADE ON UPDATE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Table structure for table `ticket`
--

/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `ticket` (
  `IdTicket` smallint unsigned NOT NULL AUTO_INCREMENT,
  `IdCliente` smallint unsigned DEFAULT NULL,
  `Direccion` varchar(100) NOT NULL,
  `FechaImpresion` date NOT NULL,
  `HoraImpresion` time NOT NULL,
  `TipoPago` varchar(20) NOT NULL DEFAULT 'Efectivo',
  PRIMARY KEY (`IdTicket`),
  KEY `IdCliente` (`IdCliente`),
  CONSTRAINT `ticket_ibfk_1` FOREIGN KEY (`IdCliente`) REFERENCES `cliente` (`IdCliente`) ON DELETE CASCADE ON UPDATE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Temporary view structure for view `vista_productos_vendidos`
--

SET @saved_cs_client     = @@character_set_client;
/*!50503 SET character_set_client = utf8mb4 */;
/*!50001 CREATE VIEW `vista_productos_vendidos` AS SELECT 
 1 AS `IdProducto`,
 1 AS `nombre_producto`,
 1 AS `total_vendido`,
 1 AS `total_ingresos`*/;
SET character_set_client = @saved_cs_client;

--
-- Temporary view structure for view `vistacategorias`
--

SET @saved_cs_client     = @@character_set_client;
/*!50503 SET character_set_client = utf8mb4 */;
/*!50001 CREATE VIEW `vistacategorias` AS SELECT 
 1 AS `Categoria`*/;
SET character_set_client = @saved_cs_client;

--
-- Temporary view structure for view `vistaproveedores`
--

SET @saved_cs_client     = @@character_set_client;
/*!50503 SET character_set_client = utf8mb4 */;
/*!50001 CREATE VIEW `vistaproveedores` AS SELECT 
 1 AS `IdProveedor`,
 1 AS `NombreCompleto`*/;
SET character_set_client = @saved_cs_client;

--
-- Table structure for table `visualiza`
--

/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `visualiza` (
  `IdCompra` smallint unsigned DEFAULT NULL,
  `IdDetalleCompra` smallint unsigned DEFAULT NULL,
  `IdProducto` smallint unsigned DEFAULT NULL,
  KEY `IdCompra` (`IdCompra`),
  KEY `IdDetalleCompra` (`IdDetalleCompra`),
  KEY `IdProducto` (`IdProducto`),
  CONSTRAINT `visualiza_ibfk_1` FOREIGN KEY (`IdCompra`) REFERENCES `compra` (`IdCompra`) ON DELETE CASCADE ON UPDATE CASCADE,
  CONSTRAINT `visualiza_ibfk_2` FOREIGN KEY (`IdDetalleCompra`) REFERENCES `detallecompra` (`IdDetalleCompra`) ON DELETE CASCADE ON UPDATE CASCADE,
  CONSTRAINT `visualiza_ibfk_3` FOREIGN KEY (`IdProducto`) REFERENCES `producto` (`IdProducto`) ON DELETE CASCADE ON UPDATE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping routines for database 'tiendasnacks'
--
/*!50003 SET @saved_cs_client      = @@character_set_client */ ;
/*!50003 SET @saved_cs_results     = @@character_set_results */ ;
/*!50003 SET @saved_col_connection = @@collation_connection */ ;
/*!50003 SET character_set_client  = utf8mb4 */ ;
/*!50003 SET character_set_results = utf8mb4 */ ;
/*!50003 SET collation_connection  = utf8mb4_0900_ai_ci */ ;
/*!50003 SET @saved_sql_mode       = @@sql_mode */ ;
/*!50003 SET sql_mode              = 'ONLY_FULL_GROUP_BY,STRICT_TRANS_TABLES,NO_ZERO_IN_DATE,NO_ZERO_DATE,ERROR_FOR_DIVISION_BY_ZERO,NO_ENGINE_SUBSTITUTION' */ ;
DELIMITER ;;
CREATE FUNCTION `obtenerSaldoCajaHoy`() RETURNS decimal(10,2)
    DETERMINISTIC
BEGIN
    DECLARE totalOperacionCaja DECIMAL(10,2);
    DECLARE totalDetalleVenta DECIMAL(10,2);
    DECLARE totalSaldo DECIMAL(10,2);

    -- Sumar los valores de OperacionCaja para hoy
    SELECT IFNULL(SUM(Cantidad), 0) INTO totalOperacionCaja
    FROM OperacionCaja
    WHERE Fecha = CURDATE();

    -- Sumar los valores de DetalleVenta (Precio * Cantidad) para hoy
    SELECT IFNULL(SUM(Precio * Cantidad), 0) INTO totalDetalleVenta
    FROM DetalleVenta dv
    JOIN Ticket t ON dv.IdTicket = t.IdTicket
    WHERE t.FechaImpresion = CURDATE();

    -- Calcular total
    SET totalSaldo = totalOperacionCaja + totalDetalleVenta;

    RETURN totalSaldo;
END ;;
DELIMITER ;
/*!50003 SET sql_mode              = @saved_sql_mode */ ;
/*!50003 SET character_set_client  = @saved_cs_client */ ;
/*!50003 SET character_set_results = @saved_cs_results */ ;
/*!50003 SET collation_connection  = @saved_col_connection */ ;
/*!50003 SET @saved_cs_client      = @@character_set_client */ ;
/*!50003 SET @saved_cs_results     = @@character_set_results */ ;
/*!50003 SET @saved_col_connection = @@collation_connection */ ;
/*!50003 SET character_set_client  = utf8mb4 */ ;
/*!50003 SET character_set_results = utf8mb4 */ ;
/*!50003 SET collation_connection  = utf8mb4_0900_ai_ci */ ;
/*!50003 SET @saved_sql_mode       = @@sql_mode */ ;
/*!50003 SET sql_mode              = 'ONLY_FULL_GROUP_BY,STRICT_TRANS_TABLES,NO_ZERO_IN_DATE,NO_ZERO_DATE,ERROR_FOR_DIVISION_BY_ZERO,NO_ENGINE_SUBSTITUTION' */ ;
DELIMITER ;;
CREATE FUNCTION `ValidarStockPorNombreFecha`(
    nombreProducto VARCHAR(30),
    fechaCaducidad DATE,
    cantidadSolicitada INT
) RETURNS tinyint(1)
    DETERMINISTIC
BEGIN
    DECLARE stockDisponible INT;

    -- Obtener el stock actual del producto basado en nombre y fecha de caducidad
    SELECT Stock INTO stockDisponible
    FROM Producto
    WHERE nombre = nombreProducto AND FechaCaducidad = fechaCaducidad
    LIMIT 1;

    -- Comparar el stock disponible con la cantidad solicitada
    IF stockDisponible >= cantidadSolicitada THEN
        RETURN TRUE;
    ELSE
        RETURN FALSE;
    END IF;
END ;;
DELIMITER ;
/*!50003 SET sql_mode              = @saved_sql_mode */ ;
/*!50003 SET character_set_client  = @saved_cs_client */ ;
/*!50003 SET character_set_results = @saved_cs_results */ ;
/*!50003 SET collation_connection  = @saved_col_connection */ ;

--
-- Final view structure for view `vista_productos_vendidos`
--

/*!50001 DROP VIEW IF EXISTS `vista_productos_vendidos`*/;
/*!50001 SET @saved_cs_client          = @@character_set_client */;
/*!50001 SET @saved_cs_results         = @@character_set_results */;
/*!50001 SET @saved_col_connection     = @@collation_connection */;
/*!50001 SET character_set_client      = utf8mb4 */;
/*!50001 SET character_set_results     = utf8mb4 */;
/*!50001 SET collation_connection      = utf8mb4_0900_ai_ci */;
/*!50001 CREATE ALGORITHM=UNDEFINED */
/*!50013 SQL SECURITY DEFINER */
/*!50001 VIEW `vista_productos_vendidos` AS select `dv`.`IdProducto` AS `IdProducto`,`p`.`nombre` AS `nombre_producto`,sum(`dv`.`Cantidad`) AS `total_vendido`,sum((`dv`.`Cantidad` * `dv`.`Precio`)) AS `total_ingresos` from (`detalleventa` `dv` join `producto` `p` on((`dv`.`IdProducto` = `p`.`IdProducto`))) group by `dv`.`IdProducto`,`p`.`nombre` */;
/*!50001 SET character_set_client      = @saved_cs_client */;
/*!50001 SET character_set_results     = @saved_cs_results */;
/*!50001 SET collation_connection      = @saved_col_connection */;

--
-- Final view structure for view `vistacategorias`
--

/*!50001 DROP VIEW IF EXISTS `vistacategorias`*/;
/*!50001 SET @saved_cs_client          = @@character_set_client */;
/*!50001 SET @saved_cs_results         = @@character_set_results */;
/*!50001 SET @saved_col_connection     = @@collation_connection */;
/*!50001 SET character_set_client      = utf8mb4 */;
/*!50001 SET character_set_results     = utf8mb4 */;
/*!50001 SET collation_connection      = utf8mb4_0900_ai_ci */;
/*!50001 CREATE ALGORITHM=UNDEFINED */
/*!50013 SQL SECURITY DEFINER */
/*!50001 VIEW `vistacategorias` AS select distinct `producto`.`Categoria` AS `Categoria` from `producto` */;
/*!50001 SET character_set_client      = @saved_cs_client */;
/*!50001 SET character_set_results     = @saved_cs_results */;
/*!50001 SET collation_connection      = @saved_col_connection */;

--
-- Final view structure for view `vistaproveedores`
--

/*!50001 DROP VIEW IF EXISTS `vistaproveedores`*/;
/*!50001 SET @saved_cs_client          = @@character_set_client */;
/*!50001 SET @saved_cs_results         = @@character_set_results */;
/*!50001 SET @saved_col_connection     = @@collation_connection */;
/*!50001 SET character_set_client      = utf8mb4 */;
/*!50001 SET character_set_results     = utf8mb4 */;
/*!50001 SET collation_connection      = utf8mb4_0900_ai_ci */;
/*!50001 CREATE ALGORITHM=UNDEFINED */
/*!50013 SQL SECURITY DEFINER */
/*!50001 VIEW `vistaproveedores` AS select `proveedor`.`IdProveedor` AS `IdProveedor`,concat(`proveedor`.`Nombre`,' ',`proveedor`.`ApellidoPaterno`,' ',`proveedor`.`ApellidoMaterno`) AS `NombreCompleto` from `proveedor` */;
/*!50001 SET character_set_client      = @saved_cs_client */;
/*!50001 SET character_set_results     = @saved_cs_results */;
/*!50001 SET collation_connection      = @saved_col_connection */;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

