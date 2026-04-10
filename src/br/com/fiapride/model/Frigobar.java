package br.com.fiapride.model;

public class Frigobar extends Geladeira{
    private boolean isFreezer;


    public Frigobar(String cor, String modelo, int capacidade, boolean isFreezer){
        super(cor, modelo, capacidade);
        this.isFreezer = isFreezer;
    }
    public boolean isFreezer(){
        return this.isFreezer;
    }
}

