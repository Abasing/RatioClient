package net.badlion.a;

import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import net.badlion.clientcommon.util.Pair;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.joml.Matrix4f;
import org.joml.Vector2i;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL15;
import org.lwjgl.opengl.GL20;
import org.lwjgl.opengl.GL30;
import org.lwjgl.opengl.GL31;

public class Ny {
   private static final Logger LOGGER = LogManager.getLogger(Ny.class);
   public static float aAY = 0.0F;
   private final List<Nv> aqj = new ArrayList<>();
   private boolean aAZ;
   private boolean aql = false;
   public final Nx aBa = new Nx();
   private int amM;
   private final net.badlion.clientcommon.util.bg aBb = new net.badlion.clientcommon.util.bg(34962, 35048);
   private final net.badlion.clientcommon.util.bg aBc = new net.badlion.clientcommon.util.bg(34962, 35048);
   private net.badlion.clientcommon.util.aK aqg;
   private net.badlion.clientcommon.util.aK aBd;
   private int aqh;
   private int aBe;
   private int aBf;
   private int aBg;
   private int aBh;
   private int aBi;
   private int aBj;
   private int aBk;
   private int atT;
   private int auf;
   private int aBl;
   private int aBm;
   private static final Matrix4f aBn = new Matrix4f();
   private final FloatBuffer aBo = createDirectFloatBuffer(16);
   private final OP dS;
   private boolean Za = false;
   Vector2i aBp;
   List<NB.c> aBq = new ArrayList<>();
   List<NB.b> aBr = new ArrayList<>();
   List<Nw> aBs = new ArrayList<>();
   private int aBt = -1;

   public Ny() {
      if (!db.iW.aeC()) {
         this.dS = null;
      } else {
         this.dS = new OP(Nz.getVertexShader(), Nz.getFragmentShader(), false, false, false);
         if (this.dS.getProgram() != -1) {
            this.aqh = 0;
            this.aqg = new net.badlion.clientcommon.util.aK();
            this.aqg.flip();
            this.aBd = new net.badlion.clientcommon.util.aK();
            this.aBd.flip();
            this.amM = GL30.glGenVertexArrays();
            GL30.glBindVertexArray(this.amM);
            this.aBb.aWD();
            GL20.glEnableVertexAttribArray(0);
            GL20.glVertexAttribPointer(0, 3, 5126, false, 28, 0L);
            GL20.glEnableVertexAttribArray(1);
            GL30.glVertexAttribIPointer(1, 1, 5125, 28, 12L);
            GL20.glEnableVertexAttribArray(2);
            GL20.glVertexAttribPointer(2, 2, 5126, false, 28, 16L);
            GL20.glEnableVertexAttribArray(3);
            GL20.glVertexAttribPointer(3, 4, 5121, true, 28, 24L);
            this.aBt = GL11.glGenTextures();
            GL11.glBindTexture(35882, this.aBt);
            GL15.glBindBuffer(34962, this.aBc.byK());
            GL31.glTexBuffer(35882, 34836, this.aBc.byK());
            GL11.glBindTexture(35882, 0);
            int var1 = this.dS.getProgram();
            GL20.glBindAttribLocation(var1, 0, "position");
            GL20.glBindAttribLocation(var1, 1, "flags");
            GL20.glBindAttribLocation(var1, 2, "texCoord");
            GL20.glBindAttribLocation(var1, 3, "vertexColor");
            this.dS.RE();
            this.dS.enable();
            this.aBe = GL20.glGetUniformLocation(var1, "projectionMatrix");
            this.aBf = GL20.glGetUniformLocation(var1, "modelViewMatrix");
            this.aBg = GL20.glGetUniformLocation(var1, "playerRotation");
            this.aBh = GL20.glGetUniformLocation(var1, "alphaMod");
            this.aBi = GL20.glGetUniformLocation(var1, "time");
            this.aBj = GL20.glGetUniformLocation(var1, "fogStart");
            this.aBk = GL20.glGetUniformLocation(var1, "fogEnd");
            this.atT = GL20.glGetUniformLocation(var1, "fogColor");
            if (!db.getInstance().fr().is1_17AndUp()) {
               this.auf = GL20.glGetUniformLocation(var1, "fogType");
               this.aBl = GL20.glGetUniformLocation(var1, "fogDensity");
            } else {
               this.aBm = GL20.glGetUniformLocation(var1, "doFog");
            }

            int var2 = GL20.glGetUniformLocation(var1, "ourTexture");
            int var3 = GL20.glGetUniformLocation(var1, "icons");
            int var4 = GL20.glGetUniformLocation(var1, "lightMapTexture");
            int var5 = GL20.glGetUniformLocation(var1, "offsetsTexture");
            GL20.glUniform1i(var2, 0);
            GL20.glUniform1i(var4, 1);
            GL20.glUniform1i(var3, 2);
            GL20.glUniform1i(var5, 3);
            GL30.glBindVertexArray(db.iW.aeI());
            this.aBb.restore();
            this.dS.disable();
         }
      }
   }

