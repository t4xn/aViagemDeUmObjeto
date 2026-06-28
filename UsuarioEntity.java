public class UsuarioEntity {
    
    private Long id;
    private String nome;
    private String email;
    private boolean admnistrador;


    public UsuarioEntity() {

    }


    public Long getId() {
        return id;
    }


    public void setId(Long id) {
        this.id = id;
    }


    public String getNome() {
        return nome;
    }


    public void setNome(String nome) {
        this.nome = nome;
    }


    public String getEmail() {
        return email;
    }


    public void setEmail(String email) {
        this.email = email;
    }


    public boolean isAdmnistrador() {
        return admnistrador;
    }


    public void setAdmnistrador(boolean admnistrador) {
        this.admnistrador = admnistrador;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("UsuarioEntity{");
        sb.append("id=").append(id);
        sb.append(", nome=").append(nome);
        sb.append(", email=").append(email);
        sb.append(", admnistrador=").append(admnistrador);
        sb.append('}');
        return sb.toString();
    }

    
}
