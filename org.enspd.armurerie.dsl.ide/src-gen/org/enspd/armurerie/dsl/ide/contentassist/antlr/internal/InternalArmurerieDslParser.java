package org.enspd.armurerie.dsl.ide.contentassist.antlr.internal;

import java.io.InputStream;
import org.eclipse.xtext.*;
import org.eclipse.xtext.parser.*;
import org.eclipse.xtext.parser.impl.*;
import org.eclipse.emf.ecore.util.EcoreUtil;
import org.eclipse.emf.ecore.EObject;
import org.eclipse.xtext.parser.antlr.XtextTokenStream;
import org.eclipse.xtext.parser.antlr.XtextTokenStream.HiddenTokens;
import org.eclipse.xtext.ide.editor.contentassist.antlr.internal.AbstractInternalContentAssistParser;
import org.eclipse.xtext.ide.editor.contentassist.antlr.internal.DFA;
import org.enspd.armurerie.dsl.services.ArmurerieDslGrammarAccess;



import org.antlr.runtime.*;
import java.util.Stack;
import java.util.List;
import java.util.ArrayList;

@SuppressWarnings("all")
public class InternalArmurerieDslParser extends AbstractInternalContentAssistParser {
    public static final String[] tokenNames = new String[] {
        "<invalid>", "<EOR>", "<DOWN>", "<UP>", "RULE_INT", "RULE_STRING", "RULE_ID", "RULE_ML_COMMENT", "RULE_SL_COMMENT", "RULE_WS", "RULE_ANY_OTHER", "'GLTF'", "'GLB'", "'OBJ'", "'catalogue'", "'{'", "'}'", "'categorie'", "'description'", "'arme'", "'calibre'", "'fabricant'", "'pays'", "'composant'", "'materiau'", "'poids'", "'g'", "'modele3D'", "'format'", "'echelle'", "'position'", "'('", "','", "')'", "'-'", "'.'"
    };
    public static final int RULE_STRING=5;
    public static final int RULE_SL_COMMENT=8;
    public static final int T__19=19;
    public static final int T__15=15;
    public static final int T__16=16;
    public static final int T__17=17;
    public static final int T__18=18;
    public static final int T__11=11;
    public static final int T__33=33;
    public static final int T__12=12;
    public static final int T__34=34;
    public static final int T__13=13;
    public static final int T__35=35;
    public static final int T__14=14;
    public static final int EOF=-1;
    public static final int T__30=30;
    public static final int T__31=31;
    public static final int T__32=32;
    public static final int RULE_ID=6;
    public static final int RULE_WS=9;
    public static final int RULE_ANY_OTHER=10;
    public static final int T__26=26;
    public static final int T__27=27;
    public static final int T__28=28;
    public static final int RULE_INT=4;
    public static final int T__29=29;
    public static final int T__22=22;
    public static final int RULE_ML_COMMENT=7;
    public static final int T__23=23;
    public static final int T__24=24;
    public static final int T__25=25;
    public static final int T__20=20;
    public static final int T__21=21;

    // delegates
    // delegators


        public InternalArmurerieDslParser(TokenStream input) {
            this(input, new RecognizerSharedState());
        }
        public InternalArmurerieDslParser(TokenStream input, RecognizerSharedState state) {
            super(input, state);
             
        }
        

    public String[] getTokenNames() { return InternalArmurerieDslParser.tokenNames; }
    public String getGrammarFileName() { return "InternalArmurerieDsl.g"; }


    	private ArmurerieDslGrammarAccess grammarAccess;

    	public void setGrammarAccess(ArmurerieDslGrammarAccess grammarAccess) {
    		this.grammarAccess = grammarAccess;
    	}

    	@Override
    	protected Grammar getGrammar() {
    		return grammarAccess.getGrammar();
    	}

    	@Override
    	protected String getValueForTokenName(String tokenName) {
    		return tokenName;
    	}



