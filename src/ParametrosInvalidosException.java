public class ParametrosInvalidosException extends Exception {

    public ParametrosInvalidosException(Exception e) {
        System.out.println("O segundo parâmetro deve ser maior que o primeiro");
    }
}
