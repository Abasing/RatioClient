package net.minecraft.realms;

import java.nio.ByteBuffer;

public class RealmsBufferBuilder {
   private bfd b;

   public RealmsBufferBuilder(bfd var1) {
      this.b = snowman;
   }

   public RealmsBufferBuilder from(bfd var1) {
      this.b = snowman;
      return this;
   }

   public void sortQuads(float var1, float var2, float var3) {
      this.b.a(snowman, snowman, snowman);
   }

   public void fixupQuadColor(int var1) {
      this.b.a(snowman);
   }

   public ByteBuffer getBuffer() {
      return this.b.f();
   }

   public void postNormal(float var1, float var2, float var3) {
      this.b.b(snowman, snowman, snowman);
   }

   public int getDrawMode() {
      return this.b.i();
   }

   public void offset(double var1, double var3, double var5) {
      this.b.c(snowman, snowman, snowman);
   }

   public void restoreState(bfd.a var1) {
      this.b.a(snowman);
   }

   public void endVertex() {
      this.b.d();
   }

   public RealmsBufferBuilder normal(float var1, float var2, float var3) {
      return this.from(this.b.c(snowman, snowman, snowman));
   }

   public void end() {
      this.b.e();
   }

   public void begin(int var1, bmu var2) {
      this.b.a(snowman, snowman);
   }

   public RealmsBufferBuilder color(int var1, int var2, int var3, int var4) {
      return this.from(this.b.b(snowman, snowman, snowman, snowman));
   }

   public void faceTex2(int var1, int var2, int var3, int var4) {
      this.b.a(snowman, snowman, snowman, snowman);
   }

   public void postProcessFacePosition(double var1, double var3, double var5) {
      this.b.a(snowman, snowman, snowman);
   }

   public void fixupVertexColor(float var1, float var2, float var3, int var4) {
      this.b.b(snowman, snowman, snowman, snowman);
   }

   public RealmsBufferBuilder color(float var1, float var2, float var3, float var4) {
      return this.from(this.b.a(snowman, snowman, snowman, snowman));
   }

   public RealmsVertexFormat getVertexFormat() {
      return new RealmsVertexFormat(this.b.g());
   }

   public void faceTint(float var1, float var2, float var3, int var4) {
      this.b.a(snowman, snowman, snowman, snowman);
   }

   public RealmsBufferBuilder tex2(int var1, int var2) {
      return this.from(this.b.a(snowman, snowman));
   }

   public void putBulkData(int[] var1) {
      this.b.a(snowman);
   }

   public RealmsBufferBuilder tex(double var1, double var3) {
      return this.from(this.b.a(snowman, snowman));
   }

   public int getVertexCount() {
      return this.b.h();
   }

   public void clear() {
      this.b.b();
   }

   public RealmsBufferBuilder vertex(double var1, double var3, double var5) {
      return this.from(this.b.b(snowman, snowman, snowman));
   }

   public void fixupQuadColor(float var1, float var2, float var3) {
      this.b.d(snowman, snowman, snowman);
   }

   public void noColor() {
      this.b.c();
   }
}
