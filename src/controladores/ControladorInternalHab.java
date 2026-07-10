/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package controladores;

import componentes.JPanelHabitacion;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JPanel;

/**
 *
 * @author Fa Barrera González
 */
public class ControladorInternalHab {
    private final List<JPanelHabitacion> paneles;
    private final int totalHabitaciones;
    public ControladorInternalHab() {
        paneles = new ArrayList<>();
        totalHabitaciones= 20;
    }

    public void inicializarHabitaciones(JPanel jPanelContenedor) {
         
        for (int i = 0; i < totalHabitaciones; i++) {
            JPanelHabitacion agregado = new JPanelHabitacion(i + 1);
            jPanelContenedor.add(agregado);
            paneles.add(agregado);
            jPanelContenedor.updateUI();
        }
    }
}
