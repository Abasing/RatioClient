import org.lwjgl.opengl.GL11;

public class bft extends bfh {
   @Override
   public void a(adf var1) {
      if (this.b) {
         for (bht snowman : this.a) {
            bhs snowmanx = (bhs)snowman;
            bfl.E();
            this.a(snowman);
            GL11.glCallList(snowmanx.a(snowman, snowmanx.g()));
            bfl.F();
         }

         bfl.G();
         this.a.clear();
      }
   }
}
