package org.example.ebac.testes_unitarios.modulo2;

public class ClienteService {
    private final IClienteDAO clienteDAO;

    public ClienteService(IClienteDAO clienteDAO){
        this.clienteDAO = clienteDAO;
    }

    public String salvar(){
        clienteDAO.salvar();
        return "sucesso";
    }
}
