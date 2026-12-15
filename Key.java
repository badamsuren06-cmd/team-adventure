
/**
 * Write a description of class Key here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Key extends Item
{
    private String code;

    /** name нэртэй, doorCode кодтой хаалгыг онгойлгодог түлхүүр. */
    public Key(String name, String doorCode) {
        super(name);
        code = doorCode;
    }

    /** Онгойлгох хаалганы код. */
    public String getCode() {
        return code;
    }
}