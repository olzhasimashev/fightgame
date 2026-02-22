import greenfoot.*;

import java.util.ArrayList;

public class ShopWorld extends World {
    private RabbitWorld main;
    private GreenfootImage baseBackground;
    private StatusBar bar;
    private int selectedTab = 0;
    private int selectedIndex = 0;

    public ShopWorld(RabbitWorld world) {
        super(800, 600, 1);
        main = world;

        baseBackground = new GreenfootImage("bg.jpg");
        baseBackground.scale(800, 600);

        bar = new StatusBar(PlayerData.getCoins());
        addObject(bar, 100, 50);
    }

    public void act() {
        String key = Greenfoot.getKey();

        if ("1".equals(key)) {
            selectedTab = 0;
            selectedIndex = 0;
        }
        if ("2".equals(key)) {
            selectedTab = 1;
            selectedIndex = 0;
        }

        ArrayList<SkinManager.Skin> skins = selectedTab == 0 ?
                SkinManager.getHeroSkins() : SkinManager.getEnemySkins();

        if ("up".equals(key) || "w".equals(key)) {
            selectedIndex--;
            if (selectedIndex < 0) selectedIndex = skins.size() - 1;
        }
        if ("down".equals(key) || "s".equals(key)) {
            selectedIndex++;
            if (selectedIndex >= skins.size()) selectedIndex = 0;
        }

        if ("b".equals(key) || "enter".equals(key)) buySkin();
        if ("m".equals(key)) Greenfoot.setWorld(main);

        updateDisplay();
    }

    private void buySkin() {
        ArrayList<SkinManager.Skin> skins = selectedTab == 0 ?
                SkinManager.getHeroSkins() : SkinManager.getEnemySkins();

        if (selectedIndex >= skins.size()) return;

        SkinManager.Skin skin = skins.get(selectedIndex);
        String key = (selectedTab == 0 ? "hero" : "enemy") + "_" + skin.folderName;

        if (PlayerData.isSkinOwned(key)) return;

        if (PlayerData.getCoins() >= skin.price) {
            PlayerData.spendCoins(skin.price);
            PlayerData.addOwnedSkin(key);
            bar.updateValue(PlayerData.getCoins());
        }
    }

    private void updateDisplay() {
        GreenfootImage display = new GreenfootImage(baseBackground);

        display.setColor(new Color(0, 0, 0, 150));
        display.fillRect(0, 0, 800, 600);

        display.setColor(new Color(255, 215, 0));
        display.setFont(new Font("Arial", true, false, 46));
        display.drawString("SKIN SHOP", 270, 75);
        display.setColor(new Color(255, 215, 0, 120));
        display.fillRect(60, 90, 680, 3);

        drawTab(display, "[ 1 ]  Heroes", 60, 120, 180, 44, selectedTab == 0, new Color(50, 200, 100));
        drawTab(display, "[ 2 ]  Enemies", 350, 120, 200, 44, selectedTab == 1, new Color(50, 180, 220));
        display.setColor(new Color(255, 215, 0));
        display.setFont(new Font("Arial", false, false, 20));
        display.drawString("[ M ]  Menu", 630, 148);

        display.setColor(new Color(255, 255, 255, 40));
        display.fillRect(60, 178, 680, 2);

        ArrayList<SkinManager.Skin> skins = selectedTab == 0 ?
                SkinManager.getHeroSkins() : SkinManager.getEnemySkins();

        int y = 230;
        for (int i = 0; i < skins.size(); i++) {
            SkinManager.Skin skin = skins.get(i);
            String key = (selectedTab == 0 ? "hero" : "enemy") + "_" + skin.folderName;
            boolean owned = PlayerData.isSkinOwned(key);
            boolean selected = i == selectedIndex;

            if (selected) {
                display.setColor(new Color(255, 255, 255, 25));
                display.fillRect(55, y - 25, 690, 65);
                display.setColor(new Color(255, 215, 0, 180));
                display.fillRect(55, y - 25, 5, 65); // Левая полоска
            }

            try {
                String spritePath = (selectedTab == 0 ? "hero/" : "enemy/") +
                        skin.folderName + "/" + skin.folderName + "-stay.png";
                GreenfootImage skinPreview = new GreenfootImage(spritePath);
                skinPreview.scale(55, 70);
                if (selectedTab == 1) skinPreview.mirrorHorizontally();
                display.drawImage(skinPreview, 90, y - 20);
            } catch (Exception e) {
            }

            display.setFont(new Font("Arial", true, false, 24));
            display.setColor(selected ? new Color(255, 215, 0) : Color.WHITE);
            display.drawString(skin.name, 165, y + 10);

            display.setFont(new Font("Arial", false, false, 18));
            if (owned) {
                display.setColor(new Color(80, 220, 120));
                display.drawString("✓  Owned", 500, y + 10);
            } else {
                display.setColor(new Color(255, 215, 0));
                display.drawString(skin.price + " coins", 500, y + 10);

                if (PlayerData.getCoins() >= skin.price) {
                    display.setColor(selected ? new Color(80, 220, 120) : new Color(80, 180, 80));
                    display.drawString(selected ? "[ Enter ] Buy" : "Buy", 630, y + 10);
                } else {
                    display.setColor(new Color(220, 80, 80));
                    display.drawString("Not enough", 610, y + 10);
                }
            }

            y += 85;
        }

        display.setColor(new Color(255, 255, 255, 40));
        display.fillRect(60, 530, 680, 2);

        display.setColor(new Color(255, 215, 0));
        display.setFont(new Font("Arial", true, false, 18));
        display.drawString("Balance:  " + String.format("%.1f", PlayerData.getCoins()) + " coins", 60, 560);

        display.setColor(new Color(180, 180, 180));
        display.setFont(new Font("Arial", false, false, 14));
        display.drawString("W / S  —  navigate    |    Enter / B  —  buy    |    1 / 2  —  tab    |    M  —  menu", 60, 585);

        setBackground(display);
    }

    private void drawTab(GreenfootImage display,
                         String text,
                         int x,
                         int y,
                         int w,
                         int h,
                         boolean active,
                         Color color) {
        if (active) {
            display.setColor(color);
            display.fillRect(x, y, w, h);
            display.setColor(Color.BLACK);
        } else {
            display.setColor(new Color(255, 255, 255, 30));
            display.fillRect(x, y, w, h);
            display.setColor(Color.WHITE);
        }
        display.setFont(new Font("Arial", true, false, 20));
        display.drawString(text, x + 14, y + 28);
    }
}