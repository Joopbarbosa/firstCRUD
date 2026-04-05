package com.joaobarbosa.primeiroCRUD.infrastructure.repository;

import com.joaobarbosa.primeiroCRUD.infrastructure.entity.Endereco;
import com.joaobarbosa.primeiroCRUD.infrastructure.entity.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EnderecoRepository extends JpaRepository<Endereco,Long>
{
}
