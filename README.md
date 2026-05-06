# Library Return MVC - Java Swing + SQL Server

Project demo module: **Trả sách và xử lý vi phạm**.

## Cấu trúc

- `model`: Staff, Client, Book, BorrowTransaction, BorrowedBook, FineCard
- `dao`: BorrowTransactionDAO, BorrowedBookDAO, BookDAO, FineCardDAO
- `controller`: ReturnBookController, ViolationController
- `view`: SearchBorrowFrm, BorrowTransactionListFrm, ReturnBookFrm, ViolationFrm
- `util`: DBConnection

## Tạo CSDL

Mở SQL Server Management Studio và chạy:

```sql
sql/library_db.sql
```

Bảng `BorrowedBook` đúng theo bản chốt:

```text
BorrowedBook(borrowedBookId, transactionId, bookId, returnCondition)
```

Không có cột `note`.

## Sửa kết nối database

Mở:

```text
src/main/java/com/ducanh/library/util/DBConnection.java
```

Sửa:

```java
private static final String USER = "sa";
private static final String PASSWORD = "123456";
```

## Chạy project

Mở bằng NetBeans/IntelliJ như Maven project.

Class chính:

```text
com.ducanh.library.Main
```

Dữ liệu test:

```text
Mã khách hàng: KH001
Mã phiếu mượn: PM001
Sách: S01, S02
```
