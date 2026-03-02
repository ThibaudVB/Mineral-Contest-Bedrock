package fr.Thibaud_VB.MineralContestBedrock.manager;

import cn.nukkit.Player;
import cn.nukkit.utils.TextFormat;
import fr.Thibaud_VB.MineralContestBedrock.team.GameTeam;

import java.util.HashMap;
import java.util.Map;

public class TeamManager {

    private final Map<String, GameTeam> teams = new HashMap<>();

    public TeamManager() {
        // On crée les 3 équipes
        teams.put("Rouge", new GameTeam("Rouge", TextFormat.RED));
        teams.put("Bleu", new GameTeam("Bleu", TextFormat.BLUE));
        teams.put("Vert", new GameTeam("Vert", TextFormat.GREEN));
    }

    public GameTeam getTeam(String name) {
        return teams.get(name);
    }

    public GameTeam getPlayerTeam(Player player) {
        for (GameTeam team : teams.values()) {
            if (team.hasPlayer(player)) return team;
        }
        return null;
    }

    public Map<String, GameTeam> getTeams() {
        return teams;
    }
}