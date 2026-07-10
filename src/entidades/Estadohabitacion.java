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
@Table(name = "estadohabitacion")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "Estadohabitacion.findAll", query = "SELECT e FROM Estadohabitacion e"),
    @NamedQuery(name = "Estadohabitacion.findByIdEstadoHabitacion", query = "SELECT e FROM Estadohabitacion e WHERE e.idEstadoHabitacion = :idEstadoHabitacion"),
    @NamedQuery(name = "Estadohabitacion.findByDescripcion", query = "SELECT e FROM Estadohabitacion e WHERE e.descripcion = :descripcion")})
public class Estadohabitacion implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "idEstadoHabitacion")
    private Integer idEstadoHabitacion;
    @Basic(optional = false)
    @Column(name = "descripcion")
    private String descripcion;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "idEstadoHabitacion")
    private Collection<Habitacion> habitacionCollection;

    public Estadohabitacion() {
    }

    public Estadohabitacion(Integer idEstadoHabitacion) {
        this.idEstadoHabitacion = idEstadoHabitacion;
    }

    public Estadohabitacion(Integer idEstadoHabitacion, String descripcion) {
        this.idEstadoHabitacion = idEstadoHabitacion;
        this.descripcion = descripcion;
    }

    public Integer getIdEstadoHabitacion() {
        return idEstadoHabitacion;
    }

    public void setIdEstadoHabitacion(Integer idEstadoHabitacion) {
        this.idEstadoHabitacion = idEstadoHabitacion;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    @XmlTransient
    public Collection<Habitacion> getHabitacionCollection() {
        return habitacionCollection;
    }

    public void setHabitacionCollection(Collection<Habitacion> habitacionCollection) {
        this.habitacionCollection = habitacionCollection;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idEstadoHabitacion != null ? idEstadoHabitacion.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof Estadohabitacion)) {
            return false;
        }
        Estadohabitacion other = (Estadohabitacion) object;
        if ((this.idEstadoHabitacion == null && other.idEstadoHabitacion != null) || (this.idEstadoHabitacion != null && !this.idEstadoHabitacion.equals(other.idEstadoHabitacion))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "entidades.Estadohabitacion[ idEstadoHabitacion=" + idEstadoHabitacion + " ]";
    }
    
}
