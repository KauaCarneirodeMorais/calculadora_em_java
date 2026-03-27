import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

        // valores primitivos
        byte b = 100;
        short s = 10000;
        // int i = 100000;
        float f =  10.5f;
        double d = 20.5;
        char c = 'A';
        String str = "Fernanda";
        boolean bool = true;

        // Vetor
        int [] colecaoDeinteiros = {1, 2, 3, 4, 5};
        // System.out.println(colecaoDeinteiros.length);

        int[] numeros = new int [4];// criou um array vazio
        // System.out.println(numeros.length);

        // Array list
        ArrayList<String> nomes = new ArrayList<>();
        nomes.add("Kaua"); // problema com acentuação
        nomes.add("Maria");
        nomes.add("Levy");
        nomes.add("Francisco");
        // System.out.println(nomes.get(0));

        // Condicionais
        if(str.isBlank()){
            // System.err.println("True");
        } else if (str == "Carla"){
            // System.err.println("Carla");
        }
        else {
            // System.err.println("False");
        }

        // Loops
        for(int i = 0; i < nomes.size(); i++){
            // System.out.println(nomes.get(i));
        }

        for(String nome : nomes){
            // System.out.println(nome);
        }

        int contador = 0;
        while(contador < 10){
            System.out.println("estou no while");
            contador++;
        }

        // Casting "Transformação de dados declarando uma variavel nova"
        double resultado = 0.0;
        int resultadoInt = (int) resultado;

        int meuInt = 10;
        double meuDouble = meuInt;

        String meuString = "10";
        int meuInt2 = Integer.parseInt(meuString);
        String MinhaStr = String.valueOf(meuInt2);
    }
} 