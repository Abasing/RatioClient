/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.primitives.Longs
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.joml.Vector2i
 *  org.joml.Vector3d
 *  org.joml.Vector3dc
 *  org.lwjgl.opengl.GL11
 */
package net.badlion.clientcommon.mods.misc.skyblockaddons.mods;

import com.google.common.primitives.Longs;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectOutputStream;
import java.io.Reader;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.DeflaterOutputStream;
import net.badlion.a.LC;
import net.badlion.a.OG;
import net.badlion.a.UI;
import net.badlion.a.UP;
import net.badlion.a.UX;
import net.badlion.a.VN;
import net.badlion.a.VO;
import net.badlion.a.Ve;
import net.badlion.a.Vg;
import net.badlion.a.Vw;
import net.badlion.a.WJ;
import net.badlion.a.WY;
import net.badlion.a.Wf;
import net.badlion.a.XG;
import net.badlion.a.XW;
import net.badlion.a.XX;
import net.badlion.a.Xe;
import net.badlion.a.Xk;
import net.badlion.a.Xl;
import net.badlion.a.Xu;
import net.badlion.a.Xw;
import net.badlion.a.Yc;
import net.badlion.a.Yv;
import net.badlion.a.aBN;
import net.badlion.a.aBP;
import net.badlion.a.aCN;
import net.badlion.a.aHS;
import net.badlion.a.aHT;
import net.badlion.a.aHW;
import net.badlion.a.aHY;
import net.badlion.a.aHe;
import net.badlion.a.ais;
import net.badlion.a.ait;
import net.badlion.a.akM;
import net.badlion.a.akS;
import net.badlion.a.alH;
import net.badlion.a.alJ;
import net.badlion.a.alK;
import net.badlion.a.alw;
import net.badlion.a.ama;
import net.badlion.a.ass;
import net.badlion.a.asw;
import net.badlion.a.db;
import net.badlion.a.eP;
import net.badlion.a.eS;
import net.badlion.a.eX;
import net.badlion.a.fC;
import net.badlion.a.fT;
import net.badlion.a.fu;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.main.Launch;
import net.badlion.clientcommon.mods.misc.skyblockaddons.mods.y;
import net.badlion.clientcommon.mods.misc.skyblockaddons.mods.z;
import net.badlion.clientcommon.util.W;
import net.badlion.clientcommon.util.ab;
import net.badlion.clientcommon.util.au;
import net.badlion.clientcommon.util.bi;
import net.badlion.clientcommon.util.h;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.joml.Vector2i;
import org.joml.Vector3d;
import org.joml.Vector3dc;
import org.lwjgl.opengl.GL11;

