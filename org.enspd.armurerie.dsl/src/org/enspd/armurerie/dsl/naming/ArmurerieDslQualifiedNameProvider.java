package org.enspd.armurerie.dsl.naming;

import org.eclipse.xtext.naming.DefaultDeclarativeQualifiedNameProvider;
import org.eclipse.xtext.naming.QualifiedName;
import armurerie.Categorie;

public class ArmurerieDslQualifiedNameProvider extends DefaultDeclarativeQualifiedNameProvider {
	public QualifiedName qualifiedName(Categorie c) {
		return (c.getNom() != null && !c.getNom().isEmpty()) ? QualifiedName.create(c.getNom()) : null;
	}
}