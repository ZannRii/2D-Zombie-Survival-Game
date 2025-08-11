package com.daddy_support.zombie_survival.game_screen_template;

import com.daddy_support.zombie_survival.game_screen_template.helper.RenderCallBack;

import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;

public class DSPanel extends JPanel {

    private RenderCallBack renderCallBack;
    private BufferedImage bufferedImage;

    public DSPanel(int width, int height){
        setPreferredSize(new Dimension(width, height));
        setDoubleBuffered(true);
    }

    public void createBuffer(){
        bufferedImage = new BufferedImage(getWidth(),getHeight(),BufferedImage.TYPE_4BYTE_ABGR);
    }

    public void setRenderCallBack(RenderCallBack renderCallBack) {
        this.renderCallBack = renderCallBack;
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
       if (bufferedImage != null) {
           Graphics2D graphics2D = bufferedImage.createGraphics();
           graphics2D.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
           graphics2D.clearRect(0,0, getWidth(), getHeight());

           if(renderCallBack != null) {
               renderCallBack.render(graphics2D);
           }

           graphics2D.dispose();
           g.drawImage(bufferedImage, 0, 0, null);
       }
    }
}
