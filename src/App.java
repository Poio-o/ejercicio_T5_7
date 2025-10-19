public class App {
    public static void main(String[] args) throws Exception {
        try {
            String clave = "8080";
            int i = 0;
            while (i != 4) {
                String intento = System.console().readLine("Introduzca la clave de la caja fuerte: ");
                if (intento.equals(clave)) {
                    System.out.println("La caja se ha abierto satisfactoriamente");
                    return;
                } else {
                    System.out.println("Clave incorrecta");
                    i += 1;
                }
            }
        } catch (Exception e) {
        }
    }
}
