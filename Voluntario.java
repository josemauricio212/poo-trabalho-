/**
 * Subclasse Voluntario.
 * Demonstra HERANCA (extends) e SOBRESCRITA (@Override).
 */
public class Voluntario extends MembroONG {
    // Atributo especifico
    private String setor;

    public String getSetor() {
        return setor;
    }

    public void setSetor(String setor) {
        this.setor = setor;
    }

    @Override
    public void exibirResumo() {
        System.out.println("Voluntario: " + getNome()
                + " | Setor: " + setor
                + " | Dias de atuacao: " + getDiasAtuacao());
    }
}
