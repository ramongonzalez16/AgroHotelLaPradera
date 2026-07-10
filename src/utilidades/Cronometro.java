/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package utilidades;
import java.util.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JLabel;


/**
 *
 * @author Fa Barrera González
 */
public class Cronometro implements ActionListener{
    //label en el que se mostrará los datos
    JLabel lb;
    /**
     * Constructor con parametros
     * @param lb Label en el que se mostrará los datos
     */
    public Cronometro (JLabel lb){
        this.lb=lb;
    }
    
    /**
     * Acción que va a realizar un hilo
     * @param evt 
     */
    @Override
    public void actionPerformed(ActionEvent evt){
        //se obtiene la fecha del compu
        GregorianCalendar tiempo= new GregorianCalendar();
        //se obtiene el am o pm
        String ampm="";
        if(tiempo.get(Calendar.AM_PM)==0){
            ampm="AM";
        }else{
            ampm="PM"; 
        }
        //se obtiene el dia de la semana y se pasa a cadena
        String diaSemana="";
        if(tiempo.get(Calendar.DAY_OF_WEEK)==1)diaSemana="Domingo";
        if(tiempo.get(Calendar.DAY_OF_WEEK)==2)diaSemana="Lunes";
        if(tiempo.get(Calendar.DAY_OF_WEEK)==3)diaSemana="Martes";
        if(tiempo.get(Calendar.DAY_OF_WEEK)==4)diaSemana="Miercoles";
        if(tiempo.get(Calendar.DAY_OF_WEEK)==5)diaSemana="Jueves";
        if(tiempo.get(Calendar.DAY_OF_WEEK)==6)diaSemana="Viernes";
        if(tiempo.get(Calendar.DAY_OF_WEEK)==7)diaSemana="Sabado";
        //se obtiene el mes del año y se pasa a cadena
        String mesLetras ="";
        if(tiempo.get(Calendar.MONTH)==0)mesLetras="Enero";
        if(tiempo.get(Calendar.MONTH)==1)mesLetras="Febero";
        if(tiempo.get(Calendar.MONTH)==2)mesLetras="Marzo";
        if(tiempo.get(Calendar.MONTH)==3)mesLetras="Abril";
        if(tiempo.get(Calendar.MONTH)==4)mesLetras="Mayo";
        if(tiempo.get(Calendar.MONTH)==5)mesLetras="Junio";
        if(tiempo.get(Calendar.MONTH)==6)mesLetras="Julio";
        if(tiempo.get(Calendar.MONTH)==7)mesLetras="Agosto";
        if(tiempo.get(Calendar.MONTH)==8)mesLetras="Septiembre";
        if(tiempo.get(Calendar.MONTH)==9)mesLetras="Octubre";
        if(tiempo.get(Calendar.MONTH)==10)mesLetras="Noviembre";
        if(tiempo.get(Calendar.MONTH)==11)mesLetras="Diciembre";
        //se obtiene el dia del mes y se pasa a cadena
        String dia = Integer.toString(tiempo.get(Calendar.DATE));
        //se obtiene el año y se pasa a cadena
        String annio = Integer.toString(tiempo.get(Calendar.YEAR));
        //se obtiene la hora y se pasa a cadena
        int hora=tiempo.get(Calendar.HOUR_OF_DAY);
        //se obtienen los minutos y se pasa a cadena
        int minuto=tiempo.get(Calendar.MINUTE);
        //se obtienen los segundos y se pasa a cadena
        int segundo=tiempo.get(Calendar.SECOND);
        //unimos todo  y lo asignamos al label
        lb.setText(diaSemana+" "+dia+" de "+mesLetras+" de "+annio+"; "
                + ""+hora+":"+minuto+":"+segundo+" "+ampm);
    }
}
