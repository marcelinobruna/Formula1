package school.sptech.exceptions;

public class PilotoJaVinculadoException extends RuntimeException {

    public PilotoJaVinculadoException() {
        super("Este piloto já pertence a outra equipe.");
    }
}