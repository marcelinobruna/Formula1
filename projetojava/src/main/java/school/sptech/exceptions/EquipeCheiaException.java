package school.sptech.exceptions;

public class EquipeCheiaException extends RuntimeException {

    public EquipeCheiaException() {
        super("A equipe já possui dois pilotos.");
    }
}