import java.util.List;

public class ev {
   public static eu a(m var0, eu var1, pk var2) throws bz {
      eu snowman = null;
      if (snowman instanceof ex) {
         ex snowmanx = (ex)snowman;
         String snowmanxx = snowmanx.g();
         if (o.b(snowmanxx)) {
            List<pk> snowmanxxx = o.b(snowman, snowmanxx, pk.class);
            if (snowmanxxx.size() != 1) {
               throw new ca();
            }

            snowmanxx = snowmanxxx.get(0).e_();
         }

         snowman = snowman != null && snowmanxx.equals("*") ? new ex(snowman.e_(), snowmanx.h()) : new ex(snowmanxx, snowmanx.h());
         ((ex)snowman).b(snowmanx.e());
      } else if (snowman instanceof ey) {
         String snowmanx = ((ey)snowman).g();
         snowman = o.b(snowman, snowmanx);
         if (snowman == null) {
            snowman = new fa("");
         }
      } else if (snowman instanceof fa) {
         snowman = new fa(((fa)snowman).g());
      } else {
         if (!(snowman instanceof fb)) {
            return snowman;
         }

         Object[] snowmanx = ((fb)snowman).j();

         for (int snowmanxx = 0; snowmanxx < snowmanx.length; snowmanxx++) {
            Object snowmanxxx = snowmanx[snowmanxx];
            if (snowmanxxx instanceof eu) {
               snowmanx[snowmanxx] = a(snowman, (eu)snowmanxxx, snowman);
            }
         }

         snowman = new fb(((fb)snowman).i(), snowmanx);
      }

      ez snowmanx = snowman.b();
      if (snowmanx != null) {
         snowman.a(snowmanx.m());
      }

      for (eu snowmanxxx : snowman.a()) {
         snowman.a(a(snowman, snowmanxxx, snowman));
      }

      return snowman;
   }
}
