public class RegraFiscal {
    private final String pais;
    private final double taxaImposto;

    public RegraFiscal(String pais, double taxaImposto) {
        this.pais = pais;
        this.taxaImposto = taxaImposto;
    }

    public double getTaxaImposto() { return taxaImposto; }
}