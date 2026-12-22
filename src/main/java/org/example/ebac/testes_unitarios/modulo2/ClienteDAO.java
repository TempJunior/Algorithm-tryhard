package org.example.ebac.testes_unitarios.modulo2;

public class ClienteDAO implements IClienteDAO{

    public String salvar(){
        throw new RuntimeException("Erro ao salvar cliente");
        //return "ClienteDAO salvo com sucesso!";
    }
}
