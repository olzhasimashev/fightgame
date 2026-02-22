import greenfoot.*;

public class BunnyB extends Actor {

    private GreenfootImage[] idle;
    private GreenfootImage[] attack;
    private GreenfootImage[] hurt;
    private GreenfootImage[] block;

    private int frame = 0;
    private int delay = 0;
    private String state = "idle";
    private GreenfootImage currentImage = null;

    private double coins = 0;
    private String currentSkin = "bunny";

    private static final int DISPLAY_W = 120;
    private static final int DISPLAY_H = 160;

    public BunnyB() {
        loadSkin("bunny");
    }

    public void loadSkin(String skinFolder) {
        currentSkin = skinFolder;
        String basePath = "hero/" + skinFolder + "/";

        idle = new GreenfootImage[]{
                loadAndScale(basePath + skinFolder + "-stay.png")
        };

        attack = new GreenfootImage[]{
                loadAndScale(basePath + skinFolder + "-attack-1.png"),
                loadAndScale(basePath + skinFolder + "-attack-2.png"),
                loadAndScale(basePath + skinFolder + "-attack-3.png")
        };

        hurt = new GreenfootImage[]{
                loadAndScale(basePath + skinFolder + "-hurt.png")
        };

        block = new GreenfootImage[]{
                loadAndScale(basePath + skinFolder + "-block.png")
        };

        currentImage = idle[0];
        setImage(currentImage);
    }

    private GreenfootImage loadAndScale(String filename) {
        GreenfootImage img = new GreenfootImage(filename);
        img.scale(DISPLAY_W, DISPLAY_H);
        return img;
    }

    public void act() {
        animate();
    }

    private void animate() {
        delay++;
        if (delay < 8) return;
        delay = 0;

        GreenfootImage img;

        switch (state) {
            case "attack":
                img = attack[frame];
                frame++;
                if (frame >= attack.length) {
                    state = "idle";
                    frame = 0;
                }
                break;

            case "hurt":
                img = hurt[0];
                frame++;
                if (frame > 6) {
                    state = "idle";
                    frame = 0;
                }
                break;

            case "block":
                img = block[0];
                frame++;
                if (frame > 10) {
                    state = "idle";
                    frame = 0;
                }
                break;

            default:
                img = idle[0];
                frame++;
        }

        if (img != currentImage) {
            currentImage = img;
            setImage(img);
        }
    }

    public void playAttack() {
        state = "attack";
        frame = 0;
    }

    public void playHurt() {
        state = "hurt";
        frame = 0;
    }

    public void playBlock() {
        state = "block";
        frame = 0;
    }

    public void setCoins(double c) {
        coins = c;
    }

}
