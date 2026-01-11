package src.app;

import java.time.LocalDate;

public class Cliente {
    private int id;
    private String nombre;
    private String email;
    private String tipo;
    private LocalDate fechaAlta;
    private boolean activo;

    public Cliente(String nombre, String email, String tipo, LocalDate fechaAlta, boolean activo) {
        this.nombre = nombre;
        this.email = email;
        this.tipo = tipo;
        this.fechaAlta = fechaAlta;
        this.activo = activo;
    }

    public Cliente(int id, String nombre, String email, String tipo, LocalDate fechaAlta, boolean activo) {
        this.id = id;
        this.nombre = nombre;
        this.email = email;
        this.tipo = tipo;
        this.fechaAlta = fechaAlta;
        this.activo = activo;
    }

    // Гетеры
    public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public String getEmail() {
        return email;
    }

    public String getTipo() {
        return tipo;
    }

    public LocalDate getFechaAlta() {
        return fechaAlta;
    }

    public boolean isActivo() {
        return activo;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public void setFechaAlta(LocalDate fechaAlta) {
        this.fechaAlta = fechaAlta;
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
    }
}

