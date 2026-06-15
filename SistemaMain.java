/**
 * Classe principal de teste do sistema da ONG.
 * Prova que Encapsulamento, Heranca e Composicao funcionam em harmonia.
 */
public class SistemaMain {
    public static void main(String[] args) {
        // 1. Instanciar um Voluntario via Setters
        Voluntario voluntario = new Voluntario();
        voluntario.setNome("Jose Mauricio");
        voluntario.setCpf("123.456.789-00");
        voluntario.setDiasAtuacao(120);
        voluntario.setSetor("Aulas");

        // 1b. Instanciar um Doador via Setters
        Doador doador = new Doador();
        doador.setNome("Maria Helena");
        doador.setCpf("987.654.321-00");
        doador.setDiasAtuacao(45);
        doador.setValorDoadoMensal(150.00);

        // Teste da regra de negocio: valor negativo deve ser rejeitado
        doador.setDiasAtuacao(-10);

        // 2. Instanciar um ProjetoSocial
        ProjetoSocial projeto = new ProjetoSocial();
        projeto.setNomeDoProjeto("Reforco Escolar Comunitario");
        projeto.setMetaImpacto(80);

        // 3. Atribuir o voluntario como lider do projeto (composicao)
        projeto.setLider(voluntario);

        // 4. Chamar os metodos para provar o funcionamento
        System.out.println("--- Resumo dos membros ---");
        voluntario.exibirResumo();
        doador.exibirResumo();

        System.out.println();
        projeto.iniciarProjeto();
    }
}
