import com.google.common.base.Charsets;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufAllocator;
import io.netty.buffer.ByteBufInputStream;
import io.netty.buffer.ByteBufOutputStream;
import io.netty.buffer.ByteBufProcessor;
import io.netty.handler.codec.DecoderException;
import io.netty.handler.codec.EncoderException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.channels.GatheringByteChannel;
import java.nio.channels.ScatteringByteChannel;
import java.nio.charset.Charset;
import java.util.UUID;

public class em extends ByteBuf {
   private final ByteBuf a;

   public em(ByteBuf var1) {
      this.a = ☃;
   }

   public static int a(int var0) {
      for (int ☃ = 1; ☃ < 5; ☃++) {
         if ((☃ & -1 << ☃ * 7) == 0) {
            return ☃;
         }
      }

      return 5;
   }

   public void a(byte[] var1) {
      this.b(☃.length);
      this.writeBytes(☃);
   }

   public byte[] a() {
      byte[] ☃ = new byte[this.e()];
      this.readBytes(☃);
      return ☃;
   }

   public cj c() {
      return cj.a(this.readLong());
   }

   public void a(cj var1) {
      this.writeLong(☃.g());
   }

   public eu d() throws IOException {
      return eu.a.a(this.c(32767));
   }

   public void a(eu var1) throws IOException {
      this.a(eu.a.a(☃));
   }

   public <T extends Enum<T>> T a(Class<T> var1) {
      return ☃.getEnumConstants()[this.e()];
   }

   public void a(Enum<?> var1) {
      this.b(☃.ordinal());
   }

   public int e() {
      int ☃ = 0;
      int ☃x = 0;

      byte ☃xx;
      do {
         ☃xx = this.readByte();
         ☃ |= (☃xx & 127) << ☃x++ * 7;
         if (☃x > 5) {
            throw new RuntimeException("VarInt too big");
         }
      } while ((☃xx & 128) == 128);

      return ☃;
   }

   public long f() {
      long ☃ = 0L;
      int ☃x = 0;

      byte ☃xx;
      do {
         ☃xx = this.readByte();
         ☃ |= (long)(☃xx & 127) << ☃x++ * 7;
         if (☃x > 10) {
            throw new RuntimeException("VarLong too big");
         }
      } while ((☃xx & 128) == 128);

      return ☃;
   }

   public void a(UUID var1) {
      this.writeLong(☃.getMostSignificantBits());
      this.writeLong(☃.getLeastSignificantBits());
   }

   public UUID g() {
      return new UUID(this.readLong(), this.readLong());
   }

   public void b(int var1) {
      while ((☃ & -128) != 0) {
         this.writeByte(☃ & 127 | 128);
         ☃ >>>= 7;
      }

      this.writeByte(☃);
   }

   public void b(long var1) {
      while ((☃ & -128L) != 0L) {
         this.writeByte((int)(☃ & 127L) | 128);
         ☃ >>>= 7;
      }

      this.writeByte((int)☃);
   }

   public void a(dn var1) {
      if (☃ == null) {
         this.writeByte(0);
      } else {
         try {
            dx.a(☃, new ByteBufOutputStream(this));
         } catch (IOException var3) {
            throw new EncoderException(var3);
         }
      }
   }

   public dn h() throws IOException {
      int ☃ = this.readerIndex();
      byte ☃x = this.readByte();
      if (☃x == 0) {
         return null;
      } else {
         this.readerIndex(☃);
         return dx.a(new ByteBufInputStream(this), new dw(2097152L));
      }
   }

   public void a(zx var1) {
      if (☃ == null) {
         this.writeShort(-1);
      } else {
         this.writeShort(zw.b(☃.b()));
         this.writeByte(☃.b);
         this.writeShort(☃.i());
         dn ☃ = null;
         if (☃.b().m() || ☃.b().p()) {
            ☃ = ☃.o();
         }

         this.a(☃);
      }
   }

