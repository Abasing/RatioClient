import com.google.common.collect.Lists;
import java.util.List;

public class oq implements og {
   private String a;
   private int b;
   private zx[] c;
   private List<oh> d;
   private boolean e;

   public oq(String var1, boolean var2, int var3) {
      this.a = snowman;
      this.e = snowman;
      this.b = snowman;
      this.c = new zx[snowman];
   }

   public oq(eu var1, int var2) {
      this(snowman.c(), true, snowman);
   }

   public void a(oh var1) {
      if (this.d == null) {
         this.d = Lists.newArrayList();
      }

      this.d.add(snowman);
   }

   public void b(oh var1) {
      this.d.remove(snowman);
   }

   @Override
   public zx a(int var1) {
      return snowman >= 0 && snowman < this.c.length ? this.c[snowman] : null;
   }

   @Override
   public zx a(int var1, int var2) {
      if (this.c[snowman] != null) {
         if (this.c[snowman].b <= snowman) {
            zx snowman = this.c[snowman];
            this.c[snowman] = null;
            this.p_();
            return snowman;
         } else {
            zx snowman = this.c[snowman].a(snowman);
            if (this.c[snowman].b == 0) {
               this.c[snowman] = null;
            }

            this.p_();
            return snowman;
         }
      } else {
         return null;
      }
   }

   public zx a(zx var1) {
      zx snowman = snowman.k();

      for (int snowmanx = 0; snowmanx < this.b; snowmanx++) {
         zx snowmanxx = this.a(snowmanx);
         if (snowmanxx == null) {
            this.a(snowmanx, snowman);
            this.p_();
            return null;
         }

         if (zx.c(snowmanxx, snowman)) {
            int snowmanxxx = Math.min(this.q_(), snowmanxx.c());
            int snowmanxxxx = Math.min(snowman.b, snowmanxxx - snowmanxx.b);
            if (snowmanxxxx > 0) {
               snowmanxx.b += snowmanxxxx;
               snowman.b -= snowmanxxxx;
               if (snowman.b <= 0) {
                  this.p_();
                  return null;
               }
            }
         }
      }

      if (snowman.b != snowman.b) {
         this.p_();
      }

      return snowman;
   }

   @Override
   public zx b(int var1) {
      if (this.c[snowman] != null) {
         zx snowman = this.c[snowman];
         this.c[snowman] = null;
         return snowman;
      } else {
         return null;
      }
   }

   @Override
   public void a(int var1, zx var2) {
      this.c[snowman] = snowman;
      if (snowman != null && snowman.b > this.q_()) {
         snowman.b = this.q_();
      }

      this.p_();
   }

   @Override
   public int o_() {
      return this.b;
   }

   @Override
   public String e_() {
      return this.a;
   }

   @Override
   public boolean l_() {
      return this.e;
   }

   public void a(String var1) {
      this.e = true;
      this.a = snowman;
   }

   @Override
   public eu f_() {
      return (eu)(this.l_() ? new fa(this.e_()) : new fb(this.e_()));
   }

   @Override
   public int q_() {
      return 64;
   }

   @Override
   public void p_() {
      if (this.d != null) {
         for (int snowman = 0; snowman < this.d.size(); snowman++) {
            this.d.get(snowman).a(this);
         }
      }
   }

   @Override
   public boolean a(wn var1) {
      return true;
   }

   @Override
   public void b(wn var1) {
   }

   @Override
   public void c(wn var1) {
   }

   @Override
   public boolean b(int var1, zx var2) {
      return true;
   }

   @Override
   public int a_(int var1) {
      return 0;
   }

   @Override
   public void b(int var1, int var2) {
   }

   @Override
   public int g() {
      return 0;
   }

   @Override
   public void l() {
      for (int snowman = 0; snowman < this.c.length; snowman++) {
         this.c[snowman] = null;
      }
   }
}
