/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package entidades;

import java.io.Serializable;
import java.util.Collection;
import javax.persistence.Basic;
import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.OneToMany;
import javax.persistence.Table;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlTransient;

/**
 *
 * @author Fa Barrera González
 */
@Entity
@Table(name = "habitacion")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "Habitacion.findAll", query = "SELECT h FROM Habitacion h"),
    @NamedQuery(name = "Habitacion.findByNumero", query = "SELECT h FROM Habitacion h WHERE h.numero = :numero"),
    @NamedQuery(name = "Habitacion.findByNombre", query = "SELECT h FROM Habitacion h WHERE h.nombre = :nombre"),
    @NamedQuery(name = "Habitacion.findByCaracteristicas", query = "SELECT h FROM Habitacion h WHERE h.caracteristicas = :caracteristicas"),
    @NamedQuery(name = "Habitacion.findByPrecioDiario", query = "SELECT h FROM Habitacion h WHERE h.precioDiario = :precioDiario"),
    @NamedQuery(name = "Habitacion.findByPrecioFraccion", query = "SELECT h FROM Habitacion h WHERE h.precioFraccion = :precioFraccion")})
public class Habitacion implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "numero")
    private Integer numero;
    @Basic(optional = false)
    @Column(name = "nombre")
    private String nombre;
    @Basic(optional = false)
    @Column(name = "caracteristicas")
    private String caracteristicas;
    @Basic(optional = false)
    @Column(name = "precioDiario")
    private double precioDiario;
    @Basic(optional = false)
    @Column(name = "precioFraccion")
    private double precioFraccion;
    @JoinColumn(name = "idTipoHabitacion", referencedColumnName = "idTipoHabitacion")
    @ManyToOne(optional = false)
    private Tipohabitacion idTipoHabitacion;
    @JoinColumn(name = "idEstadoHabitacion", referencedColumnName = "idEstadoHabitacion")
    @ManyToOne(optional = false)
    private Estadohabitacion idEstadoHabitacion;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "idHabitacion")
    private Collection<Reserva> reservaCollection;

    public Habitacion() {
    }

    public Habitacion(Integer numero) {
        this.numero = numero;
    }

    public Habitacion(Integer numero, String nombre, String caracteristicas, double precioDiario, double precioFraccion) {
        this.numero = numero;
        this.nombre = nombre;
        this.caracteristicas = caracteristicas;
        this.precioDiario = precioDiario;
        this.precioFraccion = precioFraccion;
    }

    public Integer getNumero() {
        return numero;
    }

    public void setNumero(Integer numero) {
        this.numero = numero;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCaracteristicas() {
        return caracteristicas;
    }

    public void setCaracteristicas(String caracteristicas) {
        this.caracteristicas = caracteristicas;
    }

    public double getPrecioDiario() {
        return precioDiario;
    }

    public void setPrecioDiario(double precioDiario) {
        this.precioDiario = precioDiario;
    }

    public double getPrecioFraccion() {
        return precioFraccion;
    }

    public void setPrecioFraccion(double precioFraccion) {
        this.precioFraccion = precioFraccion;
    }

    public Tipohabitacion getIdTipoHabitacion() {
        return idTipoHabitacion;
    }

    public void setIdTipoHabitacion(Tipohabitacion idTipoHabitacion) {
        this.idTipoHabitacion = idTipoHabitacion;
    }

    public Estadohabitacion getIdEstadoHabitacion() {
        return idEstadoHabitacion;
    }

    public void setIdEstadoHabitacion(Estadohabitacion idEstadoHabitacion) {
        this.idEstadoHabitacion = idEstadoHabitacion;
    }

    @XmlTransient
    public Collection<Reserva> getReservaCollection() {
        return reservaCollection;
    }

    public void setReservaCollection(Collection<Reserva> reservaCollection) {
        this.reservaCollection = reservaCollection;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (numero != null ? numero.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof Habitacion)) {
            return false;
        }
        Habitacion other = (Habitacion) object;
        if ((this.numero == null && other.numero != null) || (this.numero != null && !this.numero.equals(other.numero))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "entidades.Habitacion[ numero=" + numero + " ]";
    }
    
}
