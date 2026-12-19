/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.util.concurrent.ThreadFactoryBuilder
 *  org.lwjgl.opengl.GL11
 */
package net.badlion.a;

import com.google.common.util.concurrent.ThreadFactoryBuilder;
import java.awt.image.BufferedImage;
import java.io.InputStream;
import java.net.URL;
import java.net.URLConnection;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ExecutorService;
import javax.imageio.ImageIO;
import net.badlion.a.WJ;
import net.badlion.a.Wk;
import net.badlion.a.Yv;
import net.badlion.a.aBu;
import net.badlion.a.atT;
import net.badlion.a.atW;
import net.badlion.a.db;
import net.badlion.a.fC;
import net.badlion.a.fJ;
import net.badlion.a.fM;
import net.badlion.a.fa;
import net.badlion.a.l;
import net.badlion.a.yQ;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.mods.render.bF;
import net.badlion.clientcommon.util.Pair;
import net.badlion.clientcommon.util.h;
import net.badlion.clientcommon.util.j;
import org.lwjgl.opengl.GL11;

public class atV
extends bF {
    private static final ExecutorService cgl = aBu.newFixedThreadPool(4, new ThreadFactoryBuilder().setNameFormat("Map Choose Thread #%d").build());
    private static final ConcurrentLinkedQueue<Pair<b, BufferedImage>> cgm = new ConcurrentLinkedQueue();
    private transient Class<? extends atT> cgn;
    private transient atT cgo;
    private transient WJ cgp = db.jd.dY("blc/textures/slideout/mods/choosemap/default_border.png");
    private transient WJ cgq = db.jd.dY("blc/textures/slideout/mods/choosemap/red_border.png");
    private transient Map<String, Integer> cgr = new HashMap<String, Integer>();
    public static final int cgs = 60;
    public static final int padding = 2;
    public static final int width = 618;
    public static final int height = 60;
    private final transient List<b> cgt = new ArrayList<b>();

    public atV(Class<? extends atT> clazz) {
        super("ChooseMap", "", false, new Yv[0]);
        try {
            this.cgn = clazz;
            this.cgo = clazz.newInstance();
            this.h(new net.badlion.a.b(l.MIDDLE_CENTER, 0.5f, 0.5f, 618.0f, 60.0f, 1920, 1080));
            this.setShowInModslist(false);
        }
        catch (IllegalAccessException | InstantiationException reflectiveOperationException) {
            reflectiveOperationException.printStackTrace();
        }
    }

    @Override
    public void init() {
        this.registerEvent(net.badlion.clientcommon.event.a.RENDER_GAME);
        this.registerEvent(net.badlion.clientcommon.event.a.MOTION_UPDATE);
        this.registerEvent(net.badlion.clientcommon.event.a.GUI_CLICK_MOUSE);
        this.registerEvent(net.badlion.clientcommon.event.a.SINGLEPLAYER_JOIN);
        this.registerEvent(net.badlion.clientcommon.event.a.SERVER_JOIN);
        super.init();
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void onEvent(Event event) {
        int n2;
        int n3;
        if (!db.getInstance().getWrapper().getActiveModProfile().getCWModToggle().isEnabled()) {
            return;
        }
        if (event instanceof fa && ((fa)event).kM() == 0 && !db.getInstance().fD().isOpen()) {
            int n4 = yQ.aD(db.minecraft.kY());
            n3 = yQ.aE(db.minecraft.UG() - db.minecraft.kZ());
            if (n4 >= this.getX() && n4 <= this.getX() + this.getWidth() && n3 >= this.getY() && n3 <= this.getY() + this.getHeight()) {
                List<b> list = this.cgt;
                synchronized (list) {
                    int n5 = (618 - (this.cgt.size() * 62 - 2)) / 2;
                    for (b b2 : this.cgt) {
                        if ((double)n4 <= (double)this.getX() + (double)(n5 + 60) * this.getScaleX() && (double)n4 >= (double)this.getX() + (double)n5 * this.getScaleX()) {
                            if (this.cgo == null) break;
                            n2 = 0;
                            for (b b3 : this.cgt) {
                                if (!b3.selected) continue;
                                ++n2;
                            }
                            if (!b2.selected && n2 >= 3 || this.cgt.size() == 1) break;
                            this.cgo.c(b2.cgv, b2.selected);
                            b2.selected = !b2.selected;
                            break;
                        }
                        n5 += 62;
                    }
                }
            }
        }
        if (event instanceof fC && this.isEnabled()) {
            if (this.cgt.size() > 1 && (db.minecraft.US() == null || db.minecraft.US().afJ() != Wk.BADLION_OVERLAY)) {
                db.minecraft.k(db.jd.abP().acM());
            }
            while (!cgm.isEmpty()) {
                Pair<b, BufferedImage> pair = cgm.poll();
                n3 = GL11.glGenTextures();
                j.b(n3, pair.getB(), false, false);
                db.getInstance().getWrapper().getActiveModProfile().getChooseMap().cgr.put(pair.getA().cgv, n3);
            }
            this.aDY();
            db.iW.r(1.0f, 1.0f, 999999.0f);
            List<b> list = this.cgt;
            synchronized (list) {
                n3 = (618 - (this.cgt.size() * 62 - 2)) / 2;
                for (b b4 : this.cgt) {
                    db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
                    db.iW.aem();
                    db.iW.adZ();
                    if (this.cgr.containsKey(b4.cgv)) {
                        db.iW.cw(this.cgr.get(b4.cgv));
                        db.iY.b(n3, 0, 60.0f, 60.0f, 60, 60, 60.0f, 60.0f);
                    }
                    db.jl.a(b4.selected ? this.cgq : this.cgp);
                    db.iY.b(n3, 0, 0.0f, 0.0f, 60, 60, 60.0f, 60.0f);
                    int n6 = 12;
                    int n7 = db.badlionFontRenderer.a(b4.cgu, (float)n6, h.a.TEXT);
                    n2 = (60 - n7) / 2;
                    db.badlionFontRenderer.a((float)(n3 + n2), 60 - n6 - 2, b4.cgu, (float)n6, h.a.TEXT);
                    n3 += 62;
                }
                int n8 = 0;
                for (b b5 : this.cgt) {
                    if (!b5.selected) continue;
                    ++n8;
                }
                Object object = "\u00a7fSperre noch \u00a7e" + (3 - n8) + "\u00a7f weitere Map" + (3 - n8 == 1 ? "" : "s") + "..";
                if (n8 >= 3) {
                    object = "Warten..";
                }
                if (this.cgt.size() > 1) {
                    this.a((String)object, 309.0, -30.0);
                } else if (this.cgt.size() == 1) {
                    this.a("Ausgew\u00e4hlte Karte: " + this.cgt.get(0).cgu, 309.0, -30.0);
                }
                int n9 = 15 - (int)(System.currentTimeMillis() - db.getInstance().getWrapper().getActiveModProfile().getChooseMap().bhx().bhd()) / 1000;
                if (n9 > 0 && this.cgt.size() > 1) {
                    this.a("\u00a7fNoch \u00a7c" + n9 + "\u00a7f Sekunde" + (n9 == 1 ? "" : "n"), 309.0, 90.0);
                }
                if (this.cgt.size() == 1) {
                    // empty if block
                }
                this.aDZ();
            }
        }
        if (event instanceof fJ || event instanceof fM) {
            this.disable();
        }
        super.onEvent(event);
    }

    public static BufferedImage kK(String string) {
        try {
            URLConnection uRLConnection = new URL(string).openConnection();
            uRLConnection.addRequestProperty("User-Agent", "Mozilla/4.76");
            uRLConnection.connect();
            InputStream inputStream = uRLConnection.getInputStream();
            return ImageIO.read(inputStream);
        }
        catch (Exception exception) {
            return null;
        }
    }

    public Map<String, Integer> getTextures() {
        return this.cgr;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void bhw() {
        List<b> list = this.cgt;
        synchronized (list) {
            this.cgt.clear();
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void a(b b2) {
        List<b> list = this.cgt;
        synchronized (list) {
            this.cgt.add(b2);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public b kL(String string) {
        List<b> list = this.cgt;
        synchronized (list) {
            for (b b2 : this.cgt) {
                if (!b2.cgv.equals(string)) continue;
                return b2;
            }
        }
        return null;
    }

    public atT bhx() {
        return this.cgo;
    }

    public void bhy() {
        try {
            this.cgo = this.cgn.newInstance();
        }
        catch (IllegalAccessException | InstantiationException reflectiveOperationException) {
            reflectiveOperationException.printStackTrace();
        }
    }

    public void disable() {
        db.getInstance().getWrapper().getActiveModProfile().getShowTimeIcon().bhC();
        db.getInstance().getWrapper().getActiveModProfile().getChooseMap().bhy();
        db.getInstance().getWrapper().getActiveModProfile().getChooseMap().bhw();
        db.getInstance().getWrapper().getActiveModProfile().getShowUsersLeft().bhE().clear();
        db.getInstance().getWrapper().getActiveModProfile().getShowUsersLeft().kJ("");
        db.getInstance().getWrapper().getActiveModProfile().getShowUsersLeft().kO("");
        db.getInstance().getWrapper().getActiveModProfile().getShowUsersRight().bhE().clear();
        db.getInstance().getWrapper().getActiveModProfile().getShowUsersRight().kJ("");
        db.getInstance().getWrapper().getActiveModProfile().getShowUsersRight().kO("");
        db.getInstance().getWrapper().getActiveModProfile().getShowTimeIcon().setEnabled(false);
        db.getInstance().getWrapper().getActiveModProfile().getShowUsersRight().setEnabled(false);
        db.getInstance().getWrapper().getActiveModProfile().getShowUsersLeft().setEnabled(false);
        db.getInstance().getWrapper().getActiveModProfile().getChooseMap().setEnabled(false);
        if (db.getInstance().getWrapper().getActiveModProfile().getCWModToggle().isEnabled()) {
            db.getInstance().getWrapper().getActiveModProfile().getScoreboard().setForceDisabled(false);
        }
    }

    public void a(String string, double d2, double d3) {
        db.badlionFontRenderer.a((float)((int)(d2 - (double)(db.badlionFontRenderer.a(string, 12.0f, h.a.TEXT) / 2))), (int)d3, string, 12.0f, h.a.TEXT);
    }

    static /* synthetic */ atT a(atV atV2) {
        return atV2.cgo;
    }

    static /* synthetic */ ConcurrentLinkedQueue bhz() {
        return cgm;
    }

    public static enum a {
        NONE,
        OPEN_URL,
        SUGGEST_COMMAND,
        RUN_COMMAND;

    }

    public static class b {
        private String cgu;
        private String cgv;
        private String cgw;
        private boolean selected;

        public b(String string, String string2) {
            this.cgv = string;
            this.cgw = string2;
            cgl.submit(new atW(this, string));
            this.cgu = this.cgv.substring(0, 1).toUpperCase(Locale.ROOT) + this.cgv.substring(1, this.cgv.length());
        }
    }
}

