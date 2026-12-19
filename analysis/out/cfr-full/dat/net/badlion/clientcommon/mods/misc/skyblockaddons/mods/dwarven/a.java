/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  org.apache.commons.lang3.mutable.MutableInt
 *  org.joml.Vector3dc
 */
package net.badlion.clientcommon.mods.misc.skyblockaddons.mods.dwarven;

import com.google.common.collect.Lists;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import net.badlion.a.LC;
import net.badlion.a.UI;
import net.badlion.a.UP;
import net.badlion.a.Vg;
import net.badlion.a.Vi;
import net.badlion.a.WY;
import net.badlion.a.Wn;
import net.badlion.a.Xl;
import net.badlion.a.Yv;
import net.badlion.a.aCN;
import net.badlion.a.ais;
import net.badlion.a.ait;
import net.badlion.a.aoE;
import net.badlion.a.asA;
import net.badlion.a.asp;
import net.badlion.a.ast;
import net.badlion.a.asw;
import net.badlion.a.db;
import net.badlion.a.fC;
import net.badlion.a.fT;
import net.badlion.a.l;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.mining.DwarvenMinesData;
import net.badlion.clientcommon.mods.misc.skyblockaddons.mods.dwarven.b;
import net.badlion.clientcommon.mods.misc.skyblockaddons.mods.dwarven.c;
import net.badlion.clientcommon.util.aF;
import net.badlion.clientcommon.util.ab;
import org.apache.commons.lang3.mutable.MutableInt;
import org.joml.Vector3dc;

