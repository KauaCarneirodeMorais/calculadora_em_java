import java.util.Scanner;

public class Calculadora {

    Scanner input = new Scanner(System.in);
    public static void main(String[] args) {
        Calculadora calc = new Calculadora();
        while(true){
            calc.escolherOperador();
        }

    }
    public void escolherOperador(){

        int escolha_operador;
        
        System.out.println("***** Calculadora *****");
        System.out.println("");
        System.out.println("[1] Soma: ");
        System.out.println("[2] Subtração: ");
        System.out.println("[3] Multipliçação: ");
        System.out.println("[4] Divisão: ");
        System.out.println("[5] Sair: ");
        System.out.print("Escolha o operador: ");
        escolha_operador = input.nextInt();

        if(escolha_operador == 1){
            this.soma();
        } else if(escolha_operador == 2){
            this.subtracao();
        }else if(escolha_operador == 3){
            this.multiplicacao();
        }else if(escolha_operador == 4){
            this.divisao();
        } else if(escolha_operador == 5){
            System.out.println("Saindo da Calculadora...");
            System.exit(0);
        }else{
            System.out.print("\033[H\033[2J");
            System.out.flush();
            System.err.println("Por favor, digite um numero correspondente ao operador");
        }

    }
    public void soma(){
        double valor;
        double numero1 = inserirNumero("Insira o primeiro valor: ");
        double numero2 = inserirNumero("Insira o segundo valor: ");

        valor = numero1 + numero2;
        System.out.print("\033[H\033[2J");
        System.out.flush();
        System.out.println("Resultado da soma: "+valor);
    }
    public void subtracao(){
        double valor;
        double numero1 = inserirNumero("Insira o primeiro valor: ");
        double numero2 = inserirNumero("Insira o segundo valor: ");

        valor = numero1 - numero2;
        System.out.print("\033[H\033[2J");
        System.out.flush();
        System.out.println("Resultado da Subtração: "+valor);
    }
    public void multiplicacao(){
        double valor;
        double numero1 = inserirNumero("Insira o primeiro valor: ");
        double numero2 = inserirNumero("Insira o segundo valor: ");

        valor = numero1 * numero2;
        System.out.print("\033[H\033[2J");
        System.out.flush();
        System.out.println("Resultado da Multiplicação: "+valor);
    }
    public void divisao(){
        double valor;
        double numero1 = inserirNumero("Insira o primeiro valor: ");
        double numero2 = inserirNumero("Insira o segundo valor: ");

        if(numero2 == 0){
            System.out.print("\033[H\033[2J");
            System.out.flush();
            System.out.println("Não é possivel dividir por ZERO!");  
        } else{
            valor = numero1 / numero2;
            System.out.print("\033[H\033[2J");
            System.out.flush();
            System.out.println("Resultado da Divisão: "+valor);
        }
    }
    public double inserirNumero(String mensagem){
        System.out.println(mensagem);
        return input.nextDouble();
    }
}