   public void a(UUID var1, Nv var2, Xl var3, double var4, double var6, double var8, boolean var10) {
      boolean var11 = net.badlion.clientcommon.util.h.cCx;
      net.badlion.clientcommon.util.h.cCx = true;
      this.a(var1, var2, var3, var4, var6, var8, var10, db.minecraft.UO().g(var3));
      net.badlion.clientcommon.util.h.cCx = var11;
   }

   public void a(UUID var1, Nv var2, Xl var3, double var4, double var6, double var8, int var10, boolean var11) {
      boolean var12 = net.badlion.clientcommon.util.h.cCx;
      net.badlion.clientcommon.util.h.cCx = true;
      this.a(var1, var2, var3, var4, var6, var8, var11, db.minecraft.UO().g(var3), var10);
      net.badlion.clientcommon.util.h.cCx = var12;
   }

   public void a(UUID var1, Nv var2, Xl var3, double var4, double var6, double var8, int var10, boolean var11, boolean var12) {
      boolean var13 = net.badlion.clientcommon.util.h.cCx;
      net.badlion.clientcommon.util.h.cCx = true;
      this.a(var1, var2, var3, var4, var6, var8, var11, db.minecraft.UO().g(var3), var10, var12, var11);
      net.badlion.clientcommon.util.h.cCx = var13;
   }

   public void a(UUID var1, Nv var2, Xl var3, double var4, double var6, double var8, boolean var10, int var11) {
      this.a(var1, var2, var3, var4, var6, var8, var10, var11, 553648127);
   }

   public void a(UUID var1, Nv var2, Xl var3, double var4, double var6, double var8, boolean var10, int var11, boolean var12) {
      this.a(var1, var2, var3, var4, var6, var8, var10, var11, 553648127, var12);
   }

   public void a(UUID var1, Nv var2, Xl var3, double var4, double var6, double var8, boolean var10, int var11, int var12) {
      this.a(var1, var2, var3, var4, var6, var8, var10, var11, var12, false, false);
   }

   public void a(UUID var1, Nv var2, Xl var3, double var4, double var6, double var8, boolean var10, int var11, int var12, boolean var13) {
      this.a(var1, var2, var3, var4, var6, var8, var10, var11, var12, false, var13);
   }

   public void a(UUID var1, Nv var2, Xl var3, double var4, double var6, double var8, boolean var10, int var11, int var12, boolean var13, boolean var14) {
      int var15 = net.badlion.clientcommon.util.aF.cGd.y << 16 | net.badlion.clientcommon.util.aF.cGd.x;
      this.a(var1, var2, var3, var4, var6, var8, var10, var11, var12, var13, var14, var15);
   }

