/**
 * Superclasse base do sistema da ONG.
 * Demonstra ENCAPSULAMENTO: atributos privados acessados via getters/setters.
 */
public class MembroONG {
    // Atributos privados (encapsulamento)
    private String nome;
    private String cpf;
    private int diasAtuacao;

    // --- Getters e Setters ---

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public int getDiasAtuacao() {
        return diasAtuacao;
    }

    /**
     * Regra de negócio: dias de atuação não podem ser negativos.
     * Valores inválidos são rejeitados e o atributo não é alterado.
     */
    public void setDiasAtuacao(int dias) {
        if (dias < 0) {
            System.out.println("[ERRO] Dias de atuacao nao pode ser negativo. Valor ignorado: " + dias);
            return;
        }
        this.diasAtuacao = dias;
    }

    // --- Comportamento ---

    public void exibirResumo() {
        System.out.println("Membro: " + nome + " | Dias de atuacao: " + diasAtuacao);
    }
}
