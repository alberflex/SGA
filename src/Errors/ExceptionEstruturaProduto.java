package Errors;

public class ExceptionEstruturaProduto extends Exception {
    private String erro;

    public ExceptionEstruturaProduto(String erro) {
        this.erro = erro;
    }
            
    @Override
    public String toString() {
        return erro;
    }
    
}