   public void a(
      UUID var1, Nv var2, Xl var3, double var4, double var6, double var8, boolean var10, int var11, int var12, boolean var13, boolean var14, int var15
   ) {
      if (db.jA == null || !db.jA.ei()) {
         net.badlion.clientcommon.mods.render.aL var16 = db.getInstance().getWrapper().getActiveModProfile().getFullbright();
         if (var16.useFullbright()) {
            var15 = 15728880;
         }

         this.aqj.add(var2);
         Vw var17 = db.minecraft.getRenderManager();
         var4 += var17.acs();
         var6 += var17.act();
         var8 += var17.acu();
         var6 += aAY;
         NB var18 = var2.cIE;
         int var19 = db.minecraft.UR().akd();
         afa var20 = db.getInstance().getWrapper().getActiveModProfile().getNameTags();
         aCN var21 = var20.Ic();
         boolean var23 = var20.awH();
         int var22;
         boolean var24;
         if (net.badlion.clientcommon.mods.render.dg.ceP && net.badlion.clientcommon.mods.render.dg.bgu().bgt().isFalse()) {
            var22 = 0;
            var24 = false;
         } else if (var20.isEnabled()) {
            if (var21.isEnabled()) {
               var22 = var21.brc();
               var24 = var21.bqU() == aCN.a.CHROMA;
            } else {
               var22 = 0;
               var24 = false;
            }
         } else {
            var22 = 1056964608;
            var24 = false;
         }

         afa var25 = db.getInstance().getWrapper().getActiveModProfile().getNameTags();
         boolean var26 = var25.isEnabled() && var25.awJ().isEnabled() && var10 && var1.equals(afa.awU());
         if (var26 && !var3.ajp().contains(WY.stripColorCodesIncludingInvalid(afa.getSelfName()))) {
            var26 = false;
         }

         if (var18 == null) {
            var18 = new NB(
               var3, 0, 0, var11, var12, var23, var13, var4, var6, var8, var19, var10 ? this.k(var1) : null, var22, var24, aEH.b(var1, var14), var15, var26
            );
            var2.cIE = var18;
         } else {
            boolean var27 = var18.a(
               var3,
               0,
               0,
               var11,
               var12,
               false,
               var23,
               var13,
               var4,
               var6,
               var8,
               var19,
               var10 ? this.k(var1) : null,
               var22,
               var24,
               aEH.b(var1, var14),
               var15,
               var26
            );
            if (var27) {
               this.aql = true;
            }
         }

         if (var18.QF() != null && !var18.QF().isEmpty()) {
            this.aBq.addAll(var18.QF());
         }

         if (var18.QG() != null && !var18.QG().isEmpty()) {
            this.aBr.addAll(var18.QG());
         }

         if (var18.aBC != null) {
            this.aBs.add(var18.aBC);
         }

         int var32 = net.badlion.clientcommon.hooks.f.yi();
         if (var32 - 1 != var18.aBN) {
            this.aql = true;
         }

         var18.aBN = var32;
      }
   }

   public aCL k(UUID var1) {
      if (!db.getInstance().getWrapper().getActiveModProfile().getNameTags().awP()) {
         return null;
      } else {
         List var2 = db.getInstance().eY().a(var1, aNH.INSIDER_NAMETAG_BORDER);
         return var2 != null && !var2.isEmpty() ? ((aCU)var2.get(0)).brz() : null;
      }
   }

