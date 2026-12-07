package org.enspd.armurerie.dsl;

import java.io.IOException;
import java.util.Collections;

import org.eclipse.emf.common.util.URI;
import org.eclipse.emf.ecore.resource.Resource;
import org.eclipse.emf.ecore.resource.ResourceSet;
import org.eclipse.emf.ecore.util.EcoreUtil;
import org.eclipse.emf.ecore.xmi.impl.XMIResourceFactoryImpl;
import org.eclipse.xtext.resource.XtextResourceSet;

import com.google.inject.Injector;

import armurerie.ArmureriePackage;

public class ArmToXmiConverter {

    public static void main(String[] args) throws IOException {
        // 1. Initialiser Xtext et enregistrer le métamodèle PIM + XMI
        Injector injector = new ArmurerieDslStandaloneSetup().createInjectorAndDoEMFRegistration();
        Resource.Factory.Registry.INSTANCE.getExtensionToFactoryMap()
            .put("xmi", new XMIResourceFactoryImpl());

        XtextResourceSet resourceSet = injector.getInstance(XtextResourceSet.class);
        resourceSet.getPackageRegistry().put(ArmureriePackage.eNS_URI, ArmureriePackage.eINSTANCE);

        // 2. Charger le fichier DSL (.arm)
        String inputArm = args.length > 0 ? args[0] : "models/mon_catalogue.arm";
        String outputXmi = args.length > 1 ? args[1] : "../org.enspd.armurerie.atl/models/from_dsl.xmi";

        Resource armResource = resourceSet.getResource(URI.createFileURI(inputArm), true);
        EcoreUtil.resolveAll(armResource);

        // 3. Exporter en XMI pour ATL
        ResourceSet xmiSet = new XtextResourceSet();
        xmiSet.getPackageRegistry().put(ArmureriePackage.eNS_URI, ArmureriePackage.eINSTANCE);
        Resource xmiResource = xmiSet.createResource(URI.createFileURI(outputXmi));
        xmiResource.getContents().addAll(EcoreUtil.copyAll(armResource.getContents()));
        xmiResource.save(Collections.EMPTY_MAP);

        System.out.println("Conversion réussie : " + outputXmi);
    }
}