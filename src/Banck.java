public class Banck {
int accountNumber;
double balance;
public Banck(int accountNumber, double balance) {
    this.accountNumber = accountNumber;
    this.balance = balance;
}
     double deposit(double amount) {
    balance += amount;
    return balance;
    }
double withdraw(double amount){
balance -= amount;
return balance;
}
     void displayBalance(){
    System.out.println("account Number"+ accountNumber );
    System.out.println("account Number"+ balance );

    }





}

