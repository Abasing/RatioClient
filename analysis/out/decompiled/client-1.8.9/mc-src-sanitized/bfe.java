import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.util.List;
import org.lwjgl.opengl.GL11;

public class bfe {
   public void a(bfd var1) {
      if (snowman.h() > 0) {
         bmu snowman = snowman.g();
         int snowmanx = snowman.g();
         ByteBuffer snowmanxx = snowman.f();
         List<bmv> snowmanxxx = snowman.h();

         for (int snowmanxxxx = 0; snowmanxxxx < snowmanxxx.size(); snowmanxxxx++) {
            bmv snowmanxxxxx = snowmanxxx.get(snowmanxxxx);
            bmv.b snowmanxxxxxx = snowmanxxxxx.b();
            int snowmanxxxxxxx = snowmanxxxxx.a().c();
            int snowmanxxxxxxxx = snowmanxxxxx.d();
            ((Buffer)snowmanxx).position(snowman.d(snowmanxxxx));
            switch (snowmanxxxxxx) {
               case a:
                  GL11.glVertexPointer(snowmanxxxxx.c(), snowmanxxxxxxx, snowmanx, snowmanxx);
                  GL11.glEnableClientState(32884);
                  break;
               case d:
                  bqs.l(bqs.q + snowmanxxxxxxxx);
                  GL11.glTexCoordPointer(snowmanxxxxx.c(), snowmanxxxxxxx, snowmanx, snowmanxx);
                  GL11.glEnableClientState(32888);
                  bqs.l(bqs.q);
                  break;
               case c:
                  GL11.glColorPointer(snowmanxxxxx.c(), snowmanxxxxxxx, snowmanx, snowmanxx);
                  GL11.glEnableClientState(32886);
                  break;
               case b:
                  GL11.glNormalPointer(snowmanxxxxxxx, snowmanx, snowmanxx);
                  GL11.glEnableClientState(32885);
            }
         }

         GL11.glDrawArrays(snowman.i(), 0, snowman.h());
         int snowmanxxxx = 0;

         for (int snowmanxxxxx = snowmanxxx.size(); snowmanxxxx < snowmanxxxxx; snowmanxxxx++) {
            bmv snowmanxxxxxx = snowmanxxx.get(snowmanxxxx);
            bmv.b snowmanxxxxxxx = snowmanxxxxxx.b();
            int snowmanxxxxxxxx = snowmanxxxxxx.d();
            switch (snowmanxxxxxxx) {
               case a:
                  GL11.glDisableClientState(32884);
                  break;
               case d:
                  bqs.l(bqs.q + snowmanxxxxxxxx);
                  GL11.glDisableClientState(32888);
                  bqs.l(bqs.q);
                  break;
               case c:
                  GL11.glDisableClientState(32886);
                  bfl.G();
                  break;
               case b:
                  GL11.glDisableClientState(32885);
            }
         }
      }

      snowman.b();
   }
}
