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
@Table(name = "estadoreserva")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "Estadoreserva.findAll", query = "SELECT e FROM Estadoreserva e"),
    @NamedQuery(name = "Estadoreserva.findByIdEstadoreserva", query = "SELECT e FROM Estadoreserva e WHERE e.idEstadoreserva = :idEstadoreserva"),
    @NamedQuery(name = "Estadoreserva.findByDescripcion", query = "SELECT e FROM Estadoreserva e WHERE e.descripcion = :descripcion")})
public class Estadoreserva implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "idEstadoreserva")
    private Integer idEstadoreserva;
    @Basic(optional = false)
    @Column(name = "descripcion")
    private String descripcion;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "idEstadoReserva")
    private Collection<Reserva> reservaCollection;

    public Estadoreserva() {
    }

    public Estadoreserva(Integer idEstadoreserva) {
        this.idEstadoreserva = idEstadoreserva;
    }

    public Estadoreserva(Integer idEstadoreserva, String descripcion) {
        this.idEstadoreserva = idEstadoreserva;
        this.descripcion = descripcion;
    }

    public Integer getIdEstadoreserva() {
        return idEstadoreserva;
    }

    public void setIdEstadoreserva(Integer idEstadoreserva) {
        this.idEstadoreserva = idEstadoreserva;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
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
        hash += (idEstadoreserva != null ? idEstadoreserva.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof Estadoreserva)) {
            return false;
        }
        Estadoreserva other = (Estadoreserva) object;
        if ((this.idEstadoreserva == null && other.idEstadoreserva != null) || (this.idEstadoreserva != null && !this.idEstadoreserva.equals(other.idEstadoreserva))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "entidades.Estadoreserva[ idEstadoreserva=" + idEstadoreserva + " ]";
    }
    
}
