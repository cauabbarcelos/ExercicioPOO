import Entities.Operacao;

import java.util.Scanner;

public class Retangulo {
    public static void main (String[] args) {
        Scanner sc = new Scanner(System.in);
        Operacao operacao = new Operacao();

        System.out.println("Enter rectangle width and hight: ");

        operacao.largura = sc.nextDouble();
        operacao.altura = sc.nextDouble();

        System.out.println("AREA =  " + operacao.area());
        System.out.println("PERIMETRO =  " + operacao.perimeter());
        System.out.println("DIAGONAL =  " + operacao.diagonal());


        sc.close();
    }
}
