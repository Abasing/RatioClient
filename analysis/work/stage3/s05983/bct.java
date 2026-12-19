package mc;
import com.google.common.collect.Lists;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.util.List;
import net.badlion.a.db;
import net.badlion.clientcommon.manager.buffer.c;
import net.badlion.clientcommon.manager.buffer.e;
import net.badlion.clientcommon.manager.buffer.h;
import org.lwjgl.BufferUtils;
import org.lwjgl.opengl.GL11;

public class bct {
   public float a = 64.0F;
   public float b = 32.0F;
   private int r;
   private int s;
   public float c;
   public float d;
   public float e;
   public float f;
   public float g;
   public float h;
   private boolean t;
   private int u;
   public boolean i;
   public boolean j = true;
   public boolean k;
   public List<bcr> l = Lists.newArrayList();
   public List<bct> m;
   public final String n;
   public bbo v;
   public float o;
   public float p;
   public float q;
   h subBufferIndexData;

   public bct(bbo var1, String var2) {
      this.v = var1;
      var1.s.add(this);
      this.n = var2;
      this.b(var1.t, var1.u);
   }

   public bct(bbo var1) {
      this(var1, (String)null);
   }

   public bct(bbo var1, int var2, int var3) {
      this(var1);
      this.a(var2, var3);
   }

   public void a(bct var1) {
      if (this.m == null) {
         this.m = Lists.newArrayList();
      }

      this.m.add(var1);
   }

   public bct a(int var1, int var2) {
      this.r = var1;
      this.s = var2;
      return this;
   }

   public bct a(String var1, float var2, float var3, float var4, int var5, int var6, int var7) {
      var1 = this.n + "." + var1;
      bcu var8 = this.v.a(var1);
      this.a(var8.a, var8.b);
      this.l.add(new bcr(this, this.r, this.s, var2, var3, var4, var5, var6, var7, 0.0F).a(var1));
      return this;
   }

   public bct a(float var1, float var2, float var3, int var4, int var5, int var6) {
      this.l.add(new bcr(this, this.r, this.s, var1, var2, var3, var4, var5, var6, 0.0F));
      return this;
   }

   public bct a(float var1, float var2, float var3, int var4, int var5, int var6, boolean var7) {
      this.l.add(new bcr(this, this.r, this.s, var1, var2, var3, var4, var5, var6, 0.0F, var7));
      return this;
   }

   public void a(float var1, float var2, float var3, int var4, int var5, int var6, float var7) {
      this.l.add(new bcr(this, this.r, this.s, var1, var2, var3, var4, var5, var6, var7));
   }

   public void a(float var1, float var2, float var3) {
      this.c = var1;
      this.d = var2;
      this.e = var3;
   }

   public void a(float var1) {
      if (!this.k && this.j) {
         if (!this.t) {
            this.d(var1);
         }

         bfl.b(this.o, this.p, this.q);
         if (this.f == 0.0F && this.g == 0.0F && this.h == 0.0F) {
            if (this.c == 0.0F && this.d == 0.0F && this.e == 0.0F) {
               this.render();
               if (this.m != null) {
                  for (int var4 = 0; var4 < this.m.size(); var4++) {
                     this.m.get(var4).a(var1);
                  }
               }
            } else {
               bfl.b(this.c * var1, this.d * var1, this.e * var1);
               this.render();
               if (this.m != null) {
                  for (int var3 = 0; var3 < this.m.size(); var3++) {
                     this.m.get(var3).a(var1);
                  }
               }

               bfl.b(-this.c * var1, -this.d * var1, -this.e * var1);
            }
         } else {
            bfl.E();
            bfl.b(this.c * var1, this.d * var1, this.e * var1);
            if (this.h != 0.0F) {
               bfl.b(this.h * (180.0F / (float)Math.PI), 0.0F, 0.0F, 1.0F);
            }

            if (this.g != 0.0F) {
               bfl.b(this.g * (180.0F / (float)Math.PI), 0.0F, 1.0F, 0.0F);
            }

            if (this.f != 0.0F) {
               bfl.b(this.f * (180.0F / (float)Math.PI), 1.0F, 0.0F, 0.0F);
            }

            this.render();
            if (this.m != null) {
               for (int var2 = 0; var2 < this.m.size(); var2++) {
                  this.m.get(var2).a(var1);
               }
            }

            bfl.F();
         }

         bfl.b(-this.o, -this.p, -this.q);
      }
   }

   public void b(float var1) {
      if (!this.k && this.j) {
         if (!this.t) {
            this.d(var1);
         }

         bfl.E();
         bfl.b(this.c * var1, this.d * var1, this.e * var1);
         if (this.g != 0.0F) {
            bfl.b(this.g * (180.0F / (float)Math.PI), 0.0F, 1.0F, 0.0F);
         }

         if (this.f != 0.0F) {
            bfl.b(this.f * (180.0F / (float)Math.PI), 1.0F, 0.0F, 0.0F);
         }

         if (this.h != 0.0F) {
            bfl.b(this.h * (180.0F / (float)Math.PI), 0.0F, 0.0F, 1.0F);
         }

         this.render();
         bfl.F();
      }
   }

   public void c(float var1) {
      if (!this.k && this.j) {
         if (!this.t) {
            this.d(var1);
         }

         if (this.f != 0.0F || this.g != 0.0F || this.h != 0.0F) {
            bfl.b(this.c * var1, this.d * var1, this.e * var1);
            if (this.h != 0.0F) {
               bfl.b(this.h * (180.0F / (float)Math.PI), 0.0F, 0.0F, 1.0F);
            }

            if (this.g != 0.0F) {
               bfl.b(this.g * (180.0F / (float)Math.PI), 0.0F, 1.0F, 0.0F);
            }

            if (this.f != 0.0F) {
               bfl.b(this.f * (180.0F / (float)Math.PI), 1.0F, 0.0F, 0.0F);
            }
         } else if (this.c != 0.0F || this.d != 0.0F || this.e != 0.0F) {
            bfl.b(this.c * var1, this.d * var1, this.e * var1);
         }
      }
   }

   private void d(float var1) {
      boolean var2 = ave.A().g.renderingTileEntities;
      if (var2) {
         ave.A().g.finishTileEntities();
      }

      this.u = avd.a(1);
      GL11.glNewList(this.u, 4864);
      bfd var3 = bfx.a().c();

      for (int var4 = 0; var4 < this.l.size(); var4++) {
         this.l.get(var4).a(var3, var1);
      }

      GL11.glEndList();
      if (var2) {
         ave.A().g.startTileEntities();
         int var8 = 576 * this.l.size();
         ByteBuffer var5 = BufferUtils.createByteBuffer(var8);

         for (int var6 = 0; var6 < this.l.size(); var6++) {
            this.l.get(var6).draw(var5, var1);
         }

         ((Buffer)var5).flip();
         c var9 = ave.A().g.tileEntityData;
         if (var9 != null) {
            e var7 = var9.b(var5);
            this.subBufferIndexData = var7.asU;
         }
      }

      this.t = true;
   }

   public bct b(int var1, int var2) {
      this.a = var1;
      this.b = var2;
      return this;
   }

   public void render() {
      if (this.subBufferIndexData != null
         && db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().getTileEntityBatching().getValue()
         && ave.A().g.renderingTileEntities) {
         GL11.glDrawArrays(7, this.subBufferIndexData.start / 24, this.subBufferIndexData.length / 24);
      } else {
         bfl.o(this.u);
      }
   }
}
