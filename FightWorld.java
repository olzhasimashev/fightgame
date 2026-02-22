import greenfoot.*;
import java.util.HashMap;

public class FightWorld extends World {

    private RabbitWorld main;

    private BunnyB bunny;
    private EnemyCat cat;
    private FightUI ui;

    private GreenfootImage fightBG;

    private boolean choosingDifficulty = true;
    private boolean gameOver = false;
    private int actionDelay = 0;

    private int diffLvl;
    private double reward;

    private int playerHits = 0;
    private int enemyHits = 0;
    private boolean playerTurn = true;

    private int num1, num2, correct;
    private String input = "";
    private int timer = 600;

    private HashMap<String, Double> rewardsMap = new HashMap<>();

    public FightWorld(RabbitWorld world) {
        super(800, 600, 1);

        main = world;

        fightBG = new GreenfootImage("japan-fight-background.jpg");
        fightBG.scale(800, 600);
        setBackground(fightBG);

        rewardsMap.put("1", 0.5);
        rewardsMap.put("2", 1.0);
        rewardsMap.put("3", 2.0);

        showDifficultyMenu();
    }

    private void showDifficultyMenu() {
        GreenfootImage menu = new GreenfootImage(fightBG);
        menu.setColor(new Color(0, 0, 0, 200));
        menu.fillRect(0, 0, 800, 600);

        menu.setColor(Color.WHITE);
        menu.setFont(new Font("Arial", true, false, 32));
        menu.drawString("Choose Difficulty", 260, 200);

        menu.setFont(new Font("Arial", false, false, 26));
        menu.drawString("[1] EASY", 330, 280);
        menu.drawString("[2] MEDIUM", 300, 320);
        menu.drawString("[3] HARD", 330, 360);

        setBackground(menu);
    }

    public void act() {
        if (choosingDifficulty) {
            handleDifficultyInput();
            return;
        }

        if (gameOver) {
            handleGameOverInput();
            return;
        }

        if (actionDelay > 0) {
            actionDelay--;
            updateUI();
            return;
        }

        timer--;
        if (timer <= 0) {
            process(false);
            return;
        }

        handleMathInput();
        updateUI();
    }

    private void handleDifficultyInput() {
        String key = Greenfoot.getKey();
        if (rewardsMap.containsKey(key)) {
            diffLvl = Integer.parseInt(key);
            reward = rewardsMap.get(key);
            choosingDifficulty = false;
            startFight();
        }
    }

    private void handleGameOverInput() {
        String key = Greenfoot.getKey();
        if (key != null) {
            if ("r".equals(key)) {
                Greenfoot.setWorld(new FightWorld(main));
            } else if ("m".equals(key)) {
                Greenfoot.setWorld(main);
            }
        }
    }

    private void startFight() {
        setBackground(fightBG);

        bunny = new BunnyB();
        bunny.loadSkin(PlayerData.getSelectedHeroSkin());
        bunny.setCoins(PlayerData.getCoins());
        addObject(bunny, 200, 480);

        cat = new EnemyCat();
        cat.loadSkin(PlayerData.getSelectedEnemySkin());
        addObject(cat, 600, 480);

        ui = new FightUI();
        addObject(ui, 400, 60);

        generate();
    }

    private void handleMathInput() {
        String key = Greenfoot.getKey();
        if (key == null) return;

        if (key.equals("enter") && input.length() > 0)
            checkAnswer();
        else if (key.equals("backspace") && input.length() > 0)
            input = input.substring(0, input.length() - 1);
        else if ("0123456789".contains(key))
            input += key;
    }

    private void generate() {
        input = "";
        timer = 600;

        int max = diffLvl * 10;
        num1 = Greenfoot.getRandomNumber(max) + 5;
        num2 = Greenfoot.getRandomNumber(max) + 5;

        correct = num1 + num2;
    }

    private void checkAnswer() {
        try {
            boolean good = Integer.parseInt(input) == correct;
            process(good);
        } catch (Exception e) {
            input = "";
        }
    }

    private void process(boolean good) {
        if (playerTurn) {
            if (good) {
                playerHits++;
                bunny.playAttack();
                cat.playHurt();
            } else {
                cat.playAttack();
                bunny.playHurt();
            }
        } else {
            if (good) {
                bunny.playBlock();
            } else {
                enemyHits++;
                cat.playAttack();
                bunny.playHurt();
            }
        }

        if (playerHits >= 3 || enemyHits >= 3) {
            end(playerHits >= 3);
            return;
        }

        playerTurn = !playerTurn;
        actionDelay = 60;
        generate();
    }

    private void updateUI() {
        ui.update(
                playerHits,
                enemyHits,
                playerTurn ? "ATTACK" : "DEFENSE",
                num1,
                num2,
                input,
                timer / 60
        );
    }

    private void end(boolean win) {
        gameOver = true;

        if (win) {
            PlayerData.addCoins(reward);
        }

        ui.showResult(win, reward);
    }
}