package com.yuraqwasi.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "cliente")
public class Cliente {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_cliente")
    private Integer idCliente;

    @NotBlank(message = "Ingrese nombres")
    @Size(max = 50,
          message = "Máximo 50 caracteres")
    private String nombres;

    @NotBlank(message = "Ingrese apellidos")
    @Size(max = 50,
          message = "Máximo 50 caracteres")
    private String apellidos;

    @NotBlank(message = "Ingrese el DNI")
    @Size(min = 8, max = 8,
          message = "El DNI debe tener 8 dígitos")
    private String dni;

    @NotBlank(message = "Ingrese teléfono")
    @Size(min = 9, max = 9,
          message = "El teléfono debe tener 9 dígitos")
    private String telefono;

    @NotBlank(message = "Ingrese el correo")
    @Email(message = "Correo inválido")
    private String correo;

    @NotBlank(message = "Ingrese la dirección")
    private String direccion;

    @NotBlank(message = "Seleccione estado")
    private String estado;

    public Cliente() {
    }

    public Integer getIdCliente() {
        return idCliente;
    }

    public void setIdCliente(Integer idCliente) {
        this.idCliente = idCliente;
    }

    public String getNombres() {
        return nombres;
    }

    public void setNombres(String nombres) {
        this.nombres = nombres;
    }

    public String getApellidos() {
        return apellidos;
    }

    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }

    public String getDni() {
        return dni;
    }

    public void setDni(String dni) {
        this.dni = dni;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }
}