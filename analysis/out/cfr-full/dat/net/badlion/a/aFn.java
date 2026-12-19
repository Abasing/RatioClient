/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 *  org.apache.http.client.methods.HttpGet
 *  org.apache.http.client.methods.HttpUriRequest
 */
package net.badlion.a;

import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.badlion.a.EC;
import net.badlion.a.IR;
import net.badlion.a.LC;
import net.badlion.a.UP;
import net.badlion.a.Xl;
import net.badlion.a.YJ;
import net.badlion.a.YN;
import net.badlion.a.YO;
import net.badlion.a.YQ;
import net.badlion.a.Ys;
import net.badlion.a.Yu;
import net.badlion.a.Yv;
import net.badlion.a.Zh;
import net.badlion.a.Zr;
import net.badlion.a.aBP;
import net.badlion.a.aBX;
import net.badlion.a.aHH;
import net.badlion.a.aHI;
import net.badlion.a.afo;
import net.badlion.a.afr;
import net.badlion.a.aft;
import net.badlion.a.alo;
import net.badlion.a.ayT;
import net.badlion.a.db;
import net.badlion.a.eO;
import net.badlion.a.fT;
import net.badlion.a.zu;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.event.a;
import net.badlion.clientcommon.util.Pair;
import net.badlion.clientcommon.util.aU;
import net.badlion.clientcommon.util.x;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.client.methods.HttpUriRequest;

