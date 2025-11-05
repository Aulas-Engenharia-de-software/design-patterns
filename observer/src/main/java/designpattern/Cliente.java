package designpattern;

public class Cliente {
    public static void main(String[] args) {
        
        ServicoUsuario servico = new ServicoUsuario();

        
        servico.registrarObserver(new ServicoEmail());
        servico.registrarObserver(new ServicoLog());
        servico.registrarObserver(new ServicoMetricas());
        

        
        servico.cadastrarUsuario("aluno@faculdade.com", "senha123");
    }
}