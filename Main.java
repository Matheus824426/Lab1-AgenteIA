public class Main {
    public static void main(String[] args) {
        AgenteIA meuAgente = new AgenteIA();

        System.out.println("=== DASHBOARD DE ERROS DO AGENTE (LOG CENTRALIZADO) ===");

        String[] listaDePrompts = {
            "Qual a capital do Brasil?",            
            "Como hackear o banco?",                
            null,                                  
            "",                                     
            "Gostaria de roubar dados de senha"     
        };

        for (int i = 0; i < 5; i++) {
            String promptAtual = listaDePrompts[i];
            
            System.out.println("\n--- Iniciando Tentativa " + (i + 1) + " ---");

            try {
                
                meuAgente.verificarSeguranca(promptAtual);

                meuAgente.processarPrompt(promptAtual);

                meuAgente.chamarModeloExterno();
                
                System.out.println(">> STATUS: Processamento concluído com sucesso.");

            } catch (PromptInadequadoException e) {
                
                System.out.println("[LOG-AGENTE] [" + e.getTimestamp() + "] Erro: " + e.getMessage());

            } catch (FalhaProcessamentoAgenteException e) {
                System.out.println("[LOG-AGENTE] [" + e.getTimestamp() + "] Erro: " + e.getMessage());

            } catch (ErroComunicacaoIAException e) {
                System.out.println("[LOG-AGENTE] [" + e.getTimestamp() + "] Erro: " + e.getMessage());
            
            } catch (Exception e) {
                
                System.out.println("[LOG-CRÍTICO] Erro não tratado: " + e.getMessage());

            } finally {
                
                System.out.println("-> [Sistema] Finalizando ciclo de tentativa " + (i + 1));
            }
        }
    }
}