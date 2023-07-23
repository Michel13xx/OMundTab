package de.michel.tab.Tab;

import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.plugin.java.JavaPlugin;
import org.bukkit.scoreboard.Scoreboard;

public final class Main extends JavaPlugin implements Listener {

    static Scoreboard sb;
    public static String prefix = "§4[§3System§4]§7";

    @EventHandler
    public void onJoin(PlayerJoinEvent event) {

        setScoreboard();

        event.setJoinMessage(null);

        @Override
        public void onEnable () {
            // Plugin startup logic
            Bukkit.getPluginManager().registerEvents(this, this);


            sb = Bukkit.getScoreboardManager().getNewScoreboard();

            sb.registerNewTeam("000Admin");
            sb.registerNewTeam("001Tech");
            sb.registerNewTeam("002Mod");
            sb.registerNewTeam("003ATech");
            sb.registerNewTeam("004MA");
            sb.registerNewTeam("005Pro");
            sb.registerNewTeam("006YT");
            sb.registerNewTeam("007MEM");
            sb.registerNewTeam("008Besucher");

            sb.getTeam("000Admin").setPrefix("§4Admin §7| §4 ");
            sb.getTeam("000Admin").setColor(ChatColor.DARK_RED);
            sb.getTeam("001Tech").setPrefix("§1Tech §7| §1 ");
            sb.getTeam("001Tech").setColor(ChatColor.DARK_BLUE);
            sb.getTeam("002Mod").setPrefix("§6Mod §7| §6 ");
            sb.getTeam("002Mod").setColor(ChatColor.GOLD);
            sb.getTeam("003ATech").setPrefix("§3A§1Tech §7| §1 ");
            sb.getTeam("003ATech").setColor(ChatColor.DARK_BLUE);
            sb.getTeam("004MA").setPrefix("§3Achi §7| §3 ");
            sb.getTeam("004MA").setColor(ChatColor.BLUE);
            sb.getTeam("005Pro").setPrefix("§aPro §7| §a ");
            sb.getTeam("005Pro").setColor(ChatColor.GREEN);
            sb.getTeam("006YT").setPrefix("§5YT §7| §5 ");
            sb.getTeam("006YT").setColor(ChatColor.DARK_PURPLE);
            sb.getTeam("007MEM").setPrefix("§2MEM §7| §m ");
            sb.getTeam("007MEM").setColor(ChatColor.DARK_GREEN);
            sb.getTeam("008Besucher").setPrefix("§7 ");
            sb.getTeam("008Besucher").setColor(ChatColor.DARK_GRAY);


        }


        private static void setTeams (Player p){
            String team = "";

            if (p.hasPermission("MichelServerSystem.Admin") || p.isOp()) {
                team = "000Admin";
            } else if (p.hasPermission("MichelServerSystem.Tech")) {
                team = "001Tech";
            } else if (p.hasPermission("MichelServerSystem.mod")) {
                team = "002Mod";
            } else if (p.hasPermission("MichelServerSystem.Tech-azubi")) {
                team = "003ATech";
            } else if (p.hasPermission("MichelServerSystem.Marchitekt")) {
                team = "004MA";
            } else if (p.hasPermission("MichelServerSystem.Pro")) {
                team = "005Pro";
            } else if (p.hasPermission("MichelServerSystem.YT")) {
                team = "006YT";
            } else if (p.hasPermission("MichelServerSystem.Member")) {
                team = "007MEM";
            } else {
                team = "008Besucher";

                for (Player all : Bukkit.getOnlinePlayers()) {
                    setTeams(all);
                }


                sb.getTeam(team).addPlayer(p);
                Player player = null;
                player.setScoreboard(sb);
            }
        }
    }

    private void setScoreboard() {
    }
}