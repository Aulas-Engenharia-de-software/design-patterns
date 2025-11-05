package designpattern;


public interface UsuarioCadastradoObserver {
    void update(String email); 
}

class ServicoEmail implements UsuarioCadastradoObserver {
    @Override
    public void update(String email) {
        try {
            System.out.println("EMAIL: Enviando e-mail de boas-vindas para " + email);
        } catch (Exception e) {
            System.out.println("Falha ao enviar e-mail.");
        }
    }
}

class ServicoLog implements UsuarioCadastradoObserver {
    @Override
    public void update(String email) {
        try {
            System.out.println("LOG: Registrando auditoria. Ação: CADASTRO, Usuário: " + email);
        } catch (Exception e) {
            System.out.println("Falha ao registrar log.");
        }
    }
}

class ServicoMetricas implements UsuarioCadastradoObserver {
    @Override
    public void update(String email) {
        try {
            System.out.println("METRICAS: Incrementando contador de novos usuários.");
        } catch (Exception e) {
            System.out.println("Falha ao atualizar métricas.");
        }
    }
}