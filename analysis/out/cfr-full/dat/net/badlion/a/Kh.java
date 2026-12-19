/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 *  org.apache.commons.lang3.mutable.MutableDouble
 */
package net.badlion.a;

import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.UUID;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;
import net.badlion.a.AB;
import net.badlion.a.AC;
import net.badlion.a.Ab;
import net.badlion.a.Ah;
import net.badlion.a.Aw;
import net.badlion.a.Dz;
import net.badlion.a.EI;
import net.badlion.a.EO;
import net.badlion.a.Fe;
import net.badlion.a.II;
import net.badlion.a.Iq;
import net.badlion.a.Ir;
import net.badlion.a.Iw;
import net.badlion.a.LC;
import net.badlion.a.Yl;
import net.badlion.a.aCN;
import net.badlion.a.aCU;
import net.badlion.a.aDm;
import net.badlion.a.aDn;
import net.badlion.a.aHH;
import net.badlion.a.aHI;
import net.badlion.a.aNH;
import net.badlion.a.aNM;
import net.badlion.a.aNP;
import net.badlion.a.dT;
import net.badlion.a.dU;
import net.badlion.a.db;
import net.badlion.a.gP;
import net.badlion.a.qH;
import net.badlion.a.zt;
import net.badlion.a.zu;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableDouble;

