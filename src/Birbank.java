public class Birbank extends Bank{
    private double depozit;
    private double withdraw;
    private String cardType;
    private double afterBalans;

    public Birbank(int userId , long ibanNum , String username , double balance , String cardType , double depozit , double withdraw) {
        super(userId , ibanNum , username , balance);
        this.depozit = depozit;
        this.withdraw = withdraw;
        this.cardType = cardType;
    }

    public void setAfterBalans(double afterBalans) {
        this.afterBalans = afterBalans;
    }

    public double getafterBalans(){
        return getBalance() + getDepozit() - getWithdraw();
    }
    public void Depozit(double depozit){
        this.depozit = depozit;
    }

    public void Withdraw(double withdraw){
        this.withdraw = withdraw;
    }

    public void cardType(String cardType){
        this.cardType = cardType;
    }

    public double getDepozit() {
        return depozit;
    }

    public void setDepozit(double depozit) {
        this.depozit = depozit;
    }

    public double getWithdraw() {
        return withdraw;
    }

    public void setWithdraw(double withdraw) {
        this.withdraw = withdraw;
    }

    public String getCardType() {
        return cardType;
    }

    public void setCardType(String cardType) {
        this.cardType = cardType;
    }

    @Override
    public String toString(){
        return "===== BIRBANK =====\n\n" +
                "User ID: " + getUserId() + "\n" +
                "Username: " + getUsername() + "\n" +
                "IBAN: " + getIbanNum() + "\n" +
                "Card Type: " + getCardType() + "\n" +
                "Balance: " + getBalance() + " AZN" + "\n" +
                "Depozit: " + getDepozit() + " AZN" + "\n" +
                "Withdraw: " + getWithdraw() + " AZN" + "\n" +
                "AfterBalans: " + getafterBalans() + " AZN";
    }
}
