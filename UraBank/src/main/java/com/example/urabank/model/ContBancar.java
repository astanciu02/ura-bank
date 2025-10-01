package com.example.urabank.model;

public class ContBancar {

    private Client client;
    private String cardNumber;
    private String PIN;
    private Person nume;
    private double balance;
    public static final String CURRENCY = "RON";

    public static final double MINIMUM_BALANCE = 0;
    private double savingsBalance;
    public static final double SAVING_INTEREST_RATE = 0.05; //interest rate 5%

    //constructor
    public ContBancar(Client client, String cardNumber, String PIN, Person nume, double balance) {
        this.client = client;
        this.cardNumber = cardNumber;
        this.PIN = PIN;
        this.nume = nume;
        this.balance = balance;
        this.savingsBalance = 0;
    }

    //getters and setters
    public Client getClient() {
        return client;
    }
    public void setClient(Client client) {
        this.client = client;
    }
    public String getCardNumber() {
        return cardNumber;
    }
    public void setCardNumber(String cardNumber) {
        this.cardNumber = cardNumber;
    }
    public String getPIN() {
        return PIN;
    }
    public void setPIN(String PIN) {
        this.PIN = PIN;
    }
    public Person getNume() {
        return nume;
    }
    public void setNume(Person nume) {
        this.nume = nume;
    }
    public double getBalance() {
        return balance;
    }

    public double getSavingsBalance() {
        return savingsBalance;
    }
  public boolean verifyPIN(String PIN)
  {
      return this.PIN.equals(PIN);
  }

  public void deposit(double amount){
        if (amount <= 0 )
        {
            throw new IllegalArgumentException("Suma trebuie sa fie mai mare ca 0");
        }
        balance += amount;
  }

  public void withdraw(double amount){
        if (amount <= 0 ){
            throw new IllegalArgumentException("Suma trebuie sa fie mai mare ca 0");
        }
        if ( amount > balance ){
            throw new IllegalArgumentException("Suma trebuie sa fie mai mica sau egala cu soldul!");
        }
        balance -= amount;
  }

  public void transferTo( ContBancar destinationAccount, double amount, String description)
  {
      if (amount <= 0 ){
          throw new IllegalArgumentException("Suma trebuie sa fie mai mare ca 0");
      }
      if ( amount > balance ){
          throw new IllegalArgumentException("Fonduri insuficiente!");
      }
      balance -= amount;
      destinationAccount.balance += amount;

      addTransaction("Transfer catre " + destinationAccount.getClient().getClientID(), -amount);
      destinationAccount.addTransaction("Transfer de la " + this.client.getClientID(), amount);
  }
      public void addTransaction(String type, double amount) {
        //implementare pt istoric de tranzactii
      }
    public void addToSavings(double amount) {
        if (amount <= 0 ){
            throw new IllegalArgumentException("Suma trebuie sa fie mai mare ca 0");
        }
        if ( amount > balance ){
            throw new IllegalArgumentException("Fonduri insuficiente!");
        }
        balance -= amount;
        savingsBalance += amount;
        addTransaction("Depunere economii", -amount);
    }
    public void withdrawFromSavings(double amount) {
        if (amount <= 0 ){
            throw new IllegalArgumentException("Suma trebuie sa fie mai mare ca 0");
        }
        if ( amount > savingsBalance ){
            throw new IllegalArgumentException("Fonduri insuficiente!");
        }
        balance += amount;
        savingsBalance -= amount;
        addTransaction("Retrage economii", amount);
    }
      public void applySavingsInterest() {
        if (savingsBalance > 0) {
         double interest = savingsBalance * SAVING_INTEREST_RATE;
        }
      }
      @Override
      public String toString() {
        return "Contul + " + cardNumber + " apartine lui " + nume.getFirstName() + " " + nume.getLastName() + " " + nume.getLastName()
                + " si are un sold de " + balance + " " + CURRENCY;
      }
}
