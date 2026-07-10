/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package controladores;

import javax.swing.JDesktopPane;
import javax.swing.JInternalFrame;

/**
 *
 * @author Fa Barrera González
 */
public class ControladorVentanaPrincipal {

    public ControladorVentanaPrincipal() {
    }
    
    public void centrarJInternalFrame(JDesktopPane desktop, JInternalFrame internalFrame) {
        int x = (desktop.getWidth() / 2) - (internalFrame.getWidth() / 2);
        int y = (desktop.getHeight() / 2) - (internalFrame.getHeight() / 2);
        if (internalFrame.isShowing()) {
            internalFrame.setLocation(x, y);
        } else {
            desktop.add(internalFrame);
            internalFrame.setLocation(x, y);
            internalFrame.show();
        }
    }
}
