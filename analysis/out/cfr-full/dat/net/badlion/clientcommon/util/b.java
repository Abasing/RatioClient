/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonObject
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.lwjgl.BufferUtils
 *  org.lwjgl.opengl.GL11
 */
package net.badlion.clientcommon.util;

import com.google.gson.JsonObject;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import java.awt.image.RenderedImage;
import java.io.ByteArrayOutputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Base64;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import javax.imageio.ImageIO;
import net.badlion.a.LC;
import net.badlion.a.VL;
import net.badlion.a.WJ;
import net.badlion.a.aBN;
import net.badlion.a.db;
import net.badlion.a.fS;
import net.badlion.a.pY;
import net.badlion.a.xU;
import net.badlion.a.yM;
import net.badlion.a.zp;
import net.badlion.clientcommon.util.Pair;
import net.badlion.clientcommon.util.cx;
import net.badlion.clientcommon.util.d;
import net.badlion.clientcommon.util.e;
import net.badlion.clientcommon.util.f;
import net.badlion.clientcommon.util.g;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.lwjgl.BufferUtils;
import org.lwjgl.opengl.GL11;

public abstract class b {
    private static final a cCd = new a(null, null);
    protected static final Logger LOGGER = LogManager.getLogger(b.class);
    public static final WJ cCe = db.jd.dY(db.getInstance().fr().is1_19_3AndUp() ? "textures/entity/wide/steve.png" : "textures/entity/steve.png");
    public static final WJ cCf = db.jd.dY(db.getInstance().fr().is1_19_3AndUp() ? "textures/entity/wide/alex.png" : "textures/entity/alex.png");
    protected Map<String, VL> cCg = new HashMap<String, VL>();
    protected List<String> cCh = new ArrayList<String>();
    protected Map<String, Boolean> cCi = new HashMap<String, Boolean>();
    protected final Map<UUID, a> cCj = new ConcurrentHashMap<UUID, a>();

    public void f(VL vL2) {
        LOGGER.info("Adding session: " + vL2.getUsername());
        this.cCg.put(vL2.getUsername(), vL2);
        this.cCh.add(vL2.getUsername());
        this.l(vL2.getPlayerUUID(), vL2.getUsername());
    }

    public final void l(UUID uUID, String string) {
        if (uUID == null) {
            LOGGER.error("UUID is null for player {}", (Object)string);
            return;
        }
        Map<UUID, a> map = this.cCj;
        if (map.containsKey(uUID)) {
            return;
        }
        map.put(uUID, cCd);
        this.a(uUID, string);
    }

    public final void a(UUID uUID, WJ wJ2, String string) {
        this.cCj.put(uUID, new a(wJ2, string));
    }

    protected abstract void a(UUID var1, String var2);

    public abstract VL a(b var1);

    public VL lV(String string) {
        return this.cCg.get(string);
    }

    public void bzT() {
        String string = db.getInstance().getWrapper().getAvailableProfiles(db.minecraft.UE().getAbsolutePath());
        if (string.equalsIgnoreCase("Fail")) {
            LOGGER.warn("Failed to reload sessions");
            return;
        }
        c c2 = (c)db.iQ.fromJson(string, c.class);
        LOGGER.info("Updating sessions mappings...");
        this.cCg.clear();
        this.cCh.clear();
        for (b object : c2.wa()) {
            if (object.getUserID() != null && !object.getUserID().isEmpty() && object.getUuid() != null && !object.getUuid().isEmpty()) {
                this.f(this.a(object));
                continue;
            }
            LOGGER.error("Skipping session because it's missing a field!!!!!");
            LOGGER.error(db.iQ.toJson((Object)object));
            LOGGER.error("!!!!!!!!!!!!!!!");
        }
        for (String string2 : this.cCh) {
            this.cCi.put(string2, false);
        }
        Collections.sort(this.cCh, new net.badlion.clientcommon.util.c(this));
        LOGGER.info("Reload sessions done!");
    }

