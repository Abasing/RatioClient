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
      DataInputStream snowman = new DataInputStream(new BufferedInputStream(new GZIPInputStream(snowman)));

      dn var2;
      try {
         var2 = a(snowman, dw.a);
      } finally {
         snowman.close();
      }

      return var2;
   }

   public static void a(dn var0, OutputStream var1) throws IOException {
      DataOutputStream snowman = new DataOutputStream(new BufferedOutputStream(new GZIPOutputStream(snowman)));

      try {
         a(snowman, (DataOutput)snowman);
      } finally {
         snowman.close();
      }
   }

   public static void a(dn var0, File var1) throws IOException {
      File snowman = new File(snowman.getAbsolutePath() + "_tmp");
      if (snowman.exists()) {
         snowman.delete();
      }

      b(snowman, snowman);
      if (snowman.exists()) {
         snowman.delete();
      }

      if (snowman.exists()) {
         throw new IOException("Failed to delete " + snowman);
      } else {
         snowman.renameTo(snowman);
      }
   }

   public static void b(dn var0, File var1) throws IOException {
      DataOutputStream snowman = new DataOutputStream(new FileOutputStream(snowman));

      try {
         a(snowman, (DataOutput)snowman);
      } finally {
         snowman.close();
      }
   }

   public static dn a(File var0) throws IOException {
      if (!snowman.exists()) {
         return null;
      } else {
         DataInputStream snowman = new DataInputStream(new FileInputStream(snowman));

         dn var2;
         try {
            var2 = a(snowman, dw.a);
         } finally {
            snowman.close();
         }

         return var2;
      }
   }

   public static dn a(DataInputStream var0) throws IOException {
      return a(snowman, dw.a);
   }

   public static dn a(DataInput var0, dw var1) throws IOException {
      eb snowman = a(snowman, 0, snowman);
      if (snowman instanceof dn) {
         return (dn)snowman;
      } else {
         throw new IOException("Root tag must be a named compound tag");
      }
   }

   public static void a(dn var0, DataOutput var1) throws IOException {
      a((eb)snowman, snowman);
   }

   private static void a(eb var0, DataOutput var1) throws IOException {
      snowman.writeByte(snowman.a());
      if (snowman.a() != 0) {
         snowman.writeUTF("");
         snowman.a(snowman);
      }
   }

   private static eb a(DataInput var0, int var1, dw var2) throws IOException {
      byte snowman = snowman.readByte();
      if (snowman == 0) {
         return new dq();
      } else {
         snowman.readUTF();
         eb snowmanx = eb.a(snowman);

         try {
            snowmanx.a(snowman, snowman, snowman);
            return snowmanx;
         } catch (IOException var8) {
            b snowmanxx = b.a(var8, "Loading NBT data");
            c snowmanxxx = snowmanxx.a("NBT Tag");
            snowmanxxx.a("Tag name", "[UNNAMED TAG]");
            snowmanxxx.a("Tag type", snowman);
            throw new e(snowmanxx);
         }
      }
   }
}
