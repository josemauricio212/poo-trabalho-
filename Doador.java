/**
 * Subclasse Doador.
 * Demonstra HERANCA (extends) e SOBRESCRITA (@Override).
 */
public class Doador extends MembroONG {
    // Atributo especifico
    private double valorDoadoMensal;

    public double getValorDoadoMensal() {
        return valorDoadoMensal;
    }

    public void setValorDoadoMensal(double valorDoadoMensal) {
        this.valorDoadoMensal = valorDoadoMensal;
    }

    @Override
    public void exibirResumo() {
        System.out.printf("Doador: %s | Status: Doador Ativo | Valor mensal: R$ %.2f%n",
                getNome(), valorDoadoMensal);
    }
}
