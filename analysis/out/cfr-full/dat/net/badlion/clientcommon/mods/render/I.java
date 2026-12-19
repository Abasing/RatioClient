/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Function
 *  com.google.common.collect.Sets
 *  org.apache.commons.codec.binary.Base64
 *  org.apache.commons.lang3.StringUtils
 *  org.apache.commons.lang3.mutable.MutableBoolean
 *  org.apache.commons.lang3.mutable.MutableDouble
 *  org.apache.http.client.methods.CloseableHttpResponse
 *  org.apache.http.client.methods.HttpGet
 *  org.apache.http.client.methods.HttpUriRequest
 */
package net.badlion.clientcommon.mods.render;

import com.google.common.base.Function;
import com.google.common.collect.Sets;
import java.awt.image.BufferedImage;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.regex.Pattern;
import javax.imageio.ImageIO;
import net.badlion.a.Ah;
import net.badlion.a.Ar;
import net.badlion.a.EI;
import net.badlion.a.EO;
import net.badlion.a.FC;
import net.badlion.a.IR;
import net.badlion.a.LC;
import net.badlion.a.UP;
import net.badlion.a.VH;
import net.badlion.a.WJ;
import net.badlion.a.WW;
import net.badlion.a.WX;
import net.badlion.a.WY;
import net.badlion.a.Xl;
import net.badlion.a.Xt;
import net.badlion.a.Xu;
import net.badlion.a.Xv;
import net.badlion.a.YJ;
import net.badlion.a.YN;
import net.badlion.a.YO;
import net.badlion.a.YQ;
import net.badlion.a.Yl;
import net.badlion.a.Yr;
import net.badlion.a.Ys;
import net.badlion.a.Yv;
import net.badlion.a.ZU;
import net.badlion.a.ZV;
import net.badlion.a.Ze;
import net.badlion.a.Zh;
import net.badlion.a.Zi;
import net.badlion.a.Zl;
import net.badlion.a.Zp;
import net.badlion.a.Zs;
import net.badlion.a.aBP;
import net.badlion.a.aBX;
import net.badlion.a.aCN;
import net.badlion.a.aHH;
import net.badlion.a.aHI;
import net.badlion.a.aHe;
import net.badlion.a.aKv;
import net.badlion.a.db;
import net.badlion.a.eO;
import net.badlion.a.eP;
import net.badlion.a.fC;
import net.badlion.a.fT;
import net.badlion.a.fa;
import net.badlion.a.fc;
import net.badlion.a.gm;
import net.badlion.a.gn;
import net.badlion.a.zt;
import net.badlion.a.zu;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.mods.render.J;
import net.badlion.clientcommon.util.aP;
import net.badlion.clientcommon.util.aU;
import net.badlion.clientcommon.util.ab;
import net.badlion.clientcommon.util.ad;
import net.badlion.clientcommon.util.az;
import net.badlion.clientcommon.util.cb;
import net.badlion.clientcommon.util.ck;
import net.badlion.clientcommon.util.cm;
import net.badlion.clientcommon.util.p;
import net.badlion.clientcommon.util.x;
import org.apache.commons.codec.binary.Base64;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableDouble;
import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.client.methods.HttpUriRequest;

