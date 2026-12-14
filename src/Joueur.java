/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author am679079
 */

    
import java.util.ArrayList;
import javax.swing.ImageIcon;


public class Joueur {
    private String pseudo;
    private ImageIcon photo; 
    private int niveau; 
    private ArrayList<Joueur> adversaires; 
    private ArrayList<Integer> resultats; 
     

   public Joueur() {//l'appel de ce constructeur crée un joueur avec pour nom "pseudo" et avec une image par defaut
        this.pseudo = "pseudo";
        this.niveau=1;
        this.adversaires= new ArrayList<>();
        this.resultats= new ArrayList<>();
        this.photo = new ImageIcon(getClass().getResource("/Img/joueurDefaut.png"));
    }
   
    public Joueur(String pseudo) {//l'appel de ce constructeur crée un joueur avec pour nom la chaine de caractere rentrer en paramètre et avec une image par defaut
        this.pseudo = pseudo;
        this.niveau=1;
        this.adversaires= new ArrayList<>();
        this.resultats= new ArrayList<>();
        this.photo = new ImageIcon(getClass().getResource("/Img/joueurDefaut.png"));
    }

    public String getPseudo() {// accesseur en get du pseudo
        return pseudo;
    }

    public void setPseudo(String pseudo) {// accesseur en set du pseudo
        this.pseudo = pseudo;
    }

    public ImageIcon getPhoto() { // accesseur en get de la photo du joueur
        return this.photo;
    }

    public void setPhoto(ImageIcon photo) {// accesseur en set de la photo du joueur
        this.photo = photo;
    }

    public int getNiveau() {// accesseur en get du niveau du joueur
        return this.niveau;
    }

    public void setNiveau(int niveau) {// accesseur en set du niveau du joueur
        this.niveau = niveau;
    }
    
    public int getNba()  // Methode qui renvoie le nombre d'adversaire
    {
        return this.adversaires.size();
    }
    public Joueur getAdversaire(int i) // Methode qui renvoie le joueur d'indice i rentrer en paramètre
    {   if (i>=0 && i< this.adversaires.size())
          return this.adversaires.get(i);
        else return null;
    }
    
    public ArrayList<Integer> getResultatsAdv(String adv) 
    {
        ArrayList<Integer> lst = new ArrayList <>();
        for (int i= 0; i<this.adversaires.size(); i++)
            if (this.adversaires.get(i).pseudo.equals(adv))
                lst.add(this.resultats.get(i));
        return lst;
    }
    
    public LesJoueurs getAdversaires()  
    {
       LesJoueurs lj = new LesJoueurs();
        for (int i=0; i<this.adversaires.size(); i++)
        { Joueur jo = this.adversaires.get(i);
            boolean trouve = false;
            for (int j=0; j< lj.getNbJoueurs() ;j++)
                if (lj.getJoueur(i).pseudo.equals(jo.pseudo))
                    trouve = true;
            if (!trouve) lj.ajouteJoueur(jo);     
        }
        return lj;
    }
    
       public int getNbpartiesGagnees()// Methode qui renvoie le nombre de parties gagnées par le joueur
    {   int compt=0;
        for(int i=0; i<this.resultats.size(); i++)
          if (this.resultats.get(i)== 1)
             compt++; 
        return compt;
    }
    
	 public int getNbpartiesPerdues(){   // Methode qui renvoie le nombre de parties perdues par le joueur
             int compt=0;
            for(int i=0; i<this.resultats.size(); i++)
              if (this.resultats.get(i)== -1)
                 compt++; 
            return compt;
        }
       public int getNbpartiesNul(){ // Methode qui renvoie le nombre de parties nuls par le joueur
           int compt=0;
            for(int i=0; i<this.resultats.size(); i++){
              if (this.resultats.get(i)== 0)
                 compt++; 
            }
            return compt;
       }
       public void ajoutPartieJoue(Joueur j, int res){
        this.adversaires.add(j);
        this.resultats.add(res);
        if(this.niveau!=10)
            this.niveau+=1;
    }
           
	
    @Override
    public String toString() {
	// A COMPLETER
        String s="";
        s+="Pseudo: "+this.pseudo+"\n";
        s+="Niveau: "+this.niveau+"\n";
        s+="Parties\n";
        for(int i=0;i<getNba();i++){
            Joueur j=this.adversaires.get(i);
            int res=this.resultats.get(i);
            s+=j.pseudo+" ";
            switch(res){
                case 1: s+=" gagné";break;
                case -1: s+=" perdu";break;
                case 0: s+=" null";
            }
        }
        s+="\n";
        return s;
        
    }
    
    

}