   public void render() {
      if (this.dS != null && this.dS.getProgram() != -1 && (!this.aqj.isEmpty() || this.aAZ)) {
         if (this.aql || this.aAZ || this.Qw()) {
            this.Qv();
            this.gt();
            this.aql = false;
         }

         this.aAZ = false;
         this.dS.enable();
         this.updateUniforms();
         db.minecraft.UO().abY();
         db.iW.dh(33987);
         db.iW.aem();
         GL11.glBindTexture(35882, this.aBt);
         db.iW.dh(33986);
         db.iW.aem();
         GL11.glBindTexture(35866, this.aBa.Qs());
         db.iW.dh(33985);
         db.iW.aem();
         net.badlion.clientcommon.util.aF.bindLightmap();
         db.iW.dh(33984);
         GL30.glBindVertexArray(this.amM);
         db.iW.aem();
         db.iW.dM(false);
         db.iW.adX();
         db.iW.adZ();
         db.iW.n(770, 771, 1, 0);
         db.iW.dg(7425);
         db.iW.i(516, 0.0F);
         GL20.glUniform1f(this.aBh, 0.125F);
         if (db.getInstance().fr().is1_17AndUp()) {
            GL20.glUniform1i(this.aBm, 0);
            int var1 = this.aqh / 4 * 6;
            Pair var2 = db.jh.dc(var1);
            GL15.glBindBuffer(34963, (Integer)var2.getA());
            GL11.glDrawElements(4, var1, (Integer)var2.getB(), 0L);
            GL20.glUniform1i(this.aBm, 1);
            db.iW.adY();
            db.iW.dM(true);
            GL20.glUniform1f(this.aBh, 1.0F);
            GL11.glDrawElements(4, var1, (Integer)var2.getB(), 0L);
         } else {
            GL11.glDrawArrays(7, 0, this.aqh);
            db.iW.adY();
            db.iW.dM(true);
            GL20.glUniform1f(this.aBh, 1.0F);
            GL11.glDrawArrays(7, 0, this.aqh);
         }

         GL30.glBindVertexArray(db.iW.aeI());
         this.dS.disable();
         GL20.glUseProgram(db.iW.aeL());
         this.aAZ = !this.aqj.isEmpty();
         this.aqj.clear();
         db.iW.i(516, 0.1F);
         db.iW.dh(33987);
         db.iW.aen();
         GL11.glBindTexture(35882, 0);
         db.iW.dh(33986);
         db.iW.aen();
         db.iW.dh(33984);
         if (db.getInstance().fr().is1_16()) {
            net.badlion.clientcommon.util.aF.matrixToBuffer(5888);
            db.iW.c(net.badlion.clientcommon.util.aF.getMatrixBuffer(5888));
         }

         List var4 = this.aBq;
         var4.forEach(NB.c::render);
         var4.clear();
         List var5 = this.aBr;
         var5.forEach(NB.b::render);
         var5.clear();
         List var3 = this.aBs;
         var3.forEach(Nw::render);
         var3.clear();
         if (db.getInstance().fr().is1_16()) {
            db.iW.aer();
         }

         db.iW.dh(33985);
         db.iW.aen();
         db.iW.dh(33984);
      }
   }

   private void Qt() {
      if (db.minecraft.getGameSettings().agu() && db.iX != null) {
         VV var1 = db.iX.afc();
         if (var1 != null) {
            VV var2 = db.minecraft.Vv();
            db.iX.a(var1, var2);
         }
      }
   }

   private void gt() {
      if (this.aBp == null) {
         this.Qv();
      }

      this.aqg.clear();
      this.aqh = 0;
      this.aBd.clear();
      int var1 = 0;
      float[] var2 = new float[32];
      byte var3 = 0;

      for (Nv var5 : this.aqj) {
         NB var6 = var5.cIE;
         NF var7 = var6.QD();
         var2[var3] = (float)(var7.getX() - this.aBp.x * 16);
         var2[var3 + 1] = (float)var7.getY();
         var2[var3 + 2] = (float)(var7.lg() - this.aBp.y * 16);
         var2[var3 + 3] = net.badlion.clientcommon.util.W.ip(var6.QB());
         var3 += 4;
         if (var3 == 32) {
            this.aBd.d(var2);
            var3 = 0;
         }

         this.aqg.d(var6.getData(var1));
         this.aqh = this.aqh + var6.NC() * 4;
         var1++;
      }

      if (var3 != 0) {
         this.aBd.a(var2, 0, var3);
      }

      this.aBd.flip();
      this.aqg.flip();
      this.aBb.d(this.aqg.bBz());
      this.aBc.d(this.aBd.bBz());
      this.aBb.restore();
   }

