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
      cq snowman = cq.a(snowman.u() & 7);
      this.a((float)snowman, (float)snowman, (float)snowman, snowman, snowman.d() * 360 / 16.0F, snowman.c(), snowman.b(), snowman);
   }

   @Override
   public void a(bhc var1) {
      super.a(snowman);
      c = this;
   }

   public void a(float var1, float var2, float var3, cq var4, float var5, int var6, GameProfile var7, int var8) {
      bbo snowman = this.h;
      if (snowman >= 0) {
         this.a(a[snowman]);
         bfl.n(5890);
         bfl.E();
         bfl.a(4.0F, 2.0F, 1.0F);
         bfl.b(0.0625F, 0.0625F, 0.0625F);
         bfl.n(5888);
      } else {
         switch (snowman) {
            case 0:
            default:
               this.a(d);
               break;
            case 1:
               this.a(e);
               break;
            case 2:
               this.a(f);
               snowman = this.i;
               break;
            case 3:
               snowman = this.i;
               jy snowmanx = bmz.a();
               if (snowman != null) {
                  ave snowmanxx = ave.A();
                  Map<Type, MinecraftProfileTexture> snowmanxxx = snowmanxx.ab().a(snowman);
                  if (snowmanxxx.containsKey(Type.SKIN)) {
                     snowmanx = snowmanxx.ab().a(snowmanxxx.get(Type.SKIN), Type.SKIN);
                  } else {
                     UUID snowmanxxxx = wn.a(snowman);
                     snowmanx = bmz.a(snowmanxxxx);
                  }
               }

               this.a(snowmanx);
               break;
            case 4:
               this.a(g);
         }
      }

      bfl.E();
      bfl.p();
      if (snowman != cq.b) {
         switch (snowman) {
            case c:
               bfl.b(snowman + 0.5F, snowman + 0.25F, snowman + 0.74F);
               break;
            case d:
               bfl.b(snowman + 0.5F, snowman + 0.25F, snowman + 0.26F);
               snowman = 180.0F;
               break;
            case e:
               bfl.b(snowman + 0.74F, snowman + 0.25F, snowman + 0.5F);
               snowman = 270.0F;
               break;
            case f:
            default:
               bfl.b(snowman + 0.26F, snowman + 0.25F, snowman + 0.5F);
               snowman = 90.0F;
         }
      } else {
         bfl.b(snowman + 0.5F, snowman, snowman + 0.5F);
      }

      float snowmanx = 0.0625F;
      bfl.B();
      bfl.a(-1.0F, -1.0F, 1.0F);
      bfl.d();
      snowman.a(null, 0.0F, 0.0F, 0.0F, snowman, 0.0F, snowmanx);
      bfl.F();
      if (snowman >= 0) {
         bfl.n(5890);
         bfl.F();
         bfl.n(5888);
      }
   }
}
