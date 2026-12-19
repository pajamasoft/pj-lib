package net.pajamasoft.pjLib;

import org.bukkit.*;
import org.bukkit.block.Biome;
import org.bukkit.block.Block;
import org.bukkit.block.BlockFace;
import org.bukkit.block.banner.Pattern;
import org.bukkit.block.banner.PatternType;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.BannerMeta;
import org.bukkit.inventory.meta.Damageable;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.inventory.meta.SkullMeta;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;

import java.util.*;

public final class PJLib {

    public static final List<BlockFace> faces = Arrays.asList(BlockFace.UP,BlockFace.DOWN,BlockFace.NORTH,BlockFace.EAST,BlockFace.SOUTH,BlockFace.WEST);

    public static ItemStack newItem(Material mat, String name){
        return newItem(mat,name,"");
    }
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

    public static List<Integer> getCenteredIndexes(int amount){
        List<Integer> indexed = new ArrayList<>();
        int rows = (amount - 1) / 9;

        for(int x = 0;x<=rows;x++) {
            int adjusted = Math.min(amount, 9);
            int even = 0;
            int center = 22 + 9*x;
            if(adjusted % 2 == 0)
                even = 1;
            for (int i = center - adjusted / 2; i < center + adjusted / 2 - even + 1; i++)
                indexed.add(i);
            amount -= 9;
        }

        return indexed;
    }

    public static List<Block> getAllRelative(Block b){
        List<Block> relative = new ArrayList<>();
        for(BlockFace face:faces)
            relative.add(b.getRelative(face));
        return relative;
    }

    public static double getRandomDistribution(double base, double variance, int rarity){
        double range = variance * base * 0.6;
        double shift = variance * base * 0.4 * (rarity/4.0);
        return range*(2*Math.random()-1) + base + shift;
    }

    public static int countItem(Inventory inv, Material type){
        int count = 0;
        for(ItemStack item:inv)
            if(item!=null)
                if(item.getType().equals(type)) {
                    count += item.getAmount();
                }
        return count;
    }

    public static int countItem(Inventory inv, Material type, int amount){
        double count = countItem(inv,type);
        return (int)(count/amount)*amount;
    }

    public static DyeColor randomDye(){
        List<DyeColor> dyes = Arrays.asList(DyeColor.MAGENTA,DyeColor.BLACK,DyeColor.BROWN,DyeColor.BLUE,DyeColor.CYAN,DyeColor.GRAY,
                DyeColor.GREEN,DyeColor.LIGHT_BLUE,DyeColor.LIGHT_GRAY,DyeColor.LIME,DyeColor.ORANGE,DyeColor.PINK,DyeColor.PURPLE,
                DyeColor.RED,DyeColor.WHITE,DyeColor.YELLOW);
        return dyes.get((int)(Math.random()*dyes.size()));
    }

    public static PatternType randomPattern(){
        List<PatternType> patterns = Arrays.asList(PatternType.BORDER,PatternType.BRICKS,PatternType.CIRCLE,PatternType.CREEPER,
                PatternType.CROSS,PatternType.CURLY_BORDER,PatternType.DIAGONAL_LEFT,PatternType.DIAGONAL_UP_LEFT,PatternType.DIAGONAL_RIGHT,
                PatternType.DIAGONAL_UP_RIGHT,PatternType.FLOWER,PatternType.GLOBE,PatternType.GRADIENT,PatternType.GRADIENT_UP,
                PatternType.HALF_HORIZONTAL,PatternType.HALF_VERTICAL,PatternType.HALF_HORIZONTAL_BOTTOM,PatternType.HALF_VERTICAL_RIGHT,
                PatternType.MOJANG,PatternType.PIGLIN,PatternType.RHOMBUS,PatternType.SKULL,PatternType.SQUARE_BOTTOM_LEFT,
                PatternType.SQUARE_TOP_LEFT, PatternType.SQUARE_BOTTOM_RIGHT,PatternType.SQUARE_TOP_RIGHT,PatternType.TRIANGLE_BOTTOM,
                PatternType.TRIANGLE_TOP,PatternType.TRIANGLES_BOTTOM,PatternType.TRIANGLES_TOP,PatternType.STRIPE_BOTTOM,PatternType.STRIPE_CENTER,
                PatternType.STRIPE_TOP,PatternType.STRIPE_BOTTOM,PatternType.STRIPE_RIGHT,PatternType.STRIPE_MIDDLE,PatternType.STRIPE_LEFT,
                PatternType.STRIPE_DOWNLEFT,PatternType.STRIPE_DOWNRIGHT);
        return patterns.get((int)(Math.random()* patterns.size()));
    }

    public static Material randomBannerBase(){
        List<Material> bases = Arrays.asList(Material.WHITE_BANNER,Material.BLACK_BANNER,Material.BLUE_BANNER,Material.GREEN_BANNER,Material.MAGENTA_BANNER,
                Material.PINK_BANNER,Material.YELLOW_BANNER,Material.CYAN_BANNER,Material.PURPLE_BANNER,Material.LIGHT_BLUE_BANNER,Material.GRAY_BANNER,
                Material.LIGHT_GRAY_BANNER,Material.RED_BANNER,Material.LIME_BANNER,Material.ORANGE_BANNER,Material.BROWN_BANNER);
        return bases.get((int)(Math.random()*bases.size()));
    }

    public static ItemStack genRandomBanner(){
        ItemStack banner = new ItemStack(randomBannerBase());
        BannerMeta meta = (BannerMeta)banner.getItemMeta();
        List<Pattern> patterns = meta.getPatterns();
        int r = (int)(Math.random()*4)+2;
        for(int i=0;i<r;i++) {
            patterns.add(new Pattern(randomDye(), randomPattern()));
        }
        meta.setPatterns(patterns);
        banner.setItemMeta(meta);
        return banner;
    }

