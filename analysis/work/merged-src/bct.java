import com.google.common.collect.Lists;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import net.badlion.a.K;
import net.badlion.a.MC;
import net.badlion.a.MD;
import net.badlion.a.Mx;
import net.badlion.a.db;
import net.badlion.clientcommon.manager.buffer.c;
import net.badlion.clientcommon.manager.buffer.e;
import net.badlion.clientcommon.manager.buffer.h;
import net.badlion.clientcommon.util.aF;
import net.optifine.entity.model.anim.ModelUpdater;
import net.optifine.model.ModelSprite;
import net.optifine.shaders.Shaders;
import org.lwjgl.BufferUtils;
import org.lwjgl.opengl.GL11;

public class bct {
   public float a;
   public float b;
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
   public boolean j;
   public boolean k;
   public List<bcr> l;
   public List<bct> m;
   public final String n;
   public bbo v;
   public float o;
   public float p;
   public float q;
   public List spriteList = new ArrayList();
   public boolean mirrorV = false;
   public float scaleX = 1.0F;
   public float scaleY = 1.0F;
   public float scaleZ = 1.0F;
   private int countResetDisplayList;
   private jy textureLocation = null;
   private String id = null;
   private ModelUpdater modelUpdater;
   private bfr renderGlobal = Config.getRenderGlobal();
   h subBufferIndexData;

