/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  bgh
 *  bgi
 *  com.google.common.collect.ArrayListMultimap
 *  com.google.common.collect.ListMultimap
 *  com.google.common.collect.Lists
 *  com.google.common.collect.Queues
 *  com.google.common.collect.Sets
 *  com.google.gson.JsonParseException
 *  jy
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.lwjgl.util.vector.Vector3f
 */
package net.badlion.a;

import com.google.common.collect.ArrayListMultimap;
import com.google.common.collect.ListMultimap;
import com.google.common.collect.Lists;
import com.google.common.collect.Queues;
import com.google.common.collect.Sets;
import com.google.gson.JsonParseException;
import java.awt.image.BufferedImage;
import java.io.FileNotFoundException;
import java.io.InputStreamReader;
import java.io.Reader;
import java.io.StringReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayDeque;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import net.badlion.a.aBP;
import net.badlion.a.cq;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.lwjgl.util.vector.Vector3f;

public class cy {
    private static final boolean hP = false;
    private static final Vector3f hQ = new Vector3f(0.0f, 0.0f, 0.0f);
    private static final Vector3f hR = new Vector3f(16.0f, 16.0f, 16.0f);
    private static final List<bov> hS = Lists.newArrayList();
    private static final ListMultimap<jy, bgm> hT = ArrayListMultimap.create();
    private static final ListMultimap<jy, bgl> hU = ArrayListMultimap.create();
    private static final Object lock = new Object();
    private static final Logger LOGGER = LogManager.getLogger();

    @aBP
    public static void processTexture(BufferedImage[] bufferedImageArray, jy jy2) {
    }

    @aBP
    public static void clearData() {
    }

    @aBP
    public static void registerDefinition(jy jy2, List<bgm> list) {
    }

    @aBP
    public static void registerState(bov bov2) {
    }

    @aBP
    public static void loadModels(bni bni2) {
    }

    private static void d(bni bni2) {
        ArrayDeque arrayDeque = Queues.newArrayDeque();
        HashSet hashSet = Sets.newHashSet();
        for (Object object : hU.keySet()) {
            hashSet.add(object);
            for (bgl bgl2 : hU.get(object)) {
                jy jy2;
                if (bgl2 == null || (jy2 = bgl2.e()) == null) continue;
                arrayDeque.add(jy2);
            }
        }
        while (!arrayDeque.isEmpty()) {
            jy jy3 = (jy)arrayDeque.pop();
            try {
                if (!hU.get((Object)jy3).isEmpty()) continue;
                cy.b(bni2, jy3);
                for (Object object : hU.get((Object)jy3)) {
                    bgl bgl2;
                    if (object == null || (bgl2 = ((bgl)object).e()) == null || hashSet.contains(bgl2)) continue;
                    arrayDeque.add(bgl2);
                }
            }
            catch (Exception exception) {
                LOGGER.warn("Unable to load model: '" + jy3 + "'", (Throwable)exception);
            }
            hashSet.add(jy3);
        }
    }

    @aBP
    public static void mergeData(Map<bov, bgm.d> map, Map<jy, bgl> map2) {
    }

    private static bgl a(jy jy2, jy jy3) {
        cq cq2 = null;
        int n2 = Integer.MAX_VALUE;
        while (true) {
            jy jy4 = jy3;
            cq cq3 = null;
            int n3 = 0;
            while (jy4 != null) {
                cq cq4 = cy.b(jy4, n2);
                if (cq4 == null) {
                    return null;
                }
                if (cq2 == null) {
                    cq2 = cq4;
                }
                if (cq3 != null) {
                    cq3.a(cq4);
                }
                cq3 = cq4;
                n3 = Math.max(cq4.eq(), n3);
                jy4 = cq4.e();
            }
            if (cq2 == null) {
                return null;
            }
            if (n3 < true || !cy.a(cq2, jy2)) break;
            n2 = n3 - 1;
            cq2 = null;
        }
        return cq2;
    }

    private static boolean a(bgl bgl2, jy jy2) {
        if ("grass".equals(jy2.a())) {
            return true;
        }
        for (bgh bgh2 : bgl2.a()) {
            if (!hQ.equals((Object)bgh2.a)) {
                return true;
            }
            if (!hR.equals((Object)bgh2.b)) {
                return true;
            }
            for (cq cq2 : cq.values()) {
                bgi bgi2 = (bgi)bgh2.c.get((Object)cq2);
                if (bgi2 == null) {
                    return true;
                }
                if (bgi2.b == null || bgi2.b == cq2) continue;
                return true;
            }
        }
        return false;
    }

    private static cq b(jy jy2, int n2) {
        List list = hU.get((Object)jy2);
        for (int i2 = Math.min(list.size() - 1, n2); i2 >= 0; --i2) {
            bgl bgl2 = (bgl)list.get(i2);
            if (bgl2 == null) continue;
            return new cq(bgl2, i2);
        }
        return null;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private static void b(bni bni2, jy jy2) {
        Object object;
        List<Object> list;
        Object object2;
        Object object3;
        String string = jy2.a();
        switch (string) {
            case "builtin/generated": {
                hU.put((Object)jy2, (Object)bot.o);
                return;
            }
            case "builtin/compass": {
                hU.put((Object)jy2, (Object)bot.p);
                return;
            }
            case "builtin/clock": {
                hU.put((Object)jy2, (Object)bot.q);
                return;
            }
            case "builtin/entity": {
                hU.put((Object)jy2, (Object)bot.r);
                return;
            }
        }
        if (string.startsWith("builtin/")) {
            object3 = string.substring("builtin/".length());
            object2 = bot.d.get(object3);
            if (object2 == null) {
                throw new FileNotFoundException(jy2.toString());
            }
            list = Collections.singletonList(new StringReader((String)object2));
        } else {
            object3 = bni2.b(cy.i(jy2));
            list = Lists.newArrayList();
            object2 = object3.iterator();
            while (object2.hasNext()) {
                object = (bnh)object2.next();
                int n2 = object.getResourcePackPosition();
                while (list.size() <= n2) {
                    list.add(null);
                }
                InputStreamReader inputStreamReader = new InputStreamReader(object.b(), StandardCharsets.UTF_8);
                list.set(n2, inputStreamReader);
            }
        }
        object3 = hU.get((Object)jy2);
        object3.addAll(Collections.nCopies(list.size(), null));
        for (int i2 = 0; i2 < list.size(); ++i2) {
            object = (Reader)list.get(i2);
            if (object == null) continue;
            try {
                bgl bgl2 = bgl.a((Reader)object);
                bgl2.b = jy2.toString();
                object3.set(i2, bgl2);
                continue;
            }
            catch (JsonParseException jsonParseException) {
                jsonParseException.printStackTrace();
                continue;
            }
            finally {
                ((Reader)object).close();
            }
        }
    }

    private static jy h(jy jy2) {
        return new jy(jy2.b(), "blockstates/" + jy2.a() + ".json");
    }

    private static jy i(jy jy2) {
        return new jy(jy2.b(), "models/" + jy2.a() + ".json");
    }
}

