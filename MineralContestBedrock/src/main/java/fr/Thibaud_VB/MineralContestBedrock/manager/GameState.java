package fr.Thibaud_VB.MineralContestBedrock.manager;

public enum GameState {
    WAITING,   // Attente des joueurs au lobby
    STARTING,  // Le compte à rebours avant TP
    PLAYING,   // La game est en cours (60 min)
    ENDING     // Fin de partie et affichage des scores
}