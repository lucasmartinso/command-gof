package org.example;

public class InternacaoTarefa implements Tarefa {
    private Leito leito;

    public InternacaoTarefa(Leito leito) {
        this.leito = leito;
    }

    public void executar() {
        this.leito.ocupar();
    }

    public void cancelar() {
        this.leito.liberar();
    }
}