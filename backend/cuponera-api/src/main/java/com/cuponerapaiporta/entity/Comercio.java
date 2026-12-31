package com.cuponerapaiporta.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table (name = "comercio")
public class Comercio {
    @Id
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private int id;

    @Column (name = "wp_id", nullable = false, unique = true)
    private Long wpId;

    @Column (name = "titulo_wp", nullable = false, length = 255)
    private String tituloWp;

    @Column (name = "nombre_comercial", nullable = false, length = 255)
    private String nombreComercial;

    @Column (name = "tipo_de_via", nullable = false, length = 50)
    private String tipoDeVia;

    @Column (name = "direccion", nullable = false, length = 255)
    private String direccion;

    @Column (name = "numero", nullable = false, length = 20)
    private String numero;

    @Column (name = "piso", nullable = true, length = 20)
    private String piso;

    @Column (name = "puerta", nullable = true, length = 20)
    private String puerta;

    @Column (name = "municipio", nullable = false, length = 100)
    private String municipio;

    @Column (name = "codigo_postal", nullable = false, length = 10)
    private String codigoPostal;

    @Column (name = "provincia", nullable = false, length = 100)
    private String provincia;

    @Column (name = "telefono_1", nullable = false, length = 25)
    private String telefono1;

    @Column (name = "telefono_2", nullable = true, length = 25)
    private String telefono2;

    @Column (name = "whatsapp", nullable = true, length = 25)
    private String whatsapp;

    @Column (name = "web", nullable = false, length = 500)
    private String web;

    @Column (name = "descripcion_comercio", nullable = false)
    private String descripcionComercio;

    @Column (name = "horario", nullable = false)
    private String horario;

    @Column (name = "accesibilidades", nullable = true)
    private String accesibilidades;

    @Column (name = "latitud", nullable = true, precision = 10, scale = 8)
    private BigDecimal latitud;

    @Column (name = "longitud", nullable = true, precision = 10, scale = 8)
    private BigDecimal longitud;

    @Column(name = "fecha_creacion", insertable = false, updatable = false)
    private LocalDateTime fechaCreacion;

    @Column(name = "fecha_actualizacion", insertable = false, updatable = false)
    private LocalDateTime fechaActualizacion;

    public int getId() {
        return id;
    }

    public Long getWpId() {
        return wpId;
    }

    public void setWpId(Long wpId) {
        this.wpId = wpId;
    }

    public String getTituloWp() {
        return tituloWp;
    }

    public void setTituloWp(String tituloWp) {
        this.tituloWp = tituloWp;
    }

    public String getNombreComercial() {
        return nombreComercial;
    }

    public void setNombreComercial(String nombreComercial) {
        this.nombreComercial = nombreComercial;
    }

    public String getTipoDeVia() {
        return tipoDeVia;
    }

    public void setTipoDeVia(String tipoDeVia) {
        this.tipoDeVia = tipoDeVia;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    public String getPiso() {
        return piso;
    }

    public void setPiso(String piso) {
        this.piso = piso;
    }

    public String getPuerta() {
        return puerta;
    }

    public void setPuerta(String puerta) {
        this.puerta = puerta;
    }

    public String getMunicipio() {
        return municipio;
    }

    public void setMunicipio(String municipio) {
        this.municipio = municipio;
    }

    public String getCodigoPostal() {
        return codigoPostal;
    }

    public void setCodigoPostal(String codigoPostal) {
        this.codigoPostal = codigoPostal;
    }

    public String getProvincia() {
        return provincia;
    }

    public void setProvincia(String provincia) {
        this.provincia = provincia;
    }

    public String getTelefono1() {
        return telefono1;
    }

    public void setTelefono1(String telefono1) {
        this.telefono1 = telefono1;
    }

    public String getTelefono2() {
        return telefono2;
    }

    public void setTelefono2(String telefono2) {
        this.telefono2 = telefono2;
    }

    public String getWhatsapp() {
        return whatsapp;
    }

    public void setWhatsapp(String whatsapp) {
        this.whatsapp = whatsapp;
    }

    public String getWeb() {
        return web;
    }

    public void setWeb(String web) {
        this.web = web;
    }

    public String getDescripcionComercio() {
        return descripcionComercio;
    }

    public void setDescripcionComercio(String descripcionComercio) {
        this.descripcionComercio = descripcionComercio;
    }

    public String getHorario() {
        return horario;
    }

    public void setHorario(String horario) {
        this.horario = horario;
    }

    public String getAccesibilidades() {
        return accesibilidades;
    }

    public void setAccesibilidades(String accesibilidades) {
        this.accesibilidades = accesibilidades;
    }

    public BigDecimal getLatitud() {
        return latitud;
    }

    public void setLatitud(BigDecimal latitud) {
        this.latitud = latitud;
    }

    public BigDecimal getLongitud() {
        return longitud;
    }

    public void setLongitud(BigDecimal longitud) {
        this.longitud = longitud;
    }

    public Comercio() {
    }

    public Comercio(Long wpId, String tituloWp, String nombreComercial, String tipoDeVia, String direccion,
            String numero, String piso, String puerta, String municipio, String codigoPostal, String provincia,
            String telefono1, String telefono2, String whatsapp, String web, String descripcionComercio,
            String horario, String accesibilidades, BigDecimal latitud, BigDecimal longitud) {
        this.wpId = wpId;
        this.tituloWp = tituloWp;
        this.nombreComercial = nombreComercial;
        this.tipoDeVia = tipoDeVia;
        this.direccion = direccion;
        this.numero = numero;
        this.piso = piso;
        this.puerta = puerta;
        this.municipio = municipio;
        this.codigoPostal = codigoPostal;
        this.provincia = provincia;
        this.telefono1 = telefono1;
        this.telefono2 = telefono2;
        this.whatsapp = whatsapp;
        this.web = web;
        this.descripcionComercio = descripcionComercio;
        this.horario = horario;
        this.accesibilidades = accesibilidades;
        this.latitud = latitud;
        this.longitud = longitud;
    }

}
