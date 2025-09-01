package org.example;

public class Inventario {

    private String nombre;
    private String descipcion;
    private Integer poderAtaque;
    private Integer poderDefensa;
    private String fotografia;
    private Boolean seDebeComprar;

    public Inventario() {

    }

    public Inventario(String nombre, String descipcion, Integer poderAtaque, Integer poderDefensa, String fotografia, Boolean seDebeComprar) {
        this.nombre = nombre;
        this.descipcion = descipcion;
        this.poderAtaque = poderAtaque;
        this.poderDefensa = poderDefensa;
        this.fotografia = fotografia;
        this.seDebeComprar = seDebeComprar;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDescipcion() {
        return descipcion;
    }

    public void setDescipcion(String descipcion) {
        this.descipcion = descipcion;
    }

    public Integer getPoderAtaque() {
        return poderAtaque;
    }

    public void setPoderAtaque(Integer poderAtaque) {
        this.poderAtaque = poderAtaque;
    }

    public Integer getPoderDefensa() {
        return poderDefensa;
    }

    public void setPoderDefensa(Integer poderDefensa) {
        this.poderDefensa = poderDefensa;
    }

    public String getFotografia() {
        return fotografia;
    }

    public void setFotografia(String fotografia) {
        this.fotografia = fotografia;
    }

    public Boolean getSeDebeComprar() {
        return seDebeComprar;
    }

    public void setSeDebeComprar(Boolean seDebeComprar) {
        this.seDebeComprar = seDebeComprar;
    }
}
