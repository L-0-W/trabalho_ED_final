import java.util.Random;

public class RelatorioVetor {
    
    public void relatorioVetorInsercaoOrdenado(int QUANTIDADE_NUMEROS) {
        int array[] = new int[QUANTIDADE_NUMEROS];

        for (int i = 0; i < QUANTIDADE_NUMEROS; i++) {
            array[i] = i;
        }

        return;
    }

    public void relatorioVetorInsercaoInvertido(int QUANTIDADE_NUMEROS) {
        int array[] = new int[QUANTIDADE_NUMEROS];

        for (int i = 0; i < QUANTIDADE_NUMEROS; i++) {
            array[i] = QUANTIDADE_NUMEROS - i;
        }

        return;
    }

    public void relatorioVetorInsercaoAleatorio(int QUANTIDADE_NUMEROS) {
        Random rand = new Random();  
        int array[] = new int[QUANTIDADE_NUMEROS];

        for (int i = 0; i < QUANTIDADE_NUMEROS; i++) {
            array[i] = rand.nextInt((QUANTIDADE_NUMEROS - 0) + 1 - 0);
        }

        return;
    }

    public void relatorioVetorBuscaPrimeiro(int array[]) {
        for (int i = 0; i < array.length; i++) {
            if (array[i] == array[0]) {
                break;
            }
        }
    }

    public void relatorioVetorBuscaUltimo(int array[]) {
        for (int i = 0; i < array.length; i++) {
            if (array[i] == array[array.length - 1]) {
                break;
            }
        }
    }

    public void relatorioVetorBuscaMeio(int array[]) {
        for (int i = 0; i < array.length; i++) {
            if (array[i] == array[array.length / 2]) {
                break;
            }
        }
    }

    public void relatorioVetorBuscaAleatorio(int array[]) {
        Random rand = new Random();
        int achouQnt = 0;

        for (int i = 0; i < array.length; i++) {
            if (array[i] == array[rand.nextInt(array.length - 1)]) {
                achouQnt++;
            }

            if (array[i] == array[rand.nextInt(array.length - 1)]) {
                achouQnt++;
            }

            if (array[i] == array[rand.nextInt(array.length - 1)]) {
                achouQnt++;
            }

            if (achouQnt == 3) {
                break;
            }
        }
    }

    public void relatorioVetorBuscaInexistente(int array[]) {
        for (int i = 0; i < array.length; i++) {
            if (array[i] == 999999999) {
                break;
            }
        }
    }
    
    public int[] criarArrayOrdenado(int QUANTIDADE_NUMEROS){
      
      int array[] = new int[QUANTIDADE_NUMEROS];

      for(int i = 0; i < QUANTIDADE_NUMEROS; i++){
        array[i] = i;
      }

     
      return array;
    }

    public int[] criarArrayAleatorio(int QUANTIDADE_NUMEROS){
      int array[] = new int[QUANTIDADE_NUMEROS];

      for(int i = 0; i < QUANTIDADE_NUMEROS; i++){
        int numero = (int)(Math.random() * (QUANTIDADE_NUMEROS+1));
        array[i] = numero;
      } 

      return array;
    }

    public int[] criarArrayInvertido(int QUANTIDADE_NUMEROS){
         
      int array[] = new int[QUANTIDADE_NUMEROS];

      for(int i = 0; i < QUANTIDADE_NUMEROS; i++){
        array[i] = QUANTIDADE_NUMEROS-i;
      }

     
      return array;
    }

    public void relatorioVetorBuscaBinariaPrimeiro(int array[], int alvo) {
        int inicio = 0;
        int fim = array.length - 1;

        while (inicio <= fim) {
            int meio = inicio + (fim - inicio) / 2;

            if (array[meio] == alvo) {
                break;
            }

            if (array[meio] < alvo) {
                inicio = meio + 1;
            } else {
                fim = meio - 1;
            }
        }
    }

    public void relatorioVetorBuscaBinariaUltimo(int array[], int alvo) {
        int inicio = 0;
        int fim = array.length - 1;

        while (inicio <= fim) {
            int meio = inicio + (fim - inicio) / 2;

            if (array[meio] == alvo) {
                break;
            }

            if (array[meio] < alvo) {
                inicio = meio + 1;
            } else {
                fim = meio - 1;
            }
        }
    }

    public void relatorioVetorBuscaBinariaMeio(int array[], int alvo) {
       int inicio = 0;
       int fim = array.length - 1;

       while(inicio <= fim){
           int meio = inicio + (fim - inicio) / 2;

           if (array[meio] == alvo){
             break;
           }

           if (array[meio] < alvo){
             inicio = meio + 1;
           } else {
             fim = meio - 1;
           }
       }
    }

    public void relatorioVetorBuscaBinariaAleatorio(int array[]) {
        Random rand = new Random();

        int achouQnt = 0;
        int inicio = 0;
        int fim = array.length - 1;
        
        int alvo[] = new int[3];

        for (int i = 0; i < 3; i++){
          alvo[i] = rand.nextInt(array.length - 1);
        }

        while(inicio <= fim){
          int meio = inicio + (fim - inicio) / 2;

          if (achouQnt == 2){
            break;
          }

          if (array[meio] == alvo[achouQnt]){
            inicio = 0;
            fim = array.length - 1;

            achouQnt++;

            continue;
          }

          if (array[meio] < alvo[achouQnt]){
            inicio = meio + 1;
          } else {
            fim = meio - 1;
          }

        }
       
    }

    public void relatorioVetorBuscaBinariaInexistente(int array[], int alvo) {
        int inicio = 0;
        int fim = array.length - 1;

        while(inicio <= fim){
          int meio = inicio + (fim - inicio) / 2;

          if (array[meio] == alvo){
            break;
          }

          if (array[meio] < alvo){
            inicio = meio + 1;
          } else {
            fim = meio - 1;
          }
        }
    }

    public void ordenarBubble(int[] arr) {
        int n = arr.length;
        boolean trocou;

        for (int i = 0; i < n - 1; i++) {
            trocou = false;

            for (int j = 0; j < n - i - 1; j++) {
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                    
                    trocou = true; 
                }
            }

            if (!trocou) {
                break;
            }
        }
    }

    public static void ordenarMerge(int[] a, int n) {
      if (n < 2) {
        return;
      }
      
      int mid = n / 2;
      int[] l = new int[mid];
      int[] r = new int[n - mid];

      for (int i = 0; i < mid; i++) {
        l[i] = a[i];
      }
      
      for (int i = mid; i < n; i++) {
        r[i - mid] = a[i];
      }
      
      ordenarMerge(l, mid);
      ordenarMerge(r, n - mid);

      merge(a, l, r, mid, n - mid);
    }

    private static void merge( int[] a, int[] l, int[] r, int left, int right) { 
      int i = 0, j = 0, k = 0;
      while (i < left && j < right) {
          if (l[i] <= r[j]) {
              a[k++] = l[i++];
          }
          else {
              a[k++] = r[j++];
          }
      }
      while (i < left) {
          a[k++] = l[i++];
      }
      while (j < right) {
          a[k++] = r[j++];
      }
    }
}
