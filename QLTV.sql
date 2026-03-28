CREATE DATABASE QLTV;

USE QLTV;

INSERT INTO students (student_code, name, class_name)
VALUES 
('SV001', 'Nguyen Van A', 'CNTT1'),
('SV002', 'Tran Thi B', 'CNTT2'),
('SV003', 'Le Van C', 'CNTT3');

INSERT INTO books (book_code, name, author) VALUES
('B001', 'Clean Code', 'Robert C. Martin'),
('B002', 'Effective Java', 'Joshua Bloch'),
('B003', 'Design Patterns', 'Erich Gamma'),
('B004', 'Refactoring', 'Martin Fowler'),
('B005', 'Java Concurrency in Practice', 'Brian Goetz'),
('B006', 'Spring in Action', 'Craig Walls'),
('B007', 'Head First Java', 'Kathy Sierra'),
('B008', 'The Pragmatic Programmer', 'Andrew Hunt'),
('B009', 'Algorithms', 'Robert Sedgewick'),
('B010', 'Introduction to Algorithms', 'Thomas H. Cormen');

INSERT INTO phieu_muon (ma_phieu_muon, ngay_muon, student_id) VALUES
('PM001', '2025-01-01', 1),
('PM002', '2025-01-05', 1),
('PM003', '2025-01-10', 1);

INSERT INTO phieu_muon_book (phieu_muon_id, book_id)
VALUES
-- Phiếu 1
(1, 1),
(1, 2),
(1, 3),

-- Phiếu 2
(2, 4),
(2, 5),
(2, 6),

-- Phiếu 3
(3, 7),
(3, 8),
(3, 9),
(3, 10);