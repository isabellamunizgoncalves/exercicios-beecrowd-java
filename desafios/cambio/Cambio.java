public class Cambio {

    public static final double IOF = 0.06;

    public static double conversao(double dolar, double quantidadeEmReais){
        return dolar * quantidadeEmReais * (1 + IOF);
    }

}
