import greenfoot.*;

public class EnemyCat extends Actor {

    private GreenfootImage[] idle;
    private GreenfootImage[] attack;
    private GreenfootImage[] hurt;

    private int frame = 0;
    private int delay = 0;
    private String state = "idle";
    private GreenfootImage currentImage = null;

    private String currentSkin = "cat"; // Текущий скин

    private static final int DISPLAY_W = 120;
    private static final int DISPLAY_H = 160;

    public EnemyCat() {
        loadSkin("cat");
    }

    public void loadSkin(String skinFolder) {
        currentSkin = skinFolder;
        String basePath = "enemy/" + skinFolder + "/";

        idle = new GreenfootImage[] {
                loadScaleAndMirror(basePath + skinFolder + "-stay.png")
        };

        attack = new GreenfootImage[] {
                loadScaleAndMirror(basePath + skinFolder + "-attack-1.png"),
                loadScaleAndMirror(basePath + skinFolder + "-attack-2.png"),
                loadScaleAndMirror(basePath + skinFolder + "-attack-3.png")
        };

        hurt = new GreenfootImage[] {
                loadScaleAndMirror(basePath + skinFolder + "-hurt.png")
        };

        currentImage = idle[0];
        setImage(currentImage);
    }

    private GreenfootImage loadScaleAndMirror(String filename) {
        GreenfootImage img = new GreenfootImage(filename);
        img.scale(DISPLAY_W, DISPLAY_H);
        img.mirrorHorizontally();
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

        switch(state) {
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

}
