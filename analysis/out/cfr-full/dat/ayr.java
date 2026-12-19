/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  a
 *  jy
 *  og
 *  oh
 *  oq
 *  org.lwjgl.input.Keyboard
 *  org.lwjgl.input.Mouse
 *  wm
 */
import java.awt.Color;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;
import java.util.regex.Pattern;
import net.badlion.a.aOE;
import net.badlion.a.aU;
import net.badlion.a.aaW;
import net.badlion.a.ais;
import net.badlion.a.akl;
import net.badlion.a.amB;
import net.badlion.a.asw;
import net.badlion.a.db;
import net.badlion.clientcommon.util.cz;
import org.lwjgl.input.Keyboard;
import org.lwjgl.input.Mouse;

public class ayr
extends ayl {
    private static final jy u = new jy("textures/gui/container/generic_54.png");
    private og v;
    private og w;
    private int x;
    private avw textFieldMatch = null;
    private avw textFieldExclusions = null;
    private akl craftingPatternSelection = null;

    public ayr(og og2, og og3) {
        super(new xo(og2, og3, ave.A().h));
        this.v = og2;
        this.w = og3;
        this.p = false;
        int n2 = 222;
        int n3 = n2 - 108;
        this.x = og3.o_() / 9;
        this.g = n3 + this.x * 18;
        if (this.w.f_().c().equals("Party Finder") && (db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons().partyFinderInfo.isTrue() || db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons().partyShowPlayers.isTrue())) {
            ((oq)this.w).a((oh)new aU());
        }
    }

    @Override
    protected void b(int n2, int n3) {
        int n4 = ais.bhc.ff(0x404040);
        this.q.a(this.w.f_().c(), 8, 6, n4);
        this.q.a(this.v.f_().c(), 8, this.g - 96 + 2, n4);
    }

    @Override
    protected void a(float f2, int n2, int n3) {
        if (amB.getCurrentInventoryType() == amB.CRAFTING_TABLE && this.craftingPatternSelection != null) {
            this.craftingPatternSelection.RH();
        }
        ais.bhc.gE(this.w.f_().c());
        this.j.P().a(u);
        int n4 = (this.l - this.f) / 2;
        int n5 = (this.m - this.g) / 2;
        this.b(n4, n5, 0, 0, this.f, this.x * 18 + 17);
        this.b(n4, n5 + this.x * 18 + 17, 0, 126, this.f, 96);
        cz.m(n4, n5, this.f, this.g, this.l, this.m);
    }

    @Override
    public void b() {
        super.b();
        if (!asw.isOnSkyblock()) {
            return;
        }
        amB amB2 = amB.getCurrentInventoryType(this.h.getBadlionContainer());
        if (amB2 != null) {
            ais ais2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
            if (amB2 == amB.CRAFTING_TABLE && ais2.craftingPatterns.isTrue()) {
                this.craftingPatternSelection = new akl(Math.max(this.i - 32 - 2, 10), this.r + 1);
            } else if ((amB2 == amB.ENCHANTMENT_TABLE || amB2 == amB.BASIC_REFORGING || amB2 == amB.BASIC_ACCESSORY_BAG_REFORGING) && ais2.showEnchantmentsReforges.isTrue()) {
                int n2 = this.i - 160;
                if (n2 < 0) {
                    n2 = 20;
                }
                int n3 = this.r + 80;
                this.textFieldMatch = new avw(2, this.q, n2, n3, 120, 20);
                this.textFieldMatch.f(500);
                List<String> list = ais.bhj.aEI();
                StringBuilder stringBuilder = new StringBuilder();
                int n4 = 1;
                for (String object : list) {
                    stringBuilder.append(object);
                    if (n4 < list.size()) {
                        stringBuilder.append(",");
                    }
                    ++n4;
                }
                Object object = stringBuilder.toString();
                if (((String)object).length() > 0) {
                    this.textFieldMatch.a((String)object);
                }
                this.textFieldExclusions = new avw(2, this.q, n2, n3 += 40, 120, 20);
                this.textFieldExclusions.f(500);
                list = ais.bhj.aEJ();
                stringBuilder = new StringBuilder();
                n4 = 1;
                for (String string : list) {
                    stringBuilder.append(string);
                    if (n4 < list.size()) {
                        stringBuilder.append(",");
                    }
                    ++n4;
                }
                object = stringBuilder.toString();
                if (((String)object).length() > 0) {
                    this.textFieldExclusions.a((String)object);
                }
                Keyboard.enableRepeatEvents((boolean)true);
            }
        }
    }

    @Override
    public void a(int n2, int n3, float f2) {
        int n4;
        int n5;
        if (ais.bhv.aSW()) {
            return;
        }
        if (db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons().bgV.aHu()) {
            return;
        }
        boolean bl2 = aaW.a(aaW.c.CHEST);
        if (bl2) {
            n2 = Mouse.getX() * this.l / this.j.d;
            n3 = this.m - Mouse.getY() * this.m / this.j.e - 1;
        }
        super.a(n2, n3, f2);
        amB amB2 = amB.getCurrentInventoryType(this.h.getBadlionContainer());
        if (amB2 == amB.SALVAGING) {
            int n6 = 222;
            n5 = this.i - 69 - 5;
            n4 = this.r + n6 / 2 - 36;
            db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons().aCN().a(n5, n4, false, false);
        }
        if (this.textFieldMatch != null && (amB2 == amB.ENCHANTMENT_TABLE || amB2 == amB.BASIC_REFORGING || amB2 == amB.BASIC_ACCESSORY_BAG_REFORGING)) {
            String string;
            String string2;
            bfl.c(1.0f, 1.0f, 1.0f);
            String string3 = amB2 == amB.ENCHANTMENT_TABLE ? "Enchants" : "Reforges";
            n5 = new Color(160, 225, 229, 255).getRGB();
            n4 = this.i - 160;
            if (n4 < 0) {
                n4 = 20;
            }
            if (amB2 == amB.ENCHANTMENT_TABLE) {
                string2 = "e.g. \"prot, feather\"";
                string = "e.g. \"proj, blast\"";
            } else {
                string2 = "e.g. \"godly, strong\"";
                string = "e.g. \"odd, clean\"";
            }
            this.j.q.c(this.q, "Type " + string3 + " Here!", n4, this.r + 40, n5);
            this.j.q.c(this.q, "Separate Multiple With Commas.", n4, this.r + 50, n5);
            this.j.q.c(this.q, string3 + " To Match:", n4, this.r + 70, n5);
            this.j.q.c(this.q, string3 + " To Exclude:", n4, this.r + 110, n5);
            this.textFieldMatch.g();
            if (this.textFieldMatch.b().equals("")) {
                this.j.q.c(this.q, string2, n4 + 4, this.r + 86, new Color(85, 85, 85, 255).getRGB());
            }
            this.textFieldExclusions.g();
            if (this.textFieldExclusions.b().equals("")) {
                this.j.q.c(this.q, string, n4 + 4, this.r + 126, new Color(85, 85, 85, 255).getRGB());
            }
        }
        aaW.eG(bl2);
    }

    @Override
    protected void a(char c2, int n2) {
        if (asw.isOnSkyblock()) {
            amB amB2 = amB.getCurrentInventoryType();
            ais ais2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
            if ((amB2 == amB.ENCHANTMENT_TABLE || amB2 == amB.BASIC_REFORGING || amB2 == amB.BASIC_ACCESSORY_BAG_REFORGING) && ais2.showEnchantmentsReforges.isTrue() && this.textFieldMatch != null && (this.textFieldMatch.m() || this.textFieldExclusions.m())) {
                this.textFieldMatch.a(c2, n2);
                this.textFieldExclusions.a(c2, n2);
                LinkedList<String> linkedList = new LinkedList<String>(Arrays.asList(this.textFieldMatch.b().split(",")));
                ais.bhj.R(linkedList);
                linkedList = new LinkedList<String>(Arrays.asList(this.textFieldExclusions.b().split(",")));
                ais.bhj.S(linkedList);
                if (n2 == this.j.t.af.i()) {
                    return;
                }
            }
        }
        super.a(c2, n2);
    }

    @Override
    public void a(yg yg2, int n2, int n3, int n4) {
        Object object;
        if (yg2 != null && yg2.d instanceof wm) {
            object = yg2.d();
            if (ais.bhi.a(this.h.getBadlionContainer(), object == null ? aOE.cUp : ((zx)object).getBadlionItemStack())) {
                return;
            }
        }
        if (ais.bhj.aEI().size() > 0 && yg2 != null && !yg2.d.equals(this.j.h.bi) && yg2.e()) {
            yg yg3;
            object = this.h;
            amB amB2 = amB.getCurrentInventoryType();
            if (yg2.a == 13 && amB2 == amB.ENCHANTMENT_TABLE) {
                zx[] zxArray;
                for (zx zx2 : zxArray = new zx[]{((xi)object).a(29).d(), ((xi)object).a(31).d(), ((xi)object).a(33).d()}) {
                    if (zx2 == null || !zx2.s()) continue;
                    if (zx2.q().startsWith(a.k + "Enchant Item")) {
                        String string;
                        List<String> list = zx2.a((wn)this.j.h, false);
                        if (list.size() <= 2 || !ais.bhj.gH(string = list.get(2).split(Pattern.quote("* "))[1])) continue;
                        db.minecraft.UP().b("random.orb", 1.0f, 0.1f);
                        return;
                    }
                    if (!zx2.q().startsWith(a.m + "Enchant Item")) continue;
                    return;
                }
            } else if (yg2.a == 22 && (amB2 == amB.BASIC_REFORGING || amB2 == amB.BASIC_ACCESSORY_BAG_REFORGING) && (yg3 = ((xi)object).a(13)) != null && yg3.e()) {
                if (amB2 == amB.BASIC_REFORGING) {
                    String string;
                    zx zx3 = yg3.d();
                    if (zx3.s() && (string = ais.bhj.G(zx3.getBadlionItemStack())) != null && ais.bhj.gH(string)) {
                        db.minecraft.UP().b("random.orb", 1.0f, 0.1f);
                        return;
                    }
                } else {
                    String string = ais.bhj.aEK();
                    if (string != null && ais.bhj.gH(string)) {
                        db.minecraft.UP().b("random.orb", 1.0f, 0.1f);
                        return;
                    }
                }
            }
        }
        super.a(yg2, n2, n3, n4);
    }

    @Override
    protected void a(int n2, int n3, int n4) {
        if (ais.bhv.aSX()) {
            return;
        }
        if (this.textFieldMatch != null) {
            this.textFieldMatch.a(n2, n3, n4);
            this.textFieldExclusions.a(n2, n3, n4);
        }
        if (this.craftingPatternSelection != null) {
            this.craftingPatternSelection.mouseClicked(n2, n3, n4);
        }
        super.a(n2, n3, n4);
    }

    @Override
    public void e() {
        super.e();
        if (this.textFieldMatch != null && this.textFieldExclusions != null) {
            this.textFieldMatch.a();
            this.textFieldExclusions.a();
        }
    }

    @Override
    public void m() {
        super.m();
        amB.resetCurrentInventoryType();
        if (this.craftingPatternSelection != null) {
            this.craftingPatternSelection.aIn();
        }
        if (this.textFieldMatch != null && this.textFieldExclusions != null) {
            Keyboard.enableRepeatEvents((boolean)false);
        }
        ais.bhv.aIn();
        if (this.w.f_().c().equals("Party Finder")) {
            ais.bhP.aqV();
        }
    }
}

