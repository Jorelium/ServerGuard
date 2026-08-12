package com.serverguard;

import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabCompleter;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.plugin.Plugin;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

public final class ServerGuardCommand implements CommandExecutor, TabCompleter {

    private record Rule(String configPath, boolean numeric) {}

    private static final Map<String, Rule> RULES = buildRules();

    private final Plugin plugin;

    public ServerGuardCommand(Plugin plugin) {
        this.plugin = plugin;
    }

    private static Map<String, Rule> buildRules() {
        Map<String, Rule> rules = new LinkedHashMap<>();
        rules.put("crystal", new Rule("crystal-pvp.disabled", false));
        rules.put("mace", new Rule("mace.no-enchant", false));
        rules.put("trading", new Rule("villager-trading.disabled", false));
        rules.put("pearl", new Rule("ender-pearl.cooldown-seconds", true));
        rules.put("phantom", new Rule("features.phantom-spawn.disabled", false));
        rules.put("weather", new Rule("features.weather-change.disabled", false));
        rules.put("sleep", new Rule("features.sleeping.disabled", false));
        rules.put("hunger", new Rule("features.hunger.disabled", false));
        rules.put("elytra", new Rule("features.elytra-flight.disabled", false));
        rules.put("fire", new Rule("features.fire-spread.disabled", false));
        rules.put("enderman", new Rule("features.enderman-griefing.disabled", false));
        rules.put("creeper", new Rule("features.creeper-block-damage.disabled", false));
        rules.put("tnt", new Rule("features.tnt-block-damage.disabled", false));
        rules.put("portal", new Rule("features.portal-creation.disabled", false));
        rules.put("end", new Rule("end-dimension.disabled", false));
        rules.put("nether", new Rule("nether-dimension.disabled", false));
        return rules;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (args.length == 0) {
            sender.sendMessage("\u00A7cUsage: /serverguard reload|list|set <rule> <on|off|seconds>");
            return true;
        }
        switch (args[0].toLowerCase(Locale.ROOT)) {
            case "reload" -> {
                if (!hasPermission(sender, "serverguard.reload")) {
                    return true;
                }
                plugin.reloadConfig();
                sender.sendMessage("\u00A7aServerGuard configuration reloaded.");
                plugin.getLogger().info("Configuration reloaded by " + sender.getName());
            }
            case "list" -> {
                if (!hasPermission(sender, "serverguard.allowrulechanging")) {
                    return true;
                }
                sender.sendMessage("\u00A7eServerGuard rules:");
                for (Map.Entry<String, Rule> entry : RULES.entrySet()) {
                    Object value = plugin.getConfig().get(entry.getValue().configPath());
                    String shown = value == null
                            ? (entry.getValue().numeric() ? "0" : "false")
                            : String.valueOf(value);
                    sender.sendMessage("\u00A77 - " + entry.getKey() + "\u00A7f: " + shown);
                }
            }
            case "set" -> {
                if (!hasPermission(sender, "serverguard.allowrulechanging")) {
                    return true;
                }
                if (args.length < 3) {
                    sender.sendMessage("\u00A7cUsage: /serverguard set <rule> <on|off|seconds>");
                    return true;
                }
                setRule(sender, args[1].toLowerCase(Locale.ROOT), args[2].toLowerCase(Locale.ROOT));
            }
            default -> sender.sendMessage("\u00A7cUnknown subcommand. Usage: /serverguard reload|list|set <rule> <on|off|seconds>");
        }
        return true;
    }

    private boolean hasPermission(CommandSender sender, String permission) {
        if (sender.hasPermission("serverguard.admin") || sender.hasPermission(permission)) {
            return true;
        }
        sender.sendMessage("\u00A7cYou don't have permission to do that.");
        return false;
    }

    private void setRule(CommandSender sender, String ruleName, String value) {
        Rule rule = RULES.get(ruleName);
        if (rule == null) {
            sender.sendMessage("\u00A7cUnknown rule. Use /serverguard list to see all rules.");
            return;
        }
        FileConfiguration config = plugin.getConfig();
        if (rule.numeric()) {
            int seconds;
            try {
                seconds = Integer.parseInt(value);
            } catch (NumberFormatException e) {
                seconds = -1;
            }
            if (seconds < 0 || seconds > 3600) {
                sender.sendMessage("\u00A7cValue must be a number of seconds between 0 and 3600.");
                return;
            }
            config.set(rule.configPath(), seconds);
        } else {
            Boolean on = parseBoolean(value);
            if (on == null) {
                sender.sendMessage("\u00A7cValue must be on or off.");
                return;
            }
            config.set(rule.configPath(), on);
        }
        plugin.saveConfig();
        sender.sendMessage("\u00A7aSet " + ruleName + " to \u00A7e" + value
                + "\u00A7a. Active now and saved for future restarts.");
    }

    private static Boolean parseBoolean(String value) {
        return switch (value) {
            case "on", "true", "yes", "1" -> Boolean.TRUE;
            case "off", "false", "no", "0" -> Boolean.FALSE;
            default -> null;
        };
    }

    @Override
    public List<String> onTabComplete(CommandSender sender, Command command, String alias, String[] args) {
        List<String> completions = new ArrayList<>();
        if (args.length == 1) {
            completions.add("reload");
            completions.add("list");
            completions.add("set");
        } else if (args.length == 2 && args[0].equalsIgnoreCase("set")) {
            completions.addAll(RULES.keySet());
        } else if (args.length == 3 && args[0].equalsIgnoreCase("set")) {
            Rule rule = RULES.get(args[1].toLowerCase(Locale.ROOT));
            if (rule != null) {
                if (rule.numeric()) {
                    completions.add("0");
                    completions.add("20");
                } else {
                    completions.add("on");
                    completions.add("off");
                }
            }
        }
        String prefix = args[args.length - 1].toLowerCase(Locale.ROOT);
        completions.removeIf(c -> !c.toLowerCase(Locale.ROOT).startsWith(prefix));
        return completions;
    }
}
