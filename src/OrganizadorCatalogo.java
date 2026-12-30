public class OrganizadorCatalogo {

    /**
     * TODO 1: Organizar el conjunto de datos de menor a mayor por codigo.
     * Implemente un algoritmo de ordenamiento de la Unidad 3
     * (por ejemplo, Insertion Sort, Selection Sort o Merge Sort)
     * apoyandose en compareTo(...).
     */
    public void ordenarPorCodigo(LoteProducto[] catalogo) {
        // TODO 1: Implemente aqui el ordenamiento ascendente del arreglo catalogo.
        if (catalogo == null || catalogo.length <= 1) {
            return;
        }

        for (int i = 1; i < catalogo.length; i++) {
            LoteProducto clave = catalogo[i];
            int j = i - 1;

            while (j >= 0 && catalogo[j].compareTo(clave) > 0) {
                catalogo[j + 1] = catalogo[j];
                j--;
            }

            catalogo[j + 1] = clave;
        }
    }

    /**
     * TODO 2: Aplicar busqueda binaria sobre el conjunto previamente ordenado.
     * Retorne el indice del lote cuyo codigo coincida con codigoBuscado,
     * o -1 si no existe en el arreglo.
     */
    public int buscarPorCodigoBinaria(LoteProducto[] catalogoOrdenado, int codigoBuscado) {
        // TODO 2: Implemente aqui la busqueda binaria con inicio, fin y medio.
        if (catalogoOrdenado == null || catalogoOrdenado.length == 0) {
            return -1;
        }

        int inicio = 0;
        int fin = catalogoOrdenado.length - 1;
        LoteProducto clave = new LoteProducto(codigoBuscado, "", 0);

        while (inicio <= fin) {
            int medio = inicio + (fin - inicio) / 2;
            int comparacion = catalogoOrdenado[medio].compareTo(clave);

            if (comparacion == 0) {
                return medio;
            } else if (comparacion < 0) {
                inicio = medio + 1;
            } else {
                fin = medio - 1;
            }
        }

        return -1;
    }
}
