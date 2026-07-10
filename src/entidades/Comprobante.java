/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package entidades;

import java.io.Serializable;
import java.util.Date;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author Fa Barrera González
 */
@Entity
@Table(name = "comprobante")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "Comprobante.findAll", query = "SELECT c FROM Comprobante c"),
    @NamedQuery(name = "Comprobante.findByIdComprobante", query = "SELECT c FROM Comprobante c WHERE c.idComprobante = :idComprobante"),
    @NamedQuery(name = "Comprobante.findByIgv", query = "SELECT c FROM Comprobante c WHERE c.igv = :igv"),
    @NamedQuery(name = "Comprobante.findByCostoConsumo", query = "SELECT c FROM Comprobante c WHERE c.costoConsumo = :costoConsumo"),
    @NamedQuery(name = "Comprobante.findByCostoReserva", query = "SELECT c FROM Comprobante c WHERE c.costoReserva = :costoReserva"),
    @NamedQuery(name = "Comprobante.findByFechaEmision", query = "SELECT c FROM Comprobante c WHERE c.fechaEmision = :fechaEmision"),
    @NamedQuery(name = "Comprobante.findByFechaPago", query = "SELECT c FROM Comprobante c WHERE c.fechaPago = :fechaPago")})
public class Comprobante implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "idComprobante")
    private Integer idComprobante;
    @Basic(optional = false)
    @Column(name = "igv")
    private double igv;
    @Basic(optional = false)
    @Column(name = "costoConsumo")
    private double costoConsumo;
    @Basic(optional = false)
    @Column(name = "costoReserva")
    private double costoReserva;
    @Basic(optional = false)
    @Column(name = "fechaEmision")
    @Temporal(TemporalType.DATE)
    private Date fechaEmision;
    @Basic(optional = false)
    @Column(name = "fechaPago")
    @Temporal(TemporalType.DATE)
    private Date fechaPago;
    @JoinColumn(name = "idEstadoComprobante", referencedColumnName = "idEstadoComprobante")
    @ManyToOne(optional = false)
    private Estadocomprobante idEstadoComprobante;
    @JoinColumn(name = "idReserva", referencedColumnName = "idReserva")
    @ManyToOne(optional = false)
    private Reserva idReserva;
    @JoinColumn(name = "idTipoComprobante", referencedColumnName = "idTipoComprobante")
    @ManyToOne(optional = false)
    private Tipocomprobante idTipoComprobante;

    public Comprobante() {
    }

    public Comprobante(Integer idComprobante) {
        this.idComprobante = idComprobante;
    }

    public Comprobante(Integer idComprobante, double igv, double costoConsumo, double costoReserva, Date fechaEmision, Date fechaPago) {
        this.idComprobante = idComprobante;
        this.igv = igv;
        this.costoConsumo = costoConsumo;
        this.costoReserva = costoReserva;
        this.fechaEmision = fechaEmision;
        this.fechaPago = fechaPago;
    }

    public Integer getIdComprobante() {
        return idComprobante;
    }

    public void setIdComprobante(Integer idComprobante) {
        this.idComprobante = idComprobante;
    }

    public double getIgv() {
        return igv;
    }

    public void setIgv(double igv) {
        this.igv = igv;
    }

    public double getCostoConsumo() {
        return costoConsumo;
    }

    public void setCostoConsumo(double costoConsumo) {
        this.costoConsumo = costoConsumo;
    }

    public double getCostoReserva() {
        return costoReserva;
    }

    public void setCostoReserva(double costoReserva) {
        this.costoReserva = costoReserva;
    }

    public Date getFechaEmision() {
        return fechaEmision;
    }

    public void setFechaEmision(Date fechaEmision) {
        this.fechaEmision = fechaEmision;
    }

    public Date getFechaPago() {
        return fechaPago;
    }

    public void setFechaPago(Date fechaPago) {
        this.fechaPago = fechaPago;
    }

    public Estadocomprobante getIdEstadoComprobante() {
        return idEstadoComprobante;
    }

    public void setIdEstadoComprobante(Estadocomprobante idEstadoComprobante) {
        this.idEstadoComprobante = idEstadoComprobante;
    }

    public Reserva getIdReserva() {
        return idReserva;
    }

    public void setIdReserva(Reserva idReserva) {
        this.idReserva = idReserva;
    }

    public Tipocomprobante getIdTipoComprobante() {
        return idTipoComprobante;
    }

    public void setIdTipoComprobante(Tipocomprobante idTipoComprobante) {
        this.idTipoComprobante = idTipoComprobante;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idComprobante != null ? idComprobante.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof Comprobante)) {
            return false;
        }
        Comprobante other = (Comprobante) object;
        if ((this.idComprobante == null && other.idComprobante != null) || (this.idComprobante != null && !this.idComprobante.equals(other.idComprobante))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "entidades.Comprobante[ idComprobante=" + idComprobante + " ]";
    }
    
}
