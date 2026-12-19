/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonObject
 *  org.apache.commons.lang3.mutable.MutableBoolean
 */
package net.badlion.a;

import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import net.badlion.a.AO;
import net.badlion.a.AY;
import net.badlion.a.Ab;
import net.badlion.a.Ae;
import net.badlion.a.Ah;
import net.badlion.a.At;
import net.badlion.a.Aw;
import net.badlion.a.EI;
import net.badlion.a.EN;
import net.badlion.a.II;
import net.badlion.a.IJ;
import net.badlion.a.Ir;
import net.badlion.a.LC;
import net.badlion.a.No;
import net.badlion.a.Ns;
import net.badlion.a.WY;
import net.badlion.a.aBV;
import net.badlion.a.aCN;
import net.badlion.a.aCU;
import net.badlion.a.aHH;
import net.badlion.a.aHI;
import net.badlion.a.aHd;
import net.badlion.a.aNH;
import net.badlion.a.ais;
import net.badlion.a.db;
import net.badlion.a.gN;
import net.badlion.a.gP;
import net.badlion.a.mb;
import net.badlion.a.mg;
import net.badlion.a.nd;
import net.badlion.a.nn;
import net.badlion.a.no;
import net.badlion.a.oS;
import net.badlion.a.oT;
import net.badlion.a.qH;
import net.badlion.a.qK;
import net.badlion.a.wQ;
import net.badlion.a.yM;
import net.badlion.a.zV;
import net.badlion.a.zt;
import net.badlion.a.zu;
import net.badlion.clientcommon.type.cosmetics.response.a;
import net.badlion.clientcommon.type.cosmetics.response.f;
import net.badlion.clientcommon.util.Pair;
import net.badlion.clientcommon.util.co;
import net.badlion.clientcommon.util.cx;
import org.apache.commons.lang3.mutable.MutableBoolean;