    public void a(String string, String string2, cx<String> cx2) {
        if (db.minecraft.isMainThread()) {
            db.jp.l(new d(this, string, string2, cx2));
            return;
        }
        b b2 = (b)db.iQ.fromJson(db.getInstance().getWrapper().loginProfile(db.minecraft.UE().getAbsolutePath(), string, string2), b.class);
        if (b2.code == 0 && (b2.error == null || b2.error.isEmpty())) {
            VL vL2 = this.a(b2);
            this.f(vL2);
            this.lW(vL2.getUsername());
            cx2.update(null);
        } else {
            LOGGER.info("Error logging into account... ERROR: " + b2.error + " CODE: " + b2.code);
            switch (b2.code) {
                case -7: {
                    cx2.update(LC.b("Mojang servers are currently down!", new Object[0]));
                    break;
                }
                case -9: {
                    cx2.update(LC.b("This account doesn't own Minecraft!", new Object[0]));
                    break;
                }
                default: {
                    cx2.update(LC.b("Something went wrong.", new Object[0]));
                }
            }
        }
    }

    public void S(cx<Pair<String, String>> cx2) {
        if (db.minecraft.isMainThread()) {
            db.jp.l(new e(this, cx2));
            return;
        }
        b b2 = (b)db.iQ.fromJson(db.getInstance().getWrapper().loginMicrosoftProfile(), b.class);
        if (b2.success != null && b2.success.booleanValue() && b2.err == 0) {
            VL vL2 = this.a(b2);
            this.f(vL2);
            this.lW(vL2.getUsername());
            cx2.update(null);
        } else if (b2.cancelled == null || !b2.cancelled.booleanValue()) {
            LOGGER.info("Error logging into account... ERROR: " + b2.error + " CODE: " + b2.err);
            switch (b2.err) {
                case -20: {
                    cx2.update(Pair.of(LC.b("Failed to reach the Microsoft authentication servers. Check your internet connection for any issues.", new Object[0]), null));
                    return;
                }
                case -22: {
                    cx2.update(Pair.of(LC.b("The server is busy right now, try again in a few moments.", new Object[0]), null));
                    return;
                }
                case -23: {
                    cx2.update(Pair.of(LC.b("Something went wrong with the Microsoft login flow. Please contact a Badlion staff member for support if this issue persists.", new Object[0]), null));
                    return;
                }
                case -24: {
                    cx2.update(Pair.of(LC.b("We could not upgrade you to the newest launcher profile format. Please open and update your regular Minecraft launcher and then try again.", new Object[0]), null));
                    return;
                }
                case -50: {
                    JsonObject jsonObject = (JsonObject)db.iQ.fromJson(b2.xstsPayload, JsonObject.class);
                    long l2 = jsonObject.get("XErr").getAsLong();
                    if (l2 == 2148916233L) {
                        cx2.update(Pair.of(LC.b("You have not yet purchased Minecraft under this Microsoft account. Click here to go to www.minecraft.net and purchase the game.", new Object[0]), "https://www.minecraft.net/"));
                        return;
                    }
                    if (l2 == 2148916238L) {
                        cx2.update(Pair.of(LC.b("Your Microsoft is under the age of 18 and requires parental permission to use the Badlion Client. Please click here for more information.", new Object[0]), "https://support.badlion.net/hc/articles/360018435560"));
                        return;
                    }
                    cx2.update(Pair.of(LC.b("Something went wrong.", new Object[0]), null));
                    return;
                }
                case -100: {
                    cx2.update(Pair.of(LC.b("Invalid login credentials.", new Object[0]), null));
                    return;
                }
                case 5000: {
                    cx2.update(Pair.of(LC.b("You have not yet purchased Minecraft under this Microsoft account. Click here to go to www.minecraft.net and purchase the game.", new Object[0]), "https://www.minecraft.net/"));
                    return;
                }
            }
            cx2.update(Pair.of(LC.b("Something went wrong.", new Object[0]), null));
        }
        cx2.update(null);
    }

    public void cancelLoginMicrosoftProfile() {
        if (db.minecraft.isMainThread()) {
            db.jp.l(new f(this));
            return;
        }
        db.getInstance().getWrapper().cancelLoginMicrosoftProfile();
    }

    public boolean lW(String string) {
        if (db.minecraft.lT().getUsername().equals(string)) {
            return false;
        }
        LOGGER.info("Switching to account: " + string);
        VL vL2 = this.cCg.get(string);
        if (vL2 != null) {
            db.getInstance().getWrapper().getActiveModProfile().passEvent(new fS(vL2));
            db.minecraft.e(vL2);
            db.getInstance().getWrapper().saveProfile(db.minecraft.UE().getAbsolutePath(), vL2.getUserId(), vL2.getPlayerUUID().toString(), vL2.getUsername(), vL2.getToken());
            db.getInstance().fe().clear();
            db.getInstance().eY().brV();
            LOGGER.info("Switched to account: " + string);
            xU.Sp = false;
            return true;
        }
        return false;
    }

