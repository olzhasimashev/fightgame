import greenfoot.*;

public class ActionButton extends Actor {
    private String label;
    private RabbitWorld world;
    private String type = "play";
    private boolean isHovered = false;
    private GreenfootImage normalImage;
    private GreenfootImage hoverImage;

    public ActionButton(String label) {
        this.label = label;
        normalImage = createButtonImage(false);
        hoverImage = createButtonImage(true);
        setImage(normalImage);
    }

    private GreenfootImage createButtonImage(boolean hover) {
        GreenfootImage img = new GreenfootImage(160, 55);

        Color color;
        if (type.equals("play")) {
            color = hover ? new Color(100, 100, 200, 220) : new Color(60, 60, 150, 200);
        } else if (type.equals("shop")) {
            color = hover ? new Color(200, 150, 100, 220) : new Color(150, 100, 60, 200);
        } else {
            color = hover ? new Color(100, 200, 100, 220) : new Color(60, 150, 60, 200);
        }

        img.setColor(color);
        img.fill();
        img.setColor(Color.WHITE);
        img.drawRect(0, 0, 159, 54);
        img.setFont(new Font("Arial", true, false, 16));
        img.drawString(label, 15, 35);
        return img;
    }

    public void act() {
        if (world == null) return;

        boolean isNowHovered = Greenfoot.mouseMoved(this);

        if (isNowHovered != isHovered) {
            isHovered = isNowHovered;
            setImage(isHovered ? hoverImage : normalImage);
        }

        if (Greenfoot.mouseClicked(this)) {
            if (type.equals("play")) {
                Greenfoot.setWorld(new FightWorld(world));
            } else if (type.equals("shop")) {
                Greenfoot.setWorld(new ShopWorld(world));
            } else if (type.equals("inventory")) {
                Greenfoot.setWorld(new InventoryWorld(world));
            }
        }
    }

    public void setWorldReferences(RabbitWorld w) {
        this.world = w;
        this.type = "play";
        updateImage();
    }

    public void setWorldReferencesShop(RabbitWorld w) {
        this.world = w;
        this.type = "shop";
        updateImage();
    }

    public void setWorldReferencesInventory(RabbitWorld w) {
        this.world = w;
        this.type = "inventory";
        updateImage();
    }

    private void updateImage() {
        normalImage = createButtonImage(false);
        hoverImage = createButtonImage(true);
        setImage(normalImage);
    }
}
