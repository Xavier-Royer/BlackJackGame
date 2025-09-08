import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.random.RandomGenerator;


public class SuperPlayer {
    public int[] guiRotations = {180, 90, 0, 270};
    public PlayerGUI[] gamePanels = new PlayerGUI[2];
    public PlayerGUI[] cardPanels = new PlayerGUI[2]; //use gamePanels[i].getcomponent(0) instead
    public PlayerGUI[] betPanels = new PlayerGUI[2];
    public PlayerGUI playerArea;
    public PlayerGUI chipPanel;
    public PlayerGUI buttonPanel;
    public int playerNumber;
    public PlayerGUI playerGui;
    public int money;

    //public ArrayList<ArrayList<Integer>> bets = new ArrayList<ArrayList<Integer>>();

    public ArrayList[] bets = new ArrayList[2];

    public String[] chipImages = {"src/ChipImages/PokerChipSet1 - 5 Full.png", "src/ChipImages/PokerChipSet1 - 25 Full.png", "src/ChipImages/PokerChipSet1 - 100 Full.png", "src/ChipImages/PokerChipSet1 - 500 Full.png", "src/ChipImages/PokerChipSet1 - 5000 Full.png", "src/ChipImages/PokerChipSet 1 - 25000 Full.png", "src/ChipImages/PokerChipSet1 - 100000 Full.png"};


    public int[] minimumChips = {7, 6, 5, 4, 2, 1, 1};
    public int[] chipValues = {5, 25, 100, 500, 5000, 25000, 100000};


    //chat gpt code (the way i was getting dimensions didnt account for insets)
    GraphicsEnvironment ge = GraphicsEnvironment.getLocalGraphicsEnvironment();
    GraphicsDevice gd = ge.getDefaultScreenDevice();
    GraphicsConfiguration gc = gd.getDefaultConfiguration();

    // Get full screen dimensions
    Rectangle fullScreenBounds = gc.getBounds();

    // Get insets (e.g., taskbar height or other system UI elements)
    Insets screenInsets = Toolkit.getDefaultToolkit().getScreenInsets(gc);

    int usableWidth = fullScreenBounds.width - screenInsets.left - screenInsets.right;
    int usableHeight = fullScreenBounds.height - screenInsets.top - screenInsets.bottom;
    //end of chat gpt code

    int screenWidth = usableWidth; //(int) Toolkit.getDefaultToolkit().getScreenSize().getWidth();
    int screenHeight = usableHeight;//(int) Toolkit.getDefaultToolkit().getScreenSize().getHeight();

    int guiWidth = 2 * screenWidth / 5;
    int guiHeight = 2 * screenHeight / 5;
    //public PlayerGUI playerGui;
    public PlayerGUI gameScreenPanel;


