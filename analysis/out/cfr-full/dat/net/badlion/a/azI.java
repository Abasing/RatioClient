/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.badlion.odin.OdinEventCallback
 *  net.badlion.odin.OdinNative
 *  net.badlion.odin.settings.AudioDeviceList
 *  net.badlion.odin.settings.AudioDeviceList$AudioDevice
 *  net.badlion.odin.settings.OdinSettings
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.jetbrains.annotations.Nullable
 */
package net.badlion.a;

import java.time.Duration;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import net.badlion.a.LC;
import net.badlion.a.aHH;
import net.badlion.a.ayW;
import net.badlion.a.ayY;
import net.badlion.a.ayZ;
import net.badlion.a.azC;
import net.badlion.a.aza;
import net.badlion.a.azc;
import net.badlion.a.azd;
import net.badlion.a.aze;
import net.badlion.a.azg;
import net.badlion.a.azj;
import net.badlion.a.db;
import net.badlion.a.yF;
import net.badlion.a.yu;
import net.badlion.a.yv;
import net.badlion.odin.OdinEventCallback;
import net.badlion.odin.OdinNative;
import net.badlion.odin.settings.AudioDeviceList;
import net.badlion.odin.settings.OdinSettings;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.jetbrains.annotations.Nullable;

public class azi {
    private static final Logger LOGGER = LogManager.getLogger(azi.class);
    public static final ayY coU = new ayY("System Default");
    private static final long coV = Duration.of(10L, ChronoUnit.MINUTES).toMillis();
    private static final long coW = Duration.of(15L, ChronoUnit.MINUTES).toMillis();
    private final OdinNative coX = OdinNative.getInstance();
    private final azj coY = new azj(this);
    private boolean coZ = false;
    private boolean cpa = false;
    @Nullable
    private Boolean cpb = null;
    @Nullable
    private Boolean cpc = null;
    @Nullable
    private Boolean cpd = null;
    private boolean muted = false;
    private volatile boolean cpe = false;
    private azd cpf;
    private azg cpg;
    private volatile long cph = -1L;
    private volatile long cpi = -1L;
    private azc cpj = null;
    private aze.a cpk = null;

    boolean a(String string, azC azC2) {
        if (!this.boa()) {
            this.cpj = null;
            return true;
        }
        if (this.cpj != null) {
            throw new IllegalStateException("Attempted to join room when activeRoom != null !");
        }
        if (!this.bnU()) {
            return false;
        }
        long l2 = this.coX.JoinRoom(string, 0.0f, 0.0f, 0.0f, true, false);
        if (l2 != -1L) {
            this.cpi = -1L;
            this.cph = this.cpe ? System.currentTimeMillis() : -1L;
            this.cpj = new azc(l2, azC2);
        }
        new ayZ("odinBridge", "JoinRoom").j("roomHandle", l2).execute();
        return l2 != -1L;
    }

    private boolean bnU() {
        String string = "";
        try {
            string = db.getInstance().fo().bzY();
        }
        catch (Exception exception) {
            LOGGER.error("Error creating skin head", (Throwable)exception);
        }
        this.cpk = new aze.a(db.minecraft.lT().getUsername(), string);
        String string2 = db.iR.toJson((Object)this.cpk);
        if (!this.coX.UpdateUserExtraData(string2)) {
            new ayZ("eventCallback", "UpdateUserExtraData").j("success", false).j("json", string2).execute();
            return false;
        }
        return true;
    }

    boolean bnV() {
        if (!this.boa()) {
            this.cpj = null;
            return true;
        }
        if (this.cpj == null) {
            throw new IllegalStateException("Attempted to leave room when activeRoom == null !");
        }
        long l2 = this.cpj.getHandle();
        boolean bl2 = this.coX.LeaveRoom(l2);
        if (bl2) {
            this.cpi = -1L;
            this.cph = -1L;
            this.cpj = null;
        }
        new ayZ("odinBridge", "LeaveRoom").j("roomHandle", l2).j("success", bl2).execute();
        return bl2;
    }

    @Nullable
    azc bnW() {
        return this.cpj;
    }

    public void bnX() {
        if (!this.boa()) {
            return;
        }
        this.bnY();
        this.bnZ();
        this.bog().update();
        this.boh().update();
    }

