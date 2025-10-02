package desafioestructurada;

public class CodeChadsAcademy {
    public static double calcularPromedio(int[] notas){
        int suma = 0;
        for (int nota : notas) {
            suma += nota;
        }
        return (double) suma / notas.length;
    }

public static int calcularRango(int[] notas){
    int min = notas[0];
    int max = notas[0];
    int i = 1;

    do {
        if (notas[i] < min) {
            min = notas[i];
        }
        if (notas[i] > max) {
            max = notas[i];
        }
        i++;
    } while (i < notas.length);

    return max - min; 
}

public static void main(String[] args) {
    int[] notas = {85, 55, 90, 0, 0};
    
    System.out.println("CodeChads Academy: Evaluación De Estudiantes");
    
    notas[3] = (notas[1] < 60) ? 100 : notas[1];
    notas[4] = (notas[0] + notas[2] > 150) ? 95 : 70;
    
    int total = 0;
    for (int nota : notas){
        total += nota;
    }
    
    System.out.print("\nNotas Finales: [");
    int j = 0;
        while (j < notas.length) {
            System.out.print(notas[j]);
            if (j < notas.length - 1) {
                System.out.print(", ");
            }
            j++;
        }
        System.out.println("]");
        System.out.println("Puntaje total: " + total);

    int aprobadas = 0;
        for (int nota : notas) {
            if (nota >= 60) {
                aprobadas++;
            }
        }

    System.out.println("\n--- 1. Verificar si aprobó todas: ---");
    if (aprobadas == notas.length) {
        System.out.println("Resultado: Aprobaste todas. ¡Backend Sensei!");
    } else if (aprobadas == 0) {
        System.out.println("Resultado: No aprobaste ninguna. ¡Sos un clon de frontend!");
    } else {
        System.out.println("Resultado: Algunas aprobadas. Sos un refactor en progreso.");
    }
    
    int maxVariacion = 0;
    int saltoMision = 0;
    
    for (int i = 0; i < notas.length - 1; i++){
        int diferencia = notas[i + 1] - notas[i];

        int variacion = (diferencia < 0) ? (diferencia * -1) : diferencia;
        
        if (variacion > maxVariacion) {
                maxVariacion = variacion;
                saltoMision = i + 1;
            }
}

System.out.println("\n--- 2. Prueba más inconsistente: ---");
System.out.println("Mayor salto fue de " + maxVariacion + " puntos entre la prueba " + saltoMision + " y la prueba " + (saltoMision + 1) + ".");

boolean esProgresivo = true;
int k = 0;
while (k < notas.length - 1) {
    if (notas[k + 1] <= notas[k]) {
        esProgresivo = false;
        break;
    }
    k++;
}

if (esProgresivo) {
    System.out.println("\n--- 3. Bonus por progreso: ---");
    System.out.println("¡Nivel PROGRESIVO! Sos un Stone Chad en crecimiento 📈");
}

int[] notasOrdenadas = new int[notas.length];

for (int i = 0; i < notas.length; i++) {
    notasOrdenadas[i] = notas[i];
}

int len = notasOrdenadas.length;

for (int i = 0; i < len - 1; i++) {
    for (int m = 0; m < len - i - 1; m++) {
        if (notasOrdenadas[m] < notasOrdenadas[m + 1]) {
            int temp = notasOrdenadas[m];
            notasOrdenadas[m] = notasOrdenadas[m + 1];
            notasOrdenadas[m + 1] = temp;
        }
    }
}

System.out.println("\n--- 4. Mostrar notas ordenadas (sin usar sort): ---");
System.out.print("Ranking de notas: [");
int l = 0;
while (l < len) {
    System.out.print(notasOrdenadas[l]);
    if (l < len - 1) {
        System.out.print(", ");
    }
    l++;
}
System.out.println("]");

String nivel = "";
if (total >= 450) {
    nivel = "Stone Chad definitivo 💪";
} else if (total >= 350) {
    nivel = "Chad";
} else if (total >= 250) {
            nivel = "Soft Chad";
        } else {
            nivel = "Normie total 😢";
        }
        
        System.out.println("\n--- 5. Evaluación final por nivel: ---");
        System.out.println("Tu nivel es: " + nivel);
        
        int[][] alumnos = {
            {85, 55, 92, 100, 95}, 
            {90, 80, 70, 75, 85},
            {48, 95, 44, 100, 50},
            {70, 79, 70, 15, 70}
        };
        
        String[] nombres = {"Pablo", "Franco", "Lara", "Kayla"};
        
        double maxPromedio = -1;
        String mejorAlumno = "";
        
        int minRango = 200;
        String masRegular = "";
        
        int peorNotaTercera = 101;
        String peorTercera = "";
        
        System.out.println("\n--- 6. (Desafío final) Ranking entre varios alumnos: ---");
        
        for (int i = 0; i < alumnos.length; i++) {
            int[] notasAlumno = alumnos[i];
            
            double promedio = calcularPromedio(notasAlumno);
            if (promedio > maxPromedio) {
                maxPromedio = promedio;
                mejorAlumno = nombres[i];
            }
            
            int rango = calcularRango(notasAlumno);
            if (rango < minRango) {
                minRango = rango;
                masRegular = nombres[i];
            }
            
            if (notasAlumno[2] < peorNotaTercera) {
                peorNotaTercera = notasAlumno[2];
                peorTercera = nombres[i];
            }
        }
        
        System.out.println("Estudiante con el promedio más alto: ¡" + mejorAlumno + "! (" + (int)(maxPromedio * 100) / 100.0 + ")");
        System.out.println("Estudiante más regular (menor variación): ¡" + masRegular + "! (Rango de " + minRango + " puntos)");
        System.out.println("Estudiante con el peor rendimiento en la prueba 3: ¡" + peorTercera + "! (" + peorNotaTercera + " puntos)");
    }
}