    // $ANTLR start "entryRuleCatalogue"
    // InternalArmurerieDsl.g:53:1: entryRuleCatalogue : ruleCatalogue EOF ;
    public final void entryRuleCatalogue() throws RecognitionException {
        try {
            // InternalArmurerieDsl.g:54:1: ( ruleCatalogue EOF )
            // InternalArmurerieDsl.g:55:1: ruleCatalogue EOF
            {
             before(grammarAccess.getCatalogueRule()); 
            pushFollow(FOLLOW_1);
            ruleCatalogue();

            state._fsp--;

             after(grammarAccess.getCatalogueRule()); 
            match(input,EOF,FOLLOW_2); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return ;
    }
    // $ANTLR end "entryRuleCatalogue"


    // $ANTLR start "ruleCatalogue"
    // InternalArmurerieDsl.g:62:1: ruleCatalogue : ( ( rule__Catalogue__Group__0 ) ) ;
    public final void ruleCatalogue() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalArmurerieDsl.g:66:2: ( ( ( rule__Catalogue__Group__0 ) ) )
            // InternalArmurerieDsl.g:67:2: ( ( rule__Catalogue__Group__0 ) )
            {
            // InternalArmurerieDsl.g:67:2: ( ( rule__Catalogue__Group__0 ) )
            // InternalArmurerieDsl.g:68:3: ( rule__Catalogue__Group__0 )
            {
             before(grammarAccess.getCatalogueAccess().getGroup()); 
            // InternalArmurerieDsl.g:69:3: ( rule__Catalogue__Group__0 )
            // InternalArmurerieDsl.g:69:4: rule__Catalogue__Group__0
            {
            pushFollow(FOLLOW_2);
            rule__Catalogue__Group__0();

            state._fsp--;


            }

             after(grammarAccess.getCatalogueAccess().getGroup()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleCatalogue"


    // $ANTLR start "entryRuleCategorie"
    // InternalArmurerieDsl.g:78:1: entryRuleCategorie : ruleCategorie EOF ;
    public final void entryRuleCategorie() throws RecognitionException {
        try {
            // InternalArmurerieDsl.g:79:1: ( ruleCategorie EOF )
            // InternalArmurerieDsl.g:80:1: ruleCategorie EOF
            {
             before(grammarAccess.getCategorieRule()); 
            pushFollow(FOLLOW_1);
            ruleCategorie();

            state._fsp--;

             after(grammarAccess.getCategorieRule()); 
            match(input,EOF,FOLLOW_2); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return ;
    }
    // $ANTLR end "entryRuleCategorie"


    // $ANTLR start "ruleCategorie"
    // InternalArmurerieDsl.g:87:1: ruleCategorie : ( ( rule__Categorie__Group__0 ) ) ;
    public final void ruleCategorie() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalArmurerieDsl.g:91:2: ( ( ( rule__Categorie__Group__0 ) ) )
            // InternalArmurerieDsl.g:92:2: ( ( rule__Categorie__Group__0 ) )
            {
            // InternalArmurerieDsl.g:92:2: ( ( rule__Categorie__Group__0 ) )
            // InternalArmurerieDsl.g:93:3: ( rule__Categorie__Group__0 )
            {
             before(grammarAccess.getCategorieAccess().getGroup()); 
            // InternalArmurerieDsl.g:94:3: ( rule__Categorie__Group__0 )
            // InternalArmurerieDsl.g:94:4: rule__Categorie__Group__0
            {
            pushFollow(FOLLOW_2);
            rule__Categorie__Group__0();

            state._fsp--;


            }

             after(grammarAccess.getCategorieAccess().getGroup()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleCategorie"


    // $ANTLR start "entryRuleArme"
    // InternalArmurerieDsl.g:103:1: entryRuleArme : ruleArme EOF ;
    public final void entryRuleArme() throws RecognitionException {
        try {
            // InternalArmurerieDsl.g:104:1: ( ruleArme EOF )
            // InternalArmurerieDsl.g:105:1: ruleArme EOF
            {
             before(grammarAccess.getArmeRule()); 
            pushFollow(FOLLOW_1);
            ruleArme();

            state._fsp--;

             after(grammarAccess.getArmeRule()); 
            match(input,EOF,FOLLOW_2); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return ;
    }
    // $ANTLR end "entryRuleArme"


    // $ANTLR start "ruleArme"
    // InternalArmurerieDsl.g:112:1: ruleArme : ( ( rule__Arme__Group__0 ) ) ;
    public final void ruleArme() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalArmurerieDsl.g:116:2: ( ( ( rule__Arme__Group__0 ) ) )
            // InternalArmurerieDsl.g:117:2: ( ( rule__Arme__Group__0 ) )
            {
            // InternalArmurerieDsl.g:117:2: ( ( rule__Arme__Group__0 ) )
            // InternalArmurerieDsl.g:118:3: ( rule__Arme__Group__0 )
            {
             before(grammarAccess.getArmeAccess().getGroup()); 
            // InternalArmurerieDsl.g:119:3: ( rule__Arme__Group__0 )
            // InternalArmurerieDsl.g:119:4: rule__Arme__Group__0
            {
            pushFollow(FOLLOW_2);
            rule__Arme__Group__0();

            state._fsp--;


            }

             after(grammarAccess.getArmeAccess().getGroup()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleArme"


    // $ANTLR start "entryRuleComposant"
    // InternalArmurerieDsl.g:128:1: entryRuleComposant : ruleComposant EOF ;
    public final void entryRuleComposant() throws RecognitionException {
        try {
            // InternalArmurerieDsl.g:129:1: ( ruleComposant EOF )
            // InternalArmurerieDsl.g:130:1: ruleComposant EOF
            {
             before(grammarAccess.getComposantRule()); 
            pushFollow(FOLLOW_1);
            ruleComposant();

            state._fsp--;

             after(grammarAccess.getComposantRule()); 
            match(input,EOF,FOLLOW_2); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return ;
    }
    // $ANTLR end "entryRuleComposant"


    // $ANTLR start "ruleComposant"
    // InternalArmurerieDsl.g:137:1: ruleComposant : ( ( rule__Composant__Group__0 ) ) ;
    public final void ruleComposant() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalArmurerieDsl.g:141:2: ( ( ( rule__Composant__Group__0 ) ) )
            // InternalArmurerieDsl.g:142:2: ( ( rule__Composant__Group__0 ) )
            {
            // InternalArmurerieDsl.g:142:2: ( ( rule__Composant__Group__0 ) )
            // InternalArmurerieDsl.g:143:3: ( rule__Composant__Group__0 )
            {
             before(grammarAccess.getComposantAccess().getGroup()); 
            // InternalArmurerieDsl.g:144:3: ( rule__Composant__Group__0 )
            // InternalArmurerieDsl.g:144:4: rule__Composant__Group__0
            {
            pushFollow(FOLLOW_2);
            rule__Composant__Group__0();

            state._fsp--;


            }

             after(grammarAccess.getComposantAccess().getGroup()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleComposant"


    // $ANTLR start "entryRuleModele3D"
    // InternalArmurerieDsl.g:153:1: entryRuleModele3D : ruleModele3D EOF ;
    public final void entryRuleModele3D() throws RecognitionException {
        try {
            // InternalArmurerieDsl.g:154:1: ( ruleModele3D EOF )
            // InternalArmurerieDsl.g:155:1: ruleModele3D EOF
            {
             before(grammarAccess.getModele3DRule()); 
            pushFollow(FOLLOW_1);
            ruleModele3D();

            state._fsp--;

             after(grammarAccess.getModele3DRule()); 
            match(input,EOF,FOLLOW_2); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return ;
    }
    // $ANTLR end "entryRuleModele3D"


    // $ANTLR start "ruleModele3D"
    // InternalArmurerieDsl.g:162:1: ruleModele3D : ( ( rule__Modele3D__Group__0 ) ) ;
    public final void ruleModele3D() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalArmurerieDsl.g:166:2: ( ( ( rule__Modele3D__Group__0 ) ) )
            // InternalArmurerieDsl.g:167:2: ( ( rule__Modele3D__Group__0 ) )
            {
            // InternalArmurerieDsl.g:167:2: ( ( rule__Modele3D__Group__0 ) )
            // InternalArmurerieDsl.g:168:3: ( rule__Modele3D__Group__0 )
            {
             before(grammarAccess.getModele3DAccess().getGroup()); 
            // InternalArmurerieDsl.g:169:3: ( rule__Modele3D__Group__0 )
            // InternalArmurerieDsl.g:169:4: rule__Modele3D__Group__0
            {
            pushFollow(FOLLOW_2);
            rule__Modele3D__Group__0();

            state._fsp--;


            }

             after(grammarAccess.getModele3DAccess().getGroup()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleModele3D"


    // $ANTLR start "entryRuleEInt"
    // InternalArmurerieDsl.g:178:1: entryRuleEInt : ruleEInt EOF ;
    public final void entryRuleEInt() throws RecognitionException {
        try {
            // InternalArmurerieDsl.g:179:1: ( ruleEInt EOF )
            // InternalArmurerieDsl.g:180:1: ruleEInt EOF
            {
             before(grammarAccess.getEIntRule()); 
            pushFollow(FOLLOW_1);
            ruleEInt();

            state._fsp--;

             after(grammarAccess.getEIntRule()); 
            match(input,EOF,FOLLOW_2); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return ;
    }
    // $ANTLR end "entryRuleEInt"


    // $ANTLR start "ruleEInt"
    // InternalArmurerieDsl.g:187:1: ruleEInt : ( ( rule__EInt__Group__0 ) ) ;
    public final void ruleEInt() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalArmurerieDsl.g:191:2: ( ( ( rule__EInt__Group__0 ) ) )
            // InternalArmurerieDsl.g:192:2: ( ( rule__EInt__Group__0 ) )
            {
            // InternalArmurerieDsl.g:192:2: ( ( rule__EInt__Group__0 ) )
            // InternalArmurerieDsl.g:193:3: ( rule__EInt__Group__0 )
            {
             before(grammarAccess.getEIntAccess().getGroup()); 
            // InternalArmurerieDsl.g:194:3: ( rule__EInt__Group__0 )
            // InternalArmurerieDsl.g:194:4: rule__EInt__Group__0
            {
            pushFollow(FOLLOW_2);
            rule__EInt__Group__0();

            state._fsp--;


            }

             after(grammarAccess.getEIntAccess().getGroup()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleEInt"


    // $ANTLR start "entryRuleEDouble"
    // InternalArmurerieDsl.g:203:1: entryRuleEDouble : ruleEDouble EOF ;
    public final void entryRuleEDouble() throws RecognitionException {
        try {
            // InternalArmurerieDsl.g:204:1: ( ruleEDouble EOF )
            // InternalArmurerieDsl.g:205:1: ruleEDouble EOF
            {
             before(grammarAccess.getEDoubleRule()); 
            pushFollow(FOLLOW_1);
            ruleEDouble();

            state._fsp--;

             after(grammarAccess.getEDoubleRule()); 
            match(input,EOF,FOLLOW_2); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return ;
    }
    // $ANTLR end "entryRuleEDouble"


    // $ANTLR start "ruleEDouble"
    // InternalArmurerieDsl.g:212:1: ruleEDouble : ( ( rule__EDouble__Group__0 ) ) ;
    public final void ruleEDouble() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalArmurerieDsl.g:216:2: ( ( ( rule__EDouble__Group__0 ) ) )
            // InternalArmurerieDsl.g:217:2: ( ( rule__EDouble__Group__0 ) )
            {
            // InternalArmurerieDsl.g:217:2: ( ( rule__EDouble__Group__0 ) )
            // InternalArmurerieDsl.g:218:3: ( rule__EDouble__Group__0 )
            {
             before(grammarAccess.getEDoubleAccess().getGroup()); 
            // InternalArmurerieDsl.g:219:3: ( rule__EDouble__Group__0 )
            // InternalArmurerieDsl.g:219:4: rule__EDouble__Group__0
            {
            pushFollow(FOLLOW_2);
            rule__EDouble__Group__0();

            state._fsp--;


            }

             after(grammarAccess.getEDoubleAccess().getGroup()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleEDouble"


    // $ANTLR start "ruleFormatFichier3D"
    // InternalArmurerieDsl.g:228:1: ruleFormatFichier3D : ( ( rule__FormatFichier3D__Alternatives ) ) ;
    public final void ruleFormatFichier3D() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalArmurerieDsl.g:232:1: ( ( ( rule__FormatFichier3D__Alternatives ) ) )
            // InternalArmurerieDsl.g:233:2: ( ( rule__FormatFichier3D__Alternatives ) )
            {
            // InternalArmurerieDsl.g:233:2: ( ( rule__FormatFichier3D__Alternatives ) )
            // InternalArmurerieDsl.g:234:3: ( rule__FormatFichier3D__Alternatives )
            {
             before(grammarAccess.getFormatFichier3DAccess().getAlternatives()); 
            // InternalArmurerieDsl.g:235:3: ( rule__FormatFichier3D__Alternatives )
            // InternalArmurerieDsl.g:235:4: rule__FormatFichier3D__Alternatives
            {
            pushFollow(FOLLOW_2);
            rule__FormatFichier3D__Alternatives();

            state._fsp--;


            }

             after(grammarAccess.getFormatFichier3DAccess().getAlternatives()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleFormatFichier3D"


    // $ANTLR start "rule__Catalogue__Alternatives_3"
    // InternalArmurerieDsl.g:243:1: rule__Catalogue__Alternatives_3 : ( ( ( rule__Catalogue__CategoriesAssignment_3_0 ) ) | ( ( rule__Catalogue__ArmesAssignment_3_1 ) ) );
    public final void rule__Catalogue__Alternatives_3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalArmurerieDsl.g:247:1: ( ( ( rule__Catalogue__CategoriesAssignment_3_0 ) ) | ( ( rule__Catalogue__ArmesAssignment_3_1 ) ) )
            int alt1=2;
            int LA1_0 = input.LA(1);

            if ( (LA1_0==17) ) {
                alt1=1;
            }
            else if ( (LA1_0==19) ) {
                alt1=2;
            }
            else {
                NoViableAltException nvae =
                    new NoViableAltException("", 1, 0, input);

                throw nvae;
            }
            switch (alt1) {
                case 1 :
                    // InternalArmurerieDsl.g:248:2: ( ( rule__Catalogue__CategoriesAssignment_3_0 ) )
                    {
                    // InternalArmurerieDsl.g:248:2: ( ( rule__Catalogue__CategoriesAssignment_3_0 ) )
                    // InternalArmurerieDsl.g:249:3: ( rule__Catalogue__CategoriesAssignment_3_0 )
                    {
                     before(grammarAccess.getCatalogueAccess().getCategoriesAssignment_3_0()); 
                    // InternalArmurerieDsl.g:250:3: ( rule__Catalogue__CategoriesAssignment_3_0 )
                    // InternalArmurerieDsl.g:250:4: rule__Catalogue__CategoriesAssignment_3_0
                    {
                    pushFollow(FOLLOW_2);
                    rule__Catalogue__CategoriesAssignment_3_0();

                    state._fsp--;


                    }

                     after(grammarAccess.getCatalogueAccess().getCategoriesAssignment_3_0()); 

                    }


                    }
                    break;
                case 2 :
                    // InternalArmurerieDsl.g:254:2: ( ( rule__Catalogue__ArmesAssignment_3_1 ) )
                    {
                    // InternalArmurerieDsl.g:254:2: ( ( rule__Catalogue__ArmesAssignment_3_1 ) )
                    // InternalArmurerieDsl.g:255:3: ( rule__Catalogue__ArmesAssignment_3_1 )
                    {
                     before(grammarAccess.getCatalogueAccess().getArmesAssignment_3_1()); 
                    // InternalArmurerieDsl.g:256:3: ( rule__Catalogue__ArmesAssignment_3_1 )
                    // InternalArmurerieDsl.g:256:4: rule__Catalogue__ArmesAssignment_3_1
                    {
                    pushFollow(FOLLOW_2);
                    rule__Catalogue__ArmesAssignment_3_1();

                    state._fsp--;


                    }

                     after(grammarAccess.getCatalogueAccess().getArmesAssignment_3_1()); 

                    }


                    }
                    break;

            }
        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Catalogue__Alternatives_3"


    // $ANTLR start "rule__FormatFichier3D__Alternatives"
    // InternalArmurerieDsl.g:264:1: rule__FormatFichier3D__Alternatives : ( ( ( 'GLTF' ) ) | ( ( 'GLB' ) ) | ( ( 'OBJ' ) ) );
    public final void rule__FormatFichier3D__Alternatives() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalArmurerieDsl.g:268:1: ( ( ( 'GLTF' ) ) | ( ( 'GLB' ) ) | ( ( 'OBJ' ) ) )
            int alt2=3;
            switch ( input.LA(1) ) {
            case 11:
                {
                alt2=1;
                }
                break;
            case 12:
                {
                alt2=2;
                }
                break;
            case 13:
                {
                alt2=3;
                }
                break;
            default:
                NoViableAltException nvae =
                    new NoViableAltException("", 2, 0, input);

                throw nvae;
            }

            switch (alt2) {
                case 1 :
                    // InternalArmurerieDsl.g:269:2: ( ( 'GLTF' ) )
                    {
                    // InternalArmurerieDsl.g:269:2: ( ( 'GLTF' ) )
                    // InternalArmurerieDsl.g:270:3: ( 'GLTF' )
                    {
                     before(grammarAccess.getFormatFichier3DAccess().getGLTFEnumLiteralDeclaration_0()); 
                    // InternalArmurerieDsl.g:271:3: ( 'GLTF' )
                    // InternalArmurerieDsl.g:271:4: 'GLTF'
                    {
                    match(input,11,FOLLOW_2); 

                    }

                     after(grammarAccess.getFormatFichier3DAccess().getGLTFEnumLiteralDeclaration_0()); 

                    }


                    }
                    break;
                case 2 :
                    // InternalArmurerieDsl.g:275:2: ( ( 'GLB' ) )
                    {
                    // InternalArmurerieDsl.g:275:2: ( ( 'GLB' ) )
                    // InternalArmurerieDsl.g:276:3: ( 'GLB' )
                    {
                     before(grammarAccess.getFormatFichier3DAccess().getGLBEnumLiteralDeclaration_1()); 
                    // InternalArmurerieDsl.g:277:3: ( 'GLB' )
                    // InternalArmurerieDsl.g:277:4: 'GLB'
                    {
                    match(input,12,FOLLOW_2); 

                    }

                     after(grammarAccess.getFormatFichier3DAccess().getGLBEnumLiteralDeclaration_1()); 

                    }


                    }
                    break;
                case 3 :
                    // InternalArmurerieDsl.g:281:2: ( ( 'OBJ' ) )
                    {
                    // InternalArmurerieDsl.g:281:2: ( ( 'OBJ' ) )
                    // InternalArmurerieDsl.g:282:3: ( 'OBJ' )
                    {
                     before(grammarAccess.getFormatFichier3DAccess().getOBJEnumLiteralDeclaration_2()); 
                    // InternalArmurerieDsl.g:283:3: ( 'OBJ' )
                    // InternalArmurerieDsl.g:283:4: 'OBJ'
                    {
                    match(input,13,FOLLOW_2); 

                    }

                     after(grammarAccess.getFormatFichier3DAccess().getOBJEnumLiteralDeclaration_2()); 

                    }


                    }
                    break;

            }
        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__FormatFichier3D__Alternatives"


    // $ANTLR start "rule__Catalogue__Group__0"
    // InternalArmurerieDsl.g:291:1: rule__Catalogue__Group__0 : rule__Catalogue__Group__0__Impl rule__Catalogue__Group__1 ;
    public final void rule__Catalogue__Group__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalArmurerieDsl.g:295:1: ( rule__Catalogue__Group__0__Impl rule__Catalogue__Group__1 )
            // InternalArmurerieDsl.g:296:2: rule__Catalogue__Group__0__Impl rule__Catalogue__Group__1
            {
            pushFollow(FOLLOW_3);
            rule__Catalogue__Group__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Catalogue__Group__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Catalogue__Group__0"


    // $ANTLR start "rule__Catalogue__Group__0__Impl"
    // InternalArmurerieDsl.g:303:1: rule__Catalogue__Group__0__Impl : ( 'catalogue' ) ;
    public final void rule__Catalogue__Group__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalArmurerieDsl.g:307:1: ( ( 'catalogue' ) )
            // InternalArmurerieDsl.g:308:1: ( 'catalogue' )
            {
            // InternalArmurerieDsl.g:308:1: ( 'catalogue' )
            // InternalArmurerieDsl.g:309:2: 'catalogue'
            {
             before(grammarAccess.getCatalogueAccess().getCatalogueKeyword_0()); 
            match(input,14,FOLLOW_2); 
             after(grammarAccess.getCatalogueAccess().getCatalogueKeyword_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Catalogue__Group__0__Impl"


    // $ANTLR start "rule__Catalogue__Group__1"
    // InternalArmurerieDsl.g:318:1: rule__Catalogue__Group__1 : rule__Catalogue__Group__1__Impl rule__Catalogue__Group__2 ;
    public final void rule__Catalogue__Group__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalArmurerieDsl.g:322:1: ( rule__Catalogue__Group__1__Impl rule__Catalogue__Group__2 )
            // InternalArmurerieDsl.g:323:2: rule__Catalogue__Group__1__Impl rule__Catalogue__Group__2
            {
            pushFollow(FOLLOW_4);
            rule__Catalogue__Group__1__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Catalogue__Group__2();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Catalogue__Group__1"


    // $ANTLR start "rule__Catalogue__Group__1__Impl"
    // InternalArmurerieDsl.g:330:1: rule__Catalogue__Group__1__Impl : ( ( rule__Catalogue__NomAssignment_1 ) ) ;
    public final void rule__Catalogue__Group__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalArmurerieDsl.g:334:1: ( ( ( rule__Catalogue__NomAssignment_1 ) ) )
            // InternalArmurerieDsl.g:335:1: ( ( rule__Catalogue__NomAssignment_1 ) )
            {
            // InternalArmurerieDsl.g:335:1: ( ( rule__Catalogue__NomAssignment_1 ) )
            // InternalArmurerieDsl.g:336:2: ( rule__Catalogue__NomAssignment_1 )
            {
             before(grammarAccess.getCatalogueAccess().getNomAssignment_1()); 
            // InternalArmurerieDsl.g:337:2: ( rule__Catalogue__NomAssignment_1 )
            // InternalArmurerieDsl.g:337:3: rule__Catalogue__NomAssignment_1
            {
            pushFollow(FOLLOW_2);
            rule__Catalogue__NomAssignment_1();

            state._fsp--;


            }

             after(grammarAccess.getCatalogueAccess().getNomAssignment_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Catalogue__Group__1__Impl"


    // $ANTLR start "rule__Catalogue__Group__2"
    // InternalArmurerieDsl.g:345:1: rule__Catalogue__Group__2 : rule__Catalogue__Group__2__Impl rule__Catalogue__Group__3 ;
    public final void rule__Catalogue__Group__2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalArmurerieDsl.g:349:1: ( rule__Catalogue__Group__2__Impl rule__Catalogue__Group__3 )
            // InternalArmurerieDsl.g:350:2: rule__Catalogue__Group__2__Impl rule__Catalogue__Group__3
            {
            pushFollow(FOLLOW_5);
            rule__Catalogue__Group__2__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Catalogue__Group__3();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Catalogue__Group__2"


    // $ANTLR start "rule__Catalogue__Group__2__Impl"
    // InternalArmurerieDsl.g:357:1: rule__Catalogue__Group__2__Impl : ( '{' ) ;
    public final void rule__Catalogue__Group__2__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalArmurerieDsl.g:361:1: ( ( '{' ) )
            // InternalArmurerieDsl.g:362:1: ( '{' )
            {
            // InternalArmurerieDsl.g:362:1: ( '{' )
            // InternalArmurerieDsl.g:363:2: '{'
            {
             before(grammarAccess.getCatalogueAccess().getLeftCurlyBracketKeyword_2()); 
            match(input,15,FOLLOW_2); 
             after(grammarAccess.getCatalogueAccess().getLeftCurlyBracketKeyword_2()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Catalogue__Group__2__Impl"


    // $ANTLR start "rule__Catalogue__Group__3"
    // InternalArmurerieDsl.g:372:1: rule__Catalogue__Group__3 : rule__Catalogue__Group__3__Impl rule__Catalogue__Group__4 ;
    public final void rule__Catalogue__Group__3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalArmurerieDsl.g:376:1: ( rule__Catalogue__Group__3__Impl rule__Catalogue__Group__4 )
            // InternalArmurerieDsl.g:377:2: rule__Catalogue__Group__3__Impl rule__Catalogue__Group__4
            {
            pushFollow(FOLLOW_5);
            rule__Catalogue__Group__3__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Catalogue__Group__4();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Catalogue__Group__3"


    // $ANTLR start "rule__Catalogue__Group__3__Impl"
    // InternalArmurerieDsl.g:384:1: rule__Catalogue__Group__3__Impl : ( ( rule__Catalogue__Alternatives_3 )* ) ;
    public final void rule__Catalogue__Group__3__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalArmurerieDsl.g:388:1: ( ( ( rule__Catalogue__Alternatives_3 )* ) )
            // InternalArmurerieDsl.g:389:1: ( ( rule__Catalogue__Alternatives_3 )* )
            {
            // InternalArmurerieDsl.g:389:1: ( ( rule__Catalogue__Alternatives_3 )* )
            // InternalArmurerieDsl.g:390:2: ( rule__Catalogue__Alternatives_3 )*
            {
             before(grammarAccess.getCatalogueAccess().getAlternatives_3()); 
            // InternalArmurerieDsl.g:391:2: ( rule__Catalogue__Alternatives_3 )*
            loop3:
            do {
                int alt3=2;
                int LA3_0 = input.LA(1);

                if ( (LA3_0==17||LA3_0==19) ) {
                    alt3=1;
                }


                switch (alt3) {
            	case 1 :
            	    // InternalArmurerieDsl.g:391:3: rule__Catalogue__Alternatives_3
            	    {
            	    pushFollow(FOLLOW_6);
            	    rule__Catalogue__Alternatives_3();

            	    state._fsp--;


            	    }
            	    break;

            	default :
            	    break loop3;
                }
            } while (true);

             after(grammarAccess.getCatalogueAccess().getAlternatives_3()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Catalogue__Group__3__Impl"


    // $ANTLR start "rule__Catalogue__Group__4"
    // InternalArmurerieDsl.g:399:1: rule__Catalogue__Group__4 : rule__Catalogue__Group__4__Impl ;
    public final void rule__Catalogue__Group__4() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalArmurerieDsl.g:403:1: ( rule__Catalogue__Group__4__Impl )
            // InternalArmurerieDsl.g:404:2: rule__Catalogue__Group__4__Impl
            {
            pushFollow(FOLLOW_2);
            rule__Catalogue__Group__4__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Catalogue__Group__4"


    // $ANTLR start "rule__Catalogue__Group__4__Impl"
    // InternalArmurerieDsl.g:410:1: rule__Catalogue__Group__4__Impl : ( '}' ) ;
    public final void rule__Catalogue__Group__4__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalArmurerieDsl.g:414:1: ( ( '}' ) )
            // InternalArmurerieDsl.g:415:1: ( '}' )
            {
            // InternalArmurerieDsl.g:415:1: ( '}' )
            // InternalArmurerieDsl.g:416:2: '}'
            {
             before(grammarAccess.getCatalogueAccess().getRightCurlyBracketKeyword_4()); 
            match(input,16,FOLLOW_2); 
             after(grammarAccess.getCatalogueAccess().getRightCurlyBracketKeyword_4()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Catalogue__Group__4__Impl"


    // $ANTLR start "rule__Categorie__Group__0"
    // InternalArmurerieDsl.g:426:1: rule__Categorie__Group__0 : rule__Categorie__Group__0__Impl rule__Categorie__Group__1 ;
    public final void rule__Categorie__Group__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalArmurerieDsl.g:430:1: ( rule__Categorie__Group__0__Impl rule__Categorie__Group__1 )
            // InternalArmurerieDsl.g:431:2: rule__Categorie__Group__0__Impl rule__Categorie__Group__1
            {
            pushFollow(FOLLOW_3);
            rule__Categorie__Group__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Categorie__Group__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Categorie__Group__0"


    // $ANTLR start "rule__Categorie__Group__0__Impl"
    // InternalArmurerieDsl.g:438:1: rule__Categorie__Group__0__Impl : ( 'categorie' ) ;
    public final void rule__Categorie__Group__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalArmurerieDsl.g:442:1: ( ( 'categorie' ) )
            // InternalArmurerieDsl.g:443:1: ( 'categorie' )
            {
            // InternalArmurerieDsl.g:443:1: ( 'categorie' )
            // InternalArmurerieDsl.g:444:2: 'categorie'
            {
             before(grammarAccess.getCategorieAccess().getCategorieKeyword_0()); 
            match(input,17,FOLLOW_2); 
             after(grammarAccess.getCategorieAccess().getCategorieKeyword_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Categorie__Group__0__Impl"


    // $ANTLR start "rule__Categorie__Group__1"
    // InternalArmurerieDsl.g:453:1: rule__Categorie__Group__1 : rule__Categorie__Group__1__Impl rule__Categorie__Group__2 ;
    public final void rule__Categorie__Group__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalArmurerieDsl.g:457:1: ( rule__Categorie__Group__1__Impl rule__Categorie__Group__2 )
            // InternalArmurerieDsl.g:458:2: rule__Categorie__Group__1__Impl rule__Categorie__Group__2
            {
            pushFollow(FOLLOW_7);
            rule__Categorie__Group__1__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Categorie__Group__2();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Categorie__Group__1"


    // $ANTLR start "rule__Categorie__Group__1__Impl"
    // InternalArmurerieDsl.g:465:1: rule__Categorie__Group__1__Impl : ( ( rule__Categorie__NomAssignment_1 ) ) ;
    public final void rule__Categorie__Group__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalArmurerieDsl.g:469:1: ( ( ( rule__Categorie__NomAssignment_1 ) ) )
            // InternalArmurerieDsl.g:470:1: ( ( rule__Categorie__NomAssignment_1 ) )
            {
            // InternalArmurerieDsl.g:470:1: ( ( rule__Categorie__NomAssignment_1 ) )
            // InternalArmurerieDsl.g:471:2: ( rule__Categorie__NomAssignment_1 )
            {
             before(grammarAccess.getCategorieAccess().getNomAssignment_1()); 
            // InternalArmurerieDsl.g:472:2: ( rule__Categorie__NomAssignment_1 )
            // InternalArmurerieDsl.g:472:3: rule__Categorie__NomAssignment_1
            {
            pushFollow(FOLLOW_2);
            rule__Categorie__NomAssignment_1();

            state._fsp--;


            }

             after(grammarAccess.getCategorieAccess().getNomAssignment_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Categorie__Group__1__Impl"


    // $ANTLR start "rule__Categorie__Group__2"
    // InternalArmurerieDsl.g:480:1: rule__Categorie__Group__2 : rule__Categorie__Group__2__Impl ;
    public final void rule__Categorie__Group__2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalArmurerieDsl.g:484:1: ( rule__Categorie__Group__2__Impl )
            // InternalArmurerieDsl.g:485:2: rule__Categorie__Group__2__Impl
            {
            pushFollow(FOLLOW_2);
            rule__Categorie__Group__2__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Categorie__Group__2"


    // $ANTLR start "rule__Categorie__Group__2__Impl"
    // InternalArmurerieDsl.g:491:1: rule__Categorie__Group__2__Impl : ( ( rule__Categorie__Group_2__0 )? ) ;
    public final void rule__Categorie__Group__2__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalArmurerieDsl.g:495:1: ( ( ( rule__Categorie__Group_2__0 )? ) )
            // InternalArmurerieDsl.g:496:1: ( ( rule__Categorie__Group_2__0 )? )
            {
            // InternalArmurerieDsl.g:496:1: ( ( rule__Categorie__Group_2__0 )? )
            // InternalArmurerieDsl.g:497:2: ( rule__Categorie__Group_2__0 )?
            {
             before(grammarAccess.getCategorieAccess().getGroup_2()); 
            // InternalArmurerieDsl.g:498:2: ( rule__Categorie__Group_2__0 )?
            int alt4=2;
            int LA4_0 = input.LA(1);

            if ( (LA4_0==18) ) {
                alt4=1;
            }
            switch (alt4) {
                case 1 :
                    // InternalArmurerieDsl.g:498:3: rule__Categorie__Group_2__0
                    {
                    pushFollow(FOLLOW_2);
                    rule__Categorie__Group_2__0();

                    state._fsp--;


                    }
                    break;

            }

             after(grammarAccess.getCategorieAccess().getGroup_2()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Categorie__Group__2__Impl"


    // $ANTLR start "rule__Categorie__Group_2__0"
    // InternalArmurerieDsl.g:507:1: rule__Categorie__Group_2__0 : rule__Categorie__Group_2__0__Impl rule__Categorie__Group_2__1 ;
    public final void rule__Categorie__Group_2__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalArmurerieDsl.g:511:1: ( rule__Categorie__Group_2__0__Impl rule__Categorie__Group_2__1 )
            // InternalArmurerieDsl.g:512:2: rule__Categorie__Group_2__0__Impl rule__Categorie__Group_2__1
            {
            pushFollow(FOLLOW_3);
            rule__Categorie__Group_2__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Categorie__Group_2__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Categorie__Group_2__0"


    // $ANTLR start "rule__Categorie__Group_2__0__Impl"
    // InternalArmurerieDsl.g:519:1: rule__Categorie__Group_2__0__Impl : ( 'description' ) ;
    public final void rule__Categorie__Group_2__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalArmurerieDsl.g:523:1: ( ( 'description' ) )
            // InternalArmurerieDsl.g:524:1: ( 'description' )
            {
            // InternalArmurerieDsl.g:524:1: ( 'description' )
            // InternalArmurerieDsl.g:525:2: 'description'
            {
             before(grammarAccess.getCategorieAccess().getDescriptionKeyword_2_0()); 
            match(input,18,FOLLOW_2); 
             after(grammarAccess.getCategorieAccess().getDescriptionKeyword_2_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Categorie__Group_2__0__Impl"


    // $ANTLR start "rule__Categorie__Group_2__1"
    // InternalArmurerieDsl.g:534:1: rule__Categorie__Group_2__1 : rule__Categorie__Group_2__1__Impl ;
    public final void rule__Categorie__Group_2__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalArmurerieDsl.g:538:1: ( rule__Categorie__Group_2__1__Impl )
            // InternalArmurerieDsl.g:539:2: rule__Categorie__Group_2__1__Impl
            {
            pushFollow(FOLLOW_2);
            rule__Categorie__Group_2__1__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Categorie__Group_2__1"


    // $ANTLR start "rule__Categorie__Group_2__1__Impl"
    // InternalArmurerieDsl.g:545:1: rule__Categorie__Group_2__1__Impl : ( ( rule__Categorie__DescriptionAssignment_2_1 ) ) ;
    public final void rule__Categorie__Group_2__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalArmurerieDsl.g:549:1: ( ( ( rule__Categorie__DescriptionAssignment_2_1 ) ) )
            // InternalArmurerieDsl.g:550:1: ( ( rule__Categorie__DescriptionAssignment_2_1 ) )
            {
            // InternalArmurerieDsl.g:550:1: ( ( rule__Categorie__DescriptionAssignment_2_1 ) )
            // InternalArmurerieDsl.g:551:2: ( rule__Categorie__DescriptionAssignment_2_1 )
            {
             before(grammarAccess.getCategorieAccess().getDescriptionAssignment_2_1()); 
            // InternalArmurerieDsl.g:552:2: ( rule__Categorie__DescriptionAssignment_2_1 )
            // InternalArmurerieDsl.g:552:3: rule__Categorie__DescriptionAssignment_2_1
            {
            pushFollow(FOLLOW_2);
            rule__Categorie__DescriptionAssignment_2_1();

            state._fsp--;


            }

             after(grammarAccess.getCategorieAccess().getDescriptionAssignment_2_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Categorie__Group_2__1__Impl"


    // $ANTLR start "rule__Arme__Group__0"
    // InternalArmurerieDsl.g:561:1: rule__Arme__Group__0 : rule__Arme__Group__0__Impl rule__Arme__Group__1 ;
    public final void rule__Arme__Group__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalArmurerieDsl.g:565:1: ( rule__Arme__Group__0__Impl rule__Arme__Group__1 )
            // InternalArmurerieDsl.g:566:2: rule__Arme__Group__0__Impl rule__Arme__Group__1
            {
            pushFollow(FOLLOW_3);
            rule__Arme__Group__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Arme__Group__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Arme__Group__0"


    // $ANTLR start "rule__Arme__Group__0__Impl"
    // InternalArmurerieDsl.g:573:1: rule__Arme__Group__0__Impl : ( 'arme' ) ;
    public final void rule__Arme__Group__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalArmurerieDsl.g:577:1: ( ( 'arme' ) )
            // InternalArmurerieDsl.g:578:1: ( 'arme' )
            {
            // InternalArmurerieDsl.g:578:1: ( 'arme' )
            // InternalArmurerieDsl.g:579:2: 'arme'
            {
             before(grammarAccess.getArmeAccess().getArmeKeyword_0()); 
            match(input,19,FOLLOW_2); 
             after(grammarAccess.getArmeAccess().getArmeKeyword_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Arme__Group__0__Impl"


    // $ANTLR start "rule__Arme__Group__1"
    // InternalArmurerieDsl.g:588:1: rule__Arme__Group__1 : rule__Arme__Group__1__Impl rule__Arme__Group__2 ;
    public final void rule__Arme__Group__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalArmurerieDsl.g:592:1: ( rule__Arme__Group__1__Impl rule__Arme__Group__2 )
            // InternalArmurerieDsl.g:593:2: rule__Arme__Group__1__Impl rule__Arme__Group__2
            {
            pushFollow(FOLLOW_3);
            rule__Arme__Group__1__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Arme__Group__2();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Arme__Group__1"


    // $ANTLR start "rule__Arme__Group__1__Impl"
    // InternalArmurerieDsl.g:600:1: rule__Arme__Group__1__Impl : ( ( rule__Arme__IdAssignment_1 ) ) ;
    public final void rule__Arme__Group__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalArmurerieDsl.g:604:1: ( ( ( rule__Arme__IdAssignment_1 ) ) )
            // InternalArmurerieDsl.g:605:1: ( ( rule__Arme__IdAssignment_1 ) )
            {
            // InternalArmurerieDsl.g:605:1: ( ( rule__Arme__IdAssignment_1 ) )
            // InternalArmurerieDsl.g:606:2: ( rule__Arme__IdAssignment_1 )
            {
             before(grammarAccess.getArmeAccess().getIdAssignment_1()); 
            // InternalArmurerieDsl.g:607:2: ( rule__Arme__IdAssignment_1 )
            // InternalArmurerieDsl.g:607:3: rule__Arme__IdAssignment_1
            {
            pushFollow(FOLLOW_2);
            rule__Arme__IdAssignment_1();

            state._fsp--;


            }

             after(grammarAccess.getArmeAccess().getIdAssignment_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Arme__Group__1__Impl"


    // $ANTLR start "rule__Arme__Group__2"
    // InternalArmurerieDsl.g:615:1: rule__Arme__Group__2 : rule__Arme__Group__2__Impl rule__Arme__Group__3 ;
    public final void rule__Arme__Group__2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalArmurerieDsl.g:619:1: ( rule__Arme__Group__2__Impl rule__Arme__Group__3 )
            // InternalArmurerieDsl.g:620:2: rule__Arme__Group__2__Impl rule__Arme__Group__3
            {
            pushFollow(FOLLOW_4);
            rule__Arme__Group__2__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Arme__Group__3();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Arme__Group__2"


    // $ANTLR start "rule__Arme__Group__2__Impl"
    // InternalArmurerieDsl.g:627:1: rule__Arme__Group__2__Impl : ( ( rule__Arme__NomAssignment_2 ) ) ;
    public final void rule__Arme__Group__2__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalArmurerieDsl.g:631:1: ( ( ( rule__Arme__NomAssignment_2 ) ) )
            // InternalArmurerieDsl.g:632:1: ( ( rule__Arme__NomAssignment_2 ) )
            {
            // InternalArmurerieDsl.g:632:1: ( ( rule__Arme__NomAssignment_2 ) )
            // InternalArmurerieDsl.g:633:2: ( rule__Arme__NomAssignment_2 )
            {
             before(grammarAccess.getArmeAccess().getNomAssignment_2()); 
            // InternalArmurerieDsl.g:634:2: ( rule__Arme__NomAssignment_2 )
            // InternalArmurerieDsl.g:634:3: rule__Arme__NomAssignment_2
            {
            pushFollow(FOLLOW_2);
            rule__Arme__NomAssignment_2();

            state._fsp--;


            }

             after(grammarAccess.getArmeAccess().getNomAssignment_2()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Arme__Group__2__Impl"


    // $ANTLR start "rule__Arme__Group__3"
    // InternalArmurerieDsl.g:642:1: rule__Arme__Group__3 : rule__Arme__Group__3__Impl rule__Arme__Group__4 ;
    public final void rule__Arme__Group__3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalArmurerieDsl.g:646:1: ( rule__Arme__Group__3__Impl rule__Arme__Group__4 )
            // InternalArmurerieDsl.g:647:2: rule__Arme__Group__3__Impl rule__Arme__Group__4
            {
            pushFollow(FOLLOW_8);
            rule__Arme__Group__3__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Arme__Group__4();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Arme__Group__3"


    // $ANTLR start "rule__Arme__Group__3__Impl"
    // InternalArmurerieDsl.g:654:1: rule__Arme__Group__3__Impl : ( '{' ) ;
    public final void rule__Arme__Group__3__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalArmurerieDsl.g:658:1: ( ( '{' ) )
            // InternalArmurerieDsl.g:659:1: ( '{' )
            {
            // InternalArmurerieDsl.g:659:1: ( '{' )
            // InternalArmurerieDsl.g:660:2: '{'
            {
             before(grammarAccess.getArmeAccess().getLeftCurlyBracketKeyword_3()); 
            match(input,15,FOLLOW_2); 
             after(grammarAccess.getArmeAccess().getLeftCurlyBracketKeyword_3()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Arme__Group__3__Impl"


    // $ANTLR start "rule__Arme__Group__4"
    // InternalArmurerieDsl.g:669:1: rule__Arme__Group__4 : rule__Arme__Group__4__Impl rule__Arme__Group__5 ;
    public final void rule__Arme__Group__4() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalArmurerieDsl.g:673:1: ( rule__Arme__Group__4__Impl rule__Arme__Group__5 )
            // InternalArmurerieDsl.g:674:2: rule__Arme__Group__4__Impl rule__Arme__Group__5
            {
            pushFollow(FOLLOW_3);
            rule__Arme__Group__4__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Arme__Group__5();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Arme__Group__4"


    // $ANTLR start "rule__Arme__Group__4__Impl"
    // InternalArmurerieDsl.g:681:1: rule__Arme__Group__4__Impl : ( 'categorie' ) ;
    public final void rule__Arme__Group__4__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalArmurerieDsl.g:685:1: ( ( 'categorie' ) )
            // InternalArmurerieDsl.g:686:1: ( 'categorie' )
            {
            // InternalArmurerieDsl.g:686:1: ( 'categorie' )
            // InternalArmurerieDsl.g:687:2: 'categorie'
            {
             before(grammarAccess.getArmeAccess().getCategorieKeyword_4()); 
            match(input,17,FOLLOW_2); 
             after(grammarAccess.getArmeAccess().getCategorieKeyword_4()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Arme__Group__4__Impl"


    // $ANTLR start "rule__Arme__Group__5"
    // InternalArmurerieDsl.g:696:1: rule__Arme__Group__5 : rule__Arme__Group__5__Impl rule__Arme__Group__6 ;
    public final void rule__Arme__Group__5() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalArmurerieDsl.g:700:1: ( rule__Arme__Group__5__Impl rule__Arme__Group__6 )
            // InternalArmurerieDsl.g:701:2: rule__Arme__Group__5__Impl rule__Arme__Group__6
            {
            pushFollow(FOLLOW_9);
            rule__Arme__Group__5__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Arme__Group__6();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Arme__Group__5"


    // $ANTLR start "rule__Arme__Group__5__Impl"
    // InternalArmurerieDsl.g:708:1: rule__Arme__Group__5__Impl : ( ( rule__Arme__CategorieAssignment_5 ) ) ;
    public final void rule__Arme__Group__5__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalArmurerieDsl.g:712:1: ( ( ( rule__Arme__CategorieAssignment_5 ) ) )
            // InternalArmurerieDsl.g:713:1: ( ( rule__Arme__CategorieAssignment_5 ) )
            {
            // InternalArmurerieDsl.g:713:1: ( ( rule__Arme__CategorieAssignment_5 ) )
            // InternalArmurerieDsl.g:714:2: ( rule__Arme__CategorieAssignment_5 )
            {
             before(grammarAccess.getArmeAccess().getCategorieAssignment_5()); 
            // InternalArmurerieDsl.g:715:2: ( rule__Arme__CategorieAssignment_5 )
            // InternalArmurerieDsl.g:715:3: rule__Arme__CategorieAssignment_5
            {
            pushFollow(FOLLOW_2);
            rule__Arme__CategorieAssignment_5();

            state._fsp--;


            }

             after(grammarAccess.getArmeAccess().getCategorieAssignment_5()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Arme__Group__5__Impl"


    // $ANTLR start "rule__Arme__Group__6"
    // InternalArmurerieDsl.g:723:1: rule__Arme__Group__6 : rule__Arme__Group__6__Impl rule__Arme__Group__7 ;
    public final void rule__Arme__Group__6() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalArmurerieDsl.g:727:1: ( rule__Arme__Group__6__Impl rule__Arme__Group__7 )
            // InternalArmurerieDsl.g:728:2: rule__Arme__Group__6__Impl rule__Arme__Group__7
            {
            pushFollow(FOLLOW_3);
            rule__Arme__Group__6__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Arme__Group__7();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Arme__Group__6"


    // $ANTLR start "rule__Arme__Group__6__Impl"
    // InternalArmurerieDsl.g:735:1: rule__Arme__Group__6__Impl : ( 'calibre' ) ;
    public final void rule__Arme__Group__6__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalArmurerieDsl.g:739:1: ( ( 'calibre' ) )
            // InternalArmurerieDsl.g:740:1: ( 'calibre' )
            {
            // InternalArmurerieDsl.g:740:1: ( 'calibre' )
            // InternalArmurerieDsl.g:741:2: 'calibre'
            {
             before(grammarAccess.getArmeAccess().getCalibreKeyword_6()); 
            match(input,20,FOLLOW_2); 
             after(grammarAccess.getArmeAccess().getCalibreKeyword_6()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Arme__Group__6__Impl"


    // $ANTLR start "rule__Arme__Group__7"
    // InternalArmurerieDsl.g:750:1: rule__Arme__Group__7 : rule__Arme__Group__7__Impl rule__Arme__Group__8 ;
    public final void rule__Arme__Group__7() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalArmurerieDsl.g:754:1: ( rule__Arme__Group__7__Impl rule__Arme__Group__8 )
            // InternalArmurerieDsl.g:755:2: rule__Arme__Group__7__Impl rule__Arme__Group__8
            {
            pushFollow(FOLLOW_10);
            rule__Arme__Group__7__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Arme__Group__8();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Arme__Group__7"


    // $ANTLR start "rule__Arme__Group__7__Impl"
    // InternalArmurerieDsl.g:762:1: rule__Arme__Group__7__Impl : ( ( rule__Arme__CalibreAssignment_7 ) ) ;
    public final void rule__Arme__Group__7__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalArmurerieDsl.g:766:1: ( ( ( rule__Arme__CalibreAssignment_7 ) ) )
            // InternalArmurerieDsl.g:767:1: ( ( rule__Arme__CalibreAssignment_7 ) )
            {
            // InternalArmurerieDsl.g:767:1: ( ( rule__Arme__CalibreAssignment_7 ) )
            // InternalArmurerieDsl.g:768:2: ( rule__Arme__CalibreAssignment_7 )
            {
             before(grammarAccess.getArmeAccess().getCalibreAssignment_7()); 
            // InternalArmurerieDsl.g:769:2: ( rule__Arme__CalibreAssignment_7 )
            // InternalArmurerieDsl.g:769:3: rule__Arme__CalibreAssignment_7
            {
            pushFollow(FOLLOW_2);
            rule__Arme__CalibreAssignment_7();

            state._fsp--;


            }

             after(grammarAccess.getArmeAccess().getCalibreAssignment_7()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Arme__Group__7__Impl"


    // $ANTLR start "rule__Arme__Group__8"
    // InternalArmurerieDsl.g:777:1: rule__Arme__Group__8 : rule__Arme__Group__8__Impl rule__Arme__Group__9 ;
    public final void rule__Arme__Group__8() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalArmurerieDsl.g:781:1: ( rule__Arme__Group__8__Impl rule__Arme__Group__9 )
            // InternalArmurerieDsl.g:782:2: rule__Arme__Group__8__Impl rule__Arme__Group__9
            {
            pushFollow(FOLLOW_10);
            rule__Arme__Group__8__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Arme__Group__9();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Arme__Group__8"


    // $ANTLR start "rule__Arme__Group__8__Impl"
    // InternalArmurerieDsl.g:789:1: rule__Arme__Group__8__Impl : ( ( rule__Arme__Group_8__0 )? ) ;
    public final void rule__Arme__Group__8__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalArmurerieDsl.g:793:1: ( ( ( rule__Arme__Group_8__0 )? ) )
            // InternalArmurerieDsl.g:794:1: ( ( rule__Arme__Group_8__0 )? )
            {
            // InternalArmurerieDsl.g:794:1: ( ( rule__Arme__Group_8__0 )? )
            // InternalArmurerieDsl.g:795:2: ( rule__Arme__Group_8__0 )?
            {
             before(grammarAccess.getArmeAccess().getGroup_8()); 
            // InternalArmurerieDsl.g:796:2: ( rule__Arme__Group_8__0 )?
            int alt5=2;
            int LA5_0 = input.LA(1);

            if ( (LA5_0==21) ) {
                alt5=1;
            }
            switch (alt5) {
                case 1 :
                    // InternalArmurerieDsl.g:796:3: rule__Arme__Group_8__0
                    {
                    pushFollow(FOLLOW_2);
                    rule__Arme__Group_8__0();

                    state._fsp--;


                    }
                    break;

            }

             after(grammarAccess.getArmeAccess().getGroup_8()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Arme__Group__8__Impl"


    // $ANTLR start "rule__Arme__Group__9"
    // InternalArmurerieDsl.g:804:1: rule__Arme__Group__9 : rule__Arme__Group__9__Impl rule__Arme__Group__10 ;
    public final void rule__Arme__Group__9() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalArmurerieDsl.g:808:1: ( rule__Arme__Group__9__Impl rule__Arme__Group__10 )
            // InternalArmurerieDsl.g:809:2: rule__Arme__Group__9__Impl rule__Arme__Group__10
            {
            pushFollow(FOLLOW_10);
            rule__Arme__Group__9__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Arme__Group__10();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Arme__Group__9"


    // $ANTLR start "rule__Arme__Group__9__Impl"
    // InternalArmurerieDsl.g:816:1: rule__Arme__Group__9__Impl : ( ( rule__Arme__Group_9__0 )? ) ;
    public final void rule__Arme__Group__9__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalArmurerieDsl.g:820:1: ( ( ( rule__Arme__Group_9__0 )? ) )
            // InternalArmurerieDsl.g:821:1: ( ( rule__Arme__Group_9__0 )? )
            {
            // InternalArmurerieDsl.g:821:1: ( ( rule__Arme__Group_9__0 )? )
            // InternalArmurerieDsl.g:822:2: ( rule__Arme__Group_9__0 )?
            {
             before(grammarAccess.getArmeAccess().getGroup_9()); 
            // InternalArmurerieDsl.g:823:2: ( rule__Arme__Group_9__0 )?
            int alt6=2;
            int LA6_0 = input.LA(1);

            if ( (LA6_0==22) ) {
                alt6=1;
            }
            switch (alt6) {
                case 1 :
                    // InternalArmurerieDsl.g:823:3: rule__Arme__Group_9__0
                    {
                    pushFollow(FOLLOW_2);
                    rule__Arme__Group_9__0();

                    state._fsp--;


                    }
                    break;

            }

             after(grammarAccess.getArmeAccess().getGroup_9()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Arme__Group__9__Impl"


    // $ANTLR start "rule__Arme__Group__10"
    // InternalArmurerieDsl.g:831:1: rule__Arme__Group__10 : rule__Arme__Group__10__Impl rule__Arme__Group__11 ;
    public final void rule__Arme__Group__10() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalArmurerieDsl.g:835:1: ( rule__Arme__Group__10__Impl rule__Arme__Group__11 )
            // InternalArmurerieDsl.g:836:2: rule__Arme__Group__10__Impl rule__Arme__Group__11
            {
            pushFollow(FOLLOW_10);
            rule__Arme__Group__10__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Arme__Group__11();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Arme__Group__10"


    // $ANTLR start "rule__Arme__Group__10__Impl"
    // InternalArmurerieDsl.g:843:1: rule__Arme__Group__10__Impl : ( ( rule__Arme__Group_10__0 )? ) ;
    public final void rule__Arme__Group__10__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalArmurerieDsl.g:847:1: ( ( ( rule__Arme__Group_10__0 )? ) )
            // InternalArmurerieDsl.g:848:1: ( ( rule__Arme__Group_10__0 )? )
            {
            // InternalArmurerieDsl.g:848:1: ( ( rule__Arme__Group_10__0 )? )
            // InternalArmurerieDsl.g:849:2: ( rule__Arme__Group_10__0 )?
            {
             before(grammarAccess.getArmeAccess().getGroup_10()); 
            // InternalArmurerieDsl.g:850:2: ( rule__Arme__Group_10__0 )?
            int alt7=2;
            int LA7_0 = input.LA(1);

            if ( (LA7_0==18) ) {
                alt7=1;
            }
            switch (alt7) {
                case 1 :
                    // InternalArmurerieDsl.g:850:3: rule__Arme__Group_10__0
                    {
                    pushFollow(FOLLOW_2);
                    rule__Arme__Group_10__0();

                    state._fsp--;


                    }
                    break;

            }

             after(grammarAccess.getArmeAccess().getGroup_10()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Arme__Group__10__Impl"


    // $ANTLR start "rule__Arme__Group__11"
    // InternalArmurerieDsl.g:858:1: rule__Arme__Group__11 : rule__Arme__Group__11__Impl rule__Arme__Group__12 ;
    public final void rule__Arme__Group__11() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalArmurerieDsl.g:862:1: ( rule__Arme__Group__11__Impl rule__Arme__Group__12 )
            // InternalArmurerieDsl.g:863:2: rule__Arme__Group__11__Impl rule__Arme__Group__12
            {
            pushFollow(FOLLOW_11);
            rule__Arme__Group__11__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Arme__Group__12();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Arme__Group__11"


    // $ANTLR start "rule__Arme__Group__11__Impl"
    // InternalArmurerieDsl.g:870:1: rule__Arme__Group__11__Impl : ( ( rule__Arme__Modele3DAssignment_11 ) ) ;
    public final void rule__Arme__Group__11__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalArmurerieDsl.g:874:1: ( ( ( rule__Arme__Modele3DAssignment_11 ) ) )
            // InternalArmurerieDsl.g:875:1: ( ( rule__Arme__Modele3DAssignment_11 ) )
            {
            // InternalArmurerieDsl.g:875:1: ( ( rule__Arme__Modele3DAssignment_11 ) )
            // InternalArmurerieDsl.g:876:2: ( rule__Arme__Modele3DAssignment_11 )
            {
             before(grammarAccess.getArmeAccess().getModele3DAssignment_11()); 
            // InternalArmurerieDsl.g:877:2: ( rule__Arme__Modele3DAssignment_11 )
            // InternalArmurerieDsl.g:877:3: rule__Arme__Modele3DAssignment_11
            {
            pushFollow(FOLLOW_2);
            rule__Arme__Modele3DAssignment_11();

            state._fsp--;


            }

             after(grammarAccess.getArmeAccess().getModele3DAssignment_11()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Arme__Group__11__Impl"


    // $ANTLR start "rule__Arme__Group__12"
    // InternalArmurerieDsl.g:885:1: rule__Arme__Group__12 : rule__Arme__Group__12__Impl rule__Arme__Group__13 ;
    public final void rule__Arme__Group__12() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalArmurerieDsl.g:889:1: ( rule__Arme__Group__12__Impl rule__Arme__Group__13 )
            // InternalArmurerieDsl.g:890:2: rule__Arme__Group__12__Impl rule__Arme__Group__13
            {
            pushFollow(FOLLOW_12);
            rule__Arme__Group__12__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Arme__Group__13();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Arme__Group__12"


    // $ANTLR start "rule__Arme__Group__12__Impl"
    // InternalArmurerieDsl.g:897:1: rule__Arme__Group__12__Impl : ( ( ( rule__Arme__ComposantsAssignment_12 ) ) ( ( rule__Arme__ComposantsAssignment_12 )* ) ) ;
    public final void rule__Arme__Group__12__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalArmurerieDsl.g:901:1: ( ( ( ( rule__Arme__ComposantsAssignment_12 ) ) ( ( rule__Arme__ComposantsAssignment_12 )* ) ) )
            // InternalArmurerieDsl.g:902:1: ( ( ( rule__Arme__ComposantsAssignment_12 ) ) ( ( rule__Arme__ComposantsAssignment_12 )* ) )
            {
            // InternalArmurerieDsl.g:902:1: ( ( ( rule__Arme__ComposantsAssignment_12 ) ) ( ( rule__Arme__ComposantsAssignment_12 )* ) )
            // InternalArmurerieDsl.g:903:2: ( ( rule__Arme__ComposantsAssignment_12 ) ) ( ( rule__Arme__ComposantsAssignment_12 )* )
            {
            // InternalArmurerieDsl.g:903:2: ( ( rule__Arme__ComposantsAssignment_12 ) )
            // InternalArmurerieDsl.g:904:3: ( rule__Arme__ComposantsAssignment_12 )
            {
             before(grammarAccess.getArmeAccess().getComposantsAssignment_12()); 
            // InternalArmurerieDsl.g:905:3: ( rule__Arme__ComposantsAssignment_12 )
            // InternalArmurerieDsl.g:905:4: rule__Arme__ComposantsAssignment_12
            {
            pushFollow(FOLLOW_13);
            rule__Arme__ComposantsAssignment_12();

            state._fsp--;


            }

             after(grammarAccess.getArmeAccess().getComposantsAssignment_12()); 

            }

            // InternalArmurerieDsl.g:908:2: ( ( rule__Arme__ComposantsAssignment_12 )* )
            // InternalArmurerieDsl.g:909:3: ( rule__Arme__ComposantsAssignment_12 )*
            {
             before(grammarAccess.getArmeAccess().getComposantsAssignment_12()); 
            // InternalArmurerieDsl.g:910:3: ( rule__Arme__ComposantsAssignment_12 )*
            loop8:
            do {
                int alt8=2;
                int LA8_0 = input.LA(1);

                if ( (LA8_0==23) ) {
                    alt8=1;
                }


                switch (alt8) {
            	case 1 :
            	    // InternalArmurerieDsl.g:910:4: rule__Arme__ComposantsAssignment_12
            	    {
            	    pushFollow(FOLLOW_13);
            	    rule__Arme__ComposantsAssignment_12();

            	    state._fsp--;


            	    }
            	    break;

            	default :
            	    break loop8;
                }
            } while (true);

             after(grammarAccess.getArmeAccess().getComposantsAssignment_12()); 

            }


            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Arme__Group__12__Impl"


    // $ANTLR start "rule__Arme__Group__13"
    // InternalArmurerieDsl.g:919:1: rule__Arme__Group__13 : rule__Arme__Group__13__Impl ;
    public final void rule__Arme__Group__13() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalArmurerieDsl.g:923:1: ( rule__Arme__Group__13__Impl )
            // InternalArmurerieDsl.g:924:2: rule__Arme__Group__13__Impl
            {
            pushFollow(FOLLOW_2);
            rule__Arme__Group__13__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Arme__Group__13"


    // $ANTLR start "rule__Arme__Group__13__Impl"
    // InternalArmurerieDsl.g:930:1: rule__Arme__Group__13__Impl : ( '}' ) ;
    public final void rule__Arme__Group__13__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalArmurerieDsl.g:934:1: ( ( '}' ) )
            // InternalArmurerieDsl.g:935:1: ( '}' )
            {
            // InternalArmurerieDsl.g:935:1: ( '}' )
            // InternalArmurerieDsl.g:936:2: '}'
            {
             before(grammarAccess.getArmeAccess().getRightCurlyBracketKeyword_13()); 
            match(input,16,FOLLOW_2); 
             after(grammarAccess.getArmeAccess().getRightCurlyBracketKeyword_13()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Arme__Group__13__Impl"


    // $ANTLR start "rule__Arme__Group_8__0"
    // InternalArmurerieDsl.g:946:1: rule__Arme__Group_8__0 : rule__Arme__Group_8__0__Impl rule__Arme__Group_8__1 ;
    public final void rule__Arme__Group_8__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalArmurerieDsl.g:950:1: ( rule__Arme__Group_8__0__Impl rule__Arme__Group_8__1 )
            // InternalArmurerieDsl.g:951:2: rule__Arme__Group_8__0__Impl rule__Arme__Group_8__1
            {
            pushFollow(FOLLOW_3);
            rule__Arme__Group_8__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Arme__Group_8__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Arme__Group_8__0"


    // $ANTLR start "rule__Arme__Group_8__0__Impl"
    // InternalArmurerieDsl.g:958:1: rule__Arme__Group_8__0__Impl : ( 'fabricant' ) ;
    public final void rule__Arme__Group_8__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalArmurerieDsl.g:962:1: ( ( 'fabricant' ) )
            // InternalArmurerieDsl.g:963:1: ( 'fabricant' )
            {
            // InternalArmurerieDsl.g:963:1: ( 'fabricant' )
            // InternalArmurerieDsl.g:964:2: 'fabricant'
            {
             before(grammarAccess.getArmeAccess().getFabricantKeyword_8_0()); 
            match(input,21,FOLLOW_2); 
             after(grammarAccess.getArmeAccess().getFabricantKeyword_8_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Arme__Group_8__0__Impl"


    // $ANTLR start "rule__Arme__Group_8__1"
    // InternalArmurerieDsl.g:973:1: rule__Arme__Group_8__1 : rule__Arme__Group_8__1__Impl ;
    public final void rule__Arme__Group_8__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalArmurerieDsl.g:977:1: ( rule__Arme__Group_8__1__Impl )
            // InternalArmurerieDsl.g:978:2: rule__Arme__Group_8__1__Impl
            {
            pushFollow(FOLLOW_2);
            rule__Arme__Group_8__1__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Arme__Group_8__1"


    // $ANTLR start "rule__Arme__Group_8__1__Impl"
    // InternalArmurerieDsl.g:984:1: rule__Arme__Group_8__1__Impl : ( ( rule__Arme__FabricantAssignment_8_1 ) ) ;
    public final void rule__Arme__Group_8__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalArmurerieDsl.g:988:1: ( ( ( rule__Arme__FabricantAssignment_8_1 ) ) )
            // InternalArmurerieDsl.g:989:1: ( ( rule__Arme__FabricantAssignment_8_1 ) )
            {
            // InternalArmurerieDsl.g:989:1: ( ( rule__Arme__FabricantAssignment_8_1 ) )
            // InternalArmurerieDsl.g:990:2: ( rule__Arme__FabricantAssignment_8_1 )
            {
             before(grammarAccess.getArmeAccess().getFabricantAssignment_8_1()); 
            // InternalArmurerieDsl.g:991:2: ( rule__Arme__FabricantAssignment_8_1 )
            // InternalArmurerieDsl.g:991:3: rule__Arme__FabricantAssignment_8_1
            {
            pushFollow(FOLLOW_2);
            rule__Arme__FabricantAssignment_8_1();

            state._fsp--;


            }

             after(grammarAccess.getArmeAccess().getFabricantAssignment_8_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Arme__Group_8__1__Impl"


    // $ANTLR start "rule__Arme__Group_9__0"
    // InternalArmurerieDsl.g:1000:1: rule__Arme__Group_9__0 : rule__Arme__Group_9__0__Impl rule__Arme__Group_9__1 ;
    public final void rule__Arme__Group_9__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalArmurerieDsl.g:1004:1: ( rule__Arme__Group_9__0__Impl rule__Arme__Group_9__1 )
            // InternalArmurerieDsl.g:1005:2: rule__Arme__Group_9__0__Impl rule__Arme__Group_9__1
            {
            pushFollow(FOLLOW_3);
            rule__Arme__Group_9__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Arme__Group_9__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Arme__Group_9__0"


    // $ANTLR start "rule__Arme__Group_9__0__Impl"
    // InternalArmurerieDsl.g:1012:1: rule__Arme__Group_9__0__Impl : ( 'pays' ) ;
    public final void rule__Arme__Group_9__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalArmurerieDsl.g:1016:1: ( ( 'pays' ) )
            // InternalArmurerieDsl.g:1017:1: ( 'pays' )
            {
            // InternalArmurerieDsl.g:1017:1: ( 'pays' )
            // InternalArmurerieDsl.g:1018:2: 'pays'
            {
             before(grammarAccess.getArmeAccess().getPaysKeyword_9_0()); 
            match(input,22,FOLLOW_2); 
             after(grammarAccess.getArmeAccess().getPaysKeyword_9_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Arme__Group_9__0__Impl"


    // $ANTLR start "rule__Arme__Group_9__1"
    // InternalArmurerieDsl.g:1027:1: rule__Arme__Group_9__1 : rule__Arme__Group_9__1__Impl ;
    public final void rule__Arme__Group_9__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalArmurerieDsl.g:1031:1: ( rule__Arme__Group_9__1__Impl )
            // InternalArmurerieDsl.g:1032:2: rule__Arme__Group_9__1__Impl
            {
            pushFollow(FOLLOW_2);
            rule__Arme__Group_9__1__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Arme__Group_9__1"


    // $ANTLR start "rule__Arme__Group_9__1__Impl"
    // InternalArmurerieDsl.g:1038:1: rule__Arme__Group_9__1__Impl : ( ( rule__Arme__PaysOrigineAssignment_9_1 ) ) ;
    public final void rule__Arme__Group_9__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalArmurerieDsl.g:1042:1: ( ( ( rule__Arme__PaysOrigineAssignment_9_1 ) ) )
            // InternalArmurerieDsl.g:1043:1: ( ( rule__Arme__PaysOrigineAssignment_9_1 ) )
            {
            // InternalArmurerieDsl.g:1043:1: ( ( rule__Arme__PaysOrigineAssignment_9_1 ) )
            // InternalArmurerieDsl.g:1044:2: ( rule__Arme__PaysOrigineAssignment_9_1 )
            {
             before(grammarAccess.getArmeAccess().getPaysOrigineAssignment_9_1()); 
            // InternalArmurerieDsl.g:1045:2: ( rule__Arme__PaysOrigineAssignment_9_1 )
            // InternalArmurerieDsl.g:1045:3: rule__Arme__PaysOrigineAssignment_9_1
            {
            pushFollow(FOLLOW_2);
            rule__Arme__PaysOrigineAssignment_9_1();

            state._fsp--;


            }

             after(grammarAccess.getArmeAccess().getPaysOrigineAssignment_9_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Arme__Group_9__1__Impl"


    // $ANTLR start "rule__Arme__Group_10__0"
    // InternalArmurerieDsl.g:1054:1: rule__Arme__Group_10__0 : rule__Arme__Group_10__0__Impl rule__Arme__Group_10__1 ;
    public final void rule__Arme__Group_10__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalArmurerieDsl.g:1058:1: ( rule__Arme__Group_10__0__Impl rule__Arme__Group_10__1 )
            // InternalArmurerieDsl.g:1059:2: rule__Arme__Group_10__0__Impl rule__Arme__Group_10__1
            {
            pushFollow(FOLLOW_3);
            rule__Arme__Group_10__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Arme__Group_10__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Arme__Group_10__0"


    // $ANTLR start "rule__Arme__Group_10__0__Impl"
    // InternalArmurerieDsl.g:1066:1: rule__Arme__Group_10__0__Impl : ( 'description' ) ;
    public final void rule__Arme__Group_10__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalArmurerieDsl.g:1070:1: ( ( 'description' ) )
            // InternalArmurerieDsl.g:1071:1: ( 'description' )
            {
            // InternalArmurerieDsl.g:1071:1: ( 'description' )
            // InternalArmurerieDsl.g:1072:2: 'description'
            {
             before(grammarAccess.getArmeAccess().getDescriptionKeyword_10_0()); 
            match(input,18,FOLLOW_2); 
             after(grammarAccess.getArmeAccess().getDescriptionKeyword_10_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Arme__Group_10__0__Impl"


    // $ANTLR start "rule__Arme__Group_10__1"
    // InternalArmurerieDsl.g:1081:1: rule__Arme__Group_10__1 : rule__Arme__Group_10__1__Impl ;
    public final void rule__Arme__Group_10__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalArmurerieDsl.g:1085:1: ( rule__Arme__Group_10__1__Impl )
            // InternalArmurerieDsl.g:1086:2: rule__Arme__Group_10__1__Impl
            {
            pushFollow(FOLLOW_2);
            rule__Arme__Group_10__1__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Arme__Group_10__1"


    // $ANTLR start "rule__Arme__Group_10__1__Impl"
    // InternalArmurerieDsl.g:1092:1: rule__Arme__Group_10__1__Impl : ( ( rule__Arme__DescriptionAssignment_10_1 ) ) ;
    public final void rule__Arme__Group_10__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalArmurerieDsl.g:1096:1: ( ( ( rule__Arme__DescriptionAssignment_10_1 ) ) )
            // InternalArmurerieDsl.g:1097:1: ( ( rule__Arme__DescriptionAssignment_10_1 ) )
            {
            // InternalArmurerieDsl.g:1097:1: ( ( rule__Arme__DescriptionAssignment_10_1 ) )
            // InternalArmurerieDsl.g:1098:2: ( rule__Arme__DescriptionAssignment_10_1 )
            {
             before(grammarAccess.getArmeAccess().getDescriptionAssignment_10_1()); 
            // InternalArmurerieDsl.g:1099:2: ( rule__Arme__DescriptionAssignment_10_1 )
            // InternalArmurerieDsl.g:1099:3: rule__Arme__DescriptionAssignment_10_1
            {
            pushFollow(FOLLOW_2);
            rule__Arme__DescriptionAssignment_10_1();

            state._fsp--;


            }

             after(grammarAccess.getArmeAccess().getDescriptionAssignment_10_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Arme__Group_10__1__Impl"


    // $ANTLR start "rule__Composant__Group__0"
    // InternalArmurerieDsl.g:1108:1: rule__Composant__Group__0 : rule__Composant__Group__0__Impl rule__Composant__Group__1 ;
    public final void rule__Composant__Group__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalArmurerieDsl.g:1112:1: ( rule__Composant__Group__0__Impl rule__Composant__Group__1 )
            // InternalArmurerieDsl.g:1113:2: rule__Composant__Group__0__Impl rule__Composant__Group__1
            {
            pushFollow(FOLLOW_3);
            rule__Composant__Group__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Composant__Group__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Composant__Group__0"


    // $ANTLR start "rule__Composant__Group__0__Impl"
    // InternalArmurerieDsl.g:1120:1: rule__Composant__Group__0__Impl : ( 'composant' ) ;
    public final void rule__Composant__Group__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalArmurerieDsl.g:1124:1: ( ( 'composant' ) )
            // InternalArmurerieDsl.g:1125:1: ( 'composant' )
            {
            // InternalArmurerieDsl.g:1125:1: ( 'composant' )
            // InternalArmurerieDsl.g:1126:2: 'composant'
            {
             before(grammarAccess.getComposantAccess().getComposantKeyword_0()); 
            match(input,23,FOLLOW_2); 
             after(grammarAccess.getComposantAccess().getComposantKeyword_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Composant__Group__0__Impl"


    // $ANTLR start "rule__Composant__Group__1"
    // InternalArmurerieDsl.g:1135:1: rule__Composant__Group__1 : rule__Composant__Group__1__Impl rule__Composant__Group__2 ;
    public final void rule__Composant__Group__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalArmurerieDsl.g:1139:1: ( rule__Composant__Group__1__Impl rule__Composant__Group__2 )
            // InternalArmurerieDsl.g:1140:2: rule__Composant__Group__1__Impl rule__Composant__Group__2
            {
            pushFollow(FOLLOW_4);
            rule__Composant__Group__1__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Composant__Group__2();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Composant__Group__1"


    // $ANTLR start "rule__Composant__Group__1__Impl"
    // InternalArmurerieDsl.g:1147:1: rule__Composant__Group__1__Impl : ( ( rule__Composant__NomAssignment_1 ) ) ;
    public final void rule__Composant__Group__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalArmurerieDsl.g:1151:1: ( ( ( rule__Composant__NomAssignment_1 ) ) )
            // InternalArmurerieDsl.g:1152:1: ( ( rule__Composant__NomAssignment_1 ) )
            {
            // InternalArmurerieDsl.g:1152:1: ( ( rule__Composant__NomAssignment_1 ) )
            // InternalArmurerieDsl.g:1153:2: ( rule__Composant__NomAssignment_1 )
            {
             before(grammarAccess.getComposantAccess().getNomAssignment_1()); 
            // InternalArmurerieDsl.g:1154:2: ( rule__Composant__NomAssignment_1 )
            // InternalArmurerieDsl.g:1154:3: rule__Composant__NomAssignment_1
            {
            pushFollow(FOLLOW_2);
            rule__Composant__NomAssignment_1();

            state._fsp--;


            }

             after(grammarAccess.getComposantAccess().getNomAssignment_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Composant__Group__1__Impl"


    // $ANTLR start "rule__Composant__Group__2"
    // InternalArmurerieDsl.g:1162:1: rule__Composant__Group__2 : rule__Composant__Group__2__Impl rule__Composant__Group__3 ;
    public final void rule__Composant__Group__2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalArmurerieDsl.g:1166:1: ( rule__Composant__Group__2__Impl rule__Composant__Group__3 )
            // InternalArmurerieDsl.g:1167:2: rule__Composant__Group__2__Impl rule__Composant__Group__3
            {
            pushFollow(FOLLOW_14);
            rule__Composant__Group__2__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Composant__Group__3();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Composant__Group__2"


    // $ANTLR start "rule__Composant__Group__2__Impl"
    // InternalArmurerieDsl.g:1174:1: rule__Composant__Group__2__Impl : ( '{' ) ;
    public final void rule__Composant__Group__2__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalArmurerieDsl.g:1178:1: ( ( '{' ) )
            // InternalArmurerieDsl.g:1179:1: ( '{' )
            {
            // InternalArmurerieDsl.g:1179:1: ( '{' )
            // InternalArmurerieDsl.g:1180:2: '{'
            {
             before(grammarAccess.getComposantAccess().getLeftCurlyBracketKeyword_2()); 
            match(input,15,FOLLOW_2); 
             after(grammarAccess.getComposantAccess().getLeftCurlyBracketKeyword_2()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Composant__Group__2__Impl"


    // $ANTLR start "rule__Composant__Group__3"
    // InternalArmurerieDsl.g:1189:1: rule__Composant__Group__3 : rule__Composant__Group__3__Impl rule__Composant__Group__4 ;
    public final void rule__Composant__Group__3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalArmurerieDsl.g:1193:1: ( rule__Composant__Group__3__Impl rule__Composant__Group__4 )
            // InternalArmurerieDsl.g:1194:2: rule__Composant__Group__3__Impl rule__Composant__Group__4
            {
            pushFollow(FOLLOW_14);
            rule__Composant__Group__3__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Composant__Group__4();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Composant__Group__3"


    // $ANTLR start "rule__Composant__Group__3__Impl"
    // InternalArmurerieDsl.g:1201:1: rule__Composant__Group__3__Impl : ( ( rule__Composant__Group_3__0 )? ) ;
    public final void rule__Composant__Group__3__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalArmurerieDsl.g:1205:1: ( ( ( rule__Composant__Group_3__0 )? ) )
            // InternalArmurerieDsl.g:1206:1: ( ( rule__Composant__Group_3__0 )? )
            {
            // InternalArmurerieDsl.g:1206:1: ( ( rule__Composant__Group_3__0 )? )
            // InternalArmurerieDsl.g:1207:2: ( rule__Composant__Group_3__0 )?
            {
             before(grammarAccess.getComposantAccess().getGroup_3()); 
            // InternalArmurerieDsl.g:1208:2: ( rule__Composant__Group_3__0 )?
            int alt9=2;
            int LA9_0 = input.LA(1);

            if ( (LA9_0==24) ) {
                alt9=1;
            }
            switch (alt9) {
                case 1 :
                    // InternalArmurerieDsl.g:1208:3: rule__Composant__Group_3__0
                    {
                    pushFollow(FOLLOW_2);
                    rule__Composant__Group_3__0();

                    state._fsp--;


                    }
                    break;

            }

             after(grammarAccess.getComposantAccess().getGroup_3()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Composant__Group__3__Impl"


    // $ANTLR start "rule__Composant__Group__4"
    // InternalArmurerieDsl.g:1216:1: rule__Composant__Group__4 : rule__Composant__Group__4__Impl rule__Composant__Group__5 ;
    public final void rule__Composant__Group__4() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalArmurerieDsl.g:1220:1: ( rule__Composant__Group__4__Impl rule__Composant__Group__5 )
            // InternalArmurerieDsl.g:1221:2: rule__Composant__Group__4__Impl rule__Composant__Group__5
            {
            pushFollow(FOLLOW_14);
            rule__Composant__Group__4__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Composant__Group__5();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Composant__Group__4"


    // $ANTLR start "rule__Composant__Group__4__Impl"
    // InternalArmurerieDsl.g:1228:1: rule__Composant__Group__4__Impl : ( ( rule__Composant__Group_4__0 )? ) ;
    public final void rule__Composant__Group__4__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalArmurerieDsl.g:1232:1: ( ( ( rule__Composant__Group_4__0 )? ) )
            // InternalArmurerieDsl.g:1233:1: ( ( rule__Composant__Group_4__0 )? )
            {
            // InternalArmurerieDsl.g:1233:1: ( ( rule__Composant__Group_4__0 )? )
            // InternalArmurerieDsl.g:1234:2: ( rule__Composant__Group_4__0 )?
            {
             before(grammarAccess.getComposantAccess().getGroup_4()); 
            // InternalArmurerieDsl.g:1235:2: ( rule__Composant__Group_4__0 )?
            int alt10=2;
            int LA10_0 = input.LA(1);

            if ( (LA10_0==25) ) {
                alt10=1;
            }
            switch (alt10) {
                case 1 :
                    // InternalArmurerieDsl.g:1235:3: rule__Composant__Group_4__0
                    {
                    pushFollow(FOLLOW_2);
                    rule__Composant__Group_4__0();

                    state._fsp--;


                    }
                    break;

            }

             after(grammarAccess.getComposantAccess().getGroup_4()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Composant__Group__4__Impl"


    // $ANTLR start "rule__Composant__Group__5"
    // InternalArmurerieDsl.g:1243:1: rule__Composant__Group__5 : rule__Composant__Group__5__Impl rule__Composant__Group__6 ;
    public final void rule__Composant__Group__5() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalArmurerieDsl.g:1247:1: ( rule__Composant__Group__5__Impl rule__Composant__Group__6 )
            // InternalArmurerieDsl.g:1248:2: rule__Composant__Group__5__Impl rule__Composant__Group__6
            {
            pushFollow(FOLLOW_14);
            rule__Composant__Group__5__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Composant__Group__6();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Composant__Group__5"


    // $ANTLR start "rule__Composant__Group__5__Impl"
    // InternalArmurerieDsl.g:1255:1: rule__Composant__Group__5__Impl : ( ( rule__Composant__Group_5__0 )? ) ;
    public final void rule__Composant__Group__5__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalArmurerieDsl.g:1259:1: ( ( ( rule__Composant__Group_5__0 )? ) )
            // InternalArmurerieDsl.g:1260:1: ( ( rule__Composant__Group_5__0 )? )
            {
            // InternalArmurerieDsl.g:1260:1: ( ( rule__Composant__Group_5__0 )? )
            // InternalArmurerieDsl.g:1261:2: ( rule__Composant__Group_5__0 )?
            {
             before(grammarAccess.getComposantAccess().getGroup_5()); 
            // InternalArmurerieDsl.g:1262:2: ( rule__Composant__Group_5__0 )?
            int alt11=2;
            int LA11_0 = input.LA(1);

            if ( (LA11_0==18) ) {
                alt11=1;
            }
            switch (alt11) {
                case 1 :
                    // InternalArmurerieDsl.g:1262:3: rule__Composant__Group_5__0
                    {
                    pushFollow(FOLLOW_2);
                    rule__Composant__Group_5__0();

                    state._fsp--;


                    }
                    break;

            }

             after(grammarAccess.getComposantAccess().getGroup_5()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Composant__Group__5__Impl"


    // $ANTLR start "rule__Composant__Group__6"
    // InternalArmurerieDsl.g:1270:1: rule__Composant__Group__6 : rule__Composant__Group__6__Impl rule__Composant__Group__7 ;
    public final void rule__Composant__Group__6() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalArmurerieDsl.g:1274:1: ( rule__Composant__Group__6__Impl rule__Composant__Group__7 )
            // InternalArmurerieDsl.g:1275:2: rule__Composant__Group__6__Impl rule__Composant__Group__7
            {
            pushFollow(FOLLOW_14);
            rule__Composant__Group__6__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Composant__Group__7();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Composant__Group__6"


    // $ANTLR start "rule__Composant__Group__6__Impl"
    // InternalArmurerieDsl.g:1282:1: rule__Composant__Group__6__Impl : ( ( rule__Composant__Modele3DAssignment_6 )? ) ;
    public final void rule__Composant__Group__6__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalArmurerieDsl.g:1286:1: ( ( ( rule__Composant__Modele3DAssignment_6 )? ) )
            // InternalArmurerieDsl.g:1287:1: ( ( rule__Composant__Modele3DAssignment_6 )? )
            {
            // InternalArmurerieDsl.g:1287:1: ( ( rule__Composant__Modele3DAssignment_6 )? )
            // InternalArmurerieDsl.g:1288:2: ( rule__Composant__Modele3DAssignment_6 )?
            {
             before(grammarAccess.getComposantAccess().getModele3DAssignment_6()); 
            // InternalArmurerieDsl.g:1289:2: ( rule__Composant__Modele3DAssignment_6 )?
            int alt12=2;
            int LA12_0 = input.LA(1);

            if ( (LA12_0==27) ) {
                alt12=1;
            }
            switch (alt12) {
                case 1 :
                    // InternalArmurerieDsl.g:1289:3: rule__Composant__Modele3DAssignment_6
                    {
                    pushFollow(FOLLOW_2);
                    rule__Composant__Modele3DAssignment_6();

                    state._fsp--;


                    }
                    break;

            }

             after(grammarAccess.getComposantAccess().getModele3DAssignment_6()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Composant__Group__6__Impl"


    // $ANTLR start "rule__Composant__Group__7"
    // InternalArmurerieDsl.g:1297:1: rule__Composant__Group__7 : rule__Composant__Group__7__Impl rule__Composant__Group__8 ;
    public final void rule__Composant__Group__7() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalArmurerieDsl.g:1301:1: ( rule__Composant__Group__7__Impl rule__Composant__Group__8 )
            // InternalArmurerieDsl.g:1302:2: rule__Composant__Group__7__Impl rule__Composant__Group__8
            {
            pushFollow(FOLLOW_14);
            rule__Composant__Group__7__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Composant__Group__8();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Composant__Group__7"


    // $ANTLR start "rule__Composant__Group__7__Impl"
    // InternalArmurerieDsl.g:1309:1: rule__Composant__Group__7__Impl : ( ( rule__Composant__SousComposantsAssignment_7 )* ) ;
    public final void rule__Composant__Group__7__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalArmurerieDsl.g:1313:1: ( ( ( rule__Composant__SousComposantsAssignment_7 )* ) )
            // InternalArmurerieDsl.g:1314:1: ( ( rule__Composant__SousComposantsAssignment_7 )* )
            {
            // InternalArmurerieDsl.g:1314:1: ( ( rule__Composant__SousComposantsAssignment_7 )* )
            // InternalArmurerieDsl.g:1315:2: ( rule__Composant__SousComposantsAssignment_7 )*
            {
             before(grammarAccess.getComposantAccess().getSousComposantsAssignment_7()); 
            // InternalArmurerieDsl.g:1316:2: ( rule__Composant__SousComposantsAssignment_7 )*
            loop13:
            do {
                int alt13=2;
                int LA13_0 = input.LA(1);

                if ( (LA13_0==23) ) {
                    alt13=1;
                }


                switch (alt13) {
            	case 1 :
            	    // InternalArmurerieDsl.g:1316:3: rule__Composant__SousComposantsAssignment_7
            	    {
            	    pushFollow(FOLLOW_13);
            	    rule__Composant__SousComposantsAssignment_7();

            	    state._fsp--;


            	    }
            	    break;

            	default :
            	    break loop13;
                }
            } while (true);

             after(grammarAccess.getComposantAccess().getSousComposantsAssignment_7()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Composant__Group__7__Impl"


    // $ANTLR start "rule__Composant__Group__8"
    // InternalArmurerieDsl.g:1324:1: rule__Composant__Group__8 : rule__Composant__Group__8__Impl ;
    public final void rule__Composant__Group__8() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalArmurerieDsl.g:1328:1: ( rule__Composant__Group__8__Impl )
            // InternalArmurerieDsl.g:1329:2: rule__Composant__Group__8__Impl
            {
            pushFollow(FOLLOW_2);
            rule__Composant__Group__8__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Composant__Group__8"


    // $ANTLR start "rule__Composant__Group__8__Impl"
    // InternalArmurerieDsl.g:1335:1: rule__Composant__Group__8__Impl : ( '}' ) ;
    public final void rule__Composant__Group__8__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalArmurerieDsl.g:1339:1: ( ( '}' ) )
            // InternalArmurerieDsl.g:1340:1: ( '}' )
            {
            // InternalArmurerieDsl.g:1340:1: ( '}' )
            // InternalArmurerieDsl.g:1341:2: '}'
            {
             before(grammarAccess.getComposantAccess().getRightCurlyBracketKeyword_8()); 
            match(input,16,FOLLOW_2); 
             after(grammarAccess.getComposantAccess().getRightCurlyBracketKeyword_8()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Composant__Group__8__Impl"


    // $ANTLR start "rule__Composant__Group_3__0"
    // InternalArmurerieDsl.g:1351:1: rule__Composant__Group_3__0 : rule__Composant__Group_3__0__Impl rule__Composant__Group_3__1 ;
    public final void rule__Composant__Group_3__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalArmurerieDsl.g:1355:1: ( rule__Composant__Group_3__0__Impl rule__Composant__Group_3__1 )
            // InternalArmurerieDsl.g:1356:2: rule__Composant__Group_3__0__Impl rule__Composant__Group_3__1
            {
            pushFollow(FOLLOW_3);
            rule__Composant__Group_3__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Composant__Group_3__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Composant__Group_3__0"


    // $ANTLR start "rule__Composant__Group_3__0__Impl"
    // InternalArmurerieDsl.g:1363:1: rule__Composant__Group_3__0__Impl : ( 'materiau' ) ;
    public final void rule__Composant__Group_3__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalArmurerieDsl.g:1367:1: ( ( 'materiau' ) )
            // InternalArmurerieDsl.g:1368:1: ( 'materiau' )
            {
            // InternalArmurerieDsl.g:1368:1: ( 'materiau' )
            // InternalArmurerieDsl.g:1369:2: 'materiau'
            {
             before(grammarAccess.getComposantAccess().getMateriauKeyword_3_0()); 
            match(input,24,FOLLOW_2); 
             after(grammarAccess.getComposantAccess().getMateriauKeyword_3_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Composant__Group_3__0__Impl"


    // $ANTLR start "rule__Composant__Group_3__1"
    // InternalArmurerieDsl.g:1378:1: rule__Composant__Group_3__1 : rule__Composant__Group_3__1__Impl ;
    public final void rule__Composant__Group_3__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalArmurerieDsl.g:1382:1: ( rule__Composant__Group_3__1__Impl )
            // InternalArmurerieDsl.g:1383:2: rule__Composant__Group_3__1__Impl
            {
            pushFollow(FOLLOW_2);
            rule__Composant__Group_3__1__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Composant__Group_3__1"


    // $ANTLR start "rule__Composant__Group_3__1__Impl"
    // InternalArmurerieDsl.g:1389:1: rule__Composant__Group_3__1__Impl : ( ( rule__Composant__MateriauAssignment_3_1 ) ) ;
    public final void rule__Composant__Group_3__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalArmurerieDsl.g:1393:1: ( ( ( rule__Composant__MateriauAssignment_3_1 ) ) )
            // InternalArmurerieDsl.g:1394:1: ( ( rule__Composant__MateriauAssignment_3_1 ) )
            {
            // InternalArmurerieDsl.g:1394:1: ( ( rule__Composant__MateriauAssignment_3_1 ) )
            // InternalArmurerieDsl.g:1395:2: ( rule__Composant__MateriauAssignment_3_1 )
            {
             before(grammarAccess.getComposantAccess().getMateriauAssignment_3_1()); 
            // InternalArmurerieDsl.g:1396:2: ( rule__Composant__MateriauAssignment_3_1 )
            // InternalArmurerieDsl.g:1396:3: rule__Composant__MateriauAssignment_3_1
            {
            pushFollow(FOLLOW_2);
            rule__Composant__MateriauAssignment_3_1();

            state._fsp--;


            }

             after(grammarAccess.getComposantAccess().getMateriauAssignment_3_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Composant__Group_3__1__Impl"


    // $ANTLR start "rule__Composant__Group_4__0"
    // InternalArmurerieDsl.g:1405:1: rule__Composant__Group_4__0 : rule__Composant__Group_4__0__Impl rule__Composant__Group_4__1 ;
    public final void rule__Composant__Group_4__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalArmurerieDsl.g:1409:1: ( rule__Composant__Group_4__0__Impl rule__Composant__Group_4__1 )
            // InternalArmurerieDsl.g:1410:2: rule__Composant__Group_4__0__Impl rule__Composant__Group_4__1
            {
            pushFollow(FOLLOW_15);
            rule__Composant__Group_4__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Composant__Group_4__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Composant__Group_4__0"


    // $ANTLR start "rule__Composant__Group_4__0__Impl"
    // InternalArmurerieDsl.g:1417:1: rule__Composant__Group_4__0__Impl : ( 'poids' ) ;
    public final void rule__Composant__Group_4__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalArmurerieDsl.g:1421:1: ( ( 'poids' ) )
            // InternalArmurerieDsl.g:1422:1: ( 'poids' )
            {
            // InternalArmurerieDsl.g:1422:1: ( 'poids' )
            // InternalArmurerieDsl.g:1423:2: 'poids'
            {
             before(grammarAccess.getComposantAccess().getPoidsKeyword_4_0()); 
            match(input,25,FOLLOW_2); 
             after(grammarAccess.getComposantAccess().getPoidsKeyword_4_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Composant__Group_4__0__Impl"


    // $ANTLR start "rule__Composant__Group_4__1"
    // InternalArmurerieDsl.g:1432:1: rule__Composant__Group_4__1 : rule__Composant__Group_4__1__Impl rule__Composant__Group_4__2 ;
    public final void rule__Composant__Group_4__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalArmurerieDsl.g:1436:1: ( rule__Composant__Group_4__1__Impl rule__Composant__Group_4__2 )
            // InternalArmurerieDsl.g:1437:2: rule__Composant__Group_4__1__Impl rule__Composant__Group_4__2
            {
            pushFollow(FOLLOW_16);
            rule__Composant__Group_4__1__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Composant__Group_4__2();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Composant__Group_4__1"


    // $ANTLR start "rule__Composant__Group_4__1__Impl"
    // InternalArmurerieDsl.g:1444:1: rule__Composant__Group_4__1__Impl : ( ( rule__Composant__PoidsGrammesAssignment_4_1 ) ) ;
    public final void rule__Composant__Group_4__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalArmurerieDsl.g:1448:1: ( ( ( rule__Composant__PoidsGrammesAssignment_4_1 ) ) )
            // InternalArmurerieDsl.g:1449:1: ( ( rule__Composant__PoidsGrammesAssignment_4_1 ) )
            {
            // InternalArmurerieDsl.g:1449:1: ( ( rule__Composant__PoidsGrammesAssignment_4_1 ) )
            // InternalArmurerieDsl.g:1450:2: ( rule__Composant__PoidsGrammesAssignment_4_1 )
            {
             before(grammarAccess.getComposantAccess().getPoidsGrammesAssignment_4_1()); 
            // InternalArmurerieDsl.g:1451:2: ( rule__Composant__PoidsGrammesAssignment_4_1 )
            // InternalArmurerieDsl.g:1451:3: rule__Composant__PoidsGrammesAssignment_4_1
            {
            pushFollow(FOLLOW_2);
            rule__Composant__PoidsGrammesAssignment_4_1();

            state._fsp--;


            }

             after(grammarAccess.getComposantAccess().getPoidsGrammesAssignment_4_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Composant__Group_4__1__Impl"


    // $ANTLR start "rule__Composant__Group_4__2"
    // InternalArmurerieDsl.g:1459:1: rule__Composant__Group_4__2 : rule__Composant__Group_4__2__Impl ;
    public final void rule__Composant__Group_4__2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalArmurerieDsl.g:1463:1: ( rule__Composant__Group_4__2__Impl )
            // InternalArmurerieDsl.g:1464:2: rule__Composant__Group_4__2__Impl
            {
            pushFollow(FOLLOW_2);
            rule__Composant__Group_4__2__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Composant__Group_4__2"


    // $ANTLR start "rule__Composant__Group_4__2__Impl"
    // InternalArmurerieDsl.g:1470:1: rule__Composant__Group_4__2__Impl : ( 'g' ) ;
    public final void rule__Composant__Group_4__2__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalArmurerieDsl.g:1474:1: ( ( 'g' ) )
            // InternalArmurerieDsl.g:1475:1: ( 'g' )
            {
            // InternalArmurerieDsl.g:1475:1: ( 'g' )
            // InternalArmurerieDsl.g:1476:2: 'g'
            {
             before(grammarAccess.getComposantAccess().getGKeyword_4_2()); 
            match(input,26,FOLLOW_2); 
             after(grammarAccess.getComposantAccess().getGKeyword_4_2()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Composant__Group_4__2__Impl"


    // $ANTLR start "rule__Composant__Group_5__0"
    // InternalArmurerieDsl.g:1486:1: rule__Composant__Group_5__0 : rule__Composant__Group_5__0__Impl rule__Composant__Group_5__1 ;
    public final void rule__Composant__Group_5__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalArmurerieDsl.g:1490:1: ( rule__Composant__Group_5__0__Impl rule__Composant__Group_5__1 )
            // InternalArmurerieDsl.g:1491:2: rule__Composant__Group_5__0__Impl rule__Composant__Group_5__1
            {
            pushFollow(FOLLOW_3);
            rule__Composant__Group_5__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Composant__Group_5__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Composant__Group_5__0"


    // $ANTLR start "rule__Composant__Group_5__0__Impl"
    // InternalArmurerieDsl.g:1498:1: rule__Composant__Group_5__0__Impl : ( 'description' ) ;
    public final void rule__Composant__Group_5__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalArmurerieDsl.g:1502:1: ( ( 'description' ) )
            // InternalArmurerieDsl.g:1503:1: ( 'description' )
            {
            // InternalArmurerieDsl.g:1503:1: ( 'description' )
            // InternalArmurerieDsl.g:1504:2: 'description'
            {
             before(grammarAccess.getComposantAccess().getDescriptionKeyword_5_0()); 
            match(input,18,FOLLOW_2); 
             after(grammarAccess.getComposantAccess().getDescriptionKeyword_5_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Composant__Group_5__0__Impl"


    // $ANTLR start "rule__Composant__Group_5__1"
    // InternalArmurerieDsl.g:1513:1: rule__Composant__Group_5__1 : rule__Composant__Group_5__1__Impl ;
    public final void rule__Composant__Group_5__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalArmurerieDsl.g:1517:1: ( rule__Composant__Group_5__1__Impl )
            // InternalArmurerieDsl.g:1518:2: rule__Composant__Group_5__1__Impl
            {
            pushFollow(FOLLOW_2);
            rule__Composant__Group_5__1__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Composant__Group_5__1"


    // $ANTLR start "rule__Composant__Group_5__1__Impl"
    // InternalArmurerieDsl.g:1524:1: rule__Composant__Group_5__1__Impl : ( ( rule__Composant__DescriptionAssignment_5_1 ) ) ;
    public final void rule__Composant__Group_5__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalArmurerieDsl.g:1528:1: ( ( ( rule__Composant__DescriptionAssignment_5_1 ) ) )
            // InternalArmurerieDsl.g:1529:1: ( ( rule__Composant__DescriptionAssignment_5_1 ) )
            {
            // InternalArmurerieDsl.g:1529:1: ( ( rule__Composant__DescriptionAssignment_5_1 ) )
            // InternalArmurerieDsl.g:1530:2: ( rule__Composant__DescriptionAssignment_5_1 )
            {
             before(grammarAccess.getComposantAccess().getDescriptionAssignment_5_1()); 
            // InternalArmurerieDsl.g:1531:2: ( rule__Composant__DescriptionAssignment_5_1 )
            // InternalArmurerieDsl.g:1531:3: rule__Composant__DescriptionAssignment_5_1
            {
            pushFollow(FOLLOW_2);
            rule__Composant__DescriptionAssignment_5_1();

            state._fsp--;


            }

             after(grammarAccess.getComposantAccess().getDescriptionAssignment_5_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Composant__Group_5__1__Impl"


    // $ANTLR start "rule__Modele3D__Group__0"
    // InternalArmurerieDsl.g:1540:1: rule__Modele3D__Group__0 : rule__Modele3D__Group__0__Impl rule__Modele3D__Group__1 ;
    public final void rule__Modele3D__Group__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalArmurerieDsl.g:1544:1: ( rule__Modele3D__Group__0__Impl rule__Modele3D__Group__1 )
            // InternalArmurerieDsl.g:1545:2: rule__Modele3D__Group__0__Impl rule__Modele3D__Group__1
            {
            pushFollow(FOLLOW_3);
            rule__Modele3D__Group__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Modele3D__Group__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Modele3D__Group__0"


    // $ANTLR start "rule__Modele3D__Group__0__Impl"
    // InternalArmurerieDsl.g:1552:1: rule__Modele3D__Group__0__Impl : ( 'modele3D' ) ;
    public final void rule__Modele3D__Group__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalArmurerieDsl.g:1556:1: ( ( 'modele3D' ) )
            // InternalArmurerieDsl.g:1557:1: ( 'modele3D' )
            {
            // InternalArmurerieDsl.g:1557:1: ( 'modele3D' )
            // InternalArmurerieDsl.g:1558:2: 'modele3D'
            {
             before(grammarAccess.getModele3DAccess().getModele3DKeyword_0()); 
            match(input,27,FOLLOW_2); 
             after(grammarAccess.getModele3DAccess().getModele3DKeyword_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Modele3D__Group__0__Impl"


    // $ANTLR start "rule__Modele3D__Group__1"
    // InternalArmurerieDsl.g:1567:1: rule__Modele3D__Group__1 : rule__Modele3D__Group__1__Impl rule__Modele3D__Group__2 ;
    public final void rule__Modele3D__Group__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalArmurerieDsl.g:1571:1: ( rule__Modele3D__Group__1__Impl rule__Modele3D__Group__2 )
            // InternalArmurerieDsl.g:1572:2: rule__Modele3D__Group__1__Impl rule__Modele3D__Group__2
            {
            pushFollow(FOLLOW_17);
            rule__Modele3D__Group__1__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Modele3D__Group__2();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Modele3D__Group__1"


    // $ANTLR start "rule__Modele3D__Group__1__Impl"
    // InternalArmurerieDsl.g:1579:1: rule__Modele3D__Group__1__Impl : ( ( rule__Modele3D__CheminFichierAssignment_1 ) ) ;
    public final void rule__Modele3D__Group__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalArmurerieDsl.g:1583:1: ( ( ( rule__Modele3D__CheminFichierAssignment_1 ) ) )
            // InternalArmurerieDsl.g:1584:1: ( ( rule__Modele3D__CheminFichierAssignment_1 ) )
            {
            // InternalArmurerieDsl.g:1584:1: ( ( rule__Modele3D__CheminFichierAssignment_1 ) )
            // InternalArmurerieDsl.g:1585:2: ( rule__Modele3D__CheminFichierAssignment_1 )
            {
             before(grammarAccess.getModele3DAccess().getCheminFichierAssignment_1()); 
            // InternalArmurerieDsl.g:1586:2: ( rule__Modele3D__CheminFichierAssignment_1 )
            // InternalArmurerieDsl.g:1586:3: rule__Modele3D__CheminFichierAssignment_1
            {
            pushFollow(FOLLOW_2);
            rule__Modele3D__CheminFichierAssignment_1();

            state._fsp--;


            }

             after(grammarAccess.getModele3DAccess().getCheminFichierAssignment_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Modele3D__Group__1__Impl"


    // $ANTLR start "rule__Modele3D__Group__2"
    // InternalArmurerieDsl.g:1594:1: rule__Modele3D__Group__2 : rule__Modele3D__Group__2__Impl rule__Modele3D__Group__3 ;
    public final void rule__Modele3D__Group__2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalArmurerieDsl.g:1598:1: ( rule__Modele3D__Group__2__Impl rule__Modele3D__Group__3 )
            // InternalArmurerieDsl.g:1599:2: rule__Modele3D__Group__2__Impl rule__Modele3D__Group__3
            {
            pushFollow(FOLLOW_18);
            rule__Modele3D__Group__2__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Modele3D__Group__3();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Modele3D__Group__2"


    // $ANTLR start "rule__Modele3D__Group__2__Impl"
    // InternalArmurerieDsl.g:1606:1: rule__Modele3D__Group__2__Impl : ( 'format' ) ;
    public final void rule__Modele3D__Group__2__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalArmurerieDsl.g:1610:1: ( ( 'format' ) )
            // InternalArmurerieDsl.g:1611:1: ( 'format' )
            {
            // InternalArmurerieDsl.g:1611:1: ( 'format' )
            // InternalArmurerieDsl.g:1612:2: 'format'
            {
             before(grammarAccess.getModele3DAccess().getFormatKeyword_2()); 
            match(input,28,FOLLOW_2); 
             after(grammarAccess.getModele3DAccess().getFormatKeyword_2()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Modele3D__Group__2__Impl"


    // $ANTLR start "rule__Modele3D__Group__3"
    // InternalArmurerieDsl.g:1621:1: rule__Modele3D__Group__3 : rule__Modele3D__Group__3__Impl rule__Modele3D__Group__4 ;
    public final void rule__Modele3D__Group__3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalArmurerieDsl.g:1625:1: ( rule__Modele3D__Group__3__Impl rule__Modele3D__Group__4 )
            // InternalArmurerieDsl.g:1626:2: rule__Modele3D__Group__3__Impl rule__Modele3D__Group__4
            {
            pushFollow(FOLLOW_19);
            rule__Modele3D__Group__3__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Modele3D__Group__4();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Modele3D__Group__3"


    // $ANTLR start "rule__Modele3D__Group__3__Impl"
    // InternalArmurerieDsl.g:1633:1: rule__Modele3D__Group__3__Impl : ( ( rule__Modele3D__FormatAssignment_3 ) ) ;
    public final void rule__Modele3D__Group__3__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalArmurerieDsl.g:1637:1: ( ( ( rule__Modele3D__FormatAssignment_3 ) ) )
            // InternalArmurerieDsl.g:1638:1: ( ( rule__Modele3D__FormatAssignment_3 ) )
            {
            // InternalArmurerieDsl.g:1638:1: ( ( rule__Modele3D__FormatAssignment_3 ) )
            // InternalArmurerieDsl.g:1639:2: ( rule__Modele3D__FormatAssignment_3 )
            {
             before(grammarAccess.getModele3DAccess().getFormatAssignment_3()); 
            // InternalArmurerieDsl.g:1640:2: ( rule__Modele3D__FormatAssignment_3 )
            // InternalArmurerieDsl.g:1640:3: rule__Modele3D__FormatAssignment_3
            {
            pushFollow(FOLLOW_2);
            rule__Modele3D__FormatAssignment_3();

            state._fsp--;


            }

             after(grammarAccess.getModele3DAccess().getFormatAssignment_3()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Modele3D__Group__3__Impl"


    // $ANTLR start "rule__Modele3D__Group__4"
    // InternalArmurerieDsl.g:1648:1: rule__Modele3D__Group__4 : rule__Modele3D__Group__4__Impl rule__Modele3D__Group__5 ;
    public final void rule__Modele3D__Group__4() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalArmurerieDsl.g:1652:1: ( rule__Modele3D__Group__4__Impl rule__Modele3D__Group__5 )
            // InternalArmurerieDsl.g:1653:2: rule__Modele3D__Group__4__Impl rule__Modele3D__Group__5
            {
            pushFollow(FOLLOW_19);
            rule__Modele3D__Group__4__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Modele3D__Group__5();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Modele3D__Group__4"


    // $ANTLR start "rule__Modele3D__Group__4__Impl"
    // InternalArmurerieDsl.g:1660:1: rule__Modele3D__Group__4__Impl : ( ( rule__Modele3D__Group_4__0 )? ) ;
    public final void rule__Modele3D__Group__4__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalArmurerieDsl.g:1664:1: ( ( ( rule__Modele3D__Group_4__0 )? ) )
            // InternalArmurerieDsl.g:1665:1: ( ( rule__Modele3D__Group_4__0 )? )
            {
            // InternalArmurerieDsl.g:1665:1: ( ( rule__Modele3D__Group_4__0 )? )
            // InternalArmurerieDsl.g:1666:2: ( rule__Modele3D__Group_4__0 )?
            {
             before(grammarAccess.getModele3DAccess().getGroup_4()); 
            // InternalArmurerieDsl.g:1667:2: ( rule__Modele3D__Group_4__0 )?
            int alt14=2;
            int LA14_0 = input.LA(1);

            if ( (LA14_0==29) ) {
                alt14=1;
            }
            switch (alt14) {
                case 1 :
                    // InternalArmurerieDsl.g:1667:3: rule__Modele3D__Group_4__0
                    {
                    pushFollow(FOLLOW_2);
                    rule__Modele3D__Group_4__0();

                    state._fsp--;


                    }
                    break;

            }

             after(grammarAccess.getModele3DAccess().getGroup_4()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Modele3D__Group__4__Impl"


    // $ANTLR start "rule__Modele3D__Group__5"
    // InternalArmurerieDsl.g:1675:1: rule__Modele3D__Group__5 : rule__Modele3D__Group__5__Impl ;
    public final void rule__Modele3D__Group__5() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalArmurerieDsl.g:1679:1: ( rule__Modele3D__Group__5__Impl )
            // InternalArmurerieDsl.g:1680:2: rule__Modele3D__Group__5__Impl
            {
            pushFollow(FOLLOW_2);
            rule__Modele3D__Group__5__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Modele3D__Group__5"


    // $ANTLR start "rule__Modele3D__Group__5__Impl"
    // InternalArmurerieDsl.g:1686:1: rule__Modele3D__Group__5__Impl : ( ( rule__Modele3D__Group_5__0 )? ) ;
    public final void rule__Modele3D__Group__5__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalArmurerieDsl.g:1690:1: ( ( ( rule__Modele3D__Group_5__0 )? ) )
            // InternalArmurerieDsl.g:1691:1: ( ( rule__Modele3D__Group_5__0 )? )
            {
            // InternalArmurerieDsl.g:1691:1: ( ( rule__Modele3D__Group_5__0 )? )
            // InternalArmurerieDsl.g:1692:2: ( rule__Modele3D__Group_5__0 )?
            {
             before(grammarAccess.getModele3DAccess().getGroup_5()); 
            // InternalArmurerieDsl.g:1693:2: ( rule__Modele3D__Group_5__0 )?
            int alt15=2;
            int LA15_0 = input.LA(1);

            if ( (LA15_0==30) ) {
                alt15=1;
            }
            switch (alt15) {
                case 1 :
                    // InternalArmurerieDsl.g:1693:3: rule__Modele3D__Group_5__0
                    {
                    pushFollow(FOLLOW_2);
                    rule__Modele3D__Group_5__0();

                    state._fsp--;


                    }
                    break;

            }

             after(grammarAccess.getModele3DAccess().getGroup_5()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Modele3D__Group__5__Impl"


    // $ANTLR start "rule__Modele3D__Group_4__0"
    // InternalArmurerieDsl.g:1702:1: rule__Modele3D__Group_4__0 : rule__Modele3D__Group_4__0__Impl rule__Modele3D__Group_4__1 ;
    public final void rule__Modele3D__Group_4__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalArmurerieDsl.g:1706:1: ( rule__Modele3D__Group_4__0__Impl rule__Modele3D__Group_4__1 )
            // InternalArmurerieDsl.g:1707:2: rule__Modele3D__Group_4__0__Impl rule__Modele3D__Group_4__1
            {
            pushFollow(FOLLOW_15);
            rule__Modele3D__Group_4__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Modele3D__Group_4__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Modele3D__Group_4__0"


    // $ANTLR start "rule__Modele3D__Group_4__0__Impl"
    // InternalArmurerieDsl.g:1714:1: rule__Modele3D__Group_4__0__Impl : ( 'echelle' ) ;
    public final void rule__Modele3D__Group_4__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalArmurerieDsl.g:1718:1: ( ( 'echelle' ) )
            // InternalArmurerieDsl.g:1719:1: ( 'echelle' )
            {
            // InternalArmurerieDsl.g:1719:1: ( 'echelle' )
            // InternalArmurerieDsl.g:1720:2: 'echelle'
            {
             before(grammarAccess.getModele3DAccess().getEchelleKeyword_4_0()); 
            match(input,29,FOLLOW_2); 
             after(grammarAccess.getModele3DAccess().getEchelleKeyword_4_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Modele3D__Group_4__0__Impl"


    // $ANTLR start "rule__Modele3D__Group_4__1"
    // InternalArmurerieDsl.g:1729:1: rule__Modele3D__Group_4__1 : rule__Modele3D__Group_4__1__Impl ;
    public final void rule__Modele3D__Group_4__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalArmurerieDsl.g:1733:1: ( rule__Modele3D__Group_4__1__Impl )
            // InternalArmurerieDsl.g:1734:2: rule__Modele3D__Group_4__1__Impl
            {
            pushFollow(FOLLOW_2);
            rule__Modele3D__Group_4__1__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Modele3D__Group_4__1"


    // $ANTLR start "rule__Modele3D__Group_4__1__Impl"
    // InternalArmurerieDsl.g:1740:1: rule__Modele3D__Group_4__1__Impl : ( ( rule__Modele3D__EchelleAssignment_4_1 ) ) ;
    public final void rule__Modele3D__Group_4__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalArmurerieDsl.g:1744:1: ( ( ( rule__Modele3D__EchelleAssignment_4_1 ) ) )
            // InternalArmurerieDsl.g:1745:1: ( ( rule__Modele3D__EchelleAssignment_4_1 ) )
            {
            // InternalArmurerieDsl.g:1745:1: ( ( rule__Modele3D__EchelleAssignment_4_1 ) )
            // InternalArmurerieDsl.g:1746:2: ( rule__Modele3D__EchelleAssignment_4_1 )
            {
             before(grammarAccess.getModele3DAccess().getEchelleAssignment_4_1()); 
            // InternalArmurerieDsl.g:1747:2: ( rule__Modele3D__EchelleAssignment_4_1 )
            // InternalArmurerieDsl.g:1747:3: rule__Modele3D__EchelleAssignment_4_1
            {
            pushFollow(FOLLOW_2);
            rule__Modele3D__EchelleAssignment_4_1();

            state._fsp--;


            }

             after(grammarAccess.getModele3DAccess().getEchelleAssignment_4_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Modele3D__Group_4__1__Impl"


    // $ANTLR start "rule__Modele3D__Group_5__0"
    // InternalArmurerieDsl.g:1756:1: rule__Modele3D__Group_5__0 : rule__Modele3D__Group_5__0__Impl rule__Modele3D__Group_5__1 ;
    public final void rule__Modele3D__Group_5__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalArmurerieDsl.g:1760:1: ( rule__Modele3D__Group_5__0__Impl rule__Modele3D__Group_5__1 )
            // InternalArmurerieDsl.g:1761:2: rule__Modele3D__Group_5__0__Impl rule__Modele3D__Group_5__1
            {
            pushFollow(FOLLOW_20);
            rule__Modele3D__Group_5__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Modele3D__Group_5__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Modele3D__Group_5__0"


    // $ANTLR start "rule__Modele3D__Group_5__0__Impl"
    // InternalArmurerieDsl.g:1768:1: rule__Modele3D__Group_5__0__Impl : ( 'position' ) ;
    public final void rule__Modele3D__Group_5__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalArmurerieDsl.g:1772:1: ( ( 'position' ) )
            // InternalArmurerieDsl.g:1773:1: ( 'position' )
            {
            // InternalArmurerieDsl.g:1773:1: ( 'position' )
            // InternalArmurerieDsl.g:1774:2: 'position'
            {
             before(grammarAccess.getModele3DAccess().getPositionKeyword_5_0()); 
            match(input,30,FOLLOW_2); 
             after(grammarAccess.getModele3DAccess().getPositionKeyword_5_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Modele3D__Group_5__0__Impl"


    // $ANTLR start "rule__Modele3D__Group_5__1"
    // InternalArmurerieDsl.g:1783:1: rule__Modele3D__Group_5__1 : rule__Modele3D__Group_5__1__Impl rule__Modele3D__Group_5__2 ;
    public final void rule__Modele3D__Group_5__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalArmurerieDsl.g:1787:1: ( rule__Modele3D__Group_5__1__Impl rule__Modele3D__Group_5__2 )
            // InternalArmurerieDsl.g:1788:2: rule__Modele3D__Group_5__1__Impl rule__Modele3D__Group_5__2
            {
            pushFollow(FOLLOW_15);
            rule__Modele3D__Group_5__1__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Modele3D__Group_5__2();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Modele3D__Group_5__1"


    // $ANTLR start "rule__Modele3D__Group_5__1__Impl"
    // InternalArmurerieDsl.g:1795:1: rule__Modele3D__Group_5__1__Impl : ( '(' ) ;
    public final void rule__Modele3D__Group_5__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalArmurerieDsl.g:1799:1: ( ( '(' ) )
            // InternalArmurerieDsl.g:1800:1: ( '(' )
            {
            // InternalArmurerieDsl.g:1800:1: ( '(' )
            // InternalArmurerieDsl.g:1801:2: '('
            {
             before(grammarAccess.getModele3DAccess().getLeftParenthesisKeyword_5_1()); 
            match(input,31,FOLLOW_2); 
             after(grammarAccess.getModele3DAccess().getLeftParenthesisKeyword_5_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Modele3D__Group_5__1__Impl"


    // $ANTLR start "rule__Modele3D__Group_5__2"
    // InternalArmurerieDsl.g:1810:1: rule__Modele3D__Group_5__2 : rule__Modele3D__Group_5__2__Impl rule__Modele3D__Group_5__3 ;
    public final void rule__Modele3D__Group_5__2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalArmurerieDsl.g:1814:1: ( rule__Modele3D__Group_5__2__Impl rule__Modele3D__Group_5__3 )
            // InternalArmurerieDsl.g:1815:2: rule__Modele3D__Group_5__2__Impl rule__Modele3D__Group_5__3
            {
            pushFollow(FOLLOW_21);
            rule__Modele3D__Group_5__2__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Modele3D__Group_5__3();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Modele3D__Group_5__2"


    // $ANTLR start "rule__Modele3D__Group_5__2__Impl"
    // InternalArmurerieDsl.g:1822:1: rule__Modele3D__Group_5__2__Impl : ( ( rule__Modele3D__PositionXAssignment_5_2 ) ) ;
    public final void rule__Modele3D__Group_5__2__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalArmurerieDsl.g:1826:1: ( ( ( rule__Modele3D__PositionXAssignment_5_2 ) ) )
            // InternalArmurerieDsl.g:1827:1: ( ( rule__Modele3D__PositionXAssignment_5_2 ) )
            {
            // InternalArmurerieDsl.g:1827:1: ( ( rule__Modele3D__PositionXAssignment_5_2 ) )
            // InternalArmurerieDsl.g:1828:2: ( rule__Modele3D__PositionXAssignment_5_2 )
            {
             before(grammarAccess.getModele3DAccess().getPositionXAssignment_5_2()); 
            // InternalArmurerieDsl.g:1829:2: ( rule__Modele3D__PositionXAssignment_5_2 )
            // InternalArmurerieDsl.g:1829:3: rule__Modele3D__PositionXAssignment_5_2
            {
            pushFollow(FOLLOW_2);
            rule__Modele3D__PositionXAssignment_5_2();

            state._fsp--;


            }

             after(grammarAccess.getModele3DAccess().getPositionXAssignment_5_2()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Modele3D__Group_5__2__Impl"


    // $ANTLR start "rule__Modele3D__Group_5__3"
    // InternalArmurerieDsl.g:1837:1: rule__Modele3D__Group_5__3 : rule__Modele3D__Group_5__3__Impl rule__Modele3D__Group_5__4 ;
    public final void rule__Modele3D__Group_5__3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalArmurerieDsl.g:1841:1: ( rule__Modele3D__Group_5__3__Impl rule__Modele3D__Group_5__4 )
            // InternalArmurerieDsl.g:1842:2: rule__Modele3D__Group_5__3__Impl rule__Modele3D__Group_5__4
            {
            pushFollow(FOLLOW_15);
            rule__Modele3D__Group_5__3__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Modele3D__Group_5__4();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Modele3D__Group_5__3"


    // $ANTLR start "rule__Modele3D__Group_5__3__Impl"
    // InternalArmurerieDsl.g:1849:1: rule__Modele3D__Group_5__3__Impl : ( ',' ) ;
    public final void rule__Modele3D__Group_5__3__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalArmurerieDsl.g:1853:1: ( ( ',' ) )
            // InternalArmurerieDsl.g:1854:1: ( ',' )
            {
            // InternalArmurerieDsl.g:1854:1: ( ',' )
            // InternalArmurerieDsl.g:1855:2: ','
            {
             before(grammarAccess.getModele3DAccess().getCommaKeyword_5_3()); 
            match(input,32,FOLLOW_2); 
             after(grammarAccess.getModele3DAccess().getCommaKeyword_5_3()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Modele3D__Group_5__3__Impl"


    // $ANTLR start "rule__Modele3D__Group_5__4"
    // InternalArmurerieDsl.g:1864:1: rule__Modele3D__Group_5__4 : rule__Modele3D__Group_5__4__Impl rule__Modele3D__Group_5__5 ;
    public final void rule__Modele3D__Group_5__4() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalArmurerieDsl.g:1868:1: ( rule__Modele3D__Group_5__4__Impl rule__Modele3D__Group_5__5 )
            // InternalArmurerieDsl.g:1869:2: rule__Modele3D__Group_5__4__Impl rule__Modele3D__Group_5__5
            {
            pushFollow(FOLLOW_21);
            rule__Modele3D__Group_5__4__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Modele3D__Group_5__5();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Modele3D__Group_5__4"


    // $ANTLR start "rule__Modele3D__Group_5__4__Impl"
    // InternalArmurerieDsl.g:1876:1: rule__Modele3D__Group_5__4__Impl : ( ( rule__Modele3D__PositionYAssignment_5_4 ) ) ;
    public final void rule__Modele3D__Group_5__4__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalArmurerieDsl.g:1880:1: ( ( ( rule__Modele3D__PositionYAssignment_5_4 ) ) )
            // InternalArmurerieDsl.g:1881:1: ( ( rule__Modele3D__PositionYAssignment_5_4 ) )
            {
            // InternalArmurerieDsl.g:1881:1: ( ( rule__Modele3D__PositionYAssignment_5_4 ) )
            // InternalArmurerieDsl.g:1882:2: ( rule__Modele3D__PositionYAssignment_5_4 )
            {
             before(grammarAccess.getModele3DAccess().getPositionYAssignment_5_4()); 
            // InternalArmurerieDsl.g:1883:2: ( rule__Modele3D__PositionYAssignment_5_4 )
            // InternalArmurerieDsl.g:1883:3: rule__Modele3D__PositionYAssignment_5_4
            {
            pushFollow(FOLLOW_2);
            rule__Modele3D__PositionYAssignment_5_4();

            state._fsp--;


            }

             after(grammarAccess.getModele3DAccess().getPositionYAssignment_5_4()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Modele3D__Group_5__4__Impl"


    // $ANTLR start "rule__Modele3D__Group_5__5"
    // InternalArmurerieDsl.g:1891:1: rule__Modele3D__Group_5__5 : rule__Modele3D__Group_5__5__Impl rule__Modele3D__Group_5__6 ;
    public final void rule__Modele3D__Group_5__5() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalArmurerieDsl.g:1895:1: ( rule__Modele3D__Group_5__5__Impl rule__Modele3D__Group_5__6 )
            // InternalArmurerieDsl.g:1896:2: rule__Modele3D__Group_5__5__Impl rule__Modele3D__Group_5__6
            {
            pushFollow(FOLLOW_15);
            rule__Modele3D__Group_5__5__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Modele3D__Group_5__6();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Modele3D__Group_5__5"


    // $ANTLR start "rule__Modele3D__Group_5__5__Impl"
    // InternalArmurerieDsl.g:1903:1: rule__Modele3D__Group_5__5__Impl : ( ',' ) ;
    public final void rule__Modele3D__Group_5__5__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalArmurerieDsl.g:1907:1: ( ( ',' ) )
            // InternalArmurerieDsl.g:1908:1: ( ',' )
            {
            // InternalArmurerieDsl.g:1908:1: ( ',' )
            // InternalArmurerieDsl.g:1909:2: ','
            {
             before(grammarAccess.getModele3DAccess().getCommaKeyword_5_5()); 
            match(input,32,FOLLOW_2); 
             after(grammarAccess.getModele3DAccess().getCommaKeyword_5_5()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Modele3D__Group_5__5__Impl"


    // $ANTLR start "rule__Modele3D__Group_5__6"
    // InternalArmurerieDsl.g:1918:1: rule__Modele3D__Group_5__6 : rule__Modele3D__Group_5__6__Impl rule__Modele3D__Group_5__7 ;
    public final void rule__Modele3D__Group_5__6() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalArmurerieDsl.g:1922:1: ( rule__Modele3D__Group_5__6__Impl rule__Modele3D__Group_5__7 )
            // InternalArmurerieDsl.g:1923:2: rule__Modele3D__Group_5__6__Impl rule__Modele3D__Group_5__7
            {
            pushFollow(FOLLOW_22);
            rule__Modele3D__Group_5__6__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Modele3D__Group_5__7();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Modele3D__Group_5__6"


    // $ANTLR start "rule__Modele3D__Group_5__6__Impl"
    // InternalArmurerieDsl.g:1930:1: rule__Modele3D__Group_5__6__Impl : ( ( rule__Modele3D__PositionZAssignment_5_6 ) ) ;
    public final void rule__Modele3D__Group_5__6__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalArmurerieDsl.g:1934:1: ( ( ( rule__Modele3D__PositionZAssignment_5_6 ) ) )
            // InternalArmurerieDsl.g:1935:1: ( ( rule__Modele3D__PositionZAssignment_5_6 ) )
            {
            // InternalArmurerieDsl.g:1935:1: ( ( rule__Modele3D__PositionZAssignment_5_6 ) )
            // InternalArmurerieDsl.g:1936:2: ( rule__Modele3D__PositionZAssignment_5_6 )
            {
             before(grammarAccess.getModele3DAccess().getPositionZAssignment_5_6()); 
            // InternalArmurerieDsl.g:1937:2: ( rule__Modele3D__PositionZAssignment_5_6 )
            // InternalArmurerieDsl.g:1937:3: rule__Modele3D__PositionZAssignment_5_6
            {
            pushFollow(FOLLOW_2);
            rule__Modele3D__PositionZAssignment_5_6();

            state._fsp--;


            }

             after(grammarAccess.getModele3DAccess().getPositionZAssignment_5_6()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Modele3D__Group_5__6__Impl"


    // $ANTLR start "rule__Modele3D__Group_5__7"
    // InternalArmurerieDsl.g:1945:1: rule__Modele3D__Group_5__7 : rule__Modele3D__Group_5__7__Impl ;
    public final void rule__Modele3D__Group_5__7() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalArmurerieDsl.g:1949:1: ( rule__Modele3D__Group_5__7__Impl )
            // InternalArmurerieDsl.g:1950:2: rule__Modele3D__Group_5__7__Impl
            {
            pushFollow(FOLLOW_2);
            rule__Modele3D__Group_5__7__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Modele3D__Group_5__7"


    // $ANTLR start "rule__Modele3D__Group_5__7__Impl"
    // InternalArmurerieDsl.g:1956:1: rule__Modele3D__Group_5__7__Impl : ( ')' ) ;
    public final void rule__Modele3D__Group_5__7__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalArmurerieDsl.g:1960:1: ( ( ')' ) )
            // InternalArmurerieDsl.g:1961:1: ( ')' )
            {
            // InternalArmurerieDsl.g:1961:1: ( ')' )
            // InternalArmurerieDsl.g:1962:2: ')'
            {
             before(grammarAccess.getModele3DAccess().getRightParenthesisKeyword_5_7()); 
            match(input,33,FOLLOW_2); 
             after(grammarAccess.getModele3DAccess().getRightParenthesisKeyword_5_7()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Modele3D__Group_5__7__Impl"


    // $ANTLR start "rule__EInt__Group__0"
    // InternalArmurerieDsl.g:1972:1: rule__EInt__Group__0 : rule__EInt__Group__0__Impl rule__EInt__Group__1 ;
    public final void rule__EInt__Group__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalArmurerieDsl.g:1976:1: ( rule__EInt__Group__0__Impl rule__EInt__Group__1 )
            // InternalArmurerieDsl.g:1977:2: rule__EInt__Group__0__Impl rule__EInt__Group__1
            {
            pushFollow(FOLLOW_15);
            rule__EInt__Group__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__EInt__Group__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__EInt__Group__0"


    // $ANTLR start "rule__EInt__Group__0__Impl"
    // InternalArmurerieDsl.g:1984:1: rule__EInt__Group__0__Impl : ( ( '-' )? ) ;
    public final void rule__EInt__Group__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalArmurerieDsl.g:1988:1: ( ( ( '-' )? ) )
            // InternalArmurerieDsl.g:1989:1: ( ( '-' )? )
            {
            // InternalArmurerieDsl.g:1989:1: ( ( '-' )? )
            // InternalArmurerieDsl.g:1990:2: ( '-' )?
            {
             before(grammarAccess.getEIntAccess().getHyphenMinusKeyword_0()); 
            // InternalArmurerieDsl.g:1991:2: ( '-' )?
            int alt16=2;
            int LA16_0 = input.LA(1);

            if ( (LA16_0==34) ) {
                alt16=1;
            }
            switch (alt16) {
                case 1 :
                    // InternalArmurerieDsl.g:1991:3: '-'
                    {
                    match(input,34,FOLLOW_2); 

                    }
                    break;

            }

             after(grammarAccess.getEIntAccess().getHyphenMinusKeyword_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__EInt__Group__0__Impl"


    // $ANTLR start "rule__EInt__Group__1"
    // InternalArmurerieDsl.g:1999:1: rule__EInt__Group__1 : rule__EInt__Group__1__Impl ;
    public final void rule__EInt__Group__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalArmurerieDsl.g:2003:1: ( rule__EInt__Group__1__Impl )
            // InternalArmurerieDsl.g:2004:2: rule__EInt__Group__1__Impl
            {
            pushFollow(FOLLOW_2);
            rule__EInt__Group__1__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__EInt__Group__1"


    // $ANTLR start "rule__EInt__Group__1__Impl"
    // InternalArmurerieDsl.g:2010:1: rule__EInt__Group__1__Impl : ( RULE_INT ) ;
    public final void rule__EInt__Group__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalArmurerieDsl.g:2014:1: ( ( RULE_INT ) )
            // InternalArmurerieDsl.g:2015:1: ( RULE_INT )
            {
            // InternalArmurerieDsl.g:2015:1: ( RULE_INT )
            // InternalArmurerieDsl.g:2016:2: RULE_INT
            {
             before(grammarAccess.getEIntAccess().getINTTerminalRuleCall_1()); 
            match(input,RULE_INT,FOLLOW_2); 
             after(grammarAccess.getEIntAccess().getINTTerminalRuleCall_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__EInt__Group__1__Impl"


    // $ANTLR start "rule__EDouble__Group__0"
    // InternalArmurerieDsl.g:2026:1: rule__EDouble__Group__0 : rule__EDouble__Group__0__Impl rule__EDouble__Group__1 ;
    public final void rule__EDouble__Group__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalArmurerieDsl.g:2030:1: ( rule__EDouble__Group__0__Impl rule__EDouble__Group__1 )
            // InternalArmurerieDsl.g:2031:2: rule__EDouble__Group__0__Impl rule__EDouble__Group__1
            {
            pushFollow(FOLLOW_15);
            rule__EDouble__Group__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__EDouble__Group__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__EDouble__Group__0"


    // $ANTLR start "rule__EDouble__Group__0__Impl"
    // InternalArmurerieDsl.g:2038:1: rule__EDouble__Group__0__Impl : ( ( '-' )? ) ;
    public final void rule__EDouble__Group__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalArmurerieDsl.g:2042:1: ( ( ( '-' )? ) )
            // InternalArmurerieDsl.g:2043:1: ( ( '-' )? )
            {
            // InternalArmurerieDsl.g:2043:1: ( ( '-' )? )
            // InternalArmurerieDsl.g:2044:2: ( '-' )?
            {
             before(grammarAccess.getEDoubleAccess().getHyphenMinusKeyword_0()); 
            // InternalArmurerieDsl.g:2045:2: ( '-' )?
            int alt17=2;
            int LA17_0 = input.LA(1);

            if ( (LA17_0==34) ) {
                alt17=1;
            }
            switch (alt17) {
                case 1 :
                    // InternalArmurerieDsl.g:2045:3: '-'
                    {
                    match(input,34,FOLLOW_2); 

                    }
                    break;

            }

             after(grammarAccess.getEDoubleAccess().getHyphenMinusKeyword_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__EDouble__Group__0__Impl"


    // $ANTLR start "rule__EDouble__Group__1"
    // InternalArmurerieDsl.g:2053:1: rule__EDouble__Group__1 : rule__EDouble__Group__1__Impl rule__EDouble__Group__2 ;
    public final void rule__EDouble__Group__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalArmurerieDsl.g:2057:1: ( rule__EDouble__Group__1__Impl rule__EDouble__Group__2 )
            // InternalArmurerieDsl.g:2058:2: rule__EDouble__Group__1__Impl rule__EDouble__Group__2
            {
            pushFollow(FOLLOW_23);
            rule__EDouble__Group__1__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__EDouble__Group__2();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__EDouble__Group__1"


    // $ANTLR start "rule__EDouble__Group__1__Impl"
    // InternalArmurerieDsl.g:2065:1: rule__EDouble__Group__1__Impl : ( RULE_INT ) ;
    public final void rule__EDouble__Group__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalArmurerieDsl.g:2069:1: ( ( RULE_INT ) )
            // InternalArmurerieDsl.g:2070:1: ( RULE_INT )
            {
            // InternalArmurerieDsl.g:2070:1: ( RULE_INT )
            // InternalArmurerieDsl.g:2071:2: RULE_INT
            {
             before(grammarAccess.getEDoubleAccess().getINTTerminalRuleCall_1()); 
            match(input,RULE_INT,FOLLOW_2); 
             after(grammarAccess.getEDoubleAccess().getINTTerminalRuleCall_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__EDouble__Group__1__Impl"


    // $ANTLR start "rule__EDouble__Group__2"
    // InternalArmurerieDsl.g:2080:1: rule__EDouble__Group__2 : rule__EDouble__Group__2__Impl ;
    public final void rule__EDouble__Group__2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalArmurerieDsl.g:2084:1: ( rule__EDouble__Group__2__Impl )
            // InternalArmurerieDsl.g:2085:2: rule__EDouble__Group__2__Impl
            {
            pushFollow(FOLLOW_2);
            rule__EDouble__Group__2__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__EDouble__Group__2"


    // $ANTLR start "rule__EDouble__Group__2__Impl"
    // InternalArmurerieDsl.g:2091:1: rule__EDouble__Group__2__Impl : ( ( rule__EDouble__Group_2__0 )? ) ;
    public final void rule__EDouble__Group__2__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalArmurerieDsl.g:2095:1: ( ( ( rule__EDouble__Group_2__0 )? ) )
            // InternalArmurerieDsl.g:2096:1: ( ( rule__EDouble__Group_2__0 )? )
            {
            // InternalArmurerieDsl.g:2096:1: ( ( rule__EDouble__Group_2__0 )? )
            // InternalArmurerieDsl.g:2097:2: ( rule__EDouble__Group_2__0 )?
            {
             before(grammarAccess.getEDoubleAccess().getGroup_2()); 
            // InternalArmurerieDsl.g:2098:2: ( rule__EDouble__Group_2__0 )?
            int alt18=2;
            int LA18_0 = input.LA(1);

            if ( (LA18_0==35) ) {
                alt18=1;
            }
            switch (alt18) {
                case 1 :
                    // InternalArmurerieDsl.g:2098:3: rule__EDouble__Group_2__0
                    {
                    pushFollow(FOLLOW_2);
                    rule__EDouble__Group_2__0();

                    state._fsp--;


                    }
                    break;

            }

             after(grammarAccess.getEDoubleAccess().getGroup_2()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__EDouble__Group__2__Impl"


    // $ANTLR start "rule__EDouble__Group_2__0"
    // InternalArmurerieDsl.g:2107:1: rule__EDouble__Group_2__0 : rule__EDouble__Group_2__0__Impl rule__EDouble__Group_2__1 ;
    public final void rule__EDouble__Group_2__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalArmurerieDsl.g:2111:1: ( rule__EDouble__Group_2__0__Impl rule__EDouble__Group_2__1 )
            // InternalArmurerieDsl.g:2112:2: rule__EDouble__Group_2__0__Impl rule__EDouble__Group_2__1
            {
            pushFollow(FOLLOW_24);
            rule__EDouble__Group_2__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__EDouble__Group_2__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__EDouble__Group_2__0"


    // $ANTLR start "rule__EDouble__Group_2__0__Impl"
    // InternalArmurerieDsl.g:2119:1: rule__EDouble__Group_2__0__Impl : ( '.' ) ;
    public final void rule__EDouble__Group_2__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalArmurerieDsl.g:2123:1: ( ( '.' ) )
            // InternalArmurerieDsl.g:2124:1: ( '.' )
            {
            // InternalArmurerieDsl.g:2124:1: ( '.' )
            // InternalArmurerieDsl.g:2125:2: '.'
            {
             before(grammarAccess.getEDoubleAccess().getFullStopKeyword_2_0()); 
            match(input,35,FOLLOW_2); 
             after(grammarAccess.getEDoubleAccess().getFullStopKeyword_2_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__EDouble__Group_2__0__Impl"


    // $ANTLR start "rule__EDouble__Group_2__1"
    // InternalArmurerieDsl.g:2134:1: rule__EDouble__Group_2__1 : rule__EDouble__Group_2__1__Impl ;
    public final void rule__EDouble__Group_2__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalArmurerieDsl.g:2138:1: ( rule__EDouble__Group_2__1__Impl )
            // InternalArmurerieDsl.g:2139:2: rule__EDouble__Group_2__1__Impl
            {
            pushFollow(FOLLOW_2);
            rule__EDouble__Group_2__1__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__EDouble__Group_2__1"


    // $ANTLR start "rule__EDouble__Group_2__1__Impl"
    // InternalArmurerieDsl.g:2145:1: rule__EDouble__Group_2__1__Impl : ( RULE_INT ) ;
    public final void rule__EDouble__Group_2__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalArmurerieDsl.g:2149:1: ( ( RULE_INT ) )
            // InternalArmurerieDsl.g:2150:1: ( RULE_INT )
            {
            // InternalArmurerieDsl.g:2150:1: ( RULE_INT )
            // InternalArmurerieDsl.g:2151:2: RULE_INT
            {
             before(grammarAccess.getEDoubleAccess().getINTTerminalRuleCall_2_1()); 
            match(input,RULE_INT,FOLLOW_2); 
             after(grammarAccess.getEDoubleAccess().getINTTerminalRuleCall_2_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__EDouble__Group_2__1__Impl"


    // $ANTLR start "rule__Catalogue__NomAssignment_1"
    // InternalArmurerieDsl.g:2161:1: rule__Catalogue__NomAssignment_1 : ( RULE_STRING ) ;
    public final void rule__Catalogue__NomAssignment_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalArmurerieDsl.g:2165:1: ( ( RULE_STRING ) )
            // InternalArmurerieDsl.g:2166:2: ( RULE_STRING )
            {
            // InternalArmurerieDsl.g:2166:2: ( RULE_STRING )
            // InternalArmurerieDsl.g:2167:3: RULE_STRING
            {
             before(grammarAccess.getCatalogueAccess().getNomSTRINGTerminalRuleCall_1_0()); 
            match(input,RULE_STRING,FOLLOW_2); 
             after(grammarAccess.getCatalogueAccess().getNomSTRINGTerminalRuleCall_1_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Catalogue__NomAssignment_1"


    // $ANTLR start "rule__Catalogue__CategoriesAssignment_3_0"
    // InternalArmurerieDsl.g:2176:1: rule__Catalogue__CategoriesAssignment_3_0 : ( ruleCategorie ) ;
    public final void rule__Catalogue__CategoriesAssignment_3_0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalArmurerieDsl.g:2180:1: ( ( ruleCategorie ) )
            // InternalArmurerieDsl.g:2181:2: ( ruleCategorie )
            {
            // InternalArmurerieDsl.g:2181:2: ( ruleCategorie )
            // InternalArmurerieDsl.g:2182:3: ruleCategorie
            {
             before(grammarAccess.getCatalogueAccess().getCategoriesCategorieParserRuleCall_3_0_0()); 
            pushFollow(FOLLOW_2);
            ruleCategorie();

            state._fsp--;

             after(grammarAccess.getCatalogueAccess().getCategoriesCategorieParserRuleCall_3_0_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Catalogue__CategoriesAssignment_3_0"


    // $ANTLR start "rule__Catalogue__ArmesAssignment_3_1"
    // InternalArmurerieDsl.g:2191:1: rule__Catalogue__ArmesAssignment_3_1 : ( ruleArme ) ;
    public final void rule__Catalogue__ArmesAssignment_3_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalArmurerieDsl.g:2195:1: ( ( ruleArme ) )
            // InternalArmurerieDsl.g:2196:2: ( ruleArme )
            {
            // InternalArmurerieDsl.g:2196:2: ( ruleArme )
            // InternalArmurerieDsl.g:2197:3: ruleArme
            {
             before(grammarAccess.getCatalogueAccess().getArmesArmeParserRuleCall_3_1_0()); 
            pushFollow(FOLLOW_2);
            ruleArme();

            state._fsp--;

             after(grammarAccess.getCatalogueAccess().getArmesArmeParserRuleCall_3_1_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Catalogue__ArmesAssignment_3_1"


    // $ANTLR start "rule__Categorie__NomAssignment_1"
    // InternalArmurerieDsl.g:2206:1: rule__Categorie__NomAssignment_1 : ( RULE_STRING ) ;
    public final void rule__Categorie__NomAssignment_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalArmurerieDsl.g:2210:1: ( ( RULE_STRING ) )
            // InternalArmurerieDsl.g:2211:2: ( RULE_STRING )
            {
            // InternalArmurerieDsl.g:2211:2: ( RULE_STRING )
            // InternalArmurerieDsl.g:2212:3: RULE_STRING
            {
             before(grammarAccess.getCategorieAccess().getNomSTRINGTerminalRuleCall_1_0()); 
            match(input,RULE_STRING,FOLLOW_2); 
             after(grammarAccess.getCategorieAccess().getNomSTRINGTerminalRuleCall_1_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Categorie__NomAssignment_1"


    // $ANTLR start "rule__Categorie__DescriptionAssignment_2_1"
    // InternalArmurerieDsl.g:2221:1: rule__Categorie__DescriptionAssignment_2_1 : ( RULE_STRING ) ;
    public final void rule__Categorie__DescriptionAssignment_2_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalArmurerieDsl.g:2225:1: ( ( RULE_STRING ) )
            // InternalArmurerieDsl.g:2226:2: ( RULE_STRING )
            {
            // InternalArmurerieDsl.g:2226:2: ( RULE_STRING )
            // InternalArmurerieDsl.g:2227:3: RULE_STRING
            {
             before(grammarAccess.getCategorieAccess().getDescriptionSTRINGTerminalRuleCall_2_1_0()); 
            match(input,RULE_STRING,FOLLOW_2); 
             after(grammarAccess.getCategorieAccess().getDescriptionSTRINGTerminalRuleCall_2_1_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Categorie__DescriptionAssignment_2_1"


    // $ANTLR start "rule__Arme__IdAssignment_1"
    // InternalArmurerieDsl.g:2236:1: rule__Arme__IdAssignment_1 : ( RULE_STRING ) ;
    public final void rule__Arme__IdAssignment_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalArmurerieDsl.g:2240:1: ( ( RULE_STRING ) )
            // InternalArmurerieDsl.g:2241:2: ( RULE_STRING )
            {
            // InternalArmurerieDsl.g:2241:2: ( RULE_STRING )
            // InternalArmurerieDsl.g:2242:3: RULE_STRING
            {
             before(grammarAccess.getArmeAccess().getIdSTRINGTerminalRuleCall_1_0()); 
            match(input,RULE_STRING,FOLLOW_2); 
             after(grammarAccess.getArmeAccess().getIdSTRINGTerminalRuleCall_1_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Arme__IdAssignment_1"


    // $ANTLR start "rule__Arme__NomAssignment_2"
    // InternalArmurerieDsl.g:2251:1: rule__Arme__NomAssignment_2 : ( RULE_STRING ) ;
    public final void rule__Arme__NomAssignment_2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalArmurerieDsl.g:2255:1: ( ( RULE_STRING ) )
            // InternalArmurerieDsl.g:2256:2: ( RULE_STRING )
            {
            // InternalArmurerieDsl.g:2256:2: ( RULE_STRING )
            // InternalArmurerieDsl.g:2257:3: RULE_STRING
            {
             before(grammarAccess.getArmeAccess().getNomSTRINGTerminalRuleCall_2_0()); 
            match(input,RULE_STRING,FOLLOW_2); 
             after(grammarAccess.getArmeAccess().getNomSTRINGTerminalRuleCall_2_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Arme__NomAssignment_2"


    // $ANTLR start "rule__Arme__CategorieAssignment_5"
    // InternalArmurerieDsl.g:2266:1: rule__Arme__CategorieAssignment_5 : ( ( RULE_STRING ) ) ;
    public final void rule__Arme__CategorieAssignment_5() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalArmurerieDsl.g:2270:1: ( ( ( RULE_STRING ) ) )
            // InternalArmurerieDsl.g:2271:2: ( ( RULE_STRING ) )
            {
            // InternalArmurerieDsl.g:2271:2: ( ( RULE_STRING ) )
            // InternalArmurerieDsl.g:2272:3: ( RULE_STRING )
            {
             before(grammarAccess.getArmeAccess().getCategorieCategorieCrossReference_5_0()); 
            // InternalArmurerieDsl.g:2273:3: ( RULE_STRING )
            // InternalArmurerieDsl.g:2274:4: RULE_STRING
            {
             before(grammarAccess.getArmeAccess().getCategorieCategorieSTRINGTerminalRuleCall_5_0_1()); 
            match(input,RULE_STRING,FOLLOW_2); 
             after(grammarAccess.getArmeAccess().getCategorieCategorieSTRINGTerminalRuleCall_5_0_1()); 

            }

             after(grammarAccess.getArmeAccess().getCategorieCategorieCrossReference_5_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Arme__CategorieAssignment_5"


    // $ANTLR start "rule__Arme__CalibreAssignment_7"
    // InternalArmurerieDsl.g:2285:1: rule__Arme__CalibreAssignment_7 : ( RULE_STRING ) ;
    public final void rule__Arme__CalibreAssignment_7() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalArmurerieDsl.g:2289:1: ( ( RULE_STRING ) )
            // InternalArmurerieDsl.g:2290:2: ( RULE_STRING )
            {
            // InternalArmurerieDsl.g:2290:2: ( RULE_STRING )
            // InternalArmurerieDsl.g:2291:3: RULE_STRING
            {
             before(grammarAccess.getArmeAccess().getCalibreSTRINGTerminalRuleCall_7_0()); 
            match(input,RULE_STRING,FOLLOW_2); 
             after(grammarAccess.getArmeAccess().getCalibreSTRINGTerminalRuleCall_7_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Arme__CalibreAssignment_7"


    // $ANTLR start "rule__Arme__FabricantAssignment_8_1"
    // InternalArmurerieDsl.g:2300:1: rule__Arme__FabricantAssignment_8_1 : ( RULE_STRING ) ;
    public final void rule__Arme__FabricantAssignment_8_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalArmurerieDsl.g:2304:1: ( ( RULE_STRING ) )
            // InternalArmurerieDsl.g:2305:2: ( RULE_STRING )
            {
            // InternalArmurerieDsl.g:2305:2: ( RULE_STRING )
            // InternalArmurerieDsl.g:2306:3: RULE_STRING
            {
             before(grammarAccess.getArmeAccess().getFabricantSTRINGTerminalRuleCall_8_1_0()); 
            match(input,RULE_STRING,FOLLOW_2); 
             after(grammarAccess.getArmeAccess().getFabricantSTRINGTerminalRuleCall_8_1_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Arme__FabricantAssignment_8_1"


    // $ANTLR start "rule__Arme__PaysOrigineAssignment_9_1"
    // InternalArmurerieDsl.g:2315:1: rule__Arme__PaysOrigineAssignment_9_1 : ( RULE_STRING ) ;
    public final void rule__Arme__PaysOrigineAssignment_9_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalArmurerieDsl.g:2319:1: ( ( RULE_STRING ) )
            // InternalArmurerieDsl.g:2320:2: ( RULE_STRING )
            {
            // InternalArmurerieDsl.g:2320:2: ( RULE_STRING )
            // InternalArmurerieDsl.g:2321:3: RULE_STRING
            {
             before(grammarAccess.getArmeAccess().getPaysOrigineSTRINGTerminalRuleCall_9_1_0()); 
            match(input,RULE_STRING,FOLLOW_2); 
             after(grammarAccess.getArmeAccess().getPaysOrigineSTRINGTerminalRuleCall_9_1_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Arme__PaysOrigineAssignment_9_1"


    // $ANTLR start "rule__Arme__DescriptionAssignment_10_1"
    // InternalArmurerieDsl.g:2330:1: rule__Arme__DescriptionAssignment_10_1 : ( RULE_STRING ) ;
    public final void rule__Arme__DescriptionAssignment_10_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalArmurerieDsl.g:2334:1: ( ( RULE_STRING ) )
            // InternalArmurerieDsl.g:2335:2: ( RULE_STRING )
            {
            // InternalArmurerieDsl.g:2335:2: ( RULE_STRING )
            // InternalArmurerieDsl.g:2336:3: RULE_STRING
            {
             before(grammarAccess.getArmeAccess().getDescriptionSTRINGTerminalRuleCall_10_1_0()); 
            match(input,RULE_STRING,FOLLOW_2); 
             after(grammarAccess.getArmeAccess().getDescriptionSTRINGTerminalRuleCall_10_1_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Arme__DescriptionAssignment_10_1"


    // $ANTLR start "rule__Arme__Modele3DAssignment_11"
    // InternalArmurerieDsl.g:2345:1: rule__Arme__Modele3DAssignment_11 : ( ruleModele3D ) ;
    public final void rule__Arme__Modele3DAssignment_11() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalArmurerieDsl.g:2349:1: ( ( ruleModele3D ) )
            // InternalArmurerieDsl.g:2350:2: ( ruleModele3D )
            {
            // InternalArmurerieDsl.g:2350:2: ( ruleModele3D )
            // InternalArmurerieDsl.g:2351:3: ruleModele3D
            {
             before(grammarAccess.getArmeAccess().getModele3DModele3DParserRuleCall_11_0()); 
            pushFollow(FOLLOW_2);
            ruleModele3D();

            state._fsp--;

             after(grammarAccess.getArmeAccess().getModele3DModele3DParserRuleCall_11_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Arme__Modele3DAssignment_11"


    // $ANTLR start "rule__Arme__ComposantsAssignment_12"
    // InternalArmurerieDsl.g:2360:1: rule__Arme__ComposantsAssignment_12 : ( ruleComposant ) ;
    public final void rule__Arme__ComposantsAssignment_12() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalArmurerieDsl.g:2364:1: ( ( ruleComposant ) )
            // InternalArmurerieDsl.g:2365:2: ( ruleComposant )
            {
            // InternalArmurerieDsl.g:2365:2: ( ruleComposant )
            // InternalArmurerieDsl.g:2366:3: ruleComposant
            {
             before(grammarAccess.getArmeAccess().getComposantsComposantParserRuleCall_12_0()); 
            pushFollow(FOLLOW_2);
            ruleComposant();

            state._fsp--;

             after(grammarAccess.getArmeAccess().getComposantsComposantParserRuleCall_12_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Arme__ComposantsAssignment_12"


    // $ANTLR start "rule__Composant__NomAssignment_1"
    // InternalArmurerieDsl.g:2375:1: rule__Composant__NomAssignment_1 : ( RULE_STRING ) ;
    public final void rule__Composant__NomAssignment_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalArmurerieDsl.g:2379:1: ( ( RULE_STRING ) )
            // InternalArmurerieDsl.g:2380:2: ( RULE_STRING )
            {
            // InternalArmurerieDsl.g:2380:2: ( RULE_STRING )
            // InternalArmurerieDsl.g:2381:3: RULE_STRING
            {
             before(grammarAccess.getComposantAccess().getNomSTRINGTerminalRuleCall_1_0()); 
            match(input,RULE_STRING,FOLLOW_2); 
             after(grammarAccess.getComposantAccess().getNomSTRINGTerminalRuleCall_1_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Composant__NomAssignment_1"


    // $ANTLR start "rule__Composant__MateriauAssignment_3_1"
    // InternalArmurerieDsl.g:2390:1: rule__Composant__MateriauAssignment_3_1 : ( RULE_STRING ) ;
    public final void rule__Composant__MateriauAssignment_3_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalArmurerieDsl.g:2394:1: ( ( RULE_STRING ) )
            // InternalArmurerieDsl.g:2395:2: ( RULE_STRING )
            {
            // InternalArmurerieDsl.g:2395:2: ( RULE_STRING )
            // InternalArmurerieDsl.g:2396:3: RULE_STRING
            {
             before(grammarAccess.getComposantAccess().getMateriauSTRINGTerminalRuleCall_3_1_0()); 
            match(input,RULE_STRING,FOLLOW_2); 
             after(grammarAccess.getComposantAccess().getMateriauSTRINGTerminalRuleCall_3_1_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Composant__MateriauAssignment_3_1"


    // $ANTLR start "rule__Composant__PoidsGrammesAssignment_4_1"
    // InternalArmurerieDsl.g:2405:1: rule__Composant__PoidsGrammesAssignment_4_1 : ( ruleEInt ) ;
    public final void rule__Composant__PoidsGrammesAssignment_4_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalArmurerieDsl.g:2409:1: ( ( ruleEInt ) )
            // InternalArmurerieDsl.g:2410:2: ( ruleEInt )
            {
            // InternalArmurerieDsl.g:2410:2: ( ruleEInt )
            // InternalArmurerieDsl.g:2411:3: ruleEInt
            {
             before(grammarAccess.getComposantAccess().getPoidsGrammesEIntParserRuleCall_4_1_0()); 
            pushFollow(FOLLOW_2);
            ruleEInt();

            state._fsp--;

             after(grammarAccess.getComposantAccess().getPoidsGrammesEIntParserRuleCall_4_1_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Composant__PoidsGrammesAssignment_4_1"


    // $ANTLR start "rule__Composant__DescriptionAssignment_5_1"
    // InternalArmurerieDsl.g:2420:1: rule__Composant__DescriptionAssignment_5_1 : ( RULE_STRING ) ;
    public final void rule__Composant__DescriptionAssignment_5_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalArmurerieDsl.g:2424:1: ( ( RULE_STRING ) )
            // InternalArmurerieDsl.g:2425:2: ( RULE_STRING )
            {
            // InternalArmurerieDsl.g:2425:2: ( RULE_STRING )
            // InternalArmurerieDsl.g:2426:3: RULE_STRING
            {
             before(grammarAccess.getComposantAccess().getDescriptionSTRINGTerminalRuleCall_5_1_0()); 
            match(input,RULE_STRING,FOLLOW_2); 
             after(grammarAccess.getComposantAccess().getDescriptionSTRINGTerminalRuleCall_5_1_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Composant__DescriptionAssignment_5_1"


    // $ANTLR start "rule__Composant__Modele3DAssignment_6"
    // InternalArmurerieDsl.g:2435:1: rule__Composant__Modele3DAssignment_6 : ( ruleModele3D ) ;
    public final void rule__Composant__Modele3DAssignment_6() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalArmurerieDsl.g:2439:1: ( ( ruleModele3D ) )
            // InternalArmurerieDsl.g:2440:2: ( ruleModele3D )
            {
            // InternalArmurerieDsl.g:2440:2: ( ruleModele3D )
            // InternalArmurerieDsl.g:2441:3: ruleModele3D
            {
             before(grammarAccess.getComposantAccess().getModele3DModele3DParserRuleCall_6_0()); 
            pushFollow(FOLLOW_2);
            ruleModele3D();

            state._fsp--;

             after(grammarAccess.getComposantAccess().getModele3DModele3DParserRuleCall_6_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Composant__Modele3DAssignment_6"


    // $ANTLR start "rule__Composant__SousComposantsAssignment_7"
    // InternalArmurerieDsl.g:2450:1: rule__Composant__SousComposantsAssignment_7 : ( ruleComposant ) ;
    public final void rule__Composant__SousComposantsAssignment_7() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalArmurerieDsl.g:2454:1: ( ( ruleComposant ) )
            // InternalArmurerieDsl.g:2455:2: ( ruleComposant )
            {
            // InternalArmurerieDsl.g:2455:2: ( ruleComposant )
            // InternalArmurerieDsl.g:2456:3: ruleComposant
            {
             before(grammarAccess.getComposantAccess().getSousComposantsComposantParserRuleCall_7_0()); 
            pushFollow(FOLLOW_2);
            ruleComposant();

            state._fsp--;

             after(grammarAccess.getComposantAccess().getSousComposantsComposantParserRuleCall_7_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Composant__SousComposantsAssignment_7"


    // $ANTLR start "rule__Modele3D__CheminFichierAssignment_1"
    // InternalArmurerieDsl.g:2465:1: rule__Modele3D__CheminFichierAssignment_1 : ( RULE_STRING ) ;
    public final void rule__Modele3D__CheminFichierAssignment_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalArmurerieDsl.g:2469:1: ( ( RULE_STRING ) )
            // InternalArmurerieDsl.g:2470:2: ( RULE_STRING )
            {
            // InternalArmurerieDsl.g:2470:2: ( RULE_STRING )
            // InternalArmurerieDsl.g:2471:3: RULE_STRING
            {
             before(grammarAccess.getModele3DAccess().getCheminFichierSTRINGTerminalRuleCall_1_0()); 
            match(input,RULE_STRING,FOLLOW_2); 
             after(grammarAccess.getModele3DAccess().getCheminFichierSTRINGTerminalRuleCall_1_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Modele3D__CheminFichierAssignment_1"


    // $ANTLR start "rule__Modele3D__FormatAssignment_3"
    // InternalArmurerieDsl.g:2480:1: rule__Modele3D__FormatAssignment_3 : ( ruleFormatFichier3D ) ;
    public final void rule__Modele3D__FormatAssignment_3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalArmurerieDsl.g:2484:1: ( ( ruleFormatFichier3D ) )
            // InternalArmurerieDsl.g:2485:2: ( ruleFormatFichier3D )
            {
            // InternalArmurerieDsl.g:2485:2: ( ruleFormatFichier3D )
            // InternalArmurerieDsl.g:2486:3: ruleFormatFichier3D
            {
             before(grammarAccess.getModele3DAccess().getFormatFormatFichier3DEnumRuleCall_3_0()); 
            pushFollow(FOLLOW_2);
            ruleFormatFichier3D();

            state._fsp--;

             after(grammarAccess.getModele3DAccess().getFormatFormatFichier3DEnumRuleCall_3_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Modele3D__FormatAssignment_3"


    // $ANTLR start "rule__Modele3D__EchelleAssignment_4_1"
    // InternalArmurerieDsl.g:2495:1: rule__Modele3D__EchelleAssignment_4_1 : ( ruleEDouble ) ;
    public final void rule__Modele3D__EchelleAssignment_4_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalArmurerieDsl.g:2499:1: ( ( ruleEDouble ) )
            // InternalArmurerieDsl.g:2500:2: ( ruleEDouble )
            {
            // InternalArmurerieDsl.g:2500:2: ( ruleEDouble )
            // InternalArmurerieDsl.g:2501:3: ruleEDouble
            {
             before(grammarAccess.getModele3DAccess().getEchelleEDoubleParserRuleCall_4_1_0()); 
            pushFollow(FOLLOW_2);
            ruleEDouble();

            state._fsp--;

             after(grammarAccess.getModele3DAccess().getEchelleEDoubleParserRuleCall_4_1_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Modele3D__EchelleAssignment_4_1"


    // $ANTLR start "rule__Modele3D__PositionXAssignment_5_2"
    // InternalArmurerieDsl.g:2510:1: rule__Modele3D__PositionXAssignment_5_2 : ( ruleEDouble ) ;
    public final void rule__Modele3D__PositionXAssignment_5_2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalArmurerieDsl.g:2514:1: ( ( ruleEDouble ) )
            // InternalArmurerieDsl.g:2515:2: ( ruleEDouble )
            {
            // InternalArmurerieDsl.g:2515:2: ( ruleEDouble )
            // InternalArmurerieDsl.g:2516:3: ruleEDouble
            {
             before(grammarAccess.getModele3DAccess().getPositionXEDoubleParserRuleCall_5_2_0()); 
            pushFollow(FOLLOW_2);
            ruleEDouble();

            state._fsp--;

             after(grammarAccess.getModele3DAccess().getPositionXEDoubleParserRuleCall_5_2_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Modele3D__PositionXAssignment_5_2"


    // $ANTLR start "rule__Modele3D__PositionYAssignment_5_4"
    // InternalArmurerieDsl.g:2525:1: rule__Modele3D__PositionYAssignment_5_4 : ( ruleEDouble ) ;
    public final void rule__Modele3D__PositionYAssignment_5_4() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalArmurerieDsl.g:2529:1: ( ( ruleEDouble ) )
            // InternalArmurerieDsl.g:2530:2: ( ruleEDouble )
            {
            // InternalArmurerieDsl.g:2530:2: ( ruleEDouble )
            // InternalArmurerieDsl.g:2531:3: ruleEDouble
            {
             before(grammarAccess.getModele3DAccess().getPositionYEDoubleParserRuleCall_5_4_0()); 
            pushFollow(FOLLOW_2);
            ruleEDouble();

            state._fsp--;

             after(grammarAccess.getModele3DAccess().getPositionYEDoubleParserRuleCall_5_4_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Modele3D__PositionYAssignment_5_4"


    // $ANTLR start "rule__Modele3D__PositionZAssignment_5_6"
    // InternalArmurerieDsl.g:2540:1: rule__Modele3D__PositionZAssignment_5_6 : ( ruleEDouble ) ;
    public final void rule__Modele3D__PositionZAssignment_5_6() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalArmurerieDsl.g:2544:1: ( ( ruleEDouble ) )
            // InternalArmurerieDsl.g:2545:2: ( ruleEDouble )
            {
            // InternalArmurerieDsl.g:2545:2: ( ruleEDouble )
            // InternalArmurerieDsl.g:2546:3: ruleEDouble
            {
             before(grammarAccess.getModele3DAccess().getPositionZEDoubleParserRuleCall_5_6_0()); 
            pushFollow(FOLLOW_2);
            ruleEDouble();

            state._fsp--;

             after(grammarAccess.getModele3DAccess().getPositionZEDoubleParserRuleCall_5_6_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Modele3D__PositionZAssignment_5_6"

    // Delegated rules


 

    public static final BitSet FOLLOW_1 = new BitSet(new long[]{0x0000000000000000L});
    public static final BitSet FOLLOW_2 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_3 = new BitSet(new long[]{0x0000000000000020L});
    public static final BitSet FOLLOW_4 = new BitSet(new long[]{0x0000000000008000L});
    public static final BitSet FOLLOW_5 = new BitSet(new long[]{0x00000000000B0000L});
    public static final BitSet FOLLOW_6 = new BitSet(new long[]{0x00000000000A0002L});
    public static final BitSet FOLLOW_7 = new BitSet(new long[]{0x0000000000040000L});
    public static final BitSet FOLLOW_8 = new BitSet(new long[]{0x0000000000020000L});
    public static final BitSet FOLLOW_9 = new BitSet(new long[]{0x0000000000100000L});
    public static final BitSet FOLLOW_10 = new BitSet(new long[]{0x0000000008640000L});
    public static final BitSet FOLLOW_11 = new BitSet(new long[]{0x0000000000800000L});
    public static final BitSet FOLLOW_12 = new BitSet(new long[]{0x0000000000010000L});
    public static final BitSet FOLLOW_13 = new BitSet(new long[]{0x0000000000800002L});
    public static final BitSet FOLLOW_14 = new BitSet(new long[]{0x000000000BE50000L});
    public static final BitSet FOLLOW_15 = new BitSet(new long[]{0x0000000400000010L});
    public static final BitSet FOLLOW_16 = new BitSet(new long[]{0x0000000004000000L});
    public static final BitSet FOLLOW_17 = new BitSet(new long[]{0x0000000010000000L});
    public static final BitSet FOLLOW_18 = new BitSet(new long[]{0x0000000000003800L});
    public static final BitSet FOLLOW_19 = new BitSet(new long[]{0x0000000060000000L});
    public static final BitSet FOLLOW_20 = new BitSet(new long[]{0x0000000080000000L});
    public static final BitSet FOLLOW_21 = new BitSet(new long[]{0x0000000100000000L});
    public static final BitSet FOLLOW_22 = new BitSet(new long[]{0x0000000200000000L});
    public static final BitSet FOLLOW_23 = new BitSet(new long[]{0x0000000800000000L});
    public static final BitSet FOLLOW_24 = new BitSet(new long[]{0x0000000000000010L});

}