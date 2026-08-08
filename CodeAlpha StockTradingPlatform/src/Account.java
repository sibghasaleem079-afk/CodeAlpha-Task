public class Account {


    private double balance;


    public Account(){

        balance = 10000;

    }


    public double getBalance(){

        return balance;

    }


    public boolean deductBalance(double amount){


        if(balance >= amount){

            balance -= amount;

            return true;

        }


        return false;

    }


    public void addBalance(double amount){

        balance += amount;

    }


}