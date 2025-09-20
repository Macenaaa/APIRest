package com.weg.primaeiraapi.model;

public class Usuario {

    private int id;
    private String nome;
    private String emai;

    public Usuario(int id, String nome, String emai) {
        this.id = id;
        this.nome = nome;
        this.emai = emai;
    }

    public Usuario(String nome, String emai) {
        this.nome = nome;
        this.emai = emai;
    }


    public  Usuario(){

    }
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEmai() {
        return emai;
    }

    public void setEmai(String emai) {
        this.emai = emai;
    }
}
