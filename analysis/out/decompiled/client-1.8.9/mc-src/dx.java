import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.DataInput;
import java.io.DataInputStream;
import java.io.DataOutput;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;

public class dx {
   public static dn a(InputStream var0) throws IOException {
      DataInputStream ☃ = new DataInputStream(new BufferedInputStream(new GZIPInputStream(☃)));

      dn var2;
      try {
         var2 = a(☃, dw.a);
      } finally {
         ☃.close();
      }

      return var2;
   }

   public static void a(dn var0, OutputStream var1) throws IOException {
      DataOutputStream ☃ = new DataOutputStream(new BufferedOutputStream(new GZIPOutputStream(☃)));

      try {
         a(☃, (DataOutput)☃);
      } finally {
         ☃.close();
      }
   }

   public static void a(dn var0, File var1) throws IOException {
      File ☃ = new File(☃.getAbsolutePath() + "_tmp");
      if (☃.exists()) {
         ☃.delete();
      }

      b(☃, ☃);
      if (☃.exists()) {
         ☃.delete();
      }

      if (☃.exists()) {
         throw new IOException("Failed to delete " + ☃);
      } else {
         ☃.renameTo(☃);
      }
   }

   public static void b(dn var0, File var1) throws IOException {
      DataOutputStream ☃ = new DataOutputStream(new FileOutputStream(☃));

      try {
         a(☃, (DataOutput)☃);
      } finally {
         ☃.close();
      }
   }

   public static dn a(File var0) throws IOException {
      if (!☃.exists()) {
         return null;
      } else {
         DataInputStream ☃ = new DataInputStream(new FileInputStream(☃));

         dn var2;
         try {
            var2 = a(☃, dw.a);
         } finally {
            ☃.close();
         }

         return var2;
      }
   }

   public static dn a(DataInputStream var0) throws IOException {
      return a(☃, dw.a);
   }

   public static dn a(DataInput var0, dw var1) throws IOException {
      eb ☃ = a(☃, 0, ☃);
      if (☃ instanceof dn) {
         return (dn)☃;
      } else {
         throw new IOException("Root tag must be a named compound tag");
      }
   }

   public static void a(dn var0, DataOutput var1) throws IOException {
      a((eb)☃, ☃);
   }

   private static void a(eb var0, DataOutput var1) throws IOException {
      ☃.writeByte(☃.a());
      if (☃.a() != 0) {
         ☃.writeUTF("");
         ☃.a(☃);
      }
   }

   private static eb a(DataInput var0, int var1, dw var2) throws IOException {
      byte ☃ = ☃.readByte();
      if (☃ == 0) {
         return new dq();
      } else {
         ☃.readUTF();
         eb ☃x = eb.a(☃);

         try {
            ☃x.a(☃, ☃, ☃);
            return ☃x;
         } catch (IOException var8) {
            b ☃xx = b.a(var8, "Loading NBT data");
            c ☃xxx = ☃xx.a("NBT Tag");
            ☃xxx.a("Tag name", "[UNNAMED TAG]");
            ☃xxx.a("Tag type", ☃);
            throw new e(☃xx);
         }
      }
   }
}