    public void bzU() {
        if (!db.minecraft.isMainThread()) {
            db.minecraft.q(new g(this));
            return;
        }
        pY pY2 = new pY(null);
        pY2.aq(true);
        db.getInstance().fI().a((yM)pY2, true);
        pY2.a(zp.a.ERROR, LC.b("Session is too old. Please re-login to your account.", new Object[0]), null);
    }

    public Map<String, VL> bzV() {
        return this.cCg;
    }

    public List<String> bzW() {
        return this.cCh;
    }

    public WJ Q(UUID uUID) {
        a a2 = this.cCj.get(uUID);
        return a2 == null || a2 == cCd ? null : a2.WC;
    }

    public String R(UUID uUID) {
        a a2 = this.cCj.get(uUID);
        return a2 == null || a2 == cCd ? null : a2.type;
    }

    public Map<String, Boolean> bzX() {
        return this.cCi;
    }

    public String bzY() {
        WJ wJ2 = this.Q(db.minecraft.lT().getPlayerUUID());
        if (wJ2 == null) {
            return "";
        }
        ByteBuffer byteBuffer = BufferUtils.createByteBuffer((int)16384);
        Runnable runnable = () -> {
            db.minecraft.UM().q(wJ2);
            GL11.glGetTexImage((int)3553, (int)0, (int)6408, (int)5121, (ByteBuffer)byteBuffer);
        };
        if (db.minecraft.isMainThread()) {
            runnable.run();
        } else {
            db.jp.b(runnable, 0L).get();
        }
        byteBuffer.rewind();
        BufferedImage bufferedImage = new BufferedImage(64, 64, 2);
        for (int i2 = 0; i2 < 64; ++i2) {
            for (int i3 = 0; i3 < 64; ++i3) {
                int n2;
                int n3 = (i2 + i3 * 64) * 4;
                byte by2 = byteBuffer.get(n3);
                byte by3 = byteBuffer.get(n3 + 1);
                byte by4 = byteBuffer.get(n3 + 2);
                int n4 = n2 = byteBuffer.get(n3 + 3);
                n4 = (n4 << 8) + by2;
                n4 = (n4 << 8) + by3;
                n4 = (n4 << 8) + by4;
                bufferedImage.setRGB(i2, i3, n4);
            }
        }
        BufferedImage bufferedImage2 = new BufferedImage(64, 64, 2);
        Graphics2D graphics2D = bufferedImage2.createGraphics();
        graphics2D.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_NEAREST_NEIGHBOR);
        graphics2D.drawImage(bufferedImage.getSubimage(8, 8, 8, 8), 0, 0, 64, 64, null);
        graphics2D.drawImage(bufferedImage.getSubimage(40, 8, 8, 8), 0, 0, 64, 64, null);
        graphics2D.dispose();
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        ImageIO.write((RenderedImage)bufferedImage2, "PNG", byteArrayOutputStream);
        return Base64.getEncoder().encodeToString(byteArrayOutputStream.toByteArray());
    }

    protected static final class a {
        final WJ WC;
        final String type;

        protected a(WJ wJ2, String string) {
            this.WC = wJ2;
            this.type = string;
        }
    }

    @aBN
    protected static class b {
        private Boolean success;
        private String error;
        private int code;
        private int err;
        private String xstsPayload;
        private Boolean cancelled;
        private String userID;
        private String uuid;
        private String displayName;
        private String email;
        private String accessToken;

        protected b() {
        }

        public boolean bzZ() {
            return this.email != null && this.email.contains("@");
        }

        public String getDisplayName() {
            return this.displayName;
        }

        public String getAccessToken() {
            return this.accessToken;
        }

        public void lX(String string) {
            this.accessToken = string;
        }

        public String getUuid() {
            return this.uuid;
        }

        public String getUserID() {
            return this.userID;
        }
    }

    @aBN
    private static class c {
        private List<b> profiles;
        private String clientToken;

        private c() {
        }

        public List<b> wa() {
            return this.profiles;
        }
    }
}