   public zx i() throws IOException {
      zx ☃ = null;
      int ☃x = this.readShort();
      if (☃x >= 0) {
         int ☃xx = this.readByte();
         int ☃xxx = this.readShort();
         ☃ = new zx(zw.b(☃x), ☃xx, ☃xxx);
         ☃.d(this.h());
      }

      return ☃;
   }

   public String c(int var1) {
      int ☃ = this.e();
      if (☃ > ☃ * 4) {
         throw new DecoderException("The received encoded string buffer length is longer than maximum allowed (" + ☃ + " > " + ☃ * 4 + ")");
      } else if (☃ < 0) {
         throw new DecoderException("The received encoded string buffer length is less than zero! Weird string!");
      } else {
         String ☃x = new String(this.readBytes(☃).array(), Charsets.UTF_8);
         if (☃x.length() > ☃) {
            throw new DecoderException("The received string length is longer than maximum allowed (" + ☃ + " > " + ☃ + ")");
         } else {
            return ☃x;
         }
      }
   }

   public em a(String var1) {
      byte[] ☃ = ☃.getBytes(Charsets.UTF_8);
      if (☃.length > 32767) {
         throw new EncoderException("String too big (was " + ☃.length() + " bytes encoded, max " + 32767 + ")");
      } else {
         this.b(☃.length);
         this.writeBytes(☃);
         return this;
      }
   }

   public int capacity() {
      return this.a.capacity();
   }

   public ByteBuf capacity(int var1) {
      return this.a.capacity(☃);
   }

   public int maxCapacity() {
      return this.a.maxCapacity();
   }

   public ByteBufAllocator alloc() {
      return this.a.alloc();
   }

   public ByteOrder order() {
      return this.a.order();
   }

   public ByteBuf order(ByteOrder var1) {
      return this.a.order(☃);
   }

   public ByteBuf unwrap() {
      return this.a.unwrap();
   }

   public boolean isDirect() {
      return this.a.isDirect();
   }

   public int readerIndex() {
      return this.a.readerIndex();
   }

   public ByteBuf readerIndex(int var1) {
      return this.a.readerIndex(☃);
   }

   public int writerIndex() {
      return this.a.writerIndex();
   }

   public ByteBuf writerIndex(int var1) {
      return this.a.writerIndex(☃);
   }

   public ByteBuf setIndex(int var1, int var2) {
      return this.a.setIndex(☃, ☃);
   }

   public int readableBytes() {
      return this.a.readableBytes();
   }

   public int writableBytes() {
      return this.a.writableBytes();
   }

   public int maxWritableBytes() {
      return this.a.maxWritableBytes();
   }

   public boolean isReadable() {
      return this.a.isReadable();
   }

   public boolean isReadable(int var1) {
      return this.a.isReadable(☃);
   }

   public boolean isWritable() {
      return this.a.isWritable();
   }

   public boolean isWritable(int var1) {
      return this.a.isWritable(☃);
   }

   public ByteBuf clear() {
      return this.a.clear();
   }

   public ByteBuf markReaderIndex() {
      return this.a.markReaderIndex();
   }

   public ByteBuf resetReaderIndex() {
      return this.a.resetReaderIndex();
   }

   public ByteBuf markWriterIndex() {
      return this.a.markWriterIndex();
   }

   public ByteBuf resetWriterIndex() {
      return this.a.resetWriterIndex();
   }

   public ByteBuf discardReadBytes() {
      return this.a.discardReadBytes();
   }

   public ByteBuf discardSomeReadBytes() {
      return this.a.discardSomeReadBytes();
   }

   public ByteBuf ensureWritable(int var1) {
      return this.a.ensureWritable(☃);
   }

   public int ensureWritable(int var1, boolean var2) {
      return this.a.ensureWritable(☃, ☃);
   }

   public boolean getBoolean(int var1) {
      return this.a.getBoolean(☃);
   }

   public byte getByte(int var1) {
      return this.a.getByte(☃);
   }

