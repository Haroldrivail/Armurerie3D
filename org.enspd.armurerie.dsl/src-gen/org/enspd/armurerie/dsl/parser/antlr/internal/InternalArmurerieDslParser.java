package org.enspd.armurerie.dsl.parser.antlr.internal;

import org.eclipse.xtext.*;
import org.eclipse.xtext.parser.*;
import org.eclipse.xtext.parser.impl.*;
import org.eclipse.emf.ecore.util.EcoreUtil;
import org.eclipse.emf.ecore.EObject;
import org.eclipse.emf.common.util.Enumerator;
import org.eclipse.xtext.parser.antlr.AbstractInternalAntlrParser;
import org.eclipse.xtext.parser.antlr.XtextTokenStream;
import org.eclipse.xtext.parser.antlr.XtextTokenStream.HiddenTokens;
import org.eclipse.xtext.parser.antlr.AntlrDatatypeRuleToken;
import org.enspd.armurerie.dsl.services.ArmurerieDslGrammarAccess;



import org.antlr.runtime.*;
import java.util.Stack;
import java.util.List;
import java.util.ArrayList;

@SuppressWarnings("all")
public class InternalArmurerieDslParser extends AbstractInternalAntlrParser {
    public static final String[] tokenNames = new String[] {
        "<invalid>", "<EOR>", "<DOWN>", "<UP>", "RULE_STRING", "RULE_INT", "RULE_ID", "RULE_ML_COMMENT", "RULE_SL_COMMENT", "RULE_WS", "RULE_ANY_OTHER", "'catalogue'", "'{'", "'}'", "'categorie'", "'description'", "'arme'", "'calibre'", "'fabricant'", "'pays'", "'composant'", "'materiau'", "'poids'", "'g'", "'modele3D'", "'format'", "'echelle'", "'position'", "'('", "','", "')'", "'-'", "'.'", "'GLTF'", "'GLB'", "'OBJ'"
    };
    public static final int RULE_STRING=4;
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
    public static final int RULE_INT=5;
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

        public InternalArmurerieDslParser(TokenStream input, ArmurerieDslGrammarAccess grammarAccess) {
            this(input);
            this.grammarAccess = grammarAccess;
            registerRules(grammarAccess.getGrammar());
        }

        @Override
        protected String getFirstRuleName() {
        	return "Catalogue";
       	}

       	@Override
       	protected ArmurerieDslGrammarAccess getGrammarAccess() {
       		return grammarAccess;
       	}




    // $ANTLR start "entryRuleCatalogue"
    // InternalArmurerieDsl.g:65:1: entryRuleCatalogue returns [EObject current=null] : iv_ruleCatalogue= ruleCatalogue EOF ;
    public final EObject entryRuleCatalogue() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleCatalogue = null;


