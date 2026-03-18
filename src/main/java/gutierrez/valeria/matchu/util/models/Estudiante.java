/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gutierrez.valeria.matchu.util.models;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.OneToMany;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

/**
 *
 * @author valeria
 */
@Entity
public class Estudiante implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false, length = 100)
    private String nombre;

    @Column(name = "correo_institucional", unique = true, nullable = false, length = 250)
    private String correo;

    @Column(nullable = false, length = 20)
    private String password;

    @Column(nullable = false, length = 150)
    private String carrera;

    @Column(columnDefinition = "TEXT", nullable = false)
    private String descripcion;

    @ManyToMany(cascade = {CascadeType.PERSIST, CascadeType.MERGE})
    @JoinTable(
        name = "estudiante_hobbies",
        joinColumns = @JoinColumn(name = "estudiante_id"),
        inverseJoinColumns = @JoinColumn(name = "hobby_id")
    )
    private Set<Hobby> hobbies;
    
    @OneToMany(mappedBy = "emisor")
    private List<Mensaje> mensajesEnviados;
    
    @OneToMany(mappedBy = "emisor")
    private List<Interaccion> interaccionesEnviadas;

    @OneToMany(mappedBy = "receptor")
    private List<Interaccion> interaccionesRecibidas;
    
    @OneToMany(mappedBy = "estudiante1")
    private List<Matche> matchesComoEstudiante1;

    @OneToMany(mappedBy = "estudiante2")
    private List<Matche> matchesComoEstudiante2;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (id != null ? id.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof Estudiante)) {
            return false;
        }
        Estudiante other = (Estudiante) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "gutierrez.valeria.matchu.util.models.Estudiante[ id=" + id + " ]";
    }
    
}
