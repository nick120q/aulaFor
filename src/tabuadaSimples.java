public class tabuadaSimples {
    static void main() {
        int tabuada = 7;
        for(int i = 1; i <= 10; i++){
            int resultado = tabuada * i;
            IO.println(tabuada+"x"+i+"="+resultado);
        }
    }
}