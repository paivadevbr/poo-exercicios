package classes;

/**
 * Lista 02 (Classes) - Questão 2.
 * Uma data do calendário. Data inválida vira 01/01/0001.
 */
public class Data {

    private static final String[] MESES = {
        "janeiro", "fevereiro", "março", "abril", "maio", "junho",
        "julho", "agosto", "setembro", "outubro", "novembro", "dezembro"
    };

    private int dia;
    private int mes;
    private int ano;

    public Data(int dia, int mes, int ano) {
        if (valida(dia, mes, ano)) {
            this.dia = dia;
            this.mes = mes;
            this.ano = ano;
        } else {
            this.dia = 1;
            this.mes = 1;
            this.ano = 1;
        }
    }

    private static boolean bissexto(int ano) {
        return (ano % 4 == 0 && ano % 100 != 0) || ano % 400 == 0;
    }

    private static int diasNoMes(int mes, int ano) {
        switch (mes) {
            case 2:
                return bissexto(ano) ? 29 : 28;
            case 4:
            case 6:
            case 9:
            case 11:
                return 30;
            default:
                return 31;
        }
    }

    private static boolean valida(int dia, int mes, int ano) {
        return ano >= 1 && mes >= 1 && mes <= 12 && dia >= 1 && dia <= diasNoMes(mes, ano);
    }

    /** Retorna 0 se iguais, 1 se esta data é maior, -1 se a do parâmetro é maior. */
    public int compara(Data outra) {
        if (ano != outra.ano) {
            return ano > outra.ano ? 1 : -1;
        }
        if (mes != outra.mes) {
            return mes > outra.mes ? 1 : -1;
        }
        if (dia != outra.dia) {
            return dia > outra.dia ? 1 : -1;
        }
        return 0;
    }

    public int getDia() {
        return dia;
    }

    public int getMes() {
        return mes;
    }

    public String getMesExtenso() {
        return MESES[mes - 1];
    }

    public int getAno() {
        return ano;
    }

    public boolean isBissexto() {
        return bissexto(ano);
    }

    /** Cria um novo objeto Data com os mesmos valores. */
    @Override
    public Data clone() {
        return new Data(dia, mes, ano);
    }

    @Override
    public String toString() {
        return String.format("%02d/%02d/%04d", dia, mes, ano);
    }
}
