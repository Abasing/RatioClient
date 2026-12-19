/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Function
 *  com.google.common.collect.ImmutableList
 *  com.google.gson.JsonArray
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  org.apache.commons.lang3.mutable.MutableBoolean
 *  org.apache.commons.lang3.mutable.MutableObject
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.jetbrains.annotations.NotNull
 */
package net.badlion.a;

import com.google.common.base.Function;
import com.google.common.collect.ImmutableList;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import net.badlion.a.IR;
import net.badlion.a.LC;
import net.badlion.a.OG;
import net.badlion.a.UP;
import net.badlion.a.UV;
import net.badlion.a.UW;
import net.badlion.a.Vq;
import net.badlion.a.WJ;
import net.badlion.a.WY;
import net.badlion.a.Xl;
import net.badlion.a.Xu;
import net.badlion.a.Xv;
import net.badlion.a.YJ;
import net.badlion.a.YN;
import net.badlion.a.YO;
import net.badlion.a.Yr;
import net.badlion.a.Ys;
import net.badlion.a.Yt;
import net.badlion.a.Yv;
import net.badlion.a.Zh;
import net.badlion.a.Zp;
import net.badlion.a.aBN;
import net.badlion.a.aBP;
import net.badlion.a.aBR;
import net.badlion.a.aBX;
import net.badlion.a.aCN;
import net.badlion.a.aHT;
import net.badlion.a.aHY;
import net.badlion.a.aHf;
import net.badlion.a.axH;
import net.badlion.a.axK;
import net.badlion.a.axM;
import net.badlion.a.axN;
import net.badlion.a.axQ;
import net.badlion.a.axR;
import net.badlion.a.axS;
import net.badlion.a.axT;
import net.badlion.a.ayB;
import net.badlion.a.ayC;
import net.badlion.a.ayF;
import net.badlion.a.ayG;
import net.badlion.a.ayJ;
import net.badlion.a.ayK;
import net.badlion.a.ayN;
import net.badlion.a.ayv;
import net.badlion.a.db;
import net.badlion.a.eO;
import net.badlion.a.fC;
import net.badlion.a.fT;
import net.badlion.a.fY;
import net.badlion.a.fo;
import net.badlion.a.fw;
import net.badlion.a.gm;
import net.badlion.a.gn;
import net.badlion.a.nc;
import net.badlion.a.nd;
import net.badlion.a.qk;
import net.badlion.a.yM;
import net.badlion.a.zu;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.util.aU;
import net.badlion.clientcommon.util.ab;
import net.badlion.clientcommon.util.az;
import net.badlion.clientcommon.util.bm;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableObject;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.jetbrains.annotations.NotNull;

