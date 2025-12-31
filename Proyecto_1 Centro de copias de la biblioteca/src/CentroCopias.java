public class CentroCopias {

    // Variables
    // Array con el número de máquinas
    private boolean [] maquinas; // true ocupada, false libre
    private int[] estudiantes;   // Array de enteros para almacenar la cantidad de copias de cada estudiante. Posición 0 -> estudiante 1

    // Constructor
    public CentroCopias (int numMaquinas, int numEstudiantes){
        this.maquinas = new boolean[numMaquinas];
        this. estudiantes = new int[numEstudiantes];
    }

    // Metodos
    // Solicitar máquina libre
    public synchronized int solicitarMaquina(int id){

        System.out.println("Estudiante " + id + " solicita máquina");

        // Almacenar qué máquina está libre o si están todas ocupadas
        int maquinaLibre = buscarMaquinaLibre(maquinas);

        // Máquinas ocupadas
        while (maquinaLibre == -1){  // -1 Están ocupadas todas las máquinas

            try {
                wait();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return -2;           // Al interrumpirse el hilo que está en wait(), salta la Exception y nos devuelve -2
            }

            // Volver a solicitar máquina después de la espera
            maquinaLibre = buscarMaquinaLibre(maquinas);
        }

        // Hay máquinas disponibles
        // Coger máquina libre
        maquinas[maquinaLibre] = true;

        return maquinaLibre; // (0, 1, 2, ...)  Máquina que ha sido cogida
    }

    // Suma 1 a la posición del Array
    public synchronized void sumarCopia(int id) {
        estudiantes[id - 1]++;
    }

    // Liberar la máquina utilizada
    public synchronized void liberarMaquina(int id, int maquinaLibre){

        // Dejar libre la máquina
        maquinas[maquinaLibre] = false;

        System.out.println("Estudiante " + id + " termina y libera máquina " + (maquinaLibre + 1));

        notifyAll();
    }

    // Ver si hay alguna máquina libre
    private int buscarMaquinaLibre(boolean[] maquinas){

        // Bucle para saber si las máquinas están ocupadas o hay alguna libre
        for (int i = 0; i < maquinas.length; i++){
            if (!maquinas[i]){                      // Si hay alguna máquina libre, maquinas[i] = false ->
                return i;                           // -> Indica que máquina está libre y se sale del bucle
            }
        }
        return -1;                                  // Máquinas ocupadas, todas las maquinas[i] = true
    }

    // Método getter para obtener el Array de estudiantes con el número de copias de cada uno
    public int [] getEstudiantes(){
        return estudiantes;
    }
}//EndClass
