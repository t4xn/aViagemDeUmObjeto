public class UsuarioMapper {
    
    public static UsuarioEntity toEntity(UsuarioRequestDTO dto) {

        UsuarioEntity entity = new UsuarioEntity();

        entity.setNome(dto.getNome());
        entity.setEmail(dto.getEmail());
        entity.setAdmnistrador(false);

        return entity;
    }

    public static UsuarioResponseDTO toDTO(UsuarioEntity entity) {

        UsuarioResponseDTO dto = new UsuarioResponseDTO();

        dto.setId(entity.getId());
        dto.setNome(entity.getNome());
        dto.setEmail(entity.getEmail());

        return dto;
   
    }
}
