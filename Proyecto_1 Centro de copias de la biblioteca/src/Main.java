public class Main {
    public static void main(String[] args) throws InterruptedException {  // Controlar InterruptedException

        // Variables
        int numMaquinas = 2;
        int numEstudiantes = 5;
        CentroCopias cc = new CentroCopias(numMaquinas, numEstudiantes);  // Variable objeto de tipo CentroCopias
        Thread [] hiloEstudiante = new Thread[numEstudiantes];  // Array de hilos Estudiante

        // Bucle para crear los Threads de Estudiante y almacenarlos en el Array
        for (int i = 0; i < numEstudiantes; i++){

            Estudiante estudiante = new Estudiante(cc, i + 1);
            hiloEstudiante[i] = new Thread (estudiante);  // Asignar cada hilo de tipo Estudiante en la posición del Array de tio Thread

            hiloEstudiante[i].start();
        }

        // Ejecutar durante 20 segundos
        Thread.sleep(20000);

        // Interrumpir los hilos recorriendo el Array de tipo Thread
        for (Thread t : hiloEstudiante){
            t.interrupt();
        }

        // Esperar a que terminen los hilos recorriendo el Array de tipo Thread
        for (Thread t : hiloEstudiante){
            t.join();
        }

        System.out.println("Se acaba el tiempo de ejecución");

        // ----- RESULTADO -----//
        int [] numeroCopias = cc.getEstudiantes();  // Obtener el Array de estudiantes con el número de copias de cada uno

        for(int i = 0; i < numeroCopias.length; i++){
            System.out.println("Estudiente " + (i+1) + " hizo copias " + numeroCopias[i] + " veces");
        }
    }
}//EndClass


