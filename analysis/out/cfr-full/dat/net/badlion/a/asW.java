/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.function.Function;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.badlion.a.UP;
import net.badlion.a.WY;
import net.badlion.a.Ww;
import net.badlion.a.Wx;
import net.badlion.a.Wy;
import net.badlion.a.Wz;
import net.badlion.a.aBS;
import net.badlion.a.aKv;
import net.badlion.a.ais;
import net.badlion.a.apl;
import net.badlion.a.asA;
import net.badlion.a.asf;
import net.badlion.a.asx;
import net.badlion.a.db;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.u;
import net.badlion.clientcommon.mods.misc.skyblockaddons.mods.dwarven.DwarvenMinesScoreboard;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public enum asw {
    NONE("None"),
    ISLAND("Your Island"),
    THE_GARDEN("The Garden"),
    GUEST_ISLAND("'s Island", true),
    ARCHERY_RANGE("Archery Range"),
    AUCTION_HOUSE("Auction House"),
    BANK("Bank"),
    BAZAAR("Bazaar Alley"),
    BLACKSMITH("Blacksmith"),
    CANVAS_ROOM("Canvas Room"),
    COAL_MINE("Coal Mine"),
    COLOSSEUM("Colosseum"),
    COLOSSEUM_ARENA("Colosseum Arena"),
    COMMUNITY_CENTER("Community Center"),
    DUEL_ZONE("Duel Zone"),
    FARM("Farm"),
    FARMHOUSE("Farmhouse"),
    FASHION_SHOP("Fashion Shop"),
    FISHERMANS_HUT("Fisherman's Hut"),
    FLOWER_HOUSE("Flower House"),
    FOREST("Forest"),
    GRAVEYARD("Graveyard"),
    HEXATORUM("Hexatorum"),
    UNINCORPORATED("Unincorporated"),
    LIBRARY("Library"),
    MOUNTAIN("Mountain"),
    MUSEUM("Museum"),
    PLAYER_MUSEUM("'s Museum", true),
    REGALIA_ROOM("Regalia Room"),
    RUINS("Ruins"),
    SHENS_AUCTION("Shen's Auction"),
    TAVERN("Tavern"),
    VILLAGE("Village"),
    WILDERNESS("Wilderness"),
    WIZARD_TOWER("Wizard Tower"),
    THAUMATURGIST("Thaumaturgist"),
    WEAPONSMITH("Weaponsmith"),
    ARTISTS_ABODE("Artist's Abode"),
    FISHING_OUTPOST("Fishing Outpost"),
    BIRCH_PARK("Birch Park"),
    SPRUCE_WOODS("Spruce Woods"),
    SAVANNA_WOODLAND("Savanna Woodland"),
    DARK_THICKET("Dark Thicket"),
    JUNGLE_ISLAND("Jungle Island"),
    MELODYS_PLATEAU("Melody's Plateau"),
    GOLD_MINE("Gold Mine"),
    DEEP_CAVERNS("Deep Caverns"),
    GUNPOWDER_MINES("Gunpowder Mines"),
    LAPIS_QUARRY("Lapis Quarry"),
    PIGMAN_DEN("Pigmen's Den"),
    SLIMEHILL("Slimehill"),
    DIAMOND_RESERVE("Diamond Reserve"),
    OBSIDIAN_SANCTUARY("Obsidian Sanctuary"),
    DWARVEN_MINES("Dwarven Mines"),
    THE_LIFT("The Lift"),
    THE_FORGE("The Forge"),
    FORGE_BASIN("Forge Basin"),
    PALACE_BRIDGE("Palace Bridge"),
    ROYAL_PALACE("Royal Palace"),
    ARISTOCRAT_PASSAGE("Aristocrat Passage"),
    HANGING_COURT("Hanging Court"),
    DIVANS_GATEWAY("Divan's Gateway"),
    FAR_RESERVE("Far Reserve"),
    GOBLIN_BURROWS("Goblin Burrows"),
    MINERS_GUILD("Miner's Guild"),
    GREAT_ICE_WALL("Great Ice Wall"),
    THE_MIST("The Mist"),
    C_AND_C_MINECARTS_CO("CC Minecarts Co."),
    GRAND_LIBRARY("Grand Library"),
    BARRACKS_OF_HEROES("Barracks of Heroes"),
    DWARVEN_VILLAGE("Dwarven Village"),
    DWARVEN_TAVERN("Dwarven Tavern"),
    ROYAL_QUARTERS("Royal Quarters"),
    LAVA_SPRINGS("Lava Springs"),
    CLIFFSIDE_VEINS("Cliffside Veins"),
    RAMPARTS_QUARRY("Rampart's Quarry"),
    UPPER_MINES("Upper Mines"),
    ROYAL_MINES("Royal Mines"),
    GATES_TO_MINES("Gates to the Mines"),
    JUNGLE("Jungle"),
    JUNGLE_TEMPLE("Jungle Temple"),
    MITHRIL_DEPOSITS("Mithril Deposits"),
    MINES_OF_DIVAN("Mines of Divan"),
    GOBLIN_HOLDOUT("Goblin Holdout"),
    GOBLIN_QUEEN_DEN("Goblin Queen's Den"),
    PRECURSOR_REMNANTS("Precursor Remnants"),
    LOST_PRECURSOR_CITY("Lost Precursor City"),
    CRYSTAL_NUCLEUS("Crystal Nucleus"),
    MAGMA_FIELDS("Magma Fields"),
    KHAZAD_DUM("Khazaddm"),
    FAIRY_GROTTO("Fairy Grotto"),
    DRAGONS_LAIR("Dragon's Lair"),
    CRYSTAL_HOLLOWS("Crystal Hollows"),
    GLACITE_TUNNELS("Glacite Tunnels"),
    GLACITE_LAKE("Great Glacite Lake"),
    DWARVEN_BASE_CAMP("Dwarven Base Camp"),
    GLACITE_MINESHAFT("Glacite Mineshafts"),
    THE_BARN("The Barn"),
    MUSHROOM_DESERT("Mushroom Desert"),
    DESERT_SETTLEMENT("Desert Settlement"),
    OASIS("Oasis"),
    TREASURE_HUNTER_CAMP("Treasure Hunter Camp"),
    MUSHROOM_GORGE("Mushroom Gorge"),
    GLOWING_MUSHROOM_CAVE("Glowing Mushroom Cave"),
    OVERGROWN_MUSHROOM_CAVE("Overgrown Mushroom Cave"),
    JAKES_HOUSE("Jake's House"),
    DESERT_MOUNTAINS("Desert Mountains"),
    SHEPHERDS_KEEP("Shepherds Keep"),
    TRAPPERS_DEN("Trappers Den"),
    SPIDERS_DEN("Spider's Den"),
    ARACHNES_BURROW("Arachne's Burrow"),
    ARACHNES_SANCTUARY("Arachne's Sanctuary"),
    GRANDMAS_HOUSE("Grandma's House"),
    ARCHAEOLOGISTS_CAMP("Archaeologist's Camp"),
    GRAVEL_MINE("Gravel Mines"),
    SPIDER_MOUND("Spider Mound"),
    BLAZING_FORTRESS("Blazing Fortress"),
    CRIMSON_ISLE("Crimson Isle"),
    STRONGHOLD("Stronghold"),
    CRIMSON_FIELDS("Crimson Fields"),
    BLAZING_VOLCANO("Blazing Volcano"),
    MYSTIC_MARSH("Mystic Marsh"),
    CRIMSON_COMMUNITY_CENTER("Community Center"),
    SCARLETON("Scarleton"),
    SCARLETON_BLACKSMITH("Scarleton Blacksmith"),
    SCARLETON_PLAZA("Scarleton Plaza"),
    SCARLETON_BANK("Scarleton Bank"),
    SCARLETON_MINION_SHOP("Scarleton Minion Shop"),
    SCARLETON_AUCTION_HOUSE("Scarleton Auction House"),
    SCARLETON_BAZAAR("Scarleton Bazaar"),
    THRONE_ROOM("Throne Room"),
    MAGE_COUNCIL("Mage Council"),
    CATHEDRAL("Cathedral"),
    IGRUPANS_HOUSE("Igrupan's House"),
    IGRUPANS_CHICKEN_COOP("Igrupan's Chicken Coop"),
    THE_WASTELAND("The Wasteland"),
    MAGE_OUTPOST("Mage Outpost"),
    DOJO("Dojo"),
    DOJO_ARENA("Dojo Arena"),
    DRAGONTAIL("Dragontail"),
    DRAGONTAIL_TOWNSQUARE("Dragontail Townsquare"),
    DRAGONTAIL_BAZAAR("Dragontail Bazaar"),
    DRAGONTAIL_AUCTION_HOUSE("Dragontail Auction Hous"),
    DRAGONTAIL_BANK("Dragontail Bank"),
    DRAGONTAIL_BLACKSMITH("Dragontail Blacksmith"),
    MINION_SHOP("Minion Shop"),
    THE_BASTION("The Bastion"),
    RUINS_OF_ASHFANG("Ruins of Ashfang"),
    BARBARIAN_OUTPOST("Barbarian Outpost"),
    BURNING_DESERT("Burning Desert"),
    CHIEFS_HUT("Chief's Hut"),
    FORGOTTEN_SKULL("Forgotten Skull"),
    THE_DUKEDOM("The Dukedom"),
    PLHLEGBLAST_POOL("Plhlegblast Pool"),
    MAGMA_CHAMBER("Magma Chamber"),
    ODGERS_HUT("Odger's Hut"),
    COURTYARD("Courtyard"),
    SMOLDERING_TOMB("Smoldering Tomb"),
    AURAS_LAB("Aura's Lab"),
    KUUDRAS_HOLLOW("Kuudra's Hollow"),
    THE_END("The End"),
    DRAGONS_NEST("Dragon's Nest"),
    VOID_SEPULTURE("Void Sepulture"),
    VOID_SLATE("Void Slate"),
    ZEALOT_BRUISER_HIDEOUT("Zealot Bruiser Hideout"),
    JERRY_POND("Jerry Pond"),
    JERRYS_WORKSHOP("Jerry's Workshop"),
    EINARYS_EMPORIUM("Einary's Emporium"),
    SHERRYS_SHOWROOM("Sherry's Showroom"),
    SUNKEN_JERRY_POND("Sunken Jerry Pond"),
    REFLECTIVE_POND("Reflective Pond"),
    MOUNT_JERRY("Mount Jerry"),
    GLACIAL_CAVE("Glacial Cave"),
    HOT_SPRINGS("Hot Springs"),
    TERRYS_SHACK("Terry's Shack"),
    GARYS_SHACK("Gary's Shack"),
    DUNGEON_HUB("Dungeon Hub"),
    DUNGEON("Dungeon"),
    OTHERSIDE("Rift Otherside"),
    WYLD_WOODS("Rift Wyld Woods"),
    RIFT_WIZARD_TOWER("Rift Wizard Tower"),
    RIFT_BASTION("Rift The Bastion"),
    ENIGMA_CRIB("Rift Enigma's Crib"),
    SHIFTED_TAVERN("Rift Shifted Tavern"),
    PUMPGROTTO("Rift Pumpgrotto"),
    BROKEN_CAGE("Rift Broken Cage"),
    RIFT_GALLERY_ENTRANCE("Rift Rift Gallery Entrance"),
    RIFT_GALLERY("Rift Rift Gallery"),
    BLACK_LAGOON("Rift Black Lagoon"),
    LAGOON_CAVE("Rift Lagoon Cave"),
    LAGOON_HUT("Rift Lagoon Hut"),
    LEECHES_LAIR("Rift Leeches Lair"),
    WEST_VILLAGE("Rift West Village"),
    MIRROR_VERSE("Rift Mirrorverse"),
    INFESTED_HOUSE("Rift Infested House"),
    CAKE_HOUSE("Rift Cake House"),
    DOLPHIN_TRAINER("Rift Dolphin Trainer"),
    RIFT_AROUND_COLOSSEUM("Rift Around Colosseum"),
    DREADFARM("Rift DreadFarm"),
    GREAT_BEANSTALK("Rift Great Beanstalk"),
    VILLAGE_PLAZA("Rift Village Plaza"),
    EMPTY_BANK("Rift Empty Bank"),
    BARRY_CENTER("Rift Barry Center"),
    BARRY_HQ("Rift Barry HQ"),
    TAYLORS("Rift Taylor's"),
    LONELY_TARRACE("Rift Lonely Terrace"),
    DEJA_VU_ALLEY("Rift Dj Vu Alley"),
    BARRIER_STREET("Rift Barrier Street"),
    HALF_EATEN_CAVE("Rift Half-Eaten Cave"),
    BOOK_IN_A_BOOK("Rift Book in a Book"),
    MURDER_HOUSE("Rift Murder House"),
    RIFT_YOUR_ISLAND("Rift Your Island"),
    LIVING_CAVE("Rift Living Cave"),
    LIVING_STILLNESS("Rift Living Stillness"),
    RIFT_COLOSSEUM("Rift Colosseum"),
    STILLGORE_CHATEAU("Rift Stillgore Chteau"),
    OUBLIETTE("Rift Oubliette"),
    PHOTON_PATHWAY("Rift Photon Pathway"),
    FAIRYLOSPHER_TOWER("Rift Fairylosopher Tower"),
    RIFT_MOUNTAINTOP("Rift The Mountaintop"),
    WIZARDMAN_BUREAU("Rift Wizardman Bureau"),
    TRIAL_GROUNDS("Rift Trial Grounds"),
    CONTINUUM("Rift Continuum"),
    TIME_CHAMBER("Rift Time Chamber"),
    TIME_TORN_ISLES("Rift TimeTorn Isles"),
    WALK_OF_FAME("Rift Walk of Fame"),
    ROSES_END("Rift Rose's End"),
    BACKWATER_BAYOU("Backwater Bayou"),
    TANGLEBURGS_PATH("Tangleburg's Path"),
    TANGLEBURG("Tangleburg"),
    EVERGREEN_PLATEAU("Evergreen Plateau"),
    NORTH_REACHES("North Reaches"),
    RED_HOUSE("Red House"),
    MURKWATER_LOCH("Murkwater Loch"),
    NORTH_WETLANDS("North Wetlands"),
    WYRMGROVE_TOMB("Wyrmgrove Tomb"),
    TOMB_FLOODWAY("Tomb Floodway"),
    SOUTH_WETLANDS("South Wetlands"),
    MOONGLADE_MARSH("Moonglade Marsh"),
    MOONGLADES_EDGE("Moonglade's Edge"),
    TRANQUIL_PASS("Tranquil Pass"),
    TRANQUILITY_SANCTUM("Tranquility Sanctum"),
    WESTBOUND_WETLANDS("Westbound Wetlands"),
    WEST_REACHES("West Reaches"),
    VERDANT_SUMMIT("Verdant Summit"),
    MURKWATER_OUTPOST("Murkwater Outpost"),
    SOUTH_REACHES("South Reaches"),
    MURKWATER_SHALLOWS("Murkwater Shallows"),
    MURKWATER_DEPTHS("Murkwater Depths"),
    ANCIENT_RUINS("Ancient Ruins"),
    FOREST_TEMPLE("Forest Temple"),
    DRIPTOAD_PASS("Driptoad Pass"),
    REEFGUARD_PASS("Reefguard Pass"),
    DROWNED_RELIQUARY("Drowned Reliquary"),
    KELPWOVEN_TUNNELS("Kelpwoven Tunnels"),
    JADE_DRAGONS_LAIR("Dragon's Lair");

    private static final Logger LOGGER;
    private static final Set<String> SKYBLOCK_NAMES;
    private static final Pattern SLAYER_SCOREBOARD_PATTERN;
    public static final Pattern ALPHA_NUMERIC_PATTERN;
    private static boolean isGuesting;
    private static asw currentLocation;
    private static b currentIsland;
    private static String profileName;
    private static boolean inTheRift;
    private static long lastSlayerAlert;
    private final String scoreboardName;
    private final boolean playerRelative;

    private asw(String string2) {
        this(string2, false);
    }

    private asw(String string2, boolean bl2) {
        this.scoreboardName = string2;
        this.playerRelative = bl2;
    }

    public static boolean isOnGalatea() {
        return ais.bhA.iA("Area").map(apl2 -> "Galatea".equals(apl2.getValue())).orElse(false);
    }

    public String getScoreboardName() {
        return this.scoreboardName;
    }

    public boolean isDwarvenMines() {
        if (this.isCrystalHollows()) {
            return true;
        }
        return this == DWARVEN_MINES || this == THE_LIFT || this == THE_FORGE || this == FORGE_BASIN || this == PALACE_BRIDGE || this == ROYAL_PALACE || this == ARISTOCRAT_PASSAGE || this == HANGING_COURT || this == DIVANS_GATEWAY || this == FAR_RESERVE || this == GOBLIN_BURROWS || this == MINERS_GUILD || this == GREAT_ICE_WALL || this == THE_MIST || this == C_AND_C_MINECARTS_CO || this == GRAND_LIBRARY || this == BARRACKS_OF_HEROES || this == DWARVEN_VILLAGE || this == DWARVEN_TAVERN || this == ROYAL_QUARTERS || this == LAVA_SPRINGS || this == CLIFFSIDE_VEINS || this == RAMPARTS_QUARRY || this == UPPER_MINES || this == ROYAL_MINES || this == GATES_TO_MINES || this == GLACITE_TUNNELS || this == GLACITE_LAKE || this == DWARVEN_BASE_CAMP;
    }

    public boolean isCrystalHollows() {
        return this == JUNGLE || this == JUNGLE_TEMPLE || this == MITHRIL_DEPOSITS || this == MINES_OF_DIVAN || this == GOBLIN_HOLDOUT || this == GOBLIN_QUEEN_DEN || this == PRECURSOR_REMNANTS || this == LOST_PRECURSOR_CITY || this == CRYSTAL_NUCLEUS || this == MAGMA_FIELDS || this == KHAZAD_DUM || this == FAIRY_GROTTO || this == DRAGONS_LAIR || this == CRYSTAL_HOLLOWS;
    }

    public boolean isGlaciteMineshaftsArea() {
        return this == GLACITE_TUNNELS || this == DWARVEN_BASE_CAMP || this == GLACITE_MINESHAFT || this == GLACITE_LAKE;
    }

    public boolean isInSpidersDen() {
        return this == SPIDERS_DEN || this == ARACHNES_BURROW || this == ARACHNES_SANCTUARY || this == GRANDMAS_HOUSE || this == GRAVEL_MINE || this == SPIDER_MOUND || this == ARCHAEOLOGISTS_CAMP;
    }

    public boolean isInEnd() {
        return this == THE_END || this == DRAGONS_NEST || this == VOID_SEPULTURE || this == VOID_SLATE || this == ZEALOT_BRUISER_HIDEOUT;
    }

    public boolean isInHub() {
        return this == ARCHERY_RANGE || this == AUCTION_HOUSE || this == BANK || this == BAZAAR || this == BLACKSMITH || this == CANVAS_ROOM || this == COAL_MINE || this == COLOSSEUM || this == COLOSSEUM_ARENA || this == COMMUNITY_CENTER || this == DUEL_ZONE || this == FARM || this == FARMHOUSE || this == FASHION_SHOP || this == FISHERMANS_HUT || this == FLOWER_HOUSE || this == FOREST || this == GRAVEYARD || this == HEXATORUM || this == UNINCORPORATED || this == LIBRARY || this == MOUNTAIN || this == MUSEUM || this == PLAYER_MUSEUM || this == REGALIA_ROOM || this == RUINS || this == SHENS_AUCTION || this == TAVERN || this == VILLAGE || this == WILDERNESS || this == WIZARD_TOWER || this == THAUMATURGIST || this == WEAPONSMITH || this == FISHING_OUTPOST || this == ARTISTS_ABODE;
    }

    public boolean isInNether() {
        return this == BLAZING_FORTRESS || this == CRIMSON_ISLE || this == STRONGHOLD || this == CRIMSON_FIELDS || this == BLAZING_VOLCANO || this == MYSTIC_MARSH || this == CRIMSON_COMMUNITY_CENTER || this == SCARLETON || this == SCARLETON_BLACKSMITH || this == SCARLETON_PLAZA || this == SCARLETON_BANK || this == SCARLETON_MINION_SHOP || this == SCARLETON_AUCTION_HOUSE || this == SCARLETON_BAZAAR || this == THRONE_ROOM || this == MAGE_COUNCIL || this == CATHEDRAL || this == IGRUPANS_HOUSE || this == IGRUPANS_CHICKEN_COOP || this == THE_WASTELAND || this == MAGE_OUTPOST || this == DOJO || this == DOJO_ARENA || this == DRAGONTAIL || this == DRAGONTAIL_TOWNSQUARE || this == DRAGONTAIL_BAZAAR || this == DRAGONTAIL_AUCTION_HOUSE || this == DRAGONTAIL_BANK || this == DRAGONTAIL_BLACKSMITH || this == MINION_SHOP || this == THE_BASTION || this == RUINS_OF_ASHFANG || this == BARBARIAN_OUTPOST || this == BURNING_DESERT || this == CHIEFS_HUT || this == FORGOTTEN_SKULL || this == THE_DUKEDOM || this == PLHLEGBLAST_POOL || this == MAGMA_CHAMBER || this == ODGERS_HUT || this == COURTYARD || this == SMOLDERING_TOMB || this == AURAS_LAB;
    }

    public boolean isInCrystalHollows() {
        return this == JUNGLE || this == JUNGLE_TEMPLE || this == MITHRIL_DEPOSITS || this == MINES_OF_DIVAN || this == GOBLIN_HOLDOUT || this == GOBLIN_QUEEN_DEN || this == PRECURSOR_REMNANTS || this == LOST_PRECURSOR_CITY || this == CRYSTAL_NUCLEUS || this == MAGMA_FIELDS || this == KHAZAD_DUM || this == FAIRY_GROTTO || this == DRAGONS_LAIR || this == CRYSTAL_HOLLOWS;
    }

    public a getRiftArea() {
        for (a a2 : a.values()) {
            if (!a2.containsLocation(this)) continue;
            return a2;
        }
        return null;
    }

    public b getIsland() {
        for (b b2 : b.values()) {
            if (!b2.containsLocation(this)) continue;
            return b2;
        }
        return null;
    }

    public static boolean isInTheRift() {
        return asw.isOnSkyblock() && inTheRift;
    }

    public static a getCurrentRiftArea() {
        asw asw2 = asw.getCurrentLocation();
        if (asw2 != null) {
            return asw2.getRiftArea();
        }
        return null;
    }

    /*
     * WARNING - void declaration
     */
    public static void updateLocation() {
        boolean bl2 = false;
        boolean bl3 = db.getInstance().fr().ordinal() >= aBS.v1_14.ordinal();
        UP uP2 = db.minecraft.UP();
        String string = ais.bhA.iA("Area").map(apl::getValue).orElse("");
        if (uP2 != null) {
            Wy wy2 = uP2.YV();
            Wx wx2 = wy2.dr(1);
            if (wx2 != null) {
                b[] bArray = WY.getTextWithoutFormattingCodes(wx2.getDisplayName());
                int n2 = 0;
                if (bArray != null) {
                    for (String object2 : SKYBLOCK_NAMES) {
                        if (!bArray.startsWith(object2)) continue;
                        n2 = bArray.contains("GUEST") ? 1 : 0;
                        break;
                    }
                }
                isGuesting = n2;
                List<Ww> list = wy2.a(wx2);
                Iterator iterator = list.iterator();
                while (iterator.hasNext()) {
                    Object object;
                    String string2;
                    String string3;
                    Ww ww2 = (Ww)iterator.next();
                    String string4 = ww2.getPlayerName();
                    if (string4 == null || string4.startsWith("#")) continue;
                    Wz wz2 = wy2.eq(string4);
                    String string5 = wz2 == null ? string4 : (string3 = wz2.bd(bl3 ? "" : string4));
                    String string6 = WY.getTextWithoutFormattingCodes(wz2 == null ? string4 : wz2.bd(bl3 ? "" : ww2.agh()));
                    String string7 = ALPHA_NUMERIC_PATTERN.matcher(string6).replaceAll("");
                    String string8 = ALPHA_NUMERIC_PATTERN.matcher(string3).replaceAll("");
                    if (string6.contains("\u23e3")) {
                        inTheRift = false;
                    }
                    if (string6.contains("\u0444")) {
                        inTheRift = true;
                    }
                    if (string6.contains("\u23e3") || string6.contains("\u0444")) {
                        string2 = string7.trim();
                        if (inTheRift) {
                            string2 = "Rift " + string2;
                        }
                        if (string2.startsWith("The Catacombs")) {
                            ais.bhD.hw(string2);
                        } else if (string2.startsWith("Kuudra's Hollow")) {
                            currentLocation = KUUDRAS_HOLLOW;
                            bl2 = true;
                        } else if (ais.bhD.aJe() != null) {
                            ais.bhD.aII();
                            object = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
                            ((ais)object).aCL().aTr();
                        }
                        if (!asw.isInDungeon() && ais.bhD.aJu()) {
                            ais.bhD.fn(false);
                            ais.bhD.aIO();
                        }
                        for (asw asw2 : asw.values()) {
                            void var21_26;
                            void var21_31;
                            if ((asw2.playerRelative || !string2.equalsIgnoreCase(asw2.scoreboardName)) && (!asw2.playerRelative || !string2.endsWith(asw2.scoreboardName))) continue;
                            if (asw2 == NONE) {
                                if (string.equals("Hub")) {
                                    asw asw3 = VILLAGE;
                                }
                                if (string.equals("Spider's Den")) {
                                    asw asw4 = SPIDERS_DEN;
                                }
                            }
                            if (var21_31 == COMMUNITY_CENTER && string.equals("Crimson Isle")) {
                                asw asw5 = CRIMSON_COMMUNITY_CENTER;
                            }
                            if (currentLocation != null) {
                                if (currentLocation.isDwarvenMines() && !var21_26.isDwarvenMines()) {
                                    DwarvenMinesScoreboard dwarvenMinesScoreboard = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons().aDb();
                                    dwarvenMinesScoreboard.aXY();
                                }
                                if (currentLocation == THE_MIST && var21_26 != THE_MIST) {
                                    asf.aRT().fM(true).aOP();
                                } else if (currentLocation.isCrystalHollows() && !var21_26.isCrystalHollows()) {
                                    asf.aRT().fM(true).aOU();
                                }
                            }
                            if (var21_26.isCrystalHollows()) {
                                db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons().aDg().h((asw)var21_26);
                            }
                            currentLocation = var21_26;
                            bl2 = true;
                            break;
                        }
                        if (string2.startsWith("Plot") || string2.startsWith("The Garden")) {
                            currentLocation = THE_GARDEN;
                            bl2 = true;
                            break;
                        }
                    }
                    if (string7.contains("Cleared: ")) {
                        ais.bhD.hu(string7);
                        string2 = ais.bhD.aJb();
                        if (string2 != null && !string2.equals(asw.getServerId())) {
                            ais.bhD.aEO();
                            object = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
                            if (((ais)object).enableTerminalSolver.getValue().booleanValue()) {
                                ((ais)object).aCK().reset();
                            }
                        }
                        ais.bhD.hA(asw.getServerId());
                    }
                    if (string7.endsWith("Combat XP") || string7.endsWith("Kills")) {
                        asw.parseSlayerProgress(string7);
                    }
                    if (!asw.isInDungeon()) continue;
                    try {
                        ais.bhD.hz(string8);
                    }
                    catch (NumberFormatException numberFormatException) {
                        LOGGER.error("Failed to update a dungeon player from the line " + string7 + ".", (Throwable)numberFormatException);
                    }
                }
            }
            currentIsland = null;
            for (b b2 : b.values()) {
                if (!b2.matches(string)) continue;
                currentIsland = b2;
                break;
            }
            if (asw.isInDungeon()) {
                currentIsland = b.DUNGEON;
            }
            if (currentLocation == KUUDRAS_HOLLOW) {
                currentIsland = b.KUUDRA;
            }
            if (currentIsland == null && bl2 && asw.getCurrentLocation() != null) {
                currentIsland = asw.getCurrentLocation().getIsland();
            }
        }
        if (!bl2) {
            currentLocation = null;
        }
    }

    public static boolean isOnSkyblock() {
        aKv aKv2 = db.getInstance().getWrapper().getActiveModProfile().getHypixelDetector();
        return aKv2.atA() && aKv2.bEb() != null && aKv2.bEb().bEk() != null && aKv2.bEb().bEk().equalsIgnoreCase("SKYBLOCK");
    }

    public static b getCurrentIsland() {
        return currentIsland;
    }

    public static asw getCurrentLocation() {
        return currentLocation;
    }

    public static String getServerId() {
        aKv.b b2 = db.getInstance().getWrapper().getActiveModProfile().getHypixelDetector().bEb();
        if (b2 == null) {
            return null;
        }
        return b2.getServer();
    }

    public static boolean isInDungeon() {
        aKv aKv2 = db.getInstance().getWrapper().getActiveModProfile().getHypixelDetector();
        if (aKv2.atA()) {
            aKv.b b2 = aKv2.bEb();
            return b2 != null && b2.getMode() != null && b2.getMode().equalsIgnoreCase("dungeon");
        }
        return false;
    }

    public static String getProfileName() {
        return profileName;
    }

    public static void setProfileName(String string) {
        profileName = string;
    }

    public static boolean isGuesting() {
        return isGuesting;
    }

    public static void parseSlayerProgress(String string) {
        ais ais2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        if (ais2.bossApproachAlert.isFalse() || System.currentTimeMillis() - lastSlayerAlert < 10000L) {
            return;
        }
        Matcher matcher = SLAYER_SCOREBOARD_PATTERN.matcher(string);
        if (matcher.find()) {
            float f2;
            String string2 = matcher.group("progress");
            String string3 = matcher.group("total");
            float f3 = Float.parseFloat(asA.kc(string2));
            float f4 = Float.parseFloat(asA.kc(string3));
            if (string2.contains("k")) {
                f3 *= 1000.0f;
            }
            if (string3.contains("k")) {
                f4 *= 1000.0f;
            }
            if ((double)(f2 = f3 / f4) > 0.85) {
                lastSlayerAlert = System.currentTimeMillis();
                db.minecraft.UP().b("random.orb", 1.0f, 0.5f);
                ais.bha.a(u.a.BOSS_APPROACH_ALERT, System.currentTimeMillis());
            }
        }
    }

    static {
        LOGGER = LogManager.getLogger(asw.class);
        SKYBLOCK_NAMES = new asx();
        SLAYER_SCOREBOARD_PATTERN = Pattern.compile("(?<progress>[0-9k]*)/(?<total>[0-9k]*) (?:Kills|Combat XP)$");
        ALPHA_NUMERIC_PATTERN = Pattern.compile("[^a-z A-Z:0-9_/'.!\u00a7\\[\\]\u2764]");
        isGuesting = false;
        currentLocation = null;
        currentIsland = null;
        profileName = null;
        inTheRift = false;
        lastSlayerAlert = -1L;
    }

    public static enum b {
        PRIVATE_ISLAND("Private Island", asw2 -> asw2 == ISLAND),
        GARDEN("Garden", asw2 -> asw2 == THE_GARDEN),
        HUB("Hub", asw::isInHub),
        FARMING_ISLANDS("The Farming Islands", asw2 -> asw2 == THE_BARN || asw2 == MUSHROOM_DESERT || asw2 == DESERT_SETTLEMENT || asw2 == OASIS || asw2 == TREASURE_HUNTER_CAMP || asw2 == MUSHROOM_GORGE || asw2 == GLOWING_MUSHROOM_CAVE || asw2 == OVERGROWN_MUSHROOM_CAVE || asw2 == JAKES_HOUSE || asw2 == DESERT_MOUNTAINS || asw2 == SHEPHERDS_KEEP || asw2 == TRAPPERS_DEN),
        THE_PARK("The Park", asw2 -> asw2 == BIRCH_PARK || asw2 == SPRUCE_WOODS || asw2 == SAVANNA_WOODLAND || asw2 == DARK_THICKET || asw2 == JUNGLE_ISLAND || asw2 == MELODYS_PLATEAU),
        SPIDERS_DEN("Spider's Den", asw::isInSpidersDen),
        THE_END("The End", asw::isInEnd),
        CRIMSON_ISLE("Crimson Isle", asw::isInNether),
        GOLD_MINE("Gold Mine", asw2 -> asw2 == GOLD_MINE),
        DEEP_CAVERNS("Deep Caverns", asw2 -> asw2 == DEEP_CAVERNS || asw2 == GUNPOWDER_MINES || asw2 == LAPIS_QUARRY || asw2 == PIGMAN_DEN || asw2 == SLIMEHILL || asw2 == DIAMOND_RESERVE || asw2 == OBSIDIAN_SANCTUARY),
        DWARVEN_MINES("Dwarven Mines", asw2 -> asw2.isDwarvenMines() && !asw2.isCrystalHollows()),
        CRYSTAL_HOLLOWS("Crystal Hollows", asw::isInCrystalHollows),
        WINTER_ISLAND("Jerry's Workshop", asw2 -> asw2 == JERRYS_WORKSHOP || asw2 == JERRY_POND || asw2 == EINARYS_EMPORIUM || asw2 == SHERRYS_SHOWROOM || asw2 == SUNKEN_JERRY_POND || asw2 == REFLECTIVE_POND || asw2 == MOUNT_JERRY || asw2 == GLACIAL_CAVE || asw2 == HOT_SPRINGS || asw2 == TERRYS_SHACK || asw2 == GARYS_SHACK),
        DUNGEON_HUB("Dungeon Hub", asw2 -> asw2 == DUNGEON_HUB),
        DUNGEON("Dungeons", asw2 -> asw2 == DUNGEON),
        RIFT("The Rift", asw2 -> asw2.getRiftArea() != null),
        KUUDRA("Kuudra's Hollow", asw2 -> asw2 == KUUDRAS_HOLLOW),
        GLACIAL_MINESHAFT("Mineshaft", asw2 -> asw2 == GLACITE_MINESHAFT),
        BACKWATER_BAYOU("Backwater Bayou", asw2 -> asw2 == BACKWATER_BAYOU),
        GALATEA("Galatea", asw2 -> asw2 == TANGLEBURGS_PATH || asw2 == TANGLEBURG || asw2 == EVERGREEN_PLATEAU || asw2 == NORTH_REACHES || asw2 == RED_HOUSE || asw2 == MURKWATER_LOCH || asw2 == NORTH_WETLANDS || asw2 == WYRMGROVE_TOMB || asw2 == TOMB_FLOODWAY || asw2 == SOUTH_WETLANDS || asw2 == MOONGLADE_MARSH || asw2 == MOONGLADES_EDGE || asw2 == TRANQUIL_PASS || asw2 == TRANQUILITY_SANCTUM || asw2 == WESTBOUND_WETLANDS || asw2 == WEST_REACHES || asw2 == VERDANT_SUMMIT || asw2 == MURKWATER_OUTPOST || asw2 == SOUTH_REACHES || asw2 == MURKWATER_SHALLOWS || asw2 == MURKWATER_DEPTHS || asw2 == ANCIENT_RUINS || asw2 == FOREST_TEMPLE || asw2 == DRIPTOAD_PASS || asw2 == REEFGUARD_PASS || asw2 == DROWNED_RELIQUARY || asw2 == KELPWOVEN_TUNNELS || asw2 == JADE_DRAGONS_LAIR);

        private final String area;
        private final Function<asw, Boolean> isArea;

        private b(String string2, Function<asw, Boolean> function) {
            this.area = string2;
            this.isArea = function;
        }

        public boolean containsLocation(asw asw2) {
            return this.isArea.apply(asw2);
        }

        public boolean matches(String string) {
            return this.area.equals(string);
        }

        public String getTablistName() {
            return this.area;
        }
    }

    public static enum a {
        WYLD_WOODS("Wyld Woods", WYLD_WOODS, RIFT_WIZARD_TOWER, RIFT_BASTION, ENIGMA_CRIB, SHIFTED_TAVERN, PUMPGROTTO, BROKEN_CAGE, RIFT_GALLERY_ENTRANCE, RIFT_GALLERY),
        BLACK_LAGOON("Black Lagoon", BLACK_LAGOON, LAGOON_CAVE, LAGOON_HUT, LEECHES_LAIR),
        WEST_VILLAGE("West Village", WEST_VILLAGE, MIRROR_VERSE, INFESTED_HOUSE, CAKE_HOUSE, DOLPHIN_TRAINER, RIFT_AROUND_COLOSSEUM),
        DREADFARM("Dreadfarm", DREADFARM, GREAT_BEANSTALK),
        VILLAGE_PLAZA("Village Plaza", VILLAGE_PLAZA, EMPTY_BANK, BARRY_CENTER, BARRY_HQ, TAYLORS, LONELY_TARRACE, DEJA_VU_ALLEY, BARRIER_STREET, HALF_EATEN_CAVE, BOOK_IN_A_BOOK, MURDER_HOUSE, RIFT_YOUR_ISLAND),
        LIVING_CAVE("Living Cave", LIVING_CAVE, LIVING_STILLNESS),
        COLOSSEUM("Colosseum", RIFT_COLOSSEUM),
        STILLGORE_CHATEAU("Stillgore Ch\u00e2teau", STILLGORE_CHATEAU, OUBLIETTE, PHOTON_PATHWAY, FAIRYLOSPHER_TOWER),
        MOUNTAINTOP("Mountaintop", RIFT_MOUNTAINTOP, WIZARDMAN_BUREAU, TRIAL_GROUNDS, CONTINUUM, TIME_CHAMBER, TIME_TORN_ISLES, WALK_OF_FAME, ROSES_END);

        private final String ingameName;
        private final Set<asw> locations;

        private a(String string2, asw ... aswArray) {
            this.ingameName = string2;
            this.locations = new HashSet<asw>();
            this.locations.addAll(Arrays.asList(aswArray));
        }

        public boolean containsLocation(asw asw2) {
            return this.locations.contains((Object)asw2);
        }

        public String getIngameName() {
            return this.ingameName;
        }
    }
}

