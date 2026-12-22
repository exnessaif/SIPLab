CREATE DATABASE IF NOT EXISTS siplab; USE siplab;
CREATE TABLE petugas(id INT AUTO_INCREMENT PRIMARY KEY,username VARCHAR(30) UNIQUE,password VARCHAR(50),nama VARCHAR(60)) ENGINE=InnoDB;
CREATE TABLE anggota(id VARCHAR(10) PRIMARY KEY,jenis VARCHAR(20),nama VARCHAR(60),no_hp VARCHAR(20),nomor_induk VARCHAR(30),prodi_unit VARCHAR(50)) ENGINE=InnoDB;
CREATE TABLE alat(kode VARCHAR(10) PRIMARY KEY,jenis VARCHAR(20),nama VARCHAR(60),stok INT CHECK(stok>=0)) ENGINE=InnoDB;
CREATE TABLE peminjaman(no INT AUTO_INCREMENT PRIMARY KEY,tanggal DATE,anggota_id VARCHAR(10),petugas_id INT,status VARCHAR(10),
 FOREIGN KEY(anggota_id) REFERENCES anggota(id),FOREIGN KEY(petugas_id) REFERENCES petugas(id)) ENGINE=InnoDB;
CREATE TABLE detail_peminjaman(no INT,kode_alat VARCHAR(10),jumlah INT,tgl_kembali DATE NULL,denda INT DEFAULT 0,PRIMARY KEY(no,kode_alat),
 FOREIGN KEY(no) REFERENCES peminjaman(no),FOREIGN KEY(kode_alat) REFERENCES alat(kode)) ENGINE=InnoDB;
INSERT INTO petugas VALUES(1,'admin','admin123','Petugas Lab');
INSERT INTO anggota VALUES('A01','Mahasiswa','Andi','0811','2025001','SI'),('A02','Mahasiswa','Budi','0812','2025002','SI'),('A03','Mahasiswa','Citra','0813','2025003','TI'),('A04','Dosen','Dewi','0814','0601','Lab SI'),('A05','Dosen','Eka','0815','0602','Lab TI');
INSERT INTO alat VALUES('E01','Elektronik','Multimeter',9),('E02','Elektronik','Proyektor',4),('E03','Elektronik','Router',8),('N01','NonElektronik','Tang Crimping',10),('N02','NonElektronik','Obeng Set',10);
INSERT INTO peminjaman VALUES(1,'2026-12-01','A01',1,'KEMBALI'),(2,'2026-12-10','A04',1,'KEMBALI'),(3,'2026-12-20','A02',1,'DIPINJAM');
INSERT INTO detail_peminjaman VALUES(1,'E01',1,'2026-12-05',5000),(2,'N01',2,'2026-12-15',0),(3,'E01',1,NULL,0);
