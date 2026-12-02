public class TablaHashSimple {
    private EntradaHash[] tabla;
    private int capacidad;

    public TablaHashSimple(int capacidad) {
        this.capacidad = capacidad;
        this.tabla = new EntradaHash[capacidad];
    }
/**
     * Inserta el par clave-valor unicamente si la cubeta calculada esta libre,
     * evitando sobrescribir registros existentes en caso de colision.
     */
    public int calcularIndice(String clave) {
        int suma = 0;
        if (clave != null) {
            for (int i = 0; i < clave.length(); i++) {
                suma += clave.charAt(i);
            }
        }
        return Math.abs(suma) % this.capacidad;
    }

    public void insertar(String clave, String valor) {
        int indice = calcularIndice(clave);
        if (this.tabla[indice] == null) {
            this.tabla[indice] = new EntradaHash(clave, valor);
        }
    }

    public void insertarConjunto(String[] claves, String[] valores) {
        if (claves == null || valores == null || claves.length != valores.length) {
            return;
        }
        for (int i = 0; i < claves.length; i++) {
            insertar(claves[i], valores[i]);
        }
    }


    public void mostrarTabla() {
        for (int i = 0; i < capacidad; i++) {
            if (tabla[i] != null) {
                System.out.println("Cubeta [" + i + "]: " + tabla[i].clave + " -> " + tabla[i].valor);
            } else {
                System.out.println("Cubeta [" + i + "]: vacia");
            }
        }
    }
    
}