    public static boolean hasRoomFor(Inventory inv, ItemStack item){
        int amount = item.getAmount();
        if(inv.firstEmpty() < 0){
            for(ItemStack i:inv){
                if(i != null)
                    if (i.isSimilar(item))
                        if (i.getAmount() + amount <= 64)
                            amount -= 64 - i.getAmount();
                if(amount <= 0)
                    return true;
            }
            return false;
        }
        return true;
    }

    public static boolean hasSpace(Location loc, int r){
        final Location clone = loc.clone();
        for(int x=-r;x<=r;x++){
            for(int z=-r;z<=r;z++){
                for(int y=1;y<=2;y++) {
                    if(clone.getBlock().getRelative(x, y, z).getType().isCollidable() || loc.getBlock().getType() == Material.LAVA) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    public static boolean isOutside(Location loc, int radius){
        World world = loc.getWorld();
        for(int x=-radius;x<=radius;x++){
            for(int z=-radius;z<=radius;z++){
                if(world.getHighestBlockAt(x,z).getY()>loc.getY())
                    return false;
            }
        }
        return true;
    }

    public static boolean isCrop(Material mat){
        List<Material> crops = Arrays.asList(
                Material.POTATO,Material.CARROT,Material.MELON,Material.PUMPKIN,Material.WHEAT,Material.BEETROOT,
                Material.MELON_SLICE,Material.APPLE,Material.COCOA_BEANS,Material.SWEET_BERRIES);
        return crops.contains(mat);
    }

    public static boolean isMineral(Material mat){
        List<Material> minerals = Arrays.asList(
                Material.RAW_IRON,Material.RAW_COPPER,Material.RAW_GOLD,Material.LAPIS_LAZULI,Material.REDSTONE,Material.EMERALD,
                Material.DIAMOND,Material.GOLD_NUGGET,Material.GOLD_INGOT,Material.QUARTZ,Material.NETHERITE_SCRAP
        );
        return minerals.contains(mat);
    }

    public static int getDistance(Player p){
        return getDistance(Bukkit.getOfflinePlayer(p.getUniqueId()));
    }

    public static int getDistance(OfflinePlayer p){
        int total = 0;
        total += p.getStatistic(Statistic.WALK_ONE_CM);
        total += p.getStatistic(Statistic.SPRINT_ONE_CM);
        total += p.getStatistic(Statistic.FLY_ONE_CM);
        total += p.getStatistic(Statistic.BOAT_ONE_CM);
        total += p.getStatistic(Statistic.HORSE_ONE_CM);
        total += p.getStatistic(Statistic.MINECART_ONE_CM);
        total += p.getStatistic(Statistic.SWIM_ONE_CM);
        total += p.getStatistic(Statistic.AVIATE_ONE_CM);
        total += p.getStatistic(Statistic.WALK_ON_WATER_ONE_CM);
        total += p.getStatistic(Statistic.CLIMB_ONE_CM);
        total += p.getStatistic(Statistic.STRIDER_ONE_CM);
        total += p.getStatistic(Statistic.WALK_UNDER_WATER_ONE_CM);
        return total/100;
    }

    public static BlockFace getCardinalDirection(Location loc){
        float yaw = loc.getYaw();
        if((yaw >= 135 && yaw <= 180) || (yaw >= -180 && yaw < -135))
            return BlockFace.NORTH;
        else if(yaw >= -135 && yaw < -45)
            return BlockFace.EAST;
        else if(yaw >= -45 && yaw < 45)
            return BlockFace.SOUTH;
        else return BlockFace.WEST;
    }

    public static Location readLocation(FileConfiguration fc, String path){
        double x = fc.getDouble(path+".x");
        double y = fc.getDouble(path+".y");
        double z = fc.getDouble(path+".z");
        float pitch = 0;
        float yaw = 0;
        try{
            pitch = (float)fc.getDouble(path+".pitch");
            yaw = (float)fc.getDouble(path+".yaw");
        }catch(Exception ex){

        }
        World world = Bukkit.getWorld(fc.getString(path+".world"));

        return new Location(world,x,y,z,pitch,yaw);
    }
    public static void saveLocation(Location loc, FileConfiguration fc, String path){
        fc.set(path+".x",loc.getX());
        fc.set(path+".y",loc.getY());
        fc.set(path+".z",loc.getZ());
        fc.set(path+".pitch",loc.getPitch());
        fc.set(path+".yaw",loc.getYaw());
        fc.set(path+".world",loc.getWorld().getName());
    }
    public static boolean xor(boolean a, boolean b){
        return (a||b)&&(!(a&&b));
    }

    public static void playSound(Player p, Sound sound, float volume, float pitch){
        if(p == null)
        {
            for(Player pl: Bukkit.getOnlinePlayers()) {
                if (pl != null)
                    pl.playSound(pl.getLocation(),sound,volume,pitch);
            }
        }
        else  p.playSound(p.getLocation(),sound,volume,pitch);
    }

    public static void sendGlobalMessage(String msg){
        for(Player p: Bukkit.getOnlinePlayers())
            p.sendMessage(msg);
    }

    public boolean removeItems(Player p, Material mat, int n){
        try{
            Inventory inv = p.getInventory();
            for(ItemStack i:inv){
                if(i != null){
                    if(i.getType() == mat) {
                        if (n > i.getAmount()) {
                            int temp = i.getAmount();
                            inv.remove(i);
                            n -= temp;
                        } else {
                            i.setAmount(i.getAmount() - n);
                            return true;
                        }
                    }
                }
            }
        }catch(Exception ex){
            return false;
        }
        return false;
    }


}
