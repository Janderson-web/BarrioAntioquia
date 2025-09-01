package org.example.modelos;

public class Personaje {
    //LISTA DE ATRIBUTOS
    private String nombre;
    private String fotografia;
    private String descripcion;
    private Integer salud;
    private Integer poderAtaque;
    private Integer defensa;
    private String mensajeFatality;
    private Boolean esVillano;

    public Personaje() {

    }

    public Personaje(String nombre, String fotografia, String descripcion, Integer salud, Integer poderAtaque, Integer defensa, String mensajeFatality, Boolean esVillano) {
        this.nombre = nombre;
        this.fotografia = fotografia;
        this.descripcion = descripcion;
        this.salud = salud;
        this.poderAtaque = poderAtaque;
        this.defensa = defensa;
        this.mensajeFatality = mensajeFatality;
        this.esVillano = esVillano;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getFotografia() {
        return fotografia;
    }

    public void setFotografia(String fotografia) {
        this.fotografia = fotografia;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public Integer getSalud() {
        return salud;
    }

    public void setSalud(Integer salud) {
        this.salud = salud;
    }

    public Integer getPoderAtaque() {
        return poderAtaque;
    }

    public void setPoderAtaque(Integer poderAtaque) {
        this.poderAtaque = poderAtaque;
    }

    public Integer getDefensa() {
        return defensa;
    }

    public void setDefensa(Integer defensa) {
        this.defensa = defensa;
    }

    public String getMensajeFatality() {
        return mensajeFatality;
    }

    public void setMensajeFatality(String mensajeFatality) {
        this.mensajeFatality = mensajeFatality;
    }

    public Boolean getEsVillano() {
        return esVillano;
    }

    public void setEsVillano(Boolean esVillano) {
        this.esVillano = esVillano;
    }
}