    public SuperPlayer(int playerNumber, PlayerGUI gameScreenPanel, int money) {

        ArrayList<Integer> testing = new ArrayList<Integer>();
        testing.add(3);
        testing.add(1);
        testing.add(1);
        testing.add(1);
        testing.add(1);
        testing.add(1);
        testing.add(1);
        testing.add(1);
        testing.add(1);
        testing.add(1);
        testing.add(1);
        bets[0] = testing;



        this.money = money;
        this.gameScreenPanel = gameScreenPanel;
        this.playerNumber = playerNumber;

        playerGui = new PlayerGUI();
        playerGui.setBounds(0, 0, screenWidth, screenHeight);
        playerGui.setBackground(new Color(0, 0, 0, 0));
        playerGui.setLayout(null);
        playerGui.setRotation(guiRotations[playerNumber]);


        playerArea = new PlayerGUI();
        playerArea.setBounds((screenWidth - guiWidth) / 2, screenHeight - guiHeight, guiWidth, guiHeight);

        if (playerNumber == 1) {
            playerArea.setBounds((screenWidth - guiWidth) / 2, +screenHeight + 15, guiWidth, guiHeight);
        } else if (playerNumber == 2) {
            playerArea.setBounds((screenWidth - guiWidth) / 2, screenHeight - guiHeight - 20, guiWidth, guiHeight);
        } else if (playerNumber == 3) {
            playerArea.setBounds((screenWidth - guiWidth) / 2, +screenHeight + 15, guiWidth, guiHeight);
        } else if (playerNumber == 0) {
            playerArea.setBounds((screenWidth - guiWidth) / 2, screenHeight - guiHeight, guiWidth, guiHeight);
        }

        playerArea.setBackground(new Color(0, 100, 0, 0));
        playerArea.setLayout(null);


        for (int i = 0; i < 2; i++) {
            PlayerGUI gamePanel = new PlayerGUI();
            gamePanel.setBounds(guiWidth / 2 - (i * (guiWidth / 2)), 0, guiWidth / 2, 2 * guiHeight / 5);
            //gamePanel.setBackground(new Color (0,0,100));
            gamePanel.setLayout(null);
            gamePanel.setBackground(new Color(0, 0, 0, 0));
            gamePanels[i] = gamePanel;

            PlayerGUI cardPanel = new PlayerGUI();
            cardPanel.setBounds(3 * guiWidth / 20, 0, 7 * guiWidth / 20, 2 * guiHeight / 5);
            //cardPanel.setBackground(new Color (0,0,0));
            cardPanel.setLayout(null);
            cardPanel.setBackground(new Color(0, 0, 0, 0));
            gamePanel.add(cardPanel);
            cardPanels[i] = cardPanel;

            if (playerNumber != 0) {
                PlayerGUI betPanel = new PlayerGUI();
                betPanel.setBounds(0, 0, 3 * guiWidth / 20, 2 * guiHeight / 5);
                //betPanel.setBackground(new Color (100,0,0));
                betPanel.setLayout(null);
                betPanel.setBackground(new Color(0, 0, 0, 0));
                gamePanel.add(betPanel);
                betPanels[i] = betPanel;
            }

            playerArea.add(gamePanel);
        }
        if (playerNumber != 0) {
            chipPanel = new PlayerGUI();
            chipPanel.setLayout(null);
            chipPanel.setBounds(0, 2 * guiHeight / 5, guiWidth, 3 * guiHeight / 5);
            //chipPanel.setBackground(new Color (100,0,0));
            chipPanel.setBackground(new Color(0, 0, 0, 0));
            playerArea.add(chipPanel);

            //if player type has buttons
            buttonPanel = new PlayerGUI();
            buttonPanel.setLayout(null);
            buttonPanel.setBounds(0, 2 * guiHeight / 5, guiWidth, 3 * guiHeight / 5);
            //betPanel.setBackground(new Color (100,0,0));
            buttonPanel.setBackground(new Color(0, 0, 0, 0));
            playerArea.add(buttonPanel);
        }

        if (playerNumber == 0) {
            for (int i = 0; i < 8; i++) {
                JLabel cardImage = new JLabel();
                ImageIcon test = new ImageIcon("src/CardImages/b1fv.png");
                cardImage.setIcon(test);
                cardImage.setVisible(true);
                cardImage.setBounds(guiWidth / 5, ((gamePanels[0].getHeight() - test.getIconHeight()) / 2) + (2 * i), test.getIconWidth(), test.getIconHeight());

                PlayerGUI cardPanel =cardPanels[1];// (PlayerGUI) gamePanels[1].getComponent(0);
                cardPanel.add(cardImage);
                cardPanel.setComponentZOrder(cardImage, 0);
            }
        }

        for (int x = 0; x < 1; x++) {
            for (int i = 0; i < 2; i++) {
                JLabel cardImage = new JLabel();
                ImageIcon test = new ImageIcon("src/CardImages/01.png");
                cardImage.setIcon(test);
                cardImage.setVisible(true);
                cardImage.setBounds(i * 20 + 10, (gamePanels[0].getHeight() - test.getIconHeight()) / 2, test.getIconWidth(), test.getIconHeight());

                //PlayerGUI cardPanel = (PlayerGUI) gamePanels[x].getComponent(0);
                PlayerGUI cardPanel =cardPanels[0];
                cardPanel.add(cardImage);
                cardPanel.setComponentZOrder(cardImage, 0);
            }
        }


        try {
            //shoudl be 6 chips
            if (playerNumber != 0) {

                generateChips();
                displayBets();
            }
        } catch (Exception e) {
            System.out.println("failed");
        }

        //update jframe
        playerGui.add(playerArea);
        gameScreenPanel.add(playerGui);
        gameScreenPanel.setComponentZOrder(playerGui, 0);
        playerGui.repaint();
        playerGui.revalidate();
    }


