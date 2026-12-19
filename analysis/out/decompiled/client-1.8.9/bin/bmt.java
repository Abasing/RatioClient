import java.nio.ByteBuffer;
import net.badlion.a.db;
import net.badlion.clientcommon.util.T;
import net.optifine.render.VboRange;
import net.optifine.render.VboRegion;
import org.apache.commons.lang3.mutable.MutableInt;
import org.joml.Vector3i;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL30;

public class bmt {
   private int a;
   private final bmu b;
   public int c;
   private VboRegion vboRegion;
   private VboRange vboRange;
   private int drawMode;
   public MutableInt vao = new MutableInt(-1);
   public int layer = -1;
   public Vector3i chunkPos;
   public boolean blcUploaded = false;
   public int[] faceVertexCount;

   public bmt(bmu var1, boolean var2) {
      this.b = var1;
      if (var2) {
         this.a = bqs.e();
      } else {
         this.a = -1;
      }
   }

   public bmt(bmu var1) {
      this.b = var1;
      this.a = bqs.e();
   }

   public void a() {
      bqs.g(bqs.R, this.a);
   }

   public void a(ByteBuffer var1) {
      if (this.vboRegion != null) {
         this.vboRegion.bufferData(var1, this.vboRange);
      } else {
         this.a();
         bqs.a(bqs.R, var1, 35044);
         this.b();
         this.c = var1.limit() / this.b.g();
      }
   }

   public void a(int var1) {
      if (this.drawMode > 0) {
         var1 = this.drawMode;
      }

      if (this.vboRegion != null) {
         this.vboRegion.drawArrays(var1, this.vboRange);
      } else {
         GL11.glDrawArrays(var1, 0, this.c);
      }
   }

   public void drawArraysCulled(cj var1, int var2) {
      T.a(var1.n() >> 4, var1.o() >> 4, var1.p() >> 4, this.faceVertexCount, this.c, var2);
   }

   public void b() {
      bqs.g(bqs.R, 0);
   }

   public void c() {
      if (this.a >= 0) {
         bqs.g(this.a);
         this.a = -1;
      }

      if (this.blcUploaded && db.jq.Ni() != null) {
         db.jq.Ni().a(this.chunkPos, this.layer);
         this.blcUploaded = false;
      }

      if (this.vao != null && this.vao.intValue() >= 0) {
         GL30.glDeleteVertexArrays(this.vao.intValue());
         this.vao.setValue(-1);
      }
   }

   public void setVboRegion(VboRegion var1) {
      if (var1 != null) {
         this.c();
         this.vboRegion = var1;
         this.vboRange = new VboRange();
      }
   }

   public VboRegion getVboRegion() {
      return this.vboRegion;
   }

   public VboRange getVboRange() {
      return this.vboRange;
   }

   public int getDrawMode() {
      return this.drawMode;
   }

   public void setDrawMode(int var1) {
      this.drawMode = var1;
   }
}
