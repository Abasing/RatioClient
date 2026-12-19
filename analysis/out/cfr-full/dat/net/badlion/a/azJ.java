/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.badlion.odin.OdinEventCallback
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.jetbrains.annotations.Nullable
 */
package net.badlion.a;

import java.io.ByteArrayInputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.util.Optional;
import java.util.UUID;
import net.badlion.a.ayZ;
import net.badlion.a.aza;
import net.badlion.a.azb;
import net.badlion.a.azc;
import net.badlion.a.aze;
import net.badlion.a.azi;
import net.badlion.a.db;
import net.badlion.a.yC;
import net.badlion.a.yE;
import net.badlion.a.yM;
import net.badlion.a.yQ;
import net.badlion.odin.OdinEventCallback;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.jetbrains.annotations.Nullable;

public class azj
extends OdinEventCallback {
    private static final Logger LOGGER = LogManager.getLogger(azj.class);
    private static final UUID cpl = new UUID(0L, 0L);
    private final azi coB;

    public azj(azi azi2) {
        this.coB = azi2;
    }

    private azc au(long l2) {
        azc azc2 = this.coB.bnW();
        if (azc2 == null) {
            return null;
        }
        if (l2 != azc2.getHandle()) {
            return null;
        }
        return azc2;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Nullable
    private aze g(byte[] byArray) {
        if (byArray == null || byArray.length == 0) {
            LOGGER.warn("Received empty peerUserData");
            return null;
        }
        try (InputStreamReader inputStreamReader = new InputStreamReader(new ByteArrayInputStream(byArray));){
            aze aze2 = (aze)db.iR.fromJson((Reader)inputStreamReader, aze.class);
            aze.a a2 = (aze.a)db.iR.fromJson(aze2.bnO(), aze.a.class);
            if (a2 != null) {
                aze2.a(a2);
                aze aze3 = aze2;
                return aze3;
            }
            LOGGER.error("Error loading peer data, extra data is null! {}", (Object)aze2.bnO());
            return null;
        }
        catch (Exception exception) {
            LOGGER.error("Error loading peer data", (Throwable)exception);
        }
        return null;
    }

    private boolean e(azc azc2) {
        yE yE2 = db.getInstance().fI().r(yE.class);
        if (yE2 != null) {
            yE2.b(azc2);
            return true;
        }
        return false;
    }

    protected void handleLog(String string) {
        ayZ ayZ2 = new ayZ("eventCallback", "handleLog");
        ayZ2.j("logMessage", string);
        ayZ2.execute();
    }

    protected void handleRoomLog(long l2, String string) {
        ayZ ayZ2 = new ayZ("eventCallback", "handleRoomLog");
        ayZ2.j("roomHandle", l2);
        ayZ2.j("logMessage", string);
        ayZ2.execute();
    }

    protected void handleJoined(long l2, String string, byte[] byArray, String string2, long l3, String string3) {
        db.jp.m(() -> {
            azc azc2 = this.au(l2);
            ayZ ayZ2 = new ayZ("eventCallback", "handleJoined");
            ayZ2.j("roomHandle", l2);
            ayZ2.j("roomId", string);
            ayZ2.j("customer", string2);
            ayZ2.j("ownPeerId/handle", l3);
            ayZ2.j("ownUserId", string3);
            ayZ2.j("activeRoom", ayZ.d(azc2));
            ayZ2.execute();
            if (azc2 == null) {
                return;
            }
            azb azb2 = new azb(l3, db.minecraft.lT().getPlayerUUID());
            azb2.a(new aze(this.coB.boe()));
            azc2.bnI().add(azb2);
            this.f(azc2);
            yQ yQ2 = db.getInstance().fI();
            yQ2.o(yC.class);
            if (!this.e(azc2)) {
                yQ2.a((yM)new yE(yQ2.Ac(), azc2), true);
            }
        });
    }

    protected void handlePeerJoined(long l2, long l3, byte[] byArray, String string) {
        UUID uUID;
        try {
            uUID = UUID.fromString(string);
        }
        catch (Exception exception) {
            LOGGER.error("Error parsing userId {} {} {}", (Object)l2, (Object)l3, (Object)string, (Object)exception);
            return;
        }
        if (cpl.equals(uUID)) {
            return;
        }
        if (this.coB.b(l2, uUID, l3)) {
            return;
        }
        aze aze2 = this.g(byArray);
        db.jp.m(() -> {
            azc azc2 = this.au(l2);
            ayZ ayZ2 = new ayZ("eventCallback", "handlePeerJoined");
            ayZ2.j("roomHandle", l2);
            ayZ2.j("peerId/handle", l3);
            ayZ2.j("userId", string);
            ayZ2.j("activeRoom", ayZ.d(azc2));
            if (azc2 == null) {
                ayZ2.execute();
                return;
            }
            azb azb2 = new azb(l3, uUID);
            if (aze2 != null) {
                azb2.a(aze2);
                ayZ2.j("peerData", ayZ.d(azb2));
            } else {
                LOGGER.warn("Null loaded peer data {} {} {}", (Object)l2, (Object)l3, (Object)string);
            }
            azc2.bnI().add(azb2);
            this.f(azc2);
            this.e(azc2);
            if (azc2.bnJ()) {
                aza.bnA().a(azc2.bnH(), azc2.bnI().size());
            }
            ayZ2.execute();
        });
    }

    protected void handlePeerUserDataChanged(long l2, long l3, byte[] byArray) {
        aze aze2 = this.g(byArray);
        db.jp.m(() -> {
            azc azc2 = this.au(l2);
            ayZ ayZ2 = new ayZ("eventCallback", "handlePeerUserDataChanged");
            ayZ2.j("roomHandle", l2);
            ayZ2.j("peerId/handle", l3);
            ayZ2.j("activeRoom", ayZ.d(azc2));
            if (azc2 == null) {
                ayZ2.execute();
                return;
            }
            if (aze2 == null) {
                LOGGER.error("Null peer data in handlePeerUserDataChanged {} {}", (Object)l2, (Object)l3);
                ayZ2.j("peerData", "Loaded peer data is null!");
            } else {
                Optional<azb> optional = azc2.as(l3);
                if (optional.isPresent()) {
                    azb azb2 = optional.get();
                    azb2.a(aze2);
                    ayZ2.j("peerData", ayZ.d(azb2));
                } else {
                    new ayZ("eventCallback", "noPeerByHandle/handlePeerUserDataChanged").j("roomHandle", l2).j("peerId/handle", l3).execute();
                }
            }
            ayZ2.execute();
        });
    }

    protected void handlePeerLeft(long l2, long l3) {
        if (this.coB.g(l2, l3)) {
            return;
        }
        db.jp.m(() -> {
            azc azc2 = this.au(l2);
            ayZ ayZ2 = new ayZ("eventCallback", "handlePeerLeft");
            ayZ2.j("roomHandle", l2);
            ayZ2.j("peerId/handle", l3);
            ayZ2.j("activeRoom", ayZ.d(azc2));
            ayZ2.execute();
            if (azc2 == null) {
                return;
            }
            if (azc2.bnI().removeIf(azb2 -> azb2.getHandle() == l3)) {
                this.f(azc2);
                this.e(azc2);
            }
        });
    }

    protected void handleMediaActiveStateChanged(long l2, long l3, long l4, boolean bl2) {
        db.jp.m(() -> {
            azc azc2 = this.au(l2);
            ayZ ayZ2 = new ayZ("eventCallback", "handleMediaActiveStateChanged");
            ayZ2.j("roomHandle", l2);
            ayZ2.j("peerId/handle", l3);
            ayZ2.j("mediaHandle", l4);
            ayZ2.j("active", bl2);
            ayZ2.j("activeRoom", ayZ.d(azc2));
            ayZ2.execute();
            if (azc2 == null) {
                return;
            }
            azc2.as(l3).ifPresent(azb2 -> azb2.gU(bl2));
        });
    }

    private void f(azc azc2) {
        this.coB.at(azc2.bnI().size() == 1 ? System.currentTimeMillis() : -1L);
    }
}

