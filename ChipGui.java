import javax.imageio.ImageIO;
import javax.imageio.ImageReader;
import javax.swing.*;
import javax.swing.text.LabelView;
import java.awt.*;
import java.awt.geom.AffineTransform;
import java.awt.image.BufferedImage;
import java.awt.image.ImageObserver;
import java.io.File;

public class ChipGui extends JPanel {

    public Image image;
    public String filePath;

    public void setImageFilePath(String imageFilePath) {
        this.filePath = imageFilePath;
        //System.out.println("set");
       // setIgnoreRepaint(true);
      //  setFocusable(false);
       // setEnabled(false);
       // setFocusTraversalKeysEnabled(false);
        //setBackground(new Color(0,100,0));
    }


    @Override
    public void paintComponent(Graphics g) {
        //System.out.println("painting");
        AffineTransform at = new AffineTransform();


        Graphics2D gd2 = (Graphics2D) g;
        gd2.scale(.35,.35);
        image = loadImage(filePath);
        ImageObserver test = new ImageObserver() {
            @Override
            public boolean imageUpdate(Image img, int infoflags, int x, int y, int width, int height) {
                return false;
            }
        };
        gd2.drawImage(image,at,null);
        setSize( (int) (image.getWidth(test) *.35) , (int) (image.getHeight(test)*.35)   );
        int width = getWidth();
        int height = getHeight();
       // System.out.println(width);
       // System.out.println(height);
        super.paintComponents(g);
    }

    public BufferedImage loadImage(String filePath){
        BufferedImage img = null;
        try{
            img = ImageIO.read(new File(filePath));
        } catch (Exception e){

        }
        return(img);
    }

}




