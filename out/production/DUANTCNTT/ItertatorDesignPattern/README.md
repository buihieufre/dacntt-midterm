# Iterator Design Pattern - Quan ly nhan vien

Vi du nay mo ta cach su dung Iterator Pattern de quan ly danh sach nhan vien. Bo suu tap `EmployeeCollection` tao ra iterator rieng (`EmployeeIterator`) giup duyet danh sach nhan vien ma khong can lo lang ve cach du lieu duoc luu tru. 

## Cau truc
- `Employee`: Thong tin nhan vien (id, ten, phong ban).
- `EmployeeIterator`: Dinh nghia cac thao tac co ban cua iterator.
- `EmployeeCollection`: Dinh nghia cac thao tac voi bo suu tap nhan vien va tra ve iterator.
- `EmployeeCollectionImpl`: Trien khai bo suu tap, cho phep them/xoa nhan vien.
- `EmployeeIteratorImpl`: Trien khai iterator duyet danh sach.
- `IteratorPatternDemo`: Lop chinh tao du lieu mau va in ket qua.

## Cach chay
Bien dich tat ca cac file Java trong thu muc:

```bash
javac *.java
java IteratorPatternDemo
```
