package fr.Thibaud_VB.MineralContestBedrock;

import cn.nukkit.plugin.PluginBase;
import fr.Thibaud_VB.MineralContestBedrock.listeners.PlayerListener;
import fr.Thibaud_VB.MineralContestBedrock.manager.GameManager;
import fr.Thibaud_VB.MineralContestBedrock.manager.TeamManager;

public class Main extends PluginBase {

    private GameManager gameManager;
    private TeamManager teamManager;

    @Override
    public void onEnable() {
        this.gameManager = new GameManager(this);
        this.teamManager = new TeamManager(); // On allume le gestionnaire d'équipes

        // On enregistre notre écouteur d'événements
        this.getServer().getPluginManager().registerEvents(new PlayerListener(this), this);

        this.getLogger().info("§a[MineralContest] Le plugin est activé !");
    }

    @Override
    public void onDisable() {
        this.getLogger().info("§c[MineralContest] Le plugin est désactivé.");
    }

    public GameManager getGameManager() {
        return gameManager;
    }

    public TeamManager getTeamManager() {
        return teamManager;
    }
}