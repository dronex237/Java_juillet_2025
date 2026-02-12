package contrats;

import java.time.LocalDateTime;

public interface Payment extends Account{
    //on declare des signatures des fonctions
    //elles sont abstraites par defaut
    public Double deposit();
    public Double withdraw();
    public LocalDateTime dateOfOperation();
}
