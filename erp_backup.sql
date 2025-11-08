-- MySQL dump 10.13  Distrib 8.0.43, for Win64 (x86_64)
--
-- Host: localhost    Database: erp
-- ------------------------------------------------------
-- Server version	8.0.43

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
-- Table structure for table `admin`
--

DROP TABLE IF EXISTS `admin`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `admin` (
  `user_id` varchar(100) NOT NULL,
  `name` varchar(100) NOT NULL,
  PRIMARY KEY (`user_id`,`name`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `admin`
--

LOCK TABLES `admin` WRITE;
/*!40000 ALTER TABLE `admin` DISABLE KEYS */;
INSERT INTO `admin` VALUES ('aadmin@gm.com','arja'),('adminn@gm.com','taran');
/*!40000 ALTER TABLE `admin` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `courselist`
--

DROP TABLE IF EXISTS `courselist`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `courselist` (
  `code` varchar(50) NOT NULL,
  `title` varchar(150) NOT NULL,
  `credits` int NOT NULL,
  PRIMARY KEY (`code`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `courselist`
--

LOCK TABLES `courselist` WRITE;
/*!40000 ALTER TABLE `courselist` DISABLE KEYS */;
INSERT INTO `courselist` VALUES ('CSE101','Introduced to Prggrammin',4),('CSE112','CO',4),('CSE201','Advanced Programming',4),('CSE203','OS',4),('CSE333','Parallel Pogramming',4),('final_100','finally_done',2),('MTH101','LA',4),('PA','PAAAA',4),('TARAN_101','abcdef',2),('test_100','tt',2);
/*!40000 ALTER TABLE `courselist` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `date_time`
--

DROP TABLE IF EXISTS `date_time`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `date_time` (
  `code` varchar(10) NOT NULL,
  `add_date` date NOT NULL,
  `drop_date` date NOT NULL,
  `add_time` time NOT NULL,
  `drop_time` time NOT NULL,
  PRIMARY KEY (`code`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `date_time`
--

LOCK TABLES `date_time` WRITE;
/*!40000 ALTER TABLE `date_time` DISABLE KEYS */;
INSERT INTO `date_time` VALUES ('##','2025-10-20','2025-10-27','00:00:00','15:00:00');
/*!40000 ALTER TABLE `date_time` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `enrollments`
--

DROP TABLE IF EXISTS `enrollments`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `enrollments` (
  `roll_no` int NOT NULL,
  `section_id` varchar(50) NOT NULL,
  `status` int DEFAULT '0',
  PRIMARY KEY (`roll_no`,`section_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `enrollments`
--

LOCK TABLES `enrollments` WRITE;
/*!40000 ALTER TABLE `enrollments` DISABLE KEYS */;
INSERT INTO `enrollments` VALUES (521,'A',0),(521,'FI_A',0),(521,'IP_B',0),(521,'LA_A',0),(521,'PP_A',0),(521,'SEC_ddv',0),(521,'test',0),(521,'tt_a',0),(607,'A',0),(607,'FI_A',0),(607,'IP_B',0),(607,'tt_a',0);
/*!40000 ALTER TABLE `enrollments` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `grade_prof`
--

DROP TABLE IF EXISTS `grade_prof`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `grade_prof` (
  `section_id` varchar(50) NOT NULL,
  `component` varchar(100) NOT NULL,
  `max_marks` int NOT NULL,
  `weightage` int NOT NULL,
  PRIMARY KEY (`section_id`,`component`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `grade_prof`
--

LOCK TABLES `grade_prof` WRITE;
/*!40000 ALTER TABLE `grade_prof` DISABLE KEYS */;
INSERT INTO `grade_prof` VALUES ('A','QUIZ',20,20),('ADA_A','quiz',20,20),('FI_A','edsem',50,50),('FI_A','mdsem',30,30),('FI_A','quiz',20,20),('IP_A','##',-1,-1),('IP_B','##',-1,-1),('IP_B','endsem',51,51),('IP_B','midsem',30,30),('IP_B','quiz',20,20),('LA_A','endsem',50,50),('LA_A','mikdsem',30,30),('LA_A','quiz',20,20),('OS_A','##',-1,-1),('OS_A','midsem',30,30),('OS_A','quiz',20,20),('PP_A','endsem',50,50),('PP_A','midsem',30,30),('PP_A','quiz',20,20),('SEC_A','##',-1,-1),('SEC_A','quiz',20,20),('SEC_ddv','assignment_group',30,30),('SEC_ddv','ddv_practice',30,30),('SEC_ddv','journal',20,20),('SEC_ddv','midsem',20,20),('SEC101','Quiz1',30,20),('SEC101','Quiz2',30,20),('SEC102','Quiz1',30,20),('tt_a','endsem',50,50),('tt_a','midsem',30,30),('tt_a','quiz',20,20);
/*!40000 ALTER TABLE `grade_prof` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `grade_stud`
--

DROP TABLE IF EXISTS `grade_stud`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `grade_stud` (
  `section_id` varchar(50) NOT NULL,
  `roll_no` int NOT NULL,
  `component` varchar(100) NOT NULL,
  `marks` int NOT NULL,
  `max_marks` int NOT NULL,
  `weightage` int NOT NULL,
  `grade` varchar(5) DEFAULT NULL,
  PRIMARY KEY (`section_id`,`roll_no`,`component`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `grade_stud`
--

LOCK TABLES `grade_stud` WRITE;
/*!40000 ALTER TABLE `grade_stud` DISABLE KEYS */;
INSERT INTO `grade_stud` VALUES ('A',521,'QUIZ',17,20,20,'##'),('A',607,'QUIZ',18,20,20,'##'),('FI_A',521,'edsem',40,50,50,'##'),('FI_A',521,'mdsem',0,30,30,'##'),('FI_A',521,'quiz',0,20,20,'##'),('FI_A',607,'edsem',42,50,50,'##'),('FI_A',607,'mdsem',0,30,30,'##'),('FI_A',607,'quiz',0,20,20,'##'),('tt_a',521,'endsem',40,50,50,'B'),('tt_a',521,'midsem',29,30,30,'B'),('tt_a',521,'quiz',20,20,20,'B'),('tt_a',607,'endsem',40,50,50,'B'),('tt_a',607,'midsem',25,30,30,'B'),('tt_a',607,'quiz',18,20,20,'B');
/*!40000 ALTER TABLE `grade_stud` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `instructor`
--

DROP TABLE IF EXISTS `instructor`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `instructor` (
  `instructor_id` varchar(50) NOT NULL,
  `name` varchar(100) NOT NULL,
  `department` varchar(100) NOT NULL,
  `designation` varchar(100) NOT NULL,
  PRIMARY KEY (`instructor_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `instructor`
--

LOCK TABLES `instructor` WRITE;
/*!40000 ALTER TABLE `instructor` DISABLE KEYS */;
INSERT INTO `instructor` VALUES ('aksh@gm.com','Akshay','cse','prof.'),('buddhu@gm.com','sambot','CSE','HOD'),('rebello@gm.com','rebello','ECE','professor'),('rohit@gm.com','Rohit','CSE','Professor'),('thomas@gm.com','Thomas','cse','prof.'),('victor@gm.com','victor','cse','HOD');
/*!40000 ALTER TABLE `instructor` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `sections`
--

DROP TABLE IF EXISTS `sections`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `sections` (
  `section_id` varchar(20) NOT NULL,
  `course_id` varchar(20) NOT NULL,
  `instructor_id` varchar(50) NOT NULL,
  `day_time` varchar(50) DEFAULT NULL,
  `room` varchar(20) DEFAULT NULL,
  `capacity` int NOT NULL,
  `semester` varchar(15) DEFAULT NULL,
  `year` int DEFAULT NULL,
  `current_capacity` int DEFAULT '0',
  PRIMARY KEY (`section_id`,`course_id`),
  UNIQUE KEY `unique_section_course` (`section_id`,`course_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `sections`
--

LOCK TABLES `sections` WRITE;
/*!40000 ALTER TABLE `sections` DISABLE KEYS */;
INSERT INTO `sections` VALUES ('A','TARAN_101','rebello@gm.com','csca','caca',20,'spring',2020,2),('ADA_A','CSE203','rebello@gm.com','MONDAY_TUESDAY 9:30-11:00','LHC101',1,'spring',2020,1),('FI_A','final_100','rohit@gm.com','mon','LHC',2,'spring',2020,2),('IP_A','CSE101','rohit@gm.com','MON,WED  9:30-11:00a.m','LHC 101',50,'Winter',2025,0),('IP_B','CSE101','thomas@gm.com','MON WED 9:30-11:00 A.M','LHC 201',1,'winter',2024,9),('LA_A','MTH101','thomas@gm.com','MON , TUES','LHC',200,'winter',2024,1),('OS_A','CSE203','victor@gm.com','MONDAY TUESDAY','LHC 201',0,'spring',2025,0),('PP_A','CSE333','thomas@gm.com','Tuesday Thursday 9:30-11:00 a.m','LHC 201',150,'spring',2025,1),('SEC_A','CSE201','victor@gm.com','MON Thurs 9:30-11::00am','LHC101',1,'spring',2023,1),('SEC_ddv','CSE203','rohit@gm.com','MONDAY,WEDNESDAY   9:30-11:00a.m','OLD ACAD C12',2,'winter',2025,1),('test','CSE112','rohit@gm.com','MON','LHC 101',20,'spring',2024,1),('tt_a','test_100','rebello@gm.com','mon','lhc 201',10,'spring',2024,2);
/*!40000 ALTER TABLE `sections` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `settings`
--

DROP TABLE IF EXISTS `settings`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `settings` (
  `maintenance_mode` int DEFAULT '0'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `settings`
--

LOCK TABLES `settings` WRITE;
/*!40000 ALTER TABLE `settings` DISABLE KEYS */;
INSERT INTO `settings` VALUES (0);
/*!40000 ALTER TABLE `settings` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `students`
--

DROP TABLE IF EXISTS `students`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `students` (
  `user_id` varchar(250) NOT NULL,
  `roll_no` int NOT NULL,
  `program` varchar(50) NOT NULL,
  `year` int NOT NULL,
  PRIMARY KEY (`user_id`,`roll_no`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `students`
--

LOCK TABLES `students` WRITE;
/*!40000 ALTER TABLE `students` DISABLE KEYS */;
INSERT INTO `students` VALUES ('abcd@gm.com',101,'CSAM',2024),('baunu@gm.com',607,'csd',2024),('mannu@gm.com',103,'csss',2024),('rushil@gm.com',105,'cse',2024),('shanky@gm.com',521,'CSAI',2024),('taran@gm.com',101,'CSD',2024);
/*!40000 ALTER TABLE `students` ENABLE KEYS */;
UNLOCK TABLES;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2025-11-09  1:17:10
