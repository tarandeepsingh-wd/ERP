-- MySQL dump 10.13  Distrib 8.0.43, for Win64 (x86_64)
--
-- Host: localhost    Database: erp
-- ------------------------------------------------------
-- Server version	8.0.43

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
INSERT INTO `courselist` VALUES ('CSE100','Introduction to Programming',4),('CSE101','Introduction to Computer Science',3),('CSE102','Data Structures',4),('CSE103','Algorithms',4),('CSE104','Computer Organization',3),('CSE105','Operating Systems',4),('CSE106','Databases',3),('CSE107','Software Engineering',3),('CSE108','Computer Networks',3),('CSE109','Artificial Intelligence',3),('CSE110','Machine Learning',3),('CSE111','Compiler Design',3),('CSE112','Web Development',3),('CSE113','Mobile App Development',3),('CSE114','Cloud Computing',3),('CSE115','Cybersecurity',3),('CSE116','Parallel Computing',3),('CSE117','Computer Graphics',3),('CSE118','Human-Computer Interaction',3),('CSE119','Embedded Systems',3),('CSE120','Software Testing',3),('CSE121','Big Data Analytics',3),('CSE122','Data Mining',3),('CSE123','Internet of Things',3),('CSE124','Blockchain Technology',3),('CSE125','Quantum Computing',3),('CSE126','Natural Language Processing',3),('CSE127','Computer Vision',3),('CSE128','Game Development',3),('CSE129','Digital Signal Processing',3),('CSE130','Network Security',3),('CSE131','Agile Methodologies',3),('CSE132','DevOps Practices',3),('CSE133','Embedded Programming',3),('CSE134','Microprocessors',3),('CSE135','Operating System Lab',2),('CSE136','Database Lab',2),('CSE137','Data Structures Lab',2),('CSE138','Web Development Lab',2),('CSE139','Machine Learning Lab',2),('CSE140','Cloud Lab',2),('CSE141','AI Lab',2),('CSE142','Cybersecurity Lab',2),('CSE143','Networking Lab',2),('CSE144','Compiler Lab',2),('CSE145','Software Engineering Lab',2),('CSE146','IoT Lab',2),('CSE147','Blockchain Lab',2),('CSE148','Quantum Lab',2),('CSE149','NLP Lab',2),('CSE150','Computer Vision Lab',2),('CSE151','Ethical Hacking',3),('CSE152','Advanced Algorithms',4),('CSE153','Deep Learning',3),('CSE154','Robotics',3),('CSE155','Data Visualization',3),('CSE156','Software Project Management',3),('CSE157','Distributed Systems',3),('CSE158','Mobile Computing',3),('CSE159','Advanced Networking',3),('CSE160','Computer Architecture',3),('CSE161','Embedded Systems Design',3),('CSE162','Parallel Programming',3),('CSE163','Graphics Programming',3),('CSE164','HCI Design Lab',2),('CSE165','Network Lab',2),('CSE166','Advanced DBMS',3),('CSE167','Software Security',3),('CSE168','Machine Learning Advanced',3),('CSE169','AI Advanced',3),('CSE170','Cloud Security',3),('CSE171','Data Analytics Advanced',3),('CSE172','IoT Advanced',3),('CSE173','Blockchain Advanced',3),('CSE174','Quantum Algorithms',3),('CSE175','Natural Language Understanding',3),('CSE176','Computer Vision Advanced',3),('CSE177','Game Engine Programming',3),('CSE178','Digital Forensics',3),('CSE179','Embedded Lab Advanced',2),('CSE180','OS Kernel Lab',2),('CSE181','Database Admin Lab',2),('CSE182','DevOps Lab',2),('CSE183','Big Data Lab',2),('CSE184','Cloud Dev Lab',2),('CSE185','Deep Learning Lab',2),('CSE186','Robotics Lab',2),('CSE187','Software Testing Lab',2),('CSE188','Advanced Security Lab',2),('CSE189','AI Project Lab',2),('CSE190','Networking Project Lab',2),('CSE191','Project Management Lab',2),('CSE192','Advanced Embedded Lab',2),('CSE193','Parallel Computing Lab',2),('CSE194','Graphics Lab',2),('CSE195','Mobile App Project Lab',2),('CSE196','Quantum Computing Lab',2),('CSE197','Blockchain Project Lab',2),('CSE198','IoT Project Lab',2),('CSE199','Data Science Lab',2),('CSE200','Capstone Project',4);
/*!40000 ALTER TABLE `courselist` ENABLE KEYS */;
UNLOCK TABLES;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2025-11-27 20:58:45
