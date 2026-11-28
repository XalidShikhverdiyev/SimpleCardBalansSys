public class Bank {
    private int userId;
    private long ibanNum;
    private String username;
    private double balance;


    public Bank(int userId, long ibanNum, String username , double balance) {
        this.userId = userId;
        this.ibanNum = ibanNum;
        this.username = username;
        this.balance = balance;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public void setIbanNum(long ibanNum) {
        this.ibanNum = ibanNum;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public long getIbanNum() {
        return ibanNum;
    }

    public String getUsername() {
        return username;
    }


}



