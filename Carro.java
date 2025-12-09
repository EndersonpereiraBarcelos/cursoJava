public class Carro {

    public static void main(String[] args) {
       
        Carros meuCarro = new Carros(modelo: "Ferrari");
        meuCarro.acelerar();
    }

class Carros {

    String modelo;
   
        
    public Carros(String modelo) {

        this.modelo = modelo;
        

        }

        public void acelerar() {
            System.out.println("O carro " + modelo + " esta acelerando");
        }
    }

}
