package com.edutech.cl.edutech.model;


public class Tutor {

    private Integer id;
    private String nombre;
    private String apellido;
    private String especialidad;
    private String email;
    public Tutor() {
    }

    public Tutor(Integer id, String nombre) {
        this.id = id;
        this.nombre = nombre;
    }
// Getters y Setters

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public String getEspecialidad() {
        return especialidad;
    }

    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}


