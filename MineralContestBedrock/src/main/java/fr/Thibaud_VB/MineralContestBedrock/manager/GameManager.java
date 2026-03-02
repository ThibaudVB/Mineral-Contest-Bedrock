package fr.Thibaud_VB.MineralContestBedrock.manager;

import fr.Thibaud_VB.MineralContestBedrock.Main;

public class GameManager {

    private final Main plugin;
    private GameState state;

    // Le constructeur : ce qui se lance quand on crée le GameManager
    public GameManager(Main plugin) {
        this.plugin = plugin;
        this.state = GameState.WAITING; // Par défaut, on attend les joueurs au lobby
    }

    // Permet de changer l'état du jeu (ex: passer de WAITING à PLAYING)
    public void setState(GameState state) {
        this.state = state;
    }

    // Permet de récupérer l'état actuel
    public GameState getState() {
        return state;
    }

    // Permet de vérifier facilement l'état (ex: if(gameManager.isState(GameState.PLAYING)) )
    public boolean isState(GameState stateToCheck) {
        return this.state == stateToCheck;
    }
}