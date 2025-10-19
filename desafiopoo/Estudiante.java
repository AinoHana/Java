package desafiopoo;

public class Estudiante {
    private String nombre;
    private int[] notas;
    private int total;

    public Estudiante(String nombre, int[] notasIniciales){
        this.nombre = nombre;
        this.notas = notasIniciales;
        this.total = 0;
        procesarNotas();
    }

    public void procesarNotas(){
        this.notas[3] = (this.notas[1] < 60) ? 100 : this.notas[1];
        this.notas[4] = (this.notas[0] + this.notas[2] > 150) ? 95 : 70;

        int suma =0;
        for (int nota : this.notas){
            suma += nota;
        }
        this.total = suma;
    }
    
    public String evaluarAprobacion(){
        int aprobadas = 0;
        for (int nota : this.notas){
            if (nota >= 60){
                aprobadas++;
            }
        }
        
        if (aprobadas == this.notas.length) {
            return "Aprobaste todas. ¡Backend Sensei!";
        } else if (aprobadas == 0){
            return "No aprobaste ninguna. ¡Sos un clon de frontend!";
        } else {
            return "Algunas aprobadas. Sos un refactor en progreso.";
        }
    }
    
    public int evaluarInconsistencia(){
        int maxVariacion = 0;
        int saltoMision = 0;
        
        for (int i = 0; i < this.notas.length - 1; i++){
            int diferencia = this.notas[i + 1] - this.notas[i];
            
            int variacion = (diferencia < 0) ? (diferencia * - 1) : diferencia;
            
            if (variacion > maxVariacion) {
                maxVariacion = variacion;
                saltoMision = i + 1;
            }
        }
        return maxVariacion;
    }
    
    public boolean esProgresivo(){
        int k = 0;
        while (k < this.notas.length - 1) {
            if (this.notas[k + 1] <= this.notas[k]) {
                return false;
            }
            k++;
        }
        return true;
    }

    public int[] getNotasOrdenadas() {
        int[] notasOrdenadas = new int[this.notas.length];
        for (int i = 0; i < this.notas.length; i++) {
            notasOrdenadas[i] = this.notas[i];
        }

        int len = notasOrdenadas.length;

        for (int i = 0; i < len - 1; i++){
            for (int m = 0; m < len - i - 1; m++){
                if (notasOrdenadas[m] < notasOrdenadas[m + 1]) {
                    int temp = notasOrdenadas[m];
                    notasOrdenadas[m] = notasOrdenadas[m + 1];
                    notasOrdenadas[m + 1] = temp;
                }
            }
        }
        return notasOrdenadas;
    }

    public String getNivel(){
        if (this.total >= 450) {
            return "Stone Chad definitivo 💪";
        } else if (this.total >= 350) {
            return "Chad";            
        } else if (this.total >= 250){
            return "Soft Chad";     
        } else {
            return "Normie total 😢";
        }
    }

    public String getNombre(){
        return nombre;
    }
    
    public int[] getNotas(){
        return notas;
    }

    public int getTotal(){
        return total;
    }

    public double getPromedio(){
        int suma = 0;
        for (int nota : this.notas){
            suma += nota;
        }
        return (double) suma / this.notas.length;
    }

    public int getRango(){
        int min = this.notas[0];
        int max = this.notas[0];
        int i = 1;

        do {
            if (this.notas[i] < min){
                min = this.notas[i];
            }
            if (this.notas[i] > max) {
                max = this.notas[i];                
            }
            i++;
        }while (i < this.notas.length);
        return max - min;
    }
}