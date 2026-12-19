/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  a
 *  avc
 *  avy
 *  aww
 *  awx
 *  bab
 *  bms
 *  com.google.common.base.Splitter
 *  com.google.common.collect.Lists
 *  com.google.common.collect.Sets
 *  ec
 *  ed
 *  et
 *  et$a
 *  ew
 *  ew$a
 *  mq
 *  mw
 *  na
 *  org.apache.commons.lang3.StringUtils
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.lwjgl.input.Keyboard
 *  org.lwjgl.input.Mouse
 *  pm
 *  tv.twitch.chat.ChatUserInfo
 *  zs
 */
import com.google.common.base.Splitter;
import com.google.common.collect.Lists;
import com.google.common.collect.Sets;
import java.awt.Toolkit;
import java.awt.datatransfer.DataFlavor;
import java.awt.datatransfer.StringSelection;
import java.awt.datatransfer.Transferable;
import java.io.File;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Set;
import net.badlion.a.A;
import net.badlion.a.Wr;
import net.badlion.a.aPS;
import net.badlion.a.aaW;
import net.badlion.a.ais;
import net.badlion.a.aqk;
import net.badlion.a.awy;
import net.badlion.a.db;
import net.badlion.a.eP;
import net.badlion.a.fa;
import net.badlion.a.fc;
import net.badlion.a.fr;
import net.badlion.a.im;
import net.badlion.a.nW;
import net.badlion.a.yM;
import net.badlion.client.Wrapper;
import net.badlion.clientcommon.mods.misc.skyblockaddons.mods.P;
import org.apache.commons.lang3.StringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.lwjgl.input.Keyboard;
import org.lwjgl.input.Mouse;
import tv.twitch.chat.ChatUserInfo;

