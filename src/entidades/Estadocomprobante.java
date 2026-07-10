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
@Table(name = "estadocomprobante")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "Estadocomprobante.findAll", query = "SELECT e FROM Estadocomprobante e"),
    @NamedQuery(name = "Estadocomprobante.findByIdEstadoComprobante", query = "SELECT e FROM Estadocomprobante e WHERE e.idEstadoComprobante = :idEstadoComprobante"),
    @NamedQuery(name = "Estadocomprobante.findByDescripcion", query = "SELECT e FROM Estadocomprobante e WHERE e.descripcion = :descripcion")})
public class Estadocomprobante implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "idEstadoComprobante")
    private Integer idEstadoComprobante;
    @Basic(optional = false)
    @Column(name = "descripcion")
    private String descripcion;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "idEstadoComprobante")
    private Collection<Comprobante> comprobanteCollection;

    public Estadocomprobante() {
    }

    public Estadocomprobante(Integer idEstadoComprobante) {
        this.idEstadoComprobante = idEstadoComprobante;
    }

    public Estadocomprobante(Integer idEstadoComprobante, String descripcion) {
        this.idEstadoComprobante = idEstadoComprobante;
        this.descripcion = descripcion;
    }

    public Integer getIdEstadoComprobante() {
        return idEstadoComprobante;
    }

    public void setIdEstadoComprobante(Integer idEstadoComprobante) {
        this.idEstadoComprobante = idEstadoComprobante;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    @XmlTransient
    public Collection<Comprobante> getComprobanteCollection() {
        return comprobanteCollection;
    }

    public void setComprobanteCollection(Collection<Comprobante> comprobanteCollection) {
        this.comprobanteCollection = comprobanteCollection;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idEstadoComprobante != null ? idEstadoComprobante.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof Estadocomprobante)) {
            return false;
        }
        Estadocomprobante other = (Estadocomprobante) object;
        if ((this.idEstadoComprobante == null && other.idEstadoComprobante != null) || (this.idEstadoComprobante != null && !this.idEstadoComprobante.equals(other.idEstadoComprobante))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "entidades.Estadocomprobante[ idEstadoComprobante=" + idEstadoComprobante + " ]";
    }
    
}
