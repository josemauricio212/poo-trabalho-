/**
 * Classe ProjetoSocial.
 * Demonstra COMPOSICAO (relacao TEM-UM): um projeto TEM um voluntario lider.
 */
public class ProjetoSocial {
    private String nomeDoProjeto;
    private int metaImpacto; // numero de pessoas a serem atendidas

    // Composicao: o projeto TEM-UM lider (Voluntario)
    private Voluntario lider;

    public String getNomeDoProjeto() {
        return nomeDoProjeto;
    }

    public void setNomeDoProjeto(String nomeDoProjeto) {
        this.nomeDoProjeto = nomeDoProjeto;
    }

    public int getMetaImpacto() {
        return metaImpacto;
    }

    public void setMetaImpacto(int metaImpacto) {
        this.metaImpacto = metaImpacto;
    }

    public Voluntario getLider() {
        return lider;
    }

    public void setLider(Voluntario lider) {
        this.lider = lider;
    }

    public void iniciarProjeto() {
        if (lider == null) {
            System.out.println("[ERRO] Projeto '" + nomeDoProjeto + "' nao pode iniciar: nenhum lider atribuido.");
            return;
        }
        System.out.println("=== Projeto iniciado ===");
        System.out.println("Projeto: " + nomeDoProjeto + " | Meta de impacto: " + metaImpacto + " pessoas");
        System.out.println("Lider responsavel: " + lider.getNome() + " (Setor: " + lider.getSetor() + ")");
    }
}