public class kh
extends qH {
    private static final Pattern Ct = Pattern.compile("^[\\w| ]{1,16}");
    private static final Pattern Cu = Pattern.compile("^\\w{3,16}$");
    private static final String Cv = "\\W";
    private final aCU Cf;
    private final aDm petData;
    private final EI<?> Cw;
    private final EI<?> Cx;
    private final MutableDouble Cg;
    private Ah<?> Ch;
    private boolean Ci = false;
    private boolean Cj = false;

    public kh(aCU aCU2) {
        aNP aNP2;
        Object v4;
        Object object;
        boolean bl2 = aCU2.brv() == aNH.PLAYER_PET;
        this.Cf = aCU2;
        this.petData = aCU2.brG();
        this.Cw = new EI(LC.b("No name", new Object[0]), EO.aff);
        this.Cx = !bl2 ? null : new EI(LC.b("Type Username", new Object[0]), EO.aff);
        this.Cg = new MutableDouble((double)aCU2.Cv() * 100.0);
        boolean bl3 = false;
        if (bl2) {
            object = db.getInstance().eY().bsc().i(aNH.PET);
            bl3 = object.stream().anyMatch(aCU::isActive);
        }
        object = new DecimalFormat("0.00");
        Ah ah2 = (Ah)new Ah(((NumberFormat)object).format((float)this.petData.buv() / 1000.0f) + "  ").bT("popup-menu-label");
        Ah ah3 = (Ah)new Ah(((NumberFormat)object).format(this.petData.buA()) + "  ").bT("popup-menu-label");
        Ah ah4 = (Ah)new Ah(((NumberFormat)object).format(this.petData.bpo()) + "  ").bT("popup-menu-label");
        Ah ah5 = (Ah)new Ah(((NumberFormat)object).format(this.petData.bpp()) + "  ").bT("popup-menu-label");
        Ah ah6 = (Ah)new Ah(((NumberFormat)object).format(this.petData.bpq()) + "  ").bT("popup-menu-label");
        String string2 = LC.b("If the player whose skin your companion is using changes their username or their skin,{0}the changes will not automatically be reflected on your companion (the old skin is used),{0}a reload is required to stay up to date. You can also enable the 'Reload Skin Automatically'{0}option in order to do this automatically, every time you launch the game.{0}This option will ensure that the skin of your companion always matches the skin of the target player.", "\n");
        String string3 = db.eX() ? "lite" : "";
        zt zt2 = new zt();
        Ab ab2 = (Ab)((Ab)new Ab().bT("popup-menu")).bT(string3 + "-popup-menu");
        zu[] zuArray = new zu[2];
        zuArray[0] = ((Ab)((Ab)new Ab().bT("popup-menu-header")).bT(string3 + "-popup-menu-header")).d(new zu[]{((Ah)new Ah(LC.b("Companion Settings", new Object[0])).bT("popup-menu-header-title")).bT(string3 + "-popup-menu-header-title"), new AB("popup-menu").f(() -> this.close(true))});
        zt zt3 = (zt)zt2.bT("popup-menu-anchor");
        zu[] zuArray2 = new zu[13];
        zuArray2[0] = ((zt)new zt().bT("popup-menu-anchor-spaced")).d(new zu[]{((Ah)new Ah(LC.b("Companion Name", new Object[0])).bT("popup-menu-label")).bT(string3 + "-popup-menu-label"), ((zt)new zt().bT("popup-menu-anchor-spaced-sub")).d(new zu[]{((zu)((EI)((EI)((EI)this.Cw.z(string -> {
            Matcher matcher;
            if (string != null && !string.isEmpty() && !(matcher = Ct.matcher((CharSequence)string)).matches()) {
                if ((string = string.replaceAll("[^\\w ]", "")).length() > 16) {
                    string = string.substring(0, 16);
                }
                this.Cw.Eg().a((String)string, true, false);
                return;
            }
            this.petData.lA((String)string);
            this.qw();
            this.Cj = true;
        })).ck(this.petData.buy())).c(EO.aff)).bk(16)).bT("popup-menu-input-field")})});
        if (!aCU2.brr()) {
            v4 = null;
        } else {
            zu[] zuArray3 = new zu[2];
            zuArray3[0] = ((Ah)new Ah(LC.b("Saturation", new Object[0])).bT("popup-menu-label")).bT("lite-popup-menu-label");
            this.Ch = (Ah)new Ah(String.format(Locale.ROOT, "%d", this.Cg.intValue()) + "%").bT("popup-menu-right-text");
            zuArray3[1] = this.Ch;
            v4 = ((zt)new zt().bT("popup-menu-anchor-spaced-start")).d(zuArray3);
        }
        zuArray2[1] = v4;
        zu zu2 = zuArray2[2] = !aCU2.brr() ? null : (zu)((zt)new zt().bT("popup-menu-anchor-spaced-start")).d(new zu[]{((Ir)new Ir((iq2, f2) -> {
            this.Cg.setValue((double)f2);
            this.Ch.ca(String.format(Locale.ROOT, "%d", this.Cg.intValue()) + "%");
            this.Ci = true;
        }).D(0.0f, 120.0f)).aR(1.0f).aQ(this.Cg.getValue().floatValue()).bT("lite-popup-menu-slider")});
        zuArray2[3] = !bl2 ? null : ((zt)new zt().bT("popup-menu-anchor-spaced-start")).d(new zu[]{((Ah)new Ah(LC.b("Companion Skin", new Object[0])).bT("popup-menu-label")).bT(string3 + "-popup-menu-label"), ((zt)new zt().bT("pet-popup-menu-reload-anchor")).d(new zu[]{((AC)((AC)((AC)new AC(gP.yw).y(new II(string2, new String[0]))).f(this::qv)).bT("popup-menu-label")).bT(string3 + "-popup-menu-label")}), ((zt)new zt().bT("popup-menu-anchor-spaced-sub")).d(new zu[]{((zu)((EI)((EI)((EI)((EI)this.Cx.z(string -> {
            if (string == null || string.isEmpty()) {
                return;
            }
            string = string.trim().replaceAll(Cv, "");
            this.Cx.Eg().a((String)string, true, false);
            this.Cx.Eg().nv().om().p(new aCN(1.0f, 1.0f, 1.0f, 1.0f));
        })).A(string -> {
            if (string == null) {
                return;
            }
            if (string.isEmpty() || string.equalsIgnoreCase(db.minecraft.lT().getUsername())) {
                this.petData.a((aDn)null);
                this.qw();
                return;
            }
            if (Cu.matcher((CharSequence)string).matches()) {
                this.b(null, (String)string);
            }
        })).ck(this.petData.buz() == null ? "" : this.petData.buz().getName())).c(EO.aff)).bk(16)).bT("popup-menu-input-field")})});
        zuArray2[4] = !bl2 ? null : ((zt)new zt().bT("popup-menu-anchor-spaced")).d(new zu[]{((Ah)((Ah)new Ah(LC.b("Reload Skin Automatically", new Object[0])).y(new II(string2, new String[0]))).bT("popup-menu-label")).bT(string3 + "-popup-menu-label"), ((zt)new zt().bT("popup-menu-anchor-spaced-sub")).d(new zu[]{new Aw(db.getInstance().fu().iu(), mutableBoolean -> db.getInstance().fB()).bT("popup-menu-toggle")})});
        zuArray2[5] = ((zt)new zt().bT("popup-menu-anchor-spaced")).d(new zu[]{((Ah)new Ah(LC.b("Tag Scale", new Object[0])).bT("popup-menu-label")).bT(string3 + "-popup-menu-label"), ((zt)new zt().bT("popup-menu-anchor-spaced-sub")).d(new zu[]{((Iw)((Iw)((Iw)new Iw((arg_0, arg_1) -> this.e(ah3, (DecimalFormat)object, arg_0, arg_1)).bT("popup-menu-slider")).D(0.5f, 1.5f)).aM(0.01f)).aN(this.petData.buA())}), ah3});
        zuArray2[6] = ((zt)new zt().bT("popup-menu-anchor-spaced")).d(new zu[]{((Ah)new Ah(LC.b("Animation Enabled", new Object[0])).bT("popup-menu-label")).bT(string3 + "-popup-menu-label"), ((zt)new zt().bT("popup-menu-anchor-spaced-sub")).d(new zu[]{new Aw(new MutableBoolean(this.petData.buu()), mutableBoolean -> {
            this.petData.hk(mutableBoolean.getValue());
            this.qw();
        }).bT("popup-menu-toggle")})});
        zuArray2[7] = bl2 ? null : ((zt)new zt().bT("popup-menu-anchor-spaced")).d(new zu[]{((Ah)new Ah(LC.b("Animation Delay", new Object[0])).bT("popup-menu-label")).bT(string3 + "-popup-menu-label"), ((zt)new zt().bT("popup-menu-anchor-spaced-sub-small")).d(new zu[]{((Iw)((Iw)((Iw)new Iw((arg_0, arg_1) -> this.d(ah2, (DecimalFormat)object, arg_0, arg_1)).bT("popup-menu-slider")).D(0.0f, 5.0f)).aM(0.01f)).aN((float)this.petData.buv() / 1000.0f)}), ah2});
        zuArray2[8] = bl3 ? ((zt)new zt().bT("popup-menu-anchor-spaced")).d(new zu[]{((Ah)new Ah(LC.b("Mini Me will be opposite to your other companion!", new Object[0])).bT("popup-menu-label-long")).bT(string3 + "-popup-menu-label-long")}) : new zt().bT("popup-menu-anchor-spaced");
        zuArray2[9] = ((zt)new zt().bT("popup-menu-anchor-spaced")).d(new zu[]{((Ah)new Ah(LC.b("Pose", new Object[0])).bT("popup-menu-label")).bT(string3 + "-popup-menu-label"), ((zt)new zt().bT("popup-menu-anchor-spaced-sub")).d(new zu[]{new Dz<String>(this.ad(bl3), this.ae(bl3), string -> {
            String[] stringArray = string.split(" ");
            aDm.a a2 = aDm.a.fromDisplayName(stringArray[0], this.petData.bux());
            this.petData.a(a2);
            if (stringArray.length > 1) {
                aDm.b b2 = aDm.b.fromDisplayName(stringArray[1], this.petData.buw());
                this.petData.a(b2);
            }
            this.qw();
        }).bT("popup-menu-dropdown")})});
        zuArray2[10] = ((zt)new zt().bT("popup-menu-anchor-spaced")).d(new zu[]{((Ah)new Ah(LC.b("X Offset", new Object[0])).bT("popup-menu-label")).bT(string3 + "-popup-menu-label"), ((zt)new zt().bT("popup-menu-anchor-spaced-sub")).d(new zu[]{((Iw)((Iw)((Iw)new Iw((arg_0, arg_1) -> this.c(ah4, (DecimalFormat)object, arg_0, arg_1)).bT("popup-menu-slider")).D(-0.3f, 0.3f)).aM(0.01f)).aN(this.petData.bpo())}), ah4});
        zuArray2[11] = ((zt)new zt().bT("popup-menu-anchor-spaced")).d(new zu[]{((Ah)new Ah(LC.b("Y Offset", new Object[0])).bT("popup-menu-label")).bT(string3 + "-popup-menu-label"), ((zt)new zt().bT("popup-menu-anchor-spaced-sub")).d(new zu[]{((Iw)((Iw)((Iw)new Iw((arg_0, arg_1) -> this.b(ah5, (DecimalFormat)object, arg_0, arg_1)).bT("popup-menu-slider")).D(-0.3f, 0.3f)).aM(0.01f)).aN(this.petData.bpp())}), ah5});
        zuArray2[12] = ((zt)new zt().bT("popup-menu-anchor-spaced")).d(new zu[]{((Ah)new Ah(LC.b("Z Offset", new Object[0])).bT("popup-menu-label")).bT(string3 + "-popup-menu-label"), ((zt)new zt().bT("popup-menu-anchor-spaced-sub")).d(new zu[]{((Iw)((Iw)((Iw)new Iw((arg_0, arg_1) -> this.a(ah6, (DecimalFormat)object, arg_0, arg_1)).bT("popup-menu-slider")).D(-0.3f, 0.3f)).aM(0.01f)).aN(this.petData.bpq())}), ah6});
        zuArray[1] = zt3.d(zuArray2);
        Object t2 = ab2.d(zuArray);
        Yl yl2 = db.getInstance().getModProfileManager().getActiveModProfile();
        dU dU2 = yl2.getPetEmoteSettings();
        aNM aNM2 = db.getInstance().eY().a(aCU2.bru(), aNH.PET);
        List<Object> list = new ArrayList();
        if (aNM2 != null && (aNP2 = aNM2.bHB()) != null) {
            list = aNP2.bId();
        }
        if (list != null && !list.isEmpty()) {
            zt2.l(list.stream().map(aNS2 -> (zt)((zt)new zt().bT("popup-menu-anchor-spaced")).d(new zu[]{((Ah)new Ah(LC.b(aNS2.getDisplayName(), new Object[0])).bT("popup-menu-label")).bT(string3 + "-popup-menu-label"), ((zt)new zt().bT("popup-menu-anchor-spaced-sub")).d(new zu[]{new Fe(dU2.jy().get(new dT(this.Cf.bru(), aNS2.getDisplayName())), LC.b("Pet Emote", new Object[0])).bT("popup-menu-slider")})})).collect(Collectors.toList()));
        }
        this.p((zu<?>)t2);
        this.init();
        super.I(db.minecraft.UH(), db.minecraft.UI());
    }

    private String ad(boolean bl2) {
        String string = this.petData.bux().displayName();
        if (this.petData.bux().isSideChangeable() && !bl2) {
            string = string + " " + this.petData.buw().displayName();
        }
        return string;
    }

    private String[] ae(boolean bl2) {
        ArrayList<String> arrayList = new ArrayList<String>();
        for (aDm.a a2 : aDm.a.values()) {
            if (a2.isSideChangeable() && !bl2) {
                for (aDm.b b2 : aDm.b.values()) {
                    arrayList.add(a2.displayName() + " " + b2.displayName());
                }
                continue;
            }
            arrayList.add(a2.displayName());
        }
        return arrayList.toArray(new String[0]);
    }

    private void qv() {
        aDn aDn2 = this.petData.buz();
        if (aDn2 == null) {
            return;
        }
        this.b(aDn2.aLx(), aDn2.getName());
    }

    private void b(UUID uUID, String string) {
        if (this.petData.but()) {
            db.getInstance().fJ().a(new aHI().lM(LC.b("Player Companion", new Object[0])).lN(LC.b("Your Player Companion's skin is already being loaded, please wait.", new Object[0])).a(aHH.a.INFO).byS());
            return;
        }
        this.petData.a(uUID, string, () -> {
            this.qw();
            db.getInstance().eY().P(this.Cf);
            kh kh2 = db.getInstance().fI().r(kh.class);
            if (kh2 != null && kh2.Cx != null) {
                kh2.Cx.Eg().a(this.petData.buz().getName(), true, false);
            }
        }, string2 -> {
            db.getInstance().fJ().a(new aHI().lM(LC.b("Warning", new Object[0])).lN(LC.b("An unknown error occurred while loading your Player Companion's skin (does the player '{0}' exist?), changes have not been saved.{1}Error: {2}", string, "\n", string2)).a(aHH.a.WARNING).byS());
            this.Cx.Eg().nv().om().p(new aCN(1.0f, 0.0f, 0.0f, 1.0f));
        });
    }

    @Override
    public void tick() {
        super.tick();
        if (this.Cf.brr()) {
            this.Cf.av(this.Cg.floatValue() / 100.0f);
        }
    }

    @Override
    public void close(boolean bl2) {
        super.close(bl2);
        if (this.Cj) {
            db.getInstance().eY().P(this.Cf);
        }
        if (this.Ci) {
            this.Cf.av(this.Cg.floatValue() / 100.0f);
            db.getInstance().eY().P(this.Cf);
        }
    }

    private void qw() {
        this.Cf.a(this.petData);
        this.Cj = true;
    }

    private /* synthetic */ void a(Ah ah2, DecimalFormat decimalFormat, Iq iq2, float f2) {
        this.petData.dP(f2);
        this.qw();
        ah2.ca(decimalFormat.format(this.petData.bpq()));
    }

    private /* synthetic */ void b(Ah ah2, DecimalFormat decimalFormat, Iq iq2, float f2) {
        this.petData.dO(f2);
        this.qw();
        ah2.ca(decimalFormat.format(this.petData.bpp()));
    }

    private /* synthetic */ void c(Ah ah2, DecimalFormat decimalFormat, Iq iq2, float f2) {
        this.petData.dN(f2);
        this.qw();
        ah2.ca(decimalFormat.format(this.petData.bpo()));
    }

    private /* synthetic */ void d(Ah ah2, DecimalFormat decimalFormat, Iq iq2, float f2) {
        this.petData.aw((long)(f2 * 1000.0f));
        this.qw();
        ah2.ca(decimalFormat.format(f2));
    }

    private /* synthetic */ void e(Ah ah2, DecimalFormat decimalFormat, Iq iq2, float f2) {
        this.petData.dM(f2);
        this.qw();
        ah2.ca(decimalFormat.format(this.petData.buA()));
    }
}

