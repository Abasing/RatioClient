/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  a
 *  adp$a
 *  auk
 *  auu$a
 *  com.google.common.collect.ComparisonChain
 *  com.google.common.collect.Ordering
 *  com.mojang.authlib.GameProfile
 *  ns
 *  wo
 */
import com.google.common.collect.ComparisonChain;
import com.google.common.collect.Ordering;
import com.mojang.authlib.GameProfile;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import java.util.regex.Matcher;
import net.badlion.a.KN;
import net.badlion.a.MT;
import net.badlion.a.WY;
import net.badlion.a.aCN;
import net.badlion.a.aPp;
import net.badlion.a.abF;
import net.badlion.a.ais;
import net.badlion.a.db;
import net.badlion.a.dt;
import net.badlion.a.gI;
import net.badlion.client.Wrapper;
import net.badlion.clientcommon.mods.render.cJ;
import net.badlion.clientcommon.util.W;
import net.badlion.clientcommon.util.aF;
import net.badlion.clientcommon.util.bk;
import net.badlion.clientcommon.util.h;

public class awh
extends avp {
    public static final Ordering<bdc> a = Ordering.from((Comparator)new a());
    private final ave f;
    private final avo g;
    public eu h;
    public eu i;
    private HashMap<UUID, aPp> playerInfoCache = new HashMap();
    private List<bdc> previousEntries;
    private long j;
    private boolean k;

    public awh(ave ave2, avo avo2) {
        this.f = ave2;
        this.g = avo2;
    }

    public String a(bdc bdc2) {
        return bdc2.getPlayerName();
    }

    public void a(boolean bl2) {
        if (bl2 && !this.k) {
            this.j = ave.J();
        }
        if (!this.k) {
            db.getInstance().eY().bsf();
            if (bl2) {
                this.playerInfoCache.clear();
            }
        }
        this.k = bl2;
    }

    /*
     * WARNING - void declaration
     */
    public void a(int n2, auo auo2, auk auk2) {
        void var27_40;
        int n3;
        boolean bl2;
        int n4;
        int n42;
        int n5;
        if (ais.bhB.apN()) {
            return;
        }
        bcy bcy2 = this.f.h.a;
        List<Object> list = a.sortedCopy(bcy2.d());
        int n6 = 0;
        int n7 = 0;
        abF abF2 = Wrapper.getInstance().getActiveModProfile().getPlayerList();
        KN kN2 = db.customFontManager;
        abF.b b2 = abF2.arS();
        boolean bl3 = abF2.arR();
        boolean bl4 = db.getInstance().eY().bse();
        Iterator iterator = list.iterator();
        bdc bdc2 = null;
        while (iterator.hasNext()) {
            bdc bdc3 = (bdc)iterator.next();
            if (abF2.arX() && !abF2.g(bdc3.a().getId(), this.a(bdc3))) {
                iterator.remove();
                continue;
            }
            if (!abF2.arH() || !ave.A().h.aK().equals(bdc3.a().getId())) continue;
            bdc2 = bdc3;
        }
        if (bdc2 != null) {
            list.remove(bdc2);
            list.add(0, bdc2);
        }
        for (bdc bdc4 : list) {
            n5 = abF2.arJ() ? (int)((float)((int)kN2.a(MT.OPEN_SANS_SEMIBOLD, 32.0f, this.a(bdc4))) * 0.25f) : this.f.k.a(this.a(bdc4));
            n6 = Math.max(n6, n5);
            if (auk2 == null || auk2.e() == auu.a.b) continue;
            String bl22 = " " + auo2.c(bdc4.a().getName(), auk2).c();
            n5 = abF2.arJ() ? (int)((float)((int)kN2.a(MT.OPEN_SANS_SEMIBOLD, 32.0f, bl22)) * 0.25f) : this.f.k.a(bl22);
            n7 = Math.max(n7, n5);
        }
        if (!list.equals(this.previousEntries)) {
            this.playerInfoCache.clear();
        }
        if (this.previousEntries != null) {
            this.previousEntries.clear();
        }
        this.previousEntries = list;
        list = list.subList(0, Math.min(list.size(), 80));
        int n8 = n42 = list.size();
        n5 = 1;
        while (n4 > 20) {
            n4 = (n42 + ++n5 - 1) / n5;
        }
        boolean bl5 = bl2 = this.f.E() || this.f.u().a().f();
        int n9 = auk2 != null ? (auk2.e() == auu.a.b ? 90 : n7) : 0;
        if (abF2.arI() != abF.a.AUTO) {
            n2 = ave.A().d / abF2.arI().getScaleFactor();
            float n10 = 1.0f / (float)new avr(ave.A()).e() * (float)abF2.arI().getScaleFactor();
            aF.glPushMatrix();
            aF.glScalef(n10, n10, 1.0f);
        }
        int n10 = Math.min(n5 * ((bl2 ? 9 : 0) + n6 + n9 + 13), n2 - 50) / n5 + (bl4 ? (b2 == abF.b.BEFORE_PING ? 9 : 12) : 0);
        int n11 = n2 / 2 - (n10 * n5 + (n5 - 1) * 5) / 2;
        int n12 = 10;
        int n13 = n10 * n5 + (n5 - 1) * 5;
        List<String> list2 = null;
        List<String> list3 = null;
        if (this.i != null) {
            list2 = this.f.k.c(this.i.d(), n2 - 50);
            for (String n15 : list2) {
                n13 = (int)Math.max((float)n13, abF2.arJ() ? kN2.a(MT.OPEN_SANS_SEMIBOLD, 32.0f, n15) * 0.25f : (float)this.f.k.a(n15));
            }
        }
        if (this.h != null) {
            list3 = this.f.k.c(this.h.d(), n2 - 50);
            for (String string : list3) {
                n13 = (int)Math.max((float)n13, abF2.arJ() ? kN2.a(MT.OPEN_SANS_SEMIBOLD, 32.0f, string) * 0.25f : (float)this.f.k.a(string));
            }
        }
        int n14 = n12;
        if (list2 != null && !abF2.arL()) {
            if (abF2.asa()) {
                gI.b(n2 / 2 - n13 / 2 - 1, n12 - 1, n2 / 2 + n13 / 2 + 1, n12 + list2.size() * (abF2.arJ() ? 8 : this.f.k.a), 4.0f, 0.0f, 4.0f, 0.0f, abF2.arC());
                db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
            } else {
                awh.a(n2 / 2 - n13 / 2 - 1, n12 - 1, n2 / 2 + n13 / 2 + 1, n12 + list2.size() * (abF2.arJ() ? 8 : this.f.k.a), abF2.arB());
            }
            for (String string : list2) {
                if (abF2.arJ()) {
                    n3 = (int)((float)((int)db.customFontManager.a(MT.OPEN_SANS_SEMIBOLD, 32.0f, string)) * 0.25f);
                    aF.glPushMatrix();
                    aF.glTranslated(n2 / 2 - n3 / 2, (float)n12 - 2.0f, 0.0);
                    aF.glScalef(0.25f, 0.25f, 1.0f);
                    db.customFontManager.a(MT.OPEN_SANS_SEMIBOLD, 0.0f, 0.0f, 32.0f, string, aCN.afV, abF2.arV());
                    aF.glPopMatrix();
                } else {
                    n3 = this.f.k.a(string);
                    this.f.k.a(string, (float)(n2 / 2 - n3 / 2), (float)n12, -1, abF2.arV());
                }
                n12 += abF2.arJ() ? 8 : this.f.k.a;
            }
            ++n12;
        }
        if (abF2.isEnabled() && abF2.arD().isEnabled()) {
            int n15 = abF2.arE().intValue();
            int n16 = list3 != null && !abF2.arM() ? list3.size() * this.f.k.a : 0;
            db.iY.e((float)(n2 / 2 - n13 / 2) - 2.0f, (float)n14 - 2.0f, (float)(n2 / 2 + n13 / 2) + 2.0f, (float)(n12 + n4 * 9) + 2.0f + (float)n16, (float)n15 / 10.0f, abF2.arD());
        }
        if (abF2.r(n2 / 2 - n13 / 2 - 1, n12 - 1, n2 / 2 + n13 / 2 + 1, n12 + n4 * 9)) {
            awh.a(n2 / 2 - n13 / 2 - 1, n12 - 1, n2 / 2 + n13 / 2 + 1, n12 + n4 * 9, abF2.arB());
        }
        boolean bl6 = false;
        while (var27_40 < n42) {
            boolean bl7;
            void var28_44 = var27_40 / n4;
            n3 = var27_40 % n4;
            int n17 = n11 + var28_44 * n10 + var28_44 * 5;
            int n18 = n12 + n3 * 9;
            UUID uUID = var27_40 < list.size() ? ((bdc)list.get((int)var27_40)).a().getId() : null;
            boolean bl8 = bl7 = abF2.arY() && ave.A().h.aK().equals(uUID);
            if (!abF2.arG() || bl7) {
                awh.a(n17, n18, n17 + n10, n18 + 8, bl7 ? abF2.arZ() : abF2.arF());
            }
            bfl.c(1.0f, 1.0f, 1.0f, 1.0f);
            bfl.d();
            bfl.l();
            bfl.a(770, 771, 1, 0);
            if (var27_40 < list.size()) {
                int n19;
                int n20;
                bdc bdc3 = (bdc)list.get((int)var27_40);
                boolean bl9 = false;
                if (bl3 && b2 != abF.b.BEFORE_PING) {
                    bl9 = this.renderBadlionIcon(bdc3, n17, n18);
                    if (b2 == abF.b.BEFORE_HEAD || b2 == abF.b.BEFORE_HEAD_COMPACT && bl9) {
                        n17 += 9;
                    }
                }
                String string = this.a(bdc3);
                GameProfile gameProfile = bdc3.a();
                if (bl2 && !abF2.arN()) {
                    wn wn2 = this.f.f.b(gameProfile.getId());
                    n20 = wn2 != null && wn2.a(wo.a) && (gameProfile.getName().equals("Dinnerbone") || gameProfile.getName().equals("Grumm")) ? 1 : 0;
                    this.f.P().a(bdc3.g());
                    int n21 = 8 + (n20 != 0 ? 8 : 0);
                    int n22 = 8 * (n20 != 0 ? -1 : 1);
                    avp.a(n17, n18, 8.0f, n21, 8, n22, 8, 8, 64.0f, 64.0f);
                    if (wn2 != null && wn2.a(wo.g)) {
                        int n23 = 8 + (n20 != 0 ? 8 : 0);
                        int n24 = 8 * (n20 != 0 ? -1 : 1);
                        avp.a(n17, n18, 40.0f, n23, 8, n24, 8, 8, 64.0f, 64.0f);
                    }
                    n17 += 9;
                }
                string = abF2.fr(string);
                if (bdc3.b() == adp.a.e) {
                    string = a.u + string;
                    if (abF2.arJ()) {
                        aF.glPushMatrix();
                        aF.glTranslated(n17, (float)n18 - 1.0f, 0.0);
                        aF.glScalef(0.25f, 0.25f, 1.0f);
                        db.customFontManager.a(MT.OPEN_SANS_SEMIBOLD, 0.0f, 0.0f, 32.0f, string, aCN.afV, abF2.arT());
                        aF.glPopMatrix();
                    } else if (db.jn.Mm()) {
                        db.jn.a(bk.b.POST_HUD, bdc3.renderStringId, string, n17, n18, -1862270977, abF2.arT());
                    } else {
                        this.f.k.a(string, (float)n17, (float)n18, -1862270977, abF2.arT());
                    }
                } else if (abF2.arJ()) {
                    aF.glPushMatrix();
                    aF.glTranslated(n17, (float)n18 - 1.0f, 0.0);
                    aF.glScalef(0.25f, 0.25f, 1.0f);
                    db.customFontManager.a(MT.OPEN_SANS_SEMIBOLD, 0.0f, 0.0f, 32.0f, string, aCN.afV, abF2.arT());
                    aF.glPopMatrix();
                } else if (db.jn.Mm()) {
                    db.jn.a(bk.b.POST_HUD, bdc3.renderStringId, string, n17, n18, -1, abF2.arT());
                } else {
                    this.f.k.a(string, (float)n17, (float)n18, -1, abF2.arT());
                }
                if (bl3 && !bl9 && b2 == abF.b.BEFORE_HEAD_COMPACT || abF2.arN()) {
                    n17 += 9;
                }
                if (auk2 != null && bdc3.b() != adp.a.e && (n20 = (n19 = n17 + n6 + 1) + n9) - n19 > 5) {
                    this.a(auk2, n18, gameProfile.getName(), n19, n20, bdc3);
                }
                int n25 = 0;
                if (bl2) {
                    n25 += 9;
                }
                if (b2 == abF.b.BEFORE_HEAD || b2 == abF.b.BEFORE_HEAD_COMPACT) {
                    n25 += 9;
                }
                this.a(n10, n17 - n25, n18, bdc3);
            }
            ++var27_40;
        }
        if (list3 != null && !abF2.arM()) {
            n12 = n12 + n4 * 9 + 1;
            if (abF2.asa()) {
                gI.b(n2 / 2 - n13 / 2 - 1, n12 - 1, n2 / 2 + n13 / 2 + 1, n12 + list3.size() * this.f.k.a, 0.0f, 4.0f, 0.0f, 4.0f, new aCN(abF2.arB()));
                db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
            } else {
                awh.a(n2 / 2 - n13 / 2 - 1, n12 - 1, n2 / 2 + n13 / 2 + 1, n12 + list3.size() * this.f.k.a, abF2.arB());
            }
            for (String string : list3) {
                if (abF2.arJ()) {
                    n3 = (int)((float)((int)db.customFontManager.a(MT.OPEN_SANS_SEMIBOLD, 32.0f, string)) * 0.25f);
                    aF.glPushMatrix();
                    aF.glTranslated(n2 / 2 - n3 / 2, (float)n12 - 2.0f, 0.0);
                    aF.glScalef(0.25f, 0.25f, 1.0f);
                    db.customFontManager.a(MT.OPEN_SANS_SEMIBOLD, 0.0f, 0.0f, 32.0f, string, aCN.afV, abF2.arV());
                    aF.glPopMatrix();
                } else {
                    n3 = this.f.k.a(string);
                    this.f.k.a(string, (float)(n2 / 2 - n3 / 2), (float)n12, -1, abF2.arV());
                }
                n12 += abF2.arJ() ? 8 : this.f.k.a;
            }
        }
        if (abF2.arI() != abF.a.AUTO) {
            aF.glPopMatrix();
        }
    }

    protected void a(int n2, int n3, int n4, bdc bdc2) {
        abF abF2 = Wrapper.getInstance().getActiveModProfile().getPlayerList();
        abF.b b2 = abF2.arS();
        avn avn2 = ave.A().k;
        boolean bl2 = db.jn.Mm();
        if (abF2.arO()) {
            dt.w("tab-draw-ping-string");
            int n5 = bdc2.c();
            String string = abF2.arQ() ? (n5 < 0 ? "\u00a7cN/A" : (n5 < 150 ? "\u00a7a" + n5 : (n5 < 300 ? "\u00a72" + n5 : "\u00a7c" + n5))) : (n5 < 0 ? "\u00a7cN/A" : "\u00a7f" + n5);
            int n6 = (int)(11.0f - (abF2.arJ() ? db.customFontManager.a(MT.OPEN_SANS_SEMIBOLD, 24.0f, string) * 0.25f : (float)avn2.a(string)));
            n6 /= 2;
            if (!abF2.arP()) {
                if (abF2.arJ()) {
                    aF.glPushMatrix();
                    aF.glTranslated(n3 + n2 - 11 + n6, n4, 0.0);
                    aF.glScalef(0.25f, 0.25f, 1.0f);
                    db.customFontManager.a(MT.OPEN_SANS_SEMIBOLD, 0.0f, 0.0f, 24.0f, string, aCN.afV, abF2.arU());
                    aF.glPopMatrix();
                } else {
                    aF.glPushMatrix();
                    aF.glScalef(0.7f, 0.7f, 1.0f);
                    if (bl2) {
                        db.jn.a(bk.b.POST_HUD, bdc2.renderStringIdPing, string, (int)((float)(n3 + n2 - 11 + n6 + 1) * 1.4285715f), (int)((float)n4 * 1.0f / 0.7f + 2.0f), aCN.afV, abF2.arU());
                    } else {
                        avn2.a(string, (float)(n3 + n2 - 11 + n6 + 1) * 1.4285715f, (float)n4 * 1.0f / 0.7f + 2.0f, -1, abF2.arU());
                    }
                    aF.glPopMatrix();
                }
            }
            dt.x("tab-draw-ping-string");
            bfl.c(1.0f, 1.0f, 1.0f, 1.0f);
            bfl.l();
            if (b2 == abF.b.BEFORE_PING && abF2.arR()) {
                if (!abF2.arP()) {
                    if (n5 < 100) {
                        n6 = 11 - db.badlionFontRenderer.a("999", 8.0f, h.a.TITLE);
                        n6 /= 2;
                    }
                } else {
                    n6 = 11;
                }
                this.renderBadlionIcon(bdc2, n3 + n2 - 19 + n6, n4);
            }
            return;
        }
        bfl.c(1.0f, 1.0f, 1.0f, 1.0f);
        this.e += 100.0f;
        if (!abF2.arP()) {
            int n7;
            if (abF2.arQ()) {
                n7 = bdc2.c();
                if (n7 < 0) {
                    W.bindHexColorRGBA(-65536);
                } else if (n7 < 150) {
                    W.bindHexColorRGBA(-16711936);
                } else if (n7 < 300) {
                    W.bindHexColorRGBA(-256);
                } else {
                    W.bindHexColorRGBA(-65536);
                }
                db.minecraft.UM().q(cJ.cep);
            } else {
                this.f.P().a(d);
            }
            n7 = 0;
            int n8 = 0;
            n8 = bdc2.c() < 0 ? 5 : (bdc2.c() < 150 ? 0 : (bdc2.c() < 300 ? 1 : (bdc2.c() < 600 ? 2 : (bdc2.c() < 1000 ? 3 : 4))));
            if (abF2.arQ()) {
                db.iY.b(n3 + n2 - 11, n4, n7 * 10, n8 * 8, 10, 8, 10.0f, 40.0f);
            } else {
                this.b(n3 + n2 - 11, n4, 0 + n7 * 10, 176 + n8 * 8, 10, 8);
            }
        }
        if (b2 == abF.b.BEFORE_PING && Wrapper.getInstance().getActiveModProfile().getPlayerList().arR()) {
            this.renderBadlionIcon(bdc2, n3 + n2 - (abF2.arP() ? 8 : 19), n4);
        }
        this.e -= 100.0f;
    }

    private boolean renderBadlionIcon(bdc bdc2, int n2, int n3) {
        return db.getInstance().eY().a(this.getBlcPlayerInfo(bdc2), n2, n3);
    }

    private aPp getBlcPlayerInfo(bdc bdc2) {
        aPp aPp2 = this.playerInfoCache.get(bdc2.a().getId());
        if (aPp2 != null) {
            return aPp2;
        }
        if (bdc2.a().getId().version() != 4) {
            String[] stringArray;
            String string = WY.stripColorCodesIncludingInvalid(this.a(bdc2));
            for (String string2 : stringArray = string.split(" ")) {
                Matcher matcher = ais.TD.matcher(string2);
                if (!matcher.matches()) continue;
                UUID uUID = ave.A().f.getPlayerUUIDByName(string2);
                if (uUID != null) {
                    aPp2 = new aPp(new bdc(new GameProfile(uUID, string2)));
                }
                break;
            }
        } else {
            aPp2 = new aPp(bdc2);
        }
        this.playerInfoCache.put(bdc2.a().getId(), aPp2);
        return aPp2;
    }

    private void a(auk auk2, int n2, String string, int n3, int n4, bdc bdc2) {
        int n5 = auk2.a().c(string, auk2).c();
        if (auk2.e() == auu.a.b) {
            boolean bl2;
            this.f.P().a(d);
            if (this.j == bdc2.p()) {
                if (n5 < bdc2.l()) {
                    bdc2.a(ave.J());
                    bdc2.b((long)(this.g.e() + 20));
                } else if (n5 > bdc2.l()) {
                    bdc2.a(ave.J());
                    bdc2.b((long)(this.g.e() + 10));
                }
            }
            if (ave.J() - bdc2.n() > 1000L || this.j != bdc2.p()) {
                bdc2.b(n5);
                bdc2.c(n5);
                bdc2.a(ave.J());
            }
            bdc2.c(this.j);
            bdc2.b(n5);
            int n6 = ns.f((float)((float)Math.max(n5, bdc2.m()) / 2.0f));
            int n7 = Math.max(ns.f((float)(n5 / 2)), Math.max(ns.f((float)(bdc2.m() / 2)), 10));
            boolean bl3 = bl2 = bdc2.o() > (long)this.g.e() && (bdc2.o() - (long)this.g.e()) / 3L % 2L == 1L;
            if (n6 > 0) {
                float f2 = Math.min((float)(n4 - n3 - 4) / (float)n7, 9.0f);
                if (f2 > 3.0f) {
                    int n8;
                    for (n8 = n6; n8 < n7; ++n8) {
                        this.a((float)n3 + (float)n8 * f2, (float)n2, bl2 ? 25 : 16, 0, 9, 9);
                    }
                    for (n8 = 0; n8 < n6; ++n8) {
                        this.a((float)n3 + (float)n8 * f2, (float)n2, bl2 ? 25 : 16, 0, 9, 9);
                        if (bl2) {
                            if (n8 * 2 + 1 < bdc2.m()) {
                                this.a((float)n3 + (float)n8 * f2, (float)n2, 70, 0, 9, 9);
                            }
                            if (n8 * 2 + 1 == bdc2.m()) {
                                this.a((float)n3 + (float)n8 * f2, (float)n2, 79, 0, 9, 9);
                            }
                        }
                        if (n8 * 2 + 1 < n5) {
                            this.a((float)n3 + (float)n8 * f2, (float)n2, n8 >= 10 ? 160 : 52, 0, 9, 9);
                        }
                        if (n8 * 2 + 1 != n5) continue;
                        this.a((float)n3 + (float)n8 * f2, (float)n2, n8 >= 10 ? 169 : 61, 0, 9, 9);
                    }
                } else {
                    float f3 = ns.a((float)((float)n5 / 20.0f), (float)0.0f, (float)1.0f);
                    int n9 = (int)((1.0f - f3) * 255.0f) << 16 | (int)(f3 * 255.0f) << 8;
                    String string2 = "" + (float)n5 / 2.0f;
                    boolean bl4 = Wrapper.getInstance().getActiveModProfile().getPlayerList().arJ();
                    KN kN2 = db.customFontManager;
                    float f4 = n4;
                    float f5 = bl4 ? kN2.a(MT.OPEN_SANS_SEMIBOLD, 32.0f, string2 + "hp") * 0.25f : (float)this.f.k.a(string2 + "hp");
                    if (f4 - f5 >= (float)n3) {
                        string2 = string2 + "hp";
                    }
                    if (bl4) {
                        aF.glPushMatrix();
                        aF.glTranslatef((float)((n4 + n3) / 2) - kN2.a(MT.OPEN_SANS_SEMIBOLD, 32.0f, string2 + "hp") * 0.25f / 2.0f, n2, 0.0f);
                        aF.glScalef(0.25f, 0.25f, 1.0f);
                        kN2.a(MT.OPEN_SANS_SEMIBOLD, 0.0f, 0.0f, 32.0f, string2, new aCN(n9), Wrapper.getInstance().getActiveModProfile().getPlayerList().arT());
                        aF.glPopMatrix();
                    } else {
                        this.f.k.a(string2, (float)((n4 + n3) / 2 - this.f.k.a(string2) / 2), (float)n2, n9, Wrapper.getInstance().getActiveModProfile().getPlayerList().arT());
                    }
                }
            }
        } else {
            String string3 = a.o + "" + n5;
            if (Wrapper.getInstance().getActiveModProfile().getPlayerList().arJ()) {
                aF.glPushMatrix();
                aF.glTranslatef((float)n4 - db.customFontManager.a(MT.OPEN_SANS_SEMIBOLD, 32.0f, string3) * 0.25f, (float)n2 - 0.5f, 0.0f);
                aF.glScalef(0.25f, 0.25f, 1.0f);
                db.customFontManager.a(MT.OPEN_SANS_SEMIBOLD, 0.0f, 0.0f, 32.0f, string3, aCN.afV, Wrapper.getInstance().getActiveModProfile().getPlayerList().arT());
                aF.glPopMatrix();
            } else {
                this.f.k.a(string3, (float)(n4 - this.f.k.a(string3)), (float)n2, 0xFFFFFF, Wrapper.getInstance().getActiveModProfile().getPlayerList().arT());
            }
        }
    }

    public void a(eu eu2) {
        this.h = eu2;
    }

    public void b(eu eu2) {
        this.i = eu2;
    }

    public void a() {
        this.i = null;
        this.h = null;
    }

    static class a
    implements Comparator<bdc> {
        private a() {
        }

        public int a(bdc bdc2, bdc bdc3) {
            aul aul2 = bdc2.i();
            aul aul3 = bdc3.i();
            return ComparisonChain.start().compareTrueFirst(bdc2.b() != adp.a.e, bdc3.b() != adp.a.e).compare((Comparable)((Object)(aul2 != null ? aul2.b() : "")), (Comparable)((Object)(aul3 != null ? aul3.b() : ""))).compare((Comparable)((Object)bdc2.a().getName()), (Comparable)((Object)bdc3.a().getName())).result();
        }

        @Override
        public /* synthetic */ int compare(Object object, Object object2) {
            return this.a((bdc)object, (bdc)object2);
        }
    }
}

