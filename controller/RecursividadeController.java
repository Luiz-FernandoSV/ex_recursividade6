package controller;

public class RecursividadeController {
    public RecursividadeController(){
        super();
    }

    /* 
    Fazer, em Java, uma aplicação que resolva a soma de dois números naturais, sem a utilização de uma
    operação de soma (seja uma função aritmética ou oriunda que qualquer classe ou biblioteca), mas
    utilizando, apenas uma função recursiva de soma de 2 números.
        - O Código deve apresentar, em formato de comentário, como foi definida a condição de parada;
        - O Código deve apresentar, em formato de comentário, como foi definida a relação de chamada dos passos;
    */

    public int somaRecursiva(int n1, int n2){
        if(n2 == 0){
            return n1;
        }else{
            return  somaRecursiva(n1+1, n2-1);
        }
    }

    // n1 = 3 n2 = 2
    /* 
        3 + 1 | 2 - 1
        4 + 1 | 1 - 1
        return 5
    */
}
