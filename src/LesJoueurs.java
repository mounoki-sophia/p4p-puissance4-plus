
import java.util.ArrayList;
import javax.swing.ImageIcon;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author am679079
 */
class LesJoueurs {
    private ArrayList<Joueur> lstj;//liste des joueurs
    
    public LesJoueurs(){//constructeur par défaut de la classe LesJoueurs
        this.lstj= new ArrayList<Joueur>();
    }
    public Joueur getJoueur(int i){// méthode qui renvoie le joueur d'indice i rentrer en paramètre
        return this.lstj.get(i);
    }
    public int getIndiceJoueur(Joueur j){//méthode qui renvoie l'indice  du joueur passer en paramètre
        return this.lstj.indexOf(j);
    }
    public int getNbJoueurs(){//méthode qui renvoie le nombre de joueurs qui sont dans la liste lstj
        return this.lstj.size();
    }
    public void ajouteJoueur(Joueur j){// méthode qui permet d'ajouter le joueur rentré en paramètre à la liste lstj
        this.lstj.add(j);
    }
    public Joueur rechJoueur(String p){// méthode qui renvoie un joueur dont le nom est rentré en paramètre et qui ne renvoie rien s'il ne trouve rien
        for(int i=0;i<getNbJoueurs();i++)
            if(this.lstj.get(i).getPseudo().equals(p))
                return this.lstj.get(i);
        return null;
    }
    public void supprimeJoueur(Joueur j){// méthode qui permet de supprimer un joueur de la liste lstj s'il a perdue la partie
        int ind= getIndiceJoueur(j);
        if(ind!=-1)
            this.lstj.remove(ind);
    }
    public LesJoueurs getJoueursNiveau(int niv){// méthode qui renvoie la liste des joueurs avec le niveau rentrer en paramètre
        LesJoueurs lj= new LesJoueurs();
        for(int i=0;i<this.lstj.size();i++)
            if(this.lstj.get(i).getNiveau()==niv)
                lj.ajouteJoueur(this.lstj.get(i));
        return lj;
    }
    
    public void creationJoueursTest(LesParties lp){ // creation de 6 joueurs et des parties
        // correction : le paramètre « lp » (TP8, annexe) manquait, d'où l'erreur sur lp.ajoutePartie(p)
        Joueur j ;
 Joueur jm= new Joueur("Mario"); // expert
 jm.setPhoto(new ImageIcon(getClass().getResource("/Img/mario.png")));
 Joueur jma= new Joueur("Marcus"); // débutant
 jma.setPhoto(new ImageIcon(getClass().getResource("/Img/marcus.jpg")));
 Joueur jp= new Joueur("Pikachu"); //intermédiaire
 jp.setPhoto(new ImageIcon(getClass().getResource("/Img/pikatchu.png"))); // correction : le fichier s'appelle pikatchu.png
 Joueur jh= new Joueur("Halo");//intermediaire
 jh.setPhoto(new ImageIcon(getClass().getResource("/Img/halo.jpg")));
 Joueur js= new Joueur("Sonic");
 js.setPhoto(new ImageIcon(getClass().getResource("/Img/sonic.png")));
 Partie p;
 jm.ajoutPartieJoue(jma, 1);jma.ajoutPartieJoue(jm, 0);
 p = new Partie(jm,jma,10,1);
 lp.ajoutePartie(p);
 jm.ajoutPartieJoue(jma, 1);jma.ajoutPartieJoue(jm, 0);
 p = new Partie(jm,jma,12,1);
 lp.ajoutePartie(p);
 jm.ajoutPartieJoue(jma, 1);jma.ajoutPartieJoue(jm, 0);
 jm.ajoutPartieJoue(jma, 1); jma.ajoutPartieJoue(jm, 0);

 jm.ajoutPartieJoue(jp, 1);jp.ajoutPartieJoue(jm, 0);
 p = new Partie(jm,jp,14,1);
 lp.ajoutePartie(p);

 jm.ajoutPartieJoue(jp, 1);jp.ajoutPartieJoue(jm, 0);
 p = new Partie(jm,jp,8,1);
 lp.ajoutePartie(p);

 jma.ajoutPartieJoue(jp, 1); jp.ajoutPartieJoue(jma, 0);
 p = new Partie(jma,jp,18,1);
 lp.ajoutePartie(p);

 jm.ajoutPartieJoue(jh, 1);jh.ajoutPartieJoue(jm, 0);
 p = new Partie(jm,jh,12,1);
 lp.ajoutePartie(p);

 jm.ajoutPartieJoue(js, 1);js.ajoutPartieJoue(jm, 0);
 p = new Partie(jm,js,8,1);
 lp.ajoutePartie(p);

 jma.ajoutPartieJoue(jp, 1);jp.ajoutPartieJoue(jma,0);
 p = new Partie(jma,jp,8,1);
 lp.ajoutePartie(p);
 jp.ajoutPartieJoue(jh, 1);jh.ajoutPartieJoue(jp,0);
 p = new Partie(jp,jh,8,1);
 lp.ajoutePartie(p);
 jp.ajoutPartieJoue(jh, 1);jh.ajoutPartieJoue(jp,0);
 p = new Partie(jp,jh,8,1);
 lp.ajoutePartie(p);
 jp.ajoutPartieJoue(jh, 1);jh.ajoutPartieJoue(jp,0);
 p = new Partie(jp,jh,8,1);
 lp.ajoutePartie(p);

 this.ajouteJoueur(jm);
 this.ajouteJoueur(js);
 this.ajouteJoueur(jma);
 this.ajouteJoueur(jp);
 this.ajouteJoueur(jh);
 // correction : ligne incomplète « this.ajouteJoueu » supprimée (Sonic est déjà ajouté plus haut)
    }
    
    @Override
    public String toString(){
        String s="";
        for(int i=0;i<this.lstj.size();i++){
            s+="\nJoueur:"+(i+1)+"\n";
            s+=this.lstj.get(i).toString();
        }
        return s;
    }
    
    
    
}
