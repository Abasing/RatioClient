/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.joml.Vector3d
 *  org.joml.Vector3dc
 */
package net.badlion.clientcommon.mods.misc.skyblockaddons.mods;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.Reader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import net.badlion.a.UP;
import net.badlion.a.WJ;
import net.badlion.a.WY;
import net.badlion.a.Wf;
import net.badlion.a.XG;
import net.badlion.a.Xk;
import net.badlion.a.Xl;
import net.badlion.a.Ys;
import net.badlion.a.Yv;
import net.badlion.a.aBP;
import net.badlion.a.aCN;
import net.badlion.a.ais;
import net.badlion.a.aoC;
import net.badlion.a.ass;
import net.badlion.a.asw;
import net.badlion.a.db;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.PersistentValuesManager;
import net.badlion.clientcommon.mods.misc.skyblockaddons.mods.I;
import net.badlion.clientcommon.mods.misc.skyblockaddons.mods.K;
import net.badlion.clientcommon.util.bi;
import net.badlion.clientcommon.util.t;
import net.badlion.clientcommon.util.x;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.joml.Vector3d;
import org.joml.Vector3dc;

public class FairySoulWaypoints
extends Ys {
    private static final Logger LOGGER = LogManager.getLogger(FairySoulWaypoints.class);
    private static final WJ bnJ = db.jd.dY("textures/entity/beacon_beam.png");
    private static final String bHO = "https://assets.badlion.net/mods/fairysouls.json";
    private static final String bHP = "blc/skyblock/fairysouls.json";
    private static String bHQ;
    private final transient Map<asw, List<FairySoul>> bHR = new HashMap<asw, List<FairySoul>>();
    private transient Map<asw, List<FairySoul>> bHS = new HashMap<asw, List<FairySoul>>();
    private transient ais skyblockAddons;
    private transient asw bHT;

    public FairySoulWaypoints() {
        super("Fairy Soul Waypoints", "", true, new Yv[0]);
        this.setShowInModslist(false);
    }

    @Override
    public void init() {
        this.skyblockAddons = this.getActiveModProfile().getSkyblockAddons();
        this.aTR();
        if (bHQ != null) {
            this.iO(bHQ);
        }
    }

    @Override
    public boolean isEnabled() {
        return this.skyblockAddons.isEnabled() && this.skyblockAddons.findFairySouls.isTrue();
    }

    public void gR(String string) {
        if (bHQ != null) {
            this.save();
        }
        bHQ = string;
        this.iO(string);
    }

    public void A(Xl xl2) {
        String string = xl2.ajq();
        String string2 = WY.getTextWithoutFormattingCodes(string);
        if (string.contains("\u00a7d") && (string2.contains("SOUL! You found a") || string2.contains("You have already found that Fairy Soul!"))) {
            asw asw2 = this.g(asw.getCurrentLocation());
            if (asw2 == null || !this.bHS.containsKey((Object)asw2)) {
                return;
            }
            FairySoul fairySoul = this.c(asw2);
            if (fairySoul == null || this.a(this.f(asw2), fairySoul)) {
                return;
            }
            this.a(asw2, Collections.singletonList(fairySoul));
            this.save();
        }
    }

    private FairySoul c(asw asw2) {
        UP uP2 = db.minecraft.UP();
        FairySoul fairySoul = null;
        double d2 = Double.MAX_VALUE;
        for (FairySoul fairySoul2 : this.bHS.get((Object)asw2)) {
            Xk xk2 = db.minecraft.Vr().T(fairySoul2.getX(), fairySoul2.getY(), fairySoul2.getZ());
            double d3 = uP2.b(xk2);
            if (!(d3 < d2)) continue;
            d2 = d3;
            fairySoul = fairySoul2;
        }
        return fairySoul;
    }

    public aoC aTO() {
        PersistentValuesManager persistentValuesManager = ais.bhq;
        PersistentValuesManager.a a2 = persistentValuesManager.aFe();
        return a2.y(db.minecraft.lT().getPlayerUUID());
    }

    public void a(asw asw2, List<FairySoul> list) {
        if (!this.bHR.containsKey((Object)asw2)) {
            this.bHR.put(asw2, new ArrayList());
        }
        this.bHR.get((Object)asw2).addAll(list);
    }

    public List<FairySoul> d(asw asw2) {
        ArrayList<FairySoul> arrayList = new ArrayList<FairySoul>();
        for (FairySoul fairySoul : this.bHS.get((Object)asw2)) {
            if (this.a(this.f(asw2), fairySoul)) continue;
            arrayList.add(fairySoul);
        }
        return arrayList;
    }

    public void aTP() {
        this.bHR.clear();
    }

    public void e(asw asw2) {
        List<FairySoul> list = this.bHR.get((Object)asw2);
        if (list != null) {
            list.clear();
        }
    }

    public Map<asw, List<FairySoul>> aTQ() {
        return this.bHR;
    }

    public boolean a(List<FairySoul> list, FairySoul fairySoul) {
        for (FairySoul fairySoul2 : list) {
            if (fairySoul2.getX() != fairySoul.getX() || fairySoul2.getY() != fairySoul.getY() || fairySoul2.getZ() != fairySoul.getZ()) continue;
            return true;
        }
        return false;
    }

    public List<FairySoul> f(asw asw2) {
        List<FairySoul> list = this.bHR.get((Object)asw2);
        if (list == null) {
            return new ArrayList<FairySoul>();
        }
        return list;
    }

    public void save() {
        aoC aoC2 = this.aTO();
        if (bHQ == null) {
            if (ais.bhA.getProfileName() != null) {
                FairySoulWaypoints.iP(ais.bhA.getProfileName());
            } else {
                LOGGER.error("Current profile is null not saving!");
                return;
            }
        }
        aoC2.aRD().put(bHQ, new HashMap<asw, List<FairySoul>>(this.bHR));
        ais.bhq.save();
    }

    public void render() {
        if (!this.isEnabled() || !asw.isOnSkyblock()) {
            return;
        }
        if (bHQ == null) {
            if (ais.bhA.getProfileName() != null) {
                FairySoulWaypoints.iP(ais.bhA.getProfileName());
            }
            return;
        }
        asw asw2 = this.g(asw.getCurrentLocation());
        if (asw2 == null || !this.bHS.containsKey((Object)asw2)) {
            return;
        }
        if (ais.bhD.aJe() != null) {
            return;
        }
        db.iW.aes();
        db.iW.aen();
        db.iW.dM(false);
        db.iW.adX();
        db.iW.adT();
        db.iW.adZ();
        db.iW.aW(770, 771);
        Vector3d vector3d = bi.l(db.ja.afe());
        db.iW.b((Vector3dc)vector3d.negate());
        Wf wf2 = db.ja;
        for (FairySoul fairySoul : this.d(asw2)) {
            this.b(wf2, fairySoul);
            if (!this.skyblockAddons.renderFairySoulBeam.booleanValue()) continue;
            this.a(wf2, fairySoul);
        }
        db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
        db.iW.aea();
        db.iW.adT();
        db.iW.aem();
        db.iW.dM(true);
        db.iW.adY();
        db.iW.aet();
    }

    private void a(Wf wf2, FairySoul fairySoul) {
        int n2 = 255 - (int)Math.ceil(fairySoul.getY());
        double d2 = (float)db.minecraft.kA().anc() + db.minecraft.UR().ake();
        double d3 = XG.x(-d2 * 0.2 - (double)XG.w(-d2 * 0.1));
        double d4 = -1.0 + d3;
        double d5 = (double)n2 + d4;
        aCN aCN2 = this.skyblockAddons.fairySoulWaypointColor;
        db.minecraft.UM().q(bnJ);
        wf2.a(7, Wf.a.POSITION_TEX_COLOR);
        wf2.A((double)fairySoul.getX() + 0.2, fairySoul.getY() + 1, (double)fairySoul.getZ() + 0.2).b(1.0, d5).B(aCN2.bqZ(), aCN2.bra(), aCN2.brb(), aCN2.getAlpha()).endVertex();
        wf2.A((double)fairySoul.getX() + 0.2, (double)(fairySoul.getY() + 1) + (double)n2, (double)fairySoul.getZ() + 0.2).b(1.0, d4).B(aCN2.bqZ(), aCN2.bra(), aCN2.brb(), aCN2.getAlpha()).endVertex();
        wf2.A((double)fairySoul.getX() + 0.8, (double)(fairySoul.getY() + 1) + (double)n2, (double)fairySoul.getZ() + 0.2).b(0.0, d4).B(aCN2.bqZ(), aCN2.bra(), aCN2.brb(), aCN2.getAlpha()).endVertex();
        wf2.A((double)fairySoul.getX() + 0.8, fairySoul.getY() + 1, (double)fairySoul.getZ() + 0.2).b(0.0, d5).B(aCN2.bqZ(), aCN2.bra(), aCN2.brb(), aCN2.getAlpha()).endVertex();
        wf2.A((double)fairySoul.getX() + 0.8, fairySoul.getY() + 1, (double)fairySoul.getZ() + 0.8).b(1.0, d5).B(aCN2.bqZ(), aCN2.bra(), aCN2.brb(), aCN2.getAlpha()).endVertex();
        wf2.A((double)fairySoul.getX() + 0.8, (double)(fairySoul.getY() + 1) + (double)n2, (double)fairySoul.getZ() + 0.8).b(1.0, d4).B(aCN2.bqZ(), aCN2.bra(), aCN2.brb(), aCN2.getAlpha()).endVertex();
        wf2.A((double)fairySoul.getX() + 0.2, (double)(fairySoul.getY() + 1) + (double)n2, (double)fairySoul.getZ() + 0.8).b(0.0, d4).B(aCN2.bqZ(), aCN2.bra(), aCN2.brb(), aCN2.getAlpha()).endVertex();
        wf2.A((double)fairySoul.getX() + 0.2, fairySoul.getY() + 1, (double)fairySoul.getZ() + 0.8).b(0.0, d5).B(aCN2.bqZ(), aCN2.bra(), aCN2.brb(), aCN2.getAlpha()).endVertex();
        wf2.A((double)fairySoul.getX() + 0.8, fairySoul.getY() + 1, (double)fairySoul.getZ() + 0.2).b(1.0, d5).B(aCN2.bqZ(), aCN2.bra(), aCN2.brb(), aCN2.getAlpha()).endVertex();
        wf2.A((double)fairySoul.getX() + 0.8, (double)(fairySoul.getY() + 1) + (double)n2, (double)fairySoul.getZ() + 0.2).b(1.0, d4).B(aCN2.bqZ(), aCN2.bra(), aCN2.brb(), aCN2.getAlpha()).endVertex();
        wf2.A((double)fairySoul.getX() + 0.8, (double)(fairySoul.getY() + 1) + (double)n2, (double)fairySoul.getZ() + 0.8).b(0.0, d4).B(aCN2.bqZ(), aCN2.bra(), aCN2.brb(), aCN2.getAlpha()).endVertex();
        wf2.A((double)fairySoul.getX() + 0.8, fairySoul.getY() + 1, (double)fairySoul.getZ() + 0.8).b(0.0, d5).B(aCN2.bqZ(), aCN2.bra(), aCN2.brb(), aCN2.getAlpha()).endVertex();
        wf2.A((double)fairySoul.getX() + 0.2, fairySoul.getY() + 1, (double)fairySoul.getZ() + 0.8).b(1.0, d5).B(aCN2.bqZ(), aCN2.bra(), aCN2.brb(), aCN2.getAlpha()).endVertex();
        wf2.A((double)fairySoul.getX() + 0.2, (double)(fairySoul.getY() + 1) + (double)n2, (double)fairySoul.getZ() + 0.8).b(1.0, d4).B(aCN2.bqZ(), aCN2.bra(), aCN2.brb(), aCN2.getAlpha()).endVertex();
        wf2.A((double)fairySoul.getX() + 0.2, (double)(fairySoul.getY() + 1) + (double)n2, (double)fairySoul.getZ() + 0.2).b(0.0, d4).B(aCN2.bqZ(), aCN2.bra(), aCN2.brb(), aCN2.getAlpha()).endVertex();
        wf2.A((double)fairySoul.getX() + 0.2, fairySoul.getY() + 1, (double)fairySoul.getZ() + 0.2).b(0.0, d5).B(aCN2.bqZ(), aCN2.bra(), aCN2.brb(), aCN2.getAlpha()).endVertex();
        wf2.RH();
    }

    private void b(Wf wf2, FairySoul fairySoul) {
        aCN aCN2 = this.skyblockAddons.fairySoulWaypointColor;
        ass ass2 = new ass(fairySoul.getX(), fairySoul.getY(), fairySoul.getZ(), fairySoul.getX() + 1, fairySoul.getY() + 1, fairySoul.getZ() + 1).W(0.002f, 0.002f, 0.002f);
        wf2.a(7, Wf.a.POSITION_COLOR);
        wf2.A(ass2.maxX, ass2.minY, ass2.maxZ).B(aCN2.bqZ(), aCN2.bra(), aCN2.brb(), aCN2.getAlpha()).endVertex();
        wf2.A(ass2.maxX, ass2.maxY, ass2.maxZ).B(aCN2.bqZ(), aCN2.bra(), aCN2.brb(), aCN2.getAlpha()).endVertex();
        wf2.A(ass2.minX, ass2.maxY, ass2.maxZ).B(aCN2.bqZ(), aCN2.bra(), aCN2.brb(), aCN2.getAlpha()).endVertex();
        wf2.A(ass2.minX, ass2.minY, ass2.maxZ).B(aCN2.bqZ(), aCN2.bra(), aCN2.brb(), aCN2.getAlpha()).endVertex();
        wf2.A(ass2.minX, ass2.minY, ass2.minZ).B(aCN2.bqZ(), aCN2.bra(), aCN2.brb(), aCN2.getAlpha()).endVertex();
        wf2.A(ass2.minX, ass2.maxY, ass2.minZ).B(aCN2.bqZ(), aCN2.bra(), aCN2.brb(), aCN2.getAlpha()).endVertex();
        wf2.A(ass2.maxX, ass2.maxY, ass2.minZ).B(aCN2.bqZ(), aCN2.bra(), aCN2.brb(), aCN2.getAlpha()).endVertex();
        wf2.A(ass2.maxX, ass2.minY, ass2.minZ).B(aCN2.bqZ(), aCN2.bra(), aCN2.brb(), aCN2.getAlpha()).endVertex();
        wf2.A(ass2.minX, ass2.maxY, ass2.minZ).B(aCN2.bqZ(), aCN2.bra(), aCN2.brb(), aCN2.getAlpha()).endVertex();
        wf2.A(ass2.minX, ass2.maxY, ass2.maxZ).B(aCN2.bqZ(), aCN2.bra(), aCN2.brb(), aCN2.getAlpha()).endVertex();
        wf2.A(ass2.maxX, ass2.maxY, ass2.maxZ).B(aCN2.bqZ(), aCN2.bra(), aCN2.brb(), aCN2.getAlpha()).endVertex();
        wf2.A(ass2.maxX, ass2.maxY, ass2.minZ).B(aCN2.bqZ(), aCN2.bra(), aCN2.brb(), aCN2.getAlpha()).endVertex();
        wf2.A(ass2.minX, ass2.minY, ass2.maxZ).B(aCN2.bqZ(), aCN2.bra(), aCN2.brb(), aCN2.getAlpha()).endVertex();
        wf2.A(ass2.minX, ass2.minY, ass2.minZ).B(aCN2.bqZ(), aCN2.bra(), aCN2.brb(), aCN2.getAlpha()).endVertex();
        wf2.A(ass2.maxX, ass2.minY, ass2.minZ).B(aCN2.bqZ(), aCN2.bra(), aCN2.brb(), aCN2.getAlpha()).endVertex();
        wf2.A(ass2.maxX, ass2.minY, ass2.maxZ).B(aCN2.bqZ(), aCN2.bra(), aCN2.brb(), aCN2.getAlpha()).endVertex();
        wf2.A(ass2.maxX, ass2.minY, ass2.maxZ).B(aCN2.bqZ(), aCN2.bra(), aCN2.brb(), aCN2.getAlpha()).endVertex();
        wf2.A(ass2.maxX, ass2.minY, ass2.minZ).B(aCN2.bqZ(), aCN2.bra(), aCN2.brb(), aCN2.getAlpha()).endVertex();
        wf2.A(ass2.maxX, ass2.maxY, ass2.minZ).B(aCN2.bqZ(), aCN2.bra(), aCN2.brb(), aCN2.getAlpha()).endVertex();
        wf2.A(ass2.maxX, ass2.maxY, ass2.maxZ).B(aCN2.bqZ(), aCN2.bra(), aCN2.brb(), aCN2.getAlpha()).endVertex();
        wf2.A(ass2.minX, ass2.minY, ass2.minZ).B(aCN2.bqZ(), aCN2.bra(), aCN2.brb(), aCN2.getAlpha()).endVertex();
        wf2.A(ass2.minX, ass2.minY, ass2.maxZ).B(aCN2.bqZ(), aCN2.bra(), aCN2.brb(), aCN2.getAlpha()).endVertex();
        wf2.A(ass2.minX, ass2.maxY, ass2.maxZ).B(aCN2.bqZ(), aCN2.bra(), aCN2.brb(), aCN2.getAlpha()).endVertex();
        wf2.A(ass2.minX, ass2.maxY, ass2.minZ).B(aCN2.bqZ(), aCN2.bra(), aCN2.brb(), aCN2.getAlpha()).endVertex();
        wf2.RH();
    }

    public void aTR() {
        t.c(bHO, new I(this));
    }

    public void aTS() {
        InputStream inputStream = x.getResourceAsStream(bHP);
        if (inputStream != null) {
            try (BufferedReader bufferedReader = x.j(inputStream);){
                this.bHS = (Map)db.iQ.fromJson((Reader)bufferedReader, new K(this).getType());
            }
            catch (Exception exception) {
                LOGGER.error("An error occurred while trying to load the fairy souls file!", (Throwable)exception);
            }
        } else {
            LOGGER.error("Unable to load the fairy souls file!");
        }
    }

    public void iO(String string) {
        this.aTP();
        aoC aoC2 = this.aTO();
        Map<asw, List<FairySoul>> map = aoC2.iq(string);
        if (map == null) {
            map = new HashMap<asw, List<FairySoul>>();
            aoC2.aRD().put(string, map);
        }
        int n2 = 0;
        int n3 = 0;
        for (Map.Entry<asw, List<FairySoul>> entry : map.entrySet()) {
            ++n2;
            n3 += entry.getValue().size();
            this.a(entry.getKey(), entry.getValue());
        }
        LOGGER.info(String.format(Locale.ROOT, "[FairySoulWaypoints] Loaded %d obtained fairy souls from %d different locations on profile \"%s\".", n3, n2, string));
        this.save();
    }

    public asw g(asw asw2) {
        asw asw3;
        if (asw2 == null || asw2.equals((Object)asw.NONE)) {
            if (this.bHT != null && !asw.isGuesting()) {
                return this.bHT;
            }
            return null;
        }
        switch (asw2) {
            case THE_BARN: 
            case MUSHROOM_DESERT: 
            case DESERT_SETTLEMENT: 
            case OASIS: 
            case TREASURE_HUNTER_CAMP: 
            case MUSHROOM_GORGE: 
            case GLOWING_MUSHROOM_CAVE: 
            case OVERGROWN_MUSHROOM_CAVE: 
            case JAKES_HOUSE: 
            case DESERT_MOUNTAINS: 
            case SHEPHERDS_KEEP: 
            case TRAPPERS_DEN: {
                asw3 = asw.THE_BARN;
                break;
            }
            case VILLAGE: 
            case ARCHERY_RANGE: 
            case AUCTION_HOUSE: 
            case BAZAAR: 
            case BANK: 
            case BLACKSMITH: 
            case CANVAS_ROOM: 
            case COAL_MINE: 
            case COLOSSEUM: 
            case COLOSSEUM_ARENA: 
            case COMMUNITY_CENTER: 
            case DUEL_ZONE: 
            case FARM: 
            case FARMHOUSE: 
            case FASHION_SHOP: 
            case FISHERMANS_HUT: 
            case FLOWER_HOUSE: 
            case FOREST: 
            case GRAVEYARD: 
            case HEXATORUM: 
            case UNINCORPORATED: 
            case LIBRARY: 
            case MOUNTAIN: 
            case MUSEUM: 
            case PLAYER_MUSEUM: 
            case REGALIA_ROOM: 
            case RUINS: 
            case SHENS_AUCTION: 
            case TAVERN: 
            case WILDERNESS: 
            case WIZARD_TOWER: 
            case THAUMATURGIST: 
            case WEAPONSMITH: 
            case ARTISTS_ABODE: {
                asw3 = asw.VILLAGE;
                break;
            }
            case BIRCH_PARK: 
            case SPRUCE_WOODS: 
            case SAVANNA_WOODLAND: 
            case DARK_THICKET: 
            case JUNGLE_ISLAND: 
            case MELODYS_PLATEAU: {
                asw3 = asw.BIRCH_PARK;
                break;
            }
            case DEEP_CAVERNS: 
            case GUNPOWDER_MINES: 
            case LAPIS_QUARRY: 
            case PIGMAN_DEN: 
            case SLIMEHILL: 
            case DIAMOND_RESERVE: 
            case OBSIDIAN_SANCTUARY: {
                asw3 = asw.DEEP_CAVERNS;
                break;
            }
            case SPIDERS_DEN: 
            case ARACHNES_BURROW: 
            case ARACHNES_SANCTUARY: 
            case GRANDMAS_HOUSE: 
            case GRAVEL_MINE: 
            case SPIDER_MOUND: 
            case ARCHAEOLOGISTS_CAMP: {
                asw3 = asw.SPIDERS_DEN;
                break;
            }
            case THE_END: 
            case DRAGONS_NEST: 
            case VOID_SEPULTURE: 
            case VOID_SLATE: 
            case ZEALOT_BRUISER_HIDEOUT: {
                asw3 = asw.THE_END;
                break;
            }
            case THE_LIFT: 
            case THE_FORGE: 
            case FORGE_BASIN: 
            case PALACE_BRIDGE: 
            case ROYAL_PALACE: 
            case ARISTOCRAT_PASSAGE: 
            case HANGING_COURT: 
            case DIVANS_GATEWAY: 
            case FAR_RESERVE: 
            case GOBLIN_BURROWS: 
            case MINERS_GUILD: 
            case GREAT_ICE_WALL: 
            case THE_MIST: 
            case C_AND_C_MINECARTS_CO: 
            case GRAND_LIBRARY: 
            case BARRACKS_OF_HEROES: 
            case DWARVEN_VILLAGE: 
            case DWARVEN_TAVERN: 
            case ROYAL_QUARTERS: 
            case LAVA_SPRINGS: 
            case CLIFFSIDE_VEINS: 
            case RAMPARTS_QUARRY: 
            case UPPER_MINES: 
            case ROYAL_MINES: 
            case DWARVEN_MINES: 
            case GATES_TO_MINES: 
            case JUNGLE: 
            case JUNGLE_TEMPLE: 
            case MITHRIL_DEPOSITS: 
            case MINES_OF_DIVAN: 
            case GOBLIN_HOLDOUT: 
            case GOBLIN_QUEEN_DEN: 
            case PRECURSOR_REMNANTS: 
            case LOST_PRECURSOR_CITY: 
            case CRYSTAL_NUCLEUS: 
            case MAGMA_FIELDS: 
            case KHAZAD_DUM: 
            case FAIRY_GROTTO: 
            case DRAGONS_LAIR: {
                asw3 = asw.DWARVEN_MINES;
                break;
            }
            case CRIMSON_ISLE: 
            case STRONGHOLD: 
            case CRIMSON_FIELDS: 
            case BLAZING_VOLCANO: 
            case MYSTIC_MARSH: 
            case CRIMSON_COMMUNITY_CENTER: 
            case SCARLETON: 
            case SCARLETON_BLACKSMITH: 
            case SCARLETON_PLAZA: 
            case SCARLETON_BANK: 
            case SCARLETON_MINION_SHOP: 
            case SCARLETON_AUCTION_HOUSE: 
            case SCARLETON_BAZAAR: 
            case THRONE_ROOM: 
            case MAGE_COUNCIL: 
            case CATHEDRAL: 
            case THE_WASTELAND: 
            case IGRUPANS_HOUSE: 
            case IGRUPANS_CHICKEN_COOP: 
            case MAGE_OUTPOST: 
            case DOJO: 
            case DOJO_ARENA: 
            case DRAGONTAIL: 
            case DRAGONTAIL_TOWNSQUARE: 
            case DRAGONTAIL_BAZAAR: 
            case DRAGONTAIL_AUCTION_HOUSE: 
            case DRAGONTAIL_BANK: 
            case DRAGONTAIL_BLACKSMITH: 
            case MINION_SHOP: 
            case THE_BASTION: 
            case RUINS_OF_ASHFANG: 
            case BARBARIAN_OUTPOST: 
            case BURNING_DESERT: 
            case CHIEFS_HUT: 
            case FORGOTTEN_SKULL: 
            case THE_DUKEDOM: 
            case PLHLEGBLAST_POOL: 
            case MAGMA_CHAMBER: 
            case ODGERS_HUT: 
            case COURTYARD: 
            case SMOLDERING_TOMB: 
            case AURAS_LAB: {
                asw3 = asw.CRIMSON_ISLE;
                break;
            }
            case JERRY_POND: 
            case JERRYS_WORKSHOP: 
            case EINARYS_EMPORIUM: 
            case SHERRYS_SHOWROOM: 
            case SUNKEN_JERRY_POND: 
            case REFLECTIVE_POND: 
            case MOUNT_JERRY: 
            case GLACIAL_CAVE: 
            case HOT_SPRINGS: 
            case TERRYS_SHACK: 
            case GARYS_SHACK: {
                asw3 = asw.JERRYS_WORKSHOP;
                break;
            }
            default: {
                asw3 = null;
            }
        }
        if (asw3 != null) {
            this.bHT = asw3;
            return asw3;
        }
        return asw2;
    }

    public static void iP(String string) {
        if (bHQ == null || !bHQ.equals(string) && string != null) {
            db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons().aCX().gR(string);
        }
    }

    static /* synthetic */ Map a(FairySoulWaypoints fairySoulWaypoints, Map map) {
        fairySoulWaypoints.bHS = map;
        return fairySoulWaypoints.bHS;
    }

    @aBP
    public static class FairySoul {
        @aBP
        private final int x;
        @aBP
        private final int y;
        @aBP
        private final int z;

        public FairySoul(int n2, int n3, int n4) {
            this.x = n2;
            this.y = n3;
            this.z = n4;
        }

        public int getX() {
            return this.x;
        }

        public int getY() {
            return this.y;
        }

        public int getZ() {
            return this.z;
        }
    }
}

