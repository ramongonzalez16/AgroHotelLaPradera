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
@Table(name = "tiporeserva")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "Tiporeserva.findAll", query = "SELECT t FROM Tiporeserva t"),
    @NamedQuery(name = "Tiporeserva.findByIdTiporeserva", query = "SELECT t FROM Tiporeserva t WHERE t.idTiporeserva = :idTiporeserva"),
    @NamedQuery(name = "Tiporeserva.findByDescripcion", query = "SELECT t FROM Tiporeserva t WHERE t.descripcion = :descripcion")})
public class Tiporeserva implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "idTiporeserva")
    private Integer idTiporeserva;
    @Basic(optional = false)
    @Column(name = "descripcion")
    private String descripcion;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "idTipoReserva")
    private Collection<Reserva> reservaCollection;

    public Tiporeserva() {
    }

    public Tiporeserva(Integer idTiporeserva) {
        this.idTiporeserva = idTiporeserva;
    }

    public Tiporeserva(Integer idTiporeserva, String descripcion) {
        this.idTiporeserva = idTiporeserva;
        this.descripcion = descripcion;
    }

    public Integer getIdTiporeserva() {
        return idTiporeserva;
    }

    public void setIdTiporeserva(Integer idTiporeserva) {
        this.idTiporeserva = idTiporeserva;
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
        hash += (idTiporeserva != null ? idTiporeserva.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof Tiporeserva)) {
            return false;
        }
        Tiporeserva other = (Tiporeserva) object;
        if ((this.idTiporeserva == null && other.idTiporeserva != null) || (this.idTiporeserva != null && !this.idTiporeserva.equals(other.idTiporeserva))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "entidades.Tiporeserva[ idTiporeserva=" + idTiporeserva + " ]";
    }
    
}
