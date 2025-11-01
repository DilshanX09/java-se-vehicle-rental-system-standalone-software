package com.rideswift.Util;

import java.awt.Image;
import java.net.URL;
import javax.swing.ImageIcon;
import javax.swing.JFrame;

public class AppIconUtil {

    private static Image image;

    static {
        try {
            URL iconPath = AppIconUtil.class
                    .getResource("/com/rideswift/Resources/Images/App-icon.png");
            ImageIcon icon = new ImageIcon(iconPath);
            AppIconUtil.image = icon.getImage();
        } catch (NullPointerException e) {
            System.out.println(e);
        }
    }

    public static void applyIcon(JFrame frame) {
        if (frame != null) {
            frame.setIconImage(image);
        }
    }
}
