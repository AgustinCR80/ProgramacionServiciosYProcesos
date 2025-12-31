public class Estudiante implements Runnable{

    // Variables
    CentroCopias cc;    // Variable objeto de tipo CentroCopias
    private int id;     // Identifica al estudiante

    // Constructores
    public Estudiante(CentroCopias cc, int id){
        this.cc = cc;
        this.id = id;
    }

    // Métodos
    @Override
    public void run() {
        while (!Thread.currentThread().isInterrupted()){  // Mientras el hilo no sea interrumpido

            // Los estudiantes se ponen a estudiar
            estudiar(id);

            // Solicitar una máquina
            int maquinaCogida = cc.solicitarMaquina(id); // Variable que ejecuta y almacena el resultado del método

            // Si al interrumpirse el hilo está en wait() nos devuelve -2 y se sale del While() con un break
            if (maquinaCogida == -2){
                break;
            }

            // Copiar
            copiar(id, maquinaCogida);

            // Sumar copia
            cc.sumarCopia(id);

            // Liberar máquina
            cc.liberarMaquina(id, maquinaCogida);
        }
    }

    // Estudiar
    private void estudiar(int id){

        System.out.println("Estudiante " + id + " está estudiando");

        try {
            Thread.sleep((int) (Math.random() * 2000)); // Después de acabar de estudiar generamos una pausa aleatoria de 0 a 2 segundos

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            return;                             // Se sale del método, se vuelve al While() y se evalua su condición. ->
        }                                       // -> Como la condición ya no se cumple se sale del bucle
    }

    // Copiar
    public void copiar(int id, int maquinaCogida){

        System.out.println("Estudiante " + id + " usa máquina " + (maquinaCogida + 1));

        try {
            Thread.sleep((int) (Math.random() * 2000)); // Tiempo de copiado aleatorio de 0 a 2 segundos

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            return;                             // Se sale del método, se vuelve al While() y se evalua su condición. ->
        }                                       // -> Como la condición ya no se cumple se sale del bucle
    }
}//EndClass

/*
Cuando un hilo es interrumpido durante sleep() o wait(), se lanza una InterruptedException
y se borra el estado de interrupción. Por eso es necesario restaurarlo con Thread.currentThread().interrupt()
para que el bucle principal pueda detectar la interrupción y finalizar correctamente.
 */