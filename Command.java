
/**
 * Write a description of class Command here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Command
{
    private String commandWord;
    private String secondWord;
    
    public Command(String firstWord, String secondWord){
        commandWord = firstWord;
        this.secondWord = secondWord;
    }
    
    public Command(String firstWord){
        this(firstWord, null);
    }
    
    public String getCommandWord(){
        return commandWord;
    }
    
    public String getSecondWord(){
        return secondWord;
    }
    
    public boolean hasSecondWord(){
        return secondWord != null;
    }
}