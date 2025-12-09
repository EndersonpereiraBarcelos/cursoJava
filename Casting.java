public class Casting {

    public static void main(String[] args) {

        //Inverte os valores de uma variavel
        double  resultado = 0.0;
        int resultadoInt = (int) resultado;
        
        int meuInt = 10;
        double meuDouble = meuInt; // Implicit casting from int to double

        String meuString = "10";
        int meuInt2 = Integer.parseInt(meuString); // Explicit casting from String to int
    }
}