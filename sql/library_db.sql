CREATE DATABASE LibraryDB;
GO

USE LibraryDB;
GO

CREATE TABLE Staff (
    staffId VARCHAR(20) PRIMARY KEY,
    fullName NVARCHAR(100),
    username VARCHAR(50),
    password VARCHAR(100),
    role NVARCHAR(50)
);

CREATE TABLE Client (
    clientId VARCHAR(20) PRIMARY KEY,
    fullName NVARCHAR(100),
    email VARCHAR(100),
    phone VARCHAR(20)
);

CREATE TABLE Book (
    bookId VARCHAR(20) PRIMARY KEY,
    title NVARCHAR(200),
    author NVARCHAR(100),
    bookStatus NVARCHAR(50)
);

CREATE TABLE BorrowTransaction (
    transactionId VARCHAR(20) PRIMARY KEY,
    clientId VARCHAR(20),
    staffId VARCHAR(20),
    borrowDate DATE,
    dueDate DATE,
    returnDate DATE NULL,
    transactionStatus NVARCHAR(50),

    FOREIGN KEY (clientId) REFERENCES Client(clientId),
    FOREIGN KEY (staffId) REFERENCES Staff(staffId)
);

CREATE TABLE BorrowedBook (
    borrowedBookId VARCHAR(20) PRIMARY KEY,
    transactionId VARCHAR(20),
    bookId VARCHAR(20),
    returnCondition NVARCHAR(100),

    FOREIGN KEY (transactionId) REFERENCES BorrowTransaction(transactionId),
    FOREIGN KEY (bookId) REFERENCES Book(bookId)
);

CREATE TABLE FineCard (
    fineId VARCHAR(20) PRIMARY KEY,
    transactionId VARCHAR(20),
    fineAmount FLOAT,
    fineDate DATE,
    reason NVARCHAR(255),
    paymentStatus NVARCHAR(50),

    FOREIGN KEY (transactionId) REFERENCES BorrowTransaction(transactionId)
);

INSERT INTO Staff VALUES
('NV001', N'Nhân viên A', 'staffA', '123456', N'Thủ thư');

INSERT INTO Client VALUES
('KH001', N'Nguyễn Văn B', 'nguyenvanb@example.com', '0987654321');

INSERT INTO Book VALUES
('S01', N'Lập trình Java', N'Nguyễn Văn A', N'Đang mượn'),
('S02', N'Cấu trúc dữ liệu', N'Trần Văn C', N'Đang mượn');

INSERT INTO BorrowTransaction VALUES
('PM001', 'KH001', 'NV001', '2026-04-25', '2026-05-02', NULL, N'Đang mượn');

INSERT INTO BorrowedBook VALUES
('BB001', 'PM001', 'S01', N'Chưa trả'),
('BB002', 'PM001', 'S02', N'Chưa trả');
