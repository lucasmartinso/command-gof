package org.example;

public class Leito {
    private int numero;
    private String setor;
    private String situacao;

    public Leito(int numero, String setor) {
        this.numero = numero;
        this.setor = setor;
    }

    public String getSituacao() {
        return situacao;
    }

    public void ocupar() {
        this.situacao = "Leito ocupado";
    }

    public void liberar() {
        this.situacao = "Leito livre";
    }
}