   public short getUnsignedByte(int var1) {
      return this.a.getUnsignedByte(☃);
   }

   public short getShort(int var1) {
      return this.a.getShort(☃);
   }

   public int getUnsignedShort(int var1) {
      return this.a.getUnsignedShort(☃);
   }

   public int getMedium(int var1) {
      return this.a.getMedium(☃);
   }

   public int getUnsignedMedium(int var1) {
      return this.a.getUnsignedMedium(☃);
   }

   public int getInt(int var1) {
      return this.a.getInt(☃);
   }

   public long getUnsignedInt(int var1) {
      return this.a.getUnsignedInt(☃);
   }

   public long getLong(int var1) {
      return this.a.getLong(☃);
   }

   public char getChar(int var1) {
      return this.a.getChar(☃);
   }

   public float getFloat(int var1) {
      return this.a.getFloat(☃);
   }

   public double getDouble(int var1) {
      return this.a.getDouble(☃);
   }

   public ByteBuf getBytes(int var1, ByteBuf var2) {
      return this.a.getBytes(☃, ☃);
   }

   public ByteBuf getBytes(int var1, ByteBuf var2, int var3) {
      return this.a.getBytes(☃, ☃, ☃);
   }

   public ByteBuf getBytes(int var1, ByteBuf var2, int var3, int var4) {
      return this.a.getBytes(☃, ☃, ☃, ☃);
   }

   public ByteBuf getBytes(int var1, byte[] var2) {
      return this.a.getBytes(☃, ☃);
   }

   public ByteBuf getBytes(int var1, byte[] var2, int var3, int var4) {
      return this.a.getBytes(☃, ☃, ☃, ☃);
   }

   public ByteBuf getBytes(int var1, ByteBuffer var2) {
      return this.a.getBytes(☃, ☃);
   }

   public ByteBuf getBytes(int var1, OutputStream var2, int var3) throws IOException {
      return this.a.getBytes(☃, ☃, ☃);
   }

   public int getBytes(int var1, GatheringByteChannel var2, int var3) throws IOException {
      return this.a.getBytes(☃, ☃, ☃);
   }

   public ByteBuf setBoolean(int var1, boolean var2) {
      return this.a.setBoolean(☃, ☃);
   }

   public ByteBuf setByte(int var1, int var2) {
      return this.a.setByte(☃, ☃);
   }

   public ByteBuf setShort(int var1, int var2) {
      return this.a.setShort(☃, ☃);
   }

   public ByteBuf setMedium(int var1, int var2) {
      return this.a.setMedium(☃, ☃);
   }

   public ByteBuf setInt(int var1, int var2) {
      return this.a.setInt(☃, ☃);
   }

   public ByteBuf setLong(int var1, long var2) {
      return this.a.setLong(☃, ☃);
   }

   public ByteBuf setChar(int var1, int var2) {
      return this.a.setChar(☃, ☃);
   }

   public ByteBuf setFloat(int var1, float var2) {
      return this.a.setFloat(☃, ☃);
   }

   public ByteBuf setDouble(int var1, double var2) {
      return this.a.setDouble(☃, ☃);
   }

   public ByteBuf setBytes(int var1, ByteBuf var2) {
      return this.a.setBytes(☃, ☃);
   }

   public ByteBuf setBytes(int var1, ByteBuf var2, int var3) {
      return this.a.setBytes(☃, ☃, ☃);
   }

   public ByteBuf setBytes(int var1, ByteBuf var2, int var3, int var4) {
      return this.a.setBytes(☃, ☃, ☃, ☃);
   }

   public ByteBuf setBytes(int var1, byte[] var2) {
      return this.a.setBytes(☃, ☃);
   }

   public ByteBuf setBytes(int var1, byte[] var2, int var3, int var4) {
      return this.a.setBytes(☃, ☃, ☃, ☃);
   }

   public ByteBuf setBytes(int var1, ByteBuffer var2) {
      return this.a.setBytes(☃, ☃);
   }

