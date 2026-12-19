/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.jetbrains.annotations.NotNull
 */
package net.badlion.clientcommon.type.cosmetics.response;

import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import net.badlion.a.aBN;
import net.badlion.a.aCU;
import net.badlion.a.aDo;
import net.badlion.a.aNH;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.jetbrains.annotations.NotNull;

@aBN
public class a {
    private static final Logger LOGGER = LogManager.getLogger(a.class);
    private final List<aCU> cosmetics = new ArrayList<aCU>();
    private final transient AtomicBoolean needsUpdate = new AtomicBoolean(true);
    private transient aDo userCosmetics;
    private transient Map<aNH, List<aCU>> ownedCosmeticCache;

    public void gt() {
        LOGGER.info("Updating active cosmetics list...");
        this.ownedCosmeticCache = new EnumMap<aNH, List<aCU>>(aNH.class);
        ArrayList<aCU> arrayList = new ArrayList<aCU>();
        for (aCU aCU2 : this.cosmetics) {
            List list = this.ownedCosmeticCache.computeIfAbsent(aCU2.brv(), aNH2 -> new ArrayList());
            list.add(aCU2);
            if (!aCU2.isActive()) continue;
            arrayList.add(aCU2);
        }
        this.userCosmetics = new aDo(arrayList);
        this.needsUpdate.set(false);
    }

    public List<aCU> buK() {
        return this.cosmetics;
    }

    public void ht(boolean bl2) {
        this.needsUpdate.set(bl2);
    }

    public aDo bwP() {
        if (this.needsUpdate.get()) {
            this.gt();
        }
        return this.userCosmetics;
    }

    @NotNull
    public List<aCU> i(aNH aNH2) {
        List<aCU> list;
        if (this.needsUpdate.get()) {
            this.gt();
        }
        return (list = this.ownedCosmeticCache.get((Object)aNH2)) != null ? list : Collections.emptyList();
    }
}

