/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;
import net.badlion.a.IR;
import net.badlion.a.LC;
import net.badlion.a.UP;
import net.badlion.a.WY;
import net.badlion.a.Ww;
import net.badlion.a.Wx;
import net.badlion.a.Wz;
import net.badlion.a.Xl;
import net.badlion.a.YJ;
import net.badlion.a.YO;
import net.badlion.a.Yc;
import net.badlion.a.Ys;
import net.badlion.a.Yv;
import net.badlion.a.Zh;
import net.badlion.a.aBP;
import net.badlion.a.ayT;
import net.badlion.a.db;
import net.badlion.a.eO;
import net.badlion.a.fT;
import net.badlion.a.fi;
import net.badlion.a.fq;
import net.badlion.a.zu;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.util.aU;
import net.badlion.clientcommon.util.ab;
import org.apache.commons.lang3.mutable.MutableBoolean;

public class abT
extends Ys {
    private static final String aVm = "Game Menu (Right Click)";
    private static final Pattern aVn = Pattern.compile("-+");
    private static final Pattern aVo = Pattern.compile("[> ]*[\\[\\]+A-Z]+ \\w{1,16} (?:joined|spooked into) the lobby![< ]*");
    private static final Pattern aVp = Pattern.compile("\\[SHOUT] .*");
    private static final Pattern aVq = Pattern.compile("(?:\u272b [A-Za-z ]+)?(?:\\[?[A-Za-z0-9\u272b-]+]? )?(?:\u272c )?(?:[\\[\\]+A-Z]* )?\\w{1,16}: .*");
    private static final Pattern aVr = Pattern.compile("(?:\\[?[A-Za-z0-9\u272b]+]? )?\\[TEAM] .*");
    private static final Pattern aVs = Pattern.compile("(?:From|To) [\\[\\]+A-Z]* ?\\w{1,16}:.*");
    private static final Pattern aVt = Pattern.compile("Friend > \\w{1,16} (?:joined|left).");
    private static final Pattern aVu = Pattern.compile("(?:Friend request from [\\[\\]+A-Z]* ?\\w{1,16})|(?:\\[ACCEPT] - \\[DENY] - \\[IGNORE])|(?:The friend request from Biscuut has expired\\.)");
    private static final Pattern aVv = Pattern.compile("Party > [\\[\\]+A-Z]* ?\\w{1,16}:.*");
    private static final Pattern aVw = Pattern.compile("(?:[\\[\\]+A-Z]* ?\\w{1,16} has invited you to join their party!)|(?:You have 60 seconds to accept. Click here to join!)|(?:The party invite from [\\[\\]+A-Z]* ?\\w{1,16} has expired\\.)");
    private static final Pattern aVx = Pattern.compile("Guild > \\w{1,16} (?:joined|left).");
    private static final Pattern aVy = Pattern.compile("Guild > [\\[\\]+A-Z]* ?\\w{1,16}.*: .*");
    private static final Pattern aVz = Pattern.compile("(\\u00a7\\w\\[)(V)IP((\\u00a7\\w\\+?\\u00a7\\w)?] )");
    private static final Pattern aVA = Pattern.compile("(\\u00a7\\w\\[)(V)IP((\\u00a7\\w\\u00a7\\w\\+?\\u00a7\\w\\u00a7\\w)?] )");
    private static final Pattern aVB = Pattern.compile("(\\u00a7\\w\\[)(M)VP((\\u00a7\\w\\+{0,2}\\u00a7\\w)?] )");
    private static final Pattern aVC = Pattern.compile("(\\u00a7\\w\\[)(M)VP((\\u00a7\\w\\u00a7\\w\\+{0,2}\\u00a7\\w\\u00a7\\w)?] )");
    private static final Pattern aVD = Pattern.compile("(\\u00a7\\w\\[)(A)DMIN(\\u00a7\\w] )");
    private static final Pattern aVE = Pattern.compile("(\\u00a7\\w\\[)(\\u00a7\\wY)OU(T)UBE(\\u00a7\\w] )");
    private static final Pattern aVF = Pattern.compile("(P)arty (\\u00a7[A-Fa-f0-9K-Ok-orR])> |(G)uild > |(O)fficer > |(F)riend > ");
    @aBP
    private MutableBoolean hideLineSeparators = new MutableBoolean(false);
    @aBP
    private MutableBoolean hideFriendJoinLeaveMessages = new MutableBoolean(false);
    @aBP
    private MutableBoolean hideGuildJoinLeaveMessages = new MutableBoolean(false);
    @aBP
    private MutableBoolean hideLobbyJoinMessages = new MutableBoolean(false);
    @aBP
    private MutableBoolean hideDirectMessages = new MutableBoolean(false);
    @aBP
    private MutableBoolean hideGuildMessages = new MutableBoolean(false);
    @aBP
    private MutableBoolean hidePartyMessages = new MutableBoolean(false);
    @aBP
    private MutableBoolean hideShoutMessages = new MutableBoolean(false);
    @aBP
    private MutableBoolean hidePartyInvites = new MutableBoolean(false);
    @aBP
    private MutableBoolean hideFriendRequests = new MutableBoolean(false);
    @aBP
    private MutableBoolean hideLobbyMessages = new MutableBoolean(false);
    @aBP
    private MutableBoolean hidePreGameMessages = new MutableBoolean(false);
    @aBP
    private MutableBoolean hideInGameTeamMessages = new MutableBoolean(false);
    @aBP
    private MutableBoolean hideInGameOtherMessages = new MutableBoolean(false);
    @aBP
    private MutableBoolean hideGuildMOTD = new MutableBoolean(false);
    @aBP
    private MutableBoolean abbrivateChatChannels = new MutableBoolean(false);
    @aBP
    private MutableBoolean abbrivateRanks = new MutableBoolean(false);
    private transient boolean aVG;
    private transient boolean aVH;
    private transient int axv = 0;
    private transient a aVI;

    public abT() {
        super(LC.cW("ToggleChat"), LC.cW("Toggle specific Hypixel chat messages"), false, Yv.HYPIXEL);
        this.iconDimension = new aU(92, 82);
        this.forceNoLiteIcon = true;
        this.setSection(ayT.cor);
    }

    @Override
    public void init() {
        this.registerEvent(net.badlion.clientcommon.event.a.MOTION_UPDATE);
        this.registerEvent(net.badlion.clientcommon.event.a.HYPIXEL_JOIN);
        this.registerEvent(net.badlion.clientcommon.event.a.CHAT_RECEIVED);
        this.registerEvent(net.badlion.clientcommon.event.a.TICK_EVENT);
        super.init();
    }

    @Override
    public void reset() {
        this.hideLineSeparators.setValue(false);
        this.hideFriendJoinLeaveMessages.setValue(false);
        this.hideGuildJoinLeaveMessages.setValue(false);
        this.hideLobbyJoinMessages.setValue(false);
        this.hideDirectMessages.setValue(false);
        this.hideGuildMessages.setValue(false);
        this.hidePartyMessages.setValue(false);
        this.hideShoutMessages.setValue(false);
        this.hidePartyInvites.setValue(false);
        this.hideFriendRequests.setValue(false);
        this.hideLobbyMessages.setValue(false);
        this.hidePreGameMessages.setValue(false);
        this.hideInGameTeamMessages.setValue(false);
        this.hideInGameOtherMessages.setValue(false);
        this.hideGuildMOTD.setValue(false);
        this.abbrivateChatChannels.setValue(false);
        this.abbrivateRanks.setValue(false);
        super.reset();
    }

    @Override
    public Map<String, Map<zu<?>, String>> getSettings(IR iR2, float f2) {
        YO yO2 = new YO(this, f2);
        yO2.a(YJ.GENERAL).a(new Zh(LC.b("Abbreviate Chat Channels", new Object[0]), this.abbrivateChatChannels), new Zh(LC.b("Abbreviate Ranks", new Object[0]), this.abbrivateRanks), new Zh(LC.b("Hide Direct Messages", new Object[0]), this.hideDirectMessages), new Zh(LC.b("Hide Shout Messages", new Object[0]), this.hideShoutMessages), new Zh(LC.b("Hide In-Game Team Messages", new Object[0]), this.hideInGameTeamMessages), new Zh(LC.b("Hide In-Game Messages (Excludes Team Chat)", new Object[0]), this.hideInGameOtherMessages), new Zh(LC.b("Hide Line Separators", new Object[0]), this.hideLineSeparators));
        yO2.fg(LC.b("Friends", new Object[0])).a(new Zh(LC.b("Hide Friend Join/Leave Messages", new Object[0]), this.hideFriendJoinLeaveMessages), new Zh(LC.b("Hide Friend Requests", new Object[0]), this.hideFriendRequests));
        yO2.fg(LC.b("Guild", new Object[0])).a(new Zh(LC.b("Hide Guild Messages", new Object[0]), this.hideGuildMessages), new Zh(LC.b("Hide Guild MOTD", new Object[0]), this.hideGuildMOTD), new Zh(LC.b("Hide Guild Join/Leave Messages", new Object[0]), this.hideGuildJoinLeaveMessages));
        yO2.fg(LC.b("Party", new Object[0])).a(new Zh(LC.b("Hide Party Messages", new Object[0]), this.hidePartyMessages), new Zh(LC.b("Hide Party Invites", new Object[0]), this.hidePartyInvites));
        yO2.fg(LC.b("Lobby", new Object[0])).a(new Zh(LC.b("Hide Pre-Game Messages", new Object[0]), this.hidePreGameMessages), new Zh(LC.b("Hide Lobby Join Messages", new Object[0]), this.hideLobbyJoinMessages), new Zh(LC.b("Hide Lobby Messages", new Object[0]), this.hideLobbyMessages));
        return yO2.r(this);
    }

    @Override
    public void onEvent(Event event) {
        if (this.isEnabled()) {
            if (event instanceof fi) {
                this.aVH = true;
            }
            if (event instanceof fT && this.aVH) {
                ++this.axv;
                if (this.axv > 60) {
                    this.aVH = false;
                    this.axv = 0;
                }
            }
            if (db.getInstance().getWrapper().getActiveModProfile().getHypixelDetector().atA()) {
                if (event instanceof fq) {
                    this.asj();
                }
                if (event instanceof eO) {
                    this.a((eO)event);
                }
            }
        }
    }

    public void asj() {
        UP uP2 = db.minecraft.UP();
        Yc yc2 = db.minecraft.kA();
        if (uP2 != null && yc2 != null) {
            Wx wx2;
            Object object;
            a a2 = a.IN_GAME;
            if (uP2.YF() != null && !(object = uP2.YF().cJ(0)).isEmpty() && object.aaG() && WY.getTextWithoutFormattingCodes(object.getDisplayName()).equals(aVm)) {
                a2 = a.LOBBY;
            }
            if (a2 != a.LOBBY && (wx2 = (object = uP2.YV()).dr(1)) != null) {
                List<Ww> list = object.a(wx2);
                for (Ww ww2 : list) {
                    String string;
                    Wz wz2 = object.eq(ww2.getPlayerName());
                    if (wz2 == null || !(string = wz2.bd(ww2.agh()).replaceAll("[^\\w ]", "")).startsWith("Starting in")) continue;
                    a2 = a.PRE_GAME;
                    break;
                }
            }
            this.aVI = a2;
        }
    }

    public void a(eO eO2) {
        String string;
        Xl xl2;
        List<Xl> list = this.w(eO2.kE());
        boolean bl2 = false;
        Iterator<Xl> iterator = list.iterator();
        if (this.hideGuildMOTD.booleanValue()) {
            this.b(eO2);
        }
        while (iterator.hasNext()) {
            xl2 = iterator.next();
            if (xl2 == null) {
                bl2 = true;
                iterator.remove();
                continue;
            }
            string = WY.getTextWithoutFormattingCodes(xl2.ajo());
            if (this.hideLineSeparators.isTrue() && aVn.matcher(string).matches()) {
                bl2 = true;
                iterator.remove();
                continue;
            }
            if (this.hideFriendJoinLeaveMessages.isTrue() && aVt.matcher(string).matches()) {
                bl2 = true;
                iterator.remove();
                continue;
            }
            if (this.hideGuildJoinLeaveMessages.isTrue() && aVx.matcher(string).matches()) {
                bl2 = true;
                iterator.remove();
                continue;
            }
            if (this.hideLobbyJoinMessages.isTrue() && aVo.matcher(string).matches()) {
                bl2 = true;
                iterator.remove();
                continue;
            }
            if (this.hidePartyInvites.isTrue() && aVw.matcher(string).matches()) {
                eO2.setCancelled(true);
                return;
            }
            if (this.hideFriendRequests.isTrue() && aVu.matcher(string).matches()) {
                eO2.setCancelled(true);
                return;
            }
            if (aVs.matcher(string).matches()) {
                if (!this.hideDirectMessages.isTrue()) continue;
                bl2 = true;
                iterator.remove();
                continue;
            }
            if (aVy.matcher(string).matches()) {
                if (!this.hideGuildMessages.isTrue()) continue;
                bl2 = true;
                iterator.remove();
                continue;
            }
            if (aVv.matcher(string).matches()) {
                if (!this.hidePartyMessages.isTrue()) continue;
                bl2 = true;
                iterator.remove();
                continue;
            }
            if (aVp.matcher(string).matches()) {
                if (!this.hideShoutMessages.isTrue()) continue;
                bl2 = true;
                iterator.remove();
                continue;
            }
            if (this.aVI == a.LOBBY && this.hideLobbyMessages.isTrue() && aVq.matcher(string).matches()) {
                bl2 = true;
                iterator.remove();
                continue;
            }
            if (this.aVI == a.PRE_GAME && this.hidePreGameMessages.isTrue() && aVq.matcher(string).matches()) {
                bl2 = true;
                iterator.remove();
                continue;
            }
            if (this.aVI != a.IN_GAME || !this.hideInGameTeamMessages.isTrue() && !this.hideInGameOtherMessages.isTrue()) continue;
            if (aVr.matcher(string).matches()) {
                if (!this.hideInGameTeamMessages.isTrue()) continue;
                bl2 = true;
                iterator.remove();
                continue;
            }
            if (!aVq.matcher(string).matches() || !this.hideInGameOtherMessages.isTrue()) continue;
            bl2 = true;
            iterator.remove();
        }
        if (this.abbrivateChatChannels.booleanValue() || this.abbrivateRanks.booleanValue()) {
            xl2 = eO2.kE();
            string = xl2.ajq();
            if (this.abbrivateChatChannels.booleanValue() && aVF.matcher(string).find()) {
                xl2 = xl2.r(aVF.pattern(), "$1$2$3$4$5 > ");
            }
            if (this.abbrivateRanks.booleanValue()) {
                if (aVB.matcher(string).find()) {
                    xl2 = xl2.r(aVB.pattern(), "$1$2$3");
                }
                if (aVC.matcher(string).find()) {
                    xl2 = xl2.r("(\\[M)VP", "$1");
                }
                if (aVA.matcher(string).find()) {
                    xl2 = xl2.r("(\\[V)IP", "$1");
                }
                if (aVz.matcher(string).find()) {
                    xl2 = xl2.r(aVz.pattern(), "$1$2$3");
                }
                if (aVE.matcher(string).find()) {
                    xl2 = xl2.r(aVE.pattern(), "$1$2$3$4");
                }
                if (aVD.matcher(string).find()) {
                    xl2 = xl2.r(aVD.pattern(), "$1$2$3");
                }
            }
            eO2.b(xl2);
        }
        if (bl2) {
            if (list.size() == 0) {
                eO2.setCancelled(true);
            } else {
                xl2 = list.get(0);
                for (int i2 = 1; i2 < list.size(); ++i2) {
                    xl2.eG("\n");
                    xl2.s(list.get(i2));
                }
                eO2.b(xl2);
            }
        }
    }

    private void b(eO eO2) {
        if (this.aVH) {
            if (eO2.kE().ajq().startsWith("\u00a7b------------")) {
                this.aVG = !this.aVG;
                eO2.setCancelled(true);
            } else if (this.aVG) {
                eO2.setCancelled(true);
            }
        }
    }

    public List<Xl> w(Xl xl2) {
        if (xl2.ajo().contains("\n")) {
            ArrayList<Xl> arrayList = new ArrayList<Xl>();
            Xl xl3 = xl2.aju();
            xl3.ajs();
            List<Xl> list = xl2.ajr();
            for (Xl xl4 : list) {
                if (xl4.ajo().equals("\n")) {
                    arrayList.add(xl3);
                    xl3 = null;
                    continue;
                }
                if (xl4.ajo().contains("\n")) {
                    String[] stringArray;
                    String string = xl4.ajo();
                    for (String string2 : stringArray = string.split("\n")) {
                        Xl xl5 = ab.mp(string2);
                        xl5.c(xl4.ajw().ajK());
                        xl5.setDate(xl4.getDate());
                        for (Xl xl6 : xl4.ajr()) {
                            xl5.s(xl6.aju());
                        }
                        if (xl3 != null) {
                            xl3.s(xl5);
                            arrayList.add(xl3);
                            xl3 = null;
                            continue;
                        }
                        arrayList.add(xl5);
                    }
                    if (xl4.ajo().endsWith("\n")) {
                        xl3 = null;
                        continue;
                    }
                    xl3 = (Xl)arrayList.remove(arrayList.size() - 1);
                    continue;
                }
                if (xl3 == null) {
                    xl3 = xl4.aju();
                    continue;
                }
                xl3.s(xl4);
            }
            if (xl3 != null) {
                arrayList.add(xl3);
            }
            return arrayList;
        }
        ArrayList<Xl> arrayList = new ArrayList<Xl>();
        arrayList.add(xl2);
        return arrayList;
    }

    public static enum a {
        LOBBY,
        PRE_GAME,
        IN_GAME;

    }
}

