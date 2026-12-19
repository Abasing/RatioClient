/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.Mutable
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.cef.browser.CefBrowser
 */
package net.badlion.clientcommon.cef;

import java.lang.reflect.Field;
import java.util.Locale;
import java.util.UUID;
import net.badlion.a.LC;
import net.badlion.a.Yl;
import net.badlion.a.aBS;
import net.badlion.a.aCN;
import net.badlion.a.aHI;
import net.badlion.a.aHj;
import net.badlion.a.dC;
import net.badlion.a.dD;
import net.badlion.a.dE;
import net.badlion.a.db;
import net.badlion.a.dy;
import net.badlion.a.lB;
import net.badlion.a.nf;
import net.badlion.a.np;
import net.badlion.a.qk;
import net.badlion.a.wF;
import net.badlion.a.wx;
import net.badlion.a.yM;
import net.badlion.a.yf;
import net.badlion.clientcommon.cef.JSCallback;
import net.badlion.clientcommon.cef.Param;
import net.badlion.clientcommon.cef.a;
import net.badlion.clientcommon.cef.m;
import org.apache.commons.lang3.mutable.Mutable;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.cef.browser.CefBrowser;

public class n {
    private static final Logger LOGGER = LogManager.getLogger(n.class);
    private final CefBrowser nh;

    public n(CefBrowser cefBrowser) {
        this.nh = cefBrowser;
    }

    @JSCallback(value=m.READY)
    public void gJ() {
        db db2 = db.getInstance();
        Yl yl2 = db2.getWrapper().getActiveModProfile();
        dE dE2 = db2.fu();
        aBS aBS2 = db2.fr();
        dy dy2 = new dy(yl2, dE2, aBS2, db.getInstance().fm().SN());
        a.gz().a(this.nh, dy2);
    }

    @JSCallback(value=m.MUTATE)
    public dD c(@Param(value="path") String string, @Param(value="value") Object object) {
        String string2 = string.substring(0, string.indexOf(":"));
        String string3 = string.substring(string.indexOf(":") + 1);
        switch (string2) {
            case "ModProfile": {
                try {
                    n.a(db.getInstance().getWrapper().getActiveModProfile(), string3, object);
                }
                catch (Throwable throwable) {
                    LOGGER.error("Failed to mutate mod profile", throwable);
                }
                break;
            }
            case "BadlionSettings": {
                try {
                    n.a(db.getInstance().fu(), string3, object);
                }
                catch (Throwable throwable) {
                    LOGGER.error("Failed to mutate mod profile", throwable);
                }
                break;
            }
        }
        return new dD(true);
    }

    private static void a(Object object, String string, Object object2) {
        String[] stringArray = string.split("\\.");
        Class clazz = Yl.class;
        Object object3 = object;
        int n2 = stringArray.length;
        block0: for (int i2 = 0; i2 < n2; ++i2) {
            Field field;
            String string2 = stringArray[i2];
            if (i2 == n2 - 1) {
                if (object3 instanceof Mutable) {
                    ((Mutable)object3).setValue(object2);
                    continue;
                }
                field = clazz.getDeclaredField(string2);
                field.setAccessible(true);
                if (field.getType().isEnum()) {
                    Enum[] enumArray;
                    for (Enum enum_ : enumArray = (Enum[])field.getType().getEnumConstants()) {
                        if (!enum_.name().toUpperCase(Locale.US).equals(object2)) continue;
                        field.set(object3, enum_);
                        continue block0;
                    }
                    continue;
                }
                field.set(object3, object2);
                continue;
            }
            field = clazz.getDeclaredField(string2);
            field.setAccessible(true);
            object3 = field.get(object3);
            clazz = object3.getClass();
        }
    }

    @JSCallback(value=m.MOD_MENU_INTEROP)
    public void A(@Param(value="type") String string) {
        aHj aHj2 = null;
        wF wF2 = null;
        switch (string) {
            case "emotes": {
                wF2 = wF.EMOTES;
                break;
            }
            case "menus": {
                wF2 = wF.MENUS;
                break;
            }
            case "controls": {
                wF2 = wF.CONTROLS;
                break;
            }
            case "cosmetics": {
                wF2 = wF.COSMETICS;
                break;
            }
            case "social": {
                wF2 = wF.FRIENDS;
                break;
            }
            case "mods": {
                aHj2 = aHj.MODS;
                break;
            }
            case "profiles": {
                aHj2 = aHj.PROFILES;
                break;
            }
            case "premium": {
                aHj2 = aHj.PREMIUM;
                break;
            }
            case "editGui": {
                db.getInstance().fI().l(lB.qS());
                return;
            }
            default: {
                LOGGER.error("Unknown modMenuInterop " + string);
                return;
            }
        }
        if (aHj2 == null) {
            aHj2 = aHj.SETTINGS;
        }
        db.getInstance().fI().o(nf.class);
        Object object = aHj2.getMenuSupplier().get();
        yM yM2 = db.getInstance().fI().k((Class<? extends yM>)object).aY(true);
        boolean bl2 = db.minecraft.kA() != null;
        yM yM3 = !bl2 ? new yf() : new np();
        yM2.b(yM3);
        if (yM2 instanceof wx) {
            wx wx2 = (wx)yM2;
            wx2.b(wF2);
        }
    }

    @JSCallback(value=m.CLOSE_MENU)
    public void gK() {
        db.getInstance().fI().o(nf.class);
    }

    @JSCallback(value=m.INVOKE_PROFILER)
    public dC gL() {
        db.getInstance().fI().d(new qk(LC.b("Badlion Profiler", new Object[0]), LC.b("This will run a 1 minute performance test during gameplay.{0}Please play the game as normal if experiencing issues.", "\n"), LC.b("Ok", new Object[0]), LC.b("Cancel", new Object[0]), bl2 -> {
            if (bl2.booleanValue()) {
                wx.xA();
            }
        }));
        return new dC(true);
    }

    @JSCallback(value=m.REPORT_WEB_CLIENT_EXCEPTION)
    public void b(@Param(value="name") String string, @Param(value="message") String string2, @Param(value="stack") String string3) {
        LOGGER.error("Got error name {} message {} stack {}", (Object)string, (Object)string2, (Object)string3);
    }

    @JSCallback(value=m.SEND_NOTIFICATION)
    public void a(@Param(value="title") String string, @Param(value="description") String string2, @Param(value="texture", nullable=true) String string3, @Param(value="textureColor", nullable=true) aCN aCN2, @Param(value="uuid", nullable=true) UUID uUID, @Param(value="duration", nullable=true) long l2, @Param(value="closeOnClick", nullable=true) boolean bl2) {
        aHI aHI2 = new aHI().lM(string).lN(string2).aC(l2).hw(bl2);
        if (string3 != null) {
            aHI2.lO(string3);
        }
        if (aCN2 != null) {
            aHI2.N(aCN2);
        }
        if (uUID != null) {
            aHI2.N(uUID);
        }
        db.getInstance().fJ().a(aHI2.byS());
    }
}

