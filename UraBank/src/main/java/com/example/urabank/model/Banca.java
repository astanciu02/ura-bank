package com.example.urabank.model;
import com.example.urabank.model.util.FileUtil;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import kotlin.random.Random;

import java.lang.reflect.Type;
import java.util.List;
import java.util.ArrayList;
import java.util.Optional;

public class Banca {
    private List<ContBancar> accounts;
private final Gson gson = new Gson();
    public Banca() {
        this.accounts = new ArrayList<>();
    }
    public List<ContBancar> getAccounts() {
        return accounts;
    }

    public ContBancar autentificare(String clientID, String PIN) {
        Optional<ContBancar> cont = accounts.stream()
                .filter(a -> a.getClient().getClientID().equals(clientID) && a.getPIN().equals(PIN))
                .findFirst();
        return cont.orElse(null);
    }
    public void loadFromFile(String filePath)
    {
     String json = FileUtil.readFromFile(filePath);
     if (json != null && !json.isEmpty()) {
         Type accountListType = new TypeToken<ArrayList<ContBancar>>(){}.getType();
         accounts = gson.fromJson(json, accountListType);
     }
     if (this.accounts == null) {
         this.accounts = new ArrayList<>();
     }
    }
    public void saveToFile(String filePath)
    {
        String json = gson.toJson(accounts);
        FileUtil.writeToFile(filePath, json);
    }

    public void addAccount(ContBancar account) {
        if (account != null) {
            accounts.add(account);
            saveToFile("accounts.json");
        }
    }
    public ContBancar findAccountByClientID(String clientID) {
        return accounts.stream()
                .filter(a -> a.getClient().getClientID().equals(clientID))
                .findFirst()
                .orElse(null);
    }
    public boolean clientExists(String clientID) {
        return accounts.stream()
                .anyMatch(a -> a.getClient().getClientID().equals(clientID));
    }
    //metoda pt a genera un card unit pt fiecare utilizator
    public String generateCardNumber() {

        Random random  = new Random() {
            @Override
            public int nextBits(int i) {
                return 0;
            }
        };
        String cardNumber = "";
        String finalCardNumber = cardNumber;
        do {
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < 16; i++) {
                sb.append(random.nextInt(10));
            }
            cardNumber = sb.toString();
            //formare de tip XXXX XXXX XXXX XXXX
            cardNumber = String.format("%s %s %s %s %s", cardNumber.substring(0, 4), cardNumber.substring(4, 8), cardNumber.substring(8, 12), cardNumber.substring(12, 16));
        } while (accounts.stream().anyMatch(a -> a.getCardNumber().equals(finalCardNumber)));

        return cardNumber;
        }
    }

