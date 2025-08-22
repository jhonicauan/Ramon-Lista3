package org.jhonicauan;

public class EmpregadoTeste {
    public static void main(String[] args) {
        Empregado empregado1 = new Empregado("Jhoni Cauan","Freitas Elias",820d);
        System.out.printf("%s %s tem um salario mensal de %.2f e um salario anual de %.2f \n",empregado1.getNome(),empregado1.getSobrenome(),empregado1.getSalarioMensal(),empregado1.getSalarioAnual());
        Empregado empregado2 = new Empregado("João Luis","Machado Ricken",2200d);
        System.out.printf("%s %s tem um salario mensal de %.2f e um salario anual de %.2f \n",empregado2.getNome(),empregado2.getSobrenome(),empregado2.getSalarioMensal(),empregado2.getSalarioAnual());
        empregado1.aumento(0.1f);
        empregado2.aumento(0.1f);
        System.out.printf("%s %s tem um salario mensal de %.2f e um salario anual de %.2f \n",empregado1.getNome(),empregado1.getSobrenome(),empregado1.getSalarioMensal(),empregado1.getSalarioAnual());
        System.out.printf("%s %s tem um salario mensal de %.2f e um salario anual de %.2f \n",empregado2.getNome(),empregado2.getSobrenome(),empregado2.getSalarioMensal(),empregado2.getSalarioAnual());
    }
}
