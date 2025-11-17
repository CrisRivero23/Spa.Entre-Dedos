-- phpMyAdmin SQL Dump
-- version 5.2.1
-- https://www.phpmyadmin.net/
--
-- Servidor: 127.0.0.1
-- Tiempo de generación: 03-11-2025 a las 02:07:27
-- Versión del servidor: 10.4.32-MariaDB
-- Versión de PHP: 8.2.12

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Base de datos: `spa_reality`
--

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `cliente`
--

CREATE TABLE `cliente` (
  `idCliente` int(11) NOT NULL,
  `nombre` varchar(50) NOT NULL,
  `apellido` varchar(50) NOT NULL,
  `dni` int(11) NOT NULL,
  `telefono` varchar(30) DEFAULT NULL,
  `correo` varchar(100) DEFAULT NULL,
  `estado` tinyint(1) DEFAULT 1
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Volcado de datos para la tabla `cliente`
--

INSERT INTO `cliente` (`idCliente`, `nombre`, `apellido`, `dni`, `telefono`, `correo`, `estado`) VALUES
(1, 'Ana', 'Gómez', 12345678, '2664000000', 'ana@example.com', 1),
(2, 'Luis', 'Pérez', 87654321, '2664111111', 'luis@example.com', 0),
(3, 'alejo', 'mango', 44998421, '2626114651', 'asdsadojaalafuncione@gmail,com', 1),
(4, 'asdasd', 'asdasd', 31313, '1231312', '321312321', 0),
(5, 'becao', 'Senna', 11456894, '12315498489', 'ansakds@gamcil.com', 0),
(6, 'dsf', 'dsf', 3424, '324', '234234', 0),
(7, 'asda', 'asdas', 432432, '234324', 'sdfdsfds', 0),
(8, 'fds', 'sdfsd', 435435, '435435345', '4354354', 0);

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `consultorio`
--

CREATE TABLE `consultorio` (
  `idConsultorio` int(11) NOT NULL,
  `usos` varchar(100) DEFAULT NULL,
  `equipamiento` varchar(100) DEFAULT NULL,
  `apto` tinyint(1) DEFAULT 1,
  `estado` tinyint(1) DEFAULT 1
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Volcado de datos para la tabla `consultorio`
--

INSERT INTO `consultorio` (`idConsultorio`, `usos`, `equipamiento`, `apto`, `estado`) VALUES
(1, 'Masajes', 'Camilla, aceites, música ambiente', 1, 1),
(2, 'Tratamientos faciales', 'Sillón reclinable, espejo, productos estéticos', 1, 1);

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `dia_de_spa`
--

CREATE TABLE `dia_de_spa` (
  `idDiaSpa` int(11) NOT NULL,
  `codPack` varchar(50) DEFAULT NULL,
  `fecha` date NOT NULL,
  `hora` time NOT NULL,
  `preferencias` varchar(255) DEFAULT NULL,
  `idCliente` int(11) NOT NULL,
  `estado` tinyint(1) DEFAULT 1
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `instalacion`
--

CREATE TABLE `instalacion` (
  `idInstalacion` int(11) NOT NULL,
  `nombre` varchar(100) NOT NULL,
  `detalleUso` varchar(255) DEFAULT NULL,
  `precio30m` decimal(10,2) DEFAULT NULL,
  `estado` tinyint(1) DEFAULT 1
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Volcado de datos para la tabla `instalacion`
--

INSERT INTO `instalacion` (`idInstalacion`, `nombre`, `detalleUso`, `precio30m`, `estado`) VALUES
(1, 'Sauna', 'Uso de sauna seco', 15.00, 1),
(2, 'Jacuzzi', 'Baño de hidromasaje', 20.00, 1);

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `masajista`
--

CREATE TABLE `masajista` (
  `idMasajista` int(11) NOT NULL,
  `nombre` varchar(50) NOT NULL,
  `matricula` varchar(50) DEFAULT NULL,
  `telefono` varchar(30) DEFAULT NULL,
  `especialidad` varchar(50) DEFAULT NULL,
  `estado` tinyint(1) DEFAULT 1
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Volcado de datos para la tabla `masajista`
--

INSERT INTO `masajista` (`idMasajista`, `nombre`, `matricula`, `telefono`, `especialidad`, `estado`) VALUES
(1, 'Carla', NULL, '2664222222', 'Masajes relajantes', 1),
(2, 'Mauro', NULL, '2664333333', 'Terapias faciales', 1),
(3, 'asdasd', '34242', '234324', '32424', 0),
(4, 'asdasdasd', 'asdasdas', '32423424', '423432', 1),
(5, 'fgfdg', '43535', '345435', '43535', 1),
(6, 'sdfdsf', '32432', '234324', '234324', 1),
(7, 'dfgfd', 'g2313', '2131232', '123123123', 1),
(8, 'sdfsdf', '324324', '234243', '2343243', 1),
(9, 'dgdfg', '34', '324', '234', 0),
(10, 'zxc', 'weq', 'qwe', 'qwe', 1),
(11, 'sdfds', '323', '123', '213', 1);

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `sesionturno`
--

CREATE TABLE `sesionturno` (
  `idSesion` int(11) NOT NULL,
  `idCliente` int(11) NOT NULL,
  `idMasajista` int(11) NOT NULL,
  `id_tratamiento` int(11) NOT NULL,
  `idConsultorio` int(11) NOT NULL,
  `fecha_hora_inicio` datetime NOT NULL,
  `fecha_hora_fin` datetime NOT NULL,
  `observaciones` varchar(200) DEFAULT NULL,
  `estado` tinyint(1) DEFAULT 1
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `sesion_turno`
--

CREATE TABLE `sesion_turno` (
  `idSesion` int(11) NOT NULL,
  `idCliente` int(11) NOT NULL,
  `idMasajista` int(11) NOT NULL,
  `id_tratamiento` int(11) NOT NULL,
  `idConsultorio` int(11) NOT NULL,
  `fecha_hora_inicio` datetime NOT NULL,
  `fecha_hora_fin` datetime NOT NULL,
  `observaciones` varchar(200) DEFAULT NULL,
  `estado` varchar(20) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Volcado de datos para la tabla `sesion_turno`
--

INSERT INTO `sesion_turno` (`idSesion`, `idCliente`, `idMasajista`, `id_tratamiento`, `idConsultorio`, `fecha_hora_inicio`, `fecha_hora_fin`, `observaciones`, `estado`) VALUES
(2, 1, 1, 1, 1, '2020-11-12 10:50:00', '2020-11-12 10:50:00', NULL, 'confirmada'),
(6, 2, 3, 1, 2, '2020-11-12 10:50:00', '2020-11-12 10:50:00', NULL, 'confirmada'),
(7, 1, 1, 1, 1, '2020-10-12 10:50:00', '2020-10-12 10:50:00', NULL, 'confirmada');

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `tratamiento`
--

CREATE TABLE `tratamiento` (
  `id_tratamiento` int(11) NOT NULL,
  `nombre` varchar(50) NOT NULL,
  `tipo` varchar(50) NOT NULL,
  `duracion_min` int(11) NOT NULL,
  `costo` decimal(10,2) NOT NULL,
  `estado` varchar(10) DEFAULT 'activo'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Volcado de datos para la tabla `tratamiento`
--

INSERT INTO `tratamiento` (`id_tratamiento`, `nombre`, `tipo`, `duracion_min`, `costo`, `estado`) VALUES
(1, 'dfgfd', '5435', 34543, 345435.00, 'inactivo'),
(2, 'fdgfd', '234523', 234324, 23423.00, 'inactivo'),
(3, 'dsfsd', '4324', 234234, 23432.00, 'inactivo'),
(4, 'dfsdf', '324', 4234324, 234324.00, 'activo'),
(5, 'zxcxzc', '123213', 123213, 31232.00, 'activo');

--
-- Índices para tablas volcadas
--

--
-- Indices de la tabla `cliente`
--
ALTER TABLE `cliente`
  ADD PRIMARY KEY (`idCliente`),
  ADD UNIQUE KEY `dni` (`dni`);

--
-- Indices de la tabla `consultorio`
--
ALTER TABLE `consultorio`
  ADD PRIMARY KEY (`idConsultorio`);

--
-- Indices de la tabla `dia_de_spa`
--
ALTER TABLE `dia_de_spa`
  ADD PRIMARY KEY (`idDiaSpa`),
  ADD KEY `idCliente` (`idCliente`);

--
-- Indices de la tabla `instalacion`
--
ALTER TABLE `instalacion`
  ADD PRIMARY KEY (`idInstalacion`);

--
-- Indices de la tabla `masajista`
--
ALTER TABLE `masajista`
  ADD PRIMARY KEY (`idMasajista`);

--
-- Indices de la tabla `sesionturno`
--
ALTER TABLE `sesionturno`
  ADD PRIMARY KEY (`idSesion`),
  ADD KEY `fk_sesion_cliente` (`idCliente`),
  ADD KEY `fk_sesion_masajista` (`idMasajista`),
  ADD KEY `fk_sesion_tratamiento` (`id_tratamiento`),
  ADD KEY `fk_sesion_consultorio` (`idConsultorio`);

--
-- Indices de la tabla `sesion_turno`
--
ALTER TABLE `sesion_turno`
  ADD PRIMARY KEY (`idSesion`),
  ADD KEY `idCliente` (`idCliente`),
  ADD KEY `idMasajista` (`idMasajista`),
  ADD KEY `id_tratamiento` (`id_tratamiento`),
  ADD KEY `idConsultorio` (`idConsultorio`);

--
-- Indices de la tabla `tratamiento`
--
ALTER TABLE `tratamiento`
  ADD PRIMARY KEY (`id_tratamiento`);

--
-- AUTO_INCREMENT de las tablas volcadas
--

--
-- AUTO_INCREMENT de la tabla `cliente`
--
ALTER TABLE `cliente`
  MODIFY `idCliente` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=9;

--
-- AUTO_INCREMENT de la tabla `consultorio`
--
ALTER TABLE `consultorio`
  MODIFY `idConsultorio` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=3;

--
-- AUTO_INCREMENT de la tabla `dia_de_spa`
--
ALTER TABLE `dia_de_spa`
  MODIFY `idDiaSpa` int(11) NOT NULL AUTO_INCREMENT;

--
-- AUTO_INCREMENT de la tabla `instalacion`
--
ALTER TABLE `instalacion`
  MODIFY `idInstalacion` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=3;

--
-- AUTO_INCREMENT de la tabla `masajista`
--
ALTER TABLE `masajista`
  MODIFY `idMasajista` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=12;

--
-- AUTO_INCREMENT de la tabla `sesionturno`
--
ALTER TABLE `sesionturno`
  MODIFY `idSesion` int(11) NOT NULL AUTO_INCREMENT;

--
-- AUTO_INCREMENT de la tabla `sesion_turno`
--
ALTER TABLE `sesion_turno`
  MODIFY `idSesion` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=8;

--
-- AUTO_INCREMENT de la tabla `tratamiento`
--
ALTER TABLE `tratamiento`
  MODIFY `id_tratamiento` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=6;

--
-- Restricciones para tablas volcadas
--

--
-- Filtros para la tabla `dia_de_spa`
--
ALTER TABLE `dia_de_spa`
  ADD CONSTRAINT `dia_de_spa_ibfk_1` FOREIGN KEY (`idCliente`) REFERENCES `cliente` (`idCliente`) ON DELETE CASCADE ON UPDATE CASCADE;

--
-- Filtros para la tabla `sesionturno`
--
ALTER TABLE `sesionturno`
  ADD CONSTRAINT `fk_sesion_cliente` FOREIGN KEY (`idCliente`) REFERENCES `cliente` (`idCliente`),
  ADD CONSTRAINT `fk_sesion_consultorio` FOREIGN KEY (`idConsultorio`) REFERENCES `consultorio` (`idConsultorio`),
  ADD CONSTRAINT `fk_sesion_masajista` FOREIGN KEY (`idMasajista`) REFERENCES `masajista` (`idMasajista`),
  ADD CONSTRAINT `fk_sesion_tratamiento` FOREIGN KEY (`id_tratamiento`) REFERENCES `tratamiento` (`id_tratamiento`);

--
-- Filtros para la tabla `sesion_turno`
--
ALTER TABLE `sesion_turno`
  ADD CONSTRAINT `sesion_turno_ibfk_1` FOREIGN KEY (`idCliente`) REFERENCES `cliente` (`idCliente`),
  ADD CONSTRAINT `sesion_turno_ibfk_2` FOREIGN KEY (`idMasajista`) REFERENCES `masajista` (`idMasajista`),
  ADD CONSTRAINT `sesion_turno_ibfk_3` FOREIGN KEY (`id_tratamiento`) REFERENCES `tratamiento` (`id_tratamiento`),
  ADD CONSTRAINT `sesion_turno_ibfk_4` FOREIGN KEY (`idConsultorio`) REFERENCES `consultorio` (`idConsultorio`);
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
