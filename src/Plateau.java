/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author am679079
 */
public class Plateau {
    private Case tab[][]; //matrice de case
    public Plateau(){ 
        this.tab = new Case [4][4];//Creation d'une matrice de case 4*4
        initPlateau(); 
    }
    private void initPlateau(){ // Creation de 16 cases sur le plateau
        for (int i=0; i<4;i++)
            for (int j=0; j<4; j++)
                this.tab[i][j]= new Case();
    }
    public boolean caseValide(int x, int y){ // Méthode qui vérifie si une case est valide
        return x >=0 && x<=3 && y>=0 && y <=3;
    }
    
    public Case getCase(int x, int y){ // Méthode qui renvoie une case dont les coordonnés sont rentrées en paramètre si la case est valide et renvoie rien s'il ne trouve rien
        if (caseValide(x,y))
            return tab[x][y];
        else 
            return null;
    }
    public int getSommetCase (int x, int y){// Méthode qui renvoie renvoie un entier qui designe le pion qui se trouve au sommet de la case dont les coordonnés sont rentrées en paramètre si la case est valide et renvoie -1 s'il ne trouve rien
 
        if (caseValide(x,y))
            return getCase(x,y).getSommetCase();
        else 
            return -1;
    }
    public void deposePionCase(int val, int x, int y){ // Méthode qui ajoute un pion de la valeur « val » sur la case (x,y) si cette case est valide
        if(caseValide(x,y))
            this.tab[x][y].empilePion(val);
    }
    public void initPlateauJeu(){ // Méthode qui initialise le plateau de jeu en plateau des pions neutre aux 4 coins du plateau
        
        this.tab[0][0].empilePion(0); // Coin supérieur gauche
        this.tab[0][3].empilePion(0); // Coin supérieur droit
        this.tab[3][0].empilePion(0); // Coin inférieur gauche
        this.tab[3][3].empilePion(0); // Coin inférieur droit
    }
    public void afficheValPlateau(){ // Méthode qui affiche les valeurs de chaque case du plateau
     
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                int sommet = getSommetCase(i, j);
                if (sommet == -1) {
                    System.out.print("Vide "); // Affiche "Vide" pour les cases vides
                } else {
                    System.out.print(sommet + " "); // Affiche la valeur du sommet (ici 0 pour les pions neutres)
                }
            }
        }
    }
}
