import com.mojang.authlib.GameProfile;
import com.mojang.authlib.minecraft.MinecraftProfileTexture;
import com.mojang.authlib.minecraft.MinecraftProfileTexture.Type;
import java.util.Map;
import java.util.UUID;

public class bhk extends bhd<alo> {
   private static final jy d = new jy("textures/entity/skeleton/skeleton.png");
   private static final jy e = new jy("textures/entity/skeleton/wither_skeleton.png");
   private static final jy f = new jy("textures/entity/zombie/zombie.png");
   private static final jy g = new jy("textures/entity/creeper/creeper.png");
   public static bhk c;
   private final bbz h = new bbz(0, 0, 64, 32);
   private final bbz i = new bbi();

   public void a(alo var1, double var2, double var4, double var6, float var8, int var9) {
      cq ☃ = cq.a(☃.u() & 7);
      this.a((float)☃, (float)☃, (float)☃, ☃, ☃.d() * 360 / 16.0F, ☃.c(), ☃.b(), ☃);
   }

   @Override
   public void a(bhc var1) {
      super.a(☃);
      c = this;
   }

   public void a(float var1, float var2, float var3, cq var4, float var5, int var6, GameProfile var7, int var8) {
      bbo ☃ = this.h;
      if (☃ >= 0) {
         this.a(a[☃]);
         bfl.n(5890);
         bfl.E();
         bfl.a(4.0F, 2.0F, 1.0F);
         bfl.b(0.0625F, 0.0625F, 0.0625F);
         bfl.n(5888);
      } else {
         switch (☃) {
            case 0:
            default:
               this.a(d);
               break;
            case 1:
               this.a(e);
               break;
            case 2:
               this.a(f);
               ☃ = this.i;
               break;
            case 3:
               ☃ = this.i;
               jy ☃x = bmz.a();
               if (☃ != null) {
                  ave ☃xx = ave.A();
                  Map<Type, MinecraftProfileTexture> ☃xxx = ☃xx.ab().a(☃);
                  if (☃xxx.containsKey(Type.SKIN)) {
                     ☃x = ☃xx.ab().a(☃xxx.get(Type.SKIN), Type.SKIN);
                  } else {
                     UUID ☃xxxx = wn.a(☃);
                     ☃x = bmz.a(☃xxxx);
                  }
               }

               this.a(☃x);
               break;
            case 4:
               this.a(g);
         }
      }

      bfl.E();
      bfl.p();
      if (☃ != cq.b) {
         switch (☃) {
            case c:
               bfl.b(☃ + 0.5F, ☃ + 0.25F, ☃ + 0.74F);
               break;
            case d:
               bfl.b(☃ + 0.5F, ☃ + 0.25F, ☃ + 0.26F);
               ☃ = 180.0F;
               break;
            case e:
               bfl.b(☃ + 0.74F, ☃ + 0.25F, ☃ + 0.5F);
               ☃ = 270.0F;
               break;
            case f:
            default:
               bfl.b(☃ + 0.26F, ☃ + 0.25F, ☃ + 0.5F);
               ☃ = 90.0F;
         }
      } else {
         bfl.b(☃ + 0.5F, ☃, ☃ + 0.5F);
      }

      float ☃x = 0.0625F;
      bfl.B();
      bfl.a(-1.0F, -1.0F, 1.0F);
      bfl.d();
      ☃.a(null, 0.0F, 0.0F, 0.0F, ☃, 0.0F, ☃x);
      bfl.F();
      if (☃ >= 0) {
         bfl.n(5890);
         bfl.F();
         bfl.n(5888);
      }
   }
}
