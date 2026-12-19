package mc;
import java.util.List;
import org.lwjgl.opengl.GL11;

public class bft extends bfh {
   @Override
   public void a(adf var1) {
      if (this.b) {
         List var2 = this.a;
         int var3 = 0;

         for (int var4 = var2.size(); var3 < var4; var3++) {
            bhs var5 = (bhs)var2.get(var3);
            bfl.E();
            this.a(var5);
            GL11.glCallList(var5.a(var1, var5.g()));
            bfl.F();
         }

         bfl.G();
         this.a.clear();
      }
   }
}
