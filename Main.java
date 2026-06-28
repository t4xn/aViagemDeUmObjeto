

public class Main {
    public static void main(String[] args) {


        // Simulando fluxo
        // Request
        UsuarioRequestDTO dto = new UsuarioRequestDTO("Alisson", "alisson@email.com");

        // -> De formulario para entidade
        UsuarioEntity entity = UsuarioMapper.toEntity(dto);

        // Setando id Long
        entity.setId(1L);

        // Response
        UsuarioResponseDTO response = UsuarioMapper.toDTO(entity);

        
        System.out.println(dto);
        System.out.println(entity);
        System.out.println(response);

    }

}
