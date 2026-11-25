package algaworks.curso.model;

import jakarta.annotation.Generated;
import jakarta.persistence.metamodel.EntityType;
import jakarta.persistence.metamodel.ListAttribute;
import jakarta.persistence.metamodel.SingularAttribute;
import jakarta.persistence.metamodel.StaticMetamodel;

/**
 * Static metamodel for {@link algaworks.curso.model.Usuario}
 **/
@StaticMetamodel(Usuario.class)
@Generated("org.hibernate.processor.HibernateProcessor")
public abstract class Usuario_ {

	
	/**
	 * @see #codigo
	 **/
	public static final String CODIGO = "codigo";
	
	/**
	 * @see #nome
	 **/
	public static final String NOME = "nome";
	
	/**
	 * @see #email
	 **/
	public static final String EMAIL = "email";
	
	/**
	 * @see #senha
	 **/
	public static final String SENHA = "senha";
	
	/**
	 * @see #permissoes
	 **/
	public static final String PERMISSOES = "permissoes";

	
	/**
	 * Static metamodel type for {@link algaworks.curso.model.Usuario}
	 **/
	public static volatile EntityType<Usuario> class_;
	
	/**
	 * Static metamodel for attribute {@link algaworks.curso.model.Usuario#codigo}
	 **/
	public static volatile SingularAttribute<Usuario, Long> codigo;
	
	/**
	 * Static metamodel for attribute {@link algaworks.curso.model.Usuario#nome}
	 **/
	public static volatile SingularAttribute<Usuario, String> nome;
	
	/**
	 * Static metamodel for attribute {@link algaworks.curso.model.Usuario#email}
	 **/
	public static volatile SingularAttribute<Usuario, String> email;
	
	/**
	 * Static metamodel for attribute {@link algaworks.curso.model.Usuario#senha}
	 **/
	public static volatile SingularAttribute<Usuario, String> senha;
	
	/**
	 * Static metamodel for attribute {@link algaworks.curso.model.Usuario#permissoes}
	 **/
	public static volatile ListAttribute<Usuario, Permissao> permissoes;

}

