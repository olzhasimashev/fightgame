import greenfoot.*;

public class StatusBar extends Actor {
    private GreenfootImage icon;
    private double lastValue = -1;

    public StatusBar(double val) {
        icon = new GreenfootImage("coin.png");
        icon.scale(40, 40);
        updateValue(val);
    }

    public void updateValue(double val) {
        if (val == lastValue) return;

        lastValue = val;
        GreenfootImage img = new GreenfootImage(180, 50);
        img.drawImage(icon, 5, 10);
        img.setColor(Color.WHITE);
        img.setFont(new Font("Arial", true, false, 26));
        img.drawString(String.format("%.1f", val), 45, 35);
        setImage(img);
    }
}
