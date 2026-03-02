package fr.Thibaud_VB.MineralContestBedrock.team;

import cn.nukkit.Player;
import cn.nukkit.utils.TextFormat;
import java.util.ArrayList;
import java.util.List;

public class GameTeam {

    private final String name;
    private final TextFormat color;
    private int points;
    private final List<Player> players;

    public GameTeam(String name, TextFormat color) {
        this.name = name;
        this.color = color;
        this.points = 0;
        this.players = new ArrayList<>();
    }

    public String getName() { return name; }
    public TextFormat getColor() { return color; }
    public String getDisplayName() { return color + name + TextFormat.RESET; }

    public int getPoints() { return points; }
    public void addPoints(int amount) { this.points += amount; }

    public List<Player> getPlayers() { return players; }
    public void addPlayer(Player player) { this.players.add(player); }
    public void removePlayer(Player player) { this.players.remove(player); }
    public boolean hasPlayer(Player player) { return this.players.contains(player); }
}