/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.clientcommon.mods.misc.skyblockaddons.manager;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.Reader;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.Semaphore;
import net.badlion.a.aBN;
import net.badlion.a.aBP;
import net.badlion.a.ais;
import net.badlion.a.akw;
import net.badlion.a.aoC;
import net.badlion.a.aoV;
import net.badlion.a.aqF;
import net.badlion.a.asl;
import net.badlion.a.db;
import net.badlion.clientcommon.util.x;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class PersistentValuesManager {
    private static final Logger LOGGER = LogManager.getLogger(PersistentValuesManager.class);
    private final File file;
    private a bls;
    private transient boolean blt;
    private transient Semaphore blu = new Semaphore(1);

    public PersistentValuesManager() {
        this.file = new File(db.minecraft.UE() + "/config", "skyblockaddons_persistent.cfg");
        this.load();
    }

    private void load() {
        if (this.file.isFile()) {
            a a2 = null;
            try (BufferedReader bufferedReader = x.w(this.file);){
                a2 = (a)db.iR.fromJson((Reader)bufferedReader, a.class);
            }
            catch (Exception exception) {
                LOGGER.error("Failed to load SkyblockAddons persistent values : " + exception.getMessage(), (Throwable)exception);
            }
            if (a2 == null) {
                a2 = new a();
            }
            this.bls = a2;
        } else {
            this.bls = new a();
        }
    }

    public void save() {
        if (!db.minecraft.isMainThread()) {
            db.jp.m(this::save);
            return;
        }
        if (!this.blu.tryAcquire()) {
            this.blt = true;
            return;
        }
        this.blt = false;
        String string = db.iR.toJson((Object)this.bls);
        db.jp.l(() -> {
            try {
                this.gK(string);
            }
            finally {
                this.blu.release();
            }
            db.jp.m(() -> {
                if (this.blt) {
                    this.save();
                }
            });
        });
    }

    public void aFd() {
        try {
            this.blu.acquire();
        }
        catch (InterruptedException interruptedException) {
            return;
        }
        this.blt = false;
        try {
            this.gK(db.iR.toJson((Object)this.bls));
        }
        finally {
            this.blu.release();
        }
    }

    private void gK(String string) {
        File file = this.file.getParentFile();
        if (!file.isDirectory() && !file.mkdirs()) {
            LOGGER.error("Failed to create SkyblockAddons persistent values directory : " + this.file.getAbsolutePath());
            return;
        }
        try (BufferedWriter bufferedWriter = x.v(this.file);){
            bufferedWriter.write(string);
        }
        catch (Exception exception) {
            LOGGER.error("Failed to save SkyblockAddons persistent values : " + exception.getMessage(), (Throwable)exception);
        }
    }

    public a aFe() {
        return this.bls;
    }

    @aBP
    @aBN
    public static class SkyblockProfileKey {
        private final UUID playerUUID;
        private final String profileName;

        public SkyblockProfileKey(UUID uUID, String string) {
            this.playerUUID = uUID;
            this.profileName = string;
        }

        private static SkyblockProfileKey getCurrentKey() {
            UUID uUID = db.minecraft.lT().getPlayerUUID();
            String string = ais.bhA.getProfileName();
            return new SkyblockProfileKey(uUID, string);
        }

        public boolean equals(Object object) {
            if (this == object) {
                return true;
            }
            if (!(object instanceof SkyblockProfileKey)) {
                return false;
            }
            SkyblockProfileKey skyblockProfileKey = (SkyblockProfileKey)object;
            return Objects.equals(this.playerUUID, skyblockProfileKey.playerUUID) && Objects.equals(this.profileName, skyblockProfileKey.profileName);
        }

        public int hashCode() {
            return Objects.hash(this.playerUUID, this.profileName);
        }
    }

    @aBN
    public static class a {
        public int kills;
        public int totalKills;
        public int summoningEyeCount;
        private Map<UUID, b> zealotKillsMap = new HashMap<UUID, b>();
        private final Map<SkyblockProfileKey, b> zealotKillsMapNew = new HashMap<SkyblockProfileKey, b>();
        private Map<SkyblockProfileKey, Map<asl, Integer>> essenceCounts = new HashMap<SkyblockProfileKey, Map<asl, Integer>>();
        public aoV slayerData = new aoV();
        public akw dragonTracker = new akw();
        public Map<UUID, aoC> skyblockSkillsToUUID = new HashMap<UUID, aoC>();
        public Map<String, Integer> swordKillsTracker = new HashMap<String, Integer>();
        public int oresMined = 0;
        public int seaCreaturesKilled = 0;
        public int greenJerryBoxes = 0;
        public int blueJerryBoxes = 0;
        public int purpleJerryBoxes = 0;
        public int goldenJerryBoxes = 0;
        public long lastJerryBoxTime = 0L;
        public Map<String, List<aqF>> storageGuiInventories = new HashMap<String, List<aqF>>();

        public aoC y(UUID uUID) {
            aoC aoC2 = this.skyblockSkillsToUUID.get(uUID);
            if (aoC2 == null) {
                aoC2 = new aoC();
                this.skyblockSkillsToUUID.put(uUID, aoC2);
            }
            return aoC2;
        }

        public aoC aFf() {
            return this.y(db.minecraft.lT().getPlayerUUID());
        }

        public b z(UUID uUID) {
            b b2 = this.zealotKillsMap.get(uUID);
            SkyblockProfileKey skyblockProfileKey = SkyblockProfileKey.getCurrentKey();
            if (b2 != null) {
                this.zealotKillsMapNew.put(skyblockProfileKey, b2);
                this.zealotKillsMap.clear();
            }
            return this.zealotKillsMapNew.get(skyblockProfileKey);
        }

        public void aFg() {
            this.zealotKillsMap.clear();
            this.zealotKillsMapNew.computeIfPresent(SkyblockProfileKey.getCurrentKey(), (skyblockProfileKey, b2) -> new b());
        }

        public void a(b b2) {
            this.zealotKillsMapNew.put(SkyblockProfileKey.getCurrentKey(), b2);
        }

        public Map<asl, Integer> aFh() {
            SkyblockProfileKey skyblockProfileKey2 = SkyblockProfileKey.getCurrentKey();
            if (this.essenceCounts == null) {
                this.essenceCounts = new HashMap<SkyblockProfileKey, Map<asl, Integer>>();
            }
            return this.essenceCounts.computeIfAbsent(skyblockProfileKey2, skyblockProfileKey -> new HashMap());
        }
    }

    @aBN
    public static class b {
        public int kills = 0;
        public int totalKills = 0;
        public int summoningEyeCount = 0;

        public b() {
        }

        public b(int n2, int n3, int n4) {
            this.kills = n2;
            this.totalKills = n3;
            this.summoningEyeCount = n4;
        }
    }
}