    public void generateChips() {
        chipPanel.removeAll();
        buttonPanel.removeAll();

        int firstChip = -1;
        int moneyLeft = money;
        for (int x = 0; x < 7; x++) {

            int minimumMoney = 0;
            for (int j = 0; j < chipValues.length - x - 1; j++) {
                minimumMoney += minimumChips[j] * chipValues[j];
            }

            int NumberOfChips = moneyLeft / (chipValues[chipValues.length - x - 1]);
            if (NumberOfChips > 0) {
                if (moneyLeft - (chipValues[chipValues.length - x - 1] * NumberOfChips) >= minimumMoney) {
                } else {

                    NumberOfChips -= (int) Math.ceil((double) (minimumMoney) / (double) (chipValues[chipValues.length - x - 1]));
                    NumberOfChips = Math.max(NumberOfChips, 0);

                }
            }

            if (NumberOfChips > 0 && firstChip == -1) {
                firstChip = x;

            }

            moneyLeft -= (chipValues[chipValues.length - x - 1] * NumberOfChips);
            if (NumberOfChips > 0) {
                JLabel jLabel = new JLabel("x" + NumberOfChips);
                jLabel.setBounds(guiWidth - ((guiWidth - ((7) * 68)) / 2) + 36 + (x + 1 - (firstChip / 2)) * -68, (47 * guiHeight / 200), 50, 20);
                jLabel.setHorizontalAlignment(SwingConstants.CENTER);
                jLabel.setFont(new Font("areil", Font.PLAIN, 12));
                jLabel.setForeground(new Color(150, 150, 150));
                chipPanel.add(jLabel);

                JButton bet = new JButton("bet");
                bet.setBounds((guiWidth - (guiWidth - ((7) * 68)) / 2) + 8 + (1 + x - (firstChip / 2)) * -68, (3 * guiHeight / 10), 50, 20);
                bet.setHorizontalAlignment(SwingConstants.CENTER);
                bet.setFont(new Font("areil", Font.PLAIN, 10));
                buttonPanel.add(bet);


                for (int i = 0; i < Math.min(NumberOfChips, 5); i++) {
                    ChipGui chipImage = new ChipGui();
                    chipImage.setBounds((guiWidth - ((guiWidth - ((7) * 68)) / 2)) + (1 + x - (firstChip / 2)) * -68, (guiHeight / 9 + (Math.min(NumberOfChips, 5) * -5)) + (i * +5), 62, 62);
                    chipImage.setImageFilePath(chipImages[chipImages.length - 1 - x]);
                    chipImage.setVisible(true);
                    chipPanel.add(chipImage);

                }
            }
        }
    }

    public void displayBets(){
        for (int j = 0; j < 2; j ++){
            PlayerGUI betPanel = betPanels[j];
            betPanel.removeAll();
            int betMoney = 0;

            int amountCutOff = bets[j].size() -  Math.min(bets[j].size(),8);
            for (int i = 0; i < Math.min(bets[j].size(),8); i++) {
                ChipGui chipImage = new ChipGui();
                chipImage.setBounds( (betPanel.getWidth()-62)/2 ,betPanel.getHeight()/3 +(i*5) -(Math.min(bets[j].size(),8)*5), 62, 62);
                chipImage.setImageFilePath(chipImages[  (int) bets[j].get(bets[j].size()-1-i -amountCutOff) ]);
                chipImage.setVisible(true);
                betPanel.add(chipImage);
            }

            for (int i = 0; i < bets[j].size(); i++) {
                betMoney += chipValues[  (int)bets[j].get(bets[j].size()-1-i)  ];
            }

            JLabel jLabel = new JLabel();
            jLabel.setText(betMoney + "$");
            jLabel.setBounds( (betPanel.getWidth()-50)/2,32*betPanel.getHeight()/40, 50, 20);
            jLabel.setHorizontalAlignment(SwingConstants.CENTER);
            jLabel.setFont(new Font("areil", Font.PLAIN, 18));
            jLabel.setForeground(new Color(150, 150, 150));
            jLabel.setVisible(true);
            betPanel.add(jLabel);



        }
    }
}


    /*
    public void generateChips(){
        chipPanel.removeAll();

        try {
            //shoudl be 6 chips
            if( playerNumber != 0 ) {
                for (int x = 0; x < 7; x++) {

                    JLabel JLabel = new JLabel("x7");
                    JLabel.setBounds((guiWidth - (7 * 68)) / 2 + 36 + x * 68, (47*guiHeight / 200), 50, 20);
                    JLabel.setHorizontalAlignment(SwingConstants.CENTER);
                    JLabel.setFont(new Font("areil", Font.PLAIN, 12));
                    JLabel.setForeground(new Color(150, 150, 150));
                    chipPanel.add(JLabel);

                    int chipNumber = 5;

                    for (int i = 0; i < chipNumber; i++) {
                        ChipGui chipImage = new ChipGui();
                        //chipImage.setBounds((guiWidth - (7 * 68)) / 2 + x * 68, (guiHeight - 62 - 100 - (chipNumber * 5)) + (i * +5), 62, 62);
                        chipImage.setBounds((guiWidth - (7 * 68)) / 2 + x * 68, ( guiHeight/9 + (chipNumber * -5)) + (i * +5), 62, 62);

                        //chipImage.setImageFilePath("test");
                        //System.out.println(chipImages[0]);
                        chipImage.setImageFilePath("src/ChipImages/PokerChipSet1 - 5 Full.png");
                        chipImage.setVisible(true);
                        chipPanel.add(chipImage);
                    }
                }
            }
        } catch (Exception e){
            System.out.println("failed");
        }
        buttonPanel.setVisible(false);
        playerArea.repaint();

    }

     */