public class x
extends ait {
    public static final HashSet<String> bGX = new HashSet<String>(Arrays.asList("Decoy", "Defuse Kit", "Dungeon Chest Key", "Health Potion VIII", "Inflatable Jerry", "Spirit Leap", "Training Weights", "Trap", "Treasure Talisman", "Revive Stone"));
    private static final WJ bnJ = db.jd.dY("textures/entity/beacon_beam.png");
    private static final Ve bGY = db.minecraft.UW().b(UX.CHEST).kC();
    private static final Ve bGZ = db.minecraft.UW().b(UX.TRAPPED_CHEST).kC();
    private static final Ve bHa = db.minecraft.UW().b(UX.LEVER).kC();
    private static final List<String> bHb = Arrays.asList("minecraft:stone_slab", "minecraft:double_stone_slab", "minecraft:stone_brick_stairs", "minecraft:smooth_stone_slab", "minecraft:stone_brick_slab", "minecraft:diamond_block", "minecraft:gold_block");
    private static final String btB = "blc/skyblock/catacombs/";
    private static final String bHc = "blc/skyblock/DungeonRooms.json";
    private static final Logger LOGGER = LogManager.getLogger(x.class);
    private static final int bHd = 150;
    private static int bHe = 0;
    private transient Map<String, List<b>> bHf;
    private transient List<b> bHg;
    private transient boolean bHh = false;
    private transient int bHi = -1;
    private transient Xk bHj;
    private transient Xk bHk;
    private transient String bHl = "";
    private transient String bHm = "";
    private transient String bHn = "";
    private transient ais skyblockAddons;
    private transient boolean bHo = false;
    private transient Xk bHp;
    private final transient List<aHS> bHq = new ArrayList<aHS>();
    private final transient List<aHS> bHr = new ArrayList<aHS>();
    private transient UI bHs;
    private transient boolean bHt = false;
    private transient alH bHu;
    private final transient Object lock = new Object();
    @aBP
    private final List<String> fairysoulsFound = new ArrayList<String>();

    public x() {
        super("Dungeon Secret Waypoints", "", false, new Yv[0]);
        this.setShowInModslist(false);
    }

    private void a(String string, String string2, String string3, Xk xk2) {
        UP uP2 = db.minecraft.UP();
        if (uP2 == null) {
            return;
        }
        alK alK2 = this.bHu.aLH();
        ArrayList<Vector2i> arrayList = new ArrayList<Vector2i>();
        for (ama object2 : this.bHu.getComponents()) {
            arrayList.add(new Vector2i((int)object2.aMa(), (int)object2.aMb()));
        }
        Object object3 = this.bHu.ae(xk2.getX(), xk2.getY(), xk2.getZ());
        b b2 = new b(string2, string3, (int)object3[0], (int)object3[1], (int)object3[2]);
        Map<String, List<b>> map = this.bHf != null ? this.bHf : new HashMap<String, List<b>>();
        List<b> list = map.get(string);
        if (list == null) {
            list = new ArrayList<b>();
        }
        list.add(b2);
        map.put(string, list);
        try {
            URI exception = this.getClass().getClassLoader().getResource(bHc).toURI();
            File file = new File(exception);
            try (BufferedWriter bufferedWriter = net.badlion.clientcommon.util.x.v(file);){
                db.iQ.toJson(map, (Appendable)bufferedWriter);
            }
            uP2.f(ab.mp("WP Saved"));
        }
        catch (Exception exception) {
            LOGGER.error("Failed to save auction values : " + exception.getMessage(), (Throwable)exception);
            uP2.f(ab.mp("WP Save failed"));
        }
    }

    private void aTo() {
        InputStream inputStream = net.badlion.clientcommon.util.x.getResourceAsStream(bHc);
        if (inputStream != null) {
            try (BufferedReader bufferedReader = net.badlion.clientcommon.util.x.j(inputStream);){
                this.bHf = (Map)db.iQ.fromJson((Reader)bufferedReader, new y(this).getType());
            }
            catch (Exception exception) {
                LOGGER.error("An error occurred while trying to load the Dungeon Waypoints file!", (Throwable)exception);
            }
        } else {
            LOGGER.error("Unable to load the Dungeon Waypoints file!");
        }
    }

    @Override
    public void init() {
        super.init();
        this.setDynamicallyEnabled();
        this.skyblockAddons = db.getInstance().getActiveModProfile().getSkyblockAddons();
        this.registerEvent(net.badlion.clientcommon.event.a.TICK_EVENT);
        this.registerEvent(net.badlion.clientcommon.event.a.ENTITY_DEATH);
        this.registerEvent(net.badlion.clientcommon.event.a.PICK_ITEM);
        this.registerEvent(net.badlion.clientcommon.event.a.CHAT_SENT);
        this.registerEvent(net.badlion.clientcommon.event.a.CLICK_MOUSE);
    }

    public void iL(String string) {
        Object object;
        List<alJ> list;
        Object object222;
        alw alw2 = ais.bhD.aJA().orElse(null);
        UP uP2 = db.minecraft.UP();
        if (alw2 == null || uP2 == null) {
            LOGGER.warn("Tried saving a dungeon room when dungeon room is null");
            return;
        }
        if (alw2.aKV() == null || alw2.aKV().aLk() == null) {
            LOGGER.warn("Tried saving a dungeon room when dungeonPlayer or lastRoom is null");
            return;
        }
        alH alH2 = alw2.aKV().aLk();
        HashMap<Xk, Integer> hashMap = this.i(alH2);
        ArrayList<Long> arrayList = new ArrayList<Long>();
        ArrayList<Vector2i> arrayList2 = new ArrayList<Vector2i>();
        for (Object object222 : this.bHu.getComponents()) {
            arrayList2.add(new Vector2i((int)object222.aMa(), (int)object222.aMb()));
        }
        if (arrayList2.isEmpty()) {
            uP2.f(ab.mp("Error saving room"));
            return;
        }
        Vector2i vector2i = akS.a(alJ.NORTH_WEST, alH2.getComponents());
        object222 = alJ.NORTH_WEST;
        alK alK2 = this.bHu.aLH();
        if (alK2.equals((Object)alK.L_SHAPE) || !alK2.equals((Object)alK.ONE_BY_ONE) && !alK2.equals((Object)alK.TWO_BY_TWO)) {
            list = akS.a(alK2, arrayList2);
            if (list.size() == 1) {
                vector2i = akS.a((alJ)((Object)list.get(0)), alH2.getComponents());
                object222 = (alJ)((Object)list.get(0));
            } else if (alK2.name.contains("1x")) {
                vector2i = akS.a((alJ)((Object)list.get(0)), alH2.getComponents());
                object222 = (alJ)((Object)list.get(0));
            }
        }
        for (Map.Entry object3 : hashMap.entrySet()) {
            object = akS.b((Xk)object3.getKey(), (alJ)((Object)object222), vector2i);
            arrayList.add(akS.a((short)object.getX(), (short)object.getY(), (short)object.getZ(), ((Integer)object3.getValue()).shortValue()));
        }
        Collections.sort(arrayList);
        list = (List<alJ>)Longs.toArray(arrayList);
        try {
            URI exception = this.getClass().getClassLoader().getResource(btB).toURI();
            FileOutputStream fileOutputStream = new FileOutputStream(exception.getPath() + "/" + alK2.name + "/" + string + ".lion", true);
            object = new ObjectOutputStream(new DeflaterOutputStream(fileOutputStream));
            ((ObjectOutputStream)object).writeObject(list);
            ((ObjectOutputStream)object).flush();
            ((ObjectOutputStream)object).close();
            File file = new File(exception.getPath() + "/" + alK2.name + "/" + string + ".skeleton");
            if (file.exists() && file.delete()) {
                uP2.f(ab.mp("Saved"));
            }
        }
        catch (IOException | URISyntaxException exception) {
            exception.printStackTrace();
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * WARNING - void declaration
     */
    private void a(UI uI2, List<c> list, double d2, Xk xk2) {
        Object object = this.lock;
        synchronized (object) {
            UP uP2 = db.minecraft.UP();
            if (uP2 == null) {
                return;
            }
            if (this.bHu != null && this.bHg != null && !this.bHg.isEmpty() && this.bHu.aLS()) {
                Iterator<b> iterator = this.bHg.iterator();
                boolean bl2 = false;
                Object object2 = null;
                String string = this.bHu.aLL();
                while (iterator.hasNext()) {
                    Object object3;
                    Object object4;
                    b b2 = iterator.next();
                    if (list.contains((Object)c.getType(b2.category.toUpperCase(Locale.ROOT)))) {
                        object4 = this.bHu.af(b2.x, b2.y, b2.z);
                        object3 = db.minecraft.Vr().T((int)object4[0], (int)object4[1], (int)object4[2]);
                        OG oG2 = db.getInstance().fl();
                        int n2 = oG2.Ru() != null && oG2.Rv() != null ? 1 : 0;
                        aHS aHS2 = null;
                        if (b2.category.equals("superboom") && this.bHp != null && this.bHp.equals(xk2) && uP2.b((Xk)object3) <= d2) {
                            object2 = this.a(b2);
                            bl2 = false;
                            iterator.remove();
                            aHS2 = new aHS(string, b2.secretName, b2.category);
                        } else if (b2.category.equals("lever") && uP2.b((Xk)object3) <= d2) {
                            object2 = this.a(b2);
                            bl2 = false;
                            iterator.remove();
                        } else if (xk2 != null && object3.getX() == xk2.getX() && object3.getY() == xk2.getY() && object3.getZ() == xk2.getZ() && !b2.category.equals("lever")) {
                            object2 = this.a(b2);
                            bl2 = true;
                            iterator.remove();
                            aHS2 = new aHS(string, b2.secretName, b2.category);
                        } else if (uI2 != null) {
                            object2 = this.a(b2);
                            if (b2.secretType == c.BAT) {
                                List<b> list2 = this.aTt();
                                if (list2.size() == 2) {
                                    void object5;
                                    b b3 = list2.get(0);
                                    if (list2.get(0) == b2) {
                                        b b4 = list2.get(1);
                                    }
                                    int[] nArray = this.bHu.af(object5.x, object5.y, object5.z);
                                    Xk xk3 = db.minecraft.Vr().T(nArray[0], nArray[1], nArray[2]);
                                    if (uP2.b((Xk)object3) > uP2.b(xk3)) {
                                        object2 = this.a((b)object5);
                                        aHS2 = new aHS(string, object5.secretName, object5.category);
                                    } else {
                                        iterator.remove();
                                        aHS2 = new aHS(string, b2.secretName, b2.category);
                                    }
                                }
                            } else {
                                if (uP2.a((Xk)object3) > d2) continue;
                                iterator.remove();
                                aHS2 = new aHS(string, b2.secretName, b2.category);
                            }
                            bl2 = true;
                        }
                        if (aHS2 != null) {
                            this.bHr.add(aHS2);
                            if (n2 != 0) {
                                oG2.Rx().a(oG2.Rv(), new aHY("dungeon-secret-guide", db.iR.toJson(aHS2)));
                            }
                        }
                    }
                    if (!bl2) continue;
                    object4 = this.bHg.iterator();
                    while (object4.hasNext()) {
                        object3 = (b)object4.next();
                        for (OG oG3 : object2) {
                            for (int n2 : this.a((b)object3)) {
                                if (n2 > oG3) {
                                    return;
                                }
                                if (oG3 != n2) continue;
                                object4.remove();
                            }
                        }
                    }
                    return;
                }
            }
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private void B(UI uI2) {
        Object object = this.lock;
        synchronized (object) {
            if (!uI2.WW()) {
                return;
            }
            Vg vg2 = uI2.WY();
            if (vg2 != null) {
                String string = vg2.getDisplayName();
                for (String string2 : bGX) {
                    if (!string.contains(string2)) continue;
                    this.a(uI2, Collections.singletonList(c.ITEM), 36.0, null);
                }
            }
        }
    }

    private void Q(UI uI2) {
        UP uP2 = db.minecraft.UP();
        if (uP2 == null) {
            return;
        }
        if (uI2.WU()) {
            if (this.bHs == uI2) {
                return;
            }
            this.bHs = uI2;
            double d2 = uP2.f(uI2);
            if (d2 <= 150.0) {
                this.a(uI2, Collections.singletonList(c.BAT), 50.0, null);
            }
        }
    }

    private void b(eS eS2) {
        Xw xw2;
        int n2 = eS2.kI();
        if ((n2 == 0 || n2 == 1) && (xw2 = db.minecraft.UU()) != null && xw2.ajV() != null) {
            this.h(xw2.ajW());
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void onEvent(Event event) {
        Object object = this.lock;
        synchronized (object) {
            Object object2;
            Object object3;
            if (!this.isEnabled()) {
                return;
            }
            UP uP2 = db.minecraft.UP();
            if (uP2 == null) {
                return;
            }
            if (event instanceof fC) {
                object3 = db.minecraft.UU();
                this.bHk = object3 != null && object3.ajU() == Xw.a.BLOCK && object3.kx() != null ? object3.kx() : null;
            }
            if (event instanceof eP && asw.isInDungeon()) {
                Object object4;
                if (this.bHu == null) {
                    return;
                }
                object3 = this.bHu.aLL();
                String object5 = ((eP)event).kH();
                if (this.bHi != -1) {
                    if (object5.equals("cancel")) {
                        this.bHi = -1;
                        return;
                    }
                    switch (this.bHi) {
                        case 0: {
                            if (object5.equals("roomname")) {
                                if (object3 == null) {
                                    uP2.f(ab.mp("Room name not found"));
                                    this.bHi = -1;
                                    return;
                                }
                                this.bHn = object3;
                            } else {
                                this.bHn = object5;
                            }
                            this.gp(1);
                            break;
                        }
                        case 1: {
                            this.bHl = object5;
                            this.gp(2);
                            break;
                        }
                        case 2: {
                            this.bHm = object5;
                            this.gp(3);
                        }
                    }
                }
                if (((Matcher)(object2 = Pattern.compile("\\/save (?<roomName>([a-zA-Z0-9- ]+))").matcher(object5))).matches()) {
                    object4 = ((Matcher)object2).group("roomName");
                    this.iL((String)object4);
                }
                if (Pattern.compile("\\/room").matcher(object5).matches()) {
                    if (object3 != null) {
                        uP2.f(ab.mp("Room name: " + (String)object3));
                    } else {
                        uP2.f(ab.mp("Not found"));
                    }
                }
                if (((Matcher)(object2 = Pattern.compile("\\/saveWaypoint (?<roomName>([a-zA-Z0-9- ]+)) (?<secretName>([a-zA-Z0-9- ]+)) (?<secretType>([a-zA-Z0-9- ]+))").matcher(object5))).matches()) {
                    object4 = db.minecraft.Vr().T((int)uP2.lO(), (int)uP2.lP() - 1, (int)uP2.lQ());
                    this.a(((Matcher)object2).group("roomName"), ((Matcher)object2).group("secretName"), ((Matcher)object2).group("secretType"), (Xk)object4);
                }
                if (Pattern.compile("\\/dwpreload").matcher(object5).matches()) {
                    this.aTo();
                    this.aTq();
                    db.jp.b(ais.bhD.bsW::aKf);
                    ais.bhD.bsW.aKh().aKj();
                    ais.bhD.aJA().ifPresent(alw::aLf);
                }
            }
            if (event instanceof fu) {
                this.B(((fu)event).kw());
            }
            if (event instanceof eX) {
                this.Q(((eX)event).kw());
            }
            if (event instanceof eS) {
                this.b((eS)event);
            }
            if (event instanceof fT) {
                if (!akM.bty && (object3 = (alw)ais.bhD.aJA().orElse(null)) != null && ((alw)object3).aKV() != null) {
                    object2 = ((alw)object3).aKV().aLk();
                    if (this.bHu != object2) {
                        this.aTq();
                        this.bHu = object2;
                        this.bHt = object2 != null;
                    } else if (object2 != null && ((alH)object2).aLL() != null && this.bHg == null && !((alH)object2).aLA().is0Secrets() && this.bHt) {
                        this.bHt = false;
                        this.aTs();
                    }
                }
                if (++bHe == 20) {
                    bHe = 0;
                    object3 = uP2.kA();
                    if (object3 == null) {
                        return;
                    }
                    if (this.bHo) {
                        for (UI uI2 : object3.e(this.bHp.getX() - 4, this.bHp.getY() - 4, this.bHp.getZ() - 4, this.bHp.getX() + 4, this.bHp.getY() + 4, this.bHp.getZ() + 4)) {
                            if (uI2.Xx() == -1) continue;
                            this.a(null, Collections.singletonList(c.SUPERBOOM), 100.0, this.bHp);
                            break;
                        }
                        this.bHo = false;
                    }
                    if (!this.bHh) {
                        this.aTo();
                        this.bHh = true;
                    }
                }
            }
        }
    }

    @Override
    public boolean isEnabled() {
        ais ais2 = db.getInstance().getActiveModProfile().getSkyblockAddons();
        return ais2.isEnabled() && ais2.dungeonSecretDisplay.isTrue() && asw.isInDungeon();
    }

    @Override
    public void setDisabled() {
        ais ais2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        ais2.dungeonSecretDisplay.setValue(false);
        super.setDisabled();
    }

    @Override
    public String aDP() {
        return LC.b("Dungeon Secrets Display", new Object[0]);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void h(UUID uUID, String string) {
        if (this.skyblockAddons.dungeonSecretPartySupport.isFalse()) {
            return;
        }
        aHS aHS2 = (aHS)db.iR.fromJson(string, aHS.class);
        boolean bl2 = uUID.equals(Launch.BADLION_UUID);
        if (bl2) {
            Xl xl2 = ab.mr("\u00a73" + LC.b("You collected the {0} secret! Other players in your party have been informed.", "\u00a7b" + aHS2.byY() + "\u00a73"));
            Xl xl3 = ab.a(ab.a("[Parties] ", WY.BLUE, 2), xl2);
            db.minecraft.UP().f(xl3);
            return;
        }
        aHT aHT2 = db.getInstance().fl().Ru();
        if (aHT2 == null) {
            return;
        }
        aHW aHW2 = aHT2.O(uUID);
        if (aHW2 == null) {
            return;
        }
        if (aHS2.byX().equalsIgnoreCase(this.bHu.aLL())) {
            Object object = this.lock;
            synchronized (object) {
                b stringArray = null;
                for (b object32 : this.bHg) {
                    if (!object32.secretName.equals(aHS2.byY()) || !object32.category.equals(aHS2.mq())) continue;
                    stringArray = object32;
                    break;
                }
                if (stringArray == null) {
                    return;
                }
                Object object4 = null;
                if (stringArray.secretName.contains(" - ")) {
                    String[] stringArray2 = stringArray.secretName.split(" - ");
                    for (b b2 : this.bHg) {
                        if (!b2.secretName.startsWith(stringArray2[0]) || !b2.secretName.endsWith("Entrance")) continue;
                        object4 = b2;
                        break;
                    }
                }
                this.bHg.remove(stringArray);
                if (object4 != null) {
                    this.bHg.remove(object4);
                }
                String string2 = (Object)((Object)WY.BLUE) + "\u00a7l[Parties] \u00a73" + LC.b("{0} has collected the {1} secret! It has now been hidden from your mod.", "\u00a7b" + aHW2.getUsername() + "\u00a73", "\u00a7b" + aHS2.byY() + "\u00a73");
                Xl xl2 = ab.mp(string2);
                Xu xu2 = xl2.ajw();
                xu2.f(WY.DARK_AQUA);
                xl2.c(xu2);
                db.minecraft.UP().f(xl2);
            }
            return;
        }
        this.bHq.add(aHS2);
        String string2 = (Object)((Object)WY.BLUE) + "\u00a7l[Parties] \u00a73" + LC.b("{0} has collected the {1} secret in the {2} room! It will be hidden when you get there.", "\u00a7b" + aHW2.getUsername() + "\u00a73", "\u00a7b" + aHS2.byY() + "\u00a73", "\u00a7b" + aHS2.byX() + "\u00a73");
        Xl xl5 = ab.mp(string2);
        Xu xu2 = xl5.ajw();
        xu2.f(WY.DARK_AQUA);
        xl5.c(xu2);
        db.minecraft.UP().f(xl5);
    }

    private int[] a(b b2) {
        int[] nArray;
        String string = b2.secretName;
        if (string.charAt(1) == '/') {
            if (string.charAt(3) == '/') {
                nArray = new int[3];
                nArray[2] = Character.getNumericValue(string.charAt(4));
            } else {
                nArray = new int[2];
            }
            nArray[1] = Character.getNumericValue(string.charAt(2));
        } else {
            nArray = new int[]{Character.getNumericValue(string.charAt(0))};
        }
        return nArray;
    }

    public void gp(int n2) {
        UP uP2 = db.minecraft.UP();
        if (uP2 == null) {
            return;
        }
        switch (n2) {
            case 0: {
                if (this.bHk == null) {
                    uP2.f(ab.mp("Not looking at block"));
                    return;
                }
                this.bHj = this.bHk;
                uP2.f(ab.mp("Please provide room name"));
                break;
            }
            case 1: {
                uP2.f(ab.mp("Please provide waypoint name"));
                break;
            }
            case 2: {
                uP2.f(ab.mp("Please provide waypoint type"));
                break;
            }
            case 3: {
                this.a(this.bHn, this.bHl, this.bHm, this.bHj);
            }
        }
        this.bHi = n2 == 3 ? -1 : n2;
    }

    public void aTp() {
        UP uP2 = db.minecraft.UP();
        if (uP2 == null) {
            return;
        }
        if (this.isEnabled() && this.bHg != null) {
            this.a(uP2, Arrays.asList((Object[])c.values().clone()), 16.0, null);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    protected void aTq() {
        Object object = this.lock;
        synchronized (object) {
            this.bHg = null;
            this.skyblockAddons.aCx().reset();
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void aTr() {
        Object object = this.lock;
        synchronized (object) {
            this.bHq.clear();
            this.bHr.clear();
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private void aTs() {
        Object object = this.lock;
        synchronized (object) {
            if (this.bHu != null && this.bHu.aLL() != null && this.bHf != null) {
                String string = this.bHu.aLL();
                ArrayList<b> arrayList = new ArrayList<b>();
                List<b> list = this.bHf.get(string);
                if (list != null) {
                    arrayList.addAll(list);
                }
                if (!arrayList.isEmpty()) {
                    this.bHg = arrayList;
                    if ((this.bHr.isEmpty() || this.bHq.isEmpty()) && this.skyblockAddons.dungeonSecretPartySupport.isTrue()) {
                        Object object2;
                        Object object32;
                        ArrayList<b> arrayList2 = new ArrayList<b>();
                        for (b object4 : this.bHg) {
                            object32 = new ArrayList<aHS>();
                            object32.addAll(this.bHq);
                            object32.addAll(this.bHr);
                            object2 = object32.iterator();
                            while (object2.hasNext()) {
                                aHS aHS2 = (aHS)object2.next();
                                if (!Objects.equals(string, aHS2.byX()) || !object4.secretName.equals(aHS2.byY()) || !object4.category.equals(aHS2.mq())) continue;
                                arrayList2.add(object4);
                            }
                        }
                        ArrayList arrayList3 = new ArrayList();
                        for (Object object32 : arrayList2) {
                            if (!((b)object32).secretName.contains(" - ")) continue;
                            object2 = ((b)object32).secretName.split(" - ");
                            for (b b2 : this.bHg) {
                                if (!b2.secretName.startsWith(object2[0]) || !b2.secretName.endsWith("Entrance")) continue;
                                arrayList3.add(b2);
                            }
                        }
                        arrayList2.addAll(arrayList3);
                        if (arrayList2.size() > 0) {
                            this.bHg.removeAll(arrayList2);
                            String string2 = (Object)((Object)WY.BLUE) + "\u00a7l[Parties] \u00a73" + LC.b("{0} secrets have already been collected in this room.", "\u00a7b" + arrayList2.size() + "\u00a73");
                            object32 = ab.mp(string2);
                            object2 = ((Xl)object32).ajw();
                            object2.f(WY.DARK_AQUA);
                            ((Xl)object32).c((Xu)object2);
                            db.minecraft.UP().f((Xl)object32);
                        }
                    }
                }
            }
        }
    }

    private boolean U(Vg vg2) {
        VO vO2;
        VN vN2;
        VN vN3;
        if (vg2 != null && vg2.aaM() && (vN3 = vg2.aaN().en("SkullOwner")) != null && (vN2 = vN3.en("Properties")) != null && (vO2 = vN2.n("textures", 10)) != null && vO2.adA() > 0) {
            for (int i2 = 0; i2 < vO2.adA(); ++i2) {
                String string = vO2.cY(i2).getString("Value");
                if (string == null || !string.equals("eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvYjk2OTIzYWQyNDczMTAwMDdmNmFlNWQzMjZkODQ3YWQ1Mzg2NGNmMTZjMzU2NWExODFkYzhlNmIyMGJlMjM4NyJ9fX0=")) continue;
                return true;
            }
        }
        return false;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void h(Vector3dc vector3dc) {
        Object object = this.lock;
        synchronized (object) {
            if (this.isEnabled()) {
                if (this.bHu == null || this.bHu.aLL() == null || vector3dc == null) {
                    return;
                }
                String string = this.bHu.aLL();
                Yc yc2 = db.minecraft.kA();
                if (yc2 == null) {
                    return;
                }
                List<UI> list = yc2.e(vector3dc.x() - 1.0, vector3dc.y() - 3.0, vector3dc.z() - 1.0, vector3dc.x() + 1.0, vector3dc.y() + 3.0, vector3dc.z() + 1.0);
                for (UI uI2 : list) {
                    if (!uI2.WL() || !this.U(uI2.XB())) continue;
                    if (this.fairysoulsFound.contains(string)) {
                        this.a(uI2, Collections.singletonList(c.FAIRYSOUL), 36.0, null);
                        return;
                    }
                    this.fairysoulsFound.add(string);
                    db.getInstance().getModProfileManager().aoe();
                    return;
                }
            }
        }
    }

    private HashMap<Xk, Integer> i(alH alH2) {
        HashMap<Xk, Integer> hashMap = new HashMap<Xk, Integer>();
        Yc yc2 = db.minecraft.kA();
        if (yc2 == null) {
            return hashMap;
        }
        ArrayList<Vector2i> arrayList = new ArrayList<Vector2i>();
        for (ama ama2 : alH2.getComponents()) {
            arrayList.add(new Vector2i((int)ama2.aMa(), (int)ama2.aMb()));
        }
        if (!arrayList.isEmpty()) {
            Iterator iterator = arrayList.iterator();
            while (iterator.hasNext()) {
                Vector2i vector2i;
                Vector2i vector2i2 = vector2i = (Vector2i)iterator.next();
                int n2 = akS.a(yc2, vector2i2.x, vector2i2.y);
                int n3 = akS.b(yc2, vector2i2.x, vector2i2.y);
                Xk xk2 = db.minecraft.Vr().T(vector2i2.x, n2, vector2i2.y);
                Xk xk3 = db.minecraft.Vr().T(vector2i2.x + 32, n3, vector2i2.y + 32);
                List<Xk> list = db.minecraft.Vr().c(xk2, xk3);
                for (Xk xk4 : list) {
                    XW xW2;
                    XX xX2 = db.minecraft.kA().k(xk4);
                    if (xX2 == null || (xW2 = xX2.alW()) == null || xW2.akK() || !akS.btN.contains(akS.c(xX2, xk4))) continue;
                    hashMap.put(xk4, akS.c(xX2, xk4));
                }
            }
        }
        return hashMap;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void C(Xk xk2) {
        Object object = this.lock;
        synchronized (object) {
            if (this.isEnabled()) {
                Yc yc2 = db.minecraft.kA();
                UP uP2 = db.minecraft.UP();
                if (yc2 == null || uP2 == null) {
                    return;
                }
                if (xk2 == null || yc2.k(xk2) == null || this.bHu == null) {
                    return;
                }
                Vg vg2 = uP2.YF().cJ(0);
                if (!vg2.isEmpty() && WY.getTextWithoutFormattingCodes(vg2.getDisplayName()).startsWith("Haunt")) {
                    return;
                }
                XW xW2 = yc2.k(xk2).alW();
                if (xW2.akD().a(bHa)) {
                    this.a(null, Collections.singletonList(c.LEVER), 25.0, xk2);
                } else if ((xW2.akD().a(bGY) || xW2.akD().a(bGZ) || xW2.aad()) && this.bHu.aLL() != null && this.bHg != null && !this.bHg.isEmpty()) {
                    this.a(null, Arrays.asList(c.CHEST, c.WITHER, c.FAIRYSOUL), 0.0, xk2);
                } else {
                    this.bHo = true;
                    this.bHp = xk2;
                }
            }
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void render() {
        Object object = this.lock;
        synchronized (object) {
            Yc yc2 = db.minecraft.kA();
            if (yc2 == null || this.bHg == null || this.bHu == null || this.bHu.aLP() == null) {
                return;
            }
            db.iW.aes();
            db.iW.aen();
            db.iW.dM(false);
            if (this.skyblockAddons.dungeonSecretDisplayBeamThroughWalls.isTrue()) {
                db.iW.adX();
            }
            db.iW.adT();
            db.iW.adZ();
            db.iW.aW(770, 771);
            Vector3d vector3d = bi.l(db.ja.afe());
            db.iW.b((Vector3dc)vector3d.negate());
            Wf wf2 = db.ja;
            boolean bl2 = this.skyblockAddons.customDungeonWaypointColors.getValue();
            for (b b2 : this.bHg) {
                if (b2.secretType == null) {
                    b2.secretType = c.valueOf(b2.category.toUpperCase(Locale.ROOT));
                }
                if (b2.secretType != c.FAIRYSOUL && this.bHu.aLJ() == this.bHu.aLI()) continue;
                int[] nArray = this.bHu.af(b2.x, b2.y, b2.z);
                Xk xk2 = db.minecraft.Vr().T(nArray[0], nArray[1], nArray[2]);
                ass ass2 = this.a(b2.secretType, xk2);
                if (ass2 == null) {
                    return;
                }
                c c2 = b2.secretType;
                if (b2.category.equals("fairysoul") && (this.skyblockAddons.dungeonSecretDisplayFairysouls.isFalse() || this.skyblockAddons.dungeonSecretDisplayHideClaimedFairysouls.isTrue() && this.fairysoulsFound.contains(this.bHu.aLL()))) continue;
                aCN aCN2 = new aCN();
                if (bl2) {
                    int n2 = this.a(b2)[0];
                    boolean bl3 = false;
                    for (d d2 : this.skyblockAddons.customDungeonWaypointColorList) {
                        if (!d2.isEnabled() || d2.secretNumber != n2) continue;
                        aCN2 = d2.color;
                        bl3 = true;
                        break;
                    }
                    if (!bl3) {
                        aCN2.setColor(b2.secretType.color);
                    }
                } else {
                    aCN2.setColor(b2.secretType.color);
                }
                if (xk2 == null || this.skyblockAddons.dungeonSecretWaypointsHideEntrance.getValue().booleanValue() && b2.secretType == c.ENTRANCE || this.skyblockAddons.dungeonSecretWaypointsHideLever.getValue().booleanValue() && b2.secretType == c.LEVER || this.skyblockAddons.dungeonSecretWaypointsHideSuperboom.getValue().booleanValue() && b2.secretType == c.SUPERBOOM) continue;
                if (b2.category != null && this.skyblockAddons.dungeonSecretDisplayBeam.getValue().booleanValue()) {
                    if (!this.skyblockAddons.dungeonSecretWaypointsBeacon.getValue().booleanValue()) {
                        this.a(wf2, xk2, c2, aCN2);
                    }
                    this.a(wf2, ass2, aCN2);
                }
                if (!this.skyblockAddons.dungeonSecretDisplayName.getValue().booleanValue()) continue;
                this.a(b2, xk2);
            }
            db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
            db.iW.aea();
            db.iW.adT();
            db.iW.aem();
            db.iW.dM(true);
            db.iW.adY();
            db.iW.aet();
        }
    }

    private void a(b b2, Xk xk2) {
        Vw vw2 = db.minecraft.getRenderManager();
        double d2 = xk2.getX();
        double d3 = xk2.getY();
        double d4 = xk2.getZ();
        double d5 = (double)xk2.getX() - vw2.acs();
        double d6 = (double)xk2.getY() - vw2.act();
        double d7 = (double)xk2.getZ() - vw2.acu();
        double d8 = Math.sqrt(d5 * d5 + d6 * d6 + d7 * d7);
        String string = b2.secretName + " [" + (int)d8 + "m]";
        double d9 = (double)db.minecraft.getGameSettings().agq() * 12.0;
        if (d8 > d9) {
            d8 = d9;
        }
        float f2 = ((float)d8 * 0.1f + 1.0f) * 0.0266f;
        int n2 = db.badlionFontRenderer.a(string, 10.0f, h.a.TITLE) / 2;
        float f3 = -vw2.getPlayerViewY();
        float f4 = vw2.getPlayerViewX();
        float f5 = 180.0f;
        if (db.getInstance().fr().is1_14AndUp() && db.minecraft.getGameSettings().ahf() == 2) {
            f4 -= 180.0f;
            f5 = 0.0f;
        }
        db.iW.aes();
        db.iW.s((float)d2, (float)d3 + 0.5f, (float)d4);
        if (!db.getInstance().fr().is1_17AndUp()) {
            GL11.glNormal3f((float)0.0f, (float)1.0f, (float)0.0f);
        }
        db.iW.A(f3, 0.0f, 1.0f, 0.0f);
        db.iW.A(f4, 1.0f, 0.0f, 0.0f);
        db.iW.A(f5, 0.0f, 0.0f, 1.0f);
        db.iW.r(f2, f2, f2);
        db.iW.dM(false);
        db.iW.adY();
        if (d8 < d9) {
            db.iW.dM(true);
        }
        ais ais2 = db.getInstance().getActiveModProfile().getSkyblockAddons();
        aCN aCN2 = ais2.dungeonSecretTextColor;
        aCN aCN3 = ais2.dungeonSecretBGColor;
        db.iW.aek();
        db.iW.L(1.0f, 3.0f);
        db.iY.f(-n2 - 2, -2, n2 + 2, 9, aCN3.brc());
        db.iW.L(1.0f, 1.0f);
        db.iY.f(-n2 - 1, -1, n2 + 1, 8, W.S(38, 0, 0, 0));
        db.iW.adX();
        db.iW.dM(false);
        db.iW.L(1.0f, 7.0f);
        db.iY.f(-n2 - 2, -2, n2 + 2, 9, W.S(40, aCN3.Ay().getRed(), aCN3.Ay().getGreen(), aCN3.Ay().getBlue()));
        db.iW.L(1.0f, 5.0f);
        db.iY.f(-n2 - 1, -1, n2 + 1, 8, W.S(38, 0, 0, 0));
        db.iW.ael();
        db.iW.aem();
        db.iW.color(aCN3.Ay().getRed(), aCN3.Ay().getGreen(), aCN3.Ay().getBlue(), aCN3.Ay().getAlpha());
        db.badlionFontRenderer.a((float)(-n2), -2.0f, string, 10.0f, h.a.TITLE, aCN2);
        db.iW.adY();
        db.badlionFontRenderer.a((float)(-n2), -2.0f, string, 10.0f, h.a.TITLE, aCN2);
        db.iW.dM(true);
        db.iW.adZ();
        if (this.skyblockAddons.dungeonSecretDisplayBeamThroughWalls.isTrue()) {
            db.iW.adX();
        }
        db.iW.dM(true);
        db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
        db.iW.aet();
    }

    private void a(Wf wf2, Xk xk2, c c2, aCN aCN2) {
        Yc yc2 = db.minecraft.kA();
        if (yc2 == null) {
            return;
        }
        int n2 = 255 - (int)Math.ceil(xk2.getY());
        double d2 = (float)db.minecraft.kA().anc() + db.minecraft.UR().ake();
        double d3 = XG.x(-d2 * 0.2 - (double)XG.w(-d2 * 0.1));
        double d4 = -1.0 + d3;
        double d5 = (double)n2 + d4;
        aCN2.dL(this.skyblockAddons.dungeonSecretWaypointsOpacity.floatValue());
        db.minecraft.UM().q(bnJ);
        XX xX2 = yc2.k(xk2);
        double d6 = 0.0;
        if (this.skyblockAddons.dungeonSecretDisplayBetterFit.isTrue() && c2 != c.LEVER) {
            d6 = xX2.alW().akX() && xX2.alX() != null && xX2.alX().equals((Object)au.BOTTOM) ? 0.5 : xX2.alW().f(xX2, yc2, xk2);
        }
        wf2.a(7, Wf.a.POSITION_TEX_COLOR);
        wf2.A((double)xk2.getX() + 0.2, (double)(xk2.getY() + 1) - d6, (double)xk2.getZ() + 0.2).b(1.0, d5).B(aCN2.bqZ(), aCN2.bra(), aCN2.brb(), aCN2.getAlpha()).endVertex();
        wf2.A((double)xk2.getX() + 0.2, (double)(xk2.getY() + 1) + (double)n2, (double)xk2.getZ() + 0.2).b(1.0, d4).B(aCN2.bqZ(), aCN2.bra(), aCN2.brb(), aCN2.getAlpha()).endVertex();
        wf2.A((double)xk2.getX() + 0.8, (double)(xk2.getY() + 1) + (double)n2, (double)xk2.getZ() + 0.2).b(0.0, d4).B(aCN2.bqZ(), aCN2.bra(), aCN2.brb(), aCN2.getAlpha()).endVertex();
        wf2.A((double)xk2.getX() + 0.8, (double)(xk2.getY() + 1) - d6, (double)xk2.getZ() + 0.2).b(0.0, d5).B(aCN2.bqZ(), aCN2.bra(), aCN2.brb(), aCN2.getAlpha()).endVertex();
        wf2.A((double)xk2.getX() + 0.8, (double)(xk2.getY() + 1) - d6, (double)xk2.getZ() + 0.8).b(1.0, d5).B(aCN2.bqZ(), aCN2.bra(), aCN2.brb(), aCN2.getAlpha()).endVertex();
        wf2.A((double)xk2.getX() + 0.8, (double)(xk2.getY() + 1) + (double)n2, (double)xk2.getZ() + 0.8).b(1.0, d4).B(aCN2.bqZ(), aCN2.bra(), aCN2.brb(), aCN2.getAlpha()).endVertex();
        wf2.A((double)xk2.getX() + 0.2, (double)(xk2.getY() + 1) + (double)n2, (double)xk2.getZ() + 0.8).b(0.0, d4).B(aCN2.bqZ(), aCN2.bra(), aCN2.brb(), aCN2.getAlpha()).endVertex();
        wf2.A((double)xk2.getX() + 0.2, (double)(xk2.getY() + 1) - d6, (double)xk2.getZ() + 0.8).b(0.0, d5).B(aCN2.bqZ(), aCN2.bra(), aCN2.brb(), aCN2.getAlpha()).endVertex();
        wf2.A((double)xk2.getX() + 0.8, (double)(xk2.getY() + 1) - d6, (double)xk2.getZ() + 0.2).b(1.0, d5).B(aCN2.bqZ(), aCN2.bra(), aCN2.brb(), aCN2.getAlpha()).endVertex();
        wf2.A((double)xk2.getX() + 0.8, (double)(xk2.getY() + 1) + (double)n2, (double)xk2.getZ() + 0.2).b(1.0, d4).B(aCN2.bqZ(), aCN2.bra(), aCN2.brb(), aCN2.getAlpha()).endVertex();
        wf2.A((double)xk2.getX() + 0.8, (double)(xk2.getY() + 1) + (double)n2, (double)xk2.getZ() + 0.8).b(0.0, d4).B(aCN2.bqZ(), aCN2.bra(), aCN2.brb(), aCN2.getAlpha()).endVertex();
        wf2.A((double)xk2.getX() + 0.8, (double)(xk2.getY() + 1) - d6, (double)xk2.getZ() + 0.8).b(0.0, d5).B(aCN2.bqZ(), aCN2.bra(), aCN2.brb(), aCN2.getAlpha()).endVertex();
        wf2.A((double)xk2.getX() + 0.2, (double)(xk2.getY() + 1) - d6, (double)xk2.getZ() + 0.8).b(1.0, d5).B(aCN2.bqZ(), aCN2.bra(), aCN2.brb(), aCN2.getAlpha()).endVertex();
        wf2.A((double)xk2.getX() + 0.2, (double)(xk2.getY() + 1) + (double)n2, (double)xk2.getZ() + 0.8).b(1.0, d4).B(aCN2.bqZ(), aCN2.bra(), aCN2.brb(), aCN2.getAlpha()).endVertex();
        wf2.A((double)xk2.getX() + 0.2, (double)(xk2.getY() + 1) + (double)n2, (double)xk2.getZ() + 0.2).b(0.0, d4).B(aCN2.bqZ(), aCN2.bra(), aCN2.brb(), aCN2.getAlpha()).endVertex();
        wf2.A((double)xk2.getX() + 0.2, (double)(xk2.getY() + 1) - d6, (double)xk2.getZ() + 0.2).b(0.0, d5).B(aCN2.bqZ(), aCN2.bra(), aCN2.brb(), aCN2.getAlpha()).endVertex();
        wf2.RH();
    }

    private void a(Wf wf2, ass ass2, aCN aCN2) {
        if (ass2 == null) {
            return;
        }
        if (this.skyblockAddons.dungeonSecretWaypointsOutLines.getValue().booleanValue()) {
            db.iW.ci(3.0f);
            wf2.a(1, Wf.a.POSITION_COLOR);
            wf2.A(ass2.minX, ass2.maxY, ass2.minZ).B(aCN2.bqZ(), aCN2.bra(), aCN2.brb(), aCN2.getAlpha()).endVertex();
            wf2.A(ass2.maxX, ass2.maxY, ass2.minZ).B(aCN2.bqZ(), aCN2.bra(), aCN2.brb(), aCN2.getAlpha()).endVertex();
            wf2.A(ass2.minX, ass2.maxY, ass2.maxZ).B(aCN2.bqZ(), aCN2.bra(), aCN2.brb(), aCN2.getAlpha()).endVertex();
            wf2.A(ass2.maxX, ass2.maxY, ass2.maxZ).B(aCN2.bqZ(), aCN2.bra(), aCN2.brb(), aCN2.getAlpha()).endVertex();
            wf2.A(ass2.minX, ass2.minY, ass2.minZ).B(aCN2.bqZ(), aCN2.bra(), aCN2.brb(), aCN2.getAlpha()).endVertex();
            wf2.A(ass2.maxX, ass2.minY, ass2.minZ).B(aCN2.bqZ(), aCN2.bra(), aCN2.brb(), aCN2.getAlpha()).endVertex();
            wf2.A(ass2.minX, ass2.minY, ass2.maxZ).B(aCN2.bqZ(), aCN2.bra(), aCN2.brb(), aCN2.getAlpha()).endVertex();
            wf2.A(ass2.maxX, ass2.minY, ass2.maxZ).B(aCN2.bqZ(), aCN2.bra(), aCN2.brb(), aCN2.getAlpha()).endVertex();
        } else {
            wf2.a(7, Wf.a.POSITION_COLOR);
        }
        wf2.A(ass2.maxX, ass2.minY, ass2.maxZ).B(aCN2.bqZ(), aCN2.bra(), aCN2.brb(), aCN2.getAlpha()).endVertex();
        wf2.A(ass2.maxX, ass2.maxY, ass2.maxZ).B(aCN2.bqZ(), aCN2.bra(), aCN2.brb(), aCN2.getAlpha()).endVertex();
        wf2.A(ass2.minX, ass2.maxY, ass2.maxZ).B(aCN2.bqZ(), aCN2.bra(), aCN2.brb(), aCN2.getAlpha()).endVertex();
        wf2.A(ass2.minX, ass2.minY, ass2.maxZ).B(aCN2.bqZ(), aCN2.bra(), aCN2.brb(), aCN2.getAlpha()).endVertex();
        wf2.A(ass2.minX, ass2.minY, ass2.minZ).B(aCN2.bqZ(), aCN2.bra(), aCN2.brb(), aCN2.getAlpha()).endVertex();
        wf2.A(ass2.minX, ass2.maxY, ass2.minZ).B(aCN2.bqZ(), aCN2.bra(), aCN2.brb(), aCN2.getAlpha()).endVertex();
        wf2.A(ass2.maxX, ass2.maxY, ass2.minZ).B(aCN2.bqZ(), aCN2.bra(), aCN2.brb(), aCN2.getAlpha()).endVertex();
        wf2.A(ass2.maxX, ass2.minY, ass2.minZ).B(aCN2.bqZ(), aCN2.bra(), aCN2.brb(), aCN2.getAlpha()).endVertex();
        wf2.A(ass2.minX, ass2.maxY, ass2.minZ).B(aCN2.bqZ(), aCN2.bra(), aCN2.brb(), aCN2.getAlpha()).endVertex();
        wf2.A(ass2.minX, ass2.maxY, ass2.maxZ).B(aCN2.bqZ(), aCN2.bra(), aCN2.brb(), aCN2.getAlpha()).endVertex();
        wf2.A(ass2.maxX, ass2.maxY, ass2.maxZ).B(aCN2.bqZ(), aCN2.bra(), aCN2.brb(), aCN2.getAlpha()).endVertex();
        wf2.A(ass2.maxX, ass2.maxY, ass2.minZ).B(aCN2.bqZ(), aCN2.bra(), aCN2.brb(), aCN2.getAlpha()).endVertex();
        wf2.A(ass2.minX, ass2.minY, ass2.maxZ).B(aCN2.bqZ(), aCN2.bra(), aCN2.brb(), aCN2.getAlpha()).endVertex();
        wf2.A(ass2.minX, ass2.minY, ass2.minZ).B(aCN2.bqZ(), aCN2.bra(), aCN2.brb(), aCN2.getAlpha()).endVertex();
        wf2.A(ass2.maxX, ass2.minY, ass2.minZ).B(aCN2.bqZ(), aCN2.bra(), aCN2.brb(), aCN2.getAlpha()).endVertex();
        wf2.A(ass2.maxX, ass2.minY, ass2.maxZ).B(aCN2.bqZ(), aCN2.bra(), aCN2.brb(), aCN2.getAlpha()).endVertex();
        wf2.A(ass2.maxX, ass2.minY, ass2.maxZ).B(aCN2.bqZ(), aCN2.bra(), aCN2.brb(), aCN2.getAlpha()).endVertex();
        wf2.A(ass2.maxX, ass2.minY, ass2.minZ).B(aCN2.bqZ(), aCN2.bra(), aCN2.brb(), aCN2.getAlpha()).endVertex();
        wf2.A(ass2.maxX, ass2.maxY, ass2.minZ).B(aCN2.bqZ(), aCN2.bra(), aCN2.brb(), aCN2.getAlpha()).endVertex();
        wf2.A(ass2.maxX, ass2.maxY, ass2.maxZ).B(aCN2.bqZ(), aCN2.bra(), aCN2.brb(), aCN2.getAlpha()).endVertex();
        wf2.A(ass2.minX, ass2.minY, ass2.minZ).B(aCN2.bqZ(), aCN2.bra(), aCN2.brb(), aCN2.getAlpha()).endVertex();
        wf2.A(ass2.minX, ass2.minY, ass2.maxZ).B(aCN2.bqZ(), aCN2.bra(), aCN2.brb(), aCN2.getAlpha()).endVertex();
        wf2.A(ass2.minX, ass2.maxY, ass2.maxZ).B(aCN2.bqZ(), aCN2.bra(), aCN2.brb(), aCN2.getAlpha()).endVertex();
        wf2.A(ass2.minX, ass2.maxY, ass2.minZ).B(aCN2.bqZ(), aCN2.bra(), aCN2.brb(), aCN2.getAlpha()).endVertex();
        wf2.RH();
    }

    private void a(Set<Xk> set, List<Xk> list, Xk xk2) {
        Yc yc2 = db.minecraft.kA();
        if (yc2 == null) {
            return;
        }
        if (!set.add(xk2)) {
            return;
        }
        String string = yc2.k(xk2).alW().akY();
        if (bHb.contains(string)) {
            list.add(xk2);
            this.a(set, list, xk2.a(Xe.UP, 1));
            this.a(set, list, xk2.a(Xe.DOWN, 1));
            this.a(set, list, xk2.a(Xe.EAST, 1));
            this.a(set, list, xk2.a(Xe.WEST, 1));
            this.a(set, list, xk2.a(Xe.NORTH, 1));
            this.a(set, list, xk2.a(Xe.SOUTH, 1));
        }
    }

    private List<b> aTt() {
        ArrayList<b> arrayList = new ArrayList<b>();
        if (this.bHg != null) {
            for (b b2 : this.bHg) {
                if (b2.secretType != c.BAT || this.bHq.contains(b2) || this.bHr.contains(b2)) continue;
                arrayList.add(b2);
            }
        }
        return arrayList;
    }

    private ass a(c c2, Xk xk2) {
        Object object;
        Object object2;
        Yc yc2 = db.minecraft.kA();
        if (yc2 == null) {
            return null;
        }
        double d2 = 0.0;
        double d3 = 0.0;
        double d4 = 0.0;
        double d5 = 1.0;
        double d6 = 1.0;
        double d7 = 1.0;
        if (c2 == c.SUPERBOOM && this.skyblockAddons.dungeonSecretDisplayHighlightWholeCrypt.isTrue()) {
            object2 = new HashSet();
            object = new ArrayList();
            try {
                this.a((Set<Xk>)object2, (List<Xk>)object, xk2);
            }
            catch (StackOverflowError stackOverflowError) {
                // empty catch block
            }
            for (Xk xk3 : object) {
                int n2 = xk3.getX() - xk2.getX();
                int n3 = xk3.getY() - xk2.getY();
                int n4 = xk3.getZ() - xk2.getZ();
                d2 = Math.min(d2, (double)n2);
                d3 = Math.min(d3, (double)n3);
                d4 = Math.min(d4, (double)n4);
                d5 = Math.max(d5, (double)(n2 + 1));
                d6 = Math.max(d6, (double)(n3 + 1));
                d7 = Math.max(d7, (double)(n4 + 1));
            }
            if (d2 != 0.0 && d3 != 0.0 && d4 != 0.0 && d5 != 1.0 && d6 != 1.0 && d7 != 1.0) {
                return new ass((double)xk2.getX() + d2, (double)xk2.getY() + d3, (double)xk2.getZ() + d4, (double)xk2.getX() + d5, (double)xk2.getY() + d6, (double)xk2.getZ() + d7).W(0.002f, 0.002f, 0.002f);
            }
        }
        object2 = yc2.k(xk2);
        if (this.skyblockAddons.dungeonSecretDisplayBetterFit.isTrue()) {
            if (object2.alW().akX()) {
                object = object2.alX();
                if (object != null) {
                    switch (z.bHw[((Enum)object).ordinal()]) {
                        case 1: {
                            d3 = 0.5;
                            break;
                        }
                        case 2: {
                            d3 = 0.0;
                            d6 = 0.5;
                            break;
                        }
                        case 3: {
                            d3 = 0.0;
                        }
                    }
                }
            } else {
                d6 = object2.alW().f((XX)object2, yc2, xk2);
                d3 = object2.alW().c((XX)object2, yc2, xk2);
            }
            d2 = object2.alW().b((XX)object2, yc2, xk2);
            d5 = object2.alW().e((XX)object2, yc2, xk2);
            d4 = object2.alW().d((XX)object2, yc2, xk2);
            d7 = object2.alW().g((XX)object2, yc2, xk2);
        }
        return new ass((double)xk2.getX() + d2, (double)xk2.getY() + d3, (double)xk2.getZ() + d4, (double)xk2.getX() + d5, (double)xk2.getY() + d6, (double)xk2.getZ() + d7).W(0.002f, 0.002f, 0.002f);
    }

    public void aTu() {
        this.aTp();
    }

    @aBN
    private static class b {
        public String secretName;
        public String category;
        public int x;
        public int y;
        public int z;
        private transient c secretType;

        public b(String string, String string2, int n2, int n3, int n4) {
            this.secretName = string;
            this.category = string2;
            this.x = n2;
            this.y = n3;
            this.z = n4;
            this.secretType = null;
        }
    }

    @aBN
    public static class d
    extends aHe {
        public int secretNumber;
        public aCN color;
        public c type;

        public d(int n2, c c2) {
            super(null, true);
            this.secretNumber = n2;
            this.type = c2;
            this.color = new aCN(a.values()[this.secretNumber % 10].color);
        }

        public c aTv() {
            return this.type;
        }

        public void o(aCN aCN2) {
            this.color = aCN2;
        }

        public void a(c c2) {
            this.type = c2;
        }

        public void gq(int n2) {
            this.secretNumber = n2;
        }

        @Override
        public String apv() {
            return this.type == null ? LC.b("Waypoint", new Object[0]) : LC.b("Waypoint", new Object[0]) + "-" + this.secretNumber;
        }
    }

    private static enum a {
        DARK_RED(-1434451968),
        ORANGE(-1426750927),
        LIME(-1430261947),
        LIGHT_GREEN(-1431633981),
        LIGHT_BLUE(-1438460684),
        DARK_BLUE(-1438424104),
        LIGHT_PINK(-1426407724),
        PURPLE(-1433329996),
        DARK_PINK(-1427098906),
        WHITE(-1426063361);

        private final int color;

        private a(int n3) {
            this.color = n3;
        }
    }

    public static enum c {
        LEVER("lever", 1358907648),
        CHEST("chest", 1342636287),
        FAIRYSOUL("fairysoul", 1358889138),
        ITEM("item", 1342201343),
        SUPERBOOM("superboom", 0x50FF0000),
        WITHER("wither", 0x50000000),
        BAT("bat", 1352532223),
        ENTRANCE("entrance", 1357446912),
        PUZZLE("puzzle", 1342636287);

        private final String name;
        private final int color;

        private c(String string2, int n3) {
            this.name = string2;
            this.color = n3;
        }

        public int getColor() {
            return this.color;
        }

        private static c getType(String string) {
            try {
                return c.valueOf(string);
            }
            catch (IllegalArgumentException illegalArgumentException) {
                LOGGER.debug(illegalArgumentException.getMessage());
                return ENTRANCE;
            }
        }
    }
}

