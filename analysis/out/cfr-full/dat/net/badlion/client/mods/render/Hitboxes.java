/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  bms
 *  org.apache.commons.lang3.mutable.MutableFloat
 *  org.lwjgl.opengl.GL11
 *  pp
 *  ps
 *  tp
 *  ug
 *  uo
 *  vr
 *  vv
 *  wb
 *  wr
 *  ws
 *  wt
 *  wv
 *  wx
 *  xd
 */
package net.badlion.client.mods.render;

import net.badlion.a.aBP;
import net.badlion.a.aCN;
import net.badlion.a.db;
import net.badlion.client.Wrapper;
import net.badlion.clientcommon.mods.render.b;
import net.badlion.clientcommon.mods.render.f;
import net.badlion.clientcommon.util.U;
import org.apache.commons.lang3.mutable.MutableFloat;
import org.lwjgl.opengl.GL11;

@aBP
public class Hitboxes
extends b {
    public static boolean isHitBoxesEnabledForEntity(pk pk2) {
        b b2 = Wrapper.getInstance().getActiveModProfile().getHitboxes();
        if (b2.getRequireMaxDistanceForRendering().booleanValue() && b.getDistanceToEntity(pk2.getBadlionEntity()) > b2.getMaxDistanceForRendering().doubleValue()) {
            return false;
        }
        if (pk2 instanceof wn) {
            return b2.isPlayerHitboxesEnabled();
        }
        if (pk2 instanceof uo) {
            return b2.isItemFrameHitboxesEnabled();
        }
        if (pk2 instanceof uz) {
            return b2.isItemDropHitboxesEnabled();
        }
        if (pk2 instanceof wv || pk2 instanceof ur) {
            if (!b2.isProjectileHitboxesEnabled()) {
                return false;
            }
            if (pk2 instanceof wq) {
                if (!b2.isArrowHitboxesEnabled()) {
                    return false;
                }
                if ((Wrapper.getInstance().getActiveModProfile().getBetterframesConfig().getHideGroundArrows().isTrue() || b2.isHideStuckArrows()) && ((wq)pk2).isStuck() || b.arrows.contains(((pk2.s * 7.0 + pk2.t) * 13.0 + pk2.u) * 17.0)) {
                    if (b.arrows.size() > 1000) {
                        b.arrows.clear();
                    }
                    b.arrows.add(((pk2.s * 7.0 + pk2.t) * 13.0 + pk2.u) * 17.0);
                    return false;
                }
            } else if (pk2 instanceof ws) {
                if (!(pk2 instanceof xd) && !b2.isFireballHitboxesEnabled()) {
                    return false;
                }
                if (pk2 instanceof xd) {
                    return b2.isWitherskullHitboxesEnabled();
                }
            } else if (pk2 instanceof wx) {
                return b2.isSnowballHitboxesEnabled();
            }
        } else {
            if (pk2 instanceof wt) {
                return b2.isFireworkrocketHitboxesEnabled();
            }
            if (pk2 instanceof pp) {
                return b2.isXporbHitboxesEnabled();
            }
            if (pk2 instanceof vv || Hitboxes.isMonster(pk2)) {
                return b2.isMonsterHitboxesEnabled();
            }
            if (pk2 instanceof ps) {
                if (!b2.isAnimalHitBoxesEnabled()) {
                    return false;
                }
                if (pk2 instanceof tp) {
                    tp tp2 = (tp)pk2;
                    return tp2.l() >= -1000;
                }
            }
        }
        return true;
    }

    public static U getHitboxColorForEntity(pk pk2) {
        aCN aCN2;
        b b2 = Wrapper.getInstance().getActiveModProfile().getHitboxes();
        if (pk2 instanceof wn) {
            aCN2 = b2.getPlayerHitboxColor();
        } else if (pk2 instanceof uz) {
            aCN2 = b2.getItemDropHitboxColor();
        } else if (pk2 instanceof uo) {
            aCN2 = b2.getItemFrameHitboxColor();
        } else if (pk2 instanceof wv || pk2 instanceof ur) {
            aCN2 = b2.getProjectileHitboxColor();
            if (pk2 instanceof wq) {
                aCN2 = b2.getArrowHitboxColor();
            } else if (pk2 instanceof ws) {
                aCN2 = b2.getFireballHitboxColor();
                if (pk2 instanceof xd) {
                    aCN2 = b2.getWitherskullHitboxColor();
                }
            } else if (pk2 instanceof wx) {
                aCN2 = b2.getSnowballHitboxColor();
            }
        } else {
            aCN2 = pk2 instanceof wt ? b2.getFireworkrocketHitboxColor() : (pk2 instanceof pp ? b2.getXporbHitboxColor() : (pk2 instanceof vv || Hitboxes.isMonster(pk2) ? b2.getMonsterHitboxColor() : (pk2 instanceof ps ? b2.getAnimalHitboxColor() : b2.getMainHitboxColor())));
        }
        return aCN2.Ay();
    }

    public static float getHitboxSize(pk pk2) {
        MutableFloat mutableFloat;
        b b2 = Wrapper.getInstance().getActiveModProfile().getHitboxes();
        if (pk2 instanceof wn) {
            mutableFloat = b2.getPlayerHitboxSize();
        } else if (pk2 instanceof uz) {
            mutableFloat = b2.getItemDropHitboxSize();
        } else if (pk2 instanceof uo) {
            mutableFloat = b2.getItemFrameHitboxSize();
        } else if (pk2 instanceof wv || pk2 instanceof ur) {
            mutableFloat = b2.getProjectileHitboxSize();
            if (pk2 instanceof wq) {
                mutableFloat = b2.getArrowHitboxSize();
            } else if (pk2 instanceof ws) {
                mutableFloat = b2.getFireballHitboxSize();
                if (pk2 instanceof xd) {
                    mutableFloat = b2.getWitherSkullHitboxSize();
                }
            } else if (pk2 instanceof wx) {
                mutableFloat = b2.getSnowballHitboxSize();
            }
        } else {
            mutableFloat = pk2 instanceof wt ? b2.getFireworkHitboxSize() : (pk2 instanceof pp ? b2.getXpOrbHitboxSize() : (pk2 instanceof vv || Hitboxes.isMonster(pk2) ? b2.getMonsterHitboxSize() : (pk2 instanceof ps ? b2.getAnimalHitboxSize() : b2.getMainHitboxSize())));
        }
        return mutableFloat.floatValue();
    }

    @aBP
    public static void renderHitbox(pk pk2, double d2, double d3, double d4, float f2, float f3) {
        if (!Hitboxes.isHitBoxesEnabledForEntity(pk2)) {
            return;
        }
        U u2 = Hitboxes.getHitboxColorForEntity(pk2);
        db.iW.dM(false);
        db.iW.aen();
        db.iW.adW();
        db.iW.aej();
        db.iW.aea();
        GL11.glLineWidth((float)Hitboxes.getHitboxSize(pk2));
        aug aug2 = pk2.aR();
        if (pk2 instanceof wr) {
            double d5 = aug2.d - aug2.a;
            double d6 = aug2.e - aug2.b;
            double d7 = aug2.f - aug2.c;
            aug aug3 = new aug(d5 / -2.0 + d2, d6 / -2.0 + d3, d7 / -2.0 + d4, d5 / 2.0 + d2, d6 / 2.0 + d3, d7 / 2.0 + d4);
            bfr.a(aug3, u2.getRed(), u2.getGreen(), u2.getBlue(), u2.getAlpha());
        } else {
            aug aug4 = new aug(aug2.a - pk2.s + d2, aug2.b - pk2.t + d3, aug2.c - pk2.u + d4, aug2.d - pk2.s + d2, aug2.e - pk2.t + d3, aug2.f - pk2.u + d4);
            bfr.a(aug4, u2.getRed(), u2.getGreen(), u2.getBlue(), u2.getAlpha());
        }
        GL11.glLineWidth((float)1.0f);
        f f4 = Wrapper.getInstance().getActiveModProfile().getAnimations();
        if (!f4.isEnabled() || f4.bcO().isFalse()) {
            if (pk2 instanceof pr) {
                float f5 = pk2.J / 2.0f;
                bfr.a(new aug(d2 - (double)f5, d3 + (double)pk2.aS() - (double)0.01f, d4 - (double)f5, d2 + (double)f5, d3 + (double)pk2.aS() + (double)0.01f, d4 + (double)f5), 255, 0, 0, 255);
            }
            bfx bfx2 = bfx.a();
            bfd bfd2 = bfx2.c();
            aui aui2 = pk2.d(f3);
            bfd2.a(3, bms.f);
            bfd2.b(d2, d3 + (double)pk2.aS(), d4).b(0, 0, 255, 255).d();
            bfd2.b(d2 + aui2.a * 2.0, d3 + (double)pk2.aS() + aui2.b * 2.0, d4 + aui2.c * 2.0).b(0, 0, 255, 255).d();
            bfx2.b();
        }
        db.iW.aem();
        db.iW.adV();
        db.iW.aei();
        db.iW.aea();
        db.iW.dM(true);
    }

    private static boolean isMonster(pk pk2) {
        return pk2 instanceof wb || pk2 instanceof vr || pk2 instanceof ug;
    }
}