   public int setBytes(int var1, InputStream var2, int var3) throws IOException {
      return this.a.setBytes(☃, ☃, ☃);
   }

   public int setBytes(int var1, ScatteringByteChannel var2, int var3) throws IOException {
      return this.a.setBytes(☃, ☃, ☃);
   }

   public ByteBuf setZero(int var1, int var2) {
      return this.a.setZero(☃, ☃);
   }

   public boolean readBoolean() {
      return this.a.readBoolean();
   }

   public byte readByte() {
      return this.a.readByte();
   }

   public short readUnsignedByte() {
      return this.a.readUnsignedByte();
   }

   public short readShort() {
      return this.a.readShort();
   }

   public int readUnsignedShort() {
      return this.a.readUnsignedShort();
   }

   public int readMedium() {
      return this.a.readMedium();
   }

   public int readUnsignedMedium() {
      return this.a.readUnsignedMedium();
   }

   public int readInt() {
      return this.a.readInt();
   }

   public long readUnsignedInt() {
      return this.a.readUnsignedInt();
   }

   public long readLong() {
      return this.a.readLong();
   }

   public char readChar() {
      return this.a.readChar();
   }

   public float readFloat() {
      return this.a.readFloat();
   }

   public double readDouble() {
      return this.a.readDouble();
   }

   public ByteBuf readBytes(int var1) {
      return this.a.readBytes(☃);
   }

   public ByteBuf readSlice(int var1) {
      return this.a.readSlice(☃);
   }

   public ByteBuf readBytes(ByteBuf var1) {
      return this.a.readBytes(☃);
   }

   public ByteBuf readBytes(ByteBuf var1, int var2) {
      return this.a.readBytes(☃, ☃);
   }

   public ByteBuf readBytes(ByteBuf var1, int var2, int var3) {
      return this.a.readBytes(☃, ☃, ☃);
   }

   public ByteBuf readBytes(byte[] var1) {
      return this.a.readBytes(☃);
   }

   public ByteBuf readBytes(byte[] var1, int var2, int var3) {
      return this.a.readBytes(☃, ☃, ☃);
   }

   public ByteBuf readBytes(ByteBuffer var1) {
      return this.a.readBytes(☃);
   }

   public ByteBuf readBytes(OutputStream var1, int var2) throws IOException {
      return this.a.readBytes(☃, ☃);
   }

   public int readBytes(GatheringByteChannel var1, int var2) throws IOException {
      return this.a.readBytes(☃, ☃);
   }

   public ByteBuf skipBytes(int var1) {
      return this.a.skipBytes(☃);
   }

   public ByteBuf writeBoolean(boolean var1) {
      return this.a.writeBoolean(☃);
   }

   public ByteBuf writeByte(int var1) {
      return this.a.writeByte(☃);
   }

   public ByteBuf writeShort(int var1) {
      return this.a.writeShort(☃);
   }

   public ByteBuf writeMedium(int var1) {
      return this.a.writeMedium(☃);
   }

   public ByteBuf writeInt(int var1) {
      return this.a.writeInt(☃);
   }

   public ByteBuf writeLong(long var1) {
      return this.a.writeLong(☃);
   }

   public ByteBuf writeChar(int var1) {
      return this.a.writeChar(☃);
   }

   public ByteBuf writeFloat(float var1) {
      return this.a.writeFloat(☃);
   }

   public ByteBuf writeDouble(double var1) {
      return this.a.writeDouble(☃);
   }

   public ByteBuf writeBytes(ByteBuf var1) {
      return this.a.writeBytes(☃);
   }

   public ByteBuf writeBytes(ByteBuf var1, int var2) {
      return this.a.writeBytes(☃, ☃);
   }

   public ByteBuf writeBytes(ByteBuf var1, int var2, int var3) {
      return this.a.writeBytes(☃, ☃, ☃);
   }

