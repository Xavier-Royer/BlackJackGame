public class Card {
    String filePath;

    String faceDownPath = "src/CardImages/b1fv.png";
    String faceUpPath= "src/CardImages/0";

    int cardValue;
    boolean faceUp = true;

    public String getFilePath() {
        return filePath;
    }

    public void setFaceUp(boolean faceUp) {
        this.faceUp = faceUp;
        if (faceUp){
            filePath = faceUpPath;
        }
        else {
            filePath = faceDownPath;
        }
    }

    public Card (int cardNumber){
        faceUpPath += (cardNumber);
        filePath = faceUpPath;
        cardValue = Math.clamp(cardNumber%13,1,10);
        if (cardValue==1){
            cardValue+=10;
        }
    }
}
