package com.rideswift.Interfaces;

import com.formdev.flatlaf.extras.FlatSVGIcon;
import com.formdev.flatlaf.themes.FlatMacDarkLaf;
import com.rideswift.Connection.Database;
import com.rideswift.Constant.Colors;
import com.rideswift.Loggers.Loggers;
import com.rideswift.Util.AppIconUtil;
import java.awt.Color;
import java.awt.Image;
import java.awt.geom.RoundRectangle2D;
import javax.swing.ImageIcon;
import javax.swing.UIManager;

public class SplashScreen extends javax.swing.JFrame {

    static {
        UIManager.put("Component.arc", 20);
        UIManager.put("Component.borderColor", new Color(23, 23, 23));
        UIManager.put("Component.focusColor", new Color(23, 23, 23));
        UIManager.put("Component.focusWidth", 0);
        UIManager.put("Component.innerFocusWidth", 0);
        UIManager.put("ComboBox.buttonBackground", Colors.PRIMARAY);
        UIManager.put("ComboBox.buttonHoverBackground", Color.GRAY);
        UIManager.put("ComboBox.buttonPressedBackground", Color.LIGHT_GRAY);
    }

    private SplashScreen() {
        initComponents();
        init();
    }

    private void init() {
        
        AppIconUtil.applyIcon(this);
        setShape(new RoundRectangle2D.Double(0, 0, getWidth(), getHeight(), 40, 40));
        logoLabel.setIcon(new FlatSVGIcon("com/rideswift/Resources/Images/Logo.svg", 70, 50));
        ImageIcon icon = new ImageIcon(getClass()
                .getClassLoader()
                .getResource("com/rideswift/Resources/Images/MainImage.png"));
        Image image = icon
                .getImage()
                .getScaledInstance(mainVectorImage.getWidth(), 280, Image.SCALE_SMOOTH);
        mainVectorImage.setIcon(new ImageIcon(image));

        new Thread(new Runnable() {
            @Override
            public void run() {
                for (int i = 0; i <= 100; i++) {
                    loader.setValue(i);
                    loadCountShowLabel.setText(String.valueOf(i + "%"));
                    try {
                        if (i == 20) {
                            loaderLabel.setText("Starting system...");
                        } else if (i == 35) {
                            loaderLabel.setText("Connecting to Database...");
                            if (Database.getConnection() != null) {
                                loaderLabel.setText("Connected to Database...");
                            }
                        } else if (i == 55) {
                            loaderLabel.setText("Loading Report Engine...");
                            Thread.sleep(500);
                        } else if (i == 70) {
                            loaderLabel.setText("Loading Assets...");
                        } else if (i == 85) {
                            loaderLabel.setText("Finalizing Modules...");
                            Thread.sleep(500);
                        } else if (i >= 95) {
                            loaderLabel.setText("Launching App...");
                        }
                    } catch (InterruptedException e) {
                        Loggers.logger.info("An error occurred while initializing resources.");
                    }
                }
                new AuthenticateScreen().setVisible(true);
                SplashScreen.this.dispose();
            }
        }).start();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        background = new javax.swing.JPanel();
        jPanel1 = new javax.swing.JPanel();
        mainVectorImage = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        loaderLabel = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        jLabel12 = new javax.swing.JLabel();
        logoLabel = new javax.swing.JLabel();
        loader = new javax.swing.JProgressBar();
        loadCountShowLabel = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setUndecorated(true);
        setResizable(false);

        background.setBackground(new java.awt.Color(23, 23, 23));

        jPanel1.setBackground(new java.awt.Color(238, 64, 59));

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(mainVectorImage, javax.swing.GroupLayout.DEFAULT_SIZE, 417, Short.MAX_VALUE)
                .addContainerGap())
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(68, 68, 68)
                .addComponent(mainVectorImage, javax.swing.GroupLayout.PREFERRED_SIZE, 355, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(77, Short.MAX_VALUE))
        );

        jLabel9.setFont(new java.awt.Font("Inter 24pt SemiBold", 0, 18)); // NOI18N
        jLabel9.setForeground(new java.awt.Color(255, 255, 255));
        jLabel9.setText("<html><b>Welcome to RideSwift – Your Trusted Ride Partner</b></html>");

        loaderLabel.setFont(new java.awt.Font("Inter 18pt", 0, 14)); // NOI18N
        loaderLabel.setText("<html> <b>Loading....</b> </html>");

        jLabel11.setFont(new java.awt.Font("Inter 18pt", 0, 11)); // NOI18N
        jLabel11.setForeground(new java.awt.Color(124, 123, 123));
        jLabel11.setText("<html> <div> Version 1.0.0 <br /> © 2025 RideSwift. All rights reserved. <br /> Your journey starts here. <br /> </div> </html>");

        jLabel12.setFont(new java.awt.Font("Inter 18pt", 0, 14)); // NOI18N
        jLabel12.setForeground(new java.awt.Color(184, 180, 180));
        jLabel12.setText("<html> Welcome to <b>RideSwift</b> – your smart solution for fast, secure, and affordable vehicle rentals. Access real-time vehicle availability and enjoy a seamless booking experience built for speed, simplicity, and satisfaction. </html>");

        loader.setForeground(new java.awt.Color(255, 255, 255));

        loadCountShowLabel.setFont(new java.awt.Font("Inter 18pt Medium", 0, 14)); // NOI18N
        loadCountShowLabel.setText("0%");

        javax.swing.GroupLayout backgroundLayout = new javax.swing.GroupLayout(background);
        background.setLayout(backgroundLayout);
        backgroundLayout.setHorizontalGroup(
            backgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(backgroundLayout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(backgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel12, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
                    .addGroup(backgroundLayout.createSequentialGroup()
                        .addGroup(backgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel9, javax.swing.GroupLayout.PREFERRED_SIZE, 363, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel11, javax.swing.GroupLayout.PREFERRED_SIZE, 306, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(logoLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 85, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(backgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                .addGroup(backgroundLayout.createSequentialGroup()
                                    .addComponent(loaderLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 182, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(loadCountShowLabel))
                                .addComponent(loader, javax.swing.GroupLayout.PREFERRED_SIZE, 354, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGap(0, 34, Short.MAX_VALUE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
        );
        backgroundLayout.setVerticalGroup(
            backgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(backgroundLayout.createSequentialGroup()
                .addGap(24, 24, 24)
                .addComponent(logoLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 80, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel9, javax.swing.GroupLayout.PREFERRED_SIZE, 49, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel12, javax.swing.GroupLayout.PREFERRED_SIZE, 98, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(backgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                    .addComponent(loadCountShowLabel)
                    .addComponent(loaderLabel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(loader, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jLabel11, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(49, 49, 49))
            .addComponent(jPanel1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(background, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(background, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    public static void main(String args[]) {
        FlatMacDarkLaf.setup();
        java.awt.EventQueue.invokeLater(() -> new SplashScreen().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel background;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JLabel loadCountShowLabel;
    private javax.swing.JProgressBar loader;
    private javax.swing.JLabel loaderLabel;
    private javax.swing.JLabel logoLabel;
    private javax.swing.JLabel mainVectorImage;
    // End of variables declaration//GEN-END:variables
}
