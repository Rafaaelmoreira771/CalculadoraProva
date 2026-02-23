package com.example.calculadoraimc;

public class Pessoa {
    private String nome;
    private double altura;
    private double peso;
    private double imc;
    private String classificacao;

    public Pessoa(String nome, double altura, double peso) {
        this.nome = nome;
        this.altura = altura;
        this.peso = peso;
        this.imc = peso / (altura * altura);
        this.classificacao = definirClassificacao();
    }

    private String definirClassificacao() {
        if (imc < 18.5) return "Abaixo do Peso";
        if (imc < 24.9) return "Peso Normal";
        if (imc < 29.9) return "Sobrepeso";
        if (imc < 34.9) return "Obesidade Grau 1";
        if (imc < 39.9) return "Obesidade Grau 2";
        return "Obesidade Grau 3";
    }

    // Getters para a TableView
    public String getNome() { return nome; }
    public String getImc() { return String.format("%.2f", imc); }
    public String getClassificacao() { return classificacao; }
    public double getAltura() { return altura; }
    public double getPeso() { return peso; }
}