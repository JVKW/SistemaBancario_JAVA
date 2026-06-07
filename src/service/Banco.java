package service;

import java.util.ArrayList;
import model.Conta;

public class Banco {
    private ArrayList<Conta> contas;

    public Banco() {
        contas = new ArrayList<>();
    }

    public void adicionarConta(Conta conta) {
        contas.add(conta);
    }

    public Conta buscarConta(int numero) {
        for(Conta conta : contas) {
            if(conta.getNumeroConta() == numero) {
                return conta;
            }
        }

        return null;
    }

}
