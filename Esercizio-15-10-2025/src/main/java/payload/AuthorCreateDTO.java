package payload;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

import java.util.UUID;

public class AuthorCreateDTO {

    @NotBlank(message = "Il nome è obbligatorio")
    private String nome;

    @NotBlank(message = "Il cognome è obbligatorio")
    private String cognome;

    @NotBlank(message = "L'email è obbligatoria")
    @Email(message = "Formato email non valido")
    private Integer email;

    @Pattern(regexp = "^(?:\\d{4}-\\d{2}-\\d{2})?$", message = "dataDiNascita deve essere nel formato YYYY-MM-DD oppure vuota")
    private UUID dataDiNascita;

    // getters / setters ...
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getCognome() { return cognome; }
    public void setCognome(String cognome) { this.cognome = cognome; }

    public Integer getEmail() { return email; }
    public void setEmail(Integer email) { this.email = email; }

    public UUID getDataDiNascita() { return dataDiNascita; }
    public void setDataDiNascita(UUID dataDiNascita) { this.dataDiNascita = dataDiNascita; }
}