   public static ByteBuffer cl(int var0) {
      return ByteBuffer.allocateDirect(var0).order(ByteOrder.nativeOrder());
   }

   public static FloatBuffer createDirectFloatBuffer(int var0) {
      return cl(var0 << 2).asFloatBuffer();
   }

   private void updateUniforms() {
      net.badlion.clientcommon.util.aF.matrixToBuffer(5889);
      db.jh.glUniformMatrix4(this.aBe, false, net.badlion.clientcommon.util.aF.getMatrixBuffer(5889));
      net.badlion.clientcommon.util.aF.matrixToBuffer(5888);
      db.jh.glUniformMatrix4(this.aBf, false, net.badlion.clientcommon.util.aF.getMatrixBuffer(5888));
      float var1 = (float)Math.toRadians(-db.minecraft.getRenderManager().acy());
      float var2 = (float)Math.toRadians(db.minecraft.getRenderManager().getPlayerViewX());
      Vw var3 = db.minecraft.getRenderManager();
      double var4 = this.aBp.x * 16 - var3.acs();
      double var6 = -var3.act();
      double var8 = this.aBp.y * 16 - var3.acu();
      aBn.identity();
      aBn.translate((float)var4, (float)var6, (float)var8);
      aBn.rotate(var1, 0.0F, 1.0F, 0.0F);
      aBn.rotate(var2, 1.0F, 0.0F, 0.0F);
      ((Buffer)this.aBo).position(0);
      db.jh.glUniformMatrix4(this.aBg, false, aBn.get(this.aBo));
      GL20.glUniform1f(this.aBi, (float)(System.currentTimeMillis() % 1000L) / 1000.0F);
      GL20.glUniform4f(this.atT, VQ.adD(), VQ.adE(), VQ.adF(), VQ.adG());
      GL20.glUniform1f(this.aBj, db.iW.aee());
      GL20.glUniform1f(this.aBk, db.iW.aef());
      if (!db.getInstance().fr().is1_17AndUp()) {
         GL20.glUniform1i(this.auf, !VQ.adC() ? 0 : db.iW.aed().ordinal());
         GL20.glUniform1f(this.aBl, db.iW.aeg());
      } else {
         GL20.glUniform1i(this.aBm, 1);
      }
   }

   public boolean a(Nv var1) {
      if (this.dS == null) {
         return false;
      } else {
         Yl var2 = db.getInstance().getActiveModProfile();
         return !this.Za
            && this.dS.getProgram() != -1
            && var2.getBetterframesConfig().getFpsBoost().booleanValue()
            && !var2.getNameTags().isBadlionFont()
            && !var2.getNameTags().awQ()
            && db.minecraft.UP() != null
            && !db.minecraft.UP().a(db.minecraft.Ve().acp())
            && db.iW.aeu()
            && db.iW.aeA()
            && !WF.aif()
            && db.minecraft.UO().acd();
      }
   }

   public boolean Qu() {
      return this.Za;
   }

   public void do(boolean var1) {
      this.Za = var1;
   }

   public void Qv() {
      UP var1 = db.minecraft.UP();
      if (var1 != null) {
         int var2 = Math.max(16, db.minecraft.getGameSettings().agq()) * 16 * 2;
         int var3 = var1.Ze() - var2;
         int var4 = var1.Zf() - var2;
         this.aBp = new Vector2i(var3, var4);
      }
   }

   public boolean Qw() {
      if (this.aBp == null) {
         return true;
      } else {
         UP var1 = db.minecraft.UP();
         int var2 = Math.max(16, db.minecraft.getGameSettings().agq()) * 16;
         int var3 = Math.abs(var1.Ze() - this.aBp.x);
         int var4 = Math.abs(var1.Zf() - this.aBp.y);
         return var3 < var2 || var4 < var2;
      }
   }

   public Nx Qx() {
      return this.aBa;
   }
}
