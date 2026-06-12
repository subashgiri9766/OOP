class BankAccount{
    private String accountHolder;
    private double amount;

    public void setAccountHolder(String name){
        this.accountHolder = name;
    }
    public void setAmount(double amount){
        this.amount = amount;
    }
    public String getAccountHolder(){
        return accountHolder;
    }
    public double getAmount(){
        return amount;
    }
}

public class Encapsulation {
    public static void main(String[] args) {
        BankAccount ba = new BankAccount();
        ba.setAccountHolder("Subash");
        ba.setAmount(9999999);

        System.out.println("Account Holder:"+ba.getAccountHolder());
        System.out.println("Balance: "+ba.getAmount());
    }
}