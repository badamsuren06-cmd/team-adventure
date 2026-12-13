
/**
 * Write a description of class Parser here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Parser
{
    public Command parse(String line){
        String[] words = line.trim().toLowerCase().split(" +");
        if (words[0].isEmpty()){
            return new Command(null, null);
        }
        
        if (words.length == 1){
            return new Command(words[0], null);
        }
        return new Command(words[0], words[1]);
    }
    
    
}