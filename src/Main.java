public class Main {

    public static void main(String[] args) {

        System.out.println("Practicar mucho = aprobar :)");
    }

    // =====================================================
    // ====================== ARRAYS =======================
    // =====================================================


    // -----------------------------------------------------
    // 4. SUMAR TODOS LOS NÚMEROS
    // -----------------------------------------------------
    // IDEA DE EXAMEN:
    // - sumar todo el array
    // - acumulador
    // -----------------------------------------------------

    public static int getTotalSum(int[] array){

        int suma = 0;

        // recorremos todo el array con for clásico
        for(int i = 0; i < array.length; i++){

            // vamos sumando cada elemento
            suma = suma + array[i];
        }

        return suma;
    }



    // -----------------------------------------------------
    // 5. MULTIPLICAR TODOS LOS NÚMEROS
    // -----------------------------------------------------
    // IMPORTANTE:
    // multiplicación SIEMPRE empieza en 1
    // -----------------------------------------------------

    public static int getTotalMul(int[] array){

        int producto = 1;

        for(int i = 0; i < array.length; i++){

            producto = producto * array[i];
        }

        return producto;
    }



    // -----------------------------------------------------
    // 6. DEVOLVER SOLO PARES
    // -----------------------------------------------------
    // PASOS CLAVE EN EXAMEN:
    // 1. contar pares
    // 2. crear array exacto
    // 3. rellenar
    // -----------------------------------------------------

    public static int[] getEvenArray(int[] array){

        int count = 0;

        // 1. contar cuántos pares hay
        for(int i = 0; i < array.length; i++){

            if(array[i] % 2 == 0){
                count++;
            }
        }

        // 2. crear array del tamaño exacto
        int[] result = new int[count];

        int j = 0;

        // 3. rellenar array
        for(int i = 0; i < array.length; i++){

            if(array[i] % 2 == 0){

                result[j] = array[i];
                j++;
            }
        }

        return result;
    }



    // -----------------------------------------------------
    // 7. DEVOLVER SOLO IMPARES
    // -----------------------------------------------------

    public static int[] getOddArray(int[] array){

        int count = 0;

        // contar impares
        for(int i = 0; i < array.length; i++){

            if(array[i] % 2 != 0){
                count++;
            }
        }

        int[] result = new int[count];

        int j = 0;

        // rellenar
        for(int i = 0; i < array.length; i++){

            if(array[i] % 2 != 0){

                result[j] = array[i];
                j++;
            }
        }

        return result;
    }



    // -----------------------------------------------------
    // 8. INVERTIR ARRAY
    // -----------------------------------------------------
    // TRUCO CLAVE:
    // array.length - 1 - i
    // -----------------------------------------------------

    public static int[] getReverse(int[] array){

        int[] result = new int[array.length];

        for(int i = 0; i < array.length; i++){

            result[i] = array[array.length - 1 - i];
        }

        return result;
    }



    // -----------------------------------------------------
    // 9. NÚMERO MÁXIMO
    // -----------------------------------------------------
    // IMPORTANTE:
    // empezar en array[0]
    // -----------------------------------------------------

    public static int getMaxArray(int[] array){

        int max = array[0];

        for(int i = 1; i < array.length; i++){

            if(array[i] > max){
                max = array[i];
            }
        }

        return max;
    }



    // -----------------------------------------------------
    // 10. NÚMERO MÍNIMO
    // -----------------------------------------------------

    public static int getMinArray(int[] array){

        int min = array[0];

        for(int i = 1; i < array.length; i++){

            if(array[i] < min){
                min = array[i];
            }
        }

        return min;
    }



    // -----------------------------------------------------
    // 11. UNIR DOS ARRAYS
    // -----------------------------------------------------
    // IDEA:
    // crear uno nuevo del tamaño total
    // copiar primero uno y luego otro
    // -----------------------------------------------------

    public static int[] mergeArrays(int[] array1, int[] array2){

        int[] result = new int[array1.length + array2.length];

        int k = 0;

        // copiar array1
        for(int i = 0; i < array1.length; i++){

            result[k] = array1[i];
            k++;
        }

        // copiar array2
        for(int i = 0; i < array2.length; i++){

            result[k] = array2[i];
            k++;
        }

        return result;
    }



    // -----------------------------------------------------
    // 12. TODOS PARES
    // -----------------------------------------------------

    public static boolean isEvenArray(int[] array){

        for(int i = 0; i < array.length; i++){

            if(array[i] % 2 != 0){
                return false;
            }
        }

        return true;
    }



    // -----------------------------------------------------
    // 13. PRIMO
    // -----------------------------------------------------
    // regla:
    // si tiene divisor → no primo
    // -----------------------------------------------------

    public static boolean isPrime(int num){

        if(num <= 1){
            return false;
        }

        for(int i = 2; i < num; i++){

            if(num % i == 0){
                return false;
            }
        }

        return true;
    }



    // -----------------------------------------------------
    // 14. CONTAR PRIMOS
    // -----------------------------------------------------

    public static int getPrimeCount(int[] array){

        int contador = 0;

        for(int i = 0; i < array.length; i++){

            if(isPrime(array[i])){
                contador++;
            }
        }

        return contador;
    }

}