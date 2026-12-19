/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.clientcommon.util;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.HashSet;
import java.util.Locale;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;
import net.badlion.a.Yq;
import net.badlion.a.Yt;
import net.badlion.a.aBN;
import net.badlion.a.aDp;
import net.badlion.a.axR;
import net.badlion.a.db;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

@aBN
public class bm {
    private static final Logger LOGGER = LogManager.getLogger(bm.class);
    private final Set<Yq> supportedMods = new HashSet<Yq>();

    public void v(JsonObject jsonObject) {
        if (jsonObject.has("clicksPerSecondLimitRight") || jsonObject.has("clicksPerSecondLimit")) {
            db.jE.kE(jsonObject.toString());
        }
        if (jsonObject.has("modsDisallowed")) {
            db.getInstance().getModProfileManager().fd(jsonObject.get("modsDisallowed").getAsJsonObject().toString());
        }
        if (jsonObject.has("type") && jsonObject.has("payload")) {
            JsonObject jsonObject2;
            String string = jsonObject.get("type").getAsString();
            if ("notification".equals(string) && (jsonObject2 = jsonObject.get("payload").getAsJsonObject()).has("type") && "modapi".equals(jsonObject2.get("type").getAsString())) {
                db.getInstance().fJ().g(jsonObject2);
            }
            if ("cosmetics".equals(string)) {
                jsonObject2 = jsonObject.get("payload").getAsJsonObject();
                db.getInstance().eY().a((aDp)db.iR.fromJson((JsonElement)jsonObject2, aDp.class));
            }
        } else if (jsonObject.has("mod") && jsonObject.has("payload")) {
            String string = jsonObject.get("mod").getAsString();
            JsonObject jsonObject3 = jsonObject.get("payload").getAsJsonObject();
            if (string == null || jsonObject3 == null) {
                return;
            }
            Yq yq2 = null;
            for (Yq yq3 : this.supportedMods) {
                String string2 = yq3.getName().toLowerCase(Locale.ROOT).replaceAll(" ", "");
                if (!string2.equalsIgnoreCase(string) && !string2.startsWith(string.toLowerCase(Locale.ROOT))) continue;
                yq2 = yq3;
                break;
            }
            if (yq2 == null) {
                return;
            }
            ((Yt)((Object)yq2)).h(jsonObject3);
        }
    }

    public void anD() {
        for (Yq yq2 : this.supportedMods) {
            ((Yt)((Object)yq2)).anD();
        }
        db.getInstance().eY().bsL();
    }

    public void t(Yq yq2) {
        this.supportedMods.add(yq2);
    }

    @aBN
    public static class b {
        private final UUID uuid;
        private final int color;
        private final double x;
        private final double y;
        private final double z;

        public b(UUID uUID, int n2, double d2, double d3, double d4) {
            this.uuid = uUID;
            this.color = n2;
            this.x = d2;
            this.y = d3;
            this.z = d4;
        }

        public UUID getUuid() {
            return this.uuid;
        }

        public int getColor() {
            return this.color;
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
    }

    @aBN
    public static class c {
        private long id;
        private a location;
        private String name;
        private boolean allowToAdd;
        private boolean sentBefore;
        private transient axR blcWaypoint;

        public c(long l2, a a2, String string, boolean bl2, boolean bl3) {
            this.id = l2;
            this.location = a2;
            this.name = string;
            this.allowToAdd = bl2;
            this.sentBefore = bl3;
        }

        public axR bCe() {
            if (this.blcWaypoint == null) {
                axR axR2 = new axR();
                axR2.B(this.location.getX());
                axR2.C(this.location.getY());
                axR2.D(this.location.lg());
                axR2.setName(this.name);
                this.blcWaypoint = axR2;
            }
            return this.blcWaypoint;
        }

        public long getId() {
            return this.id;
        }

        public a bCf() {
            return this.location;
        }

        public String getName() {
            return this.name;
        }

        public boolean bCg() {
            return this.allowToAdd;
        }

        public boolean bCh() {
            return this.sentBefore;
        }
    }

    @aBN
    public static class a {
        private String world;
        private double x;
        private double y;
        private double z;

        public a(String string, double d2, double d3, double d4) {
            this.world = string;
            this.x = d2;
            this.y = d3;
            this.z = d4;
        }

        public String bCd() {
            return this.world;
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

        public boolean equals(Object object) {
            if (this == object) {
                return true;
            }
            if (object == null || this.getClass() != object.getClass()) {
                return false;
            }
            a a2 = (a)object;
            return this.world.equals(a2.bCd()) && this.getX() == a2.getX() && this.getY() == a2.getY() && this.lg() == a2.lg();
        }

        public int hashCode() {
            return Objects.hash(this.world, this.x, this.y, this.z);
        }
    }
}

