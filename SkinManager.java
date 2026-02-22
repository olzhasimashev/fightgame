import java.util.ArrayList;

public class SkinManager {

    private static ArrayList<Skin> allSkins = new ArrayList<>();

    public static class Skin {
        public String name;
        public String character;
        public int price;
        public String folderName;

        public Skin(String name, String character, int price, String folderName) {
            this.name = name;
            this.character = character;
            this.price = price;
            this.folderName = folderName;
        }
    }

    static {
        allSkins.add(new Skin("Bunny", "bunny", 0, "bunny"));
        allSkins.add(new Skin("Panda", "bunny", 200, "panda"));

        allSkins.add(new Skin("Cat", "cat", 0, "cat"));
        allSkins.add(new Skin("Tiger", "cat", 150, "tiger"));
    }

    public static ArrayList<Skin> getHeroSkins() {
        ArrayList<Skin> heroSkins = new ArrayList<>();
        for (Skin skin : allSkins) {
            if (skin.character.equals("bunny")) {
                heroSkins.add(skin);
            }
        }
        return heroSkins;
    }

    public static ArrayList<Skin> getEnemySkins() {
        ArrayList<Skin> enemySkins = new ArrayList<>();
        for (Skin skin : allSkins) {
            if (skin.character.equals("cat")) {
                enemySkins.add(skin);
            }
        }
        return enemySkins;
    }
}
