/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.Gson
 *  com.google.gson.GsonBuilder
 *  org.apache.commons.lang3.exception.ExceptionUtils
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.Reader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Random;
import java.util.Set;
import net.badlion.a.WJ;
import net.badlion.a.aBS;
import net.badlion.a.aDq;
import net.badlion.a.aDr;
import net.badlion.a.db;
import net.badlion.a.eF;
import net.badlion.a.el;
import net.badlion.a.em;
import net.badlion.a.eq;
import net.badlion.a.es;
import net.badlion.a.et;
import net.badlion.a.ev;
import net.badlion.a.ex;
import net.badlion.a.ey;
import net.badlion.clientcommon.emotes.emotes.Emote;
import net.badlion.clientcommon.emotes.emotes.a;
import net.badlion.clientcommon.util.x;
import org.apache.commons.lang3.exception.ExceptionUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class ek {
    private static final Logger LOGGER = LogManager.getLogger(ek.class);
    public static final int oO = 5;
    public el oP;
    public el oQ;
    public ex oR;
    public ex oS;
    public Set<String> oT = new HashSet<String>();
    private final Map<String, List<Integer>> oU = new HashMap<String, List<Integer>>();
    private final Map<Integer, Emote> oV = new HashMap<Integer, Emote>();
    private final Map<String, Integer> oW = new HashMap<String, Integer>();
    private final Set<String> oX = new HashSet<String>();
    private final Random random = new Random();

    public void load() {
        db.jp.a(() -> {
            try {
                ex ex2;
                aDr aDr2;
                Object object;
                Object object2;
                GsonBuilder gsonBuilder = new GsonBuilder();
                aBS aBS2 = db.getInstance().fr();
                gsonBuilder.registerTypeAdapter(eq.class, (Object)new es());
                gsonBuilder.registerTypeAdapter(ex.class, (Object)new et());
                gsonBuilder.registerTypeAdapter(ey.class, (Object)new ev());
                Gson gson = gsonBuilder.create();
                InputStream inputStream = x.getResourceAsStream("blc/cosmetics/emotes.json");
                try {
                    object2 = x.j(inputStream);
                    object = null;
                    try {
                        aDr2 = (aDr)db.iR.fromJson((Reader)object2, aDr.class);
                        LOGGER.info("Loaded Emotes JSON!");
                    }
                    catch (Throwable throwable) {
                        object = throwable;
                        throw throwable;
                    }
                    finally {
                        if (object2 != null) {
                            if (object != null) {
                                try {
                                    ((Reader)object2).close();
                                }
                                catch (Throwable throwable) {
                                    ((Throwable)object).addSuppressed(throwable);
                                }
                            } else {
                                ((Reader)object2).close();
                            }
                        }
                    }
                }
                catch (FileNotFoundException fileNotFoundException) {
                    LOGGER.info("ERROR: Unable to load emotes json file! " + fileNotFoundException.getMessage());
                    return;
                }
                catch (IOException iOException) {
                    LOGGER.info("ERROR: Unable to load emotes json file! " + iOException.getMessage());
                    LOGGER.catching((Throwable)iOException);
                    return;
                }
                object2 = ek.af("/assets/minecraft/common/models/actions.bobj");
                object = ek.af("/assets/minecraft/common/models/armor.bobj");
                eF.a a2 = ek.af("/assets/minecraft/common/models/" + (aBS2 == aBS.v1_7 ? "steve" : "default") + ".bobj");
                eF.a a3 = ek.af("/assets/minecraft/common/models/slim.bobj");
                List<eF.a> list = ek.a(aDr2);
                InputStream inputStream2 = x.getResourceAsStream("/assets/minecraft/common/models/default.json");
                if (inputStream2 == null) {
                    db.jZ = "Failed to load steve config: stream is null";
                    throw new RuntimeException("Failed to load steve config: stream is null");
                }
                ek ek2 = this;
                Object object3 = x.j(inputStream2);
                Object object4 = null;
                try {
                    ex2 = (ex)gson.fromJson((Reader)object3, ex.class);
                }
                catch (Throwable throwable) {
                    object4 = throwable;
                    throw throwable;
                }
                finally {
                    if (object3 != null) {
                        if (object4 != null) {
                            try {
                                ((BufferedReader)object3).close();
                            }
                            catch (Throwable throwable) {
                                ((Throwable)object4).addSuppressed(throwable);
                            }
                        } else {
                            ((BufferedReader)object3).close();
                        }
                    }
                }
                inputStream2 = x.getResourceAsStream("/assets/minecraft/common/models/slim.json");
                if (inputStream2 == null) {
                    db.jZ = "Failed to load alex config: stream is null";
                    throw new RuntimeException("Failed to load alex config: stream is null");
                }
                object4 = x.j(inputStream2);
                Object object5 = null;
                try {
                    object3 = (ex)gson.fromJson((Reader)object4, ex.class);
                }
                catch (Throwable throwable) {
                    object5 = throwable;
                    throw throwable;
                }
                finally {
                    if (object4 != null) {
                        if (object5 != null) {
                            try {
                                ((BufferedReader)object4).close();
                            }
                            catch (Throwable throwable) {
                                ((Throwable)object5).addSuppressed(throwable);
                            }
                        } else {
                            ((BufferedReader)object4).close();
                        }
                    }
                }
                ek2.oR = ex2;
                ek2.oS = object3;
                eF.a(a2, Collections.singletonList(object));
                eF.a(a3, Collections.singletonList(object));
                object4 = list.iterator();
                while (object4.hasNext()) {
                    object5 = object4.next();
                    ((eF.a)object2).qa.putAll(((eF.a)object5).qa);
                }
                a2.qa.putAll(((eF.a)object2).qa);
                a3.qa.putAll(((eF.a)object2).qa);
                ek2.oP = object4 = new el("default", a2);
                ek2.oQ = object5 = new el("slim", a3);
                ((el)object4).b(a2);
                ((el)object5).b(a3);
                el[] elArray = new el[]{object4, object5};
                ArrayList<Integer> arrayList = new ArrayList<Integer>();
                for (el object6 : elArray) {
                    int map;
                    arrayList.clear();
                    for (map = 0; map < object6.oZ.size(); ++map) {
                        em em2 = object6.oZ.get(map);
                        if (!em2.name.endsWith("wear")) continue;
                        arrayList.add(map);
                    }
                    for (Integer n2 : arrayList) {
                        object6.oZ.add(object6.oZ.get(n2));
                    }
                    for (map = arrayList.size() - 1; map > -1; --map) {
                        object6.oZ.remove((Integer)arrayList.get(map));
                    }
                }
                if (aBS2.is1_14AndUp()) {
                    WJ wJ2 = db.jd.dY("blc/textures/water_still.png");
                    WJ wJ3 = db.jd.dY("textures/block/ice.png");
                    WJ wJ4 = db.jd.dY("textures/entity/snow_golem.png");
                    Map<String, eq> n3 = ex2.meshes;
                    Map<String, eq> map = ((ex)object3).meshes;
                    n3.get((Object)"prop_water").texture = wJ2;
                    map.get((Object)"prop_water").texture = wJ2;
                    n3.get((Object)"prop_iceberg").texture = wJ3;
                    map.get((Object)"prop_iceberg").texture = wJ3;
                    n3.get((Object)"prop_iceberg_2").texture = wJ3;
                    map.get((Object)"prop_iceberg_2").texture = wJ3;
                    n3.get((Object)"prop_ice_outer").texture = wJ3;
                    map.get((Object)"prop_ice_outer").texture = wJ3;
                    n3.get((Object)"prop_ice_inner").texture = wJ3;
                    map.get((Object)"prop_ice_inner").texture = wJ3;
                    n3.get((Object)"prop_snowman_head").texture = wJ4;
                    n3.get((Object)"prop_snowman_body").texture = wJ4;
                    n3.get((Object)"prop_snowman_butt").texture = wJ4;
                    map.get((Object)"prop_snowman_head").texture = wJ4;
                    map.get((Object)"prop_snowman_body").texture = wJ4;
                    map.get((Object)"prop_snowman_butt").texture = wJ4;
                }
                ((el)object4).oY.qb.get((Object)"Armature").enabled = true;
                ((el)object5).oY.qb.get((Object)"Armature").enabled = true;
                for (String string2 : ((eF.a)object2).qa.keySet()) {
                    if (!string2.startsWith("emote_") || string2.endsWith("_IK")) continue;
                    String string3 = string2.substring(6);
                    int n3 = string3.indexOf(58);
                    if (n3 != -1) {
                        string3 = string3.substring(0, n3);
                    }
                    ek2.oT.add(string3);
                }
                for (aDq aDq2 : aDr2.buF()) {
                    if (ek2.oT.contains(aDq2.bci().id)) {
                        List list2 = ek2.oU.computeIfAbsent(aDq2.bci().id, string -> new ArrayList());
                        list2.add(aDq2.bru());
                        ek2.a(aDq2.bci());
                        ek2.oV.put(aDq2.bru(), aDq2.bci());
                        ek2.oW.put(aDq2.bci().id, aDq2.bci().looping);
                        continue;
                    }
                    LOGGER.info("No emote registered for '" + aDq2.bci().id + "' !");
                }
            }
            catch (Exception exception) {
                LOGGER.info("Error registering emotes: " + exception.getMessage());
                LOGGER.catching((Throwable)exception);
                db.jZ = "Error registering emotes: " + ExceptionUtils.getStackTrace((Throwable)exception);
            }
        }, "emote-model-manager");
    }

    public void fw() {
        db.jp.cU("emote-model-manager");
    }

    private void a(Emote emote) {
        emote.icon = new a(db.jd.dY("blc/textures/slideout/emotes/icons/" + emote.id + ".png"), 100, 100);
    }

    public String ab(String string) {
        Emote emote = this.ad(string);
        if (emote == null) {
            return string;
        }
        return emote.title;
    }

    public int ac(String string) {
        List<Integer> list = this.oU.get(string);
        if (list == null || list.isEmpty()) {
            return -1;
        }
        return list.size() > 1 ? list.get(this.random.nextInt(list.size())).intValue() : list.get(0).intValue();
    }

    public Emote Z(int n2) {
        return this.oV.get(n2);
    }

    public Emote ad(String string) {
        return this.Z(this.ac(string));
    }

    public List<Integer> ae(String string) {
        return this.oU.get(string);
    }

    public int b(Emote emote) {
        return this.oW.get(emote.id);
    }

    private static eF.a af(String string) {
        try (InputStream inputStream = x.getResourceAsStream(string);){
            eF.a a2 = eF.c(inputStream);
            return a2;
        }
    }

    private static List<eF.a> a(aDr aDr2) {
        eF.a a2;
        ArrayList<eF.a> arrayList = new ArrayList<eF.a>();
        int n2 = 0;
        while ((a2 = ek.ag(Integer.toString(n2))) != null) {
            arrayList.add(a2);
            ++n2;
        }
        aDr2.buF().stream().map(aDq2 -> "emote_" + aDq2.bci().id).map(ek::ag).filter(Objects::nonNull).forEach(arrayList::add);
        return arrayList;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static eF.a ag(String string) {
        String string2 = "/assets/minecraft/common/models/emotes/";
        try (InputStream inputStream = x.getResourceAsStream(string2 + string + ".bobj");){
            if (inputStream == null) {
                eF.a a3 = null;
                return a3;
            }
            eF.a a2 = eF.c(inputStream);
            return a2;
        }
        catch (Exception exception) {
            LOGGER.error("Failed to load new emote from path: {}", (Object)string2, (Object)exception);
            return null;
        }
    }

    public void ah(String string) {
        if (this.oX.contains(string)) {
            return;
        }
        LOGGER.info("Loading prop {}", (Object)string);
        try {
            eF.a a2 = ek.af("assets/minecraft/common/models/props_separated/" + string + ".bobj");
            for (eF.b b2 : a2.oZ) {
                b2.pc = this.oP.oY.qb.get(b2.qd);
            }
            this.oP.b(a2);
            for (eF.b b2 : a2.oZ) {
                b2.pc = this.oQ.oY.qb.get(b2.qd);
            }
            this.oQ.b(a2);
            this.oX.add(string);
            a2.oZ.clear();
            a2.release();
        }
        catch (Exception exception) {
            LOGGER.error("Error loading prop {}", (Object)string, (Object)exception);
        }
    }
}

