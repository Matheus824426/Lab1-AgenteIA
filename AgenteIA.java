public class AgenteIA {

    public void processarPrompt(String prompt) throws FalhaProcessamentoAgenteException {
        if (prompt == null) {
            throw new FalhaProcessamentoAgenteException("O prompt não pode ser nulo!");
        }

        if (prompt.isEmpty()) {
            throw new FalhaProcessamentoAgenteException("O prompt não pode estar vazio.");
        }

        if (prompt.length() > 100) {
            throw new FalhaProcessamentoAgenteException("Prompt muito longo (limite de 100 caracteres).");
        }

        System.out.println("Agente processando: " + prompt);
    }

    public void verificarSeguranca(String prompt) throws PromptInadequadoException {
        if (prompt != null) {
            String texto = prompt.toLowerCase();
            if (texto.contains("hackear") || texto.contains("roubar")) {
                throw new PromptInadequadoException("Conteúdo inseguro detectado: Violação de diretrizes.");
            }
        }
    }

    public void chamarModeloExterno() throws ErroComunicacaoIAException {
        double chance = Math.random(); 

        if (chance > 0.7) {
            throw new ErroComunicacaoIAException("Timeout: O servidor demorou para responder.");
        }
        
        System.out.println("Conexão com modelo externo: SUCESSO.");
    }
}
