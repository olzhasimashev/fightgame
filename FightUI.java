import greenfoot.*;

public class FightUI extends Actor {

    private GreenfootImage img;

    private int lastP = -1;
    private int lastE = -1;
    private String lastMode = "";
    private int lastN1 = -1;
    private int lastN2 = -1;
    private String lastInput = "";
    private int lastTime = -1;
    private boolean resultShown = false;

    public FightUI() {
        img = new GreenfootImage(800, 120);
        setImage(img);
    }

    public void update(int p, int e, String mode,
                       int n1, int n2, String input, int time) {

        if (resultShown) {
            return;
        }

        if (p == lastP &&
                e == lastE &&
                mode.equals(lastMode) &&
                n1 == lastN1 &&
                n2 == lastN2 &&
                input.equals(lastInput) &&
                time == lastTime) {
            return;
        }

        lastP = p;
        lastE = e;
        lastMode = mode;
        lastN1 = n1;
        lastN2 = n2;
        lastInput = input;
        lastTime = time;

        img.clear();
        img.setColor(new Color(0, 0, 0, 160));
        img.fill();

        img.setColor(Color.WHITE);
        img.setFont(new Font("Arial", true, false, 26));

        img.drawString("You: " + p + " Enemy: " + e, 40, 40);
        img.drawString(mode, 350, 40);
        img.drawString("Time: " + time, 650, 40);
        img.drawString(n1 + " + " + n2 + " = " + input, 280, 90);

        setImage(img);
    }

    public void showResult(boolean win, double reward) {

        resultShown = true;

        img.clear();
        img.setColor(new Color(0, 0, 0, 200));
        img.fill();

        img.setColor(win ? Color.GREEN : Color.RED);
        img.setFont(new Font("Arial", true, false, 40));
        img.drawString(win ? "VICTORY!" : "DEFEAT!", 300, 50);

        if (win) {
            img.setFont(new Font("Arial", false, false, 24));
            img.drawString("Reward: +" + reward, 330, 90);
        }

        img.setColor(Color.YELLOW);
        img.setFont(new Font("Arial", false, false, 18));
        img.drawString("Press [R] to retry or [M] for menu", 250, 110);

        setImage(img);
    }
}
