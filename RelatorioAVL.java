public class RelatorioAVL {
  public void relatorioInsercaoOrdenado(int QUANTIDADE_NUMERO){
    AVL arvore = new AVL();
    for(int i = 0; i < QUANTIDADE_NUMERO; i++){
      arvore.adicionar(i);
    }
  }

  public void relatorioInsercaoAleatorio(int QUANTIDADE_NUMERO){
    AVL arvore = new AVL();

    for(int i = 0; i < QUANTIDADE_NUMERO; i++){
      arvore.adicionar((int)(Math.random() * QUANTIDADE_NUMERO+1));
    }
  }

  public void relatorioInsercaoInvertido(int QUANTIDADE_NUMERO){
    AVL arvore = new AVL();

    for(int i = 0; i < QUANTIDADE_NUMERO; i++){
      arvore.adicionar(QUANTIDADE_NUMERO-i);
    }
  }
  
}
