/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import net.badlion.a.LC;
import net.badlion.a.YN;
import net.badlion.a.Ze;
import net.badlion.a.Zh;
import net.badlion.a.Zj;
import net.badlion.a.Zl;
import net.badlion.a.Zr;
import net.badlion.a.aBP;
import net.badlion.a.afk;
import net.badlion.a.afl;
import net.badlion.a.aiK;
import net.badlion.a.aiM;
import net.badlion.a.aiP;
import net.badlion.a.ais;
import net.badlion.a.alo;
import net.badlion.a.asu;
import org.apache.commons.lang3.mutable.MutableBoolean;

public class afj
extends aiP {
    @aBP
    @aiM
    private List<afl> overrides = new ArrayList<afl>();
    @aBP
    @aiM
    private MutableBoolean makeHypermaxBold = new MutableBoolean(true);
    @aBP
    @aiM
    private MutableBoolean affectUltimateEnchants = new MutableBoolean(false);
    private transient List<afk> baZ = new ArrayList<afk>();

    @Override
    public YN<?, ?> B(Runnable runnable) {
        ais ais2 = aiP.getSkyblockAddons();
        alo alo2 = new alo((YN)new Zh(LC.b("Custom Enchant Colors", new Object[0]), ais2.useCustomEnchantColors, mutableBoolean -> runnable.run()), this.aDV(), runnable).b(ais2.useCustomEnchantColors.isTrue(), new Zj(LC.b("Normal Enchant Color", new Object[0]), ais2.globalColor).aoK(), new Zj(LC.b("Max Enchant Color", new Object[0]), ais2.globalMaxColor).aoK(), new Zj(LC.b("HyperMax Enchant Color", new Object[0]), ais2.globalHyperMaxColor).aoK(), new Zh(LC.b("Make HyperMax Bold", new Object[0]), this.makeHypermaxBold), new Zh(LC.b("Include Ultimate Enchants In Default Colors", new Object[0]), this.affectUltimateEnchants)).b(ais2.useCustomEnchantColors.isTrue(), LC.b("Add User Custom Color Override", new Object[0]), () -> {
            this.awW();
            runnable.run();
        });
        if (ais2.useCustomEnchantColors.isTrue()) {
            int n2 = 0;
            for (afl afl2 : this.overrides) {
                YN[] yNArray = new YN[1];
                yNArray[0] = new Zr(LC.b("Custom Enchant Name", new Object[0]), afl2.axj(), afl2::fN);
                alo2.b((YN<?, ?>)new alo((YN)new Zh(LC.b("Enchant Override - {0}", afl2.getName()), afl2.getEnabled()), this.gv("override-" + n2), runnable).b(new YN[]{new Ze<asu>(LC.b("Enchant", new Object[0]), afl2.awZ(), asu.values(), asu2 -> {
                    afl2.a((asu)((Object)asu2));
                    runnable.run();
                }, asu::getDisplayName)}).b(afl2.awZ() == asu.CUSTOM, yNArray).b(new Zl(LC.b("Max Level", new Object[0]), (iq2, f2) -> afl2.axg().setValue((int)f2), afl2.axg().floatValue(), 1.0f, 11.0f, 1.0f), new Zl(LC.b("HyperMax Level", new Object[0]), (iq2, f2) -> afl2.axh().setValue((int)f2), afl2.axh().floatValue(), 1.0f, 11.0f, 1.0f), new Zh(LC.b("Custom Default Color", new Object[0]), afl2.axd()), new Zj(LC.b("Default Color", new Object[0]), afl2.axa()), new Zh(LC.b("Custom Max Color", new Object[0]), afl2.axe()), new Zj(LC.b("Max Color", new Object[0]), afl2.axb()), new Zh(LC.b("Custom HyperMax Color", new Object[0]), afl2.axf()), new Zj(LC.b("HyperMax Color", new Object[0]), afl2.axc()), new Zh(LC.b("Make HyperMax Bold", new Object[0]), afl2.axi())).c(LC.b("Delete Override", new Object[0]), () -> {
                    this.overrides.remove(afl2);
                    runnable.run();
                }));
                ++n2;
            }
        }
        return alo2;
    }

    private void awW() {
        this.overrides.add(new afl(asu.EFFICIENCY));
    }

    public List<afk> awX() {
        return this.baZ;
    }

    @aiK(aDT=100)
    private void awY() {
        ais ais2 = aiP.getSkyblockAddons();
        ArrayList<afk> arrayList = new ArrayList<afk>();
        HashSet<asu> hashSet = new HashSet<asu>();
        HashSet<String> hashSet2 = new HashSet<String>();
        for (afl afl2 : this.overrides) {
            if (afl2.getEnabled().isFalse()) continue;
            if (afl2.awZ() == asu.CUSTOM) {
                if (hashSet2.contains(afl2.axj())) continue;
                hashSet2.add(afl2.axj());
            } else {
                if (hashSet.contains((Object)afl2.awZ())) continue;
                hashSet.add(afl2.awZ());
            }
            arrayList.add(new afk(afl2.awZ(), afl2.axj(), afl2.axd().isTrue() ? afl2.axa() : ais2.globalColor, afl2.axe().isTrue() ? afl2.axb() : ais2.globalMaxColor, afl2.axf().isTrue() ? afl2.axc() : ais2.globalHyperMaxColor, afl2.axg().intValue(), afl2.axh().intValue(), afl2.axi().isTrue()));
        }
        for (asu asu2 : asu.values()) {
            if (asu2 == asu.CUSTOM || hashSet.contains((Object)asu2) || this.affectUltimateEnchants.isFalse() && asu2.isUltimate()) continue;
            arrayList.add(new afk(asu2, "", ais2.globalColor, ais2.globalMaxColor, ais2.globalHyperMaxColor, asu2.getMaxLevel(), asu2.getHypermaxLevel(), this.makeHypermaxBold.isTrue()));
        }
        this.baZ = arrayList;
    }
}

