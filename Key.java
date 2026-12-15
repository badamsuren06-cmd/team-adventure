/**
 * Key — хаалга онгойлгодог эд зүйл.
 * Item-ийн бүхнийг (нэр, getName) өвлөж, хаалганы код нэмнэ.
 */
public class Key extends Item {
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
