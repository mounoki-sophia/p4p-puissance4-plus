
import java.util.*;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author am679079
 */
public class Case {
    private ArrayList<Integer> pions;// liste des pions qui sont dans cette case, 1= joueur 1,2= joueur 2, 0= neutre
    
    public Case(){ 
        this.pions=new ArrayList<>(); //initialisation de l'attribut
    }
    public int getValCase(int i){ // renvoie un entier qui designe à qui appartien le pion , 1= joueur 1,2= joueur 2, 0= neutre et renvoie -1 si aucun pion n'est trouvé
        if ((!estVide()) && i >=0 && i < this.pions.size())
            return this.pions.get(i);
        else return -1;
    }
    public int getNbPions(){ //Méthode qui renvoie le nombre de pions sur une case
        return pions.size();
    } 
    public void videCase(){ // Méthode qui permet de vide une case
        this.pions.clear();
    }
    public boolean estVide(){// Méthode qi permt de verifier si une case est vide
        return (this.pions.isEmpty());
    }
    public int getSommetCase(){ // renvoie un entier qui designe le pion qui se trouve au somment de la pile
        if(!estVide())
            return this.pions.get(this.pions.size()-1);
        else
            return -1;
    }
    public void empilePion(int val){ // Méthode de rajouter un pion à la liste de pion sur une case
        this.pions.add(val);
    }
    public int defilePion(){ // qui retourne la 1ère valeur de la liste et la supprime, ou retourne -1 si la liste est vide.
        int val;
        if(!estVide()){
            val=this.pions.get(0);
            this.pions.remove(0);
            return val;
        }
        else
            return -1;
    }
    
}
