package org.jhonicauan;

import java.time.Year;
import java.util.List;

public class Data {
    private int dia;
    private int mes;
    private  int ano;

    public int getMes() {
        return mes;
    }

    public void setMes(int mes) {
        this.mes = mes;
    }

    public int getAno() {
        return ano;
    }

    public void setAno(int ano) {
        this.ano = ano;
    }

    public Data(int dia, int mes, int ano) {
        List<Integer> meses30 = List.of(4,6,9,11);
        if(ano <= 0){
            throw new RuntimeException("Ano não pode ser 0 ou negativo");
        }
        if(mes <= 0 || mes > 12 ){
            throw new RuntimeException("Mês não existe");
        }
        if(dia <= 0 || dia > 31 ){
            throw new RuntimeException("Dia não existe");
        }

        if(mes == 2){
            if(Year.isLeap(ano)){
                if(dia > 29){
                    throw new RuntimeException("Dia não existe");
                }
            }else{
                if(dia > 28){
                    throw new RuntimeException("Dia não existe");
                }
            }
        }else{
            if(meses30.stream().anyMatch(mes30 -> mes30==mes)){
                if(dia > 30){
                    throw new RuntimeException("Dia não existe");
                }
            }
        }
        this.dia = dia;
        this.mes = mes;
        this.ano = ano;
    }

    public int getDia() {
        return dia;
    }

    public void setDia(int dia) {
        this.dia = dia;
    }

    public void displayData(){
        System.out.println(dia+"/"+mes+"/"+ano);
    }
}
