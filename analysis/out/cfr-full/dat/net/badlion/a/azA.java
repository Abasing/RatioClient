/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Function
 *  org.apache.commons.lang3.mutable.MutableBoolean
 *  org.apache.commons.lang3.mutable.MutableInt
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package net.badlion.a;

import com.google.common.base.Function;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import net.badlion.a.IR;
import net.badlion.a.LC;
import net.badlion.a.Yr;
import net.badlion.a.Yv;
import net.badlion.a.aBP;
import net.badlion.a.aHH;
import net.badlion.a.aHI;
import net.badlion.a.aJc;
import net.badlion.a.aJh;
import net.badlion.a.auh;
import net.badlion.a.ayW;
import net.badlion.a.ayY;
import net.badlion.a.azC;
import net.badlion.a.azM;
import net.badlion.a.azc;
import net.badlion.a.azi;
import net.badlion.a.azk;
import net.badlion.a.b;
import net.badlion.a.db;
import net.badlion.a.fC;
import net.badlion.a.fI;
import net.badlion.a.fT;
import net.badlion.a.fX;
import net.badlion.a.gP;
import net.badlion.a.gm;
import net.badlion.a.gn;
import net.badlion.a.l;
import net.badlion.a.qk;
import net.badlion.a.yC;
import net.badlion.a.yE;
import net.badlion.a.yF;
import net.badlion.a.yM;
import net.badlion.a.yQ;
import net.badlion.a.zu;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.event.a;
import net.badlion.clientcommon.mods.render.bF;
import net.badlion.clientcommon.util.aU;
import net.badlion.clientcommon.util.ab;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableInt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class aza
extends bF {
    public static final ExecutorService cox = Executors.newSingleThreadExecutor();
    public static final float coy = 20.0f;
    public static final String coz = "badlion:vp";
    public static final String coA = "badlion:vpr";
    private static azi coB;
    private static azk coC;
    private static aJc coD;
    @aBP
    private final gm pushToTalk = new gm();
    @aBP
    private final gm toggleMute = new gm();
    @aBP
    private final gm toggleDeafen = new gm();
    @aBP
    private final gm openSettings = new gm();
    @aBP
    private final gm openMyRoom = new gm();
    @aBP
    private ayW mode = ayW.VOICE_ACTIVITY;
    @aBP
    private float voiceThreshold = 0.7f;
    @aBP
    private ayY inputDevice = azi.coU;
    @aBP
    private ayY outputDevice = azi.coU;
    @aBP
    private final MutableBoolean enableProximityChat = new MutableBoolean(false);
    private final transient auh aUF;
    private final transient MutableInt renderStringId = new MutableInt(-1);
    private transient long coE = -1L;

    public aza() {
        super(LC.cW("Voice Mod"), LC.cW("Communicate via voice with other players around you."), false, new Yv[0]);
        this.iconDimension = new aU(256, 256);
        this.names.add("Voice");
        this.forceAddMod = true;
        this.setShowInModslist(true);
        this.h(new b(l.TOP_RIGHT, 0.9953125f, 0.46944445f, 420.0f, 30.0f, 1920, 1080));
        this.aUF = new auh(this);
    }

    @Override
    public void reset() {
        super.reset();
        this.pushToTalk.reset();
        this.toggleMute.reset();
        this.toggleDeafen.reset();
        this.openSettings.reset();
        this.openMyRoom.reset();
        this.mode = ayW.VOICE_ACTIVITY;
        this.voiceThreshold = 0.7f;
        this.inputDevice = azi.coU;
        this.outputDevice = azi.coU;
        this.defaultBox.setSize(420.0f, 30.0f);
    }

    @Override
    public Map<String, Map<zu<?>, String>> getSettings(IR iR2, float f2) {
        return Collections.emptyMap();
    }

    @Override
    @Nullable
    public yM anz() {
        return new yF(db.getInstance().fI().Ac());
    }

    public boolean bng() {
        yQ yQ2 = db.getInstance().fI();
        if (!this.isEnabled()) {
            yQ2.a((yM)new qk(LC.b("Voice Mod", new Object[0]), LC.b("Enable 'Voice Mod' from the mod menu to access this feature. This will establish a connection with our Voice platform", new Object[0]), LC.b("Take me there", new Object[0]), LC.b("Cancel", new Object[0]), qk.a.CONFIRM, bl2 -> {
                yM yM2;
                if (bl2.booleanValue() && (yM2 = this.anz()) != null) {
                    yQ2.a(yM2, true);
                }
            }), true);
            return false;
        }
        if (!aza.bnx().boa()) {
            this.a(aHH.a.INFO, LC.b("A connection is being established with our Voice platform, please wait", new Object[0]));
            return false;
        }
        yM yM2 = yQ2.Ac();
        azk azk2 = aza.bny();
        Optional<azc> optional = azk2.bom();
        if (optional.isPresent()) {
            yQ2.a((yM)new yE(yM2, optional.get()), true);
        } else {
            yQ2.a((yM)new yC(yM2, azk2.boo()), true);
        }
        return true;
    }

    public void a(aHH.a a2, String string) {
        db.getInstance().fJ().a(new aHI().a(a2).lM(LC.b("Voice", new Object[0])).lN(string).byS());
    }

    public void a(azC azC2, int n2) {
        List<String> list = db.getInstance().getWrapper().getPermissions();
        if (list.contains("premiumplus")) {
            if (n2 >= azC2.boE()) {
                this.a(aHH.a.INFO, LC.b("Your room has reached its maximum capacity of {0} connected users.", azC2.boE()));
            }
            return;
        }
        boolean bl2 = list.contains("insider");
        String string = bl2 ? "Premium" : "Free";
        String string2 = bl2 ? "Premium+" : "Premium";
        String string3 = bl2 ? gP.zG.nz() : gP.zF.nz();
        String string4 = "";
        if (n2 >= azC2.boE()) {
            string4 = LC.b("Your room has reached its maximum capacity!{0}", "\n\n");
        }
        db.getInstance().fJ().a(new aHI().lM(LC.b("Attention!", new Object[0])).lN(string4 + LC.b("{0} users are limited to a maximum of {1} players in their Voice room.{2}Upgrade your rank to increase the limit.", string, azC2.boE(), "\n\n")).e(LC.b("Upgrade to {0}", string2), () -> db.minecraft.dI("https://store.badlion.net/category/premium")).lO(string3).aC(TimeUnit.SECONDS.toMillis(10L)).byS());
    }

    @Override
    public void registerKeybinds(Yr yr2) {
        super.registerKeybinds(yr2);
        yr2.a(new gn(LC.b("Voice", new Object[0]), LC.b("Push to Talk", new Object[0]), this.pushToTalk, null));
        Runnable runnable = () -> {
            yC yC2 = db.getInstance().fI().r(yC.class);
            azk azk2 = aza.bny();
            if (yC2 != null) {
                yC2.b(azk2.boo());
            } else {
                yE yE2 = db.getInstance().fI().r(yE.class);
                if (yE2 != null) {
                    aza.bny().bom().ifPresent(yE2::b);
                }
            }
        };
        yr2.a(new gn(LC.b("Voice", new Object[0]), LC.b("Toggle Mute", new Object[0]), this.toggleMute, (Function<Boolean, Boolean>)((Function)bl2 -> {
            if (bl2.booleanValue()) {
                this.bnj();
                runnable.run();
                return true;
            }
            return false;
        })));
        yr2.a(new gn(LC.b("Voice", new Object[0]), LC.b("Toggle Deafen", new Object[0]), this.toggleDeafen, (Function<Boolean, Boolean>)((Function)bl2 -> {
            if (bl2.booleanValue()) {
                this.bnk();
                runnable.run();
                return true;
            }
            return false;
        })));
        yr2.a(new gn(LC.b("Voice", new Object[0]), LC.b("Open Voice Mod", new Object[0]), this.openSettings, (Function<Boolean, Boolean>)((Function)bl2 -> {
            yM yM2;
            if (bl2.booleanValue() && ((yM2 = db.getInstance().fI().Ac()) == null || !yM2.zv())) {
                db.getInstance().fI().d(new yF(null));
                return true;
            }
            return false;
        })));
        yr2.a(new gn(LC.b("Voice", new Object[0]), LC.b("Open my Room", new Object[0]), this.openMyRoom, (Function<Boolean, Boolean>)((Function)bl2 -> {
            yM yM2;
            if (bl2.booleanValue() && ((yM2 = db.getInstance().fI().Ac()) == null || !yM2.zv())) {
                this.bng();
                return true;
            }
            return false;
        })));
    }

    @Override
    public void setEnabled(boolean bl2) {
        super.setEnabled(bl2);
        aza.bnx().gV(bl2);
    }

    @Override
    public void init() {
        super.init();
        this.registerEvent(a.TICK_EVENT);
        this.registerEvent(a.RENDER_GAME);
        this.registerEvent(a.WORLD_LOAD);
        this.registerEvent(a.SERVER_DISCONNECT);
        this.setShowInModslist(true);
        this.zc();
        aza.bnx().gV(this.isEnabled());
    }

    public void zc() {
        azi azi2 = aza.bnx();
        if (!azi2.boa()) {
            return;
        }
        azi2.a(this.mode, this.voiceThreshold);
        azi2.c(this.inputDevice);
        azi2.d(this.outputDevice);
    }

    @Override
    public void onEvent(Event event) {
        if (event instanceof fT && this.isEnabled() && aza.bnx().boa()) {
            aza.bnx().bnX();
            aza.bny().bnX();
        }
        if (event instanceof fC) {
            if (!this.isEnabled() || !aza.bnx().boa()) {
                return;
            }
            Optional<azc> optional = aza.bny().bom();
            if (!optional.isPresent()) {
                return;
            }
            String string = LC.b("You have {0} players in your voice room", optional.get().bnI().size());
            boolean bl2 = this.graphicModeSettings.iG().getValue() != false || !db.jn.Mm();
            this.fd(bl2);
            this.aUF.c(0.0f, 0.0f, this.ayg(), this.ayf(), this.graphicModeSettings.jg());
            this.a(this.renderStringId, ab.mp(string));
            this.fe(bl2);
        }
        if (event instanceof fX && this.isEnabled() && aza.bnx().boa()) {
            aza.bnx().boh().c(this);
        }
        if (event instanceof fI && this.isEnabled() && aza.bnx().boa()) {
            aza.bnx().boh().bnP();
        }
    }

    public boolean bnh() {
        return aza.bnx().bob();
    }

    public boolean bni() {
        return aza.bnx().boc();
    }

    public void gR(boolean bl2) {
        aza.bnx().gW(bl2);
    }

    public void gS(boolean bl2) {
        aza.bnx().gX(bl2);
    }

    public void bnj() {
        this.gR(!this.bnh());
    }

    public void bnk() {
        this.gS(!this.bni());
    }

    public gm bnl() {
        return this.pushToTalk;
    }

    public gm bnm() {
        return this.toggleDeafen;
    }

    public gm bnn() {
        return this.toggleMute;
    }

    public gm bno() {
        return this.openSettings;
    }

    public gm bnp() {
        return this.openMyRoom;
    }

    @NotNull
    public ayW bnq() {
        return this.mode;
    }

    public void a(@NotNull ayW ayW2) {
        this.mode = ayW2;
        aza.bnx().a(ayW2, this.voiceThreshold);
    }

    public float bnr() {
        return this.voiceThreshold;
    }

    public void dG(float f2) {
        this.voiceThreshold = f2;
        aza.bnx().a(this.mode, f2);
    }

    @NotNull
    public ayY bns() {
        return this.inputDevice;
    }

    public boolean a(ayY ayY2) {
        if (ayY2 == null) {
            ayY2 = azi.coU;
        }
        if (aza.bnx().c(ayY2)) {
            this.inputDevice = ayY2;
            return true;
        }
        return false;
    }

    @NotNull
    public ayY bnt() {
        return this.outputDevice;
    }

    public boolean b(ayY ayY2) {
        if (ayY2 == null) {
            ayY2 = azi.coU;
        }
        if (aza.bnx().d(ayY2)) {
            this.outputDevice = ayY2;
            return true;
        }
        return false;
    }

    public ayY[] bnu() {
        ArrayList<ayY> arrayList = new ArrayList<ayY>();
        arrayList.add(azi.coU);
        if (aza.bnx().boa()) {
            aza.bnx().bod().getInputDevices().stream().map(audioDevice -> new ayY(audioDevice.getDeviceName())).forEach(arrayList::add);
        }
        return arrayList.toArray(new ayY[0]);
    }

    public ayY[] bnv() {
        ArrayList<ayY> arrayList = new ArrayList<ayY>();
        arrayList.add(azi.coU);
        if (aza.bnx().boa()) {
            aza.bnx().bod().getOutputDevices().stream().map(audioDevice -> new ayY(audioDevice.getDeviceName())).forEach(arrayList::add);
        }
        return arrayList.toArray(new ayY[0]);
    }

    public void gT(boolean bl2) {
        long l2;
        if (bl2 && (l2 = System.currentTimeMillis()) - this.coE >= TimeUnit.SECONDS.toMillis(20L)) {
            this.coE = l2;
            aza.bnz().L(new azM());
        }
    }

    public MutableBoolean bnw() {
        return this.enableProximityChat;
    }

    public static azi bnx() {
        if (coB == null) {
            coB = new azi();
        }
        return coB;
    }

    public static azk bny() {
        if (coC == null) {
            coC = new azk(aza.bnz(), aza.bnx());
        }
        return coC;
    }

    public static aJc bnz() {
        if (coD == null) {
            coD = new aJc(new aJh("voiceservice", "voice-service"));
        }
        return coD;
    }

    public static aza bnA() {
        return db.getInstance().getWrapper().getActiveModProfile().getVoiceMod();
    }
}

