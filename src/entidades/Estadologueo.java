/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package entidades;

import java.io.Serializable;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author Fa Barrera González
 */
@Entity
@Table(name = "estadologueo")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "Estadologueo.findAll", query = "SELECT e FROM Estadologueo e"),
    @NamedQuery(name = "Estadologueo.findByIdEstadoLogueo", query = "SELECT e FROM Estadologueo e WHERE e.idEstadoLogueo = :idEstadoLogueo"),
    @NamedQuery(name = "Estadologueo.findByDescripcion", query = "SELECT e FROM Estadologueo e WHERE e.descripcion = :descripcion")})
public class Estadologueo implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "idEstadoLogueo")
    private Integer idEstadoLogueo;
    @Basic(optional = false)
    @Column(name = "descripcion")
    private String descripcion;

    public Estadologueo() {
    }

    public Estadologueo(Integer idEstadoLogueo) {
        this.idEstadoLogueo = idEstadoLogueo;
    }

    public Estadologueo(Integer idEstadoLogueo, String descripcion) {
        this.idEstadoLogueo = idEstadoLogueo;
        this.descripcion = descripcion;
    }

    public Integer getIdEstadoLogueo() {
        return idEstadoLogueo;
    }

    public void setIdEstadoLogueo(Integer idEstadoLogueo) {
        this.idEstadoLogueo = idEstadoLogueo;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idEstadoLogueo != null ? idEstadoLogueo.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof Estadologueo)) {
            return false;
        }
        Estadologueo other = (Estadologueo) object;
        if ((this.idEstadoLogueo == null && other.idEstadoLogueo != null) || (this.idEstadoLogueo != null && !this.idEstadoLogueo.equals(other.idEstadoLogueo))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "entidades.Estadologueo[ idEstadoLogueo=" + idEstadoLogueo + " ]";
    }
    
}
