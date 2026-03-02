package fr.Thibaud_VB.MineralContestBedrock.listeners;

import cn.nukkit.Player;
import cn.nukkit.event.EventHandler;
import cn.nukkit.event.Listener;
import cn.nukkit.event.player.PlayerFoodLevelChangeEvent;
import cn.nukkit.event.player.PlayerFormRespondedEvent;
import cn.nukkit.event.player.PlayerInteractEvent;
import cn.nukkit.event.player.PlayerJoinEvent;
import cn.nukkit.form.element.ElementButton;
import cn.nukkit.form.response.FormResponseSimple;
import cn.nukkit.form.window.FormWindowSimple;
import cn.nukkit.item.Item;
import cn.nukkit.scheduler.Task;
import fr.Thibaud_VB.MineralContestBedrock.Main;
import fr.Thibaud_VB.MineralContestBedrock.manager.GameState;
import fr.Thibaud_VB.MineralContestBedrock.team.GameTeam;

public class PlayerListener implements Listener {

    private final Main plugin;
    private final int TEAM_MENU_ID = 1001;

    public PlayerListener(Main plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void onHunger(PlayerFoodLevelChangeEvent event) {
        event.setCancelled(true);
    }

    @EventHandler
    public void onJoin(PlayerJoinEvent event) {
        Player player = event.getPlayer();
        if (plugin.getGameManager().isState(GameState.WAITING)) {
            player.getInventory().clearAll();
            player.setHealth(player.getMaxHealth());
            player.getFoodData().setLevel(20);

            Item teamItem = Item.get(Item.COMPASS);
            teamItem.setCustomName("§l§bChoisir son équipe §r§7(Clic-droit)");
            player.getInventory().setItemInHand(teamItem);

            event.setJoinMessage("§7[§a+§7] §e" + player.getName() + " §a a rejoint la partie !");
        }
    }

    @EventHandler
    public void onInteract(PlayerInteractEvent event) {
        Player player = event.getPlayer();
        Item item = event.getItem();

        if (plugin.getGameManager().isState(GameState.WAITING)) {
            if (item.getId() == Item.COMPASS && item.getCustomName() != null && item.getCustomName().contains("Choisir son équipe")) {

                // Délai de 2 ticks pour éviter le bug visuel du carré noir sur Bedrock
                plugin.getServer().getScheduler().scheduleDelayedTask(plugin, () -> openTeamMenu(player), 2);
                event.setCancelled(true);
            }
        }
    }

    private void openTeamMenu(Player player) {
        FormWindowSimple form = new FormWindowSimple("§lChoix de l'équipe", "Choisis ton équipe :");
        form.addButton(new ElementButton("§cÉquipe Rouge"));
        form.addButton(new ElementButton("§9Équipe Bleue"));
        form.addButton(new ElementButton("§aÉquipe Verte"));
        player.showFormWindow(form, TEAM_MENU_ID);
    }

    @EventHandler
    public void onFormResponse(PlayerFormRespondedEvent event) {
        Player player = event.getPlayer();

        if (event.getFormID() == TEAM_MENU_ID && event.getWindow() instanceof FormWindowSimple) {
            FormResponseSimple response = (FormResponseSimple) event.getResponse();
            if (response == null) return;

            int buttonId = response.getClickedButtonId();
            GameTeam selectedTeam = null;

            if (buttonId == 0) selectedTeam = plugin.getTeamManager().getTeam("Rouge");
            else if (buttonId == 1) selectedTeam = plugin.getTeamManager().getTeam("Bleu");
            else if (buttonId == 2) selectedTeam = plugin.getTeamManager().getTeam("Vert");

            if (selectedTeam != null) {
                if (selectedTeam.getPlayers().size() >= 2) {
                    player.sendMessage("§cDésolé, cette équipe est pleine !");
                    return;
                }

                GameTeam oldTeam = plugin.getTeamManager().getPlayerTeam(player);
                if (oldTeam != null) oldTeam.removePlayer(player);

                selectedTeam.addPlayer(player);
                player.sendMessage("§aTu as rejoint l'équipe " + selectedTeam.getDisplayName());
                player.setNameTag(selectedTeam.getColor() + player.getName());

                checkAutoStart();
            }
        }
    }

    private void checkAutoStart() {
        int total = 0;
        for (GameTeam team : plugin.getTeamManager().getTeams().values()) {
            total += team.getPlayers().size();
        }

        // Gardé à 1 pour tes tests solos
        if (total >= 1 && plugin.getGameManager().isState(GameState.WAITING)) {
            startCountdown();
        }
    }

    private void startCountdown() {
        plugin.getGameManager().setState(GameState.STARTING);

        plugin.getServer().getScheduler().scheduleRepeatingTask(plugin, new Task() {
            int timer = 10;
            @Override
            public void onRun(int currentTick) {
                if (timer > 0) {
                    for (Player p : plugin.getServer().getOnlinePlayers().values()) {
                        p.sendTitle("§eLancement dans...", "§6" + timer);
                    }
                    timer--;
                } else {
                    launchGame();
                    this.getHandler().cancel();
                }
            }
        }, 20);
    }

    private void launchGame() {
        plugin.getGameManager().setState(GameState.PLAYING);
        for (Player p : plugin.getServer().getOnlinePlayers().values()) {
            p.getInventory().clearAll();
            p.sendTitle("§aC'EST PARTI !", "§7Bonne chance !");

            // On donne le kit de base ici
            giveStartKit(p);
        }
        plugin.getServer().broadcastMessage("§l§b[MineralContest] §eLa partie commence !");
    }

    private void giveStartKit(Player player) {
        player.getInventory().addItem(Item.get(Item.IRON_SWORD));
        player.getInventory().addItem(Item.get(Item.IRON_PICKAXE));
        player.getInventory().setHelmet(Item.get(Item.IRON_HELMET));
        player.getInventory().setChestplate(Item.get(Item.IRON_CHESTPLATE));
        player.getInventory().setLeggings(Item.get(Item.IRON_LEGGINGS));
        player.getInventory().setBoots(Item.get(Item.IRON_BOOTS));
    }
}