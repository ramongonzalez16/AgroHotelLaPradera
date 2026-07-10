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
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlTransient;

/**
 *
 * @author Fa Barrera González
 */
@Entity
@Table(name = "trabajador")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "Trabajador.findAll", query = "SELECT t FROM Trabajador t"),
    @NamedQuery(name = "Trabajador.findByIdPersona", query = "SELECT t FROM Trabajador t WHERE t.idPersona = :idPersona"),
    @NamedQuery(name = "Trabajador.findBySueldo", query = "SELECT t FROM Trabajador t WHERE t.sueldo = :sueldo"),
    @NamedQuery(name = "Trabajador.findByAcceso", query = "SELECT t FROM Trabajador t WHERE t.acceso = :acceso")})
public class Trabajador implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "idPersona")
    private Integer idPersona;
    @Basic(optional = false)
    @Column(name = "sueldo")
    private double sueldo;
    @Basic(optional = false)
    @Column(name = "acceso")
    private String acceso;
    @OneToOne(cascade = CascadeType.ALL, mappedBy = "trabajador")
    private Persona persona;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "idTrabajador")
    private Collection<Reserva> reservaCollection;

    public Trabajador() {
    }

    public Trabajador(Integer idPersona) {
        this.idPersona = idPersona;
    }

    public Trabajador(Integer idPersona, double sueldo, String acceso) {
        this.idPersona = idPersona;
        this.sueldo = sueldo;
        this.acceso = acceso;
    }

    public Integer getIdPersona() {
        return idPersona;
    }

    public void setIdPersona(Integer idPersona) {
        this.idPersona = idPersona;
    }

    public double getSueldo() {
        return sueldo;
    }

    public void setSueldo(double sueldo) {
        this.sueldo = sueldo;
    }

    public String getAcceso() {
        return acceso;
    }

    public void setAcceso(String acceso) {
        this.acceso = acceso;
    }

    public Persona getPersona() {
        return persona;
    }

    public void setPersona(Persona persona) {
        this.persona = persona;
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
        hash += (idPersona != null ? idPersona.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof Trabajador)) {
            return false;
        }
        Trabajador other = (Trabajador) object;
        if ((this.idPersona == null && other.idPersona != null) || (this.idPersona != null && !this.idPersona.equals(other.idPersona))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "entidades.Trabajador[ idPersona=" + idPersona + " ]";
    }
    
}
