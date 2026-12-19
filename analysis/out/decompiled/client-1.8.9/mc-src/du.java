import com.google.common.collect.Lists;
import java.io.DataInput;
import java.io.DataOutput;
import java.io.IOException;
import java.util.List;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class du extends eb {
   private static final Logger b = LogManager.getLogger();
   private List<eb> c = Lists.newArrayList();
   private byte d = 0;

   @Override
   void a(DataOutput var1) throws IOException {
      if (!this.c.isEmpty()) {
         this.d = this.c.get(0).a();
      } else {
         this.d = 0;
      }

      ☃.writeByte(this.d);
      ☃.writeInt(this.c.size());

      for (int ☃ = 0; ☃ < this.c.size(); ☃++) {
         this.c.get(☃).a(☃);
      }
   }

   @Override
   void a(DataInput var1, int var2, dw var3) throws IOException {
      ☃.a(296L);
      if (☃ > 512) {
         throw new RuntimeException("Tried to read NBT tag with too high complexity, depth > 512");
      } else {
         this.d = ☃.readByte();
         int ☃ = ☃.readInt();
         if (this.d == 0 && ☃ > 0) {
            throw new RuntimeException("Missing type on ListTag");
         } else {
            ☃.a(32L * ☃);
            this.c = Lists.newArrayListWithCapacity(☃);

            for (int ☃x = 0; ☃x < ☃; ☃x++) {
               eb ☃xx = eb.a(this.d);
               ☃xx.a(☃, ☃ + 1, ☃);
               this.c.add(☃xx);
            }
         }
      }
   }

   @Override
   public byte a() {
      return 9;
   }

   @Override
   public String toString() {
      StringBuilder ☃ = new StringBuilder("[");

      for (int ☃x = 0; ☃x < this.c.size(); ☃x++) {
         if (☃x != 0) {
            ☃.append(',');
         }

         ☃.append(☃x).append(':').append(this.c.get(☃x));
      }

      return ☃.append(']').toString();
   }

   public void a(eb var1) {
      if (☃.a() == 0) {
         b.warn("Invalid TagEnd added to ListTag");
      } else {
         if (this.d == 0) {
            this.d = ☃.a();
         } else if (this.d != ☃.a()) {
            b.warn("Adding mismatching tag types to tag list");
            return;
         }

         this.c.add(☃);
      }
   }

   public void a(int var1, eb var2) {
      if (☃.a() == 0) {
         b.warn("Invalid TagEnd added to ListTag");
      } else if (☃ >= 0 && ☃ < this.c.size()) {
         if (this.d == 0) {
            this.d = ☃.a();
         } else if (this.d != ☃.a()) {
            b.warn("Adding mismatching tag types to tag list");
            return;
         }

         this.c.set(☃, ☃);
      } else {
         b.warn("index out of bounds to set tag in tag list");
      }
   }

   public eb a(int var1) {
      return this.c.remove(☃);
   }

   @Override
   public boolean c_() {
      return this.c.isEmpty();
   }

   public dn b(int var1) {
      if (☃ >= 0 && ☃ < this.c.size()) {
         eb ☃ = this.c.get(☃);
         return ☃.a() == 10 ? (dn)☃ : new dn();
      } else {
         return new dn();
      }
   }

   public int[] c(int var1) {
      if (☃ >= 0 && ☃ < this.c.size()) {
         eb ☃ = this.c.get(☃);
         return ☃.a() == 11 ? ((ds)☃).c() : new int[0];
      } else {
         return new int[0];
      }
   }

   public double d(int var1) {
      if (☃ >= 0 && ☃ < this.c.size()) {
         eb ☃ = this.c.get(☃);
         return ☃.a() == 6 ? ((dp)☃).g() : 0.0;
      } else {
         return 0.0;
      }
   }

   public float e(int var1) {
      if (☃ >= 0 && ☃ < this.c.size()) {
         eb ☃ = this.c.get(☃);
         return ☃.a() == 5 ? ((dr)☃).h() : 0.0F;
      } else {
         return 0.0F;
      }
   }

   public String f(int var1) {
      if (☃ >= 0 && ☃ < this.c.size()) {
         eb ☃ = this.c.get(☃);
         return ☃.a() == 8 ? ☃.a_() : ☃.toString();
      } else {
         return "";
      }
   }

   public eb g(int var1) {
      return (eb)(☃ >= 0 && ☃ < this.c.size() ? this.c.get(☃) : new dq());
   }

   public int c() {
      return this.c.size();
   }

   @Override
   public eb b() {
      du ☃ = new du();
      ☃.d = this.d;

      for (eb ☃x : this.c) {
         eb ☃xx = ☃x.b();
         ☃.c.add(☃xx);
      }

      return ☃;
   }

   @Override
   public boolean equals(Object var1) {
      if (super.equals(☃)) {
         du ☃ = (du)☃;
         if (this.d == ☃.d) {
            return this.c.equals(☃.c);
         }
      }

      return false;
   }

   @Override
   public int hashCode() {
      return super.hashCode() ^ this.c.hashCode();
   }

   public int f() {
      return this.d;
   }
}