public abstract class axu
extends avp
implements awx {
    private static final Logger a = LogManager.getLogger();
    private static final Set<String> f = Sets.newHashSet((Object[])new String[]{"http", "https"});
    private static final Splitter g = Splitter.on((char)'\n');
    protected ave j;
    protected bjh k;
    public int l;
    public int m;
    protected List<avs> n = Lists.newArrayList();
    protected List<avy> o = Lists.newArrayList();
    public boolean p;
    public avn q;
    private avs h;
    private int i;
    private long r;
    private int s;
    public URI t;
    private avw textField;

    public void a(int n2, int n3, float f2) {
        int n4;
        for (n4 = 0; n4 < this.n.size(); ++n4) {
            this.n.get(n4).a(this.j, n2, n3);
        }
        for (n4 = 0; n4 < this.o.size(); ++n4) {
            this.o.get(n4).a(this.j, n2, n3);
        }
    }

    protected void a(char c2, int n2) {
        if (!(this instanceof ayo) && !(this instanceof aze)) {
            fc fc2 = new fc(c2, n2);
            Wrapper.getInstance().getActiveModProfile().passEvent(fc2);
        }
        if (n2 == 1) {
            this.j.a((axu)null);
            if (this.j.m == null) {
                this.j.n();
            }
        }
    }

    public static String o() {
        try {
            Transferable transferable = Toolkit.getDefaultToolkit().getSystemClipboard().getContents(null);
            if (transferable != null && transferable.isDataFlavorSupported(DataFlavor.stringFlavor)) {
                return (String)transferable.getTransferData(DataFlavor.stringFlavor);
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
        return "";
    }

    public static void e(String string) {
        if (!StringUtils.isEmpty((CharSequence)string)) {
            try {
                StringSelection stringSelection = new StringSelection(string);
                Toolkit.getDefaultToolkit().getSystemClipboard().setContents(stringSelection, null);
            }
            catch (Exception exception) {
                // empty catch block
            }
        }
    }

    protected void a(zx zx2, int n2, int n3) {
        if (ais.bhc.b(zx2.getBadlionItemStack(), n2, n3)) {
            return;
        }
        List<String> list = zx2.a((wn)this.j.h, this.j.t.y);
        ais.bhm.a(zx2.getBadlionItemStack(), list);
        for (int i2 = 0; i2 < list.size(); ++i2) {
            if (i2 == 0) {
                list.set(i2, zx2.u().e + list.get(i2));
                continue;
            }
            list.set(i2, a.h + list.get(i2));
        }
        this.a(list, n2, n3);
        ais.bhm.aHf();
    }

    protected void a(String string, int n2, int n3) {
        this.a(Arrays.asList(string), n2, n3);
    }

    public void a(List<String> list, int n2, int n3) {
        if (db.getInstance().getActiveModProfile().getChat().b(list, n2, n3)) {
            return;
        }
        if (!(list = db.jK.t(list)).isEmpty()) {
            int n4;
            boolean bl2;
            bfl.C();
            avc.a();
            bfl.f();
            boolean bl3 = bl2 = db.getInstance().fI().q(nW.class) || db.getInstance().fI().q(P.class);
            if (bl2) {
                bfl.j();
                bfl.E();
                bfl.b(0.0f, 0.0f, 420.0f);
            } else {
                bfl.i();
            }
            int n5 = 0;
            ais.bhm.Z(list);
            for (String string : list) {
                n4 = this.q.a(string);
                if (n4 <= n5) continue;
                n5 = n4;
            }
            int n6 = n2 + 12;
            int n7 = n3 - 12;
            n4 = 8;
            if (list.size() > 1) {
                n4 += 2 + (list.size() - 1) * 10;
            }
            if (n6 + n5 > this.l) {
                n6 -= 28 + n5;
            }
            if (n7 + n4 + 6 > this.m) {
                n7 = this.m - n4 - 6;
            }
            if (db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().getScrollableTooltip().isTrue()) {
                n7 = Math.max(n7, 4);
                if (db.jK.Mg() && list.size() != 1) {
                    n4 -= 2;
                }
                db.getInstance();
                n7 += db.jK.bB(list.size());
            }
            int n8 = -1;
            float f2 = -1.0f;
            if (this instanceof ayl && awy.bkJ().bkK()) {
                zw zw2;
                zx zx2;
                ayl ayl2 = (ayl)this;
                if (ayl2.u != null && ayl2.u.e() && (zx2 = ayl2.u.d()) != null && (zw2 = zx2.b()) instanceof zs) {
                    zs zs2 = (zs)zx2.b();
                    n8 = zs2.h(zx2);
                    f2 = zs2.i(zx2) * (float)n8 * 2.0f;
                    n4 += 11;
                    int n9 = awy.bkJ().dD(f2);
                    if (n9 > 0) {
                        n4 += 11;
                    }
                    int n10 = Math.max(n8, n9);
                    n5 = Math.max(n5, 1 + n10 * 8);
                }
            }
            this.e = 300.0f;
            this.k.a = 300.0f;
            int n11 = -267386864;
            this.a(n6 - 3, n7 - 4, n6 + n5 + 3, n7 - 3, n11, n11);
            this.a(n6 - 3, n7 + n4 + 3, n6 + n5 + 3, n7 + n4 + 4, n11, n11);
            this.a(n6 - 3, n7 - 3, n6 + n5 + 3, n7 + n4 + 3, n11, n11);
            this.a(n6 - 4, n7 - 3, n6 - 3, n7 + n4 + 3, n11, n11);
            this.a(n6 + n5 + 3, n7 - 3, n6 + n5 + 4, n7 + n4 + 3, n11, n11);
            int n12 = 0x505000FF;
            int n13 = (n12 & 0xFEFEFE) >> 1 | n12 & 0xFF000000;
            this.a(n6 - 3, n7 - 3 + 1, n6 - 3 + 1, n7 + n4 + 3 - 1, n12, n13);
            this.a(n6 + n5 + 2, n7 - 3 + 1, n6 + n5 + 3, n7 + n4 + 3 - 1, n12, n13);
            this.a(n6 - 3, n7 - 3, n6 + n5 + 3, n7 - 3 + 1, n12, n12);
            this.a(n6 - 3, n7 + n4 + 2, n6 + n5 + 3, n7 + n4 + 3, n13, n13);
            if (bl2) {
                bfl.b(0.0f, 0.0f, 421.0f);
            }
            for (int i2 = 0; i2 < list.size(); ++i2) {
                String string = list.get(i2);
                this.q.a(string, (float)n6, (float)n7, -1);
                if (i2 == 0 && db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().getScrollableTooltip().isTrue() && !db.jK.Mg()) {
                    n7 += 2;
                }
                n7 += 10;
            }
            if (n8 != -1) {
                awy.bkJ().a(n6, ++n7, n8, f2);
            }
            this.e = 0.0f;
            this.k.a = 0.0f;
            if (bl2) {
                bfl.F();
            }
            bfl.e();
            bfl.j();
            avc.b();
            bfl.B();
        }
    }

    protected void a(eu eu2, int n2, int n3) {
        if (eu2 != null && eu2.b().i() != null) {
            block21: {
                ew ew2 = eu2.b().i();
                if (ew2.a() == ew.a.c) {
                    zx zx2 = null;
                    try {
                        dn dn2 = ed.a((String)ew2.b().c());
                        if (dn2 instanceof dn) {
                            zx2 = zx.a(dn2);
                        }
                    }
                    catch (ec ec2) {
                        // empty catch block
                    }
                    if (zx2 != null) {
                        this.a(zx2, n2, n3);
                    } else {
                        this.a(a.m + "Invalid Item!", n2, n3);
                    }
                } else if (ew2.a() == ew.a.d) {
                    if (this.j.t.y) {
                        try {
                            dn dn3 = ed.a((String)ew2.b().c());
                            if (dn3 instanceof dn) {
                                ArrayList arrayList = Lists.newArrayList();
                                dn dn4 = dn3;
                                arrayList.add(dn4.j("name"));
                                if (dn4.b("type", 8)) {
                                    String string = dn4.j("type");
                                    arrayList.add("Type: " + string + " (" + pm.a((String)string) + ")");
                                }
                                arrayList.add(dn4.j("id"));
                                this.a(arrayList, n2, n3);
                                break block21;
                            }
                            this.a(a.m + "Invalid Entity!", n2, n3);
                        }
                        catch (ec ec3) {
                            this.a(a.m + "Invalid Entity!", n2, n3);
                        }
                    }
                } else if (ew2.a() == ew.a.a) {
                    ArrayList<String> arrayList = new ArrayList<String>(g.splitToList((CharSequence)ew2.b().d()));
                    this.a(arrayList, n2, n3);
                    ais.bhm.aHf();
                } else if (ew2.a() == ew.a.b) {
                    mw mw2 = na.a((String)ew2.b().c());
                    if (mw2 != null) {
                        eu eu3 = mw2.e();
                        fb fb2 = new fb("stats.tooltip.type." + (mw2.d() ? "achievement" : "statistic"), new Object[0]);
                        fb2.b().b(Boolean.valueOf(true));
                        String string = mw2 instanceof mq ? ((mq)mw2).f() : null;
                        ArrayList arrayList = Lists.newArrayList((Object[])new String[]{eu3.d(), fb2.d()});
                        if (string != null) {
                            arrayList.addAll(this.q.c(string, 150));
                        }
                        this.a(arrayList, n2, n3);
                    } else {
                        this.a(a.m + "Invalid statistic/achievement!", n2, n3);
                    }
                }
            }
            bfl.f();
        }
    }

    protected void a(String string, boolean bl2) {
    }

    protected boolean a(eu eu2) {
        if (eu2 == null) {
            return false;
        }
        et et2 = eu2.b().h();
        if (axu.r()) {
            if (eu2.b().j() != null) {
                this.a(eu2.b().j(), false);
            }
        } else if (et2 != null) {
            block23: {
                if (et2.a() == et.a.a) {
                    if (!this.j.t.o) {
                        return false;
                    }
                    try {
                        URI uRI = new URI(et2.b());
                        String string = uRI.getScheme();
                        if (string == null) {
                            throw new URISyntaxException(et2.b(), "Missing protocol");
                        }
                        if (!f.contains(string.toLowerCase())) {
                            throw new URISyntaxException(et2.b(), "Unsupported protocol: " + string.toLowerCase());
                        }
                        if (this.j.t.p) {
                            this.t = uRI;
                            this.j.a((axu)new aww((awx)this, et2.b(), 31102009, false));
                            break block23;
                        }
                        this.a(uRI);
                    }
                    catch (URISyntaxException uRISyntaxException) {
                        a.error("Can't open url for " + et2, (Throwable)uRISyntaxException);
                    }
                } else if (et2.a() == et.a.b) {
                    URI uRI = new File(et2.b()).toURI();
                    this.a(uRI);
                } else if (et2.a() == et.a.e) {
                    this.a(et2.b(), true);
                } else if (et2.a() == et.a.c) {
                    this.b(et2.b(), false);
                } else if (et2.a() == et.a.d) {
                    ChatUserInfo chatUserInfo = this.j.Y().e(et2.b());
                    if (chatUserInfo != null) {
                        this.j.a((axu)new bab(this.j.Y(), chatUserInfo));
                    } else {
                        a.error("Tried to handle twitch user but couldn't find them!");
                    }
                } else {
                    a.error("Don't know how to handle " + et2);
                }
            }
            return true;
        }
        return false;
    }

    public void f(String string) {
        this.b(string, true);
    }

    public void b(String string, boolean bl2) {
        eP eP2 = new eP(string);
        Wrapper.getInstance().getActiveModProfile().passEvent(eP2);
        if (eP2.ku()) {
            return;
        }
        string = eP2.kH();
        if (bl2) {
            this.j.q.d().a(string);
        }
        this.j.h.e(string);
    }

    protected void a(int n2, int n3, int n4) {
        fa fa2 = new fa(n4);
        Wrapper.getInstance().getActiveModProfile().passEvent(fa2);
        if (n4 == 0) {
            for (int i2 = 0; i2 < this.n.size(); ++i2) {
                avs avs2 = this.n.get(i2);
                if (!avs2.c(this.j, n2, n3)) continue;
                this.h = avs2;
                this.a(avs2);
                avs2.a(this.j.W());
            }
        }
    }

    protected void b(int n2, int n3, int n4) {
        if (this.h != null && n4 == 0) {
            this.h.a(n2, n3);
            this.h = null;
        }
    }

    protected void a(int n2, int n3, int n4, long l2) {
    }

    protected void a(avs avs2) {
    }

    public void a(ave ave2, int n2, int n3) {
        this.j = ave2;
        this.k = ave2.ag();
        this.q = ave2.k;
        this.l = n2;
        this.m = n3;
        aaW aaW2 = db.getInstance().getWrapper().getActiveModProfile().getGuiMod();
        if (aaW2.isEnabled()) {
            aaW.c c2 = null;
            if (this instanceof azc || this instanceof ayu) {
                c2 = aaW.c.INVENTORY;
            } else if (this instanceof ayr) {
                c2 = aaW.c.CHEST;
            } else if (this instanceof ayl && !(this instanceof ays) || this instanceof aze || this instanceof ayo) {
                c2 = aaW.c.MISC_INVENTORY;
            } else if (this instanceof ays) {
                c2 = aaW.c.CRAFTING_TABLE;
            }
            if (c2 != null) {
                aaW.b b2 = aaW.d(c2);
                double d2 = b2.aUC;
                int n4 = b2.scale;
                A a2 = new A(d2, n4);
                this.m = a2.b();
                this.l = a2.a();
            }
        }
        this.n.clear();
        this.b();
    }

    public void a(int n2, int n3) {
        this.l = n2;
        this.m = n3;
    }

    public void b() {
    }

    public void p() {
        if (Mouse.isCreated()) {
            while (Mouse.next()) {
                this.k();
                if (Mouse.getEventButtonState() && this.h == null) {
                    db.getInstance().fI().p(Mouse.getX(), this.j.e - Mouse.getY(), Mouse.getEventButton());
                }
                db.getInstance().fI().G(Mouse.getX(), this.j.e - Mouse.getY());
                int n2 = db.minecraft.Vo();
                if (n2 == 0) continue;
                db.getInstance().fI().aC(n2);
                if (!ais.bia.aVU()) continue;
                ais.bia.aVV().a(new aPS(this.j.m), n2);
            }
        }
        if (Keyboard.isCreated()) {
            while (Keyboard.next()) {
                if (!(this instanceof ayo) && !(this instanceof aze)) {
                    if (db.jI.e(Keyboard.getEventKey(), Keyboard.getEventKeyState())) continue;
                    this.l();
                    continue;
                }
                this.l();
            }
        }
    }

    public void k() {
        int n2 = Mouse.getEventX() * this.l / this.j.d;
        int n3 = this.m - Mouse.getEventY() * this.m / this.j.e - 1;
        int n4 = Mouse.getEventButton();
        if (Mouse.getEventButtonState()) {
            if (this.j.t.A && this.s++ > 0) {
                return;
            }
            this.i = n4;
            this.r = ave.J();
            if (ais.bia.aVU()) {
                ais.bia.aVV().a((Wr)new aPS(this.j.m), n2, n3, n4);
            } else {
                this.a(n2, n3, this.i);
            }
        } else if (n4 != -1) {
            if (this.j.t.A && --this.s > 0) {
                return;
            }
            this.i = -1;
            if (ais.bia.aVU()) {
                ais.bia.aVV().b(new aPS(this.j.m), n2, n3, n4);
            } else {
                this.b(n2, n3, n4);
            }
        } else if (this.i != -1 && this.r > 0L) {
            long l2 = ave.J() - this.r;
            if (ais.bia.aVU()) {
                ais.bia.aVV().a(new aPS(this.j.m), n2, n3, this.i, l2);
            } else {
                this.a(n2, n3, this.i, l2);
            }
        }
        db.getInstance().getWrapper().getActiveModProfile().passEvent(new fr());
    }

    public void l() {
        boolean bl2 = false;
        if (!db.getInstance().fC().ayv()) {
            for (yM yM2 : db.getInstance().fI().zZ()) {
                if (!yM2.zu() && !(yM2 instanceof im)) continue;
                bl2 = true;
                break;
            }
        }
        char c2 = Keyboard.getEventCharacter();
        if (ais.bia.aVU() && ais.bia.aVV().a((Wr)new aPS(this.j.m), Keyboard.getEventKey(), Keyboard.getEventCharacter(), Keyboard.getEventKeyState())) {
            return;
        }
        if (Keyboard.getEventKey() == 0 && c2 >= ' ' || Keyboard.getEventKeyState()) {
            if (!(this instanceof ayo) && !(this instanceof aze)) {
                boolean bl3 = db.getInstance().fI().a(Keyboard.getEventKey(), Keyboard.getEventCharacter(), true);
                if (bl3 && bl2) {
                    return;
                }
                this.a(Keyboard.getEventCharacter(), Keyboard.getEventKey());
            } else {
                this.a(Keyboard.getEventCharacter(), Keyboard.getEventKey());
            }
        } else {
            boolean bl4 = db.getInstance().fI().a(Keyboard.getEventKey(), Keyboard.getEventCharacter(), false);
            if (bl4 && bl2) {
                return;
            }
        }
        this.j.Z();
    }

    public void e() {
    }

    public void m() {
        db.getInstance().fI().zV();
    }

    public void c() {
        this.b_(0);
    }

    public void handleKeyPressOnState(aqk aqk2, char c2, int n2) {
        if (this.textField == null) {
            this.textField = new avw(0, this.q, 0, 0, 0, 0);
        }
        this.textField.j = 10;
        this.textField.i = aqk2.width * 10 / aqk2.height;
        this.textField.k = aqk2.text;
        this.textField.l = aqk2.bOe;
        this.textField.r = aqk2.bOf;
        this.textField.s = aqk2.bOg;
        this.textField.t = aqk2.bOh;
        this.textField.b(true);
        this.textField.a(c2, n2);
        aqk2.text = this.textField.k;
        aqk2.bOf = this.textField.r;
        aqk2.bOg = this.textField.s;
        aqk2.bOh = this.textField.t;
    }

    public void handleMousePressOnState(aqk aqk2, int n2, int n3, int n4) {
        if (this.textField == null) {
            this.textField = new avw(0, this.q, 0, 0, 0, 0);
        }
        this.textField.j = 10;
        this.textField.i = aqk2.width * 10 / aqk2.height;
        this.textField.k = aqk2.text;
        this.textField.l = aqk2.bOe;
        this.textField.r = aqk2.bOf;
        this.textField.s = aqk2.bOg;
        this.textField.t = aqk2.bOh;
        this.textField.b(true);
        this.textField.a(n3 * 10 / aqk2.height, n4, n2);
        aqk2.text = this.textField.k;
        aqk2.bOf = this.textField.r;
        aqk2.bOg = this.textField.s;
        aqk2.bOh = this.textField.t;
    }

    public void setHoveredSlot(int n2) {
    }

    public void b_(int n2) {
        if (this.j.f != null) {
            if (!db.getInstance().getWrapper().getActiveModProfile().getInventoryBlur().isEnabled() || db.getInstance().getWrapper().getActiveModProfile().getInventoryBlur().beW()) {
                this.a(0, 0, this.l, this.m, -1072689136, -804253680);
            }
        } else {
            this.c(n2);
        }
    }

    public void c(int n2) {
        bfl.f();
        bfl.n();
        bfx bfx2 = bfx.a();
        bfd bfd2 = bfx2.c();
        this.j.P().a(b);
        bfl.c(1.0f, 1.0f, 1.0f, 1.0f);
        float f2 = 32.0f;
        bfd2.a(7, bms.i);
        bfd2.b(0.0, (double)this.m, 0.0).a(0.0, (float)this.m / 32.0f + (float)n2).b(64, 64, 64, 255).d();
        bfd2.b((double)this.l, (double)this.m, 0.0).a((float)this.l / 32.0f, (float)this.m / 32.0f + (float)n2).b(64, 64, 64, 255).d();
        bfd2.b((double)this.l, 0.0, 0.0).a((float)this.l / 32.0f, (double)n2).b(64, 64, 64, 255).d();
        bfd2.b(0.0, 0.0, 0.0).a(0.0, (double)n2).b(64, 64, 64, 255).d();
        bfx2.b();
    }

    public boolean d() {
        return true;
    }

    public void a(boolean bl2, int n2) {
        if (n2 == 31102009) {
            if (bl2) {
                this.a(this.t);
            }
            this.t = null;
            this.j.a(this);
        }
    }

    public void a(URI uRI) {
        try {
            Class<?> clazz = Class.forName("java.awt.Desktop");
            Object object = clazz.getMethod("getDesktop", new Class[0]).invoke(null, new Object[0]);
            clazz.getMethod("browse", URI.class).invoke(object, uRI);
        }
        catch (Throwable throwable) {
            a.error("Couldn't open link", throwable);
        }
    }

    public static boolean q() {
        return ave.a && (Keyboard.isKeyDown((int)219) || Keyboard.isKeyDown((int)220)) || Keyboard.isKeyDown((int)29) || Keyboard.isKeyDown((int)157);
    }

    public static boolean r() {
        return Keyboard.isKeyDown((int)42) || Keyboard.isKeyDown((int)54);
    }

    public static boolean s() {
        return Keyboard.isKeyDown((int)56) || Keyboard.isKeyDown((int)184);
    }

    public static boolean d(int n2) {
        return n2 == 45 && axu.q() && !axu.r() && !axu.s();
    }

    public static boolean e(int n2) {
        return n2 == 47 && axu.q() && !axu.r() && !axu.s();
    }

    public static boolean f(int n2) {
        return n2 == 46 && axu.q() && !axu.r() && !axu.s();
    }

    public static boolean g(int n2) {
        return n2 == 30 && axu.q() && !axu.r() && !axu.s();
    }

    public void b(ave ave2, int n2, int n3) {
        this.a(ave2, n2, n3);
    }
}

