/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  adp$a
 *  bmk
 *  bmz
 *  com.mojang.authlib.GameProfile
 *  jy
 *  nx
 *  qc
 *  vy
 *  zy
 */
import com.mojang.authlib.GameProfile;
import java.util.UUID;
import net.badlion.a.R;
import net.badlion.a.aCZ;
import net.badlion.a.aaV;

public abstract class bet
extends wn {
    private bdc a;
    public aCZ cosmeticRenderData;

    public bet(adm adm2, GameProfile gameProfile) {
        super(adm2, gameProfile);
    }

    @Override
    public boolean v() {
        bdc bdc2 = ave.A().u().a(this.cd().getId());
        return bdc2 != null && bdc2.b() == adp.a.e;
    }

    public boolean a() {
        return this.b() != null;
    }

    public bdc b() {
        if (this.a == null) {
            this.a = ave.A().u().a(this.aK());
        }
        return this.a;
    }

    public boolean g() {
        bdc bdc2 = this.b();
        return bdc2 != null && bdc2.e();
    }

    public jy i() {
        return net.badlion.a.R.getPlayerSkin(this.b(), this.aK());
    }

    public jy k() {
        return net.badlion.a.R.getPlayerLocationCape(this.b(), this.aK());
    }

    public static bma a(jy jy2, String string) {
        bmj bmj2 = ave.A().P();
        bmk bmk2 = bmj2.b(jy2);
        if (bmk2 == null) {
            bmk2 = new bma(null, String.format("http://skins.minecraft.net/MinecraftSkins/%s.png", nx.a((String)string)), bmz.a((UUID)bet.b(string)), new bfs());
            bmj2.a(jy2, bmk2);
        }
        return (bma)bmk2;
    }

    public static jy c(String string) {
        return new jy("skins/" + nx.a((String)string));
    }

    public String l() {
        return net.badlion.a.R.getPlayerSkinType(this.b(), this.aK());
    }

    public float o() {
        float f2 = 1.0f;
        if (this.bA.b) {
            f2 *= 1.1f;
        }
        qc qc2 = this.a(vy.d);
        f2 = (float)((double)f2 * ((qc2.e() / (double)this.bA.b() + 1.0) / 2.0));
        if (this.bA.b() == 0.0f || Float.isNaN(f2) || Float.isInfinite(f2)) {
            f2 = 1.0f;
        }
        boolean bl2 = false;
        if (this.bS() && this.bQ().b() == zy.f) {
            int n2 = this.bT();
            float f3 = (float)n2 / 20.0f;
            f3 = f3 > 1.0f ? 1.0f : (f3 *= f3);
            f2 *= 1.0f - f3 * 0.15f;
            bl2 = true;
        }
        return aaV.getFOVModifier(f2, bl2);
    }
}

