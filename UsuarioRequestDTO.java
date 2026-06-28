

public class UsuarioRequestDTO {
    
    
    private String nome;
    private String email;


    public UsuarioRequestDTO() {
    }

    public UsuarioRequestDTO(String nome, String email) {
        this.nome = nome;
        this.email = email;
    }


    public String getNome() {
        return nome;
    }


    public String getEmail() {
        return email;
    }
    
}
