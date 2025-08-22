package org.jhonicauan;

public class FaturaTeste {
    public static void main(String[] args) {
        Fatura fatura1 = new Fatura("100","UMA FATURA CARA",1000d,10);
        System.out.printf(
                "A fatura %s é %s com %d produtos no valor de %.2f por item e o valor total é %.2f%n",
                fatura1.getNumero(),
                fatura1.getDescricao(),
                fatura1.getQuantidade(),
                fatura1.getPrecoPorItem(),
                fatura1.getTotalFatura()
        );
        Fatura fatura2 = new Fatura("101","UMA FATURA CARA2",10010d,102);
        System.out.printf(
                "A fatura %s é %s com %d produtos no valor de %.2f por item e o valor total é %.2f%n",
                fatura2.getNumero(),
                fatura2.getDescricao(),
                fatura2.getQuantidade(),
                fatura2.getPrecoPorItem(),
                fatura2.getTotalFatura()
        );

    }
}
