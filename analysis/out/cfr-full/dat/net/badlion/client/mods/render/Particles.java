/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  afi
 *  bdl
 *  bdm
 *  bdn
 *  bdo
 *  bdp
 *  bdr
 *  bdt
 *  bdu
 *  bdv
 *  bdx
 *  bdy
 *  bea
 *  bef
 *  beg
 *  beh
 *  bej
 *  bek
 *  bem
 *  beq
 *  bpf
 *  bpj
 *  em
 *  ff
 *  gg
 *  io.netty.buffer.Unpooled
 *  jy
 */
package net.badlion.client.mods.render;

import io.netty.buffer.Unpooled;
import java.nio.charset.StandardCharsets;
import net.badlion.a.aBP;
import net.badlion.a.aN;
import net.badlion.a.aOq;
import net.badlion.a.aX;
import net.badlion.a.aww;
import net.badlion.a.db;
import net.badlion.a.fT;
import net.badlion.a.fx;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.mods.render.d;

@aBP
public class Particles
extends d {
    @Override
    public void createParticles(fx fx2) {
        pk pk2;
        ave ave2 = ave.A();
        bew bew2 = ave2.h;
        if (bew2 != null && (pk2 = ((aOq)fx2.lu()).bJe()) != null) {
            if (!fx2.lv() && this.sharpnessParticles.isTrue()) {
                ((wn)bew2).c(pk2);
            }
            if (this.showBloodParticles.isTrue() && this.onlyShowSelfBloodParticles.isTrue() && (!this.onlyShowPlayersBloodParticles.isTrue() || pk2 instanceof wn) && this.checkBloodParticlesCooldown()) {
                double d2 = pk2.s - (double)pk2.J / 2.0;
                double d3 = this.bloodParticlesOnHead.isTrue() ? pk2.t + (double)pk2.aS() : pk2.f.b + (double)pk2.K / 2.0;
                double d4 = pk2.u - (double)pk2.J / 2.0;
                for (int i2 = 0; i2 < this.bloodParticlesMultiplier.intValue(); ++i2) {
                    this.addBloodParticle(ave2, d2, d3, d4);
                }
            }
        }
    }

    @Override
    public void onEvent(Event event) {
        if (event instanceof fT) {
            ave ave2 = ave.A();
            bdb bdb2 = ave2.f;
            if (this.isEnabled() && bdb2 != null && this.showBloodParticles.isTrue() && !this.onlyShowSelfBloodParticles.isTrue()) {
                for (pk pk2 : bdb2.E()) {
                    if (!(pk2 instanceof pr)) continue;
                    pr pr2 = (pr)pk2;
                    if (pr2.au <= 0 || pr2.au != pr2.av || this.onlyShowPlayersBloodParticles.isTrue() && !(pk2 instanceof wn)) continue;
                    double d2 = pk2.s - (double)pk2.J / 2.0;
                    double d3 = this.bloodParticlesOnHead.isTrue() ? pk2.t + (double)pk2.aS() : pk2.f.b + (double)pk2.K / 2.0;
                    double d4 = pk2.u - (double)pk2.J / 2.0;
                    for (int i2 = 0; i2 < this.bloodParticlesMultiplier.intValue(); ++i2) {
                        this.addBloodParticle(ave2, d2, d3, d4);
                    }
                }
            }
        }
        super.onEvent(event);
    }

    @Override
    public void initialiseParticleClassTypes() {
        this.particleClassTypes.put(beo.class, aww.BLOCKBREAK);
        this.particleClassTypes.put(bdm.class, aww.MELEE);
        this.particleClassTypes.put(bef.class, aww.PORTAL);
        this.particleClassTypes.put(beg.class, aww.REDSTONE);
        this.particleClassTypes.put(bej.class, aww.POTION);
        this.particleClassTypes.put(bdp.class, aww.EXPLOSION);
        this.particleClassTypes.put(bdv.class, aww.EXPLOSION);
        this.particleClassTypes.put(bdu.class, aww.EXPLOSION);
        this.particleClassTypes.put(bdr.class, aww.FLAME);
        this.particleClassTypes.put(beh.class, aww.SMALL_SMOKE);
        this.particleClassTypes.put(bdx.class, aww.SMOKE);
        this.particleClassTypes.put(bdl.class, aww.BUBBLE);
        this.particleClassTypes.put(beq.class, aww.CAUGHT_FISH);
        this.particleClassTypes.put(bek.class, aww.SPLASH);
        this.particleClassTypes.put(bem.class, aww.BONEMEAL);
        this.particleClassTypes.put(bdt.class, aww.HEART);
        this.particleClassTypes.put(bdo.class, aww.ENCHANT);
        this.particleClassTypes.put(bea.class, aww.NOTE);
        this.particleClassTypes.put(bdy.class, aww.LAVA);
        this.particleClassTypes.put(bdn.class, aww.DRIP);
    }

    private void addBloodParticle(ave ave2, double d2, double d3, double d4) {
        int n2 = 3;
        bdb bdb2 = ave.A().f;
        for (int i2 = 0; i2 < n2; ++i2) {
            for (int i3 = 0; i3 < n2; ++i3) {
                for (int i4 = 0; i4 < n2; ++i4) {
                    double d5 = d2 + ((double)i2 + 0.5) / (double)n2;
                    double d6 = d3 + ((double)i3 + 0.5) / (double)n2;
                    double d7 = d4 + ((double)i4 + 0.5) / (double)n2;
                    if (db.getInstance().fC().isRecording()) {
                        String string = d5 + ":" + d6 + ":" + d7 + ":" + (d5 - d2 - 0.5) + ":" + (d6 - d3 - 0.5) + ":" + (d7 - d4 - 0.5);
                        em em2 = new em(Unpooled.buffer());
                        em2.a(string.getBytes(StandardCharsets.UTF_8));
                        gg gg2 = new gg("badlion:bp", em2);
                        db.getInstance().fC().d(new aN((ff)gg2));
                    }
                    ave2.j.a(new aX(bdb2, d5, d6, d7, d5 - d2 - 0.5, d6 - d3 - 0.5, d7 - d4 - 0.5, this.bloodParticlesColor));
                }
            }
        }
        if (this.bloodParticlesSound.isTrue()) {
            afh afh2 = afi.cn;
            ave2.W().a((bpj)new bpf(new jy(afh2.H.a()), (afh2.H.d() + 1.0f) / 2.0f, afh2.H.e() * 0.8f, (float)d2, (float)d3, (float)d4));
        }
    }
}

