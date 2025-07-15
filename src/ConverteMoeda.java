public class ConverteMoeda {
    private double moedaOriginal;
    private double moedaConvertida;
    private ConversaoValor converte = new ConversaoValor();

    public String dolarParaReal(double valor) {
        this.moedaOriginal = valor;
        return converte.realizaConversao("USD", "BRL", valor);
    }

    public String realParaDolar(double valor) {
        this.moedaOriginal = valor;
        return converte.realizaConversao("BRL", "USD", valor);
    }

    public String dolarParaPesoColombiano(double valor) {
        this.moedaOriginal = valor;
        return converte.realizaConversao("USD", "COP", valor);
    }

    public String pesoColombianoParaDolar(double valor) {
        this.moedaOriginal = valor;
        return converte.realizaConversao("COP", "USD", valor);
    }

    public String dolarParaPesoArgentino(double valor) {
        this.moedaOriginal = valor;
        return converte.realizaConversao("USD", "ARS", valor);
    }

    public String pesoArgentinoParaDolar(double valor) {
        this.moedaOriginal = valor;
        return converte.realizaConversao("ARS", "USD", valor);
    }

}