public abstract class lV
extends yM {
    @aBV
    public static final String En = LC.b("Chat Name Color", new Object[0]);
    @aBV
    public static final String Eo = LC.b("Nametag Icon Color", new Object[0]);
    @aBV
    public static final String Ep = LC.b("Show Nametag Icon", new Object[0]);
    @aBV
    public static final String Eq = LC.b("Show Nametag Message", new Object[0]);
    @aBV
    public static final String Er = LC.b("Nametag Message", new Object[0]);
    @aBV
    public static final String Es = LC.b("Open HD Skins GUI", new Object[0]);
    @aBV
    public static final String Et = LC.b("Show Nametag Border", new Object[0]);
    @aBV
    public static final String Eu = LC.b("Open Nametag Border Menu", new Object[0]);
    @aBV
    public static final String Ev = LC.b("Remaining Subscription Time", new Object[0]);
    protected EN<?> BI;
    protected zV Ew;
    protected List<zV.a> Ex;
    private final boolean insider;
    private long Ey = 0L;
    private EI<?> Ez;
    private Ah<?> EA;
    private Ah<?> EB;
    private String EC;
    private final String ED;
    private final co<Boolean> EE;
    private final qH EF;

    protected lV(String string) {
        this.aM(true);
        this.EF = new qK();
        this.Ex = new ArrayList<zV.a>();
        this.ED = string;
        this.EE = () -> {
            if (!this.insider) {
                db.getInstance().fI().c(this.EF, true);
                return false;
            }
            return true;
        };
        db.getInstance().fi().refresh();
        List<String> list = db.getInstance().getWrapper().getPermissions();
        this.insider = list.contains("premiumplus") || list.contains("insider");
        this.qX();
        String string2 = db.getInstance().fi().bxT();
        this.aL(string2);
        this.Ez.ck(string2);
    }

    protected List<zV.a> qW() {
        return this.Ex;
    }

    private void qX() {
        aHd aHd2 = db.getInstance().fi();
        String string = this.ra();
        gN gN2 = db.getInstance().getWrapper().getPermissions().contains("premiumplus") ? gP.zL : gP.zJ;
        this.Ex.add(new zV.a(Ev, (zu<?>)((Ab)new Ab().bT(this.ED + "-remaining-time-container")).d(new zu[]{new Ae(gN2).bT(this.ED + "-insider-icon"), ((Ah)((Ah)new Ah(string).bT(this.ED + "-remaining-time-text")).y((zu<?>)((II)new II(string, new String[0]).a(this.qZ())).cF(true))).BX()})));
        Pair<zV.a, Aw> pair = this.a(Eq, aHd2.bxX(), (MutableBoolean mutableBoolean) -> {
            if (!this.insider) {
                db.getInstance().fI().c(this.EF, true);
                mutableBoolean.setValue(mutableBoolean.getValue() == false);
                return;
            }
            aHd2.bxU();
        });
        this.Ex.add(pair.getA());
        Pair<zV.a, Aw> pair2 = this.a(Et, aHd2.bxW(), (MutableBoolean mutableBoolean) -> {
            if (!this.insider) {
                db.getInstance().fI().c(this.EF, true);
                mutableBoolean.setValue(mutableBoolean.getValue() == false);
                return;
            }
            aHd2.bxV();
        });
        this.Ex.add(pair2.getA());
        this.Ex.add(this.a(Eu, LC.b("Open", new Object[0]), () -> {
            if (!this.insider) {
                db.getInstance().fI().c(this.EF, true);
                return;
            }
            aCU aCU2 = aHd2.bxY();
            if (aCU2 != null) {
                db.getInstance().fI().zW();
                db.getInstance().fI().e(new mb(aCU2)).b(this);
            }
        }));
        this.Ex.add(this.a(Es, LC.b("Open", new Object[0]), () -> {
            if (!this.insider) {
                db.getInstance().fI().c(this.EF, true);
                return;
            }
            db.getInstance().fI().zW();
            db.getInstance().fI().k(wQ.class);
        }));
        this.Ex.add(this.a(Er, "", aHd2.bxT(), 32, true, true, this::aL, eI2 -> {
            this.Ez = eI2;
            this.Ez.Eg().bT(this.ED + "-insider-setting-input-field-input");
        }));
        this.Ex.add(this.a("", (Ah<?> ah2) -> {
            this.EB = ah2;
        }));
        this.Ex.add(this.a("", LC.b("Save Nametag", new Object[0]), this::qY));
        if (db.getInstance().getWrapper().getPermissions().contains("premiumplus")) {
            this.Ex.add(this.a(LC.b("AFK Emote", new Object[0]), db.getInstance().fu().ic(), null).getA());
            this.Ex.add(this.a(LC.b("AFK Timeout Minutes", new Object[0]), ((Ir)new Ir(db.getInstance().fu().ie()).D(5.0f, 20.0f)).aR(0.5f).aQ(db.getInstance().fu().ie().floatValue())));
        }
        this.Ex.add(this.a("", (Ah<?> ah2) -> {
            this.EA = ah2;
        }));
        if (this.Ew != null) {
            this.Ew.n((Collection<zV.a>)this.Ex);
            this.Ew.Bl();
        }
    }

    private void qY() {
        if (!this.insider) {
            db.getInstance().fI().c(this.EF, true);
            return;
        }
        String string = this.Ez.Eg().DU();
        if (string.length() > 255) {
            this.aM("UNFORMATTED_LENGTH_ERROR");
            return;
        }
        if (string.contains(String.valueOf('\u00a7'))) {
            this.aM("AMPERSAND_ERROR");
            return;
        }
        if (WY.getTextWithoutFormattingCodes(WY.getTextWithFormattingCodesFromAmpersand(string)).length() > 32) {
            this.aM("LENGTH_ERROR");
            return;
        }
        this.aM("CLEAR_NON_PERSISTABLE");
        aHd aHd2 = db.getInstance().fi();
        long l2 = System.currentTimeMillis();
        if (l2 - 1000L > this.Ey) {
            this.Ey = l2;
            aHd2.a(string, (f f2) -> {
                if (!f2.isSuccess()) {
                    this.aM(f2.getError());
                    this.Ez.Eg().cf(aHd2.bxT());
                } else {
                    this.aM("");
                    db.getInstance().fJ().a(new aHI().lM(LC.b("Premium", new Object[0])).lN(LC.b("Premium Nametag Message Updated", new Object[0])).a(aHH.a.SUCCESS).byS());
                }
            });
        }
    }

    protected Pair<zV.a, Aw> a(String string, MutableBoolean mutableBoolean, cx<MutableBoolean> cx2) {
        Aw aw2 = new Aw(mutableBoolean, cx2);
        Object t2 = ((zt)new zt().c("mod-option-parent", this.ED + "-insider-setting")).d(new zu[]{aw2.bT("lite-blcs-menu-mod-option-toggle"), new Ah(string).bT(this.ED + "-insider-setting-label")});
        return Pair.of(new zV.a(string, (zu<?>)t2), aw2);
    }

    protected zV.a a(String string, String string2, At.a a2) {
        Object t2 = ((zt)new zt().c("mod-option-parent", this.ED + "-insider-setting")).d(new zu[]{new Ah(string).bT(this.ED + "-insider-setting-label"), new AO(this.ED + "-insider-setting-button", string2).f(a2)});
        return new zV.a(string, (zu<?>)t2);
    }

    protected zV.a a(String string, aCN aCN2) {
        Object t2 = ((zt)new zt().c("mod-option-parent", this.ED + "-insider-setting")).d(new zu[]{new Ah(string).bT(this.ED + "-insider-setting-label"), ((AY)new AY(aCN2).bT(this.ED + "-insider-setting-color-picker")).k(this.EE)});
        return new zV.a(string, (zu<?>)t2);
    }

    protected zV.a a(String string, Ir ir2) {
        Object t2 = ((zt)new zt().c("mod-option-parent", this.ED + "-insider-setting")).d(new zu[]{new Ah(string).bT(this.ED + "-insider-setting-label"), ir2.bT("mod-option-lite-slider")});
        return new zV.a(string, (zu<?>)t2);
    }

    protected zV.a a(String string, String string2, String string3, int n2, boolean bl2, boolean bl3, cx<String> cx2, cx<EI<?>> cx3) {
        zu[] zuArray = new zu[2];
        zuArray[0] = new Ah(string).bT(this.ED + "-insider-setting-label");
        Object t2 = ((EI)((EI)new EI(string2, cx2).bT("mod-option-input-container")).bT("input-container")).n(this.EE);
        zuArray[1] = t2;
        Object t3 = ((zt)new zt().c("mod-option-parent", this.ED + "-insider-setting")).d(zuArray);
        cx3.update((EI<?>)t2);
        ((EI)t2).Eg().cd(bl3);
        ((EI)t2).Eg().cf(string3);
        ((EI)t2).Eg().bf(n2);
        ((EI)t2).Eg().cf(bl2);
        return new zV.a(string, (zu<?>)t3);
    }

    protected zV.a a(String string, cx<Ah<?>> cx2) {
        zu[] zuArray = new zu[2];
        zuArray[0] = new Ah(string).bT(this.ED + "-insider-setting-label");
        Ah ah2 = (Ah)new Ah("").bT(this.ED + "-insider-setting-text-info");
        zuArray[1] = ah2;
        Object t2 = ((zt)new zt().c("mod-option-parent", this.ED + "-insider-setting")).d(zuArray);
        cx2.update(ah2);
        return new zV.a(string, (zu<?>)t2);
    }

    protected IJ.a qZ() {
        return IJ.a.DOWN;
    }

    private String ra() {
        a a2 = db.getInstance().eY().bsc();
        if (a2 == null) {
            return LC.b("No data available", new Object[0]);
        }
        List<aCU> list = a2.i(aNH.INSIDER_NAMETAG_ICON);
        boolean bl2 = false;
        for (aCU aCU2 : list) {
            if (!(aCU2.brv() == aNH.INSIDER_NAMETAG_ICON && aCU2.bru() == 1 || aCU2.brv() == aNH.INSIDER_NAMETAG_ICON && aCU2.bru() == 38) && (aCU2.brv() != aNH.INSIDER_NAMETAG_ICON || aCU2.bru() != 39)) continue;
            bl2 = true;
            JsonObject jsonObject = aCU2.brw();
            if (jsonObject == null) break;
            if (jsonObject.has("insiderRemaining")) {
                long l2 = jsonObject.get("insiderRemaining").getAsLong() / 86400000L;
                return l2 < 1L ? LC.b("Less than a day left", new Object[0]) : (l2 == 1L ? LC.b("{0} day left", (Object)((Object)WY.BOLD) + "1" + (Object)((Object)WY.RESET)) : LC.b("{0} days left", WY.BOLD.toString() + l2 + (Object)((Object)WY.RESET)));
            }
            if (jsonObject.has("staff") && jsonObject.get("staff").getAsBoolean()) {
                return LC.b("You have Premium while you are a staff member at Badlion, thank you for your service.", new Object[0]);
            }
            if (!jsonObject.has("retired") || !jsonObject.get("retired").getAsBoolean()) break;
            return LC.b("You have Premium as a retired staff member at Badlion, thank you for your service.", new Object[0]);
        }
        if (bl2) {
            return LC.b("Unknown Time Remaining", new Object[0]);
        }
        return LC.b("You are not currently Premium!", new Object[0]);
    }

    private void aL(String string) {
        if (this.EB != null) {
            String string2 = WY.getTextWithFormattingCodesFromAmpersand(string);
            this.EB.ca(string2);
        }
    }

    private void aM(String string) {
        if (this.EA != null) {
            switch (string) {
                default: {
                    this.EA.ca("");
                    break;
                }
                case "CLEAR_NON_PERSISTABLE": {
                    if (this.EC != null && (this.EC.equals("UNKNOWN_ERROR") || this.EC.equals("VULGAR_ERROR"))) break;
                    this.EA.ca("");
                    break;
                }
                case "INSIDER_ERROR": {
                    this.EA.ca(LC.b("You must be Premium rank to do this!", new Object[0]));
                    break;
                }
                case "AMPERSAND_ERROR": {
                    this.EA.ca(LC.b("Please prefix formatting codes with ampersands. (&)", new Object[0]));
                    break;
                }
                case "LENGTH_ERROR": {
                    this.EA.ca(LC.b("Message must be 32 characters or less!", new Object[0]));
                    break;
                }
                case "UNFORMATTED_LENGTH_ERROR": {
                    this.EA.ca(LC.b("Message must be less than 256 characters including formatting characters!", new Object[0]));
                    break;
                }
                case "VULGAR_ERROR": {
                    this.EA.ca(LC.b("Message must not contain foul language.", new Object[0]));
                    break;
                }
                case "UNKNOWN_ERROR": {
                    this.EA.ca(LC.b("Unknown error occurred.", new Object[0]));
                    break;
                }
                case "BLACKLISTED_WORD": {
                    this.EA.ca(LC.b("Some of the text has been detected as forbidden.", new Object[0]));
                }
            }
            this.EC = string;
        }
    }

    public static Class<? extends yM> rb() {
        nd nd2 = db.getInstance().fu().hl();
        if (!db.getInstance().getWrapper().getPermissions().contains("insider")) {
            if (ais.aDz()) {
                return oT.class;
            }
            return no.class;
        }
        if (ais.aDz()) {
            return oS.class;
        }
        if (nd2 != null) {
            return nd2 == nd.CENTER ? nn.class : mg.class;
        }
        return nn.class;
    }

    @Override
    protected void open() {
        super.open();
        db.getInstance().fn().a(No.CLIENT_OPEN_MENU, new Ns("Premium").Qr());
    }
}

