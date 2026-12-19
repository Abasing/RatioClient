/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package net.badlion.a;

import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import net.badlion.a.aBN;
import net.badlion.a.agC;
import net.badlion.a.agS;
import net.badlion.a.agT;
import net.badlion.a.agV;
import net.badlion.a.age;
import net.badlion.a.ahC;
import net.badlion.a.ahH;
import net.badlion.a.aii;
import net.badlion.a.aik;
import net.badlion.a.ail;
import net.badlion.a.db;
import net.badlion.clientcommon.type.cosmetics.response.g;
import net.badlion.clientcommon.util.Pair;
import org.jetbrains.annotations.NotNull;

@aBN
public class aif {
    private final List<aii> playerUpdates = new LinkedList<aii>();
    private final Map<String, ail> jumpFrames = new HashMap<String, ail>();
    private final Map<String, aik> effectFrames = new HashMap<String, aik>();
    private final Set<Long> pauses = new HashSet<Long>();

    public void a(g g2) {
        this.playerUpdates.add(new aii(System.currentTimeMillis() - db.getInstance().fC().ayz(), g2));
    }

    public void p(Map<String, ahH> map) {
        for (Map.Entry<String, ahH> entry : map.entrySet()) {
            ahH ahH2 = entry.getValue();
            String string = entry.getKey();
            for (ahC ahC2 : ahH2.aBm()) {
                this.jumpFrames.put(string, new ail(ahC2.getTime(), ahC2.getTarget()));
            }
            for (Pair pair : ahH2.aBl()) {
                agS agS2 = ((agT)pair.getA()).aAB();
                this.effectFrames.put(string, new aik(agS2.getClassName(), agS2.start.longValue(), agS2.end.longValue(), agS2.getEffectSettings()));
            }
        }
    }

    public void d(@NotNull age age2) {
        agC agC2;
        for (Map.Entry<String, aik> entry : this.effectFrames.entrySet()) {
            agS agS2;
            agC2 = age2.gc(entry.getKey());
            if (agC2 == null || (agS2 = entry.getValue().aAB()) == null) continue;
            agV.a(entry.getValue().aAB(), agC2);
        }
        for (Map.Entry<String, Object> entry : this.jumpFrames.entrySet()) {
            agC2 = age2.gc(entry.getKey());
            if (agC2 == null) continue;
            agC2.a(((ail)entry.getValue()).aCl());
        }
    }

    public List<aii> aCh() {
        return this.playerUpdates;
    }

    public Collection<Long> aCi() {
        return this.pauses;
    }
}

