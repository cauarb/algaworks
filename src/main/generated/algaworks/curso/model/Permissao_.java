package algaworks.curso.model;

import jakarta.annotation.Generated;
import jakarta.persistence.metamodel.EntityType;
import jakarta.persistence.metamodel.SingularAttribute;
import jakarta.persistence.metamodel.StaticMetamodel;

/**
 * Static metamodel for {@link algaworks.curso.model.Permissao}
 **/
@StaticMetamodel(Permissao.class)
@Generated("org.hibernate.processor.HibernateProcessor")
public abstract class Permissao_ {

	
	/**
	 * @see #codigo
	 **/
	public static final String CODIGO = "codigo";
	
	/**
	 * @see #descricao
	 **/
	public static final String DESCRICAO = "descricao";

	
	/**
	 * Static metamodel type for {@link algaworks.curso.model.Permissao}
	 **/
	public static volatile EntityType<Permissao> class_;
	
	/**
	 * Static metamodel for attribute {@link algaworks.curso.model.Permissao#codigo}
	 **/
	public static volatile SingularAttribute<Permissao, Long> codigo;
	
	/**
	 * Static metamodel for attribute {@link algaworks.curso.model.Permissao#descricao}
	 **/
	public static volatile SingularAttribute<Permissao, String> descricao;

}

