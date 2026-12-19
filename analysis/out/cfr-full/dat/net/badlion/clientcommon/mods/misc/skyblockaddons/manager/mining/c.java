/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.joml.Vector3i
 *  org.joml.Vector3ic
 */
package net.badlion.clientcommon.mods.misc.skyblockaddons.manager.mining;

import com.google.common.collect.Lists;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.Reader;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import net.badlion.a.UP;
import net.badlion.a.WY;
import net.badlion.a.Wx;
import net.badlion.a.Wy;
import net.badlion.a.Wz;
import net.badlion.a.aBS;
import net.badlion.a.aCN;
import net.badlion.a.aiG;
import net.badlion.a.aiP;
import net.badlion.a.asw;
import net.badlion.a.db;
import net.badlion.a.fT;
import net.badlion.a.fX;
import net.badlion.a.fY;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.mining.d;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.mining.e;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.mining.f;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.mining.g;
import net.badlion.clientcommon.util.ci;
import net.badlion.clientcommon.util.t;
import net.badlion.clientcommon.util.x;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.joml.Vector3i;
import org.joml.Vector3ic;

public class c
extends aiP {
    private static final Logger LOGGER = LogManager.getLogger(c.class);
    private static final String bzT = "https://assets.badlion.net/mods/mineshaftcorpse.json";
    private static final String bzU = "blc/skyblock/mineshaftcorpse.json";
    private static final aCN brp = new aCN(-16711936);
    private static final aCN bzV = new aCN(-1442775296);
    public static Map<String, List<Vector3i>> bzW = c.aPd();
    private final List<Vector3i> bzX = new ArrayList<Vector3i>();
    private boolean bzY;

    @aiG
    private void e(fT fT2) {
        Object object2;
        if (!this.bzY) {
            return;
        }
        if (!asw.isOnSkyblock() || asw.getCurrentIsland() != asw.b.GLACIAL_MINESHAFT) {
            this.bzX.clear();
            return;
        }
        UP uP2 = db.minecraft.UP();
        if (uP2 == null) {
            return;
        }
        Wy wy2 = uP2.YV();
        if (wy2 == null) {
            return;
        }
        Wx wx2 = wy2.dr(1);
        if (wx2 == null) {
            return;
        }
        List list = Lists.reverse(wy2.a(wx2));
        boolean bl2 = db.getInstance().fr().ordinal() >= aBS.v1_14.ordinal();
        String[] stringArray = null;
        for (Object object2 : list) {
            String string = object2.getPlayerName();
            if (string == null || string.startsWith("#")) continue;
            Wz wz2 = wy2.eq(string);
            String string2 = WY.getTextWithoutFormattingCodes(wz2 == null ? string : wz2.bd(bl2 ? "" : object2.agh()));
            String string3 = asw.ALPHA_NUMERIC_PATTERN.matcher(string2).replaceAll("");
            stringArray = string3.split(" ");
            break;
        }
        if (stringArray == null || stringArray.length != 3) {
            return;
        }
        Object object3 = stringArray[2];
        if (((String)object3).endsWith("2")) {
            object3 = "ONYX2";
        }
        if ((object2 = bzW.get(object3)) == null) {
            return;
        }
        this.bzX.addAll((Collection<Vector3i>)object2);
        this.bzY = false;
    }

    @aiG
    private void a(fX fX2) {
        this.bzX.clear();
        this.bzY = true;
    }

    @aiG
    private void c(fY fY2) {
        float f2 = fY2.lY();
        UP uP2 = db.minecraft.UP();
        if (uP2 == null || aiP.getSkyblockAddons().glacialMineshaftCorpseLocations.isFalse()) {
            return;
        }
        ArrayList<Vector3i> arrayList = new ArrayList<Vector3i>();
        for (Vector3i vector3i : this.bzX) {
            ci.a((double)vector3i.x, (double)vector3i.y, (double)vector3i.z, 1.0, 1.0, 1.0, bzV, true, true, f2);
            ci.a((double)vector3i.x, (double)vector3i.y, (double)vector3i.z, 1.0, 1.0, 1.0, brp, false, false, f2);
            if (!(uP2.a((Vector3ic)vector3i) < 25.0)) continue;
            arrayList.add(vector3i);
        }
        this.bzX.removeAll(arrayList);
    }

    private static Map<String, List<Vector3i>> aPd() {
        c.aPe();
        return new d();
    }

    public static void aPe() {
        t.c(bzT, a2 -> {
            if (!a2.isSuccess()) {
                c.aPf();
                return;
            }
            Map map = (Map)db.iQ.fromJson(a2.getContent(), new e().getType());
            bzW = c.x(map);
        });
    }

    private static Map<String, List<Vector3i>> x(Map<String, List<List<Integer>>> map) {
        f f2 = new f();
        for (Map.Entry<String, List<List<Integer>>> entry : map.entrySet()) {
            ArrayList<Vector3i> arrayList = new ArrayList<Vector3i>();
            for (List<Integer> list : entry.getValue()) {
                arrayList.add(new Vector3i(list.get(0).intValue(), list.get(1).intValue(), list.get(2).intValue()));
            }
            f2.put(entry.getKey(), arrayList);
        }
        return f2;
    }

    public static void aPf() {
        InputStream inputStream = x.getResourceAsStream(bzU);
        if (inputStream != null) {
            try (BufferedReader bufferedReader = x.j(inputStream);){
                Map map = (Map)db.iQ.fromJson((Reader)bufferedReader, new g().getType());
                bzW = c.x(map);
            }
            catch (Exception exception) {
                LOGGER.error("An error occurred while trying to load the mineshaft corpse file!", (Throwable)exception);
            }
        } else {
            LOGGER.error("Unable to load the mineshaft corpse file!");
        }
    }
}

