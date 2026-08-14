public class Singleton {

    static class GestorImpresion {

        private static GestorImpresion instancia;

        private String[] cola = new String[10];
        private int cantidadDocumentos = 0;

        private GestorImpresion() {
        }

        public static GestorImpresion obtenerInstancia() {
            if (instancia == null) {
                instancia = new GestorImpresion();
            }

            return instancia;
        }

        public void agregarDocumento(String documento) {
            if (cantidadDocumentos < cola.length) {
                cola[cantidadDocumentos] = documento;
                cantidadDocumentos++;

                System.out.println("Documento agregado: " + documento);
            } else {
                System.out.println("La cola de impresión está llena.");
            }
        }

        public void imprimirDocumento() {

            if (cantidadDocumentos == 0) {
                System.out.println("No hay documentos para imprimir.");
                return;
            }

            System.out.println("Imprimiendo: " + cola[0]);

            for (int i = 0; i < cantidadDocumentos - 1; i++) {
                cola[i] = cola[i + 1];
            }

            cantidadDocumentos--;
        }
    }

    public static void main(String[] args) {

        GestorImpresion computadoraA = GestorImpresion.obtenerInstancia();

        computadoraA.agregarDocumento("Tarea de Java.pdf");
        computadoraA.agregarDocumento("Informe de Ingeniería.pdf");

        GestorImpresion computadoraB = GestorImpresion.obtenerInstancia();

        computadoraB.agregarDocumento("Proyecto de Base de Datos.pdf");

        computadoraA.imprimirDocumento();
        computadoraB.imprimirDocumento();
        computadoraA.imprimirDocumento();

        System.out.println(
            "¿Es la misma instancia? " + (computadoraA == computadoraB)
        );
    }
}