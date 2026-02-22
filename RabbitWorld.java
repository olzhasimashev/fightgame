import greenfoot.*;

public class RabbitWorld extends World {
    private GreenfootImage baseBackground;
    private BunnyB bunny;
    private StatusBar bar;
    private ActionButton play;
    private ActionButton shop;
    private ActionButton inventory;
    private boolean introActive = true;
    private double lastCoins = -1;
    private String lastSkin = "";
    private GreenfootImage currentBackground;

    public RabbitWorld() {
        super(800, 600, 1);

        bunny = new BunnyB();
        bunny.setCoins(PlayerData.getCoins());
        bunny.loadSkin(PlayerData.getSelectedHeroSkin());
        lastSkin = PlayerData.getSelectedHeroSkin();

        bar = new StatusBar(PlayerData.getCoins());
        play = new ActionButton("Play");
        play.setWorldReferences(this);

        shop = new ActionButton("Shop");
        shop.setWorldReferencesShop(this);

        inventory = new ActionButton("Inventory");
        inventory.setWorldReferencesInventory(this);

        baseBackground = new GreenfootImage("bg.jpg");
        baseBackground.scale(800, 600);

        addObject(bunny, 400, 300);
        addObject(bar, 100, 50);
        addObject(play, 200, 550);
        addObject(shop, 400, 550);
        addObject(inventory, 600, 550);

        showIntroOverlay();
    }

    private void showIntroOverlay() {
        GreenfootImage overlay = new GreenfootImage(baseBackground);
        overlay.setColor(new Color(0, 0, 0, 180));
        overlay.fillRect(0, 0, 800, 600);

        overlay.setColor(Color.WHITE);
        overlay.setFont(new Font("Arial", true, false, 48));
        overlay.drawString("MATH BATTLE", 200, 120);

        overlay.setColor(Color.YELLOW);
        overlay.setFont(new Font("Arial", false, false, 22));
        overlay.drawString("Press SPACE to start", 220, 500);

        currentBackground = overlay;
        setBackground(overlay);
    }

    public void act() {
        if (introActive) {
            if (Greenfoot.isKeyDown("space")) {
                introActive = false;
                currentBackground = baseBackground;
                setBackground(baseBackground);
            }
            return;
        }

        double currentCoins = PlayerData.getCoins();
        if (currentCoins != lastCoins) {
            bunny.setCoins(currentCoins);
            bar.updateValue(currentCoins);
            lastCoins = currentCoins;
        }

        String currentSkin = PlayerData.getSelectedHeroSkin();
        if (!currentSkin.equals(lastSkin)) {
            bunny.loadSkin(currentSkin);
            lastSkin = currentSkin;
        }
    }

    public BunnyB getBunny() {
        return bunny;
    }
}