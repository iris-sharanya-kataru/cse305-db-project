CREATE DATABASE  IF NOT EXISTS `cse305` /*!40100 DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci */ /*!80016 DEFAULT ENCRYPTION='N' */;
USE `cse305`;
-- MySQL dump 10.13  Distrib 8.0.44, for Win64 (x86_64)
--
-- Host: localhost    Database: cse305
-- ------------------------------------------------------
-- Server version	8.0.44

/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!50503 SET NAMES utf8 */;
/*!40103 SET @OLD_TIME_ZONE=@@TIME_ZONE */;
/*!40103 SET TIME_ZONE='+00:00' */;
/*!40014 SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0 */;
/*!40014 SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0 */;
/*!40101 SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='NO_AUTO_VALUE_ON_ZERO' */;
/*!40111 SET @OLD_SQL_NOTES=@@SQL_NOTES, SQL_NOTES=0 */;

--
-- Table structure for table `advpurchasediscount`
--

DROP TABLE IF EXISTS `advpurchasediscount`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `advpurchasediscount` (
  `AirlineID` char(2) NOT NULL,
  `Days` int NOT NULL,
  `DiscountRate` decimal(10,2) NOT NULL,
  PRIMARY KEY (`AirlineID`,`Days`),
  CONSTRAINT `advpurchasediscount_ibfk_1` FOREIGN KEY (`AirlineID`) REFERENCES `airline` (`Id`),
  CONSTRAINT `advpurchasediscount_chk_1` CHECK ((`Days` > 0)),
  CONSTRAINT `advpurchasediscount_chk_2` CHECK (((`DiscountRate` > 0) and (`DiscountRate` < 100)))
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `advpurchasediscount`
--

LOCK TABLES `advpurchasediscount` WRITE;
/*!40000 ALTER TABLE `advpurchasediscount` DISABLE KEYS */;
INSERT INTO `advpurchasediscount` VALUES ('AA',7,5.00),('AA',14,10.00),('AA',21,15.00),('AM',7,8.00),('JB',7,5.00),('JB',14,12.00);
/*!40000 ALTER TABLE `advpurchasediscount` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `airline`
--

DROP TABLE IF EXISTS `airline`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `airline` (
  `Id` char(2) NOT NULL,
  `Name` varchar(100) NOT NULL,
  PRIMARY KEY (`Id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `airline`
--

LOCK TABLES `airline` WRITE;
/*!40000 ALTER TABLE `airline` DISABLE KEYS */;
INSERT INTO `airline` VALUES ('AA','American Airlines'),('AB','Air Berlin'),('AJ','Air Japan'),('AM','Air Madagascar'),('BA','British Airways'),('DL','Delta Airlines'),('JB','JetBlue Airways'),('LH','Lufthansa'),('SW','Southwest Airlines'),('UA','United Airlines');
/*!40000 ALTER TABLE `airline` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `airport`
--

DROP TABLE IF EXISTS `airport`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `airport` (
  `Id` char(3) NOT NULL,
  `Name` varchar(100) NOT NULL,
  `City` varchar(50) NOT NULL,
  `Country` varchar(50) NOT NULL,
  PRIMARY KEY (`Id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `airport`
--

LOCK TABLES `airport` WRITE;
/*!40000 ALTER TABLE `airport` DISABLE KEYS */;
INSERT INTO `airport` VALUES ('ATL','Hartsfield-Jackson Atlanta Int','Atlanta','United States of America'),('BOS','Logan International','Boston','United States of America'),('HND','Tokyo International','Tokyo','Japan'),('JFK','John F. Kennedy International','New York','United States of America'),('LAX','Los Angeles International','Los Angeles','United States of America'),('LGA','LaGuardia','New York','United States of America'),('LHR','London Heathrow','London','United Kingdom'),('ORD','Chicago O\'Hare International','Chicago','Illinois'),('SFO','San Francisco International','San Francisco','United States of America'),('TNR','Ivato International','Antananarivo','Madagascar'),('TXL','Berlin Tegel','Berlin','Germany');
/*!40000 ALTER TABLE `airport` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `auctions`
--

DROP TABLE IF EXISTS `auctions`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `auctions` (
  `AccountNo` int NOT NULL,
  `AirlineID` char(2) NOT NULL,
  `FlightNo` int NOT NULL,
  `Class` varchar(20) NOT NULL,
  `Date` datetime NOT NULL,
  `NYOP` decimal(10,2) NOT NULL,
  `Accepted` tinyint(1) DEFAULT '0',
  PRIMARY KEY (`AccountNo`,`AirlineID`,`FlightNo`,`Class`,`Date`),
  KEY `AirlineID` (`AirlineID`,`FlightNo`),
  CONSTRAINT `auctions_ibfk_1` FOREIGN KEY (`AccountNo`) REFERENCES `customer` (`AccountNo`),
  CONSTRAINT `auctions_ibfk_2` FOREIGN KEY (`AirlineID`, `FlightNo`) REFERENCES `flight` (`AirlineID`, `FlightNo`),
  CONSTRAINT `auctions_chk_1` CHECK ((`NYOP` > 0))
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `auctions`
--

LOCK TABLES `auctions` WRITE;
/*!40000 ALTER TABLE `auctions` DISABLE KEYS */;
INSERT INTO `auctions` VALUES (1001,'DL',200,'Business','2025-12-02 11:15:00',750.00,0),(1001,'DL',200,'Business','2025-12-02 16:45:00',850.00,1),(1001,'JB',111,'Business','2011-01-08 09:00:00',800.00,0),(1001,'JB',111,'Business','2011-01-08 15:30:00',950.00,1),(1002,'AA',111,'Economy','2011-01-05 00:00:00',400.00,0),(1002,'AA',111,'Economy','2011-01-05 10:30:00',450.00,0),(1002,'AA',111,'Economy','2011-01-05 14:00:00',500.00,1),(1003,'AM',1337,'First','2011-01-06 12:00:00',2500.00,0),(1003,'AM',1337,'First','2011-01-06 16:45:00',3000.00,1),(1004,'AA',100,'Economy','2025-12-01 10:00:00',350.00,0),(1004,'AA',100,'Economy','2025-12-01 14:30:00',425.00,0);
/*!40000 ALTER TABLE `auctions` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `customer`
--

DROP TABLE IF EXISTS `customer`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `customer` (
  `Id` int NOT NULL,
  `AccountNo` int NOT NULL,
  `CreditCardNo` char(16) DEFAULT NULL,
  `Email` varchar(50) DEFAULT NULL,
  `CreationDate` datetime NOT NULL,
  `Rating` int DEFAULT NULL,
  PRIMARY KEY (`AccountNo`),
  KEY `Id` (`Id`),
  CONSTRAINT `customer_ibfk_1` FOREIGN KEY (`Id`) REFERENCES `person` (`Id`),
  CONSTRAINT `customer_chk_1` CHECK (((`Rating` >= 0) and (`Rating` <= 10)))
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `customer`
--

LOCK TABLES `customer` WRITE;
/*!40000 ALTER TABLE `customer` DISABLE KEYS */;
INSERT INTO `customer` VALUES (1,1001,'1234567890123456','awesomejane@ftw.com','2010-01-01 00:00:00',8),(2,1002,'2345678901234567','jdoe@woot.com','2010-06-15 00:00:00',7),(3,1003,'3456789012345678','rickroller@rolld.com','2010-12-01 00:00:00',9),(4,1004,'9999888877776666','customer@test.com','2025-01-01 00:00:00',5);
/*!40000 ALTER TABLE `customer` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `customerpreferences`
--

DROP TABLE IF EXISTS `customerpreferences`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `customerpreferences` (
  `AccountNo` int NOT NULL,
  `Preference` varchar(50) NOT NULL,
  PRIMARY KEY (`AccountNo`,`Preference`),
  CONSTRAINT `customerpreferences_ibfk_1` FOREIGN KEY (`AccountNo`) REFERENCES `customer` (`AccountNo`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `customerpreferences`
--

LOCK TABLES `customerpreferences` WRITE;
/*!40000 ALTER TABLE `customerpreferences` DISABLE KEYS */;
INSERT INTO `customerpreferences` VALUES (1001,'Window Seat'),(1002,'Aisle Seat'),(1003,'Extra Legroom');
/*!40000 ALTER TABLE `customerpreferences` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `employee`
--

DROP TABLE IF EXISTS `employee`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `employee` (
  `Id` int NOT NULL,
  `SSN` int NOT NULL,
  `Email` varchar(50) DEFAULT NULL,
  `IsManager` tinyint(1) NOT NULL,
  `StartDate` date NOT NULL,
  `HourlyRate` decimal(10,2) NOT NULL,
  PRIMARY KEY (`SSN`),
  UNIQUE KEY `Id` (`Id`),
  CONSTRAINT `employee_ibfk_1` FOREIGN KEY (`Id`) REFERENCES `person` (`Id`),
  CONSTRAINT `employee_chk_1` CHECK ((`SSN` > 0)),
  CONSTRAINT `employee_chk_2` CHECK ((`HourlyRate` > 0))
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `employee`
--

LOCK TABLES `employee` WRITE;
/*!40000 ALTER TABLE `employee` DISABLE KEYS */;
INSERT INTO `employee` VALUES (5,111111111,'manager@test.com',1,'2020-01-01',50.00),(6,222222222,'rep@test.com',0,'2020-01-01',30.00);
/*!40000 ALTER TABLE `employee` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `fare`
--

DROP TABLE IF EXISTS `fare`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `fare` (
  `AirlineID` char(2) NOT NULL,
  `FlightNo` int NOT NULL,
  `FareType` varchar(20) NOT NULL,
  `Class` varchar(20) NOT NULL,
  `Fare` decimal(10,2) NOT NULL,
  PRIMARY KEY (`AirlineID`,`FlightNo`,`FareType`,`Class`),
  CONSTRAINT `fare_ibfk_1` FOREIGN KEY (`AirlineID`, `FlightNo`) REFERENCES `flight` (`AirlineID`, `FlightNo`),
  CONSTRAINT `fare_chk_1` CHECK ((`Fare` > 0))
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `fare`
--

LOCK TABLES `fare` WRITE;
/*!40000 ALTER TABLE `fare` DISABLE KEYS */;
INSERT INTO `fare` VALUES ('AA',111,'hidden','Economy',400.00),('AA',111,'one-way','Economy',600.00),('AA',111,'one-way','First',1500.00),('AA',111,'roundtrip','Economy',1000.00),('AM',1337,'hidden','First',2500.00),('AM',1337,'one-way','Economy',1500.00),('AM',1337,'one-way','First',3030.00),('JB',111,'hidden','First',350.00),('JB',111,'one-way','Economy',300.00),('JB',111,'one-way','First',455.00),('JB',111,'roundtrip','First',800.00);
/*!40000 ALTER TABLE `fare` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `flight`
--

DROP TABLE IF EXISTS `flight`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `flight` (
  `AirlineID` char(2) NOT NULL,
  `FlightNo` int NOT NULL,
  `NoOfSeats` int NOT NULL,
  `DaysOperating` char(7) NOT NULL,
  `MinLengthOfStay` int NOT NULL,
  `MaxLengthOfStay` int NOT NULL,
  PRIMARY KEY (`AirlineID`,`FlightNo`),
  CONSTRAINT `flight_ibfk_1` FOREIGN KEY (`AirlineID`) REFERENCES `airline` (`Id`),
  CONSTRAINT `flight_chk_1` CHECK ((`NoOfSeats` > 0)),
  CONSTRAINT `flight_chk_2` CHECK ((`MinLengthOfStay` >= 0)),
  CONSTRAINT `flight_chk_3` CHECK ((`MaxLengthOfStay` > `MinLengthOfStay`))
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `flight`
--

LOCK TABLES `flight` WRITE;
/*!40000 ALTER TABLE `flight` DISABLE KEYS */;
INSERT INTO `flight` VALUES ('AA',100,180,'1111111',0,30),('AA',101,180,'1111111',0,30),('AA',111,100,'1010100',0,30),('AB',800,150,'1111111',0,45),('AJ',700,200,'1111111',0,60),('AM',600,50,'1111111',0,90),('AM',1337,33,'0000001',0,90),('BA',250,250,'1111111',0,90),('BA',251,250,'1111111',0,90),('DL',200,200,'1111111',0,45),('DL',201,200,'1111111',0,45),('JB',111,150,'1111111',0,60),('JB',400,160,'1111111',0,45),('LH',300,220,'1111111',0,60),('SW',500,175,'1111111',0,30),('UA',150,190,'1111111',0,60),('UA',151,190,'1111111',0,60);
/*!40000 ALTER TABLE `flight` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `includes`
--

DROP TABLE IF EXISTS `includes`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `includes` (
  `ResrNo` int NOT NULL,
  `AirlineID` char(2) NOT NULL,
  `FlightNo` int NOT NULL,
  `LegNo` int NOT NULL,
  `Date` date NOT NULL,
  PRIMARY KEY (`ResrNo`,`AirlineID`,`FlightNo`,`LegNo`),
  KEY `AirlineID` (`AirlineID`,`FlightNo`,`LegNo`),
  CONSTRAINT `includes_ibfk_1` FOREIGN KEY (`ResrNo`) REFERENCES `reservation` (`ResrNo`),
  CONSTRAINT `includes_ibfk_2` FOREIGN KEY (`AirlineID`, `FlightNo`, `LegNo`) REFERENCES `leg` (`AirlineID`, `FlightNo`, `LegNo`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `includes`
--

LOCK TABLES `includes` WRITE;
/*!40000 ALTER TABLE `includes` DISABLE KEYS */;
INSERT INTO `includes` VALUES (111,'AA',111,1,'2011-01-05'),(111,'AA',111,2,'2011-01-05'),(222,'JB',111,2,'2011-01-10'),(333,'AM',1337,1,'2011-01-13');
/*!40000 ALTER TABLE `includes` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `leg`
--

DROP TABLE IF EXISTS `leg`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `leg` (
  `AirlineID` char(2) NOT NULL,
  `FlightNo` int NOT NULL,
  `LegNo` int NOT NULL,
  `DepAirportID` char(3) NOT NULL,
  `ArrAirportID` char(3) NOT NULL,
  `DepTime` datetime NOT NULL,
  `ArrTime` datetime NOT NULL,
  `ActualDepTime` datetime DEFAULT NULL,
  `ActualArrTime` datetime DEFAULT NULL,
  `Status` varchar(20) DEFAULT 'scheduled',
  PRIMARY KEY (`AirlineID`,`FlightNo`,`LegNo`),
  UNIQUE KEY `AirlineID` (`AirlineID`,`FlightNo`,`DepAirportID`),
  KEY `DepAirportID` (`DepAirportID`),
  KEY `ArrAirportID` (`ArrAirportID`),
  CONSTRAINT `leg_ibfk_1` FOREIGN KEY (`AirlineID`, `FlightNo`) REFERENCES `flight` (`AirlineID`, `FlightNo`),
  CONSTRAINT `leg_ibfk_2` FOREIGN KEY (`DepAirportID`) REFERENCES `airport` (`Id`),
  CONSTRAINT `leg_ibfk_3` FOREIGN KEY (`ArrAirportID`) REFERENCES `airport` (`Id`),
  CONSTRAINT `leg_chk_1` CHECK ((`LegNo` > 0)),
  CONSTRAINT `leg_chk_2` CHECK ((`Status` in (_utf8mb4'scheduled',_utf8mb4'on-time',_utf8mb4'delayed',_utf8mb4'cancelled',_utf8mb4'departed',_utf8mb4'arrived')))
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `leg`
--

LOCK TABLES `leg` WRITE;
/*!40000 ALTER TABLE `leg` DISABLE KEYS */;
INSERT INTO `leg` VALUES ('AA',100,1,'JFK','LAX','2025-11-24 08:00:00','2025-11-24 11:30:00','2025-11-24 08:45:00','2025-11-24 12:20:00','delayed'),('AA',101,1,'LGA','ORD','2025-11-24 19:00:00','2025-11-24 21:00:00','2025-11-24 19:05:00',NULL,'departed'),('AA',111,1,'LGA','LAX','2011-01-05 11:00:00','2011-01-05 17:00:00','2011-01-05 11:05:00','2011-01-05 17:08:00','on-time'),('AA',111,2,'LAX','HND','2011-01-05 19:00:00','2011-01-06 07:30:00','2011-01-05 19:10:00','2011-01-06 07:42:00','on-time'),('AB',800,1,'TXL','LHR','2025-11-24 18:00:00','2025-11-24 19:30:00',NULL,NULL,'cancelled'),('AJ',700,1,'HND','LAX','2025-11-24 16:00:00','2025-11-24 10:00:00','2025-11-24 16:03:00','2025-11-24 10:07:00','on-time'),('AM',600,1,'TNR','JFK','2025-11-24 15:00:00','2025-11-24 23:00:00','2025-11-24 15:00:00','2025-11-24 22:55:00','on-time'),('AM',1337,1,'JFK','TNR','2011-01-13 07:00:00','2011-01-14 03:00:00','2011-01-13 07:00:00','2011-01-14 02:55:00','on-time'),('BA',250,1,'LHR','JFK','2025-11-24 12:00:00','2025-11-24 15:00:00','2025-11-24 12:25:00','2025-11-24 15:28:00','delayed'),('BA',251,1,'LHR','BOS','2025-11-24 08:00:00','2025-11-24 11:00:00','2025-11-24 08:00:00','2025-11-24 11:00:00','arrived'),('DL',200,1,'ATL','ORD','2025-11-24 09:00:00','2025-11-24 10:45:00','2025-11-24 09:30:00','2025-11-24 11:20:00','delayed'),('DL',201,1,'ATL','LAX','2025-11-24 20:00:00','2025-11-24 22:30:00','2025-11-24 20:08:00',NULL,'departed'),('JB',111,1,'SFO','BOS','2011-01-10 14:00:00','2011-01-10 19:30:00','2011-01-10 14:05:00','2011-01-10 19:38:00','on-time'),('JB',111,2,'BOS','LHR','2011-01-10 22:30:00','2011-01-11 05:00:00','2011-01-10 22:35:00','2011-01-11 05:12:00','on-time'),('JB',400,1,'BOS','LAX','2025-11-24 07:00:00','2025-11-24 10:30:00','2025-11-24 07:05:00','2025-11-24 10:38:00','on-time'),('LH',300,1,'TXL','LHR','2025-11-24 14:00:00','2025-11-24 15:30:00','2025-11-24 14:40:00','2025-11-24 16:15:00','delayed'),('SW',500,1,'ORD','LAX','2025-11-24 11:00:00','2025-11-24 13:45:00','2025-11-24 11:10:00','2025-11-24 13:57:00','on-time'),('UA',150,1,'SFO','JFK','2025-11-24 10:00:00','2025-11-24 18:30:00','2025-11-24 11:00:00','2025-11-24 19:35:00','delayed'),('UA',151,1,'SFO','BOS','2025-11-24 06:00:00','2025-11-24 14:30:00','2025-11-24 06:05:00','2025-11-24 14:40:00','arrived');
/*!40000 ALTER TABLE `leg` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `login`
--

DROP TABLE IF EXISTS `login`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `login` (
  `Username` varchar(50) NOT NULL,
  `Password` varchar(50) NOT NULL,
  `Role` varchar(30) NOT NULL,
  PRIMARY KEY (`Username`),
  CONSTRAINT `login_chk_1` CHECK ((`Role` in (_utf8mb4'manager',_utf8mb4'customerRepresentative',_utf8mb4'customer')))
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `login`
--

LOCK TABLES `login` WRITE;
/*!40000 ALTER TABLE `login` DISABLE KEYS */;
INSERT INTO `login` VALUES ('awesomejane@ftw.com','123','customer'),('customer@test.com','123','customer'),('jdoe@woot.com','123','customer'),('manager@test.com','123','manager'),('rep@test.com','123','customerRepresentative'),('rickroller@rolld.com','123','customer');
/*!40000 ALTER TABLE `login` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `passenger`
--

DROP TABLE IF EXISTS `passenger`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `passenger` (
  `Id` int NOT NULL,
  `AccountNo` int NOT NULL,
  PRIMARY KEY (`Id`,`AccountNo`),
  KEY `AccountNo` (`AccountNo`),
  CONSTRAINT `passenger_ibfk_1` FOREIGN KEY (`Id`) REFERENCES `person` (`Id`),
  CONSTRAINT `passenger_ibfk_2` FOREIGN KEY (`AccountNo`) REFERENCES `customer` (`AccountNo`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `passenger`
--

LOCK TABLES `passenger` WRITE;
/*!40000 ALTER TABLE `passenger` DISABLE KEYS */;
INSERT INTO `passenger` VALUES (1,1001),(2,1002),(3,1003);
/*!40000 ALTER TABLE `passenger` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `person`
--

DROP TABLE IF EXISTS `person`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `person` (
  `Id` int NOT NULL,
  `FirstName` varchar(50) NOT NULL,
  `LastName` varchar(50) NOT NULL,
  `Address` varchar(100) NOT NULL,
  `City` varchar(50) NOT NULL,
  `State` varchar(50) NOT NULL,
  `ZipCode` int NOT NULL,
  PRIMARY KEY (`Id`),
  CONSTRAINT `person_chk_1` CHECK ((`Id` > 0)),
  CONSTRAINT `person_chk_2` CHECK ((`ZipCode` > 0))
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `person`
--

LOCK TABLES `person` WRITE;
/*!40000 ALTER TABLE `person` DISABLE KEYS */;
INSERT INTO `person` VALUES (1,'Jane','Smith','100 Nicolls Rd','Stony Brook','New York',11790),(2,'John','Doe','123 N Fake Street','New York','New York',10001),(3,'Rick','Astley','1337 Internet Lane','Los Angeles','California',90001),(4,'Test','Customer','1 Test Street','Stony Brook','New York',11790),(5,'Test','Manager','1 Manager Street','Stony Brook','New York',11790),(6,'Test','Rep','2 Rep Street','Stony Brook','New York',11790);
/*!40000 ALTER TABLE `person` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `reservation`
--

DROP TABLE IF EXISTS `reservation`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `reservation` (
  `ResrNo` int NOT NULL,
  `ResrDate` datetime NOT NULL,
  `BookingFee` decimal(10,2) NOT NULL,
  `TotalFare` decimal(10,2) NOT NULL,
  `RepSSN` int DEFAULT NULL,
  `AccountNo` int NOT NULL,
  PRIMARY KEY (`ResrNo`),
  KEY `RepSSN` (`RepSSN`),
  KEY `AccountNo` (`AccountNo`),
  CONSTRAINT `reservation_ibfk_1` FOREIGN KEY (`RepSSN`) REFERENCES `employee` (`SSN`),
  CONSTRAINT `reservation_ibfk_2` FOREIGN KEY (`AccountNo`) REFERENCES `customer` (`AccountNo`),
  CONSTRAINT `reservation_chk_1` CHECK ((`ResrNo` > 0)),
  CONSTRAINT `reservation_chk_2` CHECK ((`BookingFee` >= 0)),
  CONSTRAINT `reservation_chk_3` CHECK ((`TotalFare` > `BookingFee`))
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `reservation`
--

LOCK TABLES `reservation` WRITE;
/*!40000 ALTER TABLE `reservation` DISABLE KEYS */;
INSERT INTO `reservation` VALUES (111,'2011-01-01 10:00:00',109.09,1200.00,NULL,1002),(222,'2011-01-02 14:30:00',45.45,500.00,NULL,1001),(333,'2011-01-03 09:15:00',303.03,3333.33,NULL,1003);
/*!40000 ALTER TABLE `reservation` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `reservationpassenger`
--

DROP TABLE IF EXISTS `reservationpassenger`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `reservationpassenger` (
  `ResrNo` int NOT NULL,
  `Id` int NOT NULL,
  `AccountNo` int NOT NULL,
  `SeatNo` char(5) NOT NULL,
  `Class` varchar(20) NOT NULL,
  `Meal` varchar(50) DEFAULT NULL,
  PRIMARY KEY (`ResrNo`,`Id`,`AccountNo`),
  KEY `Id` (`Id`,`AccountNo`),
  CONSTRAINT `reservationpassenger_ibfk_1` FOREIGN KEY (`ResrNo`) REFERENCES `reservation` (`ResrNo`),
  CONSTRAINT `reservationpassenger_ibfk_2` FOREIGN KEY (`Id`, `AccountNo`) REFERENCES `passenger` (`Id`, `AccountNo`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `reservationpassenger`
--

LOCK TABLES `reservationpassenger` WRITE;
/*!40000 ALTER TABLE `reservationpassenger` DISABLE KEYS */;
INSERT INTO `reservationpassenger` VALUES (111,2,1002,'33F','Economy','Chips'),(222,1,1001,'13A','First','Fish and Chips'),(333,3,1003,'1A','First','Sushi');
/*!40000 ALTER TABLE `reservationpassenger` ENABLE KEYS */;
UNLOCK TABLES;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2025-12-03 16:31:15
