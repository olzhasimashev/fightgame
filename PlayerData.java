import java.util.HashSet;
import java.io.*;
import java.util.Scanner;

public class PlayerData {
    private static double coins = 0;
    private static String selectedHeroSkin = "bunny";
    private static String selectedEnemySkin = "cat";
    private static HashSet<String> ownedSkins = new HashSet<>();

    private static final String SAVE_FILE = "playerdata.txt";

    static {
        ownedSkins.add("hero_bunny");
        ownedSkins.add("enemy_cat");

        loadData();
    }

    private static void loadData() {
        try (Scanner sc = new Scanner(new File(SAVE_FILE))) {
            while (sc.hasNextLine()) {
                String line = sc.nextLine().trim();

                if (line.startsWith("coins:")) {
                    coins = Double.parseDouble(line.substring(6));
                } else if (line.startsWith("hero:")) {
                    selectedHeroSkin = line.substring(5);
                } else if (line.startsWith("enemy:")) {
                    selectedEnemySkin = line.substring(6);
                } else if (line.startsWith("skin:")) {
                    ownedSkins.add(line.substring(5));
                }
            }
        } catch (Exception e) {
        }
    }

    public static void saveData() {
        try (PrintWriter out = new PrintWriter(new FileWriter(SAVE_FILE))) {
            out.println("coins:" + coins);
            out.println("hero:" + selectedHeroSkin);
            out.println("enemy:" + selectedEnemySkin);

            for (String skin : ownedSkins) {
                out.println("skin:" + skin);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static double getCoins() {
        return coins;
    }

    public static void setCoins(double amount) {
        coins = amount;
        saveData();
    }

    public static void addCoins(double amount) {
        coins += amount;
        saveData();
    }

    public static boolean spendCoins(double amount) {
        if (coins >= amount) {
            coins -= amount;
            saveData();
            return true;
        }
        return false;
    }

    public static String getSelectedHeroSkin() {
        return selectedHeroSkin;
    }

    public static void setSelectedHeroSkin(String skin) {
        if (isSkinOwned("hero_" + skin)) {
            selectedHeroSkin = skin;
            saveData();
        }
    }

    public static String getSelectedEnemySkin() {
        return selectedEnemySkin;
    }

    public static void setSelectedEnemySkin(String skin) {
        if (isSkinOwned("enemy_" + skin)) {
            selectedEnemySkin = skin;
            saveData();
        }
    }

    public static boolean isSkinOwned(String key) {
        return ownedSkins.contains(key);
    }

    public static void addOwnedSkin(String key) {
        ownedSkins.add(key);
        saveData();
    }

    public static boolean hasOwnedSkin(String character, String skinName) {
        return ownedSkins.contains(character + "_" + skinName);
    }
}
