package org.example;

public class AltaTarefa implements Tarefa {
    private Leito leito;

    public AltaTarefa(Leito leito) {
        this.leito = leito;
    }

    public void executar() {
        this.leito.liberar();
    }

    public void cancelar() {
        this.leito.ocupar();
    }
}