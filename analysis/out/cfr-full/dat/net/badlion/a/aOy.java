/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  aky
 *  alo
 *  cj
 *  cj$a
 *  com.mojang.authlib.minecraft.MinecraftProfileTexture
 *  com.mojang.authlib.minecraft.MinecraftProfileTexture$Type
 */
package net.badlion.a;

import com.mojang.authlib.minecraft.MinecraftProfileTexture;
import java.util.Map;
import java.util.Optional;
import net.badlion.a.UT;
import net.badlion.a.XH;
import net.badlion.a.Xk;
import net.badlion.a.aQt;

public class aOy
implements UT {
    private final akw cUj;

    public aOy(akw akw2) {
        this.cUj = akw2;
    }

    @Override
    public Xk ZB() {
        return new aQt(this.cUj.v());
    }

    @Override
    public void c(Xk xk2) {
        if (xk2 instanceof aQt) {
            this.cUj.a(((aQt)xk2).bJG());
        } else if (xk2 instanceof XH) {
            if (this.cUj.v() instanceof cj.a) {
                ((cj.a)this.cUj.v()).c(xk2.getX(), xk2.getY(), xk2.getZ());
            } else {
                this.cUj.a((cj)new cj.a(xk2.getX(), xk2.getY(), xk2.getZ()));
            }
        }
    }

    public akw bJg() {
        return this.cUj;
    }

    @Override
    public boolean ZC() {
        if (this.cUj instanceof aky) {
            return ((aky)this.cUj).l >= 1;
        }
        return false;
    }

    @Override
    public Integer ZD() {
        if (this.cUj instanceof alo) {
            return ((alo)this.cUj).d();
        }
        return null;
    }

    @Override
    public Optional<String> ZE() {
        Map<MinecraftProfileTexture.Type, MinecraftProfileTexture> map;
        alo alo2;
        if (this.cUj instanceof alo && (alo2 = (alo)this.cUj).b() != null && (map = ave.A().ab().a(alo2.b())).containsKey(MinecraftProfileTexture.Type.SKIN)) {
            return Optional.of(map.get(MinecraftProfileTexture.Type.SKIN).getHash());
        }
        return Optional.empty();
    }
}

