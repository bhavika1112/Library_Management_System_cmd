-- phpMyAdmin SQL Dump
-- version 5.2.1
-- https://www.phpmyadmin.net/
--
-- Host: 127.0.0.1
-- Generation Time: Oct 18, 2024 at 05:31 PM
-- Server version: 10.4.32-MariaDB
-- PHP Version: 8.0.30

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Database: `library_management_system`
--

-- --------------------------------------------------------

--
-- Table structure for table `admin`
--

CREATE TABLE `admin` (
  `admin_id` int(11) NOT NULL,
  `username` varchar(50) NOT NULL,
  `password` varchar(255) NOT NULL,
  `name` varchar(100) NOT NULL,
  `email` varchar(100) NOT NULL,
  `phone` varchar(20) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `admin`
--

INSERT INTO `admin` (`admin_id`, `username`, `password`, `name`, `email`, `phone`) VALUES
(1, 'admin1', 'password1', 'Amit Sharma', 'amit.sharma@example.com', '987-654-3210'),
(2, 'admin2', 'password2', 'Priya Gupta', 'priya.gupta@example.com', '987-654-3211'),
(3, 'admin3', 'password3', 'Rahul Verma', 'rahul.verma@example.com', '987-654-3212');

-- --------------------------------------------------------

--
-- Table structure for table `book`
--

CREATE TABLE `book` (
  `book_id` int(11) NOT NULL,
  `title` varchar(200) NOT NULL,
  `author` varchar(100) NOT NULL,
  `publisher` varchar(100) NOT NULL,
  `publication_date` date NOT NULL,
  `isbn` varchar(20) NOT NULL,
  `quantity` int(11) NOT NULL,
  `category` varchar(50) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `book`
--

INSERT INTO `book` (`book_id`, `title`, `author`, `publisher`, `publication_date`, `isbn`, `quantity`, `category`) VALUES
(1, 'Database Systems: Complete', 'Hector Garcia-Molina', 'Pearson', '2013-01-01', '991353', 6, 'Database Management System'),
(2, 'Database Management Systems', 'Raghu Ramakrishnan', 'McGraw-Hill', '2012-01-01', '724058', 4, 'Database Management System'),
(3, 'Database Systems', 'Thomas Connolly', 'Pearson', '2015-01-01', '546233', 4, 'Database Management System'),
(4, 'Fundamentals of Database Syste', 'Ramez Elmasri', 'Pearson', '2016-01-01', '458990', 1, 'Database Management System'),
(5, 'Database Systems', 'Michael Kifer', 'Pearson', '2014-01-01', '556252', 1, 'Database Management System'),
(6, 'Introduction to Algorithms', 'Thomas H. Cormen', 'MIT Press', '2009-01-01', '404288', 5, 'Data Structures and Algorithms'),
(7, 'Data Structures and Algorithms', 'Michael T. Goodrich', 'Wiley', '2013-01-01', '252688', 3, 'Data Structures and Algorithms'),
(8, 'Algorithms to Live By', 'Brian Christian', 'Henry Holt and Company', '2016-01-01', '850573', 4, 'Data Structures and Algorithms'),
(9, 'Data Structures and Algorithms', 'Robert Lafore', 'Sams Publishing', '2014-01-01', '694804', 2, 'Data Structures and Algorithms'),
(10, 'The Algorithm Design Manual', 'Steven S. Skiena', 'Springer', '2010-01-01', '822299', 1, 'Data Structures and Algorithms'),
(11, 'Head First Java', 'Kathy Sierra', 'O\'Reilly Media', '2013-01-01', '127087', 5, 'Java'),
(12, 'Java: A Beginner\'s Guide', 'Herbert Schildt', 'McGraw-Hill', '2014-01-01', '768537', 3, 'Java'),
(13, 'Java: The Complete Reference', 'Herbert Schildt', 'McGraw-Hill', '2015-01-01', '661423', 4, 'Java'),
(14, 'Java Programming: From Problem', 'D.S. Malik', 'Cengage Learning', '2016-01-01', '901505', 2, 'Java'),
(15, 'Java: Introduction ', 'Walter Savitch', 'Pearson', '2017-01-01', '623258', 1, 'Java'),
(20, 'Software Engineering', 'Avishi Wadher', 'Wadher Publications', '2019-08-04', '311776', 7, 'Software Engineering');

-- --------------------------------------------------------

--
-- Table structure for table `borrowing`
--

CREATE TABLE `borrowing` (
  `borrowing_id` int(11) DEFAULT NULL,
  `student_id` int(11) NOT NULL,
  `book_id` int(11) NOT NULL,
  `borrow_date` date NOT NULL,
  `return_date` date DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `borrowing`
--

INSERT INTO `borrowing` (`borrowing_id`, `student_id`, `book_id`, `borrow_date`, `return_date`) VALUES
(3, 2, 3, '2023-10-01', NULL),
(4, 3, 4, '2023-10-03', NULL),
(5, 4, 5, '2023-10-04', NULL),
(6, 5, 1, '2023-10-05', NULL),
(7, 6, 2, '2023-10-06', NULL),
(8, 7, 3, '2023-10-07', NULL),
(9, 8, 4, '2023-10-08', NULL),
(10, 9, 5, '2023-10-09', NULL),
(NULL, 1, 20, '2024-10-18', '2024-11-01'),
(NULL, 1, 4, '2024-10-18', '2024-11-01');

-- --------------------------------------------------------

--
-- Table structure for table `student`
--

CREATE TABLE `student` (
  `student_id` int(11) NOT NULL,
  `name` varchar(100) NOT NULL,
  `roll_number` varchar(20) NOT NULL,
  `email` varchar(100) NOT NULL,
  `phone` varchar(20) NOT NULL,
  `department` varchar(50) NOT NULL,
  `password` varchar(255) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `student`
--

INSERT INTO `student` (`student_id`, `name`, `roll_number`, `email`, `phone`, `department`, `password`) VALUES
(1, 'Rahul Singh', 'T001', 'rahul.singh@example.com', '987-654-3200', 'Computer Science', 'password123'),
(2, 'Anjali Mehta', 'T002', 'anjali.mehta@example.com', '987-654-3201', 'Mathematics', 'password123'),
(3, 'Vikram Reddy', 'T003', 'vikram.reddy@example.com', '987-654-3202', 'Physics', 'password123'),
(4, 'Sneha Patel', 'T004', 'sneha.patel@example.com', '987-654-3203', 'Chemistry', 'password123'),
(5, 'Karan Joshi', 'T005', 'karan.joshi@example.com', '987-654-3204', 'Biology', 'password123'),
(6, 'Neha Sharma', 'T006', 'neha.sharma@example.com', '987-654-3205', 'Engineering', 'password123'),
(7, 'Amit Kumar', 'T007', 'amit.kumar@example.com', '987-654-3206', 'Literature', 'password123'),
(8, 'Pooja Nair', 'T008', 'pooja.nair@example.com', '987-654-3207', 'History', 'password123'),
(9, 'Suresh Sinha', 'T009', 'suresh.babu@example.com', '987-654-3208', 'Art', 'password123'),
(10, 'Deepa Iyer', 'T010', 'deepa.iyer@example.com', '987-654-3209', 'Music', 'password123');

--
-- Indexes for dumped tables
--

--
-- Indexes for table `admin`
--
ALTER TABLE `admin`
  ADD PRIMARY KEY (`admin_id`),
  ADD UNIQUE KEY `username` (`username`);

--
-- Indexes for table `book`
--
ALTER TABLE `book`
  ADD PRIMARY KEY (`book_id`),
  ADD UNIQUE KEY `isbn` (`isbn`);

--
-- Indexes for table `borrowing`
--
ALTER TABLE `borrowing`
  ADD UNIQUE KEY `borrowing_id` (`borrowing_id`),
  ADD KEY `student_id` (`student_id`),
  ADD KEY `book_id` (`book_id`);

--
-- Indexes for table `student`
--
ALTER TABLE `student`
  ADD PRIMARY KEY (`student_id`),
  ADD UNIQUE KEY `roll_number` (`roll_number`);

--
-- Constraints for dumped tables
--

--
-- Constraints for table `borrowing`
--
ALTER TABLE `borrowing`
  ADD CONSTRAINT `borrowing_ibfk_1` FOREIGN KEY (`student_id`) REFERENCES `student` (`student_id`),
  ADD CONSTRAINT `borrowing_ibfk_2` FOREIGN KEY (`book_id`) REFERENCES `book` (`book_id`);
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