   public bct(bbo var1, String var2) {
      this.a = 64.0F;
      this.b = 32.0F;
      this.j = true;
      this.l = Lists.newArrayList();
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
         this.checkResetDisplayList();
         if (!this.t) {
            this.d(var1);
         }

         int var2 = 0;
         if (this.textureLocation != null && !this.renderGlobal.renderOverlayDamaged) {
            if (this.renderGlobal.renderOverlayEyes) {
               return;
            }

            var2 = bfl.getBoundTexture();
            Config.getTextureManager().a(this.textureLocation);
         }

         if (this.modelUpdater != null) {
            this.modelUpdater.update();
         }

         boolean var3 = this.scaleX != 1.0F || this.scaleY != 1.0F || this.scaleZ != 1.0F;
         bfl.b(this.o, this.p, this.q);
         if (this.f != 0.0F || this.g != 0.0F || this.h != 0.0F) {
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

            if (var3) {
               bfl.a(this.scaleX, this.scaleY, this.scaleZ);
            }

            this.renderHooked(var1);
            if (this.m != null) {
               for (int var6 = 0; var6 < this.m.size(); var6++) {
                  this.m.get(var6).a(var1);
               }
            }

            bfl.F();
         } else if (this.c == 0.0F && this.d == 0.0F && this.e == 0.0F) {
            if (var3) {
               bfl.a(this.scaleX, this.scaleY, this.scaleZ);
            }

            this.renderHooked(var1);
            if (this.m != null) {
               for (int var5 = 0; var5 < this.m.size(); var5++) {
                  this.m.get(var5).a(var1);
               }
            }

            if (var3) {
               bfl.a(1.0F / this.scaleX, 1.0F / this.scaleY, 1.0F / this.scaleZ);
            }
         } else {
            bfl.b(this.c * var1, this.d * var1, this.e * var1);
            if (var3) {
               bfl.a(this.scaleX, this.scaleY, this.scaleZ);
            }

            this.renderHooked(var1);
            if (this.m != null) {
               for (int var4 = 0; var4 < this.m.size(); var4++) {
                  this.m.get(var4).a(var1);
               }
            }

            if (var3) {
               bfl.a(1.0F / this.scaleX, 1.0F / this.scaleY, 1.0F / this.scaleZ);
            }

            bfl.b(-this.c * var1, -this.d * var1, -this.e * var1);
         }

         bfl.b(-this.o, -this.p, -this.q);
         if (var2 != 0) {
            bfl.i(var2);
         }
      }
   }

   public void b(float var1) {
      if (!this.k && this.j) {
         this.checkResetDisplayList();
         if (!this.t) {
            this.d(var1);
         }

         int var2 = 0;
         if (this.textureLocation != null && !this.renderGlobal.renderOverlayDamaged) {
            if (this.renderGlobal.renderOverlayEyes) {
               return;
            }

            var2 = bfl.getBoundTexture();
            Config.getTextureManager().a(this.textureLocation);
         }

         if (this.modelUpdater != null) {
            this.modelUpdater.update();
         }

         boolean var3 = this.scaleX != 1.0F || this.scaleY != 1.0F || this.scaleZ != 1.0F;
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

         if (var3) {
            bfl.a(this.scaleX, this.scaleY, this.scaleZ);
         }

         this.renderHooked(var1);
         if (this.m != null) {
            for (int var4 = 0; var4 < this.m.size(); var4++) {
               this.m.get(var4).a(var1);
            }
         }

         bfl.F();
         if (var2 != 0) {
            bfl.i(var2);
         }
      }
   }

   public void c(float var1) {
      if (!this.k && this.j) {
         this.checkResetDisplayList();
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

      if (!aF.cFR) {
         if (this.u == 0) {
            this.u = avd.a(1);
         }

         GL11.glNewList(this.u, 4864);
         bfd var3 = bfx.a().c();

         for (int var4 = 0; var4 < this.l.size(); var4++) {
            this.l.get(var4).a(var3, var1);
         }

         for (int var8 = 0; var8 < this.spriteList.size(); var8++) {
            ModelSprite var5 = (ModelSprite)this.spriteList.get(var8);
            var5.render(bfx.a(), var1);
         }

         GL11.glEndList();
         if (var2) {
            ave.A().g.startTileEntities();
            int var9 = 576 * this.l.size();
            ByteBuffer var10 = BufferUtils.createByteBuffer(var9);

            for (int var6 = 0; var6 < this.l.size(); var6++) {
               this.l.get(var6).draw(var10, var1);
            }

            ((Buffer)var10).flip();
            c var11 = ave.A().g.tileEntityData;
            if (var11 != null) {
               e var7 = var11.b(var10);
               this.subBufferIndexData = var7.asU;
            }
         }

         this.t = true;
      }
   }

   public bct b(int var1, int var2) {
      this.a = var1;
      this.b = var2;
      return this;
   }

   public void addSprite(float var1, float var2, float var3, int var4, int var5, int var6, float var7) {
      this.spriteList.add(new ModelSprite(this, this.r, this.s, var1, var2, var3, var4, var5, var6, var7));
   }

   public boolean getCompiled() {
      return this.t;
   }

   public int getDisplayList() {
      return this.u;
   }

   private void checkResetDisplayList() {
      if (this.countResetDisplayList != Shaders.countResetDisplayLists) {
         this.t = false;
         this.countResetDisplayList = Shaders.countResetDisplayLists;
      }
   }

   public jy getTextureLocation() {
      return this.textureLocation;
   }

   public void setTextureLocation(jy var1) {
      this.textureLocation = var1;
   }

   public String getId() {
      return this.id;
   }

   public void setId(String var1) {
      this.id = var1;
   }

   public void addBox(int[][] var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8) {
      this.l.add(new bcr(this, var1, var2, var3, var4, var5, var6, var7, var8, this.i));
   }

   public bct getChild(String var1) {
      if (var1 == null) {
         return null;
      } else {
         if (this.m != null) {
            for (int var2 = 0; var2 < this.m.size(); var2++) {
               bct var3 = this.m.get(var2);
               if (var1.equals(var3.getId())) {
                  return var3;
               }
            }
         }

         return null;
      }
   }

   public bct getChildDeep(String var1) {
      if (var1 == null) {
         return null;
      } else {
         bct var2 = this.getChild(var1);
         if (var2 != null) {
            return var2;
         } else {
            if (this.m != null) {
               for (int var3 = 0; var3 < this.m.size(); var3++) {
                  bct var4 = this.m.get(var3);
                  bct var5 = var4.getChildDeep(var1);
                  if (var5 != null) {
                     return var5;
                  }
               }
            }

            return null;
         }
      }
   }

   public void setModelUpdater(ModelUpdater var1) {
      this.modelUpdater = var1;
   }

   @Override
   public String toString() {
      StringBuffer var1 = new StringBuffer();
      var1.append("id: " + this.id + ", boxes: " + (this.l != null ? this.l.size() : null) + ", submodels: " + (this.m != null ? this.m.size() : null));
      return var1.toString();
   }

   public void renderHooked(float var1) {
      if (K.ds && Mx.Ok().Oh().Pc() && K.dr) {
         MC var2 = K.b(this);
         if (var2 != null) {
            Mx.Ok().Oh().OZ();
            if (var2.OC()) {
               return;
            }
         } else {
            MD var4 = Mx.Ok().Oh();
            MC var3;
            if (var4.Pa()) {
               var3 = var4.Ph().OE();
            } else {
               var3 = var4.Ph().OF();
            }

            if (var3 != null && var3.OC()) {
               return;
            }
         }
      }

      if (aF.cFR) {
         boolean var5 = true;

         for (bcr var8 : this.l) {
            if (var8.boxID == -1) {
               var5 = false;
               break;
            }
         }

         if (var5 || Mx.Ok().Oh().Pc()) {
            if (Mx.Ok().Oh().Pc()) {
               K.b(this);
            }

            for (bcr var9 : this.l) {
               Mx.Ok().bO(var9.boxID);
            }
         }
      } else if (this.subBufferIndexData != null
         && db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().getTileEntityBatching().getValue()
         && ave.A().g.renderingTileEntities) {
         GL11.glDrawArrays(7, this.subBufferIndexData.start / 24, this.subBufferIndexData.length / 24);
      } else {
         bfl.o(this.u);
      }
   }
}