   public ByteBuf writeBytes(byte[] var1) {
      return this.a.writeBytes(☃);
   }

   public ByteBuf writeBytes(byte[] var1, int var2, int var3) {
      return this.a.writeBytes(☃, ☃, ☃);
   }

   public ByteBuf writeBytes(ByteBuffer var1) {
      return this.a.writeBytes(☃);
   }

   public int writeBytes(InputStream var1, int var2) throws IOException {
      return this.a.writeBytes(☃, ☃);
   }

   public int writeBytes(ScatteringByteChannel var1, int var2) throws IOException {
      return this.a.writeBytes(☃, ☃);
   }

   public ByteBuf writeZero(int var1) {
      return this.a.writeZero(☃);
   }

   public int indexOf(int var1, int var2, byte var3) {
      return this.a.indexOf(☃, ☃, ☃);
   }

   public int bytesBefore(byte var1) {
      return this.a.bytesBefore(☃);
   }

   public int bytesBefore(int var1, byte var2) {
      return this.a.bytesBefore(☃, ☃);
   }

   public int bytesBefore(int var1, int var2, byte var3) {
      return this.a.bytesBefore(☃, ☃, ☃);
   }

   public int forEachByte(ByteBufProcessor var1) {
      return this.a.forEachByte(☃);
   }

   public int forEachByte(int var1, int var2, ByteBufProcessor var3) {
      return this.a.forEachByte(☃, ☃, ☃);
   }

   public int forEachByteDesc(ByteBufProcessor var1) {
      return this.a.forEachByteDesc(☃);
   }

   public int forEachByteDesc(int var1, int var2, ByteBufProcessor var3) {
      return this.a.forEachByteDesc(☃, ☃, ☃);
   }

   public ByteBuf copy() {
      return this.a.copy();
   }

   public ByteBuf copy(int var1, int var2) {
      return this.a.copy(☃, ☃);
   }

   public ByteBuf slice() {
      return this.a.slice();
   }

   public ByteBuf slice(int var1, int var2) {
      return this.a.slice(☃, ☃);
   }

   public ByteBuf duplicate() {
      return this.a.duplicate();
   }

   public int nioBufferCount() {
      return this.a.nioBufferCount();
   }

   public ByteBuffer nioBuffer() {
      return this.a.nioBuffer();
   }

   public ByteBuffer nioBuffer(int var1, int var2) {
      return this.a.nioBuffer(☃, ☃);
   }

   public ByteBuffer internalNioBuffer(int var1, int var2) {
      return this.a.internalNioBuffer(☃, ☃);
   }

   public ByteBuffer[] nioBuffers() {
      return this.a.nioBuffers();
   }

   public ByteBuffer[] nioBuffers(int var1, int var2) {
      return this.a.nioBuffers(☃, ☃);
   }

   public boolean hasArray() {
      return this.a.hasArray();
   }

   public byte[] array() {
      return this.a.array();
   }

   public int arrayOffset() {
      return this.a.arrayOffset();
   }

   public boolean hasMemoryAddress() {
      return this.a.hasMemoryAddress();
   }

   public long memoryAddress() {
      return this.a.memoryAddress();
   }

   public String toString(Charset var1) {
      return this.a.toString(☃);
   }

   public String toString(int var1, int var2, Charset var3) {
      return this.a.toString(☃, ☃, ☃);
   }

   public int hashCode() {
      return this.a.hashCode();
   }

   public boolean equals(Object var1) {
      return this.a.equals(☃);
   }

   public int compareTo(ByteBuf var1) {
      return this.a.compareTo(☃);
   }

   public String toString() {
      return this.a.toString();
   }

   public ByteBuf retain(int var1) {
      return this.a.retain(☃);
   }

   public ByteBuf retain() {
      return this.a.retain();
   }

   public int refCnt() {
      return this.a.refCnt();
   }

   public boolean release() {
      return this.a.release();
   }

   public boolean release(int var1) {
      return this.a.release(☃);
   }
}
