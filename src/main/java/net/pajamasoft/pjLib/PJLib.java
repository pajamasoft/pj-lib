package net.pajamasoft.pjLib;

import org.bukkit.*;
import org.bukkit.block.Biome;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.Damageable;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.inventory.meta.SkullMeta;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.UUID;

public final class PJLib {

    public static ItemStack newItem(Material mat, String name, String lore){
        return newItem(mat,name, Collections.singletonList(lore),1);
    }

    public static ItemStack newItem(Material mat, String name, List<String> lore, int amount){
        if(mat == null || mat == Material.AIR || mat == Material.CAVE_AIR || mat == Material.VOID_AIR)
            return new ItemStack(Material.AIR);
        ItemStack item = new ItemStack(mat,amount);
        ItemMeta meta = item.getItemMeta();
        boolean empty = true;
        for(String str:lore) {
            if (!str.isEmpty()){
                empty = false;
                break;
            }
        }

        meta.setDisplayName(name);
        if(!empty)
            meta.setLore(lore);
        else meta.setLore(null);
        item.setItemMeta(meta);

        return item;
    }

    public static Material getMaterialFromBiome(Biome b){
        String key = b.getKey().toString();
        switch(key){
            case "minecraft:beach":
                return Material.SUGAR_CANE;
            case "minecraft:snowy_beach":
            case "minecraft:snowy_plains":
            case "minecraft:snowy_slopes":
                return Material.SNOW;
            case "minecraft:mangrove_swamp":
                return Material.MANGROVE_PROPAGULE;
            case "minecraft:cherry_grove":
                return Material.CHERRY_SAPLING;
            case "minecraft:ocean":
            case "minecraft:cold_ocean":
            case "minecraft:deep_cold_ocean":
            case "minecraft:deep_ocean":
            case "minecraft:lukewarm_ocean":
                return Material.KELP;
            case "minecraft:warm_ocean":
                return Material.BRAIN_CORAL_FAN;
            case "minecraft:frozen_ocean":
            case "minecraft:deep_frozen_ocean":
            case "minecraft:frozen_river":
                return Material.ICE;
            case "minecraft:ice_spikes":
                return Material.PACKED_ICE;
            case "minecraft:mushroom_fields":
                return Material.RED_MUSHROOM;
            case "minecraft:jagged_peaks":
            case "minecraft:frozen_peaks":
                return Material.SNOW_BLOCK;
            case "minecraft:river":
                return Material.SEAGRASS;
            case "minecraft:swamp":
                return Material.LILY_PAD;
            case "minecraft:taiga":
            case "minecraft:old_grove_pine_taiga":
            case "minecraft:old_grove_spruce_taiga":
            case "minecraft:grove":
            case "minecraft:snowy_taiga":
                return Material.SPRUCE_SAPLING;
            case "minecraft:jungle":
            case "minecraft:sparse_jungle":
                return Material.JUNGLE_SAPLING;
            case "minecraft:bamboo_jungle":
                return Material.BAMBOO;
            case "minecraft:desert":
                return Material.CACTUS;
            case "minecraft:forest":
            case "minecraft:windswept_forest":
                return Material.OAK_SAPLING;
            case "minecraft:meadow":
                return Material.AZURE_BLUET;
            case "minecraft:plains":
                return Material.SHORT_GRASS;
            case "minecraft:sunflower_plains":
                return Material.SUNFLOWER;
            case "minecraft:savanna":
            case "minecraft:savanna_plateau":
            case "minecraft:windswept_savanna":
                return Material.ACACIA_SAPLING;
            case "minecraft:dark_forest":
                return Material.DARK_OAK_SAPLING;
            case "minecraft:birch_forest":
            case "minecraft:old_growth_birch_forest":
                return Material.BIRCH_SAPLING;
            case "minecraft:badlands":
            case "minecraft:eroded_badlands":
            case "minecraft:wooded_badlands":
                return Material.TERRACOTTA;
            default:
                return Material.STONE;
        }
    }

    public static ItemStack getSkull(UUID id, String name, List<String> lore, int amount){
        return getSkull(Bukkit.getOfflinePlayer(id),name,lore,amount);
    }

    public static ItemStack getSkull(OfflinePlayer p, String name, List<String> lore, int amount){
        ItemStack skull = new ItemStack(Material.PLAYER_HEAD,amount);
        SkullMeta meta = (SkullMeta)(skull.getItemMeta());
        meta.setOwningPlayer(p);
        meta.setDisplayName(name);
        meta.setLore(lore);

        final SkullMeta finalMeta = meta;
        skull.setItemMeta(meta);

        return skull;
    }

    public static Material getPaneColor(DyeColor color){
        return Material.valueOf(color.name()+"_STAINED_GLASS_PANE");
    }

    public static ItemStack getWindow(DyeColor color){
        return newItem(getPaneColor(color),getTextColor(color)+"§lWindow","§8Window color: "+getTextColor(color)+format(color.name()));
    }

    public static void sendError(Player p, String error){
        p.sendMessage("§c"+error);
        p.playSound(p.getLocation(), Sound.BLOCK_NOTE_BLOCK_BASS,1,1);
    }

    public static String getTextColor(DyeColor color){
        if(color == null)
            return "§a";
        switch(color){
            case LIME:
                return "§a";
            case BLUE:
                return "§9";
            case LIGHT_BLUE:
                return "§b";
            case PINK:
                return "§d";
            case BLACK:
                return "§8";
            case PURPLE:
                return "§5";
            case ORANGE:
                return "§6";
            case GREEN:
                return "§2";
            case RED:
                return "§c";
            case YELLOW:
                return "§e";
            case WHITE:
                return "§f";
            case CYAN:
                return "§3";
            default:
                return "§7";
        }
    }

