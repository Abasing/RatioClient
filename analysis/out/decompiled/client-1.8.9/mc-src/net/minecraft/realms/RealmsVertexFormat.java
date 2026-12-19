package net.minecraft.realms;

import java.util.ArrayList;
import java.util.List;

public class RealmsVertexFormat {
   private bmu v;

   public RealmsVertexFormat(bmu var1) {
      this.v = ☃;
   }

   public RealmsVertexFormat from(bmu var1) {
      this.v = ☃;
      return this;
   }

   public bmu getVertexFormat() {
      return this.v;
   }

   public void clear() {
      this.v.a();
   }

   public int getUvOffset(int var1) {
      return this.v.b(☃);
   }

   public int getElementCount() {
      return this.v.i();
   }

   public boolean hasColor() {
      return this.v.d();
   }

   public boolean hasUv(int var1) {
      return this.v.a(☃);
   }

   public RealmsVertexFormatElement getElement(int var1) {
      return new RealmsVertexFormatElement(this.v.c(☃));
   }

   public RealmsVertexFormat addElement(RealmsVertexFormatElement var1) {
      return this.from(this.v.a(☃.getVertexFormatElement()));
   }

   public int getColorOffset() {
      return this.v.e();
   }

   public List<RealmsVertexFormatElement> getElements() {
      List<RealmsVertexFormatElement> ☃ = new ArrayList<>();

      for (bmv ☃x : this.v.h()) {
         ☃.add(new RealmsVertexFormatElement(☃x));
      }

      return ☃;
   }

   public boolean hasNormal() {
      return this.v.b();
   }

   public int getVertexSize() {
      return this.v.g();
   }

   public int getOffset(int var1) {
      return this.v.d(☃);
   }

   public int getNormalOffset() {
      return this.v.c();
   }

   public int getIntegerSize() {
      return this.v.f();
   }

   @Override
   public boolean equals(Object var1) {
      return this.v.equals(☃);
   }

   @Override
   public int hashCode() {
      return this.v.hashCode();
   }

   @Override
   public String toString() {
      return this.v.toString();
   }
}
