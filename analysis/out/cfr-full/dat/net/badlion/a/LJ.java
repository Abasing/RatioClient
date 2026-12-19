/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.github.benmanes.caffeine.cache.Cache
 *  com.github.benmanes.caffeine.cache.Caffeine
 *  com.google.gson.JsonElement
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import com.github.benmanes.caffeine.cache.Cache;
import com.github.benmanes.caffeine.cache.Caffeine;
import com.google.gson.JsonElement;
import java.net.URI;
import java.net.URISyntaxException;
import java.nio.charset.StandardCharsets;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Base64;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.TimeUnit;
import net.badlion.a.LC;
import net.badlion.a.LK;
import net.badlion.a.LL;
import net.badlion.a.LM;
import net.badlion.a.LN;
import net.badlion.a.LO;
import net.badlion.a.LP;
import net.badlion.a.LR;
import net.badlion.a.aBY;
import net.badlion.a.aBZ;
import net.badlion.a.aCB;
import net.badlion.a.aCC;
import net.badlion.a.aCb;
import net.badlion.a.aCc;
import net.badlion.a.aCd;
import net.badlion.a.aCi;
import net.badlion.a.aCj;
import net.badlion.a.aCl;
import net.badlion.a.aCm;
import net.badlion.a.aCn;
import net.badlion.a.aCo;
import net.badlion.a.aCp;
import net.badlion.a.aCr;
import net.badlion.a.aCs;
import net.badlion.a.aCt;
import net.badlion.a.aCu;
import net.badlion.a.aCv;
import net.badlion.a.aCw;
import net.badlion.a.aCx;
import net.badlion.a.aCy;
import net.badlion.a.aCz;
import net.badlion.a.aGa;
import net.badlion.a.aHH;
import net.badlion.a.aHI;
import net.badlion.a.aJa;
import net.badlion.a.aJb;
import net.badlion.a.db;
import net.badlion.a.iE;
import net.badlion.a.yM;
import net.badlion.clientcommon.main.Launch;
import net.badlion.clientcommon.type.chat.message.attachments.MessageAttachment;
import net.badlion.clientcommon.type.chat.message.attachments.a;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class LJ {
    private static final Logger LOGGER = LogManager.getLogger(LJ.class);
    private final Map<aBZ, Queue<aCd>> atn = new ConcurrentHashMap<aBZ, Queue<aCd>>();
    private final Map<UUID, String> blockedUsers = new HashMap<UUID, String>();
    private final Cache<UUID, Byte> ato = Caffeine.newBuilder().expireAfterWrite(1L, TimeUnit.MINUTES).build();
    private aBZ atp = aBZ.BLC;
    private boolean initialized = false;

    public LJ() {
        for (aBZ enum_ : aBZ.values()) {
            this.atn.put(enum_, new ConcurrentLinkedQueue());
        }
        for (Enum enum_ : aCb.values()) {
            this.a((aCb)enum_);
        }
        for (Enum enum_ : aBZ.values()) {
            ArrayList arrayList = new ArrayList(this.atn.get(enum_));
            if (arrayList.size() <= 0) continue;
            ((aBZ)enum_).setSelectedChat((aCd)arrayList.get(0));
        }
    }

    public void MH() {
        db.jp.l(new LK(this));
    }

    public void w(List<String> list) {
        aCp aCp2 = new aCp(-1L, list);
        this.a(new LR("FETCH_MESSAGES", db.iR.toJsonTree((Object)aCp2).getAsJsonObject()));
    }

    public void d(String string, long l2) {
        aCp aCp2 = new aCp(l2, Collections.singletonList(string));
        this.a(new LR("FETCH_MESSAGES", db.iR.toJsonTree((Object)aCp2).getAsJsonObject()));
    }

    public boolean a(aCd aCd2, String string, MessageAttachment[] messageAttachmentArray) {
        String string2 = string.trim();
        if (string2.isEmpty()) {
            return true;
        }
        if (string2.startsWith("/")) {
            return true;
        }
        if (messageAttachmentArray != null && aCd2.bpZ() != aBZ.BLC_DM) {
            throw new IllegalStateException("Sending an attachment in not allowed category!");
        }
        ArrayList<a> arrayList = new ArrayList<a>();
        if (messageAttachmentArray != null) {
            for (MessageAttachment messageAttachment : messageAttachmentArray) {
                arrayList.add(new a(messageAttachment.bqo(), messageAttachment.toJson()));
            }
        }
        aCu aCu2 = new aCu(Base64.getEncoder().encodeToString(string2.getBytes(StandardCharsets.UTF_8)), true, aCd2.getChannel(), arrayList);
        this.a(new LR("SEND_MESSAGE", db.iR.toJsonTree((Object)aCu2).getAsJsonObject()));
        return true;
    }

    public void c(aCl aCl2) {
        aCo aCo2 = new aCo("~_~", aCl2.getMessageId(), false);
        this.a(new LR("EDIT_MESSAGE", db.iR.toJsonTree((Object)aCo2).getAsJsonObject()));
    }

    public void a(aCd aCd2) {
        String string = aCd2.bqg();
        if (string == null) {
            return;
        }
        aCs aCs2 = new aCs(aCd2.getChannel(), string);
        this.a(new LR("READ_MESSAGE", db.iR.toJsonTree((Object)aCs2).getAsJsonObject()));
    }

    public void b(aCd aCd2) {
        this.a(aCd2, !aCd2.isHidden());
    }

    public void a(aCd aCd2, boolean bl2) {
        aCt aCt2 = new aCt(aCd2.getChannel(), bl2);
        this.a(new LR("SELECT_CHANNEL", db.iR.toJsonTree((Object)aCt2).getAsJsonObject()));
    }

    public void a(UUID uUID, boolean bl2, String string) {
        aCr aCr2 = new aCr(uUID, bl2, "Muted via BLC", 86400000L, string);
        this.a(new LR("MUTE_USER", db.iR.toJsonTree((Object)aCr2).getAsJsonObject()));
    }

    public void h(UUID uUID) {
        aCn aCn2 = new aCn(uUID, !this.j(uUID));
        this.a(new LR("BLOCK_USER", db.iR.toJsonTree((Object)aCn2).getAsJsonObject()));
    }

    private void a(LR lR2) {
        aJb aJb2 = new aJb(db.minecraft.lT().getPlayerUUID(), "chatservice", db.iR.toJsonTree((Object)lR2).getAsJsonObject());
        this.ato.put((Object)aJb2.bzE(), (Object)0);
        String string = db.iR.toJson((Object)aJb2);
        LOGGER.info("Sending request to chat service: " + string);
        db.jp.l(new LL(this, string));
    }

    public void a(aJa aJa2) {
        LR lR2 = (LR)db.iR.fromJson((JsonElement)aJa2.bqI(), LR.class);
        if (lR2.MO() != null && this.ato.getIfPresent((Object)lR2.MO()) == null) {
            return;
        }
        switch (lR2.getType()) {
            case "SEND_MESSAGE_RESPONSE": {
                aBY aBY2 = (aBY)db.iR.fromJson((JsonElement)lR2.bqI(), aBY.class);
                this.b(aBY2);
                break;
            }
            case "EDIT_MESSAGE_RESPONSE": {
                aCw aCw2 = (aCw)db.iR.fromJson((JsonElement)lR2.bqI(), aCw.class);
                this.a(aCw2);
                break;
            }
            case "FETCH_CHANNELS_RESPONSE": {
                aCy aCy2 = (aCy)db.iR.fromJson((JsonElement)lR2.bqI(), aCy.class);
                this.a(aCy2);
                break;
            }
            case "FETCH_BLOCKED_USERS": {
                aCx aCx2 = (aCx)db.iR.fromJson((JsonElement)lR2.bqI(), aCx.class);
                this.a(aCx2);
                break;
            }
            case "FETCH_MESSAGES_RESPONSE": {
                aCz aCz2 = (aCz)db.iR.fromJson((JsonElement)lR2.bqI(), aCz.class);
                this.a(aCz2);
                break;
            }
            case "SELECT_CHANNEL_RESPONSE": {
                aCC aCC2 = (aCC)db.iR.fromJson((JsonElement)lR2.bqI(), aCC.class);
                this.a(aCC2);
                break;
            }
            case "MUTE_USER_RESPONSE": {
                aCB aCB2 = (aCB)db.iR.fromJson((JsonElement)lR2.bqI(), aCB.class);
                this.a(aCB2);
                break;
            }
            case "MESSAGE_RECEIVE": {
                aCm aCm2 = (aCm)db.iR.fromJson((JsonElement)lR2.bqI(), aCm.class);
                this.a(aCm2, false);
                break;
            }
            case "BLOCK_USER_RESPONSE": {
                aCv aCv2 = (aCv)db.iR.fromJson((JsonElement)lR2.bqI(), aCv.class);
                this.a(aCv2);
            }
        }
    }

    private void b(aBY aBY2) {
        String string;
        if (aBY2.isSuccess()) {
            return;
        }
        boolean bl2 = this.cY(aBY2.getErrorMessage());
        if (bl2) {
            return;
        }
        switch (aBY2.getErrorMessage()) {
            case "SPAM": {
                string = LC.b("Please do not spam the channel!", new Object[0]);
                break;
            }
            case "SPAM_REPEAT": {
                string = LC.b("Please do not repeat the same message!", new Object[0]);
                break;
            }
            case "INVALID_CHANNEL": {
                string = LC.b("That channel does not exists!", new Object[0]);
                break;
            }
            case "UNKNOWN": {
                string = LC.b("Failed to send message: unknown error", new Object[0]);
                break;
            }
            case "INVALID_ATTACHMENT": {
                string = LC.b("One or more of the attachments is not allowed or invalid!", new Object[0]);
                break;
            }
            default: {
                return;
            }
        }
        db.getInstance().fJ().a(new aHI().a(aHH.a.ERROR).lM(LC.b("Chat", new Object[0])).lN(string).byS());
    }

    private void a(aCw aCw2) {
        String string;
        if (aCw2.isSuccess() && !aCw2.bqx()) {
            db.getInstance().fJ().a(new aHI().lM(LC.b("Chat", new Object[0])).lN(LC.b("You've deleted the message", new Object[0])).a(aHH.a.SUCCESS).byS());
            return;
        }
        switch (aCw2.getErrorMessage()) {
            case "NOT_FOUND": {
                string = LC.b("Message not found", new Object[0]);
                break;
            }
            case "NOT_ALLOWED": {
                string = LC.b("You are not allowed to do this", new Object[0]);
                break;
            }
            case "UNKNOWN": {
                string = LC.b("Unknown error", new Object[0]);
                break;
            }
            case "INVALID_ATTACHMENT": {
                string = LC.b("One or more of the attachments is not allowed or invalid", new Object[0]);
                break;
            }
            default: {
                return;
            }
        }
        db.getInstance().fJ().a(new aHI().a(aHH.a.ERROR).lM(LC.b("Chat", new Object[0])).lN(LC.b("Failed to delete message: {0}", string)).byS());
    }

    private void a(aCy aCy2) {
        if (this.initialized) {
            return;
        }
        if (!aCy2.isSuccess()) {
            return;
        }
        for (aCd aCd2 : this.atn.get((Object)aBZ.BLC)) {
            aCd2.setHidden(!aCy2.pC().contains(aCd2.getChannel()));
            if (aBZ.BLC.getSelectedChat() != null) continue;
            aBZ.BLC.setSelectedChat(aCd2);
        }
        this.initialized = true;
        this.w(aCy2.pC());
    }

    private void a(aCx aCx2) {
        if (aCx2.MN() != null) {
            this.blockedUsers.putAll(aCx2.MN());
        }
    }

    private void a(aCz aCz2) {
        aCd aCd2 = this.cZ(aCz2.getChannel());
        if (aCd2 == null) {
            return;
        }
        boolean bl2 = aCd2.atq().size() > 0;
        iE iE2 = db.getInstance().fI().r(iE.class);
        if (aCz2.atq() == null) {
            aCd2.hb(true);
            if (iE2 != null) {
                iE2.pH();
            }
            return;
        }
        for (aCm aCm2 : aCz2.atq()) {
            this.a(aCm2, true);
        }
        boolean bl3 = false;
        boolean bl4 = false;
        boolean bl5 = false;
        aCd2.bqc();
        if (iE2 != null) {
            aCd2.bqa();
        }
        boolean bl6 = aCd2.bqd();
        aCd2.hb(false);
        if (aCd2.isSelected()) {
            bl3 = true;
            bl4 = bl6 && bl2;
        } else if (this.atp.equals((Object)aCd2.bpZ())) {
            bl5 = true;
        }
        if (iE2 != null) {
            this.a(iE2, bl3, bl4, bl5);
        }
    }

    private void a(aCC aCC2) {
        aCd aCd2 = this.cZ(aCC2.getChannel());
        if (aCd2 == null) {
            LOGGER.warn("Could not find chat channel to update: {}", (Object)aCC2.getChannel());
            return;
        }
        if (!aCC2.isSuccess()) {
            String string = aCC2.bqH() ? LC.b("Failed to subscribe to channel {0}", aCd2.getName()) : LC.b("Failed to unsubscribe from channel {0}", aCd2.getName());
            db.getInstance().fJ().a(new aHI().a(aHH.a.ERROR).lM(LC.b("Chat", new Object[0])).lN(string).byS());
            return;
        }
        aCd2.setHidden(!aCC2.bqH());
        if (!aCd2.isHidden()) {
            aCd2.bpZ().setSelectedChat(aCd2);
            this.c(aCd2);
            aCd2.bqe();
            db.minecraft.q(new LM(this));
        }
    }

    private void a(aCB aCB2) {
        String string;
        if (aCB2.isSuccess()) {
            String string2 = aCB2.bqG() ? LC.b("Successfully muted the user!", new Object[0]) : LC.b("Successfully unmuted the user!", new Object[0]);
            db.getInstance().fJ().a(new aHI().lM(LC.b("Chat", new Object[0])).lN(string2).a(aHH.a.SUCCESS).byS());
            return;
        }
        switch (aCB2.getErrorMessage()) {
            case "NOT_ALLOWED": {
                string = LC.b("You are not allowed to do this", new Object[0]);
                break;
            }
            case "ALREADY_MUTED": {
                string = LC.b("User is already muted", new Object[0]);
                break;
            }
            case "NOT_MUTED": {
                string = LC.b("User is not muted", new Object[0]);
                break;
            }
            case "UNKNOWN": {
                string = LC.b("Unknown error", new Object[0]);
                break;
            }
            default: {
                return;
            }
        }
        String string3 = aCB2.bqG() ? LC.b("Failed to mute user: {0}", string) : LC.b("Failed to unmute user: {0}", string);
        db.getInstance().fJ().a(new aHI().a(aHH.a.ERROR).lM(LC.b("Chat", new Object[0])).lN(string3).byS());
    }

    private void a(aCm aCm2, boolean bl2) {
        String[] stringArray;
        Object object;
        String string = aCm2.bqq();
        if (this.blockedUsers.containsKey(UUID.fromString(string))) {
            return;
        }
        String string2 = aCm2.getUserName();
        String string3 = aCm2.getChannel();
        MessageAttachment[] messageAttachmentArray = null;
        if (aCm2.getAttachments() != null) {
            messageAttachmentArray = new MessageAttachment[aCm2.getAttachments().size()];
            for (int i2 = 0; i2 < messageAttachmentArray.length; ++i2) {
                object = aCm2.getAttachments().get(i2);
                stringArray = ((a)object).bqo().createMessageAttachment();
                stringArray.setData(object.toString());
                messageAttachmentArray[i2] = stringArray;
            }
        }
        String string4 = Launch.BADLION_UUID.toString();
        if (!string.isEmpty()) {
            String string5;
            object = this.cZ(string3);
            if (object == null && string3.startsWith("DM:") && (stringArray = string3.replace("DM:", "").split(":")).length == 2) {
                string5 = stringArray[0].equals(string4) ? stringArray[1] : stringArray[0];
                object = new aCj(aBZ.BLC_DM, string.equals(string4) ? aCm2.bqu() : string2, UUID.fromString(string5), string3);
                this.a(aBZ.BLC_DM, (aCd)object);
            }
            if (object == null) {
                LOGGER.debug("Chat is null");
                return;
            }
            if (((aCd)object).isHidden() && string3.startsWith("DM:")) {
                ((aCd)object).setHidden(false);
            }
            stringArray = db.getInstance().fI().r(iE.class);
            string5 = aCm2.bqs() ? new String(Base64.getDecoder().decode(aCm2.getMessage()), StandardCharsets.UTF_8) : aCm2.getMessage();
            String string6 = aCm2.getMessageId();
            aCm.a a2 = aCm2.bqt();
            long l2 = aCm2.getDate();
            aCc aCc2 = aCm2.bqv();
            if (aCc2 == null) {
                aCc2 = aCc.NONE;
            }
            switch (a2) {
                case CHAT: {
                    Object object2;
                    aCl aCl2 = null;
                    if (string.equals("00000000-0000-0000-0000-000000000000")) {
                        if (this.cY(string5)) {
                            return;
                        }
                        if (string5.startsWith("MUTE")) {
                            object2 = string5.split(" ");
                            aCl2 = new aCl((aCd)object, "eef55197-d8f8-46d9-bab6-57818e38484d", string2, LC.b("{0} has been muted.", object2[1]), l2, aCm2.bqr(), aCc2, messageAttachmentArray);
                            aCl2.setMessageId(string6);
                            ((aCd)object).a(aCl2, bl2);
                        }
                    } else {
                        object2 = null;
                        if (aCm2.bqw() != null) {
                            try {
                                String string7 = aCm2.bqw();
                                if (string7 != null && !string7.isEmpty()) {
                                    object2 = new URI(string7);
                                }
                            }
                            catch (URISyntaxException uRISyntaxException) {
                                LOGGER.warn("Something went wrong trying to set a link to a chat icon!", (Throwable)uRISyntaxException);
                            }
                        }
                        aCl2 = new aCl((aCd)object, string, string2, string5, l2, aCm2.bqr(), aCc2, messageAttachmentArray);
                        aCl2.setMessageId(string6);
                        aCl2.c((URI)object2);
                        ((aCd)object).a(aCl2, bl2);
                    }
                    if (stringArray == null || bl2 || !((aCd)object).isSelected() || ((aCd)object).bpZ() != this.atp) break;
                    object2 = aCl2;
                    db.minecraft.q(new LN(this, (yM)stringArray, (aCl)object2));
                    return;
                }
                case EDIT: {
                    for (aCl aCl3 : ((aCd)object).atq()) {
                        if (!string6.equals(aCl3.getMessageId())) continue;
                        aCl3.setMessage(string5);
                    }
                    break;
                }
                case DEL: {
                    aCl aCl4 = null;
                    for (aCl aCl5 : ((aCd)object).atq()) {
                        if (!aCl5.getMessageId().equals(string6)) continue;
                        aCl4 = aCl5;
                        break;
                    }
                    ((aCd)object).atq().remove(aCl4);
                }
            }
            if (((aCd)object).isSelected() && !bl2 && stringArray != null) {
                db.minecraft.q(new LO(this, (yM)stringArray));
            }
        }
    }

    private void a(aCv aCv2) {
        String string;
        if (aCv2.isSuccess()) {
            Object object;
            String string2;
            if (aCv2.isBlocking()) {
                aCd aCd2;
                string2 = LC.b("Successfully blocked the user!", new Object[0]);
                this.blockedUsers.put(aCv2.getUuid(), aCv2.getUsername());
                object = db.getInstance().eZ().e(aCv2.getUuid());
                if (object != null && (aCd2 = this.i(((aGa)object).getUuid())) != null) {
                    iE iE2;
                    aBZ aBZ2 = this.MI();
                    boolean bl2 = aCd2.isSelected();
                    this.atn.get((Object)aBZ2).remove(aCd2);
                    if (bl2) {
                        boolean bl3 = false;
                        for (aCd aCd3 : this.atn.get((Object)aBZ2)) {
                            if (aCd3.isHidden()) continue;
                            aBZ2.setSelectedChat(aCd3);
                            bl3 = true;
                            break;
                        }
                        if (!bl3) {
                            aBZ2.setSelectedChat(null);
                        }
                    }
                    if ((iE2 = db.getInstance().fI().r(iE.class)) != null) {
                        iE2.pE();
                        if (bl2) {
                            iE2.pF();
                        }
                    }
                }
            } else {
                string2 = LC.b("Successfully unblocked the user!", new Object[0]);
                this.blockedUsers.remove(aCv2.getUuid());
            }
            db.getInstance().fJ().a(new aHI().lM(LC.b("Chat", new Object[0])).lN(string2).a(aHH.a.SUCCESS).byS());
            object = db.getInstance().fI().r(iE.class);
            if (object != null) {
                this.a((yM)object, true, false, false);
            }
            return;
        }
        switch (aCv2.getErrorMessage()) {
            case "BAD_REQUEST": {
                string = LC.b("Something went wrong trying to block the user", new Object[0]);
                break;
            }
            case "BLOCK_SELF": {
                string = LC.b("You cannot block yourself!", new Object[0]);
                break;
            }
            case "BLOCK_STAFF": {
                string = LC.b("You cannot block staff members!", new Object[0]);
                break;
            }
            case "UNKNOWN": {
                string = LC.b("Unknown error", new Object[0]);
                break;
            }
            default: {
                return;
            }
        }
        String string3 = aCv2.isBlocking() ? LC.b("Failed to block user: {0}", string) : LC.b("Failed to block user: {0}", string);
        db.getInstance().fJ().a(new aHI().a(aHH.a.ERROR).lM(LC.b("Chat", new Object[0])).lN(string3).byS());
    }

    private void a(aCb aCb2) {
        aCi aCi2 = new aCi(aBZ.BLC, aCb2.getName(), aCb2.getChannel(), aCb2.getIcon());
        this.a(aBZ.BLC, aCi2);
    }

    private void a(yM yM2, boolean bl2, boolean bl3, boolean bl4) {
        db.minecraft.q(new LP(this, yM2, bl2, bl3, bl4));
    }

    private boolean cY(String string) {
        if (string.equals("UNMUTED")) {
            db.getInstance().fJ().a(new aHI().lM(LC.b("Chat", new Object[0])).lN(LC.b("You have been unmuted", new Object[0])).a(aHH.a.WARNING).byS());
            return true;
        }
        if (string.startsWith("MUTED")) {
            String[] stringArray = string.split(" ");
            if (stringArray.length >= 3) {
                Date date = new Date(Integer.parseInt(stringArray[1]));
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat("dd-MM-yy");
                StringBuilder stringBuilder = new StringBuilder();
                for (int i2 = 2; i2 < stringArray.length; ++i2) {
                    stringBuilder.append(stringArray[i2]).append(" ");
                }
                db.getInstance().fJ().a(new aHI().lM(LC.b("Chat", new Object[0])).lN(LC.b("You have been muted until {0}. Reason: {1}", simpleDateFormat.format(date), stringBuilder.toString())).a(aHH.a.WARNING).byS());
            }
            return true;
        }
        return false;
    }

    public boolean a(String string, UUID uUID) {
        if (this.blockedUsers.containsKey(uUID)) {
            db.getInstance().fJ().a(new aHI().lM(LC.b("Chat", new Object[0])).lN(LC.b("You cannot message this friend as you have them on your block list!", new Object[0])).a(aHH.a.ERROR).byS());
            return false;
        }
        ArrayList<String> arrayList = new ArrayList<String>();
        arrayList.add(uUID.toString());
        arrayList.add(Launch.BADLION_UUID.toString());
        Collections.sort(arrayList);
        aCd aCd2 = this.a(aBZ.BLC_DM, "DM:" + (String)arrayList.get(0) + ":" + (String)arrayList.get(1));
        if (aCd2 == null) {
            aCd2 = new aCj(aBZ.BLC_DM, string, uUID, "DM:" + (String)arrayList.get(0) + ":" + (String)arrayList.get(1));
            this.a(aBZ.BLC_DM, aCd2);
            aCd2.bqe();
        } else if (aCd2.atq().isEmpty()) {
            aCd2.bqe();
        }
        aBZ.BLC_DM.setSelectedChat(aCd2);
        this.c(aCd2);
        return true;
    }

    public void c(aCd aCd2) {
        aBZ aBZ2 = aCd2.bpZ();
        ArrayList<aCd> arrayList = new ArrayList<aCd>((Collection)this.atn.get((Object)aBZ2));
        arrayList.remove(aCd2);
        arrayList.add(0, aCd2);
        this.atn.get((Object)aBZ2).clear();
        this.atn.get((Object)aBZ2).addAll(arrayList);
    }

    public void a(aBZ aBZ2, aCd aCd2) {
        this.atn.get((Object)aBZ2).add(aCd2);
    }

    public void b(aBZ aBZ2) {
        this.atp = aBZ2;
    }

    public aBZ MI() {
        return this.atp;
    }

    public aCd cZ(String string) {
        for (aBZ aBZ2 : aBZ.values()) {
            aCd aCd2 = this.a(aBZ2, string);
            if (aCd2 == null) continue;
            return aCd2;
        }
        return null;
    }

    public aCd a(aBZ aBZ2, String string) {
        for (aCd aCd2 : this.atn.get((Object)aBZ2)) {
            if (!aCd2.getChannel().equals(string)) continue;
            return aCd2;
        }
        return null;
    }

    public aCd i(UUID uUID) {
        for (aCd aCd2 : this.atn.get((Object)aBZ.BLC_DM)) {
            if (!(aCd2 instanceof aCj) || !((aCj)aCd2).getUuid().equals(uUID)) continue;
            return aCd2;
        }
        return null;
    }

    public List<aCd> MJ() {
        ArrayList<aCd> arrayList = new ArrayList<aCd>();
        for (aCd aCd2 : this.atn.get((Object)aBZ.BLC)) {
            if (!aCd2.isHidden()) continue;
            arrayList.add(aCd2);
        }
        return arrayList;
    }

    public boolean MK() {
        for (aCd aCd2 : this.atn.get((Object)aBZ.BLC)) {
            if (aCd2.getNumberOfUnreadMessages() <= 0) continue;
            return true;
        }
        return false;
    }

    public boolean ML() {
        for (aCd aCd2 : this.atn.get((Object)aBZ.BLC_DM)) {
            if (aCd2.getNumberOfUnreadMessages() <= 0) continue;
            return true;
        }
        return false;
    }

    public Map<aBZ, Queue<aCd>> MM() {
        return this.atn;
    }

    public boolean j(UUID uUID) {
        return this.blockedUsers.containsKey(uUID);
    }

    public Map<UUID, String> MN() {
        return this.blockedUsers;
    }

    static /* synthetic */ boolean a(LJ lJ2) {
        return lJ2.initialized;
    }

    static /* synthetic */ void a(LJ lJ2, LR lR2) {
        lJ2.a(lR2);
    }
}

