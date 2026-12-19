package mc;
import net.badlion.a.ais;
import net.badlion.a.db;
import net.badlion.a.fs;
import org.lwjgl.input.Mouse;
import org.lwjgl.opengl.Display;

public class avf {
   public int a;
   public int b;

   public void a() {
      Mouse.setGrabbed(true);
      this.a = 0;
      this.b = 0;
   }

   public void b() {
      if (ais.bhd.aEW()) {
         Mouse.setCursorPosition(Display.getWidth() / 2, Display.getHeight() / 2);
      }

      Mouse.setGrabbed(false);
   }

   public void c() {
      int var1 = Mouse.getDX();
      int var2 = Mouse.getDY();
      fs var3 = new fs(var1, var2);
      db.getInstance().getWrapper().getActiveModProfile().passEvent(var3);
      if (var3.isCancelled()) {
         var2 = 0;
         var1 = 0;
      }

      this.a = var1;
      this.b = var2;
   }
}
