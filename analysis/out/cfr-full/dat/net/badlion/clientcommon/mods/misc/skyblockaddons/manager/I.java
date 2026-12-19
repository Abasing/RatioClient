/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package net.badlion.clientcommon.mods.misc.skyblockaddons.manager;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.badlion.a.LC;
import net.badlion.a.UP;
import net.badlion.a.Ve;
import net.badlion.a.Vg;
import net.badlion.a.WY;
import net.badlion.a.Xl;
import net.badlion.a.aiG;
import net.badlion.a.aiP;
import net.badlion.a.ais;
import net.badlion.a.ajZ;
import net.badlion.a.akh;
import net.badlion.a.db;
import net.badlion.a.fT;
import net.badlion.a.fo;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.u;
import net.badlion.clientcommon.util.ab;
import org.jetbrains.annotations.NotNull;

public class i
extends aiP {
    private static final Pattern bkj = Pattern.compile("(?:\u00a75\u00a7o)?\u00a78Cooldown: (?:\u00a7r)?\u00a7a(?<cooldown>[0-9]+)s(?:\u00a7r)?");
    private static final Pattern bkk = Pattern.compile("(?:\u00a75\u00a7o)?\u00a78([0-9]+) Second Cooldown(?:\u00a7r)?");
    public static final Pattern bkl = Pattern.compile("(?:\u00a75\u00a7o)?\u00a76Item Ability: ([A-Za-z ]+) \u00a7e\u00a7l[A-Z ]+(?:\u00a7r)?");
    private final Set<akh> bkm;
    private final Map<String, Long> bkn;
    private final transient List<Long> bko = new ArrayList<Long>();
    private final transient List<Long> bkp = new ArrayList<Long>();
    private transient long bkq = -1L;
    private transient long bkr = -1L;
    @aiG
    private final ajZ.a bks = new ajZ.a().aHW().a(() -> aiP.getSkyblockAddons().blockZapperBuilderRulerTimer.isTrue()).b(Pattern.compile("Zapped \\d+ blocks! UNDO")).aHW().a((aka2, matcher) -> {
        this.bko.add(System.currentTimeMillis());
        this.aEH();
        if (this.bko.size() == 20) {
            ais.bha.a(u.b.ITEM_FATIGUE, System.currentTimeMillis());
            Xl xl2 = ab.a(LC.b("Block zapper on cooldown! Go to hub and wait ~8s for it to be off cooldown.", new Object[0]), WY.RED);
            db.minecraft.UP().f(xl2);
            this.bkq = this.bko.get(0) + 480000L;
        }
    });
    @aiG
    private final ajZ.a bkt = new ajZ.a().aHW().a(() -> aiP.getSkyblockAddons().blockZapperBuilderRulerTimer.isTrue()).b(Pattern.compile("You removed \\d+ blocks?! UNDO")).aHW().a((aka2, matcher) -> {
        this.bkp.add(System.currentTimeMillis());
        this.aEH();
        if (this.bkp.size() == 20) {
            ais.bha.a(u.b.ITEM_FATIGUE, System.currentTimeMillis());
            Xl xl2 = ab.a(LC.b("Builders ruler on cooldown! Go to hub and wait ~8s for it to be off cooldown.", new Object[0]), WY.RED);
            db.minecraft.UP().f(xl2);
            this.bkr = this.bkp.get(0) + 120000L;
        }
    });

    public i() {
        this.bkm = new HashSet<akh>();
        this.bkn = new HashMap<String, Long>();
    }

    void B(@NotNull Vg vg2) {
        if (!vg2.isEmpty() && vg2.aaG()) {
            Ve ve2 = vg2.kC();
            String string = vg2.getDisplayName();
            int n2 = this.D(vg2);
            if (n2 != -1) {
                String string2 = this.E(vg2);
                akh akh2 = this.a(ve2, string);
                if (!ve2.aan() && string2 == null) {
                    return;
                }
                if (akh2 != null) {
                    if (akh2.aIl() == 1.0) {
                        akh2.aIj();
                    }
                } else {
                    this.bkm.add(new akh(ve2, string, n2));
                }
            }
        }
    }

    public void x(String string, int n2) {
        if (!this.bkn.containsKey(string)) {
            this.bkn.put(string, System.currentTimeMillis() + (long)n2 * 1000L);
        }
    }

    public void y(String string, int n2) {
        this.bkn.put(string, System.currentTimeMillis() + (long)n2 * 1000L);
    }

    public long gF(String string) {
        Long l2 = this.bkn.get(string);
        if (l2 == null) {
            return 0L;
        }
        long l3 = l2 - System.currentTimeMillis();
        if (l3 <= 0L) {
            this.bkn.remove(string);
            return 0L;
        }
        return l3;
    }

    public double C(Vg vg2) {
        if (vg2 != null) {
            Iterator<akh> iterator = this.bkm.iterator();
            while (iterator.hasNext()) {
                akh akh2 = iterator.next();
                double d2 = akh2.aIl();
                if (d2 == 1.0) {
                    iterator.remove();
                    continue;
                }
                if (!akh2.kC().a(vg2.kC()) || !akh2.aaF().equals(vg2.getDisplayName())) continue;
                return d2;
            }
        }
        return -1.0;
    }

    akh gG(String string) {
        Iterator<akh> iterator = this.bkm.iterator();
        while (iterator.hasNext()) {
            akh akh2 = iterator.next();
            double d2 = akh2.aIl();
            if (d2 == 1.0) {
                iterator.remove();
                continue;
            }
            if (!akh2.aaF().equals(string)) continue;
            return akh2;
        }
        return null;
    }

    private int D(Vg vg2) {
        for (String string : vg2.dB(false)) {
            Matcher matcher = bkj.matcher(string);
            if (matcher.find()) {
                try {
                    return Integer.parseInt(matcher.group("cooldown"));
                }
                catch (NumberFormatException numberFormatException) {
                    continue;
                }
            }
            matcher = bkk.matcher(string);
            if (!matcher.find()) continue;
            try {
                return Integer.parseInt(matcher.group(1));
            }
            catch (NumberFormatException numberFormatException) {
            }
        }
        return -1;
    }

    private String E(Vg vg2) {
        for (String string : vg2.dB(false)) {
            Matcher matcher = bkl.matcher(string);
            if (!matcher.find()) continue;
            try {
                return matcher.group(1);
            }
            catch (NumberFormatException numberFormatException) {
            }
        }
        return null;
    }

    private akh a(Ve ve2, String string) {
        for (akh akh2 : this.bkm) {
            if (!akh2.kC().a(ve2) || !akh2.aaF().equals(string)) continue;
            return akh2;
        }
        return null;
    }

    private void aEH() {
        long l2 = System.currentTimeMillis();
        while (!this.bko.isEmpty() && this.bko.get(0) < l2 - 480000L) {
            this.bko.remove(0);
        }
        while (!this.bkp.isEmpty() && this.bkp.get(0) < l2 - 120000L) {
            this.bkp.remove(0);
        }
    }

    @aiG
    private void b(fo fo2) {
        if (!fo2.lb()) {
            return;
        }
        if (db.getInstance().getActiveModProfile().getSkyblockAddons().blockZapperBuilderRulerTimer.isFalse()) {
            return;
        }
        if (this.bko.size() == 20) {
            this.bkq = System.currentTimeMillis() + 8000L;
        }
        if (this.bkp.size() == 20) {
            this.bkr = System.currentTimeMillis() + 8000L;
        }
        this.bko.clear();
        this.bkp.clear();
    }

    @aiG
    private void e(fT fT2) {
        Xl xl2;
        UP uP2;
        if (db.getInstance().getActiveModProfile().getSkyblockAddons().blockZapperBuilderRulerTimer.isFalse()) {
            return;
        }
        if (this.bkq != -1L && System.currentTimeMillis() > this.bkq) {
            this.bkq = -1L;
            uP2 = db.minecraft.UP();
            if (uP2 != null) {
                ais.bha.a(u.b.ITEM_NO_FATIGUE, System.currentTimeMillis());
                xl2 = ab.a(LC.b("Block zapper no longer on cooldown!", new Object[0]), WY.RED);
                uP2.f(xl2);
            }
        }
        if (this.bkr != -1L && System.currentTimeMillis() > this.bkr) {
            this.bkr = -1L;
            uP2 = db.minecraft.UP();
            if (uP2 != null) {
                ais.bha.a(u.b.ITEM_NO_FATIGUE, System.currentTimeMillis());
                xl2 = ab.a(LC.b("Builders ruler no longer on cooldown!", new Object[0]), WY.RED);
                uP2.f(xl2);
            }
        }
    }
}

