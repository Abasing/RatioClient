import com.google.common.collect.Lists;
import java.util.List;

public class bkm extends bje<we> {
   private static final jy j = new jy("textures/entity/zombie/zombie.png");
   private static final jy k = new jy("textures/entity/zombie/zombie_villager.png");
   private final bbj l;
   private final bcj m;
   private final List<blb<we>> n;
   private final List<blb<we>> o;

   public bkm(biu var1) {
      super(snowman, new bcn(), 0.5F, 1.0F);
      blb snowman = this.h.get(0);
      this.l = this.a;
      this.m = new bcj();
      this.a(new bky(this));
      bkx snowmanx = new bkx(this) {
         @Override
         protected void a() {
            this.c = new bcn(0.5F, true);
            this.d = new bcn(1.0F, true);
         }
      };
      this.a(snowmanx);
      this.o = Lists.newArrayList(this.h);
      if (snowman instanceof bks) {
         this.b(snowman);
         this.a(new bks(this.m.e));
      }

      this.b(snowmanx);
      this.a(new blg(this));
      this.n = Lists.newArrayList(this.h);
   }

   public void a(we var1, double var2, double var4, double var6, float var8, float var9) {
      this.b(snowman);
      super.a(snowman, snowman, snowman, snowman, snowman, snowman);
   }

   protected jy a(we var1) {
      return snowman.co() ? k : j;
   }

   private void b(we var1) {
      if (snowman.co()) {
         this.f = this.m;
         this.h = this.n;
      } else {
         this.f = this.l;
         this.h = this.o;
      }

      this.a = (bbj)this.f;
   }

   protected void a(we var1, float var2, float var3, float var4) {
      if (snowman.cp()) {
         snowman += (float)(Math.cos(snowman.W * 3.25) * Math.PI * 0.25);
      }

      super.a(snowman, snowman, snowman, snowman);
   }
}
