package com.davi;

public class ViaCepResponse {
    public String cep;
    public String logradouro;
    public String bairro;
    public String localidade;
    public String uf;

    // ViaCEP pode retornar erro=true
    public Boolean erro;
}