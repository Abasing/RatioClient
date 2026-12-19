/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Function
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import com.google.common.base.Function;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import net.badlion.a.LC;
import net.badlion.a.UP;
import net.badlion.a.Yc;
import net.badlion.a.Yr;
import net.badlion.a.aBN;
import net.badlion.a.aCW;
import net.badlion.a.aNH;
import net.badlion.a.aNM;
import net.badlion.a.aNS;
import net.badlion.a.dT;
import net.badlion.a.db;
import net.badlion.a.gm;
import net.badlion.a.gn;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

@aBN
public class dU {
    private static final Logger LOGGER = LogManager.getLogger(dU.class);
    private final Map<dT, gm> petEmoteToKeybind = new HashMap<dT, gm>();

    public void registerKeybinds(Yr yr2) {
        for (Map.Entry<aCW, aNM> entry2 : db.getInstance().eY().bsD().entrySet()) {
            List<aNS> list;
            aCW aCW2 = entry2.getKey();
            aNM aNM2 = entry2.getValue();
            if (aCW2.brv() != aNH.PET || (list = aNM2.bHB().bId()) == null || list.isEmpty()) continue;
            for (aNS aNS2 : list) {
                this.petEmoteToKeybind.computeIfAbsent(new dT(aCW2.bru(), aNS2.getDisplayName()), dT2 -> new gm());
            }
        }
        LOGGER.info("Pet Emote Settings registered {} keybinds", (Object)this.petEmoteToKeybind.size());
        yr2.f(this.petEmoteToKeybind.entrySet().stream().map(entry -> new gn(LC.b("Pet Emote", new Object[0]), ((dT)entry.getKey()).jx(), (gm)entry.getValue(), (Function<Boolean, Boolean>)((Function)bl2 -> {
            UP uP2 = db.minecraft.UP();
            Yc yc2 = db.minecraft.kA();
            if (bl2.booleanValue() && uP2 != null && yc2 != null) {
                uP2.Zr().lx(((dT)entry.getKey()).jx());
            }
            return false;
        }))).collect(Collectors.toList()));
    }

    public Map<dT, gm> jy() {
        return this.petEmoteToKeybind;
    }
}