public class axJ
extends Ys
implements Yt {
    private static final Pattern cmM = Pattern.compile(".*?(BLCWP:[-A-Za-z0-9+/]*={0,3};).*");
    private static final Logger LOGGER = LogManager.getLogger(axJ.class);
    @aBP
    @Deprecated
    private final List<d> waypoints = new ArrayList<d>();
    @aBP
    private final List<axS> newWaypoints = new ArrayList<axS>();
    @aBP
    private axQ globalVisualOptions = new axQ();
    @aBP
    private final Xv.a openKey = Xv.a.KEY_M;
    @aBP
    private boolean migratedKeys = false;
    @aBP
    private final gm openKeybind = new gm(Xv.a.KEY_M, false, false, false);
    @aBP
    @aBX(bpW="3.6")
    private final MutableBoolean allowTemporaryApiWaypoints = new MutableBoolean(true);
    @aBP
    @aBX(bpW="3.6")
    private final MutableBoolean askToAddWaypoints = new MutableBoolean(true);
    @aBP
    private final MutableBoolean createDeathWaypoints = new MutableBoolean(false);
    @aBP
    @aBX(bpW="4.1")
    private final MutableBoolean enableBlcPartyWaypoints = new MutableBoolean(true);
    @aBP
    @aBX(bpW="4.2")
    private final MutableBoolean enableChatCoordinateParsing = new MutableBoolean(true);
    @aBP
    @aBX(bpW="4.2")
    private final MutableBoolean underlineParsedCoordinates = new MutableBoolean(false);
    @aBP
    public e expireSetting = e.NEVER;
    @aBP
    public long expiryDurationMS = -1L;
    @aBP
    public String lastSelectedGroupName = null;
    public static final WJ cmN = db.jd.dY("textures/entity/beacon_beam.png");
    public static final WJ cmO = db.jd.dY("textures/font/ascii.png");
    private static long bix;
    private static ayN cmP;
    private static aHT cmQ;
    private final transient axS cmR = new axS();
    private final transient List<bm.c> cmS = new ArrayList<bm.c>();
    private final transient Map<UUID, bm.c> cmT = new HashMap<UUID, bm.c>();
    private transient long cmU;

    public axJ() {
        super(LC.cW("Waypoints"), LC.cW("Set markers in the world to go back to later"), false, Yv.PVP);
        this.iconDimension = new aU(58, 84);
        this.setWikiUrl("https://support.badlion.net/hc/en-us/articles/360013991259-Waypoints-Mod");
        this.forceAddMod = true;
    }

    public static long blC() {
        return bix;
    }

    @Override
    public void registerKeybinds(Yr yr2) {
        if (!this.migratedKeys) {
            this.openKeybind.b(this.openKey);
            this.migratedKeys = true;
        }
        this.openKeybind.c(Xv.a.KEY_M);
        super.registerKeybinds(yr2);
        yr2.a(new gn(LC.b("Waypoints", new Object[0]), LC.b("Open Waypoints Settings", new Object[0]), this.openKeybind, (Function<Boolean, Boolean>)((Function)bl2 -> {
            if (!this.isEnabled()) {
                return false;
            }
            if (bl2.booleanValue() && db.minecraft.US() == null && !db.getInstance().fC().ayv()) {
                nc nc2 = (nc)db.getInstance().fI().k(nc.rb());
                nc2.d(this);
                return true;
            }
            return false;
        })));
    }

    @Override
    public void reset() {
        this.waypoints.clear();
        this.openKeybind.reset();
        this.allowTemporaryApiWaypoints.setValue(true);
        this.askToAddWaypoints.setValue(true);
        this.createDeathWaypoints.setValue(false);
        this.enableBlcPartyWaypoints.setValue(true);
        this.newWaypoints.clear();
        this.globalVisualOptions = new axQ();
        this.enableChatCoordinateParsing.setValue(true);
        this.underlineParsedCoordinates.setValue(false);
        this.lastSelectedGroupName = null;
        super.reset();
    }

    @Override
    public Map<String, Map<zu<?>, String>> getSettings(IR iR2, float f2) {
        return this.a(iR2, f2, this::refreshSettingsPage);
    }

    public Map<String, Map<zu<?>, String>> a(IR iR2, float f2, Runnable runnable) {
        YO yO2 = new YO(this, f2);
        yO2.a(YJ.GENERAL).a(new YN[]{new Zp(LC.b("Keybind", new Object[0]), this.openKeybind), new Zh(LC.b("Allow Mod API", new Object[0]), LC.b("Allow servers to hook into this mod and automatically create temporary waypoints.", new Object[0]), this.allowTemporaryApiWaypoints), new Zh(LC.b("Prompt Add Waypoint in Chat", new Object[0]), LC.b("Allow the client to ask you in the chat if you want to permanently save a temporary waypoint added by a server.", new Object[0]), this.askToAddWaypoints), new Zh(LC.b("Sync Extra Group With BLC Party", new Object[0]), LC.b("Will add an extra waypoint group that will be synced with BLC party members.", new Object[0]), this.enableBlcPartyWaypoints, mutableBoolean -> runnable.run()).ff("enableBlcPartyWaypoints"), new Zh(LC.b("Enable Death Waypoints", new Object[0]), this.createDeathWaypoints), new Zh(LC.b("Parse Coordinates Sent In Chat", new Object[0]), LC.b("When coordinates are sent in chat, you will{0}have the option to click on them to create a waypoint.", "\n"), this.enableChatCoordinateParsing, mutableBoolean -> runnable.run()), this.enableChatCoordinateParsing.isFalse() ? null : new Zh(LC.b("Underline Coordinates Sent In Chat", new Object[0]), this.underlineParsedCoordinates)}).a(LC.b("Edit Default Visual Options", new Object[0]), () -> db.getInstance().fI().a((yM)new ayG(null, null, runnable), true));
        float f3 = f2;
        f3 = db.getInstance().fu().hl() == nd.CENTER ? (f3 -= 16.0f) : (f3 -= 12.0f);
        MutableObject mutableObject = new MutableObject();
        ayK ayK2 = new ayK(f3, this.newWaypoints, runnable, this, () -> {
            if (mutableObject.getValue() != null) {
                ((ayJ)mutableObject.getValue()).bmX();
            }
        });
        yO2.fg(LC.b("Waypoint Groups", new Object[0])).K(ayK2).a(LC.b("Add Group", new Object[0]), () -> {
            axS axS2 = new axS();
            axS2.bms();
            this.newWaypoints.add(axS2);
            runnable.run();
        });
        yO2.fg(LC.b("Import/Export", new Object[0])).a(new ayF(LC.b("Import", new Object[0]), () -> {
            boolean bl2 = false;
            try {
                String string = db.jG.getClipboard();
                Optional<Collection<axS>> optional = axT.ld(string);
                if (optional.isPresent()) {
                    db.getInstance().fI().a((yM)new ayC(optional.get(), list -> {
                        this.newWaypoints.addAll((Collection<axS>)list);
                        this.refreshSettingsPage();
                    }), true);
                } else {
                    bl2 = true;
                }
            }
            catch (Exception exception) {
                bl2 = true;
            }
            if (bl2) {
                db.getInstance().fI().a((yM)new qk(LC.b("An error occured", new Object[0]), LC.b("Failed to load waypoints from your clipboard!", new Object[0]), LC.b("OK", new Object[0]), null, null), true);
            }
        }, LC.b("Export", new Object[0]), () -> db.getInstance().fI().a((yM)new ayB(this.blH()), true)));
        if (this.enableBlcPartyWaypoints.isTrue() && cmP != null) {
            mutableObject.setValue((Object)ayJ.a(f3, this::refreshSettingsPage, (axS)cmP, null, this, ayK2::bmX));
            yO2.fg(LC.b("BLC Party Sync", new Object[0])).K((zu)mutableObject.getValue());
        }
        return yO2.r(this);
    }

    @Override
    public void init() {
        this.registerEvent(net.badlion.clientcommon.event.a.WORLD_SWITCH);
        this.registerEvent(net.badlion.clientcommon.event.a.MOTION_UPDATE);
        this.registerEvent(net.badlion.clientcommon.event.a.SERVER_JOIN);
        this.registerEvent(net.badlion.clientcommon.event.a.SINGLEPLAYER_JOIN);
        this.registerEvent(net.badlion.clientcommon.event.a.WORLD_RENDER);
        this.registerEvent(net.badlion.clientcommon.event.a.SERVER_DISCONNECT);
        this.registerEvent(net.badlion.clientcommon.event.a.SINGLEPLAYER_DISCONNECT);
        this.registerEvent(net.badlion.clientcommon.event.a.PLAYER_DIED);
        this.registerEvent(net.badlion.clientcommon.event.a.CHAT_RECEIVED);
        this.registerEvent(net.badlion.clientcommon.event.a.TICK_EVENT);
        db.minecraft.Vl().a(new a());
        db.minecraft.Vl().a(new c());
        db.minecraft.Vl().a(new axM());
        if (!this.waypoints.isEmpty()) {
            axS axS2 = this.p("Migrated", false);
            for (d d2 : this.waypoints) {
                if (d2.backgroundColor == null) {
                    d2.backgroundColor = new aCN(0x68000000);
                }
                if (d2.fancyFont == null) {
                    d2.fancyFont = new az(false);
                }
                if (d2.dimensionSpecific == null) {
                    d2.dimensionSpecific = new az(true);
                }
                if (d2.beamColor == null) {
                    d2.beamColor = new aCN(0x68000000);
                }
                if (d2.beamMode == null) {
                    d2.beamMode = b.SINGLE;
                }
                if (d2.toBedrock == null) {
                    d2.toBedrock = new az(false);
                }
                if (d2.mapMarker == null) {
                    d2.mapMarker = aBR.DOT;
                }
                if (d2.mapMarkerColor == null) {
                    d2.mapMarkerColor = new aCN(0x68000000);
                }
                if (d2.directionMarker == null) {
                    d2.directionMarker = aBR.DOT;
                }
                if (d2.directionMarkerColor == null) {
                    d2.directionMarkerColor = new aCN(0x68000000);
                }
                try {
                    axR axR2 = new axR(d2);
                    axS2.a(axR2);
                }
                catch (Throwable throwable) {}
            }
            this.waypoints.clear();
        }
        super.init();
    }

    @Override
    public void onEvent(Event event) {
        Object object;
        Object object2;
        if (event instanceof fC && this.isEnabled() && !this.isForceDisabled()) {
            this.globalVisualOptions.tickColors();
            this.blE().forEach(axS2 -> {
                if (!axS2.isEnabled()) {
                    return;
                }
                if (axS2.bmm() != null) {
                    axS2.bmm().tickColors();
                }
                for (axR axR2 : axS2.bmu()) {
                    if (!axR2.h((axS)axS2) || axR2.bmm() == null) continue;
                    axR2.bmm().tickColors();
                }
            });
        }
        if (event instanceof fY && this.isEnabled()) {
            this.blE().forEach(axH::c);
            axH.c(this.cmR);
        }
        if (event instanceof fo && ((fo)(object2 = (fo)event)).kw().lb()) {
            bix = System.currentTimeMillis();
            this.blE().forEach(axS2 -> {
                axS2.cnn = -1;
            });
        }
        if (event instanceof fw && this.createDeathWaypoints.isTrue() && System.currentTimeMillis() - this.cmU > 5000L) {
            object2 = db.minecraft.UP();
            object = new axR();
            ((axR)object).setName("Death @ " + new SimpleDateFormat().format(new Date()));
            ((axR)object).B(object2.lO());
            ((axR)object).C(object2.lP());
            ((axR)object).D(object2.lQ());
            ((axR)object).bmo();
            this.p("Deaths", false).a((axR)object);
            this.cmU = System.currentTimeMillis();
        }
        if (event instanceof eO) {
            Xl xl2;
            object2 = (eO)event;
            object = ((eO)object2).kE().ajp();
            Matcher matcher = cmM.matcher((CharSequence)object);
            if (matcher.matches()) {
                String string = matcher.group(1);
                Xl xl3 = ab.mr(LC.b("{0}[BLC] {1}Click to import waypoints from the following chat message:", new Object[]{WY.AQUA, WY.GREEN})).b(UV.a.RUN_COMMAND, "/blcwpimport " + string).b(UW.a.SHOW_TEXT, ab.mr(LC.b("Click!", new Object[0])));
                db.minecraft.UP().f(xl3);
            } else if (this.enableChatCoordinateParsing.isTrue() && (xl2 = axN.cmY.b(((eO)object2).kE(), this.underlineParsedCoordinates.booleanValue())) != null) {
                ((eO)object2).b(xl2);
            }
        }
        if (event instanceof fT) {
            long l2 = System.currentTimeMillis();
            this.blE().forEach(axS2 -> axS2.bmu().stream().filter(axR2 -> axR2 != null && axR2.bmq() != -1L && l2 >= axR2.bmq()).collect(Collectors.toList()).forEach(axS2::b));
            this.blF();
        }
        super.onEvent(event);
    }

    private void blD() {
        this.cmR.bmu().clear();
        for (bm.c c2 : this.cmS) {
            this.cmR.a(c2.bCe());
        }
    }

    public Stream<axS> blE() {
        if (cmP != null && this.enableBlcPartyWaypoints.isTrue()) {
            return Stream.concat(this.newWaypoints.stream(), Stream.of(cmP));
        }
        return this.newWaypoints.stream();
    }

    private axS p(String string, boolean bl2) {
        Optional<axS> optional = this.newWaypoints.stream().filter(axS2 -> axS2.getName().equals(string)).findFirst();
        if (optional.isPresent()) {
            return optional.get();
        }
        axS axS3 = new axS();
        axS3.lc(string);
        if (!bl2) {
            axS3.bmx().b(ayv.TYPE).setValue(false);
        } else {
            axS3.bms();
        }
        this.newWaypoints.add(axS3);
        return axS3;
    }

    public void blF() {
        OG oG2 = db.getInstance().fl();
        aHT aHT2 = oG2.Ru();
        if (aHT2 != cmQ) {
            cmQ = aHT2;
            if (aHT2 == null) {
                cmP = null;
            } else {
                cmP = new ayN((string, string2) -> db.jp.l(() -> oG2.Rx().a(oG2.Rv(), new aHY("waypoints-sync", db.iR.toJson(Arrays.asList(string, string2))))), aHT2.bza().getUuid().equals(db.getInstance().getWrapper().getBadlionUUID()));
                cmP.lc("BLC Party Sync Group");
                cmP.bmx().b(ayv.TYPE).setValue(false);
            }
            if (nc.Gl == this) {
                this.refreshSettingsPage();
            }
        }
        if (cmP != null && aHT2 != null) {
            cmP.gP(aHT2.bza().getUuid().equals(db.getInstance().getWrapper().getBadlionUUID()));
        }
    }

    public void kZ(String string) {
        db.jp.b(() -> {
            try {
                List list = (List)db.iR.fromJson(string, new axK(this).getType());
                String string2 = (String)list.get(0);
                String string3 = (String)list.get(1);
                cmP.ab(string2, string3);
            }
            catch (Throwable throwable) {
                LOGGER.error((Object)throwable);
            }
        }, 0L);
    }

    @Override
    public void h(JsonObject jsonObject) {
        if (this.allowTemporaryApiWaypoints.isFalse() || !this.isEnabled()) {
            return;
        }
        String string = jsonObject.get("action").getAsString();
        if ("add".equalsIgnoreCase(string)) {
            UP uP2 = db.minecraft.UP();
            if (uP2 == null || uP2.kA() == null) {
                return;
            }
            if (!jsonObject.has("waypoints")) {
                return;
            }
            JsonArray jsonArray = jsonObject.get("waypoints").getAsJsonArray();
            for (JsonElement jsonElement : jsonArray) {
                bm.c c2 = (bm.c)db.iR.fromJson(jsonElement, bm.c.class);
                if (c2 == null) continue;
                this.cmS.add(c2);
                this.blD();
                if (c2.bCh()) continue;
                Xl xl2 = ab.a(ab.a("[BLC] ", WY.YELLOW), ab.mr(LC.b("Waypoint named {0} was added by this server.", "\u00a76" + WY.getTextWithFormattingCodesFromAmpersand(c2.getName()) + "\u00a7e")));
                db.minecraft.UP().f(xl2);
                if (!this.askToAddWaypoints.isTrue() || !c2.bCg()) continue;
                UUID uUID = UUID.randomUUID();
                this.cmT.put(uUID, c2);
                Xl xl3 = ab.b(LC.b("Click to permanently add this waypoint!", new Object[0]), WY.GREEN, 2).b(UV.a.RUN_COMMAND, "/blcwp " + uUID);
                db.minecraft.UP().f(xl3);
            }
        } else if ("delete".equalsIgnoreCase(string)) {
            int n2 = jsonObject.get("waypointId").getAsInt();
            bm.c c3 = null;
            for (bm.c c4 : this.cmS) {
                if (c4.getId() != (long)n2) continue;
                c3 = c4;
                break;
            }
            if (c3 == null) {
                return;
            }
            this.cmS.remove(c3);
            this.blD();
        } else if ("reset".equalsIgnoreCase(string)) {
            this.cmS.clear();
            this.blD();
        }
    }

    @Override
    public void anD() {
        this.cmS.clear();
        this.blD();
    }

    public axQ blG() {
        return this.globalVisualOptions;
    }

    public List<axS> blH() {
        return this.newWaypoints;
    }

    public void E(UUID uUID) {
        bm.c c2 = this.cmT.get(uUID);
        if (c2 == null) {
            return;
        }
        axR axR2 = new axR();
        axR2.setName(WY.getTextWithoutFormattingCodes(c2.getName()));
        axR2.B(c2.bCf().getX());
        axR2.C(c2.bCf().getY());
        axR2.D(c2.bCf().lg());
        axR2.bmo();
        axS axS2 = this.p("Server Waypoints", false);
        axS2.a(axR2);
        this.cmT.remove(uUID);
        this.cmS.remove(c2);
        this.blD();
        String string = (Object)((Object)WY.YELLOW) + "\u00a7l[BLC] \u00a7a" + LC.b("Added waypoint {0} to your waypoints mod!", "\u00a72" + axR2.getName() + "\u00a7a");
        Xl xl2 = ab.mp(string);
        Xu xu2 = xl2.ajw();
        xu2.f(WY.GREEN);
        xl2.c(xu2);
        db.minecraft.UP().f(xl2);
    }

    static {
        cmP = null;
        cmQ = null;
    }

    @aBN
    public static enum e {
        NEVER(LC.cW("Never")),
        SECONDS(LC.cW("Seconds")),
        MINUTES(LC.cW("Minutes")),
        HOURS(LC.cW("Hours"));

        private final String label;

        private e(String string2) {
            this.label = string2;
        }

        public String getDisplay() {
            return LC.translate(this.label, new Object[0]);
        }

        public long getTimeMS(String string) {
            int n2;
            if (string == null || string.trim().isEmpty() || this == NEVER) {
                return -1L;
            }
            try {
                n2 = Integer.parseInt(string);
            }
            catch (Exception exception) {
                return -1L;
            }
            switch (this) {
                case SECONDS: {
                    return TimeUnit.SECONDS.toMillis(n2);
                }
                case MINUTES: {
                    return TimeUnit.MINUTES.toMillis(n2);
                }
                case HOURS: {
                    return TimeUnit.HOURS.toMillis(n2);
                }
            }
            return -1L;
        }

        public String formatTime(long l2) {
            if (this == NEVER || l2 == -1L) {
                return "";
            }
            switch (this) {
                case SECONDS: {
                    return String.valueOf(TimeUnit.MILLISECONDS.toSeconds(l2));
                }
                case MINUTES: {
                    return String.valueOf(TimeUnit.MILLISECONDS.toMinutes(l2));
                }
                case HOURS: {
                    return String.valueOf(TimeUnit.MILLISECONDS.toHours(l2));
                }
            }
            return "";
        }
    }

    public class c
    implements Vq.a {
        @Override
        public String getCommandName() {
            return "blcwpimport";
        }

        @Override
        public int abK() {
            return 0;
        }

        @Override
        public String abL() {
            return "/" + this.getCommandName() + " <id>";
        }

        @Override
        public List<String> abM() {
            return ImmutableList.of();
        }

        @Override
        public void i(String[] stringArray) {
            if (stringArray.length == 0) {
                return;
            }
            boolean bl2 = false;
            try {
                Optional<Collection<axS>> optional = axT.ld(stringArray[0]);
                if (optional.isPresent()) {
                    db.getInstance().fI().a((yM)new ayC(optional.get(), list -> {
                        axJ.this.newWaypoints.addAll(list);
                        nc nc2 = (nc)db.getInstance().fI().k(nc.rb());
                        nc2.d(axJ.this);
                    }), true);
                } else {
                    bl2 = true;
                }
            }
            catch (Exception exception) {
                bl2 = true;
            }
            if (bl2) {
                db.getInstance().fI().a((yM)new qk(LC.b("An error occured", new Object[0]), LC.b("Failed to load waypoints from your clipboard!", new Object[0]), LC.b("OK", new Object[0]), null, null), true);
            }
        }

        @Override
        @NotNull
        public List<String> j(String[] stringArray) {
            return ImmutableList.of();
        }

        @Override
        public boolean isEnabled() {
            return db.getInstance().getActiveModProfile().getWaypoints().isEnabled();
        }
    }

    public static class a
    implements Vq.a {
        @Override
        public String getCommandName() {
            return "blcwp";
        }

        @Override
        public int abK() {
            return 0;
        }

        @Override
        public String abL() {
            return "/" + this.getCommandName() + " <id>";
        }

        @Override
        public List<String> abM() {
            return ImmutableList.of();
        }

        @Override
        public void i(String[] stringArray) {
            if (stringArray.length == 0) {
                return;
            }
            try {
                UUID uUID = UUID.fromString(stringArray[0]);
                db.getInstance().getActiveModProfile().getWaypoints().E(uUID);
            }
            catch (Exception exception) {
                db.minecraft.UP().f(ab.a("You provided an invalid waypoint cache ID!", WY.RED));
            }
        }

        @Override
        @NotNull
        public List<String> j(String[] stringArray) {
            return ImmutableList.of();
        }

        @Override
        public boolean isEnabled() {
            return db.getInstance().getActiveModProfile().getWaypoints().isEnabled();
        }
    }

    @Deprecated
    public static class d
    implements aHf {
        @aBP
        private final az global;
        @aBP
        private az dimensionSpecific;
        @aBP
        private final az minimapMod;
        @aBP
        public final az directionMod;
        @aBP
        private final az beamMarker;
        @aBP
        private final az textMarker;
        @aBP
        private final az enabled;
        @aBP
        private az fancyFont;
        @aBP
        private double x;
        @aBP
        private double y;
        @aBP
        private double z;
        @aBP
        private final int dimension;
        @aBP
        private final aCN nameColor;
        @aBP
        private aCN backgroundColor;
        @aBP
        private aCN beamColor;
        @aBP
        private String name;
        @aBP
        private final String server;
        @aBP
        private b beamMode;
        @aBP
        private az toBedrock;
        @aBP
        public aBR mapMarker;
        @aBP
        private aCN mapMarkerColor;
        @aBP
        private aBR directionMarker;
        @aBP
        private aCN directionMarkerColor;
        @aBP
        private String singleplayerWorldName;
        @aBP
        private boolean isDeathWaypoint;
        private transient boolean subMenuOpen = false;
        private transient boolean cmX = false;

        public d(String string, double d2, double d3, double d4, boolean bl2, boolean bl3, int n2, String string2) {
            this.global = new az(bl2);
            this.dimensionSpecific = new az(bl3);
            this.name = string;
            this.x = d2;
            this.y = d3;
            this.z = d4;
            this.server = string2;
            this.nameColor = new aCN(-1);
            this.backgroundColor = new aCN(0x68000000);
            this.beamColor = new aCN(0x68000000);
            this.enabled = new az(true);
            this.textMarker = new az(true);
            this.beamMarker = new az(false);
            this.minimapMod = new az(false);
            this.directionMod = new az(false);
            this.fancyFont = new az(true);
            this.dimension = n2;
            this.beamMode = b.SINGLE;
            this.toBedrock = new az(false);
            this.mapMarker = aBR.DOT;
            this.mapMarkerColor = new aCN(-16777216);
            this.directionMarker = aBR.DOT;
            this.directionMarkerColor = new aCN(-16777216);
        }

        @Override
        public boolean isEnabled() {
            return this.enabled.isTrue();
        }

        @Override
        public void setEnabled(boolean bl2) {
            this.enabled.setValue(bl2);
        }

        @Override
        public String apv() {
            return this.name;
        }

        @Override
        public String aqI() {
            return this.name;
        }

        public double getX() {
            return this.x;
        }

        public double getY() {
            return this.y;
        }

        public double lg() {
            return this.z;
        }

        @Override
        public String getName() {
            return this.name;
        }

        @Override
        public void setName(String string) {
            this.name = string;
        }

        @Override
        public boolean aqJ() {
            return this.subMenuOpen;
        }

        @Override
        public void eH(boolean bl2) {
            this.subMenuOpen = bl2;
        }

        @Override
        public boolean aqK() {
            return this.cmX;
        }

        @Override
        public void eI(boolean bl2) {
            this.cmX = bl2;
        }

        public aCN blJ() {
            return this.mapMarkerColor;
        }

        public aBR aww() {
            return this.directionMarker;
        }

        public aCN blK() {
            return this.directionMarkerColor;
        }

        public aCN Ic() {
            return this.backgroundColor;
        }

        public aCN blL() {
            return this.nameColor;
        }

        public az blM() {
            return this.textMarker;
        }

        public az blN() {
            return this.global;
        }

        public az blO() {
            return this.dimensionSpecific;
        }

        public int getDimension() {
            return this.dimension;
        }

        public az blP() {
            return this.fancyFont;
        }

        public az blQ() {
            return this.beamMarker;
        }

        public az blR() {
            return this.toBedrock;
        }

        public aCN blS() {
            return this.beamColor;
        }

        public b blT() {
            return this.beamMode;
        }

        public boolean blU() {
            return this.isDeathWaypoint;
        }

        public MutableBoolean blV() {
            return this.minimapMod;
        }

        public String getServer() {
            return this.server;
        }

        public String VK() {
            return this.singleplayerWorldName;
        }

        public MutableBoolean getEnabled() {
            return this.enabled;
        }
    }

    public static enum b {
        SINGLE,
        BEACON,
        MATRIX;

    }
}