    private void bnY() {
        if (this.cpj != null) {
            boolean bl2;
            long l2 = System.currentTimeMillis();
            boolean bl3 = this.cpi >= 0L && l2 - this.cpi >= coV;
            boolean bl4 = bl2 = this.cph >= 0L && l2 - this.cph >= coW;
            if (bl3 || bl2) {
                new ayZ("odinBridge", "autoDisconnect").j("roomHandle", this.cpj.getHandle()).j("timeSinceAlone", this.cpi).j("timeSinceDeafened", this.cph).execute();
                aza.bny().bol();
            }
        }
    }

    private void bnZ() {
        Boolean bl2 = this.muted;
        Boolean bl3 = this.cpe;
        Boolean bl4 = db.jG.k(aza.bnA().bnl().mh());
        if (bl2 != this.cpb || bl3 != this.cpc || bl4 != this.cpd) {
            this.cpb = bl2;
            this.cpc = bl3;
            this.cpd = bl4;
            aza.cox.execute(() -> {
                if (!this.boa()) {
                    return;
                }
                boolean bl5 = this.coX.SetMuted(bl2.booleanValue(), bl3.booleanValue(), bl4.booleanValue());
                if (!bl5) {
                    new ayZ("odinBridge", "SetMutedFailure").execute();
                }
            });
        }
    }

    private void reset() {
        this.cpd = null;
        this.cpc = null;
        this.cpb = null;
        this.cpj = null;
        this.cpi = -1L;
        this.cph = -1L;
        this.bog().reset();
        this.boh().reset();
    }

    public void gV(boolean bl2) {
        if (this.coZ) {
            return;
        }
        if (bl2 == this.cpa) {
            return;
        }
        if (bl2) {
            this.start();
        } else {
            this.stop();
        }
    }

    private void start() {
        if (this.cpa || this.coZ) {
            return;
        }
        this.coZ = true;
        aza aza2 = aza.bnA();
        aza.cox.execute(() -> {
            try {
                Boolean bl2 = new ayZ("odinBridge", "Startup").d(() -> this.coX.Startup((OdinEventCallback)this.coY, new OdinSettings(aza2.bnq().toOdin(), aza2.bnr())));
                if (bl2 == null || !bl2.booleanValue()) {
                    aza2.a(aHH.a.ERROR, LC.b("Failed to connect to Voice platform", new Object[0]));
                    return;
                }
                AudioDeviceList audioDeviceList = this.bod();
                List list = audioDeviceList.getInputDevices();
                List list2 = audioDeviceList.getOutputDevices();
                if (list.isEmpty() || list2.isEmpty()) {
                    new ayZ("odinBridge", "StartupError").j("info", "No audio devices").j("inputDevices", list.size()).j("outputDevices", list2.size()).execute();
                    aza2.a(aHH.a.ERROR, LC.b("Failed to initialize Voice Mod, no system audio devices found!", new Object[0]));
                    this.coX.Shutdown();
                    return;
                }
                ayY ayY2 = aza2.bns();
                ayY ayY3 = aza2.bnt();
                Optional<AudioDeviceList.AudioDevice> optional = ayY2.aI(list);
                Optional<AudioDeviceList.AudioDevice> optional2 = ayY3.aI(list2);
                if (!optional.isPresent()) {
                    new ayZ("odinBridge", "StartupWarning").j("info", "No odin input device '" + ayY2.getName() + "', reverting to default").execute();
                    aza2.a(aHH.a.WARNING, LC.b("No input audio device '{0}' found, reverting to {1}", ayY2.getName(), coU.getName()));
                    ayY2 = coU;
                    optional = ayY2.aI(list);
                }
                if (!optional2.isPresent()) {
                    new ayZ("odinBridge", "StartupWarning").j("info", "No odin output device '" + ayY3.getName() + "', reverting to default").execute();
                    aza2.a(aHH.a.WARNING, LC.b("No output audio device '{0}' found, reverting to {1}", ayY3.getName(), coU.getName()));
                    ayY3 = coU;
                    optional2 = ayY3.aI(list2);
                }
                if (!optional.isPresent() || !optional2.isPresent()) {
                    new ayZ("odinBridge", "StartupError").j("info", "No odin audio devices").j("inputDevices", list.size()).j("outputDevices", list2.size()).j("targetInputDevice", ayY2.toString()).j("targetOutputDevice", ayY3.toString()).j("odinInputDevice", optional.isPresent()).j("odinOutputDevice", optional2.isPresent()).execute();
                    aza2.a(aHH.a.ERROR, LC.b("Failed to setup Voice Mod, invalid audio devices!", new Object[0]));
                    this.coX.Shutdown();
                    return;
                }
                try {
                    boolean bl3 = this.coX.SetAudioDevice(true, optional.get().getDeviceId());
                    boolean bl4 = this.coX.SetAudioDevice(false, optional2.get().getDeviceId());
                    new ayZ("odinBridge", "StartupInitDevices").j("inputDevice", bl3).j("outputDevice", bl4).execute();
                }
                finally {
                    db.jp.c(() -> {
                        this.cpa = true;
                        return true;
                    });
                }
            }
            finally {
                db.jp.m(() -> {
                    this.coZ = false;
                    new ayZ("odinBridge", "StartupPost").execute();
                    yF yF2 = db.getInstance().fI().r(yF.class);
                    if (yF2 != null) {
                        yF2.zl();
                    }
                });
            }
        });
    }

