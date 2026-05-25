public class Main {

    public static void main(String[] args) {

        System.out.println("Practicar mucho = aprobar :)");

    }
    // -----------------------------------------------------
    // 4. SUMAR TODOS LOS NÚMEROS
    // -----------------------------------------------------
    // SI EL EJERCICIO TE PIDE:
    // - sumar
    // - total
    // - acumulado
    //
    // SIEMPRE:
    // int suma = 0;
    // -----------------------------------------------------

    public static int getTotalSum(int[] array){

        // acumulador
        int suma = 0;

        // recorremos el array
        for(int num : array){

            // vamos acumulando
            suma += num;
        }

        return suma;
    }



    // -----------------------------------------------------
    // 5. MULTIPLICAR TODOS LOS NÚMEROS
    // -----------------------------------------------------
    // MUY IMPORTANTE:
    // para multiplicar SIEMPRE empezar en 1
    // -----------------------------------------------------

    public static int getTotalMul(int[] array){

        int producto = 1;

        for(int num : array){

            producto *= num;
        }

        return producto;
    }



    // -----------------------------------------------------
    // 6. DEVOLVER SOLO LOS NÚMEROS PARES
    // -----------------------------------------------------
    // ESTE TIPO ES MUY TÍPICO
    //
    // SI TE PIDEN:
    // - filtrar
    // - devolver solo algunos
    // - crear nuevo array
    //
    // SIEMPRE:
    // 1. contar
    // 2. crear array
    // 3. rellenar
    // -----------------------------------------------------

    public static int[] getEvenArray(int[] array){

        // contar cuantos pares hay
        int count = 0;

        for(int num : array){

            // % 2 == 0 => par
            if(num % 2 == 0){
                count++;
            }
        }

        // crear array exacto
        int[] result = new int[count];

        // índice auxiliar
        int j = 0;

        // rellenar array
        for(int num : array){

            if(num % 2 == 0){

                // guardar número
                result[j] = num;

                // avanzar posición
                j++;
            }
        }

        return result;
    }



    // -----------------------------------------------------
    // 7. DEVOLVER SOLO LOS IMPARES
    // -----------------------------------------------------

    public static int[] getOddArray(int[] array){

        int count = 0;

        for(int num : array){

            // impar
            if(num % 2 != 0){
                count++;
            }
        }

        int[] result = new int[count];

        int j = 0;

        for(int num : array){

            if(num % 2 != 0){

                result[j] = num;

                j++;
            }
        }

        return result;
    }



    // -----------------------------------------------------
    // 8. INVERTIR ARRAY
    // -----------------------------------------------------
    // MUY IMPORTANTE:
    // array.length - 1 - i
    // sirve para recorrer al revés
    // -----------------------------------------------------

    public static int[] getReverse(int[] array){

        int[] result = new int[array.length];

        for(int i = 0; i < array.length; i++){

            // coger números desde el final
            result[i] = array[array.length - 1 - i];
        }

        return result;
    }



    // -----------------------------------------------------
    // 9. BUSCAR EL NÚMERO MAYOR
    // -----------------------------------------------------
    // IMPORTANTE:
    // empezar con el primer número
    // -----------------------------------------------------

    public static int getMaxArray(int[] array){

        int max = array[0];

        // empezamos en 1 porque el 0 ya está guardado
        for(int i = 1; i < array.length; i++){

            if(array[i] > max){

                max = array[i];
            }
        }

        return max;
    }



    // -----------------------------------------------------
    // 10. BUSCAR EL NÚMERO MENOR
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
    // MUY TÍPICO EN EXAMEN
    //
    // SI TE PIDEN:
    // - merge
    // - unir arrays
    // - concatenar arrays
    // -----------------------------------------------------

    public static int[] mergeArrays(int[] array1, int[] array2){

        // tamaño total
        int[] result = new int[array1.length + array2.length];

        // índice auxiliar
        int k = 0;

        // copiar primer array
        for(int i = 0; i < array1.length; i++){

            result[k] = array1[i];

            k++;
        }

        // copiar segundo array
        for(int i = 0; i < array2.length; i++){

            result[k] = array2[i];

            k++;
        }

        return result;
    }



    // -----------------------------------------------------
    // 12. COMPROBAR SI UN ARRAY ES TODO PAR
    // -----------------------------------------------------

    public static boolean isEvenArray(int[] array){

        for(int num : array){

            // si encontramos uno impar
            if(num % 2 != 0){

                return false;
            }
        }

        return true;
    }



    // -----------------------------------------------------
    // 13. COMPROBAR SI UN NÚMERO ES PRIMO
    // -----------------------------------------------------
    // MUY IMPORTANTE
    // suele caer muchísimo
    // -----------------------------------------------------

    public static boolean isPrime(int num){

        // menores o iguales a 1 NO son primos
        if(num <= 1){
            return false;
        }

        // buscamos divisores
        for(int i = 2; i < num; i++){

            // si divide exacto => no primo
            if(num % i == 0){
                return false;
            }
        }

        return true;
    }



    // -----------------------------------------------------
    // 14. CONTAR PRIMOS EN ARRAY
    // -----------------------------------------------------

    public static int getPrimeCount(int[] array){

        int contador = 0;

        for(int num : array){

            // usamos la función anterior
            if(isPrime(num)){

                contador++;
            }
        }

        return contador;
    }

}