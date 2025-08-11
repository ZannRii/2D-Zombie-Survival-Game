package com.daddy_support.zombie_survival.game_screen_template;

import com.daddy_support.zombie_survival.GameWorld;
import com.daddy_support.zombie_survival.game_screen_template.helper.RenderCallBack;
import com.daddy_support.zombie_survival.game_screen_template.helper.UpdateCallBack;
import com.daddy_support.zombie_survival.listeners.KeyListener;
import com.daddy_support.zombie_survival.listeners.MouseListener;

public class DSGameScreen {

    private DSRenderFrame gameFrame;
    private DSPanel gamePanel;
    private GlobalGameLoop globalGameLoop;
    private GameWorld gameWorld;

    public DSGameScreen(String title, int width, int height, boolean isResizable, GameWorld gameWorld) {
         this.gameWorld = gameWorld;
         KeyListener keyListener = new KeyListener(this.gameWorld);
         MouseListener mouseListener = new MouseListener(this.gameWorld);
         //TODO: mouse listener
         //TODO: keyboard listener
         gamePanel = new DSPanel(width, height);
         gamePanel.addKeyListener(keyListener);
         gamePanel.addMouseListener(mouseListener);
         gamePanel.addMouseMotionListener(mouseListener);
         gameFrame = new DSRenderFrame(gamePanel, title, isResizable);
         gamePanel.setFocusable(true);// GameFrame --> GamePanel <-- User Input
        globalGameLoop = new GlobalGameLoop(gamePanel);
    }

    public void setGameCallBacks(UpdateCallBack gameUpdateCallBack, RenderCallBack renderCallBack) {
        globalGameLoop.setUpdateCallBack(gameUpdateCallBack);
        gamePanel.setRenderCallBack(renderCallBack);
    }

    public void startGame() {
        gamePanel.createBuffer();
        globalGameLoop.start();
        gameFrame.show();
    }
}
