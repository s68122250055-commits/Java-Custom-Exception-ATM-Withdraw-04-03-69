# Java Custom Exception – ATM Withdraw

โปรแกรมนี้เป็นตัวอย่างการสร้าง **Custom Exception** ในภาษา **Java**  
โดยจำลองการถอนเงินจากบัญชี  **ATM**  หากจำนวนเงินที่ต้องการถอนมากกว่ายอดเงินคงเหลือ  ระบบจะทำการ Throw Exception พร้อมแสดงรหัสข้อผิดพลาด

###  ข้อ ก – สร้าง Custom Exception

```java
public  class  MyTestException  extends  RuntimeException {

     private  int  errorCode;

     public  MyTestException(String  message, int  errorCode) {
        super(message);
        this.errorCode  = errorCode;

    }

    public  int  getErrorCode() {
	        return errorCode;

    }
}
```
**ใช้สำหรับแจ้งข้อผิดพลาดกรณีเงินไม่พอ**

### ข้อ ข – สร้างเมธอด withdraw()
```java
    // ข
    public  static  void  withdraw(double  balance, double  amount) {

        if (amount > balance) {
            throw  new  MyTestException("Insufficient balance", 2001);
        }

        System.out.println("Withdraw successful");

    }

```
การทำงาน:

-   ถ้า amount > balance
    -   throw new MyTestException("Insufficient balance", 2001)
        
-   ถ้าเงินพอ
    -   แสดงข้อความ "Withdraw successful"
```java

    // ค
    public  static  void  main(String[] args) {
    
        double  balance  =  1000;
        double  amount  =  1500; // ลองเปลี่ยนเป็น 500 ดูอีกกรณี
        
        try {
            withdraw(balance, amount);
        }
            catch (MyTestException  e) {
                System.out.println("Error code: "  +  e.getErrorCode());
                System.out.println("Message: "  +  e.getMessage());
            }
        }
 ```

### โค้ด ATM.java
```java
public class ATM {
    // ข
    public  static  void  withdraw(double  balance, double  amount) {

        if (amount > balance) {
            throw  new  MyTestException("Insufficient balance", 2001);
        }

        System.out.println("Withdraw successful");

    }
        // ค
    public  static  void  main(String[] args) {
    
        double  balance  =  1000;
        double  amount  =  1500; // ลองเปลี่ยนเป็น 500 ดูอีกกรณี
        
        try {
            withdraw(balance, amount);
        }
            catch (MyTestException  e) {
                System.out.println("Error code: "  +  e.getErrorCode());
                System.out.println("Message: "  +  e.getMessage());
            }
        }
   }
```
### ตัวอย่างผลลัพธ์

กรณีเงินไม่พอ:
```
Error code: 2001
Message: Insufficient balance
```

กรณีเงินพอ:
```
Withdraw successful
```

ผู้จัดทำ:  นาย พิษณุ คำพิมพ์ปิด รหัตนักศึกษา: 6812250055
วันที่: 04/03/69
