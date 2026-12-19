import org.lwjgl.opengl.GL11;

public class bft extends bfh {
   @Override
   public void a(adf var1) {
      if (this.b) {
         for (bht ☃ : this.a) {
            bhs ☃x = (bhs)☃;
            bfl.E();
            this.a(☃);
            GL11.glCallList(☃x.a(☃, ☃x.g()));
            bfl.F();
         }

         bfl.G();
         this.a.clear();
      }
   }
}
