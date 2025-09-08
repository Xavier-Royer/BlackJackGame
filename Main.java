import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.io.FileWriter;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {



    public static GUI gui;
    public static String playerName;
    public static int playerChips;

    public static void main(String[] args) {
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



        gui = new GUI();



        Card card = new Card(29);


        SuperPlayer testPlayer = new SuperPlayer(3,gui.gameScreen,30);
        SuperPlayer testPlayer2 = new SuperPlayer(2,gui.gameScreen,500);
        SuperPlayer testPlayer3 = new SuperPlayer(0,gui.gameScreen,1000);
        SuperPlayer testPlayer4 = new SuperPlayer(1,gui.gameScreen,60000);

        gui.jFrame.repaint();
        gui.jFrame.revalidate();




        gui.jFrame.setBackground(new Color (0,0,0));
        gui.jFrame.setForeground(new Color (0,0,0));

        System.out.println("when do u wanna regen");
        Scanner test = new Scanner(System.in);
        String blah = test.next();
        testPlayer2.money = 5000005;
        testPlayer2.generateChips();
        gui.jFrame.repaint();
        System.out.println("done");




        /*
        gui.logIn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String[] userData = getUserInfo(gui.username.getText());
                //if users is in system
                if ( userData != null){
                    //if passowrd is right
                    if (userData[1].equals(gui.password.getText())){
                        login(Integer.parseInt(userData[2]));
                    }
                    //passowrd is wrong
                    else{
                        gui.loginErrorMessage.setText("sorry your password is incorrect");
                    }
                } //username doesn't exist
                else {
                    gui.loginErrorMessage.setText("sorry your that usernamne is not registered");
                }
            }
        });

        gui.signUp.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (gui.username.getText().equalsIgnoreCase("")){
                    gui.loginErrorMessage.setText("sorry is an invalid username");
                }
                //if username exists
                else if (getUserInfo(gui.username.getText()) != null){
                    gui.loginErrorMessage.setText("sorry that username already exists");
                }
                //add user to system
                else{
                    addUser(gui.username.getText(), gui.password.getText(), "0");
                    login(0);
                }

            }
        });



        gui.buyChipsButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent event) {
                try {
                    int adddChips = Integer.parseInt(gui.buyChipsField.getText());
                    if (adddChips >-1) {
                        int currentChips = Integer.parseInt(getUserInfo(playerName)[2]);
                        int totalChips = adddChips + currentChips;
                        if (totalChips < 0){
                            totalChips = 2147483647;
                        }
                        System.out.println(adddChips);
                        System.out.println(currentChips);
                        updateUserChips(playerName, "" + totalChips);
                        gui.buyingChipErrorMessage.setText("");
                        gui.currentChips.setText("Current Chips: " + formatMoney(totalChips+""));

                        if (totalChips > 0){
                            gui.playButton.setEnabled(true);
                            gui.joinButton.setEnabled(true);
                        }
                        else {
                            gui.buyingChipErrorMessage.setText("Please buy chips to play");
                        }

                    }else{
                        gui.buyingChipErrorMessage.setText("sorry invalid input");
                    }
                } catch (Exception e){
                    gui.buyingChipErrorMessage.setText("sorry invalid input");
                }


            }
        });




        gui.playButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent event) {
                System.out.println("play game");
                gui.setScreen(gui.chosePlayersScreen);


            }
        });

        gui.playButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent event) {
                System.out.println("join game");

            }
        });


        gui.createGameButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent event) {

                gui.setScreen(gui.gameScreen);
                //make all the players

            }
        });

        /*
        gui.playButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent event) {
                System.out.println("join game");
            }
        });

         */


    }




    public static String[] getUserInfo(String username){
        File file = new File("src/userData.csv");
        String password = "";
        String chips = "";
        String userName= "";
        boolean found = false;
        try {
            Scanner scanner = new Scanner(file);
            while (scanner.hasNextLine()){
                String userData = scanner.nextLine();
                Scanner dataScanner = new Scanner(userData).useDelimiter(",");
                userName = dataScanner.next();
                if (userName.equals(username)){
                    password = dataScanner.next();
                    chips = dataScanner.next();
                    found = true;
                    break;
                }

            }
        }
        catch (Exception e){
            return null;
        }
        if (found){
            return  new String[] {userName,password,chips};
        }
        else {
            return  null;
        }


    }

    public static void addUser(String username, String password, String chips){
    File file = new File("src/userData.csv");
    String fileData = "";
    try {
        Scanner scanner = new Scanner(file);
        while (scanner.hasNextLine()) {
            fileData += scanner.nextLine();
            fileData += "\n";
        }
        fileData += username + "," + password  +"," + chips;


        FileWriter fileWriter = new FileWriter(file);
        fileWriter.write(fileData);
        fileWriter.close();

    } catch (Exception e){

    }
}





    public static void updateUserChips(String username, String chips){
        File file = new File("src/userData.csv");
        String fileData = "";
        try {
            Scanner scanner = new Scanner(file);
            while (scanner.hasNextLine()) {


                String userData = scanner.nextLine();
                Scanner dataScanner = new Scanner(userData).useDelimiter(",");
                if (dataScanner.next().equals(username)){
                    String password  = dataScanner.next();
                    fileData += (username + ","  + password + "," + chips);
                } else{
                    fileData += userData;
                }
                fileData += "\n";
            }
            FileWriter fileWriter = new FileWriter(file);
            fileWriter.write(fileData);
            fileWriter.close();

        } catch (Exception e) {

        }
    }


    public static void login(int chips){
        playerName = gui.username.getText();
        playerChips = chips;
        gui.currentChips.setText("Current Chips: "+formatMoney(""+chips));
        if (chips < 1){
            gui.buyingChipErrorMessage.setText("Please buy chips to play");
            gui.playButton.setEnabled(false);
            gui.joinButton.setEnabled(false);
        }

        //disable play and join game butotns
        gui.setScreen(gui.homeScreen);

    }

public static String formatMoney(String chipNumber) {
        String out = "";
        for(int i = 0; i< chipNumber.length(); i ++) {
            if ((chipNumber.length()-i)%3 ==0 & (! out.equals(""))) {
                out += ",";
            }
            out+= chipNumber.charAt(i);
        }
        return out;
    }

       // str.charAt(i)

}