        try {
            // InternalArmurerieDsl.g:65:50: (iv_ruleCatalogue= ruleCatalogue EOF )
            // InternalArmurerieDsl.g:66:2: iv_ruleCatalogue= ruleCatalogue EOF
            {
             newCompositeNode(grammarAccess.getCatalogueRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleCatalogue=ruleCatalogue();

            state._fsp--;

             current =iv_ruleCatalogue; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleCatalogue"


    // $ANTLR start "ruleCatalogue"
    // InternalArmurerieDsl.g:72:1: ruleCatalogue returns [EObject current=null] : (otherlv_0= 'catalogue' ( (lv_nom_1_0= RULE_STRING ) ) otherlv_2= '{' ( ( (lv_categories_3_0= ruleCategorie ) ) | ( (lv_armes_4_0= ruleArme ) ) )* otherlv_5= '}' ) ;
    public final EObject ruleCatalogue() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token lv_nom_1_0=null;
        Token otherlv_2=null;
        Token otherlv_5=null;
        EObject lv_categories_3_0 = null;

        EObject lv_armes_4_0 = null;



        	enterRule();

        try {
            // InternalArmurerieDsl.g:78:2: ( (otherlv_0= 'catalogue' ( (lv_nom_1_0= RULE_STRING ) ) otherlv_2= '{' ( ( (lv_categories_3_0= ruleCategorie ) ) | ( (lv_armes_4_0= ruleArme ) ) )* otherlv_5= '}' ) )
            // InternalArmurerieDsl.g:79:2: (otherlv_0= 'catalogue' ( (lv_nom_1_0= RULE_STRING ) ) otherlv_2= '{' ( ( (lv_categories_3_0= ruleCategorie ) ) | ( (lv_armes_4_0= ruleArme ) ) )* otherlv_5= '}' )
            {
            // InternalArmurerieDsl.g:79:2: (otherlv_0= 'catalogue' ( (lv_nom_1_0= RULE_STRING ) ) otherlv_2= '{' ( ( (lv_categories_3_0= ruleCategorie ) ) | ( (lv_armes_4_0= ruleArme ) ) )* otherlv_5= '}' )
            // InternalArmurerieDsl.g:80:3: otherlv_0= 'catalogue' ( (lv_nom_1_0= RULE_STRING ) ) otherlv_2= '{' ( ( (lv_categories_3_0= ruleCategorie ) ) | ( (lv_armes_4_0= ruleArme ) ) )* otherlv_5= '}'
            {
            otherlv_0=(Token)match(input,11,FOLLOW_3); 

            			newLeafNode(otherlv_0, grammarAccess.getCatalogueAccess().getCatalogueKeyword_0());
            		
            // InternalArmurerieDsl.g:84:3: ( (lv_nom_1_0= RULE_STRING ) )
            // InternalArmurerieDsl.g:85:4: (lv_nom_1_0= RULE_STRING )
            {
            // InternalArmurerieDsl.g:85:4: (lv_nom_1_0= RULE_STRING )
            // InternalArmurerieDsl.g:86:5: lv_nom_1_0= RULE_STRING
            {
            lv_nom_1_0=(Token)match(input,RULE_STRING,FOLLOW_4); 

            					newLeafNode(lv_nom_1_0, grammarAccess.getCatalogueAccess().getNomSTRINGTerminalRuleCall_1_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getCatalogueRule());
            					}
            					setWithLastConsumed(
            						current,
            						"nom",
            						lv_nom_1_0,
            						"org.eclipse.xtext.common.Terminals.STRING");
            				

            }


            }

            otherlv_2=(Token)match(input,12,FOLLOW_5); 

            			newLeafNode(otherlv_2, grammarAccess.getCatalogueAccess().getLeftCurlyBracketKeyword_2());
            		
            // InternalArmurerieDsl.g:106:3: ( ( (lv_categories_3_0= ruleCategorie ) ) | ( (lv_armes_4_0= ruleArme ) ) )*
            loop1:
            do {
                int alt1=3;
                int LA1_0 = input.LA(1);

                if ( (LA1_0==14) ) {
                    alt1=1;
                }
                else if ( (LA1_0==16) ) {
                    alt1=2;
                }


                switch (alt1) {
            	case 1 :
            	    // InternalArmurerieDsl.g:107:4: ( (lv_categories_3_0= ruleCategorie ) )
            	    {
            	    // InternalArmurerieDsl.g:107:4: ( (lv_categories_3_0= ruleCategorie ) )
            	    // InternalArmurerieDsl.g:108:5: (lv_categories_3_0= ruleCategorie )
            	    {
            	    // InternalArmurerieDsl.g:108:5: (lv_categories_3_0= ruleCategorie )
            	    // InternalArmurerieDsl.g:109:6: lv_categories_3_0= ruleCategorie
            	    {

            	    						newCompositeNode(grammarAccess.getCatalogueAccess().getCategoriesCategorieParserRuleCall_3_0_0());
            	    					
            	    pushFollow(FOLLOW_5);
            	    lv_categories_3_0=ruleCategorie();

            	    state._fsp--;


            	    						if (current==null) {
            	    							current = createModelElementForParent(grammarAccess.getCatalogueRule());
            	    						}
            	    						add(
            	    							current,
            	    							"categories",
            	    							lv_categories_3_0,
            	    							"org.enspd.armurerie.dsl.ArmurerieDsl.Categorie");
            	    						afterParserOrEnumRuleCall();
            	    					

            	    }


            	    }


            	    }
            	    break;
            	case 2 :
            	    // InternalArmurerieDsl.g:127:4: ( (lv_armes_4_0= ruleArme ) )
            	    {
            	    // InternalArmurerieDsl.g:127:4: ( (lv_armes_4_0= ruleArme ) )
            	    // InternalArmurerieDsl.g:128:5: (lv_armes_4_0= ruleArme )
            	    {
            	    // InternalArmurerieDsl.g:128:5: (lv_armes_4_0= ruleArme )
            	    // InternalArmurerieDsl.g:129:6: lv_armes_4_0= ruleArme
            	    {

            	    						newCompositeNode(grammarAccess.getCatalogueAccess().getArmesArmeParserRuleCall_3_1_0());
            	    					
            	    pushFollow(FOLLOW_5);
            	    lv_armes_4_0=ruleArme();

            	    state._fsp--;


            	    						if (current==null) {
            	    							current = createModelElementForParent(grammarAccess.getCatalogueRule());
            	    						}
            	    						add(
            	    							current,
            	    							"armes",
            	    							lv_armes_4_0,
            	    							"org.enspd.armurerie.dsl.ArmurerieDsl.Arme");
            	    						afterParserOrEnumRuleCall();
            	    					

            	    }


            	    }


            	    }
            	    break;

            	default :
            	    break loop1;
                }
            } while (true);

            otherlv_5=(Token)match(input,13,FOLLOW_2); 

            			newLeafNode(otherlv_5, grammarAccess.getCatalogueAccess().getRightCurlyBracketKeyword_4());
            		

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleCatalogue"


    // $ANTLR start "entryRuleCategorie"
    // InternalArmurerieDsl.g:155:1: entryRuleCategorie returns [EObject current=null] : iv_ruleCategorie= ruleCategorie EOF ;
    public final EObject entryRuleCategorie() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleCategorie = null;


        try {
            // InternalArmurerieDsl.g:155:50: (iv_ruleCategorie= ruleCategorie EOF )
            // InternalArmurerieDsl.g:156:2: iv_ruleCategorie= ruleCategorie EOF
            {
             newCompositeNode(grammarAccess.getCategorieRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleCategorie=ruleCategorie();

            state._fsp--;

             current =iv_ruleCategorie; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleCategorie"


    // $ANTLR start "ruleCategorie"
    // InternalArmurerieDsl.g:162:1: ruleCategorie returns [EObject current=null] : (otherlv_0= 'categorie' ( (lv_nom_1_0= RULE_STRING ) ) (otherlv_2= 'description' ( (lv_description_3_0= RULE_STRING ) ) )? ) ;
    public final EObject ruleCategorie() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token lv_nom_1_0=null;
        Token otherlv_2=null;
        Token lv_description_3_0=null;


        	enterRule();

        try {
            // InternalArmurerieDsl.g:168:2: ( (otherlv_0= 'categorie' ( (lv_nom_1_0= RULE_STRING ) ) (otherlv_2= 'description' ( (lv_description_3_0= RULE_STRING ) ) )? ) )
            // InternalArmurerieDsl.g:169:2: (otherlv_0= 'categorie' ( (lv_nom_1_0= RULE_STRING ) ) (otherlv_2= 'description' ( (lv_description_3_0= RULE_STRING ) ) )? )
            {
            // InternalArmurerieDsl.g:169:2: (otherlv_0= 'categorie' ( (lv_nom_1_0= RULE_STRING ) ) (otherlv_2= 'description' ( (lv_description_3_0= RULE_STRING ) ) )? )
            // InternalArmurerieDsl.g:170:3: otherlv_0= 'categorie' ( (lv_nom_1_0= RULE_STRING ) ) (otherlv_2= 'description' ( (lv_description_3_0= RULE_STRING ) ) )?
            {
            otherlv_0=(Token)match(input,14,FOLLOW_3); 

            			newLeafNode(otherlv_0, grammarAccess.getCategorieAccess().getCategorieKeyword_0());
            		
            // InternalArmurerieDsl.g:174:3: ( (lv_nom_1_0= RULE_STRING ) )
            // InternalArmurerieDsl.g:175:4: (lv_nom_1_0= RULE_STRING )
            {
            // InternalArmurerieDsl.g:175:4: (lv_nom_1_0= RULE_STRING )
            // InternalArmurerieDsl.g:176:5: lv_nom_1_0= RULE_STRING
            {
            lv_nom_1_0=(Token)match(input,RULE_STRING,FOLLOW_6); 

            					newLeafNode(lv_nom_1_0, grammarAccess.getCategorieAccess().getNomSTRINGTerminalRuleCall_1_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getCategorieRule());
            					}
            					setWithLastConsumed(
            						current,
            						"nom",
            						lv_nom_1_0,
            						"org.eclipse.xtext.common.Terminals.STRING");
            				

            }


            }

            // InternalArmurerieDsl.g:192:3: (otherlv_2= 'description' ( (lv_description_3_0= RULE_STRING ) ) )?
            int alt2=2;
            int LA2_0 = input.LA(1);

            if ( (LA2_0==15) ) {
                alt2=1;
            }
            switch (alt2) {
                case 1 :
                    // InternalArmurerieDsl.g:193:4: otherlv_2= 'description' ( (lv_description_3_0= RULE_STRING ) )
                    {
                    otherlv_2=(Token)match(input,15,FOLLOW_3); 

                    				newLeafNode(otherlv_2, grammarAccess.getCategorieAccess().getDescriptionKeyword_2_0());
                    			
                    // InternalArmurerieDsl.g:197:4: ( (lv_description_3_0= RULE_STRING ) )
                    // InternalArmurerieDsl.g:198:5: (lv_description_3_0= RULE_STRING )
                    {
                    // InternalArmurerieDsl.g:198:5: (lv_description_3_0= RULE_STRING )
                    // InternalArmurerieDsl.g:199:6: lv_description_3_0= RULE_STRING
                    {
                    lv_description_3_0=(Token)match(input,RULE_STRING,FOLLOW_2); 

                    						newLeafNode(lv_description_3_0, grammarAccess.getCategorieAccess().getDescriptionSTRINGTerminalRuleCall_2_1_0());
                    					

                    						if (current==null) {
                    							current = createModelElement(grammarAccess.getCategorieRule());
                    						}
                    						setWithLastConsumed(
                    							current,
                    							"description",
                    							lv_description_3_0,
                    							"org.eclipse.xtext.common.Terminals.STRING");
                    					

                    }


                    }


                    }
                    break;

            }


            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleCategorie"


    // $ANTLR start "entryRuleArme"
    // InternalArmurerieDsl.g:220:1: entryRuleArme returns [EObject current=null] : iv_ruleArme= ruleArme EOF ;
    public final EObject entryRuleArme() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleArme = null;


        try {
            // InternalArmurerieDsl.g:220:45: (iv_ruleArme= ruleArme EOF )
            // InternalArmurerieDsl.g:221:2: iv_ruleArme= ruleArme EOF
            {
             newCompositeNode(grammarAccess.getArmeRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleArme=ruleArme();

            state._fsp--;

             current =iv_ruleArme; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleArme"


    // $ANTLR start "ruleArme"
    // InternalArmurerieDsl.g:227:1: ruleArme returns [EObject current=null] : (otherlv_0= 'arme' ( (lv_id_1_0= RULE_STRING ) ) ( (lv_nom_2_0= RULE_STRING ) ) otherlv_3= '{' otherlv_4= 'categorie' ( (otherlv_5= RULE_STRING ) ) otherlv_6= 'calibre' ( (lv_calibre_7_0= RULE_STRING ) ) (otherlv_8= 'fabricant' ( (lv_fabricant_9_0= RULE_STRING ) ) )? (otherlv_10= 'pays' ( (lv_paysOrigine_11_0= RULE_STRING ) ) )? (otherlv_12= 'description' ( (lv_description_13_0= RULE_STRING ) ) )? ( (lv_modele3D_14_0= ruleModele3D ) ) ( (lv_composants_15_0= ruleComposant ) )+ otherlv_16= '}' ) ;
    public final EObject ruleArme() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token lv_id_1_0=null;
        Token lv_nom_2_0=null;
        Token otherlv_3=null;
        Token otherlv_4=null;
        Token otherlv_5=null;
        Token otherlv_6=null;
        Token lv_calibre_7_0=null;
        Token otherlv_8=null;
        Token lv_fabricant_9_0=null;
        Token otherlv_10=null;
        Token lv_paysOrigine_11_0=null;
        Token otherlv_12=null;
        Token lv_description_13_0=null;
        Token otherlv_16=null;
        EObject lv_modele3D_14_0 = null;

        EObject lv_composants_15_0 = null;



        	enterRule();

        try {
            // InternalArmurerieDsl.g:233:2: ( (otherlv_0= 'arme' ( (lv_id_1_0= RULE_STRING ) ) ( (lv_nom_2_0= RULE_STRING ) ) otherlv_3= '{' otherlv_4= 'categorie' ( (otherlv_5= RULE_STRING ) ) otherlv_6= 'calibre' ( (lv_calibre_7_0= RULE_STRING ) ) (otherlv_8= 'fabricant' ( (lv_fabricant_9_0= RULE_STRING ) ) )? (otherlv_10= 'pays' ( (lv_paysOrigine_11_0= RULE_STRING ) ) )? (otherlv_12= 'description' ( (lv_description_13_0= RULE_STRING ) ) )? ( (lv_modele3D_14_0= ruleModele3D ) ) ( (lv_composants_15_0= ruleComposant ) )+ otherlv_16= '}' ) )
            // InternalArmurerieDsl.g:234:2: (otherlv_0= 'arme' ( (lv_id_1_0= RULE_STRING ) ) ( (lv_nom_2_0= RULE_STRING ) ) otherlv_3= '{' otherlv_4= 'categorie' ( (otherlv_5= RULE_STRING ) ) otherlv_6= 'calibre' ( (lv_calibre_7_0= RULE_STRING ) ) (otherlv_8= 'fabricant' ( (lv_fabricant_9_0= RULE_STRING ) ) )? (otherlv_10= 'pays' ( (lv_paysOrigine_11_0= RULE_STRING ) ) )? (otherlv_12= 'description' ( (lv_description_13_0= RULE_STRING ) ) )? ( (lv_modele3D_14_0= ruleModele3D ) ) ( (lv_composants_15_0= ruleComposant ) )+ otherlv_16= '}' )
            {
            // InternalArmurerieDsl.g:234:2: (otherlv_0= 'arme' ( (lv_id_1_0= RULE_STRING ) ) ( (lv_nom_2_0= RULE_STRING ) ) otherlv_3= '{' otherlv_4= 'categorie' ( (otherlv_5= RULE_STRING ) ) otherlv_6= 'calibre' ( (lv_calibre_7_0= RULE_STRING ) ) (otherlv_8= 'fabricant' ( (lv_fabricant_9_0= RULE_STRING ) ) )? (otherlv_10= 'pays' ( (lv_paysOrigine_11_0= RULE_STRING ) ) )? (otherlv_12= 'description' ( (lv_description_13_0= RULE_STRING ) ) )? ( (lv_modele3D_14_0= ruleModele3D ) ) ( (lv_composants_15_0= ruleComposant ) )+ otherlv_16= '}' )
            // InternalArmurerieDsl.g:235:3: otherlv_0= 'arme' ( (lv_id_1_0= RULE_STRING ) ) ( (lv_nom_2_0= RULE_STRING ) ) otherlv_3= '{' otherlv_4= 'categorie' ( (otherlv_5= RULE_STRING ) ) otherlv_6= 'calibre' ( (lv_calibre_7_0= RULE_STRING ) ) (otherlv_8= 'fabricant' ( (lv_fabricant_9_0= RULE_STRING ) ) )? (otherlv_10= 'pays' ( (lv_paysOrigine_11_0= RULE_STRING ) ) )? (otherlv_12= 'description' ( (lv_description_13_0= RULE_STRING ) ) )? ( (lv_modele3D_14_0= ruleModele3D ) ) ( (lv_composants_15_0= ruleComposant ) )+ otherlv_16= '}'
            {
            otherlv_0=(Token)match(input,16,FOLLOW_3); 

            			newLeafNode(otherlv_0, grammarAccess.getArmeAccess().getArmeKeyword_0());
            		
            // InternalArmurerieDsl.g:239:3: ( (lv_id_1_0= RULE_STRING ) )
            // InternalArmurerieDsl.g:240:4: (lv_id_1_0= RULE_STRING )
            {
            // InternalArmurerieDsl.g:240:4: (lv_id_1_0= RULE_STRING )
            // InternalArmurerieDsl.g:241:5: lv_id_1_0= RULE_STRING
            {
            lv_id_1_0=(Token)match(input,RULE_STRING,FOLLOW_3); 

            					newLeafNode(lv_id_1_0, grammarAccess.getArmeAccess().getIdSTRINGTerminalRuleCall_1_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getArmeRule());
            					}
            					setWithLastConsumed(
            						current,
            						"id",
            						lv_id_1_0,
            						"org.eclipse.xtext.common.Terminals.STRING");
            				

            }


            }

            // InternalArmurerieDsl.g:257:3: ( (lv_nom_2_0= RULE_STRING ) )
            // InternalArmurerieDsl.g:258:4: (lv_nom_2_0= RULE_STRING )
            {
            // InternalArmurerieDsl.g:258:4: (lv_nom_2_0= RULE_STRING )
            // InternalArmurerieDsl.g:259:5: lv_nom_2_0= RULE_STRING
            {
            lv_nom_2_0=(Token)match(input,RULE_STRING,FOLLOW_4); 

            					newLeafNode(lv_nom_2_0, grammarAccess.getArmeAccess().getNomSTRINGTerminalRuleCall_2_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getArmeRule());
            					}
            					setWithLastConsumed(
            						current,
            						"nom",
            						lv_nom_2_0,
            						"org.eclipse.xtext.common.Terminals.STRING");
            				

            }


            }

            otherlv_3=(Token)match(input,12,FOLLOW_7); 

            			newLeafNode(otherlv_3, grammarAccess.getArmeAccess().getLeftCurlyBracketKeyword_3());
            		
            otherlv_4=(Token)match(input,14,FOLLOW_3); 

            			newLeafNode(otherlv_4, grammarAccess.getArmeAccess().getCategorieKeyword_4());
            		
            // InternalArmurerieDsl.g:283:3: ( (otherlv_5= RULE_STRING ) )
            // InternalArmurerieDsl.g:284:4: (otherlv_5= RULE_STRING )
            {
            // InternalArmurerieDsl.g:284:4: (otherlv_5= RULE_STRING )
            // InternalArmurerieDsl.g:285:5: otherlv_5= RULE_STRING
            {

            					if (current==null) {
            						current = createModelElement(grammarAccess.getArmeRule());
            					}
            				
            otherlv_5=(Token)match(input,RULE_STRING,FOLLOW_8); 

            					newLeafNode(otherlv_5, grammarAccess.getArmeAccess().getCategorieCategorieCrossReference_5_0());
            				

            }


            }

            otherlv_6=(Token)match(input,17,FOLLOW_3); 

            			newLeafNode(otherlv_6, grammarAccess.getArmeAccess().getCalibreKeyword_6());
            		
            // InternalArmurerieDsl.g:300:3: ( (lv_calibre_7_0= RULE_STRING ) )
            // InternalArmurerieDsl.g:301:4: (lv_calibre_7_0= RULE_STRING )
            {
            // InternalArmurerieDsl.g:301:4: (lv_calibre_7_0= RULE_STRING )
            // InternalArmurerieDsl.g:302:5: lv_calibre_7_0= RULE_STRING
            {
            lv_calibre_7_0=(Token)match(input,RULE_STRING,FOLLOW_9); 

            					newLeafNode(lv_calibre_7_0, grammarAccess.getArmeAccess().getCalibreSTRINGTerminalRuleCall_7_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getArmeRule());
            					}
            					setWithLastConsumed(
            						current,
            						"calibre",
            						lv_calibre_7_0,
            						"org.eclipse.xtext.common.Terminals.STRING");
            				

            }


            }

            // InternalArmurerieDsl.g:318:3: (otherlv_8= 'fabricant' ( (lv_fabricant_9_0= RULE_STRING ) ) )?
            int alt3=2;
            int LA3_0 = input.LA(1);

            if ( (LA3_0==18) ) {
                alt3=1;
            }
            switch (alt3) {
                case 1 :
                    // InternalArmurerieDsl.g:319:4: otherlv_8= 'fabricant' ( (lv_fabricant_9_0= RULE_STRING ) )
                    {
                    otherlv_8=(Token)match(input,18,FOLLOW_3); 

                    				newLeafNode(otherlv_8, grammarAccess.getArmeAccess().getFabricantKeyword_8_0());
                    			
                    // InternalArmurerieDsl.g:323:4: ( (lv_fabricant_9_0= RULE_STRING ) )
                    // InternalArmurerieDsl.g:324:5: (lv_fabricant_9_0= RULE_STRING )
                    {
                    // InternalArmurerieDsl.g:324:5: (lv_fabricant_9_0= RULE_STRING )
                    // InternalArmurerieDsl.g:325:6: lv_fabricant_9_0= RULE_STRING
                    {
                    lv_fabricant_9_0=(Token)match(input,RULE_STRING,FOLLOW_9); 

                    						newLeafNode(lv_fabricant_9_0, grammarAccess.getArmeAccess().getFabricantSTRINGTerminalRuleCall_8_1_0());
                    					

                    						if (current==null) {
                    							current = createModelElement(grammarAccess.getArmeRule());
                    						}
                    						setWithLastConsumed(
                    							current,
                    							"fabricant",
                    							lv_fabricant_9_0,
                    							"org.eclipse.xtext.common.Terminals.STRING");
                    					

                    }


                    }


                    }
                    break;

            }

            // InternalArmurerieDsl.g:342:3: (otherlv_10= 'pays' ( (lv_paysOrigine_11_0= RULE_STRING ) ) )?
            int alt4=2;
            int LA4_0 = input.LA(1);

            if ( (LA4_0==19) ) {
                alt4=1;
            }
            switch (alt4) {
                case 1 :
                    // InternalArmurerieDsl.g:343:4: otherlv_10= 'pays' ( (lv_paysOrigine_11_0= RULE_STRING ) )
                    {
                    otherlv_10=(Token)match(input,19,FOLLOW_3); 

                    				newLeafNode(otherlv_10, grammarAccess.getArmeAccess().getPaysKeyword_9_0());
                    			
                    // InternalArmurerieDsl.g:347:4: ( (lv_paysOrigine_11_0= RULE_STRING ) )
                    // InternalArmurerieDsl.g:348:5: (lv_paysOrigine_11_0= RULE_STRING )
                    {
                    // InternalArmurerieDsl.g:348:5: (lv_paysOrigine_11_0= RULE_STRING )
                    // InternalArmurerieDsl.g:349:6: lv_paysOrigine_11_0= RULE_STRING
                    {
                    lv_paysOrigine_11_0=(Token)match(input,RULE_STRING,FOLLOW_9); 

                    						newLeafNode(lv_paysOrigine_11_0, grammarAccess.getArmeAccess().getPaysOrigineSTRINGTerminalRuleCall_9_1_0());
                    					

                    						if (current==null) {
                    							current = createModelElement(grammarAccess.getArmeRule());
                    						}
                    						setWithLastConsumed(
                    							current,
                    							"paysOrigine",
                    							lv_paysOrigine_11_0,
                    							"org.eclipse.xtext.common.Terminals.STRING");
                    					

                    }


                    }


                    }
                    break;

            }

            // InternalArmurerieDsl.g:366:3: (otherlv_12= 'description' ( (lv_description_13_0= RULE_STRING ) ) )?
            int alt5=2;
            int LA5_0 = input.LA(1);

            if ( (LA5_0==15) ) {
                alt5=1;
            }
            switch (alt5) {
                case 1 :
                    // InternalArmurerieDsl.g:367:4: otherlv_12= 'description' ( (lv_description_13_0= RULE_STRING ) )
                    {
                    otherlv_12=(Token)match(input,15,FOLLOW_3); 

                    				newLeafNode(otherlv_12, grammarAccess.getArmeAccess().getDescriptionKeyword_10_0());
                    			
                    // InternalArmurerieDsl.g:371:4: ( (lv_description_13_0= RULE_STRING ) )
                    // InternalArmurerieDsl.g:372:5: (lv_description_13_0= RULE_STRING )
                    {
                    // InternalArmurerieDsl.g:372:5: (lv_description_13_0= RULE_STRING )
                    // InternalArmurerieDsl.g:373:6: lv_description_13_0= RULE_STRING
                    {
                    lv_description_13_0=(Token)match(input,RULE_STRING,FOLLOW_9); 

                    						newLeafNode(lv_description_13_0, grammarAccess.getArmeAccess().getDescriptionSTRINGTerminalRuleCall_10_1_0());
                    					

                    						if (current==null) {
                    							current = createModelElement(grammarAccess.getArmeRule());
                    						}
                    						setWithLastConsumed(
                    							current,
                    							"description",
                    							lv_description_13_0,
                    							"org.eclipse.xtext.common.Terminals.STRING");
                    					

                    }


                    }


                    }
                    break;

            }

            // InternalArmurerieDsl.g:390:3: ( (lv_modele3D_14_0= ruleModele3D ) )
            // InternalArmurerieDsl.g:391:4: (lv_modele3D_14_0= ruleModele3D )
            {
            // InternalArmurerieDsl.g:391:4: (lv_modele3D_14_0= ruleModele3D )
            // InternalArmurerieDsl.g:392:5: lv_modele3D_14_0= ruleModele3D
            {

            					newCompositeNode(grammarAccess.getArmeAccess().getModele3DModele3DParserRuleCall_11_0());
            				
            pushFollow(FOLLOW_10);
            lv_modele3D_14_0=ruleModele3D();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getArmeRule());
            					}
            					set(
            						current,
            						"modele3D",
            						lv_modele3D_14_0,
            						"org.enspd.armurerie.dsl.ArmurerieDsl.Modele3D");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            // InternalArmurerieDsl.g:409:3: ( (lv_composants_15_0= ruleComposant ) )+
            int cnt6=0;
            loop6:
            do {
                int alt6=2;
                int LA6_0 = input.LA(1);

                if ( (LA6_0==20) ) {
                    alt6=1;
                }


                switch (alt6) {
            	case 1 :
            	    // InternalArmurerieDsl.g:410:4: (lv_composants_15_0= ruleComposant )
            	    {
            	    // InternalArmurerieDsl.g:410:4: (lv_composants_15_0= ruleComposant )
            	    // InternalArmurerieDsl.g:411:5: lv_composants_15_0= ruleComposant
            	    {

            	    					newCompositeNode(grammarAccess.getArmeAccess().getComposantsComposantParserRuleCall_12_0());
            	    				
            	    pushFollow(FOLLOW_11);
            	    lv_composants_15_0=ruleComposant();

            	    state._fsp--;


            	    					if (current==null) {
            	    						current = createModelElementForParent(grammarAccess.getArmeRule());
            	    					}
            	    					add(
            	    						current,
            	    						"composants",
            	    						lv_composants_15_0,
            	    						"org.enspd.armurerie.dsl.ArmurerieDsl.Composant");
            	    					afterParserOrEnumRuleCall();
            	    				

            	    }


            	    }
            	    break;

            	default :
            	    if ( cnt6 >= 1 ) break loop6;
                        EarlyExitException eee =
                            new EarlyExitException(6, input);
                        throw eee;
                }
                cnt6++;
            } while (true);

            otherlv_16=(Token)match(input,13,FOLLOW_2); 

            			newLeafNode(otherlv_16, grammarAccess.getArmeAccess().getRightCurlyBracketKeyword_13());
            		

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleArme"


    // $ANTLR start "entryRuleComposant"
    // InternalArmurerieDsl.g:436:1: entryRuleComposant returns [EObject current=null] : iv_ruleComposant= ruleComposant EOF ;
    public final EObject entryRuleComposant() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleComposant = null;


        try {
            // InternalArmurerieDsl.g:436:50: (iv_ruleComposant= ruleComposant EOF )
            // InternalArmurerieDsl.g:437:2: iv_ruleComposant= ruleComposant EOF
            {
             newCompositeNode(grammarAccess.getComposantRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleComposant=ruleComposant();

            state._fsp--;

             current =iv_ruleComposant; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleComposant"


    // $ANTLR start "ruleComposant"
    // InternalArmurerieDsl.g:443:1: ruleComposant returns [EObject current=null] : (otherlv_0= 'composant' ( (lv_nom_1_0= RULE_STRING ) ) otherlv_2= '{' (otherlv_3= 'materiau' ( (lv_materiau_4_0= RULE_STRING ) ) )? (otherlv_5= 'poids' ( (lv_poidsGrammes_6_0= ruleEInt ) ) otherlv_7= 'g' )? (otherlv_8= 'description' ( (lv_description_9_0= RULE_STRING ) ) )? ( (lv_modele3D_10_0= ruleModele3D ) )? ( (lv_sousComposants_11_0= ruleComposant ) )* otherlv_12= '}' ) ;
    public final EObject ruleComposant() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token lv_nom_1_0=null;
        Token otherlv_2=null;
        Token otherlv_3=null;
        Token lv_materiau_4_0=null;
        Token otherlv_5=null;
        Token otherlv_7=null;
        Token otherlv_8=null;
        Token lv_description_9_0=null;
        Token otherlv_12=null;
        AntlrDatatypeRuleToken lv_poidsGrammes_6_0 = null;

        EObject lv_modele3D_10_0 = null;

        EObject lv_sousComposants_11_0 = null;



        	enterRule();

        try {
            // InternalArmurerieDsl.g:449:2: ( (otherlv_0= 'composant' ( (lv_nom_1_0= RULE_STRING ) ) otherlv_2= '{' (otherlv_3= 'materiau' ( (lv_materiau_4_0= RULE_STRING ) ) )? (otherlv_5= 'poids' ( (lv_poidsGrammes_6_0= ruleEInt ) ) otherlv_7= 'g' )? (otherlv_8= 'description' ( (lv_description_9_0= RULE_STRING ) ) )? ( (lv_modele3D_10_0= ruleModele3D ) )? ( (lv_sousComposants_11_0= ruleComposant ) )* otherlv_12= '}' ) )
            // InternalArmurerieDsl.g:450:2: (otherlv_0= 'composant' ( (lv_nom_1_0= RULE_STRING ) ) otherlv_2= '{' (otherlv_3= 'materiau' ( (lv_materiau_4_0= RULE_STRING ) ) )? (otherlv_5= 'poids' ( (lv_poidsGrammes_6_0= ruleEInt ) ) otherlv_7= 'g' )? (otherlv_8= 'description' ( (lv_description_9_0= RULE_STRING ) ) )? ( (lv_modele3D_10_0= ruleModele3D ) )? ( (lv_sousComposants_11_0= ruleComposant ) )* otherlv_12= '}' )
            {
            // InternalArmurerieDsl.g:450:2: (otherlv_0= 'composant' ( (lv_nom_1_0= RULE_STRING ) ) otherlv_2= '{' (otherlv_3= 'materiau' ( (lv_materiau_4_0= RULE_STRING ) ) )? (otherlv_5= 'poids' ( (lv_poidsGrammes_6_0= ruleEInt ) ) otherlv_7= 'g' )? (otherlv_8= 'description' ( (lv_description_9_0= RULE_STRING ) ) )? ( (lv_modele3D_10_0= ruleModele3D ) )? ( (lv_sousComposants_11_0= ruleComposant ) )* otherlv_12= '}' )
            // InternalArmurerieDsl.g:451:3: otherlv_0= 'composant' ( (lv_nom_1_0= RULE_STRING ) ) otherlv_2= '{' (otherlv_3= 'materiau' ( (lv_materiau_4_0= RULE_STRING ) ) )? (otherlv_5= 'poids' ( (lv_poidsGrammes_6_0= ruleEInt ) ) otherlv_7= 'g' )? (otherlv_8= 'description' ( (lv_description_9_0= RULE_STRING ) ) )? ( (lv_modele3D_10_0= ruleModele3D ) )? ( (lv_sousComposants_11_0= ruleComposant ) )* otherlv_12= '}'
            {
            otherlv_0=(Token)match(input,20,FOLLOW_3); 

            			newLeafNode(otherlv_0, grammarAccess.getComposantAccess().getComposantKeyword_0());
            		
            // InternalArmurerieDsl.g:455:3: ( (lv_nom_1_0= RULE_STRING ) )
            // InternalArmurerieDsl.g:456:4: (lv_nom_1_0= RULE_STRING )
            {
            // InternalArmurerieDsl.g:456:4: (lv_nom_1_0= RULE_STRING )
            // InternalArmurerieDsl.g:457:5: lv_nom_1_0= RULE_STRING
            {
            lv_nom_1_0=(Token)match(input,RULE_STRING,FOLLOW_4); 

            					newLeafNode(lv_nom_1_0, grammarAccess.getComposantAccess().getNomSTRINGTerminalRuleCall_1_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getComposantRule());
            					}
            					setWithLastConsumed(
            						current,
            						"nom",
            						lv_nom_1_0,
            						"org.eclipse.xtext.common.Terminals.STRING");
            				

            }


            }

            otherlv_2=(Token)match(input,12,FOLLOW_12); 

            			newLeafNode(otherlv_2, grammarAccess.getComposantAccess().getLeftCurlyBracketKeyword_2());
            		
            // InternalArmurerieDsl.g:477:3: (otherlv_3= 'materiau' ( (lv_materiau_4_0= RULE_STRING ) ) )?
            int alt7=2;
            int LA7_0 = input.LA(1);

            if ( (LA7_0==21) ) {
                alt7=1;
            }
            switch (alt7) {
                case 1 :
                    // InternalArmurerieDsl.g:478:4: otherlv_3= 'materiau' ( (lv_materiau_4_0= RULE_STRING ) )
                    {
                    otherlv_3=(Token)match(input,21,FOLLOW_3); 

                    				newLeafNode(otherlv_3, grammarAccess.getComposantAccess().getMateriauKeyword_3_0());
                    			
                    // InternalArmurerieDsl.g:482:4: ( (lv_materiau_4_0= RULE_STRING ) )
                    // InternalArmurerieDsl.g:483:5: (lv_materiau_4_0= RULE_STRING )
                    {
                    // InternalArmurerieDsl.g:483:5: (lv_materiau_4_0= RULE_STRING )
                    // InternalArmurerieDsl.g:484:6: lv_materiau_4_0= RULE_STRING
                    {
                    lv_materiau_4_0=(Token)match(input,RULE_STRING,FOLLOW_13); 

                    						newLeafNode(lv_materiau_4_0, grammarAccess.getComposantAccess().getMateriauSTRINGTerminalRuleCall_3_1_0());
                    					

                    						if (current==null) {
                    							current = createModelElement(grammarAccess.getComposantRule());
                    						}
                    						setWithLastConsumed(
                    							current,
                    							"materiau",
                    							lv_materiau_4_0,
                    							"org.eclipse.xtext.common.Terminals.STRING");
                    					

                    }


                    }


                    }
                    break;

            }

            // InternalArmurerieDsl.g:501:3: (otherlv_5= 'poids' ( (lv_poidsGrammes_6_0= ruleEInt ) ) otherlv_7= 'g' )?
            int alt8=2;
            int LA8_0 = input.LA(1);

            if ( (LA8_0==22) ) {
                alt8=1;
            }
            switch (alt8) {
                case 1 :
                    // InternalArmurerieDsl.g:502:4: otherlv_5= 'poids' ( (lv_poidsGrammes_6_0= ruleEInt ) ) otherlv_7= 'g'
                    {
                    otherlv_5=(Token)match(input,22,FOLLOW_14); 

                    				newLeafNode(otherlv_5, grammarAccess.getComposantAccess().getPoidsKeyword_4_0());
                    			
                    // InternalArmurerieDsl.g:506:4: ( (lv_poidsGrammes_6_0= ruleEInt ) )
                    // InternalArmurerieDsl.g:507:5: (lv_poidsGrammes_6_0= ruleEInt )
                    {
                    // InternalArmurerieDsl.g:507:5: (lv_poidsGrammes_6_0= ruleEInt )
                    // InternalArmurerieDsl.g:508:6: lv_poidsGrammes_6_0= ruleEInt
                    {

                    						newCompositeNode(grammarAccess.getComposantAccess().getPoidsGrammesEIntParserRuleCall_4_1_0());
                    					
                    pushFollow(FOLLOW_15);
                    lv_poidsGrammes_6_0=ruleEInt();

                    state._fsp--;


                    						if (current==null) {
                    							current = createModelElementForParent(grammarAccess.getComposantRule());
                    						}
                    						set(
                    							current,
                    							"poidsGrammes",
                    							lv_poidsGrammes_6_0,
                    							"org.enspd.armurerie.dsl.ArmurerieDsl.EInt");
                    						afterParserOrEnumRuleCall();
                    					

                    }


                    }

                    otherlv_7=(Token)match(input,23,FOLLOW_16); 

                    				newLeafNode(otherlv_7, grammarAccess.getComposantAccess().getGKeyword_4_2());
                    			

                    }
                    break;

            }

            // InternalArmurerieDsl.g:530:3: (otherlv_8= 'description' ( (lv_description_9_0= RULE_STRING ) ) )?
            int alt9=2;
            int LA9_0 = input.LA(1);

            if ( (LA9_0==15) ) {
                alt9=1;
            }
            switch (alt9) {
                case 1 :
                    // InternalArmurerieDsl.g:531:4: otherlv_8= 'description' ( (lv_description_9_0= RULE_STRING ) )
                    {
                    otherlv_8=(Token)match(input,15,FOLLOW_3); 

                    				newLeafNode(otherlv_8, grammarAccess.getComposantAccess().getDescriptionKeyword_5_0());
                    			
                    // InternalArmurerieDsl.g:535:4: ( (lv_description_9_0= RULE_STRING ) )
                    // InternalArmurerieDsl.g:536:5: (lv_description_9_0= RULE_STRING )
                    {
                    // InternalArmurerieDsl.g:536:5: (lv_description_9_0= RULE_STRING )
                    // InternalArmurerieDsl.g:537:6: lv_description_9_0= RULE_STRING
                    {
                    lv_description_9_0=(Token)match(input,RULE_STRING,FOLLOW_16); 

                    						newLeafNode(lv_description_9_0, grammarAccess.getComposantAccess().getDescriptionSTRINGTerminalRuleCall_5_1_0());
                    					

                    						if (current==null) {
                    							current = createModelElement(grammarAccess.getComposantRule());
                    						}
                    						setWithLastConsumed(
                    							current,
                    							"description",
                    							lv_description_9_0,
                    							"org.eclipse.xtext.common.Terminals.STRING");
                    					

                    }


                    }


                    }
                    break;

            }

            // InternalArmurerieDsl.g:554:3: ( (lv_modele3D_10_0= ruleModele3D ) )?
            int alt10=2;
            int LA10_0 = input.LA(1);

            if ( (LA10_0==24) ) {
                alt10=1;
            }
            switch (alt10) {
                case 1 :
                    // InternalArmurerieDsl.g:555:4: (lv_modele3D_10_0= ruleModele3D )
                    {
                    // InternalArmurerieDsl.g:555:4: (lv_modele3D_10_0= ruleModele3D )
                    // InternalArmurerieDsl.g:556:5: lv_modele3D_10_0= ruleModele3D
                    {

                    					newCompositeNode(grammarAccess.getComposantAccess().getModele3DModele3DParserRuleCall_6_0());
                    				
                    pushFollow(FOLLOW_11);
                    lv_modele3D_10_0=ruleModele3D();

                    state._fsp--;


                    					if (current==null) {
                    						current = createModelElementForParent(grammarAccess.getComposantRule());
                    					}
                    					set(
                    						current,
                    						"modele3D",
                    						lv_modele3D_10_0,
                    						"org.enspd.armurerie.dsl.ArmurerieDsl.Modele3D");
                    					afterParserOrEnumRuleCall();
                    				

                    }


                    }
                    break;

            }

            // InternalArmurerieDsl.g:573:3: ( (lv_sousComposants_11_0= ruleComposant ) )*
            loop11:
            do {
                int alt11=2;
                int LA11_0 = input.LA(1);

                if ( (LA11_0==20) ) {
                    alt11=1;
                }


                switch (alt11) {
            	case 1 :
            	    // InternalArmurerieDsl.g:574:4: (lv_sousComposants_11_0= ruleComposant )
            	    {
            	    // InternalArmurerieDsl.g:574:4: (lv_sousComposants_11_0= ruleComposant )
            	    // InternalArmurerieDsl.g:575:5: lv_sousComposants_11_0= ruleComposant
            	    {

            	    					newCompositeNode(grammarAccess.getComposantAccess().getSousComposantsComposantParserRuleCall_7_0());
            	    				
            	    pushFollow(FOLLOW_11);
            	    lv_sousComposants_11_0=ruleComposant();

            	    state._fsp--;


            	    					if (current==null) {
            	    						current = createModelElementForParent(grammarAccess.getComposantRule());
            	    					}
            	    					add(
            	    						current,
            	    						"sousComposants",
            	    						lv_sousComposants_11_0,
            	    						"org.enspd.armurerie.dsl.ArmurerieDsl.Composant");
            	    					afterParserOrEnumRuleCall();
            	    				

            	    }


            	    }
            	    break;

            	default :
            	    break loop11;
                }
            } while (true);

            otherlv_12=(Token)match(input,13,FOLLOW_2); 

            			newLeafNode(otherlv_12, grammarAccess.getComposantAccess().getRightCurlyBracketKeyword_8());
            		

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleComposant"


    // $ANTLR start "entryRuleModele3D"
    // InternalArmurerieDsl.g:600:1: entryRuleModele3D returns [EObject current=null] : iv_ruleModele3D= ruleModele3D EOF ;
    public final EObject entryRuleModele3D() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleModele3D = null;


        try {
            // InternalArmurerieDsl.g:600:49: (iv_ruleModele3D= ruleModele3D EOF )
            // InternalArmurerieDsl.g:601:2: iv_ruleModele3D= ruleModele3D EOF
            {
             newCompositeNode(grammarAccess.getModele3DRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleModele3D=ruleModele3D();

            state._fsp--;

             current =iv_ruleModele3D; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleModele3D"


    // $ANTLR start "ruleModele3D"
    // InternalArmurerieDsl.g:607:1: ruleModele3D returns [EObject current=null] : (otherlv_0= 'modele3D' ( (lv_cheminFichier_1_0= RULE_STRING ) ) otherlv_2= 'format' ( (lv_format_3_0= ruleFormatFichier3D ) ) (otherlv_4= 'echelle' ( (lv_echelle_5_0= ruleEDouble ) ) )? (otherlv_6= 'position' otherlv_7= '(' ( (lv_positionX_8_0= ruleEDouble ) ) otherlv_9= ',' ( (lv_positionY_10_0= ruleEDouble ) ) otherlv_11= ',' ( (lv_positionZ_12_0= ruleEDouble ) ) otherlv_13= ')' )? ) ;
    public final EObject ruleModele3D() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token lv_cheminFichier_1_0=null;
        Token otherlv_2=null;
        Token otherlv_4=null;
        Token otherlv_6=null;
        Token otherlv_7=null;
        Token otherlv_9=null;
        Token otherlv_11=null;
        Token otherlv_13=null;
        Enumerator lv_format_3_0 = null;

        AntlrDatatypeRuleToken lv_echelle_5_0 = null;

        AntlrDatatypeRuleToken lv_positionX_8_0 = null;

        AntlrDatatypeRuleToken lv_positionY_10_0 = null;

        AntlrDatatypeRuleToken lv_positionZ_12_0 = null;



        	enterRule();

        try {
            // InternalArmurerieDsl.g:613:2: ( (otherlv_0= 'modele3D' ( (lv_cheminFichier_1_0= RULE_STRING ) ) otherlv_2= 'format' ( (lv_format_3_0= ruleFormatFichier3D ) ) (otherlv_4= 'echelle' ( (lv_echelle_5_0= ruleEDouble ) ) )? (otherlv_6= 'position' otherlv_7= '(' ( (lv_positionX_8_0= ruleEDouble ) ) otherlv_9= ',' ( (lv_positionY_10_0= ruleEDouble ) ) otherlv_11= ',' ( (lv_positionZ_12_0= ruleEDouble ) ) otherlv_13= ')' )? ) )
            // InternalArmurerieDsl.g:614:2: (otherlv_0= 'modele3D' ( (lv_cheminFichier_1_0= RULE_STRING ) ) otherlv_2= 'format' ( (lv_format_3_0= ruleFormatFichier3D ) ) (otherlv_4= 'echelle' ( (lv_echelle_5_0= ruleEDouble ) ) )? (otherlv_6= 'position' otherlv_7= '(' ( (lv_positionX_8_0= ruleEDouble ) ) otherlv_9= ',' ( (lv_positionY_10_0= ruleEDouble ) ) otherlv_11= ',' ( (lv_positionZ_12_0= ruleEDouble ) ) otherlv_13= ')' )? )
            {
            // InternalArmurerieDsl.g:614:2: (otherlv_0= 'modele3D' ( (lv_cheminFichier_1_0= RULE_STRING ) ) otherlv_2= 'format' ( (lv_format_3_0= ruleFormatFichier3D ) ) (otherlv_4= 'echelle' ( (lv_echelle_5_0= ruleEDouble ) ) )? (otherlv_6= 'position' otherlv_7= '(' ( (lv_positionX_8_0= ruleEDouble ) ) otherlv_9= ',' ( (lv_positionY_10_0= ruleEDouble ) ) otherlv_11= ',' ( (lv_positionZ_12_0= ruleEDouble ) ) otherlv_13= ')' )? )
            // InternalArmurerieDsl.g:615:3: otherlv_0= 'modele3D' ( (lv_cheminFichier_1_0= RULE_STRING ) ) otherlv_2= 'format' ( (lv_format_3_0= ruleFormatFichier3D ) ) (otherlv_4= 'echelle' ( (lv_echelle_5_0= ruleEDouble ) ) )? (otherlv_6= 'position' otherlv_7= '(' ( (lv_positionX_8_0= ruleEDouble ) ) otherlv_9= ',' ( (lv_positionY_10_0= ruleEDouble ) ) otherlv_11= ',' ( (lv_positionZ_12_0= ruleEDouble ) ) otherlv_13= ')' )?
            {
            otherlv_0=(Token)match(input,24,FOLLOW_3); 

            			newLeafNode(otherlv_0, grammarAccess.getModele3DAccess().getModele3DKeyword_0());
            		
            // InternalArmurerieDsl.g:619:3: ( (lv_cheminFichier_1_0= RULE_STRING ) )
            // InternalArmurerieDsl.g:620:4: (lv_cheminFichier_1_0= RULE_STRING )
            {
            // InternalArmurerieDsl.g:620:4: (lv_cheminFichier_1_0= RULE_STRING )
            // InternalArmurerieDsl.g:621:5: lv_cheminFichier_1_0= RULE_STRING
            {
            lv_cheminFichier_1_0=(Token)match(input,RULE_STRING,FOLLOW_17); 

            					newLeafNode(lv_cheminFichier_1_0, grammarAccess.getModele3DAccess().getCheminFichierSTRINGTerminalRuleCall_1_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getModele3DRule());
            					}
            					setWithLastConsumed(
            						current,
            						"cheminFichier",
            						lv_cheminFichier_1_0,
            						"org.eclipse.xtext.common.Terminals.STRING");
            				

            }


            }

            otherlv_2=(Token)match(input,25,FOLLOW_18); 

            			newLeafNode(otherlv_2, grammarAccess.getModele3DAccess().getFormatKeyword_2());
            		
            // InternalArmurerieDsl.g:641:3: ( (lv_format_3_0= ruleFormatFichier3D ) )
            // InternalArmurerieDsl.g:642:4: (lv_format_3_0= ruleFormatFichier3D )
            {
            // InternalArmurerieDsl.g:642:4: (lv_format_3_0= ruleFormatFichier3D )
            // InternalArmurerieDsl.g:643:5: lv_format_3_0= ruleFormatFichier3D
            {

            					newCompositeNode(grammarAccess.getModele3DAccess().getFormatFormatFichier3DEnumRuleCall_3_0());
            				
            pushFollow(FOLLOW_19);
            lv_format_3_0=ruleFormatFichier3D();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getModele3DRule());
            					}
            					set(
            						current,
            						"format",
            						lv_format_3_0,
            						"org.enspd.armurerie.dsl.ArmurerieDsl.FormatFichier3D");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            // InternalArmurerieDsl.g:660:3: (otherlv_4= 'echelle' ( (lv_echelle_5_0= ruleEDouble ) ) )?
            int alt12=2;
            int LA12_0 = input.LA(1);

            if ( (LA12_0==26) ) {
                alt12=1;
            }
            switch (alt12) {
                case 1 :
                    // InternalArmurerieDsl.g:661:4: otherlv_4= 'echelle' ( (lv_echelle_5_0= ruleEDouble ) )
                    {
                    otherlv_4=(Token)match(input,26,FOLLOW_14); 

                    				newLeafNode(otherlv_4, grammarAccess.getModele3DAccess().getEchelleKeyword_4_0());
                    			
                    // InternalArmurerieDsl.g:665:4: ( (lv_echelle_5_0= ruleEDouble ) )
                    // InternalArmurerieDsl.g:666:5: (lv_echelle_5_0= ruleEDouble )
                    {
                    // InternalArmurerieDsl.g:666:5: (lv_echelle_5_0= ruleEDouble )
                    // InternalArmurerieDsl.g:667:6: lv_echelle_5_0= ruleEDouble
                    {

                    						newCompositeNode(grammarAccess.getModele3DAccess().getEchelleEDoubleParserRuleCall_4_1_0());
                    					
                    pushFollow(FOLLOW_20);
                    lv_echelle_5_0=ruleEDouble();

                    state._fsp--;


                    						if (current==null) {
                    							current = createModelElementForParent(grammarAccess.getModele3DRule());
                    						}
                    						set(
                    							current,
                    							"echelle",
                    							lv_echelle_5_0,
                    							"org.enspd.armurerie.dsl.ArmurerieDsl.EDouble");
                    						afterParserOrEnumRuleCall();
                    					

                    }


                    }


                    }
                    break;

            }

            // InternalArmurerieDsl.g:685:3: (otherlv_6= 'position' otherlv_7= '(' ( (lv_positionX_8_0= ruleEDouble ) ) otherlv_9= ',' ( (lv_positionY_10_0= ruleEDouble ) ) otherlv_11= ',' ( (lv_positionZ_12_0= ruleEDouble ) ) otherlv_13= ')' )?
            int alt13=2;
            int LA13_0 = input.LA(1);

            if ( (LA13_0==27) ) {
                alt13=1;
            }
            switch (alt13) {
                case 1 :
                    // InternalArmurerieDsl.g:686:4: otherlv_6= 'position' otherlv_7= '(' ( (lv_positionX_8_0= ruleEDouble ) ) otherlv_9= ',' ( (lv_positionY_10_0= ruleEDouble ) ) otherlv_11= ',' ( (lv_positionZ_12_0= ruleEDouble ) ) otherlv_13= ')'
                    {
                    otherlv_6=(Token)match(input,27,FOLLOW_21); 

                    				newLeafNode(otherlv_6, grammarAccess.getModele3DAccess().getPositionKeyword_5_0());
                    			
                    otherlv_7=(Token)match(input,28,FOLLOW_14); 

                    				newLeafNode(otherlv_7, grammarAccess.getModele3DAccess().getLeftParenthesisKeyword_5_1());
                    			
                    // InternalArmurerieDsl.g:694:4: ( (lv_positionX_8_0= ruleEDouble ) )
                    // InternalArmurerieDsl.g:695:5: (lv_positionX_8_0= ruleEDouble )
                    {
                    // InternalArmurerieDsl.g:695:5: (lv_positionX_8_0= ruleEDouble )
                    // InternalArmurerieDsl.g:696:6: lv_positionX_8_0= ruleEDouble
                    {

                    						newCompositeNode(grammarAccess.getModele3DAccess().getPositionXEDoubleParserRuleCall_5_2_0());
                    					
                    pushFollow(FOLLOW_22);
                    lv_positionX_8_0=ruleEDouble();

                    state._fsp--;


                    						if (current==null) {
                    							current = createModelElementForParent(grammarAccess.getModele3DRule());
                    						}
                    						set(
                    							current,
                    							"positionX",
                    							lv_positionX_8_0,
                    							"org.enspd.armurerie.dsl.ArmurerieDsl.EDouble");
                    						afterParserOrEnumRuleCall();
                    					

                    }


                    }

                    otherlv_9=(Token)match(input,29,FOLLOW_14); 

                    				newLeafNode(otherlv_9, grammarAccess.getModele3DAccess().getCommaKeyword_5_3());
                    			
                    // InternalArmurerieDsl.g:717:4: ( (lv_positionY_10_0= ruleEDouble ) )
                    // InternalArmurerieDsl.g:718:5: (lv_positionY_10_0= ruleEDouble )
                    {
                    // InternalArmurerieDsl.g:718:5: (lv_positionY_10_0= ruleEDouble )
                    // InternalArmurerieDsl.g:719:6: lv_positionY_10_0= ruleEDouble
                    {

                    						newCompositeNode(grammarAccess.getModele3DAccess().getPositionYEDoubleParserRuleCall_5_4_0());
                    					
                    pushFollow(FOLLOW_22);
                    lv_positionY_10_0=ruleEDouble();

                    state._fsp--;


                    						if (current==null) {
                    							current = createModelElementForParent(grammarAccess.getModele3DRule());
                    						}
                    						set(
                    							current,
                    							"positionY",
                    							lv_positionY_10_0,
                    							"org.enspd.armurerie.dsl.ArmurerieDsl.EDouble");
                    						afterParserOrEnumRuleCall();
                    					

                    }


                    }

                    otherlv_11=(Token)match(input,29,FOLLOW_14); 

                    				newLeafNode(otherlv_11, grammarAccess.getModele3DAccess().getCommaKeyword_5_5());
                    			
                    // InternalArmurerieDsl.g:740:4: ( (lv_positionZ_12_0= ruleEDouble ) )
                    // InternalArmurerieDsl.g:741:5: (lv_positionZ_12_0= ruleEDouble )
                    {
                    // InternalArmurerieDsl.g:741:5: (lv_positionZ_12_0= ruleEDouble )
                    // InternalArmurerieDsl.g:742:6: lv_positionZ_12_0= ruleEDouble
                    {

                    						newCompositeNode(grammarAccess.getModele3DAccess().getPositionZEDoubleParserRuleCall_5_6_0());
                    					
                    pushFollow(FOLLOW_23);
                    lv_positionZ_12_0=ruleEDouble();

                    state._fsp--;


                    						if (current==null) {
                    							current = createModelElementForParent(grammarAccess.getModele3DRule());
                    						}
                    						set(
                    							current,
                    							"positionZ",
                    							lv_positionZ_12_0,
                    							"org.enspd.armurerie.dsl.ArmurerieDsl.EDouble");
                    						afterParserOrEnumRuleCall();
                    					

                    }


                    }

                    otherlv_13=(Token)match(input,30,FOLLOW_2); 

                    				newLeafNode(otherlv_13, grammarAccess.getModele3DAccess().getRightParenthesisKeyword_5_7());
                    			

                    }
                    break;

            }


            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleModele3D"


    // $ANTLR start "entryRuleEInt"
    // InternalArmurerieDsl.g:768:1: entryRuleEInt returns [String current=null] : iv_ruleEInt= ruleEInt EOF ;
    public final String entryRuleEInt() throws RecognitionException {
        String current = null;

        AntlrDatatypeRuleToken iv_ruleEInt = null;


        try {
            // InternalArmurerieDsl.g:768:44: (iv_ruleEInt= ruleEInt EOF )
            // InternalArmurerieDsl.g:769:2: iv_ruleEInt= ruleEInt EOF
            {
             newCompositeNode(grammarAccess.getEIntRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleEInt=ruleEInt();

            state._fsp--;

             current =iv_ruleEInt.getText(); 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleEInt"


    // $ANTLR start "ruleEInt"
    // InternalArmurerieDsl.g:775:1: ruleEInt returns [AntlrDatatypeRuleToken current=new AntlrDatatypeRuleToken()] : ( (kw= '-' )? this_INT_1= RULE_INT ) ;
    public final AntlrDatatypeRuleToken ruleEInt() throws RecognitionException {
        AntlrDatatypeRuleToken current = new AntlrDatatypeRuleToken();

        Token kw=null;
        Token this_INT_1=null;


        	enterRule();

        try {
            // InternalArmurerieDsl.g:781:2: ( ( (kw= '-' )? this_INT_1= RULE_INT ) )
            // InternalArmurerieDsl.g:782:2: ( (kw= '-' )? this_INT_1= RULE_INT )
            {
            // InternalArmurerieDsl.g:782:2: ( (kw= '-' )? this_INT_1= RULE_INT )
            // InternalArmurerieDsl.g:783:3: (kw= '-' )? this_INT_1= RULE_INT
            {
            // InternalArmurerieDsl.g:783:3: (kw= '-' )?
            int alt14=2;
            int LA14_0 = input.LA(1);

            if ( (LA14_0==31) ) {
                alt14=1;
            }
            switch (alt14) {
                case 1 :
                    // InternalArmurerieDsl.g:784:4: kw= '-'
                    {
                    kw=(Token)match(input,31,FOLLOW_24); 

                    				current.merge(kw);
                    				newLeafNode(kw, grammarAccess.getEIntAccess().getHyphenMinusKeyword_0());
                    			

                    }
                    break;

            }

            this_INT_1=(Token)match(input,RULE_INT,FOLLOW_2); 

            			current.merge(this_INT_1);
            		

            			newLeafNode(this_INT_1, grammarAccess.getEIntAccess().getINTTerminalRuleCall_1());
            		

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleEInt"


    // $ANTLR start "entryRuleEDouble"
    // InternalArmurerieDsl.g:801:1: entryRuleEDouble returns [String current=null] : iv_ruleEDouble= ruleEDouble EOF ;
    public final String entryRuleEDouble() throws RecognitionException {
        String current = null;

        AntlrDatatypeRuleToken iv_ruleEDouble = null;


        try {
            // InternalArmurerieDsl.g:801:47: (iv_ruleEDouble= ruleEDouble EOF )
            // InternalArmurerieDsl.g:802:2: iv_ruleEDouble= ruleEDouble EOF
            {
             newCompositeNode(grammarAccess.getEDoubleRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleEDouble=ruleEDouble();

            state._fsp--;

             current =iv_ruleEDouble.getText(); 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleEDouble"


    // $ANTLR start "ruleEDouble"
    // InternalArmurerieDsl.g:808:1: ruleEDouble returns [AntlrDatatypeRuleToken current=new AntlrDatatypeRuleToken()] : ( (kw= '-' )? this_INT_1= RULE_INT (kw= '.' this_INT_3= RULE_INT )? ) ;
    public final AntlrDatatypeRuleToken ruleEDouble() throws RecognitionException {
        AntlrDatatypeRuleToken current = new AntlrDatatypeRuleToken();

        Token kw=null;
        Token this_INT_1=null;
        Token this_INT_3=null;


        	enterRule();

        try {
            // InternalArmurerieDsl.g:814:2: ( ( (kw= '-' )? this_INT_1= RULE_INT (kw= '.' this_INT_3= RULE_INT )? ) )
            // InternalArmurerieDsl.g:815:2: ( (kw= '-' )? this_INT_1= RULE_INT (kw= '.' this_INT_3= RULE_INT )? )
            {
            // InternalArmurerieDsl.g:815:2: ( (kw= '-' )? this_INT_1= RULE_INT (kw= '.' this_INT_3= RULE_INT )? )
            // InternalArmurerieDsl.g:816:3: (kw= '-' )? this_INT_1= RULE_INT (kw= '.' this_INT_3= RULE_INT )?
            {
            // InternalArmurerieDsl.g:816:3: (kw= '-' )?
            int alt15=2;
            int LA15_0 = input.LA(1);

            if ( (LA15_0==31) ) {
                alt15=1;
            }
            switch (alt15) {
                case 1 :
                    // InternalArmurerieDsl.g:817:4: kw= '-'
                    {
                    kw=(Token)match(input,31,FOLLOW_24); 

                    				current.merge(kw);
                    				newLeafNode(kw, grammarAccess.getEDoubleAccess().getHyphenMinusKeyword_0());
                    			

                    }
                    break;

            }

            this_INT_1=(Token)match(input,RULE_INT,FOLLOW_25); 

            			current.merge(this_INT_1);
            		

            			newLeafNode(this_INT_1, grammarAccess.getEDoubleAccess().getINTTerminalRuleCall_1());
            		
            // InternalArmurerieDsl.g:830:3: (kw= '.' this_INT_3= RULE_INT )?
            int alt16=2;
            int LA16_0 = input.LA(1);

            if ( (LA16_0==32) ) {
                alt16=1;
            }
            switch (alt16) {
                case 1 :
                    // InternalArmurerieDsl.g:831:4: kw= '.' this_INT_3= RULE_INT
                    {
                    kw=(Token)match(input,32,FOLLOW_24); 

                    				current.merge(kw);
                    				newLeafNode(kw, grammarAccess.getEDoubleAccess().getFullStopKeyword_2_0());
                    			
                    this_INT_3=(Token)match(input,RULE_INT,FOLLOW_2); 

                    				current.merge(this_INT_3);
                    			

                    				newLeafNode(this_INT_3, grammarAccess.getEDoubleAccess().getINTTerminalRuleCall_2_1());
                    			

                    }
                    break;

            }


            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleEDouble"


    // $ANTLR start "ruleFormatFichier3D"
    // InternalArmurerieDsl.g:848:1: ruleFormatFichier3D returns [Enumerator current=null] : ( (enumLiteral_0= 'GLTF' ) | (enumLiteral_1= 'GLB' ) | (enumLiteral_2= 'OBJ' ) ) ;
    public final Enumerator ruleFormatFichier3D() throws RecognitionException {
        Enumerator current = null;

        Token enumLiteral_0=null;
        Token enumLiteral_1=null;
        Token enumLiteral_2=null;


        	enterRule();

        try {
            // InternalArmurerieDsl.g:854:2: ( ( (enumLiteral_0= 'GLTF' ) | (enumLiteral_1= 'GLB' ) | (enumLiteral_2= 'OBJ' ) ) )
            // InternalArmurerieDsl.g:855:2: ( (enumLiteral_0= 'GLTF' ) | (enumLiteral_1= 'GLB' ) | (enumLiteral_2= 'OBJ' ) )
            {
            // InternalArmurerieDsl.g:855:2: ( (enumLiteral_0= 'GLTF' ) | (enumLiteral_1= 'GLB' ) | (enumLiteral_2= 'OBJ' ) )
            int alt17=3;
            switch ( input.LA(1) ) {
            case 33:
                {
                alt17=1;
                }
                break;
            case 34:
                {
                alt17=2;
                }
                break;
            case 35:
                {
                alt17=3;
                }
                break;
            default:
                NoViableAltException nvae =
                    new NoViableAltException("", 17, 0, input);

                throw nvae;
            }

            switch (alt17) {
                case 1 :
                    // InternalArmurerieDsl.g:856:3: (enumLiteral_0= 'GLTF' )
                    {
                    // InternalArmurerieDsl.g:856:3: (enumLiteral_0= 'GLTF' )
                    // InternalArmurerieDsl.g:857:4: enumLiteral_0= 'GLTF'
                    {
                    enumLiteral_0=(Token)match(input,33,FOLLOW_2); 

                    				current = grammarAccess.getFormatFichier3DAccess().getGLTFEnumLiteralDeclaration_0().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_0, grammarAccess.getFormatFichier3DAccess().getGLTFEnumLiteralDeclaration_0());
                    			

                    }


                    }
                    break;
                case 2 :
                    // InternalArmurerieDsl.g:864:3: (enumLiteral_1= 'GLB' )
                    {
                    // InternalArmurerieDsl.g:864:3: (enumLiteral_1= 'GLB' )
                    // InternalArmurerieDsl.g:865:4: enumLiteral_1= 'GLB'
                    {
                    enumLiteral_1=(Token)match(input,34,FOLLOW_2); 

                    				current = grammarAccess.getFormatFichier3DAccess().getGLBEnumLiteralDeclaration_1().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_1, grammarAccess.getFormatFichier3DAccess().getGLBEnumLiteralDeclaration_1());
                    			

                    }


                    }
                    break;
                case 3 :
                    // InternalArmurerieDsl.g:872:3: (enumLiteral_2= 'OBJ' )
                    {
                    // InternalArmurerieDsl.g:872:3: (enumLiteral_2= 'OBJ' )
                    // InternalArmurerieDsl.g:873:4: enumLiteral_2= 'OBJ'
                    {
                    enumLiteral_2=(Token)match(input,35,FOLLOW_2); 

                    				current = grammarAccess.getFormatFichier3DAccess().getOBJEnumLiteralDeclaration_2().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_2, grammarAccess.getFormatFichier3DAccess().getOBJEnumLiteralDeclaration_2());
                    			

                    }


                    }
                    break;

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleFormatFichier3D"

    // Delegated rules


 

    public static final BitSet FOLLOW_1 = new BitSet(new long[]{0x0000000000000000L});
    public static final BitSet FOLLOW_2 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_3 = new BitSet(new long[]{0x0000000000000010L});
    public static final BitSet FOLLOW_4 = new BitSet(new long[]{0x0000000000001000L});
    public static final BitSet FOLLOW_5 = new BitSet(new long[]{0x0000000000016000L});
    public static final BitSet FOLLOW_6 = new BitSet(new long[]{0x0000000000008002L});
    public static final BitSet FOLLOW_7 = new BitSet(new long[]{0x0000000000004000L});
    public static final BitSet FOLLOW_8 = new BitSet(new long[]{0x0000000000020000L});
    public static final BitSet FOLLOW_9 = new BitSet(new long[]{0x00000000010C8000L});
    public static final BitSet FOLLOW_10 = new BitSet(new long[]{0x0000000000100000L});
    public static final BitSet FOLLOW_11 = new BitSet(new long[]{0x0000000000102000L});
    public static final BitSet FOLLOW_12 = new BitSet(new long[]{0x00000000017CA000L});
    public static final BitSet FOLLOW_13 = new BitSet(new long[]{0x00000000015CA000L});
    public static final BitSet FOLLOW_14 = new BitSet(new long[]{0x0000000080000020L});
    public static final BitSet FOLLOW_15 = new BitSet(new long[]{0x0000000000800000L});
    public static final BitSet FOLLOW_16 = new BitSet(new long[]{0x00000000011CA000L});
    public static final BitSet FOLLOW_17 = new BitSet(new long[]{0x0000000002000000L});
    public static final BitSet FOLLOW_18 = new BitSet(new long[]{0x0000000E00000000L});
    public static final BitSet FOLLOW_19 = new BitSet(new long[]{0x000000000C000002L});
    public static final BitSet FOLLOW_20 = new BitSet(new long[]{0x0000000008000002L});
    public static final BitSet FOLLOW_21 = new BitSet(new long[]{0x0000000010000000L});
    public static final BitSet FOLLOW_22 = new BitSet(new long[]{0x0000000020000000L});
    public static final BitSet FOLLOW_23 = new BitSet(new long[]{0x0000000040000000L});
    public static final BitSet FOLLOW_24 = new BitSet(new long[]{0x0000000000000020L});
    public static final BitSet FOLLOW_25 = new BitSet(new long[]{0x0000000100000002L});

}