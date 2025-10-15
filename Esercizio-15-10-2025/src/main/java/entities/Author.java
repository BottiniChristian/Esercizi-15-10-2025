package entities;

import jakarta.persistence.*;
import java.util.UUID;

@Entity
@Table(name = "authors")
public class Author {

    @Id
    @Column(columnDefinition = "uuid")
    private UUID id;

    private String nome;
    private String cognome;
    @Column(unique = true)
    private String email;
    private String dataDiNascita;
    private String avatar;

    public Author() {
        this.id = UUID.randomUUID();
    }

    public Author(String nome, String cognome, String email, String dataDiNascita) {
        this();
        this.nome = nome;
        this.cognome = cognome;
        this.email = email;
        this.dataDiNascita = dataDiNascita;
        this.avatar = "https://ui-avatars.com/api/?name=" + (nome != null ? nome : "") + "+" + (cognome != null ? cognome : "");
    }

    // getters & setters
    public UUID getId() { return id; }
    public void setId(UUID id) { this.id = id; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getCognome() { return cognome; }
    public void setCognome(String cognome) { this.cognome = cognome; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getDataDiNascita() { return dataDiNascita; }
    public void setDataDiNascita(String dataDiNascita) { this.dataDiNascita = dataDiNascita; }

    public String getAvatar() { return avatar; }
    public void setAvatar(String avatar) { this.avatar = avatar; }
}

