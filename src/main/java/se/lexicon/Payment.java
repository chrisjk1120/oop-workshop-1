package se.lexicon;
import java.util.ArrayList;
import java.util.Arrays;
public class Payment {
    private int balance=0;
    CoinDenomiations[] coins = {CoinDenomiations.ONE,CoinDenomiations.TWO,CoinDenomiations.FIVE,CoinDenomiations.TEN,CoinDenomiations.TWENTY,CoinDenomiations.FIVE};
    public void handleDeposit()
    {

        int insertedCoin=0;
        IO.println("Balance: " + this.getBalance() + "SEK");
        IO.println();
        insertedCoin=Integer.parseInt(IO.readln("> Insert coin:"));
        if(validCoin(insertedCoin))
        {
            this.balance=+insertedCoin;
        } else {
            throw new IllegalArgumentException("Valid coin values are: 1,2,5,10,20 and 50. You cannot deposit negative values.");
        }
    }
    public void pay(int sum)
    {
        this.balance=this.balance-sum; // Subtract value from current balance.
    }
    private boolean validCoin(int value)
    {
        boolean found =false;
        for(CoinDenomiations coin : CoinDenomiations.values())
        {
            if(coin.getValue() == value) {
                found = true;
                break;
            }
        }
        return found;
    }
    public int getBalance() {
        return balance;
    }

    public void setBalance(int balance) {
        this.balance = balance;
    }
}
