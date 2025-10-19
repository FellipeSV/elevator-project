package service;

import model.Elevador;

public class elevadorService {


    public void moverElevador(Elevador elevador, int destino) {
        if (elevador == null) {
            throw new NullPointerException("Elevador não pode ser null");
        }
        
        if (destino < 0 || destino > elevador.getTotalAndares()) {
            throw new IllegalArgumentException(
                "Destino inválido. Deve estar entre 0 e " + elevador.getTotalAndares()
            );
        }
        
        
        if (elevador.isEmManutencao()) {
            return;
        }
        
        
        while (elevador.getAndarAtual() < destino) {
            elevador.subir();
        }
        
        while (elevador.getAndarAtual() > destino) {
            elevador.descer();
        }
    }

   
    public void embarcarPessoas(Elevador elevador, int quantidade) {
        if (elevador == null) {
            throw new NullPointerException("Elevador não pode ser null");
        }
        
        if (quantidade < 0) {
            throw new IllegalArgumentException("Quantidade não pode ser negativa");
        }
        
        
        if (elevador.isEmManutencao()) {
            return;
        }
        
       
        int espacoDisponivel = elevador.getCapacidade() - elevador.getPessoasPresentes();
        int pessoasAEmbarcar = Math.min(quantidade, espacoDisponivel);
        
        
        for (int i = 0; i < pessoasAEmbarcar; i++) {
            elevador.entrar();
        }
    }

    public void desembarcarPessoas(Elevador elevador, int quantidade) {
        if (elevador == null) {
            throw new NullPointerException("Elevador não pode ser null");
        }
        
        if (quantidade < 0) {
            throw new IllegalArgumentException("Quantidade não pode ser negativa");
        }
        
        
        if (elevador.isEmManutencao()) {
            return;
        }
        
        
        int pessoasADesembarcar = Math.min(quantidade, elevador.getPessoasPresentes());
        
        
        for (int i = 0; i < pessoasADesembarcar; i++) {
            elevador.sair();
        }
    }

    
    public String gerarStatus(Elevador elevador) {
        if (elevador == null) {
            throw new NullPointerException("Elevador não pode ser null");
        }
        
        String status = elevador.isEmManutencao() ? "Em manutenção" : "Operacional";
        
        return String.format(
            "Andar: %d | Pessoas: %d | Capacidade: %d | Status: %s",
            elevador.getAndarAtual(),
            elevador.getPessoasPresentes(),
            elevador.getCapacidade(),
            status
        );
    }
}