public class a
extends ait {
    public static final ast[] bQW = new ast[]{ast.CONTROL_SWITCH, ast.FTX_3070, ast.ELECTRON_TRANSMITTER, ast.ROBOTRON_REFLECTOR, ast.SYNTHETIC_HEART, ast.SUPERLITE_MOTOR};
    private static final Map<ast, DwarvenMinesData.State> bQX = new b();
    private final transient MutableInt[] bHL = new MutableInt[6];
    private final transient List<ast> bQY = new ArrayList<ast>();
    private final transient List<ast> bQZ = new ArrayList<ast>();
    private transient ais bGf;
    private transient int adj;

    public a() {
        super("Automaton Parts Display", "", true, new Yv[0]);
        this.setShowInModslist(false);
        this.h(new net.badlion.a.b(l.MIDDLE_LEFT, 0.6594f, 0.375f, 265.0f, 165.0f, 1920, 1080));
        for (int i2 = 0; i2 < this.bHL.length; ++i2) {
            this.bHL[i2] = new MutableInt(-1);
        }
    }

    @Override
    public void init() {
        this.setDynamicallyEnabled();
        this.registerEvent(net.badlion.clientcommon.event.a.TICK_EVENT);
        super.init();
    }

    @Override
    public boolean isEnabled() {
        if (this.bGf == null) {
            this.bGf = this.getActiveModProfile().getSkyblockAddons();
        }
        if (db.getInstance().fD().isOpen() && asw.isOnSkyblock()) {
            return this.bGf.isEnabled() && this.bGf.showAutomatonParts.isTrue();
        }
        asw asw2 = asw.getCurrentLocation();
        return this.bGf.isEnabled() && asw2 != null && asw2.isCrystalHollows() && this.bGf.showAutomatonParts.isTrue();
    }

    @Override
    public void setDisabled() {
        ais ais2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        ais2.showAutomatonParts.setValue(false);
        super.setDisabled();
    }

    @Override
    public String aDP() {
        return LC.b("Show Automaton Parts", new Object[0]);
    }

    @Override
    public void onEvent(Event event) {
        if (!this.isEnabled()) {
            return;
        }
        if (event instanceof fC) {
            boolean bl2 = db.getInstance().fD().isOpen();
            this.aDY();
            int n2 = 3;
            int n3 = 0;
            Map<ast, DwarvenMinesData.State> map = bl2 ? bQX : aoE.aRT().aRR().aOV();
            boolean bl3 = false;
            for (Map.Entry<ast, DwarvenMinesData.State> entry : map.entrySet()) {
                ast ast2 = entry.getKey();
                DwarvenMinesData.State state = entry.getValue();
                if (state == DwarvenMinesData.State.COLLECTED) {
                    aoE.aRT().aRR().aOV().put(ast2, DwarvenMinesData.State.MISSING);
                    bl3 = true;
                }
                if (state != DwarvenMinesData.State.GIVEN && this.bQZ.contains((Object)ast2)) {
                    state = DwarvenMinesData.State.COLLECTED;
                }
                aCN aCN2 = state == DwarvenMinesData.State.COLLECTED ? WY.GREEN.getModColor() : (state == DwarvenMinesData.State.MISSING ? WY.RED.getModColor() : WY.GOLD.getModColor());
                db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
                int n4 = n2;
                ast.toItem(ast2).ifPresent(vg2 -> {
                    aF.glPushMatrix();
                    aF.glScaled(2.0, 2.0, 1.0);
                    aF.glTranslated(0.0, -4.5, 0.0);
                    this.a((Vg)vg2, 0, n4);
                    aF.glPopMatrix();
                });
                String string = state == DwarvenMinesData.State.COLLECTED ? "\u26a0 " : (state == DwarvenMinesData.State.MISSING ? (Object)((Object)WY.RED) + "\u2715 " : "\u2714 ");
                this.a(this.bHL[n3], 15.0f, (float)n2, string + ast2.getDisplayName(), aCN2);
                ++n3;
                n2 += 13;
            }
            this.aDZ();
            if (bl3) {
                ais.bhq.save();
            }
        } else if (event instanceof fT) {
            if (this.adj == 20) {
                for (ast ast3 : this.aXM()) {
                    if (this.d(ast3)) {
                        if (this.bQZ.contains((Object)ast3)) continue;
                        this.bQZ.add(ast3);
                        if (!this.bGf.showAutomatonPartsMessage.isTrue()) continue;
                        Xl xl2 = ab.a(ab.b("[Skyblock] ", WY.AQUA, 2), ab.mr("\u00a7e" + LC.b("{0} is now in your inventory!", ast3.getDisplayName())));
                        db.minecraft.UP().f(xl2);
                        continue;
                    }
                    this.bQZ.remove((Object)ast3);
                }
                this.adj = 0;
            }
            ++this.adj;
        }
    }

    public void jF(String string) {
        asw asw2 = asw.getCurrentLocation();
        if (asw2 == asw.LOST_PRECURSOR_CITY && string.startsWith("[NPC] Professor Robot: That's not one of the components I need")) {
            db.jp.a((Runnable)new c(this), 100L);
            return;
        }
        if (asw2 != null && asw2.isCrystalHollows() && string.contains("You've earned a Crystal Loot Bundle!")) {
            aoE.aRT().aRR().w(DwarvenMinesData.aOW());
            ais.bhq.save();
        }
    }

    private void aXL() {
        Enum illegalArgumentException;
        Object object;
        if (!this.bQY.isEmpty()) {
            this.bQY.clear();
        }
        Wn wn2 = db.minecraft.UT().aft();
        List<Xl> list = wn2.dn(9);
        for (Xl object22 : list) {
            if (object22 == null || !this.jG((String)(object = WY.getTextWithoutFormattingCodes(object22.ajo())))) continue;
            object = object.trim();
            try {
                illegalArgumentException = ast.valueOf(object.toUpperCase(Locale.ROOT).replace(" ", "_"));
                this.bQY.add((ast)illegalArgumentException);
            }
            catch (IllegalArgumentException illegalArgumentException2) {}
        }
        if (this.bQY.isEmpty()) {
            return;
        }
        ArrayList arrayList = Lists.newArrayList((Object[])((Object[])bQW.clone()));
        arrayList.removeAll(this.bQY);
        Iterator iterator = arrayList.iterator();
        while (iterator.hasNext()) {
            object = (ast)((Object)iterator.next());
            illegalArgumentException = aoE.aRT().aRR().aOV().get(object);
            if (illegalArgumentException == DwarvenMinesData.State.GIVEN) continue;
            aoE.aRT().aRR().aOV().put((ast)((Object)object), DwarvenMinesData.State.GIVEN);
            ais.bhq.save();
        }
        this.bQY.clear();
    }

    public void i(Vector3dc vector3dc) {
        List<UI> list = db.minecraft.kA().e(vector3dc.x() - 3.0, vector3dc.y() - 3.0, vector3dc.z() - 3.0, vector3dc.x() + 3.0, vector3dc.y() + 3.0, vector3dc.z() + 3.0);
        UI object = null;
        for (UI object2 : list) {
            String string;
            if (!object2.WL() || (string = WY.getTextWithoutFormattingCodes(object2.WN())) == null || !string.contains("Professor Robot")) continue;
            object = object2;
            break;
        }
        if (object == null) {
            return;
        }
        Vg vg2 = db.minecraft.UP().YD();
        if (vg2.isEmpty()) {
            return;
        }
        for (ast ast2 : this.aXN()) {
            String string = asA.ad(vg2);
            if (!ast2.getSkyblockID().equals(string)) continue;
            aoE.aRT().aRR().aOV().put(ast2, DwarvenMinesData.State.GIVEN);
            ais.bhq.save();
            break;
        }
    }

    private boolean jG(String string) {
        for (ast ast2 : bQW) {
            if (!string.toLowerCase(Locale.ROOT).contains(ast2.getDisplayName().toLowerCase(Locale.ROOT))) continue;
            return true;
        }
        return false;
    }

    private List<ast> aXM() {
        ArrayList<ast> arrayList = new ArrayList<ast>();
        for (Map.Entry<ast, DwarvenMinesData.State> entry : aoE.aRT().aRR().aOV().entrySet()) {
            if (entry.getValue() != DwarvenMinesData.State.MISSING) continue;
            arrayList.add(entry.getKey());
        }
        return arrayList;
    }

    private List<ast> aXN() {
        ArrayList<ast> arrayList = new ArrayList<ast>();
        for (Map.Entry<ast, DwarvenMinesData.State> entry : aoE.aRT().aRR().aOV().entrySet()) {
            if (entry.getValue() != DwarvenMinesData.State.COLLECTED) continue;
            arrayList.add(entry.getKey());
        }
        return arrayList;
    }

    private boolean d(ast ast2) {
        UP uP2 = db.minecraft.UP();
        if (uP2 == null) {
            return false;
        }
        Vi vi2 = uP2.YF();
        if (vi2 == null) {
            return false;
        }
        for (Vg vg2 : vi2.getContents()) {
            if (vg2.isEmpty() || !vg2.kC().aad() || !ast2.getSkyblockID().equals(asp.ad(vg2))) continue;
            return true;
        }
        return false;
    }

    static /* synthetic */ void a(a a2) {
        a2.aXL();
    }
}

