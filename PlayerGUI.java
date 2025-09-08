import javax.swing.*;
import javax.swing.text.LabelView;
import java.awt.*;
import java.awt.geom.AffineTransform;
import java.awt.image.BufferedImage;


public class PlayerGUI extends JPanel {
    int rotation;

    public int getRotation() {
        return rotation;
    }

    public Graphics2D g2d;

    public void setRotation(int rotation) {
        this.rotation = rotation;
    }


    // @Override
    //public void paintComponents(Graphics g) {
    //   super.paintComponents(g2d);
    //}

    //@Override
    //public void paintChildren(Graphics g) {
    //  super.paintChildren(g2d);
    //}

    @Override
    public void paintComponent(Graphics g) {
       // System.out.println("paimnting");
        Graphics2D g2d = (Graphics2D) g;
        int w2 = getWidth() / 2;
        int h2 = getHeight() / 2;
        g2d.rotate(Math.toRadians(rotation), w2, h2);
        super.paintComponent(g);
    }
}

/*
        //super.paintComponent(g);
        AffineTransform at = new AffineTransform();
        int width = getWidth();
        int height = getHeight();
        at.rotate(Math.toRadians(rotation),width/2,height/2);
        System.out.println("hi");
        g2d = (Graphics2D) g.create();
        g2d.transform(at);

        super.paintComponents(g2d);
        System.out.println("hi 2");

 */


  //  }
//}







/*
public class PlayerGUI extends JPanel {
    @Override
    public void paintComponent(Graphics g) {
        Graphics2D g2d = (Graphics2D) g;
        int w2 = getWidth() / 2;
        int h2 = getHeight() / 2;
        g2d.rotate(-Math.PI / 2, w2, h2);

        Graphics test = getComponentGraphics(g);

        super.paintComponent(g);
    }
}

 */

