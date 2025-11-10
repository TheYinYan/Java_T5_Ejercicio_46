public class App {
    public static void main(String[] args) throws Exception {
        boolean correcto = false;
        int ancho = 0;
        int altura = 0;
        do {
            ancho = Integer.parseInt(
                    System.console().readLine("Por favor, introduzca la anchura del rectángulo (como mínimo 2): "));
            altura = Integer.parseInt(System.console().readLine("Ahora introduzca la altura (como mínimo 2): "));

            if (ancho < 2 || altura < 2) {
                System.out.println(
                        "Lo siento, los datos introducidos no son correctos, el valor mínimo para la anchura y la altura es 2.");
            } else {
                correcto = true;
            }
        } while (!correcto);

        for (int i = 1; i <= altura; i++) {
            System.out.print("*");
            for (int j = 2; j < ancho; j++) {
                System.out.print((i==1 || i == altura )?" *":"  ");
            }
            System.out.println(" *");
        }
    }
}