    public static String getColorMagnitude(double fraction){
        if(fraction>=.85)
            return "§a";
        else if(fraction>=.5)
            return "§e";
        else if(fraction>=.20)
            return "§6";
        else if(fraction>=.05)
            return "§c";
        return "§4";
    }

    public static double getDistance(Location loc1, Location loc2){
        return Math.abs(loc1.toVector().subtract(loc2.toVector()).length());
    }

    public static ItemStack useDurability(ItemStack item,double frac){
        if(!(item instanceof Damageable))
            return item;
        Damageable meta = (Damageable) item.getItemMeta();
        int max = item.getType().getMaxDurability();
        int damage = (int)(meta.getDamage()-(frac*(double)max));
        meta.setDamage(damage);
        item.setItemMeta(meta);
        return item;
    }

    public static String format(String str){
        String newstr = "";
        str = str.toLowerCase();
        for(int i=0;i<str.length();i++){
            if(str.charAt(i) == '_') {
                newstr += ' ';
                if(i+1 < str.length()) {
                    i++;
                    newstr += (str.charAt(i) + "").toUpperCase();
                }
            }
            else if(i==0)
                newstr += String.valueOf(str.charAt(i)).toUpperCase();
            else newstr += str.charAt(i);
        }

        return newstr;
    }

    public static String colorFormat(String str){
        String newstr = "";
        for(int i=0;i<str.length();i++){
            if(str.charAt(i)=='&')
                newstr+='§';
            else newstr += str.charAt(i);
        }
        return newstr;
    }

    public static boolean percentChance(double chance){
        return chance>(Math.random()*101);
    }

    public static boolean percentChance(int chance){
        return chance > (Math.random()*101);
    }

    public static void particleRing(Particle p, Location loc, double r, int inc){
        double x = loc.getX();
        double y = loc.getY();
        double z = loc.getZ();
        for(int i=0;i<360;i+=inc){
            loc.getWorld().spawnParticle(p,new Location(loc.getWorld(),x+Math.cos(i)*r,y,z+Math.sin(i)*r+(0.15+.1*r)),0); // loc.add(Math.cos(i)*r,0,Math.sin(i)*r)
        }
    }

    public static void particleDisc(Particle p, Location loc, double r, int inc){
        for(double i=0;i<r;i+=1.0/inc)
            particleRing(p,loc,r-i,inc);
    }

    public static void particleCube(Particle p, Location corner,int inc){
        for(double x=0;x<=1;x+=(1F/inc))
            for(double y=0;y<=1;y+=(1F/inc))
                for(double z=0;z<=1;z+=(1F/inc))
                    corner.getWorld().spawnParticle(p,new Location(corner.getWorld(),corner.getX()+x,corner.getY()+y,corner.getZ()+z),0);
    }

    public static String getPowerFormat(int num, String units){
        String str = "";
        if(num>=1000000){
            str = ""+((double)num)/1000000.0;
            str = str.substring(0,str.indexOf('.')+3)+"M"+units; // ie 1.15M
        }
        else if(num>=1000){
            str = ""+((double)num)/1000.0;
            int x = str.indexOf('.')+3;
            if(str.indexOf('.')==-1)
                x = str.length();
            if(str.indexOf('.')+3>=str.length())
                x = str.length();
            str = str.substring(0,x)+"k"+units; // ie 123.54km
        }
        else str = ""+num+units;
        return str;
    }

    public static String getPercentage(int numerator, int denominator){
        return ""+(int)((100.0*numerator)/denominator);
    }

    public static String getCommaNumeral(Integer num){
        String str = num.toString(); // 1234 -> 1,234
        String copy = ""; // ""
        for(int i=0;i<str.length();i++) {
            copy = str.charAt(str.length()-i-1) + copy;
            if ((i-2) % 3 == 0 && i != str.length()-1)
                copy = ","+copy;
        }
        return copy;
    }

    public static void addToInventorySafe(Player p, ItemStack item){
        Inventory inv = p.getInventory();
        if(inv.firstEmpty() > -1){
            inv.addItem(item);
        }
        else {
            p.getWorld().dropItem(p.getLocation(), item);
            p.playSound(p.getLocation(), Sound.ENTITY_PLAYER_SPLASH_HIGH_SPEED, 0.5F, 1);
        }
    }

    public static List<String> fitToLines(String str){
        int max_length = 30;
        if(str.length() < max_length)
            return Collections.singletonList(str);
        List<String> fitted = new ArrayList<>();
        String temp = "";
        String[] split = str.split(" ");
        for(String s:split){
            temp += s + " ";
            if(temp.length()>max_length){
                fitted.add(temp);
                temp = "";
            }
        }
        if(!temp.isEmpty() && !temp.equals(" "))
            fitted.add(temp);

        return fitted;
    }

    public static void mergePotionEffect(Player p, PotionEffectType type, int duration, int level){
        int time = 0;
        int amp = level;
        if(p.hasPotionEffect(type)){
            PotionEffect potion = p.getPotionEffect(type);
            amp =  potion.getAmplifier();
            if(potion.isInfinite())
                p.addPotionEffect(new PotionEffect(type, PotionEffect.INFINITE_DURATION, amp,false,false));
            else time = potion.getDuration();
        }
        p.addPotionEffect(new PotionEffect(type, duration + time, Math.max(amp, level),false,false));
    }
}
