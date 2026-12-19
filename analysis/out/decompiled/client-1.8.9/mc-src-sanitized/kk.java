import com.google.common.collect.Lists;
import com.google.common.collect.Sets;
import java.util.Arrays;
import java.util.List;
import java.util.Set;
import net.minecraft.server.MinecraftServer;

public class kk extends auo {
   private final MinecraftServer a;
   private final Set<auk> b = Sets.newHashSet();
   private aup c;

   public kk(MinecraftServer var1) {
      this.a = snowman;
   }

   @Override
   public void a(aum var1) {
      super.a(snowman);
      if (this.b.contains(snowman.d())) {
         this.a.ap().a(new hs(snowman));
      }

      this.b();
   }

   @Override
   public void a(String var1) {
      super.a(snowman);
      this.a.ap().a(new hs(snowman));
      this.b();
   }

   @Override
   public void a(String var1, auk var2) {
      super.a(snowman, snowman);
      this.a.ap().a(new hs(snowman, snowman));
      this.b();
   }

   @Override
   public void a(int var1, auk var2) {
      auk snowman = this.a(snowman);
      super.a(snowman, snowman);
      if (snowman != snowman && snowman != null) {
         if (this.h(snowman) > 0) {
            this.a.ap().a(new hj(snowman, snowman));
         } else {
            this.g(snowman);
         }
      }

      if (snowman != null) {
         if (this.b.contains(snowman)) {
            this.a.ap().a(new hj(snowman, snowman));
         } else {
            this.e(snowman);
         }
      }

      this.b();
   }

   @Override
   public boolean a(String var1, String var2) {
      if (super.a(snowman, snowman)) {
         aul snowman = this.d(snowman);
         this.a.ap().a(new hr(snowman, Arrays.asList(snowman), 3));
         this.b();
         return true;
      } else {
         return false;
      }
   }

   @Override
   public void a(String var1, aul var2) {
      super.a(snowman, snowman);
      this.a.ap().a(new hr(snowman, Arrays.asList(snowman), 4));
      this.b();
   }

   @Override
   public void a(auk var1) {
      super.a(snowman);
      this.b();
   }

   @Override
   public void b(auk var1) {
      super.b(snowman);
      if (this.b.contains(snowman)) {
         this.a.ap().a(new hq(snowman, 2));
      }

      this.b();
   }

   @Override
   public void c(auk var1) {
      super.c(snowman);
      if (this.b.contains(snowman)) {
         this.g(snowman);
      }

      this.b();
   }

   @Override
   public void a(aul var1) {
      super.a(snowman);
      this.a.ap().a(new hr(snowman, 0));
      this.b();
   }

   @Override
   public void b(aul var1) {
      super.b(snowman);
      this.a.ap().a(new hr(snowman, 2));
      this.b();
   }

   @Override
   public void c(aul var1) {
      super.c(snowman);
      this.a.ap().a(new hr(snowman, 1));
      this.b();
   }

   public void a(aup var1) {
      this.c = snowman;
   }

   protected void b() {
      if (this.c != null) {
         this.c.c();
      }
   }

   public List<ff> d(auk var1) {
      List<ff> snowman = Lists.newArrayList();
      snowman.add(new hq(snowman, 0));

      for (int snowmanx = 0; snowmanx < 19; snowmanx++) {
         if (this.a(snowmanx) == snowman) {
            snowman.add(new hj(snowmanx, snowman));
         }
      }

      for (aum snowmanxx : this.i(snowman)) {
         snowman.add(new hs(snowmanxx));
      }

      return snowman;
   }

   public void e(auk var1) {
      List<ff> snowman = this.d(snowman);

      for (lf snowmanx : this.a.ap().v()) {
         for (ff snowmanxx : snowman) {
            snowmanx.a.a(snowmanxx);
         }
      }

      this.b.add(snowman);
   }

   public List<ff> f(auk var1) {
      List<ff> snowman = Lists.newArrayList();
      snowman.add(new hq(snowman, 1));

      for (int snowmanx = 0; snowmanx < 19; snowmanx++) {
         if (this.a(snowmanx) == snowman) {
            snowman.add(new hj(snowmanx, snowman));
         }
      }

      return snowman;
   }

   public void g(auk var1) {
      List<ff> snowman = this.f(snowman);

      for (lf snowmanx : this.a.ap().v()) {
         for (ff snowmanxx : snowman) {
            snowmanx.a.a(snowmanxx);
         }
      }

      this.b.remove(snowman);
   }

   public int h(auk var1) {
      int snowman = 0;

      for (int snowmanx = 0; snowmanx < 19; snowmanx++) {
         if (this.a(snowmanx) == snowman) {
            snowman++;
         }
      }

      return snowman;
   }
}
