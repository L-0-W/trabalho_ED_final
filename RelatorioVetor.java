import java.util.Random;

public class RelatorioVetor {
    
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
}
