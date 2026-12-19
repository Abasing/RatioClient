/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 */
package net.badlion.a;

import com.google.common.collect.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.badlion.a.aiG;
import net.badlion.a.ais;
import net.badlion.a.ajZ;
import net.badlion.a.aka;
import net.badlion.a.akw;
import net.badlion.a.aky;
import net.badlion.a.akz;
import net.badlion.a.amR;
import net.badlion.a.anJ;
import net.badlion.a.asA;

public class akx {
    private static final List<aky> brL = Lists.newArrayList((Object[])new aky[]{aky.PROTECTOR, aky.SUPERIOR, aky.WISE});
    private transient boolean brM = false;
    private transient long brN = -1L;
    private transient int brO = 0;
    private transient Map<Long, List<amR>> brP = new HashMap<Long, List<amR>>();
    @aiG
    private final ajZ.a brQ = new ajZ.a().aHW().b(Pattern.compile(". You placed a Summoning Eye! \\(\\d/8\\)")).a((aka aka2, Matcher matcher) -> ++this.brO);
    @aiG
    private final ajZ.a brR = new ajZ.a().aHW().b(Pattern.compile("You recovered a Summoning Eye!")).a((aka aka2, Matcher matcher) -> --this.brO);
    @aiG
    private final ajZ.a brS = new ajZ.a().aHW().b(Pattern.compile("\u262c The (?<dragonType>[A-Za-z ]+) Dragon has spawned!")).a((aka aka2, Matcher matcher) -> {
        if (this.brO > 0) {
            String string = matcher.group("dragonType");
            this.brM = true;
            akw akw2 = ais.bhq.aFe().dragonTracker;
            aky aky2 = aky.fromName(string);
            if (aky2 != null) {
                if (akw2.aIA().size() == 3) {
                    akw2.aIA().remove(0);
                }
                akw2.aIA().add(aky2);
            }
            for (akz akz2 : akz.values()) {
                int n2 = 0;
                Map<akz, Integer> map = ais.bhq.aFe().dragonTracker.aIB();
                if (map.containsKey((Object)akz2)) {
                    n2 = map.get((Object)akz2);
                }
                akw2.aIB().put(akz2, n2 + 1);
            }
            if (aky2 == aky.SUPERIOR) {
                akw2.aIB().put(akz.SUPERIOR, 0);
            }
            akw2.fu(akw2.aIC() + this.brO);
            this.brO = 0;
            ais.bhq.save();
        }
    });
    @aiG
    private final ajZ.a brT = new ajZ.a().aHW().b(Pattern.compile(" *[A-Z]* DRAGON DOWN!")).a((aka aka2, Matcher matcher) -> {
        if (!this.brM) {
            return;
        }
        this.brN = System.currentTimeMillis();
        this.brM = false;
    });

    public int a(akz akz2) {
        Map<akz, Integer> map = ais.bhq.aFe().dragonTracker.aIB();
        if (map.containsKey((Object)akz2)) {
            return map.get((Object)akz2);
        }
        return 0;
    }

    public List<aky> aIA() {
        return ais.bhq.aFe().dragonTracker.aIA();
    }

    public void ac(List<amR> list) {
        this.brP.entrySet().removeIf(entry -> System.currentTimeMillis() - (Long)entry.getKey() > 1000L);
        this.brP.put(System.currentTimeMillis(), list);
        if (this.brN == -1L || System.currentTimeMillis() - this.brN > 60000L) {
            return;
        }
        for (List<amR> list2 : this.brP.values()) {
            for (amR amR2 : list2) {
                String string;
                if (amR2.aOy() < 1) continue;
                akw akw2 = ais.bhq.aFe().dragonTracker;
                switch (string = amR2.aOx() == null ? "" : asA.s(amR2.aOx())) {
                    case "ASPECT_OF_THE_DRAGON": {
                        akw2.aIB().put(akz.ASPECT_OF_THE_DRAGONS, 0);
                        ais.bhq.save();
                        break;
                    }
                    case "PET": {
                        anJ anJ2 = asA.t(amR2.aOx());
                        if (anJ2 == null || !"ENDER_DRAGON".equals(anJ2.getType())) break;
                        akw2.aIB().put(akz.ENDER_DRAGON_PET, 0);
                        ais.bhq.save();
                        break;
                    }
                }
            }
        }
        this.brP.clear();
    }

    public void reset() {
        this.brO = 0;
        this.brM = false;
        this.brN = -1L;
    }

    public static List<aky> aID() {
        return brL;
    }
}

