package designpattern;

import java.util.ArrayList;
import java.util.List;


public class ServicoUsuario {

    
    private List<UsuarioCadastradoObserver> observers = new ArrayList<>();

    
    public void registrarObserver(UsuarioCadastradoObserver observer) {
        observers.add(observer);
    }

    public void removerObserver(UsuarioCadastradoObserver observer) {
        observers.remove(observer);
    }

    public void cadastrarUsuario(String email, String senha) {
        System.out.println("Salvando usuário " + email + " no banco de dados...");
        
        
        
        System.out.println("Usuário " + email + " cadastrado com sucesso.");
        
        
        System.out.println("Notificando observadores...");
        for (UsuarioCadastradoObserver observer : observers) {
            observer.update(email); 
        }
    }
}