public class I
extends Ys {
    private static final long cak = 1000L;
    private static final Pattern cal = Pattern.compile("^(.)\\1\\1\\1\\1\\1+");
    public static boolean cam = false;
    @aBP
    private final aCN chatBackgroundColor = new aCN(0x7F000000);
    @aBP
    @Deprecated
    private final az textBackgroundShadow = new az(true);
    @aBP
    private final az timeStamp24h = new az(true);
    @aBP
    private final az timeStampBold = new az(false);
    @aBP
    private final az antiSpam = new az(false);
    @aBP
    @aBX(bpW="3.15")
    private final MutableDouble maxMessagesForSorSpam = new MutableDouble(4.0);
    @aBP
    @aBX(bpW="3.15")
    private final az ignoreClickableMessagesForSpawn = new az(true);
    @aBP
    @Deprecated
    private final e timeStampColor = e.WHITE;
    @aBP
    private final az infiniteHistory = new az(false);
    @aBP
    private final MutableDouble historyLength = new MutableDouble(100.0);
    @aBP
    private final az emphasizeUsername = new az(false);
    @aBP
    private final az boldEffect = new az(false);
    @aBP
    private final az underlineEffect = new az(false);
    @aBP
    private final az italicsEffect = new az(false);
    @aBP
    @Deprecated
    private final e usernameColor = e.WHITE;
    @aBP
    private final az soundEffect = new az(false);
    @aBP
    private final Xv.a toggleChatKey = Xv.a.KEY_UNKNOWN;
    @aBP
    private final Xv.a copyCoordsKey = Xv.a.KEY_UNKNOWN;
    @aBP
    private final gm toggleChatKeybind = new gm();
    @aBP
    private final gm copyCoordsKeybind = new gm();
    @aBP
    @aBX(bpW="3.11")
    private final gm copyMessageKeybind = new gm(Xv.a.KEY_MOUSE_MIDDLE, false, false, true);
    @aBP
    @aBX(bpW="3.5")
    private final MutableBoolean moveChatRightAboveHearts = new MutableBoolean(false);
    @aBP
    @aBX(bpW="3.5")
    private final az smoothChat = new az(false);
    @aBP
    @aBX(bpW="3.5")
    private final MutableDouble smoothChatSpeed = new MutableDouble(0.25);
    @aBP
    @aBX(bpW="3.6")
    private final az noCloseMyChat = new az(false);
    @aBP
    @aBX(bpW="3.12")
    private final az vanillaFont = new az(false);
    @aBP
    @aBX(bpW="3.15")
    private final az hypixelTabComplete = new az(false);
    @aBP
    @aBX(bpW="3.16")
    private final List<d> commandAliases = new ArrayList<d>();
    @aBP
    private f timeStampType = f.NONE;
    @aBP
    private boolean migratedKeys = false;
    @aBP
    @ZU(apb=8, apc=ZV.MCCOLOR_TO_ENUMCHAT, apd={"usernameColor"})
    private WY usernameColorMC = WY.WHITE;
    @aBP
    @ZU(apb=8, apc=ZV.MCCOLOR_TO_ENUMCHAT, apd={"timeStampColor"})
    private WY timeStampColorMC = WY.WHITE;
    @aBP
    @aBX(bpW="3.16")
    private final MutableBoolean imagePreview = new MutableBoolean(true);
    @aBP
    @aBX(bpW="3.16")
    private final MutableBoolean imagePreviewFullscreenAnimation = new MutableBoolean(false);
    @aBP
    @aBX(bpW="3.16")
    private final MutableBoolean hypixelLongerChatLength = new MutableBoolean(true);
    @aBP
    @aBX(bpW="3.16")
    private final MutableBoolean singleplayerLongerChatLength = new MutableBoolean(true);
    private transient String username;
    private transient SimpleDateFormat timestampFormat;
    private transient boolean can;
    private transient String cao;
    private transient long cap;
    private transient String caq;
    private final transient String[] car = new String[]{"https://i.imgur.com/", "https://i.badlion.net/", "https://cdn.discordapp.com/"};
    private final transient HashMap<String, a> cas = new HashMap();
    private transient int adj = 0;

    public I() {
        super(LC.cW("Chat"), LC.cW("Customize your vanilla chat interface"), true, new Yv[0]);
        this.iconDimension = new aU(92, 82);
        this.setWikiUrl("https://support.badlion.net/hc/en-us/articles/360013931560-Chat-Mod");
        this.forceAddMod = true;
    }

    /*
     * WARNING - void declaration
     */
    public boolean b(List<String> list, int n2, int n3) {
        void var6_9;
        if (!this.isEnabled() || this.imagePreview.isFalse()) {
            return false;
        }
        StringBuilder stringBuilder = new StringBuilder();
        for (String object2 : list) {
            stringBuilder.append(WY.getTextWithoutFormattingCodes(object2).trim());
        }
        Object object3 = stringBuilder.toString();
        if (!((String)object3).startsWith("https://")) {
            return false;
        }
        if (((String)object3).startsWith("https://imgur.com/")) {
            object3 = ((String)object3).replace("https://imgur.com/", "https://i.imgur.com/") + ".png";
        }
        if (!(((String)object3).endsWith(".png") || ((String)object3).endsWith(".jpeg") || ((String)object3).endsWith(".jpg"))) {
            return false;
        }
        if (!this.ku((String)object3)) {
            return false;
        }
        if (this.cas.containsKey(object3)) {
            a a2 = this.cas.get(object3);
        } else {
            a a3 = new a((String)object3);
            a3.load();
            this.cas.put((String)object3, a3);
        }
        var6_9.bB(n2, n3);
        return true;
    }

    private boolean ku(String string) {
        for (String string2 : this.car) {
            if (!string.startsWith(string2)) continue;
            return true;
        }
        return false;
    }

    @Override
    public void init() {
        this.registerEvent(net.badlion.clientcommon.event.a.RENDER_GAME);
        this.registerEvent(net.badlion.clientcommon.event.a.MOTION_UPDATE);
        this.registerEvent(net.badlion.clientcommon.event.a.CHAT_RECEIVED);
        this.registerEvent(net.badlion.clientcommon.event.a.CHAT_SENT);
        this.registerEvent(net.badlion.clientcommon.event.a.GUI_CLICK_MOUSE);
        this.registerEvent(net.badlion.clientcommon.event.a.TICK_EVENT);
        this.registerEvent(net.badlion.clientcommon.event.a.GUI_KEY_PRESS);
        if (this.timeStampType != f.NONE) {
            this.pN();
        }
        this.copyMessageKeybind.a(Xv.a.KEY_MOUSE_MIDDLE, false, false, true);
        this.username = db.minecraft.lT().getUsername();
        this.chatBackgroundColor.init();
        super.init();
    }

    @Override
    public Map<String, Map<zu<?>, String>> getSettings(IR iR2, float f3) {
        YO yO2 = new YO(this, f3);
        YQ yQ2 = yO2.a(YJ.GENERAL);
        yQ2.a(new Zh(LC.b("24 Hour", new Object[0]), this.timeStamp24h), new Zh(LC.b("Bold", new Object[0]), this.timeStampBold), new Zh(LC.b("Anti-Spam", new Object[0]), LC.b("Hide duplicate messages, and add an indicator next to them showing how many times they appeared.", new Object[0]), this.antiSpam, this.refreshSettingsPageCallback()));
        if (this.antiSpam.isTrue()) {
            yQ2.a(new Zl(LC.b("Anti-Spam - Max Messages Between", new Object[0]), LC.b("Only hide duplicate messages if they have been sent again within an x amount of other messages.", new Object[0]), this.maxMessagesForSorSpam, 0.0f, 10.0f, 1.0f), new Zh(LC.b("Anti-Spam - Ignore Clickable Messages", new Object[0]), LC.b("Only hide duplicate messages if they do not contain clickable functions.", new Object[0]), this.ignoreClickableMessagesForSpawn));
        }
        yQ2.a(new Zh(LC.b("Infinite History", new Object[0]), this.infiniteHistory), new Ze<f>(LC.b("Time Format", new Object[0]), this.timeStampType, f.values(), f2 -> {
            this.timeStampType = f2;
            this.pN();
        }, f2 -> {
            if (f2 != f.NONE) {
                return f2.getPreview(this.timeStamp24h.booleanValue());
            }
            return LC.b("None", new Object[0]);
        }), new Zl(LC.b("History Length", new Object[0]), this.historyLength, 10.0f, 500.0f, 5.0f));
        yO2.a(YJ.COLOR).a(new Zs(LC.b("Background", new Object[0]), this.chatBackgroundColor).aoK(), new Zi(LC.b("Time", new Object[0]), this.timeStampColorMC, wY2 -> {
            this.timeStampColorMC = wY2;
        }));
        yO2.fg(LC.b("Highlight", new Object[0])).a(new YN[]{new Zh(LC.b("Highlight Username In Chat", new Object[0]), this.emphasizeUsername, mutableBoolean -> this.refreshSettingsPage())});
        if (this.emphasizeUsername.booleanValue()) {
            yO2.fg(LC.b("Highlight", new Object[0])).a(new Zh(LC.b("Username Bold Effect", new Object[0]), this.boldEffect), new Zh(LC.b("Username Underline Effect", new Object[0]), this.underlineEffect), new Zh(LC.b("Username Italic Effect", new Object[0]), this.italicsEffect), new Zh(LC.b("Username Notification Sound", new Object[0]), this.soundEffect), new Zi(LC.b("Username Color", new Object[0]), this.usernameColorMC, wY2 -> {
                this.usernameColorMC = wY2;
            }));
        }
        YQ yQ3 = yO2.fg(LC.b("Image Preview", new Object[0]));
        yQ3.a((YN<?, ?>)new Zh(LC.b("Preview Hovered Images", new Object[0]), this.imagePreview, mutableBoolean -> this.refreshSettingsPage()));
        if (this.imagePreview.isTrue()) {
            yQ3.a((YN<?, ?>)new Zh(LC.b("Animate Fullscreen (shift)", new Object[0]), this.imagePreviewFullscreenAnimation));
        }
        yO2.a(YJ.ADVANCED).a(new Zh(LC.b("Tab Complete Party & Guild Members", new Object[0]), LC.b("Allows you to tab complete players in your Hypixel party and guild", new Object[0]), this.hypixelTabComplete), new Zh(LC.b("Force Vanilla Font", new Object[0]), this.vanillaFont), db.getInstance().fr().is1_8() ? new Zh(LC.b("Move Chat Above Hearts", new Object[0]), this.moveChatRightAboveHearts) : null, new Zh(LC.b("No Close My Chat", new Object[0]), this.noCloseMyChat), new Zh(LC.b("Smooth Chat", new Object[0]), this.smoothChat), new Zl(LC.b("Smooth Chat Speed", new Object[0]), this.smoothChatSpeed, 0.05f, 1.0f, 0.05f), new Zp(LC.b("Toggle Chat", new Object[0]), this.toggleChatKeybind), new Zp(LC.b("Copy Coordinates", new Object[0]), this.copyCoordsKeybind), new Zp(LC.b("Copy Hovered Chat Message", new Object[0]), this.copyMessageKeybind), new Zh(LC.b("1.11 Chat length on 1.8.9 (Hypixel only)", new Object[0]), this.hypixelLongerChatLength), new Zh(LC.b("Super long chat length (SinglePlayer only)", new Object[0]), this.singleplayerLongerChatLength));
        yO2.fg(LC.b("Command Aliases", new Object[0])).a(LC.b("New Alias", new Object[0]), LC.b("Allows you to remap commands, for example alias /h -> command /hub,{0}when you type /h in chat, the actual command that gets sent to the server is /hub.", "\n"), () -> {
            d d2 = new d(null);
            d2.setEnabled(true);
            this.commandAliases.add(d2);
            this.refreshSettingsPage();
        }, true).K(new FC(this, f3, this.commandAliases, aHf2 -> {
            if (aHf2 instanceof d) {
                this.commandAliases.remove(aHf2);
            }
        }, (aHf2, f2) -> {
            ArrayList arrayList = new ArrayList();
            if (!(aHf2 instanceof d)) {
                return arrayList;
            }
            d d2 = (d)aHf2;
            arrayList.add(((zt)((zt)new zt().bT("mod-list-options-option-sub-option-anchor")).h(f2.floatValue() - 20.0f, 30.0f, f2.floatValue() - 20.0f, 300.0f)).d(new zu[]{new Ah(LC.b("Alias", new Object[0])).bT("mod-list-options-option-sub-option-label"), ((EI)((EI)((EI)((EI)((EI)new EI().bT("mod-list-options-option-sub-option-input-container")).f("mod-list-options-option-sub-option-input-container-text")).c(EO.aff)).z(string -> {
                if ((string = string.trim()).replaceAll("/+", "").trim().isEmpty()) {
                    return;
                }
                d2.alias = string;
            })).A(string -> this.refreshSettingsPage())).ck(d2.getAlias())}));
            arrayList.add(((zt)((zt)new zt().bT("mod-list-options-option-sub-option-anchor")).h(f2.floatValue() - 20.0f, 30.0f, f2.floatValue() - 20.0f, 300.0f)).d(new zu[]{new Ah(LC.b("Command", new Object[0])).bT("mod-list-options-option-sub-option-label"), ((EI)((EI)((EI)((EI)((EI)new EI().bT("mod-list-options-option-sub-option-input-container")).f("mod-list-options-option-sub-option-input-container-text")).c(EO.aff)).z(string -> {
                if ((string = string.trim()).replaceAll("/+", "").trim().isEmpty()) {
                    return;
                }
                d2.command = string;
            })).A(string -> this.refreshSettingsPage())).ck(d2.getCommand())}));
            arrayList.add(((zt)((zt)new zt().bT("mod-list-options-option-sub-option-anchor")).h(f2.floatValue() - 20.0f, 30.0f, f2.floatValue() - 20.0f, 300.0f)).d(new zu[]{new Ah(LC.b("Case Sensitive", new Object[0])).bT("mod-list-options-option-sub-option-label"), new Ar((Function<Boolean, Boolean>)((Function)bl2 -> {
                d2.caseSensitive = bl2;
                this.refreshSettingsPage();
                return bl2;
            }), d2.caseSensitive).bT("mod-list-options-option-sub-checkbox")}));
            return arrayList;
        }));
        return yO2.r(this);
    }

    @Override
    public void registerKeybinds(Yr yr2) {
        if (!this.migratedKeys) {
            this.toggleChatKeybind.b(this.toggleChatKey);
            this.copyCoordsKeybind.b(this.copyCoordsKey);
            this.migratedKeys = true;
        }
        super.registerKeybinds(yr2);
        yr2.a(new gn(LC.b("Chat", new Object[0]), LC.b("Copy Coordinates", new Object[0]), this.copyCoordsKeybind, (Function<Boolean, Boolean>)((Function)bl2 -> {
            if (bl2.booleanValue() && db.minecraft.US() == null) {
                this.bdB();
                return true;
            }
            return false;
        })), new gn(LC.b("Chat", new Object[0]), LC.b("Copy Hovered Chat Message", new Object[0]), this.copyMessageKeybind, (Function<Boolean, Boolean>)((Function)bl2 -> {
            if (bl2.booleanValue()) {
                this.bdC();
                return true;
            }
            return false;
        }), true, true), new gn(LC.b("Chat", new Object[0]), LC.b("Toggle Chat", new Object[0]), this.toggleChatKeybind, (Function<Boolean, Boolean>)((Function)bl2 -> {
            if (bl2.booleanValue() && db.minecraft.US() == null) {
                this.bdA();
                return true;
            }
            return false;
        })));
    }

    @Override
    public void onEvent(Event event) {
        boolean bl2;
        boolean bl3;
        boolean bl4;
        Object object;
        int n2;
        if (!db.minecraft.UT().aft().afy()) {
            this.caq = null;
        }
        if (this.isChanged()) {
            this.pN();
            db.minecraft.UT().aft().afx();
            this.setChanged(false);
        }
        if (event instanceof fa && !db.getInstance().fr().is1_14AndUp() && this.copyMessageKeybind.a(n2 = ((fa)(object = (fa)event)).kM() - 100, bl4 = aP.bBE(), bl3 = aP.bBH(), bl2 = aP.bBF())) {
            this.bdC();
        }
        if (event instanceof fc) {
            boolean bl5 = aP.bBE();
            n2 = aP.bBH();
            bl4 = aP.bBF();
            if (this.copyMessageKeybind.a(((fc)event).kO(), bl5, n2 != 0, bl4)) {
                this.bdC();
            }
        }
        if (event instanceof eO && this.antiSpam.isTrue()) {
            this.h((eO)event);
        }
        if (event instanceof eP) {
            object = (eP)event;
            this.b((eP)object);
            if (this.emphasizeUsername.isTrue()) {
                this.cao = ((eP)object).kH();
                this.cap = System.currentTimeMillis();
            }
        }
        if (event instanceof fT) {
            ++this.adj;
            if (this.adj > 100) {
                this.adj = 0;
                object = this.cas.keySet();
                ArrayList<String> arrayList = new ArrayList<String>();
                Iterator iterator = object.iterator();
                while (iterator.hasNext()) {
                    String string = (String)iterator.next();
                    if (!this.cas.get(string).aEk()) continue;
                    arrayList.add(string);
                }
                for (String string : arrayList) {
                    this.cas.remove(string);
                }
            }
        }
        if (event instanceof fC && db.minecraft.UT().aft().afy()) {
            int n3 = db.minecraft.kY();
            int n4 = db.minecraft.kZ();
            Xu xu2 = db.minecraft.UT().aft().ba(n3, n4);
            if (xu2 == null || xu2.ajL() != null && xu2.ajL().ZM()) {
                return;
            }
            if (xu2.ajM() != null && xu2.ajM().ZF()) {
                this.b(Collections.singletonList(xu2.ajM().getValue()), n3 / cb.bCT(), db.minecraft.UK() - n4 / cb.bCT());
            }
        }
        super.onEvent(event);
    }

    @Override
    public void reset() {
        this.chatBackgroundColor.setEnabled(true);
        this.chatBackgroundColor.setColor(0x7F000000);
        this.timeStamp24h.setValue(true);
        this.timeStampBold.setValue(false);
        this.antiSpam.setValue(false);
        this.maxMessagesForSorSpam.setValue(4.0);
        this.ignoreClickableMessagesForSpawn.setValue(true);
        this.timeStampType = f.NONE;
        this.infiniteHistory.setValue(false);
        this.historyLength.setValue(100.0);
        this.emphasizeUsername.setValue(false);
        this.boldEffect.setValue(false);
        this.underlineEffect.setValue(false);
        this.italicsEffect.setValue(false);
        this.soundEffect.setValue(false);
        this.toggleChatKeybind.reset();
        this.copyCoordsKeybind.reset();
        this.copyMessageKeybind.reset();
        this.moveChatRightAboveHearts.setValue(false);
        this.usernameColorMC = WY.WHITE;
        this.timeStampColorMC = WY.WHITE;
        this.smoothChat.setValue(false);
        this.smoothChatSpeed.setValue(0.25);
        this.vanillaFont.setValue(false);
        this.noCloseMyChat.setValue(false);
        this.hypixelTabComplete.setValue(false);
        this.hypixelLongerChatLength.setValue(true);
        this.singleplayerLongerChatLength.setValue(true);
        this.imagePreview.setValue(true);
        this.imagePreviewFullscreenAnimation.setValue(false);
        super.reset();
    }

    public int bdt() {
        return 0;
    }

    public int bdu() {
        return db.getInstance().fr().is1_8() && this.moveChatRightAboveHearts.booleanValue() && this.isEnabled() ? -25 : 0;
    }

    public az bdv() {
        return this.infiniteHistory;
    }

    public MutableDouble bdw() {
        return this.historyLength;
    }

    public aCN bdx() {
        return this.chatBackgroundColor;
    }

    public String a(Date date) {
        if (this.isEnabled() && this.timeStampType != f.NONE) {
            if (db.getInstance().fr().is1_16AndUp()) {
                return this.timestampFormat.format(date);
            }
            return this.timeStampColorMC.toString() + (this.timeStampBold.isTrue() ? WY.BOLD : "") + this.timestampFormat.format(date) + (Object)((Object)WY.RESET);
        }
        return null;
    }

    private void pN() {
        this.timestampFormat = new SimpleDateFormat(this.timeStamp24h.isTrue() ? this.timeStampType.format24 : this.timeStampType.format12);
    }

    public WY bdy() {
        return this.timeStampColorMC;
    }

    public az bdz() {
        return this.timeStampBold;
    }

    private void h(eO eO2) {
        Xl xl2 = eO2.kE();
        if (xl2 == null || eO2.kG().isEmpty()) {
            return;
        }
        if (xl2.ajw().ajM() != null && this.ignoreClickableMessagesForSpawn.isTrue()) {
            return;
        }
        if (xl2.ajp().startsWith(LC.b("BLC Screenshot:", new Object[0]))) {
            return;
        }
        int n2 = 0;
        for (int i2 = 0; i2 < eO2.kF().size(); ++i2) {
            String string = WY.getTextWithoutFormattingCodes(this.kv(eO2.kF().get(i2).ajo()));
            if (string.trim().isEmpty()) continue;
            if (db.getInstance().getWrapper().getActiveModProfile().getHypixelDetector().atA() && xl2.ajw().ajQ() && cal.matcher(string).matches()) {
                return;
            }
            Xt xt2 = eO2.kG();
            int n3 = 1;
            int n4 = 0;
            while (xt2.hasNext()) {
                Xl xl3;
                try {
                    xl3 = xt2.ajI();
                    if (xl3 == null) {
                    }
                }
                catch (Exception exception) {}
                continue;
                String string2 = xl3.ajo();
                if (string2 == null) continue;
                String string3 = string2 = WY.getTextWithoutFormattingCodes(this.kv(string2));
                int n5 = string2.lastIndexOf(" [x");
                if (n5 != -1 && string2.charAt(string2.length() - 1) == ']') {
                    string3 = string3.substring(0, n5);
                }
                if (!string3.equals(string)) {
                    ++n4;
                    continue;
                }
                if ((double)n4 > this.maxMessagesForSorSpam.getValue()) break;
                if (string2.length() == string.length()) {
                    ++n3;
                } else {
                    n5 = string2.lastIndexOf(" [x");
                    if (n5 == -1 || string2.charAt(string2.length() - 1) != ']') continue;
                    String string4 = string2.substring(n5 + 3, string2.length() - 1);
                    if (!ad.ms(string4)) {
                        ++n4;
                        continue;
                    }
                    n3 += Integer.parseInt(string4);
                }
                xt2.remove();
            }
            xt2.ajJ();
            if (n3 <= true) continue;
            n2 = n3;
        }
        if (n2 > 1) {
            Xl xl4 = ab.a(" [x" + n2 + "]", WY.WHITE);
            xl2.s(xl4);
        }
    }

    private String kv(String string) {
        if (!db.getInstance().getWrapper().getActiveModProfile().getHypixelDetector().atA()) {
            return string;
        }
        String string2 = WY.getTextWithoutFormattingCodes(string);
        if (string2.startsWith("Party > ") || string2.startsWith("Guild > ")) {
            string = string.substring(string.indexOf("> ") + 1);
        }
        return string;
    }

    public void bdA() {
        this.can = !this.can;
    }

    public void bdB() {
        UP uP2 = db.minecraft.UP();
        String string = String.format(Locale.ROOT, "X: %.2f Y: %.2f Z: %.2f", uP2.lO(), uP2.lP(), uP2.lQ());
        db.jG.eH(string);
        db.getInstance().fJ().a(new aHI().lM(LC.b("Coordinates", new Object[0])).lN(LC.b("Coordinates copied to clipboard", new Object[0])).a(aHH.a.INFO).aC(2500L).byS());
    }

    public void bdC() {
        if (this.caq != null) {
            db.jG.eH(this.caq);
            db.getInstance().fJ().a(new aHI().lM(LC.b("Chat", new Object[0])).lN(LC.b("Hovered chat message copied to clipboard", new Object[0])).a(aHH.a.INFO).aC(2500L).byS());
        }
    }

    public boolean bdD() {
        return this.can;
    }

    public Xl B(Xl xl2) {
        boolean bl2;
        if (!this.isEnabled()) {
            return xl2;
        }
        if (this.emphasizeUsername.isFalse()) {
            return xl2;
        }
        String string = xl2.ajo();
        boolean bl3 = bl2 = System.currentTimeMillis() - this.cap <= 1000L && StringUtils.containsAny((CharSequence)string, (CharSequence)this.cao);
        if (bl2) {
            this.cap = 0L;
            return xl2;
        }
        WX wX2 = new WX();
        xl2.b(new c(wX2));
        return wX2.kE();
    }

    private Xl e(String string, Xl xl2) {
        if (!string.contains(this.username)) {
            return xl2;
        }
        if (this.soundEffect.isTrue() && !cam) {
            db.minecraft.a(ck.XP_ORB, 1.0f);
        }
        String string2 = this.bdE() + this.username;
        ArrayList<Xl> arrayList = new ArrayList<Xl>();
        for (Xl xl3 : xl2.ajB()) {
            String string3 = xl3.ajo();
            if (string3.contains(this.username)) {
                if (arrayList.isEmpty()) {
                    arrayList.add(ab.mp(""));
                }
                int n2 = string3.indexOf(this.username);
                Xl xl4 = xl3.aju();
                Xl xl5 = xl4.bd(0, n2);
                String string4 = "";
                if (xl5 != null) {
                    string4 = (Object)((Object)WY.RESET) + WY.getLastColors(xl5.ajq().replaceAll(WY.RESET.toString(), ""));
                    arrayList.add(xl5);
                }
                arrayList.add(ab.mr(string2 + string4));
                Xl xl6 = xl4.bd(n2 + this.username.length(), string3.length());
                if (xl6 == null) continue;
                String string5 = string4;
                arrayList.add(xl6.b((Xl.a a2) -> {
                    a2.text = string5 + a2.text;
                    return Collections.singletonList(a2);
                }));
                continue;
            }
            arrayList.add(xl3);
        }
        Xl xl7 = (Xl)arrayList.get(0);
        if (xl7 == null) {
            return xl2;
        }
        for (int i2 = 1; i2 < arrayList.size(); ++i2) {
            xl7.s((Xl)arrayList.get(i2));
        }
        return xl7;
    }

    private String bdE() {
        String string = this.usernameColorMC.toString();
        if (this.boldEffect.isTrue()) {
            string = string + (Object)((Object)WY.BOLD);
        }
        if (this.italicsEffect.isTrue()) {
            string = string + (Object)((Object)WY.ITALIC);
        }
        if (this.underlineEffect.isTrue()) {
            string = string + (Object)((Object)WY.UNDERLINE);
        }
        return string;
    }

    public az bdF() {
        return this.smoothChat;
    }

    public MutableDouble bdG() {
        return this.smoothChatSpeed;
    }

    public boolean arK() {
        return this.isEnabled() && this.vanillaFont.isTrue();
    }

    public void kw(String string) {
        String string2;
        if (string != null && (string2 = string.replace(" ", "")).isEmpty()) {
            string = null;
        }
        if (this.caq != null && !this.caq.equals(string)) {
            db.jK.bz(0);
        }
        this.caq = string;
    }

    public boolean bdH() {
        return this.noCloseMyChat.getValue();
    }

    public static void b(Collection<String> collection, String string) {
        Object object;
        Yl yl2 = db.getInstance().getActiveModProfile();
        if (yl2 == null) {
            return;
        }
        I i2 = yl2.getChat();
        if (!(i2.isEnabled() && i2.hypixelTabComplete.isTrue() && db.iS.atA())) {
            return;
        }
        HashSet<String> hashSet = new HashSet<String>();
        aKv.a a2 = db.iS.bEd();
        if (a2 != null) {
            object = a2.cKS.iterator();
            while (object.hasNext()) {
                aKv.a.a a3 = (aKv.a.a)object.next();
                String string2 = a3.getUsername();
                if (string2 == null) continue;
                hashSet.add(string2);
            }
        }
        if ((object = db.iS.bEf()) != null) {
            hashSet.addAll((Collection<String>)object);
        }
        if (hashSet.isEmpty()) {
            return;
        }
        if (string == null) {
            collection.addAll(hashSet);
            return;
        }
        for (String string2 : hashSet) {
            if (!string2.toLowerCase(Locale.ROOT).startsWith(string)) continue;
            collection.add(string2);
        }
    }

    public static String[] a(String[] stringArray, String string) {
        Yl yl2 = db.getInstance().getActiveModProfile();
        if (yl2 == null) {
            return stringArray;
        }
        String[] stringArray2 = string.split(" ");
        String string2 = stringArray2.length == 0 ? "" : stringArray2[stringArray2.length - 1].toLowerCase(Locale.ROOT);
        HashSet hashSet = Sets.newHashSet((Object[])stringArray);
        I.b(hashSet, string2);
        if (hashSet.isEmpty() && !string2.isEmpty() && !string2.startsWith("/")) {
            for (VH vH2 : db.minecraft.UY().acT()) {
                String string3;
                if (vH2.getId().version() == 2 || !(string3 = vH2.getName()).toLowerCase(Locale.ROOT).startsWith(string2.toLowerCase(Locale.ROOT))) continue;
                hashSet.add(string3);
            }
        }
        return hashSet.toArray(new String[0]);
    }

    private void b(eP eP2) {
        if (!eP2.kH().startsWith("/")) {
            return;
        }
        for (d d2 : this.commandAliases) {
            String[] stringArray;
            if (!d2.isEnabled()) continue;
            String string = d2.getAlias();
            String string2 = d2.getCommand();
            if (string.isEmpty() || string2.isEmpty()) continue;
            String string3 = eP2.kH();
            if (!d2.caseSensitive) {
                string = string.toLowerCase(Locale.ROOT);
                string2 = string2.toLowerCase(Locale.ROOT);
                string3 = string3.toLowerCase(Locale.ROOT);
            }
            if (!(stringArray = string3.split("\\s+"))[0].equals(string)) continue;
            eP2.am(string2 + eP2.kH().substring(string.length()));
            return;
        }
    }

    public int bdI() {
        if (this.singleplayerLongerChatLength.isTrue() && db.minecraft.Vt()) {
            return 10000;
        }
        if (this.hypixelLongerChatLength.isTrue() && db.iS.atA()) {
            return 256;
        }
        return 100;
    }

    static enum b {
        UNLOADED,
        LOADING,
        ERROR,
        LOADED;

    }

    class a {
        private final String url;
        private final String title;
        private final p cau = new p(0.0, p.a.SIN_IN_OUT);
        private final String cav;
        private volatile b caw = b.UNLOADED;
        private int width = 100;
        private int height = 100;
        private WJ cax = null;
        private BufferedImage bufferedImage = null;
        private long cay;

        a(String string) {
            this.title = (Object)((Object)WY.AQUA) + string;
            this.cay = System.currentTimeMillis();
            this.url = string;
            this.cav = "img-" + Base64.encodeBase64String((byte[])this.url.getBytes()).replace("=", "").toLowerCase(Locale.ROOT);
        }

        public void load() {
            if (this.caw == b.ERROR) {
                return;
            }
            if (this.caw != b.UNLOADED) {
                throw new IllegalStateException("Called ChatImage.load twice!");
            }
            this.caw = b.LOADING;
            this.cay = System.currentTimeMillis();
            db.jp.l(() -> {
                BufferedImage bufferedImage;
                HttpGet httpGet = new HttpGet(this.url);
                httpGet.setHeader("User-Agent", "BadlionClient " + db.getInstance().getWrapper().getBlcVersion());
                try (CloseableHttpResponse closeableHttpResponse = x.bAs().execute((HttpUriRequest)httpGet);){
                    bufferedImage = ImageIO.read(closeableHttpResponse.getEntity().getContent());
                }
                catch (Exception exception) {
                    this.caw = b.ERROR;
                    return;
                }
                this.width = bufferedImage.getWidth();
                this.height = bufferedImage.getHeight();
                this.bufferedImage = bufferedImage;
                this.caw = b.LOADED;
            });
        }

        public void bB(int n2, int n3) {
            n2 += 5 * cb.bCT();
            n3 -= 10 * cb.bCT();
            int n4 = db.minecraft.UO().cq(this.title);
            switch (this.caw) {
                case UNLOADED: 
                case LOADING: {
                    int n5 = Math.max(n4, db.minecraft.UO().cq("Loading..."));
                    this.u(n2, n3, n5, 20);
                    db.minecraft.UO().c(this.title, n2, n3, -1, false);
                    db.minecraft.UO().c("Loading...", n2, n3 + 10, -1, false);
                    break;
                }
                case ERROR: {
                    int n6 = Math.max(n4, db.minecraft.UO().cq("Error loading image."));
                    this.u(n2, n3, n6, 20);
                    db.minecraft.UO().c(this.title, n2, n3, -1, false);
                    db.minecraft.UO().c("Error loading image.", n2, n3 + 10, -1, false);
                    break;
                }
                case LOADED: {
                    if (this.cax == null) {
                        this.cax = db.minecraft.UM().c(this.cav, this.bufferedImage);
                    }
                    this.cau.hk(I.this.imagePreviewFullscreenAnimation.getValue());
                    if (db.minecraft.isKeyDown(42)) {
                        this.cau.d(1.0, 250L);
                    } else {
                        this.cau.d(0.0, 250L);
                    }
                    float f2 = (float)this.cau.getValue();
                    int n7 = db.minecraft.UK();
                    int n8 = db.minecraft.UJ();
                    float f3 = this.W((float)n8 / (2.0f * (1.0f - f2) + 1.0f), (float)n7 / (2.0f * (1.0f - f2) + 1.0f));
                    int n9 = (int)Math.max((float)n4, (float)this.width * f3);
                    int n10 = (int)((float)this.height * f3 + 10.0f);
                    if (n3 + n10 + 3 > n7) {
                        n3 = n7 - n10 - 3;
                    }
                    if (n2 + n9 + 3 > n8) {
                        n2 = n8 - n9 - 3;
                    }
                    float f4 = 1.0f - f2 * f2;
                    n2 = (int)((float)n2 * f4);
                    n3 = (int)((float)n3 * f4);
                    n3 = (int)((float)n3 - f2 * 10.0f);
                    this.u(n2, n3, n9, n10);
                    db.minecraft.UO().c(this.title, n2, n3, -1, false);
                    db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
                    db.minecraft.UM().q(this.cax);
                    db.iY.a((double)n2, (double)(n3 + 10), 0.0f, 0.0f, (float)this.width * f3, (float)this.height * f3, (float)this.width * f3, (float)this.height * f3);
                }
            }
        }

        private void u(int n2, int n3, int n4, int n5) {
            int n6 = -267386864;
            db.iY.h(n2 - 3, n3 - 4, n2 + n4 + 3, n3 - 3, n6, n6);
            db.iY.h(n2 - 3, n3 + n5 + 3, n2 + n4 + 3, n3 + n5 + 4, n6, n6);
            db.iY.h(n2 - 3, n3 - 3, n2 + n4 + 3, n3 + n5 + 3, n6, n6);
            db.iY.h(n2 - 4, n3 - 3, n2 - 3, n3 + n5 + 3, n6, n6);
            db.iY.h(n2 + n4 + 3, n3 - 3, n2 + n4 + 4, n3 + n5 + 3, n6, n6);
            int n7 = 0x505000FF;
            int n8 = (n7 & 0xFEFEFE) >> 1 | n7 & 0xFF000000;
            db.iY.h(n2 - 3, n3 - 3 + 1, n2 - 3 + 1, n3 + n5 + 3 - 1, n7, n8);
            db.iY.h(n2 + n4 + 2, n3 - 3 + 1, n2 + n4 + 3, n3 + n5 + 3 - 1, n7, n8);
            db.iY.h(n2 - 3, n3 - 3, n2 + n4 + 3, n3 - 3 + 1, n7, n7);
            db.iY.h(n2 - 3, n3 + n5 + 2, n2 + n4 + 3, n3 + n5 + 3, n8, n8);
        }

        private float W(float f2, float f3) {
            return Math.min(f2 / (float)this.width, f3 / (float)this.height);
        }

        private void cleanup() {
            if (this.cax == null) {
                return;
            }
            db.minecraft.UM().r(this.cax);
            this.cax = null;
        }

        public boolean aEk() {
            if (System.currentTimeMillis() - 300000L > this.cay) {
                this.cleanup();
                return true;
            }
            return false;
        }
    }

    private final class c
    extends WW {
        private boolean caA;

        c(WW wW2) {
            super(wW2);
        }

        @Override
        public void eD(String string) {
            this.caA = true;
            super.eD(string);
        }

        @Override
        public void g(String string, Object ... objectArray) {
            int n2 = objectArray.length;
            for (int i2 = 0; i2 < n2; ++i2) {
                Object object = objectArray[i2];
                if (!(object instanceof Xl)) {
                    object = ab.mp(object.toString());
                }
                WX wX2 = new WX();
                c c2 = new c(wX2);
                ((Xl)object).b(c2);
                objectArray[i2] = wX2.kE();
            }
            super.g(string, objectArray);
        }

        @Override
        public void b(Xu xu2) {
            super.b(xu2);
            if (this.caA) {
                this.caA = false;
                Xl xl2 = this.kE();
                xl2 = I.this.e(xl2.ajo(), xl2);
                super.r(xl2);
            }
        }

        @Override
        public WW ajb() {
            return new c(super.ajb());
        }
    }

    static enum f {
        NONE("", ""),
        YEAR_MONTH_DAY_HOUR_MINUTE_SECOND("[MMM d yyyy h:mm:ss a] ", "[MMM d yyyy HH:mm:ss] "),
        YEAR_MONTH_DAY_HOUR_MINUTE("[MMM d yyyy h:mm a] ", "[MMM d yyyy HH:mm] "),
        MONTH_DAY_HOUR_MINUTE_SECOND("[MMM d h:mm:ss a] ", "[MMM d HH:mm:ss] "),
        MONTH_DAY_HOUR_MINUTE("[MMM d h:mm a] ", "[MMM d HH:mm] "),
        DAY_HOUR_MINUTE_SECOND("[E h:mm:ss a] ", "[E HH:mm:ss] "),
        DAY_HOUR_MINUTE("[E h:mm a] ", "[E HH:mm] "),
        HOUR_MINUTE_SECOND("[h:mm:ss a] ", "[HH:mm:ss] "),
        HOUR_MINUTE("[h:mm a] ", "[HH:mm] ");

        private final String format12;
        private final String format24;

        private f(String string2, String string3) {
            this.format12 = string2;
            this.format24 = string3;
        }

        public String getPreview(boolean bl2) {
            Date date = new Date();
            return new SimpleDateFormat(bl2 ? this.format24 : this.format12).format(date);
        }
    }

    public static enum e {
        BLACK('0'),
        DARK_BLUE('1'),
        DARK_GREEN('2'),
        DARK_AQUA('3'),
        DARK_RED('4'),
        DARK_PURPLE('5'),
        GOLD('6'),
        GRAY('7'),
        DARK_GRAY('8'),
        BLUE('9'),
        GREEN('a'),
        AQUA('b'),
        RED('c'),
        LIGHT_PURPLE('d'),
        YELLOW('e'),
        WHITE('f');

        private final char colorCode;

        private e(char c2) {
            this.colorCode = c2;
        }

        public String getColor() {
            return "\u00a7" + this.colorCode;
        }

        public String getDisplayName() {
            return cm.toTitleCase(this.name().replaceAll("_", " "));
        }
    }

    private static class d
    extends aHe {
        @aBP
        private String alias;
        @aBP
        private String command;
        @aBP
        private boolean caseSensitive;

        private d() {
        }

        @Override
        public String apv() {
            String string = this.getAlias();
            String string2 = this.getCommand();
            if (string2.isEmpty() && string.isEmpty()) {
                return LC.b("Empty", new Object[0]);
            }
            String string3 = this.caseSensitive ? " (" + LC.b("Case Sensitive", new Object[0]) + ")" : "";
            return string + " -> " + string2 + string3;
        }

        public String getAlias() {
            String string = this.alias;
            if (string == null) {
                string = "";
            }
            if (!string.isEmpty() && string.charAt(0) != '/') {
                string = "/" + string;
            }
            return string;
        }

        public String getCommand() {
            String string = this.command;
            if (string == null) {
                string = "";
            }
            if (!string.isEmpty() && string.charAt(0) != '/') {
                string = "/" + string;
            }
            return string;
        }

        /* synthetic */ d(J j2) {
            this();
        }
    }
}

