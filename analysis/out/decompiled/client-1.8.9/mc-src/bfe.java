import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.util.List;
import org.lwjgl.opengl.GL11;

public class bfe {
   public void a(bfd var1) {
      if (☃.h() > 0) {
         bmu ☃ = ☃.g();
         int ☃x = ☃.g();
         ByteBuffer ☃xx = ☃.f();
         List<bmv> ☃xxx = ☃.h();

         for (int ☃xxxx = 0; ☃xxxx < ☃xxx.size(); ☃xxxx++) {
            bmv ☃xxxxx = ☃xxx.get(☃xxxx);
            bmv.b ☃xxxxxx = ☃xxxxx.b();
            int ☃xxxxxxx = ☃xxxxx.a().c();
            int ☃xxxxxxxx = ☃xxxxx.d();
            ((Buffer)☃xx).position(☃.d(☃xxxx));
            switch (☃xxxxxx) {
               case a:
                  GL11.glVertexPointer(☃xxxxx.c(), ☃xxxxxxx, ☃x, ☃xx);
                  GL11.glEnableClientState(32884);
                  break;
               case d:
                  bqs.l(bqs.q + ☃xxxxxxxx);
                  GL11.glTexCoordPointer(☃xxxxx.c(), ☃xxxxxxx, ☃x, ☃xx);
                  GL11.glEnableClientState(32888);
                  bqs.l(bqs.q);
                  break;
               case c:
                  GL11.glColorPointer(☃xxxxx.c(), ☃xxxxxxx, ☃x, ☃xx);
                  GL11.glEnableClientState(32886);
                  break;
               case b:
                  GL11.glNormalPointer(☃xxxxxxx, ☃x, ☃xx);
                  GL11.glEnableClientState(32885);
            }
         }

         GL11.glDrawArrays(☃.i(), 0, ☃.h());
         int ☃xxxx = 0;

         for (int ☃xxxxx = ☃xxx.size(); ☃xxxx < ☃xxxxx; ☃xxxx++) {
            bmv ☃xxxxxx = ☃xxx.get(☃xxxx);
            bmv.b ☃xxxxxxx = ☃xxxxxx.b();
            int ☃xxxxxxxx = ☃xxxxxx.d();
            switch (☃xxxxxxx) {
               case a:
                  GL11.glDisableClientState(32884);
                  break;
               case d:
                  bqs.l(bqs.q + ☃xxxxxxxx);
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

      ☃.b();
   }
}
