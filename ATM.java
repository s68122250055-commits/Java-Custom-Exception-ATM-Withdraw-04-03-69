public class ATM {

    // ข
    public static void withdraw(double balance, double amount) {

        if (amount > balance) {
            throw new MyTestException("Insufficient balance", 2001);
        }

        System.out.println("Withdraw successful");
    }

        // ค
        public static void main(String[] args) {

            double balance = 1000;
            double amount = 1500;   // ลองเปลี่ยนเป็น 500 ดูอีกกรณี

            try {
                withdraw(balance, amount);
            } 
            catch (MyTestException e) {
                System.out.println("Error code: " + e.getErrorCode());
                System.out.println("Message: " + e.getMessage());
            }
        }
}
