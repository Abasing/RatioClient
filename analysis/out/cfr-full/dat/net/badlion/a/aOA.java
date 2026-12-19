/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.Reader;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import net.badlion.a.aiG;
import net.badlion.a.aiP;
import net.badlion.a.ais;
import net.badlion.a.aoB;
import net.badlion.a.aoz;
import net.badlion.a.asF;
import net.badlion.a.db;
import net.badlion.a.eO;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.fishing.FishingData;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.fishing.c;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.u;
import net.badlion.clientcommon.util.x;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class aoA
extends aiP {
    private static final Logger LOGGER = LogManager.getLogger(aoA.class);
    private static final String bEp = "blc/skyblock/seaCreatures2.json";
    private final Set<String> bEq = new HashSet<String>();
    private final Set<String> bEr = new HashSet<String>();
    private final List<aoz> bEs = new ArrayList<aoz>();

    public void aRB() {
        InputStream inputStream = x.getResourceAsStream(bEp);
        if (inputStream != null) {
            try (BufferedReader bufferedReader = x.j(inputStream);){
                Map map = (Map)db.iR.fromJson((Reader)bufferedReader, new aoB(this).getType());
                for (Map.Entry object : map.entrySet()) {
                    FishingData.Event event = (FishingData.Event)((Object)object.getKey());
                    for (Map.Entry entry : ((Map)object.getValue()).entrySet()) {
                        ((aoz)entry.getValue()).setId((String)entry.getKey());
                        this.bEs.add((aoz)entry.getValue());
                        event.getSeaCreatures().add((aoz)entry.getValue());
                    }
                }
                for (aoz aoz2 : this.bEs) {
                    this.bEq.add(aoz2.aRA());
                    if (aoz2.getRarity() != asF.LEGENDARY) continue;
                    this.bEr.add(aoz2.aRA());
                }
            }
            catch (Exception exception) {
                LOGGER.error("An error occurred while trying to load the sea creatures file!", (Throwable)exception);
            }
        } else {
            LOGGER.error("Unable to load the sea creatures file!");
        }
    }

    public aoz ip(String string) {
        return this.bEs.stream().filter(aoz2 -> aoz2.aRA().equalsIgnoreCase(string)).findFirst().orElse(null);
    }

    @aiG
    private void f(eO eO2) {
        String string = eO2.kE().ajo();
        if (this.bEq.contains(string)) {
            aoz aoz2;
            c.a a2;
            ++ais.bhq.aFe().seaCreaturesKilled;
            ais.bhq.save();
            if (aiP.getSkyblockAddons().legendarySeaCreatureWarning.isTrue() && this.bEr.contains(string)) {
                db.minecraft.UP().b("random.orb", 1.0f, 0.5f);
                ais.bha.a(u.a.LEGENDARY_SEA_CREATURE_WARNING, System.currentTimeMillis());
            }
            if ((a2 = ais.bhK.aOh()) != null) {
                a2.fI(a2.aOn() + 1);
            }
            if ((aoz2 = this.ip(string)) != null) {
                ais.bhK.c(aoz2);
            }
        }
    }
}

