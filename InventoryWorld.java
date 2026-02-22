import greenfoot.*;

import java.util.ArrayList;

public class InventoryWorld extends World {
    private RabbitWorld main;
    private GreenfootImage baseBackground;
    private StatusBar bar;
    private int selectedTab = 0;
    private int selectedIndex = 0;

    public InventoryWorld(RabbitWorld world) {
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
        if ("m".equals(key)) Greenfoot.setWorld(main);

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

        if ("enter".equals(key) && selectedIndex < skins.size()) {
            SkinManager.Skin skin = skins.get(selectedIndex);
            if (selectedTab == 0) {
                String skinKey = "hero_" + skin.folderName;
                if (PlayerData.isSkinOwned(skinKey))
                    PlayerData.setSelectedHeroSkin(skin.folderName);
            } else {
                String skinKey = "enemy_" + skin.folderName;
                if (PlayerData.isSkinOwned(skinKey))
                    PlayerData.setSelectedEnemySkin(skin.folderName);
            }
        }

        updateDisplay();
    }

    private void updateDisplay() {
        GreenfootImage display = new GreenfootImage(baseBackground);

        display.setColor(new Color(0, 0, 0, 150));
        display.fillRect(0, 0, 800, 600);

        display.setColor(new Color(255, 215, 0));
        display.setFont(new Font("Arial", true, false, 46));
        display.drawString("INVENTORY", 255, 75);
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

        String currentSelected = selectedTab == 0 ?
                PlayerData.getSelectedHeroSkin() : PlayerData.getSelectedEnemySkin();

        int y = 230;
        for (int i = 0; i < skins.size(); i++) {
            SkinManager.Skin skin = skins.get(i);
            String key = (selectedTab == 0 ? "hero_" : "enemy_") + skin.folderName;
            boolean owned = PlayerData.isSkinOwned(key);
            boolean active = skin.folderName.equals(currentSelected);
            boolean highlighted = i == selectedIndex;

            if (active) {
                display.setColor(new Color(50, 180, 255, 40));
                display.fillRect(55, y - 25, 690, 65);
                display.setColor(new Color(50, 180, 255, 200));
                display.fillRect(55, y - 25, 5, 65);
            } else if (highlighted) {
                display.setColor(new Color(255, 255, 255, 20));
                display.fillRect(55, y - 25, 690, 65);
                display.setColor(new Color(255, 215, 0, 180));
                display.fillRect(55, y - 25, 5, 65);
            }

            try {
                String spritePath = (selectedTab == 0 ? "hero/" : "enemy/") +
                        skin.folderName + "/" + skin.folderName + "-stay.png";
                GreenfootImage skinPreview = new GreenfootImage(spritePath);
                skinPreview.scale(55, 70);
                if (!owned) skinPreview.setTransparency(70);
                if (selectedTab == 1) skinPreview.mirrorHorizontally();
                display.drawImage(skinPreview, 90, y - 20);
            } catch (Exception e) {
            }

            display.setFont(new Font("Arial", true, false, 24));
            if (!owned) {
                display.setColor(new Color(120, 120, 120));
            } else if (active) {
                display.setColor(new Color(80, 210, 255));
            } else if (highlighted) {
                display.setColor(new Color(255, 215, 0));
            } else {
                display.setColor(Color.WHITE);
            }
            display.drawString(skin.name, 165, y + 10);

            display.setFont(new Font("Arial", false, false, 18));
            if (!owned) {
                display.setColor(new Color(200, 80, 80));
                display.drawString("Not purchased", 530, y + 10);
            } else if (active) {
                display.setColor(new Color(80, 210, 255));
                display.drawString("✓  Equipped", 530, y + 10);
            } else if (highlighted) {
                display.setColor(new Color(80, 220, 120));
                display.drawString("[ Enter ]  Equip", 530, y + 10);
            } else {
                display.setColor(new Color(160, 160, 160));
                display.drawString("Owned", 530, y + 10);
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
        display.drawString("W / S  —  navigate    |    Enter  —  equip    |    1 / 2  —  tab    |    M  —  menu", 60, 585);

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