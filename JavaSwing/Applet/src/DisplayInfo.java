import java.applet.*;
import java.awt.*;

public class DisplayInfo extends Applet {

    public void paint(Graphics g){
        g.drawString("Name: Johne Doe",20,30);
        g.drawString("Location: Tillotama-7",20,50);
        g.drawString("EstD: J445",20,70);
    }

}
