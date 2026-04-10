package br.com.fiapride.main;

import br.com.fiapride.model.Geladeira;
import br.com.fiapride.model.Frigobar; // 1. Adicionado o import do Frigobar

public class SistemaPrincipal {
    public static void main(String[] args) {

        Geladeira minhaGeladeira = new Geladeira("Preta", "Eletrolux", 500);
        Frigobar meuFrigobar = new Frigobar("Azul", "Midea", 108, true);

        System.out.println("\n--- Consulta de Dados ---");
        System.out.println("Modelo da Geladeira: " + minhaGeladeira.getModelo());
        System.out.println("Cor da Geladeira: " + minhaGeladeira.getCor());
        System.out.println("Capacidade da geladeira: " + minhaGeladeira.getCapacidade());

        // 2. Corrigido de printIn para println
        System.out.println("\n Frigobar modelo: " + meuFrigobar.getModelo() + " cor: " + meuFrigobar.getCor() + " capacidade: " + meuFrigobar.getCapacidade());

        // 3. Adicionado parênteses no isFreezer()
        if (meuFrigobar.isFreezer()) {
            // 4. Corrigido para println e adicionado o ; no final
            System.out.println("Esse frigobar possuí um freezer!");
        }
    }
}