    private void stop() {
        if (!this.cpa || this.coZ) {
            return;
        }
        if (aza.bny().bom().isPresent()) {
            aza.bny().bol();
        }
        this.coZ = true;
        new ayZ("odinBridge", "Shutdown").execute();
        this.cpa = false;
        aza.cox.execute(() -> {
            try {
                this.coX.Shutdown();
            }
            finally {
                db.jp.m(() -> {
                    this.reset();
                    this.coZ = false;
                    new ayZ("odinBridge", "ShutdownPost").execute();
                    yF yF2 = db.getInstance().fI().r(yF.class);
                    db.getInstance().fI().o(yu.class);
                    db.getInstance().fI().o(yv.class);
                    if (yF2 != null) {
                        yF2.zl();
                    }
                });
            }
        });
    }

    public boolean boa() {
        return this.cpa && !this.coZ;
    }

    public boolean c(ayY ayY2) {
        if (!this.boa()) {
            return true;
        }
        Optional<AudioDeviceList.AudioDevice> optional = ayY2.aI(this.coX.GetAudioDevices().getInputDevices());
        if (!optional.isPresent()) {
            new ayZ("odinBridge", "updateInputDevice").j("info", "No odin input device '" + ayY2.getName() + "'").execute();
            return false;
        }
        boolean bl2 = this.coX.SetAudioDevice(true, optional.get().getDeviceId());
        new ayZ("odinBridge", "updateInputDevice").j("success", bl2).execute();
        return bl2;
    }

    public boolean d(ayY ayY2) {
        if (!this.boa()) {
            return true;
        }
        Optional<AudioDeviceList.AudioDevice> optional = ayY2.aI(this.coX.GetAudioDevices().getOutputDevices());
        if (!optional.isPresent()) {
            new ayZ("odinBridge", "updateOutputDevice").j("info", "No odin output device '" + ayY2.getName() + "'").execute();
            return false;
        }
        boolean bl2 = this.coX.SetAudioDevice(false, optional.get().getDeviceId());
        new ayZ("odinBridge", "updateOutputDevice").j("success", bl2).execute();
        return bl2;
    }

    public void a(ayZ ayZ2) {
        ayZ2.j("odinActive", this.cpa);
        ayZ2.j("odinLoading", this.coZ);
    }

    public boolean bob() {
        return this.muted;
    }

    public boolean boc() {
        return this.cpe;
    }

    public void gW(boolean bl2) {
        this.muted = bl2;
    }

    public void gX(boolean bl2) {
        this.cpe = bl2;
        this.cph = bl2 ? System.currentTimeMillis() : -1L;
    }

    public void a(ayW ayW2, float f2) {
        if (!this.boa()) {
            return;
        }
        aza.cox.execute(() -> new ayZ("odinBridge", "UpdateSettings").j("setting", "micMode->" + ayW2.toString()).j("setting", "voiceThreshold->" + f2).N(() -> {
            if (this.boa()) {
                this.coX.UpdateSettings(new OdinSettings(ayW2.toOdin(), f2));
            }
        }));
    }

    boolean b(long l2, UUID uUID, long l3) {
        this.bog().a(l2, uUID, l3);
        this.boh().a(l2, uUID, l3);
        return false;
    }

    boolean g(long l2, long l3) {
        this.bog().f(l2, l3);
        this.boh().f(l2, l3);
        return false;
    }

    public AudioDeviceList bod() {
        return this.coX.GetAudioDevices();
    }

    aze.a boe() {
        return this.cpk;
    }

    void at(long l2) {
        this.cpi = l2;
    }

    public OdinNative bof() {
        return this.coX;
    }

    private azd bog() {
        if (this.cpf == null) {
            this.cpf = new azd(this);
        }
        return this.cpf;
    }

    public azg boh() {
        if (this.cpg == null) {
            this.cpg = new azg(this);
        }
        return this.cpg;
    }
}

