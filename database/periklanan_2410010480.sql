-- phpMyAdmin SQL Dump
-- version 5.2.1
-- https://www.phpmyadmin.net/
--
-- Host: 127.0.0.1
-- Generation Time: Dec 04, 2026 at 01:56 PM
-- Server version: 10.4.32-MariaDB
-- PHP Version: 8.2.12

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Database: `periklanan_2410010480`
--

-- --------------------------------------------------------

--
-- Table structure for table `detail_order`
--

CREATE TABLE `detail_order` (
  `id_detailorder` int(11) NOT NULL,
  `id_order` int(11) NOT NULL,
  `id_jamtayang` int(11) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `detail_order`
--

INSERT INTO `detail_order` (`id_detailorder`, `id_order`, `id_jamtayang`) VALUES
(2, 2, 2);

-- --------------------------------------------------------

--
-- Table structure for table `iklan`
--

CREATE TABLE `iklan` (
  `id_iklan` int(11) NOT NULL,
  `bentuk_iklan` varchar(50) NOT NULL,
  `durasi` varchar(20) DEFAULT NULL,
  `ket` varchar(100) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `iklan`
--

INSERT INTO `iklan` (`id_iklan`, `bentuk_iklan`, `durasi`, `ket`) VALUES
(1, 'TV ', '30 detik', 'Disney'),
(8, 'Adlibs', '30 detik', 'Dibacakan penyiar');

-- --------------------------------------------------------

--
-- Table structure for table `jamtayang`
--

CREATE TABLE `jamtayang` (
  `id_jamtayang` int(11) NOT NULL,
  `id_waktutayang` int(11) NOT NULL,
  `jam` time NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `jamtayang`
--

INSERT INTO `jamtayang` (`id_jamtayang`, `id_waktutayang`, `jam`) VALUES
(2, 2, '07:00:00'),
(3, 2, '08:59:00');

-- --------------------------------------------------------

--
-- Table structure for table `konfirmasi`
--

CREATE TABLE `konfirmasi` (
  `id_konfirmasi` int(11) NOT NULL,
  `id_kontrak` int(11) NOT NULL,
  `id_order` int(11) NOT NULL,
  `id_user` int(11) NOT NULL,
  `bukti_konfirmasi` varchar(255) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `konfirmasi`
--

INSERT INTO `konfirmasi` (`id_konfirmasi`, `id_kontrak`, `id_order`, `id_user`, `bukti_konfirmasi`) VALUES
(2, 2, 2, 2, 'bukti_transfer.jpg'),
(3, 2, 2, 4, 'bukti_transaksi_matahari.png');

-- --------------------------------------------------------

--
-- Table structure for table `kontrak`
--

CREATE TABLE `kontrak` (
  `id_kontrak` int(11) NOT NULL,
  `id_user` int(11) NOT NULL,
  `mulai_siar` date DEFAULT NULL,
  `akhir_siar` date DEFAULT NULL,
  `status` varchar(20) DEFAULT 'Menunggu'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `kontrak`
--

INSERT INTO `kontrak` (`id_kontrak`, `id_user`, `mulai_siar`, `akhir_siar`, `status`) VALUES
(2, 2, '2025-12-01', '2025-12-11', 'Menunggu'),
(4, 4, '2025-11-08', '2026-01-01', 'selesai');

-- --------------------------------------------------------

--
-- Table structure for table `orders`
--

CREATE TABLE `orders` (
  `id_order` int(11) NOT NULL,
  `id_user` int(11) NOT NULL,
  `id_iklan` int(11) NOT NULL,
  `id_waktutayang` int(11) NOT NULL,
  `tgl_order` date NOT NULL,
  `lama_kontrak` int(11) DEFAULT NULL,
  `awal_siar` date DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `orders`
--

INSERT INTO `orders` (`id_order`, `id_user`, `id_iklan`, `id_waktutayang`, `tgl_order`, `lama_kontrak`, `awal_siar`) VALUES
(2, 2, 1, 2, '2026-10-10', 14, '2026-10-12');

-- --------------------------------------------------------

--
-- Table structure for table `user`
--

CREATE TABLE `user` (
  `id_user` int(11) NOT NULL,
  `nama_user` varchar(50) NOT NULL,
  `alamat` varchar(100) DEFAULT NULL,
  `username` varchar(50) NOT NULL,
  `password` varchar(255) NOT NULL,
  `level` varchar(20) NOT NULL,
  `jenis_promosi` varchar(50) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `user`
--

INSERT INTO `user` (`id_user`, `nama_user`, `alamat`, `username`, `password`, `level`, `jenis_promosi`) VALUES
(2, 'Tulipgggg', 'Jln Handil Bakti', 'manggas', '123456', 'Klienttt', 'makanan'),
(4, 'Bulan', 'Jln Sultan Adam', 'Kuning', '123456', 'Admin', 'minuman'),
(5, 'Santoso', 'Padang', 'santoso', 'santoso123', 'pelanggan', 'Produk Kuliner'),
(6, 'yaya', 'jln pegangsaant', 'ya', '12345', 'admin', 'baju'),
(7, 'Tulip', 'Jln Handil Bakti', 'yayayaj', '123456', 'Admin', 'minuman');

-- --------------------------------------------------------

--
-- Table structure for table `waktutayang`
--

CREATE TABLE `waktutayang` (
  `id_waktutayang` int(11) NOT NULL,
  `jenis_waktu` varchar(30) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `waktutayang`
--

INSERT INTO `waktutayang` (`id_waktutayang`, `jenis_waktu`) VALUES
(2, 'Prime Waktu'),
(4, 'Prime drink'),
(5, 'Prime Time');

--
-- Indexes for dumped tables
--

--
-- Indexes for table `detail_order`
--
ALTER TABLE `detail_order`
  ADD PRIMARY KEY (`id_detailorder`),
  ADD KEY `fk_detailorder_order` (`id_order`),
  ADD KEY `fk_detailorder_jamtayang` (`id_jamtayang`);

--
-- Indexes for table `iklan`
--
ALTER TABLE `iklan`
  ADD PRIMARY KEY (`id_iklan`);

--
-- Indexes for table `jamtayang`
--
ALTER TABLE `jamtayang`
  ADD PRIMARY KEY (`id_jamtayang`),
  ADD KEY `fk_jamtayang_waktutayang` (`id_waktutayang`);

--
-- Indexes for table `konfirmasi`
--
ALTER TABLE `konfirmasi`
  ADD PRIMARY KEY (`id_konfirmasi`),
  ADD KEY `fk_konfirmasi_kontrak` (`id_kontrak`),
  ADD KEY `fk_konfirmasi_order` (`id_order`),
  ADD KEY `fk_konfirmasi_user` (`id_user`);

--
-- Indexes for table `kontrak`
--
ALTER TABLE `kontrak`
  ADD PRIMARY KEY (`id_kontrak`),
  ADD KEY `fk_kontrak_user` (`id_user`);

--
-- Indexes for table `orders`
--
ALTER TABLE `orders`
  ADD PRIMARY KEY (`id_order`),
  ADD KEY `fk_order_user` (`id_user`),
  ADD KEY `fk_order_iklan` (`id_iklan`),
  ADD KEY `fk_order_waktutayang` (`id_waktutayang`);

--
-- Indexes for table `user`
--
ALTER TABLE `user`
  ADD PRIMARY KEY (`id_user`),
  ADD UNIQUE KEY `username` (`username`);

--
-- Indexes for table `waktutayang`
--
ALTER TABLE `waktutayang`
  ADD PRIMARY KEY (`id_waktutayang`);

--
-- AUTO_INCREMENT for dumped tables
--

--
-- AUTO_INCREMENT for table `detail_order`
--
ALTER TABLE `detail_order`
  MODIFY `id_detailorder` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=5;

--
-- AUTO_INCREMENT for table `iklan`
--
ALTER TABLE `iklan`
  MODIFY `id_iklan` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=9;

--
-- AUTO_INCREMENT for table `jamtayang`
--
ALTER TABLE `jamtayang`
  MODIFY `id_jamtayang` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=6;

--
-- AUTO_INCREMENT for table `konfirmasi`
--
ALTER TABLE `konfirmasi`
  MODIFY `id_konfirmasi` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=6;

--
-- AUTO_INCREMENT for table `kontrak`
--
ALTER TABLE `kontrak`
  MODIFY `id_kontrak` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=6;

--
-- AUTO_INCREMENT for table `orders`
--
ALTER TABLE `orders`
  MODIFY `id_order` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=5;

--
-- AUTO_INCREMENT for table `user`
--
ALTER TABLE `user`
  MODIFY `id_user` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=8;

--
-- AUTO_INCREMENT for table `waktutayang`
--
ALTER TABLE `waktutayang`
  MODIFY `id_waktutayang` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=6;

--
-- Constraints for dumped tables
--

--
-- Constraints for table `detail_order`
--
ALTER TABLE `detail_order`
  ADD CONSTRAINT `fk_detailorder_jamtayang` FOREIGN KEY (`id_jamtayang`) REFERENCES `jamtayang` (`id_jamtayang`),
  ADD CONSTRAINT `fk_detailorder_order` FOREIGN KEY (`id_order`) REFERENCES `orders` (`id_order`);

--
-- Constraints for table `jamtayang`
--
ALTER TABLE `jamtayang`
  ADD CONSTRAINT `fk_jamtayang_waktutayang` FOREIGN KEY (`id_waktutayang`) REFERENCES `waktutayang` (`id_waktutayang`);

--
-- Constraints for table `konfirmasi`
--
ALTER TABLE `konfirmasi`
  ADD CONSTRAINT `fk_konfirmasi_kontrak` FOREIGN KEY (`id_kontrak`) REFERENCES `kontrak` (`id_kontrak`),
  ADD CONSTRAINT `fk_konfirmasi_order` FOREIGN KEY (`id_order`) REFERENCES `orders` (`id_order`),
  ADD CONSTRAINT `fk_konfirmasi_user` FOREIGN KEY (`id_user`) REFERENCES `user` (`id_user`);

--
-- Constraints for table `kontrak`
--
ALTER TABLE `kontrak`
  ADD CONSTRAINT `fk_kontrak_user` FOREIGN KEY (`id_user`) REFERENCES `user` (`id_user`);

--
-- Constraints for table `orders`
--
ALTER TABLE `orders`
  ADD CONSTRAINT `fk_order_iklan` FOREIGN KEY (`id_iklan`) REFERENCES `iklan` (`id_iklan`),
  ADD CONSTRAINT `fk_order_user` FOREIGN KEY (`id_user`) REFERENCES `user` (`id_user`),
  ADD CONSTRAINT `fk_order_waktutayang` FOREIGN KEY (`id_waktutayang`) REFERENCES `waktutayang` (`id_waktutayang`);
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
