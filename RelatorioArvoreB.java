public class RelatorioArvoreB {
   public void relatorioInsercaoOrdenado(int QUANTIDADE_NUMERO){
      ArvoreB arvore = new ArvoreB();
      
      for(int i = 0; i < QUANTIDADE_NUMERO; i++){
        arvore.inserir(i);
      }

    }

  public void relatorioInsercaoAleatorio(int QUANTIDADE_NUMERO){
    ArvoreB arvore = new ArvoreB();

    for(int i = 0; i < QUANTIDADE_NUMERO; i++){
      arvore.inserir((int)(Math.random() * QUANTIDADE_NUMERO+1));
    }
  }

  public void relatorioInsercaoInvertido(int QUANTIDADE_NUMERO){
    ArvoreB arvore = new ArvoreB();

    for(int i = 0; i < QUANTIDADE_NUMERO; i++){
      arvore.inserir(QUANTIDADE_NUMERO-i);
    }
  }

}