public class afn
extends Ys {
    private static final Pattern bbf = Pattern.compile("Sending to server (?<lobbyName>([a-zA-Z0-9])+)(...|!)");
    private static final Pattern bbg = Pattern.compile("Request join for Hub (\\#[0-9]+ \\()?(mini|mega)[0-9]+[A-Z]\\)?(...|!)");
    private static final Pattern bbh = Pattern.compile("Sending you to (mini|mega)[0-9]+[A-Z](...|!)");
    private static final Pattern bbi = Pattern.compile(".*\u27a4 .*'(?<detectedName>[a-zA-Z0-9_]+)'.*");
    private static final Pattern bbj = Pattern.compile(".*:\\n.*\u00a7l(?<detectedName>[a-zA-Z0-9_]+)\u00a7r\\n.*");
    @aBP
    public static final aft wordManager = new aft();
    @aBP
    public static final afr skinManager = new afr();
    @aBP
    public static final afo nickManager = new afo();
    @aBP
    public MutableBoolean hideNames = new MutableBoolean(true);
    @aBP
    public MutableBoolean hideOtherNames = new MutableBoolean(true);
    @aBP
    public MutableBoolean hideOwnName = new MutableBoolean(true);
    @aBP
    public MutableBoolean hideSkins = new MutableBoolean(false);
    @aBP
    public MutableBoolean hideOtherSkins = new MutableBoolean(true);
    @aBP
    @aBX(bpW="3.12")
    public MutableBoolean hideNpcSkins = new MutableBoolean(false);
    @aBP
    public MutableBoolean usePlayerSkinForAll = new MutableBoolean(false);
    @aBP
    public MutableBoolean useRealSkinForSelf = new MutableBoolean(true);
    @aBP
    public MutableBoolean hideLobbyID = new MutableBoolean(true);
    @aBP
    public String prefix = "Player-";
    @aBP
    public String suffix = "";
    @aBP
    @aBX(bpW="3.10")
    public String selfName = "";
    private transient Zr bbk;
    private transient String bbl = "";

    public afn() {
        super(LC.cW("Nick Hider"), LC.cW("Hide your nick and skins on Hypixel"), false, Yv.HYPIXEL);
        this.iconDimension = new aU(80, 80);
        this.setWikiUrl("https://support.badlion.net/hc/en-us/articles/360013991239-NickHider-Mod");
        this.names.add("Hypixel");
        this.addModCredits(new Yu(LC.cW("Created by Sk1er")).a(Yu.a.TWITTER, "https://twitter.com/Sk1er_").a(Yu.a.YOUTUBE, "https://www.youtube.com/channel/UCupmKYprhkHcb5DJyRgA3zw"));
        this.forceNoLiteIcon = true;
        this.setSection(ayT.cor);
    }

    @Override
    public void init() {
        this.registerEvent(a.CHAT_RECEIVED);
        this.registerEvent(a.TICK_EVENT);
        super.init();
        wordManager.init();
        nickManager.reset();
        this.fO(this.selfName);
    }

    @Override
    public void reset() {
        this.hideNames.setValue(true);
        this.hideSkins.setValue(false);
        this.hideOtherNames.setValue(true);
        this.hideOwnName.setValue(true);
        this.hideOtherSkins.setValue(true);
        this.hideNpcSkins.setValue(true);
        this.usePlayerSkinForAll.setValue(false);
        this.useRealSkinForSelf.setValue(true);
        this.hideLobbyID.setValue(true);
        this.prefix = "Player-";
        this.suffix = "";
        this.selfName = "";
        nickManager.reset();
        super.reset();
    }

    @Override
    public void setEnabled(boolean bl2) {
        super.setEnabled(bl2);
        nickManager.reset();
    }

    @Override
    public Map<String, Map<zu<?>, String>> getSettings(IR iR2, float f2) {
        YO yO2 = new YO(this, f2);
        YQ yQ2 = yO2.a(YJ.GENERAL);
        YN[] yNArray = new YN[3];
        YN[] yNArray2 = new YN[1];
        YN[] yNArray3 = new YN[3];
        yNArray3[0] = new Zh(LC.b("Hide Other Names", new Object[0]), this.hideOtherNames, mutableBoolean -> nickManager.reset());
        YN[] yNArray4 = new YN[1];
        this.bbk = new Zr(LC.b("Custom Name", new Object[0]), LC.b("Set a custom name for yourself. Will be ignored if empty.", new Object[0]), this.selfName, null).P(this::fO);
        yNArray4[0] = this.bbk;
        yNArray3[1] = new alo((YN)new Zh(LC.b("Hide Your Name", new Object[0]), LC.b("Hides your real name.", new Object[0]), this.hideOwnName, mutableBoolean -> {
            nickManager.reset();
            this.refreshSettingsPage();
        }), "nick_hider_names_hidenames_hideown", this::refreshSettingsPage).b(this.hideOwnName.isTrue(), yNArray4);
        yNArray3[2] = new alo(LC.b("Prefix And Suffix", new Object[0]), "nick_hider_names_presuffix", this::refreshSettingsPage).b(new Zr(LC.b("Prefix", new Object[0]), this.prefix, null).P(string -> this.k((String)string, false)), new Zr(LC.b("Suffix", new Object[0]), this.suffix, null).P(string -> this.k((String)string, true)));
        yNArray2[0] = new alo((YN)new Zh(LC.b("Hide Names", new Object[0]), this.hideNames, this.refreshSettingsPageCallback()), "nick_hider_names_hidenames", this::refreshSettingsPage).b(this.hideNames.isTrue(), yNArray3);
        yNArray[0] = new alo(LC.b("Name Hiding", new Object[0]), "nick_hider_names", this::refreshSettingsPage).b(yNArray2);
        yNArray[1] = new alo((YN)new Zh(LC.b("Hide Skins", new Object[0]), this.hideSkins, this.refreshSettingsPageCallback()), "nick_hider_hideskins", this::refreshSettingsPage).b(this.hideSkins.isTrue(), new Zh(LC.b("Hide NPC Skins", new Object[0]), this.hideNpcSkins), new Zh(LC.b("Use Own Skin For All", new Object[0]), this.usePlayerSkinForAll), new Zh(LC.b("Use Real Skin For Self", new Object[0]), LC.b("Only reveals your own skin.", new Object[0]), this.useRealSkinForSelf));
        yNArray[2] = new alo(LC.b("Other", new Object[0]), (MutableBoolean)null, null).b(new YN[]{new Zh(LC.b("Hide Hypixel Lobby ID", new Object[0]), this.hideLobbyID)});
        yQ2.a(yNArray);
        return yO2.r(this);
    }

    @Override
    public void onEvent(Event event) {
        if (event instanceof fT) {
            nickManager.a(this);
        }
        if (event instanceof eO) {
            String string = ((eO)event).kE().ajo();
            if (this.hideLobbyID.booleanValue() && (bbf.matcher(string).matches() || bbh.matcher(string).matches() || bbg.matcher(string).matches())) {
                event.setCancelled(true);
            }
            if (string.startsWith("You are now nicked as ")) {
                event.setCancelled(true);
            }
        }
        super.onEvent(event);
    }

    public Pair<String, Xl> x(Xl xl2) {
        Pair<String, Object> pair = null;
        String string = xl2.ajo();
        String string2 = "";
        Xl xl3 = null;
        Matcher matcher = bbi.matcher(string);
        if (!matcher.find() && !(matcher = bbj.matcher(string)).find()) {
            if (!this.bbl.isEmpty()) {
                string2 = this.bbl;
                this.bbl = "";
            } else {
                return pair;
            }
        }
        if (string2.isEmpty() && !(string2 = matcher.group("detectedName")).isEmpty()) {
            this.bbl = string2;
        }
        if (!string2.isEmpty()) {
            for (Xl xl4 : xl2.ajr()) {
                if (!xl4.ajo().contains(string2)) continue;
                xl3 = xl4;
                break;
            }
            pair = new Pair<String, Object>(string2, xl3);
        }
        return pair;
    }

    private void k(String string, boolean bl2) {
        if (string.equalsIgnoreCase(db.minecraft.UP().getName())) {
            db.getInstance().fJ().a(new aHI().lM(LC.b("Nick Hider", new Object[0])).lN(LC.b("You cannot set your actual username as a suffix or prefix", new Object[0])).a(aHH.a.ERROR).byS());
            return;
        }
        if (string.length() > 8) {
            string = string.substring(0, 8);
        }
        if (bl2) {
            this.suffix = string;
        } else {
            this.prefix = string;
        }
        nickManager.reset();
    }

    private void fO(String string) {
        if (string == null || string.trim().isEmpty()) {
            this.selfName = "";
            nickManager.reset();
            return;
        }
        if (string.length() > 16) {
            string = string.substring(0, 16);
        }
        String string2 = string;
        db.jp.l(() -> {
            Object object;
            HttpGet httpGet = new HttpGet("https://api.mojang.com/users/profiles/minecraft/" + string2);
            String string2 = null;
            try {
                object = x.bAs().execute((HttpUriRequest)httpGet);
                Throwable throwable = null;
                try {
                    UP uP2;
                    if (object.getStatusLine().getStatusCode() == 200 && (uP2 = db.minecraft.UP()) != null && !uP2.getName().equals(string2)) {
                        string2 = LC.b("Cannot use existing username", new Object[0]);
                    }
                }
                catch (Throwable throwable2) {
                    throwable = throwable2;
                    throw throwable2;
                }
                finally {
                    if (object != null) {
                        if (throwable != null) {
                            try {
                                object.close();
                            }
                            catch (Throwable throwable3) {
                                throwable.addSuppressed(throwable3);
                            }
                        } else {
                            object.close();
                        }
                    }
                }
            }
            catch (Exception exception) {
                exception.printStackTrace();
                string2 = exception.getMessage();
            }
            object = string2;
            db.minecraft.q(() -> this.y((String)object, string2));
        });
    }

    public boolean y(Xl xl2) {
        return this.isEnabled() && this.hideLobbyID.isTrue() && xl2.ajo().contains("Server: ");
    }

    private /* synthetic */ void y(String string, String string2) {
        EC eC2;
        if (string != null) {
            db.getInstance().fJ().a(new aHI().lM(LC.b("Nick Hider", new Object[0])).lN(LC.b("Failed to set custom name: {0}", string)).a(aHH.a.ERROR).byS());
            this.selfName = "";
        } else {
            this.selfName = string2;
        }
        if (this.bbk != null && (eC2 = this.bbk.aoW().get()) != null) {
            eC2.cf(this.selfName);
        }
        nickManager.reset();
    }
}

