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
      this.a = snowman;
   }

   public static int a(int var0) {
      for (int snowman = 1; snowman < 5; snowman++) {
         if ((snowman & -1 << snowman * 7) == 0) {
            return snowman;
         }
      }

      return 5;
   }

   public void a(byte[] var1) {
      this.b(snowman.length);
      this.writeBytes(snowman);
   }

   public byte[] a() {
      byte[] snowman = new byte[this.e()];
      this.readBytes(snowman);
      return snowman;
   }

   public cj c() {
      return cj.a(this.readLong());
   }

   public void a(cj var1) {
      this.writeLong(snowman.g());
   }

   public eu d() throws IOException {
      return eu.a.a(this.c(32767));
   }

   public void a(eu var1) throws IOException {
      this.a(eu.a.a(snowman));
   }

   public <T extends Enum<T>> T a(Class<T> var1) {
      return snowman.getEnumConstants()[this.e()];
   }

   public void a(Enum<?> var1) {
      this.b(snowman.ordinal());
   }

   public int e() {
      int snowman = 0;
      int snowmanx = 0;

      byte snowmanxx;
      do {
         snowmanxx = this.readByte();
         snowman |= (snowmanxx & 127) << snowmanx++ * 7;
         if (snowmanx > 5) {
            throw new RuntimeException("VarInt too big");
         }
      } while ((snowmanxx & 128) == 128);

      return snowman;
   }

   public long f() {
      long snowman = 0L;
      int snowmanx = 0;

      byte snowmanxx;
      do {
         snowmanxx = this.readByte();
         snowman |= (long)(snowmanxx & 127) << snowmanx++ * 7;
         if (snowmanx > 10) {
            throw new RuntimeException("VarLong too big");
         }
      } while ((snowmanxx & 128) == 128);

      return snowman;
   }

   public void a(UUID var1) {
      this.writeLong(snowman.getMostSignificantBits());
      this.writeLong(snowman.getLeastSignificantBits());
   }

   public UUID g() {
      return new UUID(this.readLong(), this.readLong());
   }

   public void b(int var1) {
      while ((snowman & -128) != 0) {
         this.writeByte(snowman & 127 | 128);
         snowman >>>= 7;
      }

      this.writeByte(snowman);
   }

   public void b(long var1) {
      while ((snowman & -128L) != 0L) {
         this.writeByte((int)(snowman & 127L) | 128);
         snowman >>>= 7;
      }

      this.writeByte((int)snowman);
   }

   public void a(dn var1) {
      if (snowman == null) {
         this.writeByte(0);
      } else {
         try {
            dx.a(snowman, new ByteBufOutputStream(this));
         } catch (IOException var3) {
            throw new EncoderException(var3);
         }
      }
   }

   public dn h() throws IOException {
      int snowman = this.readerIndex();
      byte snowmanx = this.readByte();
      if (snowmanx == 0) {
         return null;
      } else {
         this.readerIndex(snowman);
         return dx.a(new ByteBufInputStream(this), new dw(2097152L));
      }
   }

   public void a(zx var1) {
      if (snowman == null) {
         this.writeShort(-1);
      } else {
         this.writeShort(zw.b(snowman.b()));
         this.writeByte(snowman.b);
         this.writeShort(snowman.i());
         dn snowman = null;
         if (snowman.b().m() || snowman.b().p()) {
            snowman = snowman.o();
         }

         this.a(snowman);
      }
   }

   public zx i() throws IOException {
      zx snowman = null;
      int snowmanx = this.readShort();
      if (snowmanx >= 0) {
         int snowmanxx = this.readByte();
         int snowmanxxx = this.readShort();
         snowman = new zx(zw.b(snowmanx), snowmanxx, snowmanxxx);
         snowman.d(this.h());
      }

      return snowman;
   }

   public String c(int var1) {
      int snowman = this.e();
      if (snowman > snowman * 4) {
         throw new DecoderException("The received encoded string buffer length is longer than maximum allowed (" + snowman + " > " + snowman * 4 + ")");
      } else if (snowman < 0) {
         throw new DecoderException("The received encoded string buffer length is less than zero! Weird string!");
      } else {
         String snowmanx = new String(this.readBytes(snowman).array(), Charsets.UTF_8);
         if (snowmanx.length() > snowman) {
            throw new DecoderException("The received string length is longer than maximum allowed (" + snowman + " > " + snowman + ")");
         } else {
            return snowmanx;
         }
      }
   }

   public em a(String var1) {
      byte[] snowman = snowman.getBytes(Charsets.UTF_8);
      if (snowman.length > 32767) {
         throw new EncoderException("String too big (was " + snowman.length() + " bytes encoded, max " + 32767 + ")");
      } else {
         this.b(snowman.length);
         this.writeBytes(snowman);
         return this;
      }
   }

   public int capacity() {
      return this.a.capacity();
   }

   public ByteBuf capacity(int var1) {
      return this.a.capacity(snowman);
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
      return this.a.order(snowman);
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
      return this.a.readerIndex(snowman);
   }

   public int writerIndex() {
      return this.a.writerIndex();
   }

   public ByteBuf writerIndex(int var1) {
      return this.a.writerIndex(snowman);
   }

   public ByteBuf setIndex(int var1, int var2) {
      return this.a.setIndex(snowman, snowman);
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
      return this.a.isReadable(snowman);
   }

   public boolean isWritable() {
      return this.a.isWritable();
   }

   public boolean isWritable(int var1) {
      return this.a.isWritable(snowman);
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
      return this.a.ensureWritable(snowman);
   }

   public int ensureWritable(int var1, boolean var2) {
      return this.a.ensureWritable(snowman, snowman);
   }

   public boolean getBoolean(int var1) {
      return this.a.getBoolean(snowman);
   }

   public byte getByte(int var1) {
      return this.a.getByte(snowman);
   }

   public short getUnsignedByte(int var1) {
      return this.a.getUnsignedByte(snowman);
   }

   public short getShort(int var1) {
      return this.a.getShort(snowman);
   }

   public int getUnsignedShort(int var1) {
      return this.a.getUnsignedShort(snowman);
   }

   public int getMedium(int var1) {
      return this.a.getMedium(snowman);
   }

   public int getUnsignedMedium(int var1) {
      return this.a.getUnsignedMedium(snowman);
   }

   public int getInt(int var1) {
      return this.a.getInt(snowman);
   }

   public long getUnsignedInt(int var1) {
      return this.a.getUnsignedInt(snowman);
   }

   public long getLong(int var1) {
      return this.a.getLong(snowman);
   }

   public char getChar(int var1) {
      return this.a.getChar(snowman);
   }

   public float getFloat(int var1) {
      return this.a.getFloat(snowman);
   }

   public double getDouble(int var1) {
      return this.a.getDouble(snowman);
   }

   public ByteBuf getBytes(int var1, ByteBuf var2) {
      return this.a.getBytes(snowman, snowman);
   }

   public ByteBuf getBytes(int var1, ByteBuf var2, int var3) {
      return this.a.getBytes(snowman, snowman, snowman);
   }

   public ByteBuf getBytes(int var1, ByteBuf var2, int var3, int var4) {
      return this.a.getBytes(snowman, snowman, snowman, snowman);
   }

   public ByteBuf getBytes(int var1, byte[] var2) {
      return this.a.getBytes(snowman, snowman);
   }

   public ByteBuf getBytes(int var1, byte[] var2, int var3, int var4) {
      return this.a.getBytes(snowman, snowman, snowman, snowman);
   }

   public ByteBuf getBytes(int var1, ByteBuffer var2) {
      return this.a.getBytes(snowman, snowman);
   }

   public ByteBuf getBytes(int var1, OutputStream var2, int var3) throws IOException {
      return this.a.getBytes(snowman, snowman, snowman);
   }

   public int getBytes(int var1, GatheringByteChannel var2, int var3) throws IOException {
      return this.a.getBytes(snowman, snowman, snowman);
   }

   public ByteBuf setBoolean(int var1, boolean var2) {
      return this.a.setBoolean(snowman, snowman);
   }

   public ByteBuf setByte(int var1, int var2) {
      return this.a.setByte(snowman, snowman);
   }

   public ByteBuf setShort(int var1, int var2) {
      return this.a.setShort(snowman, snowman);
   }

   public ByteBuf setMedium(int var1, int var2) {
      return this.a.setMedium(snowman, snowman);
   }

   public ByteBuf setInt(int var1, int var2) {
      return this.a.setInt(snowman, snowman);
   }

   public ByteBuf setLong(int var1, long var2) {
      return this.a.setLong(snowman, snowman);
   }

   public ByteBuf setChar(int var1, int var2) {
      return this.a.setChar(snowman, snowman);
   }

   public ByteBuf setFloat(int var1, float var2) {
      return this.a.setFloat(snowman, snowman);
   }

   public ByteBuf setDouble(int var1, double var2) {
      return this.a.setDouble(snowman, snowman);
   }

   public ByteBuf setBytes(int var1, ByteBuf var2) {
      return this.a.setBytes(snowman, snowman);
   }

   public ByteBuf setBytes(int var1, ByteBuf var2, int var3) {
      return this.a.setBytes(snowman, snowman, snowman);
   }

   public ByteBuf setBytes(int var1, ByteBuf var2, int var3, int var4) {
      return this.a.setBytes(snowman, snowman, snowman, snowman);
   }

   public ByteBuf setBytes(int var1, byte[] var2) {
      return this.a.setBytes(snowman, snowman);
   }

   public ByteBuf setBytes(int var1, byte[] var2, int var3, int var4) {
      return this.a.setBytes(snowman, snowman, snowman, snowman);
   }

   public ByteBuf setBytes(int var1, ByteBuffer var2) {
      return this.a.setBytes(snowman, snowman);
   }

   public int setBytes(int var1, InputStream var2, int var3) throws IOException {
      return this.a.setBytes(snowman, snowman, snowman);
   }

   public int setBytes(int var1, ScatteringByteChannel var2, int var3) throws IOException {
      return this.a.setBytes(snowman, snowman, snowman);
   }

   public ByteBuf setZero(int var1, int var2) {
      return this.a.setZero(snowman, snowman);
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
      return this.a.readBytes(snowman);
   }

   public ByteBuf readSlice(int var1) {
      return this.a.readSlice(snowman);
   }

   public ByteBuf readBytes(ByteBuf var1) {
      return this.a.readBytes(snowman);
   }

   public ByteBuf readBytes(ByteBuf var1, int var2) {
      return this.a.readBytes(snowman, snowman);
   }

   public ByteBuf readBytes(ByteBuf var1, int var2, int var3) {
      return this.a.readBytes(snowman, snowman, snowman);
   }

   public ByteBuf readBytes(byte[] var1) {
      return this.a.readBytes(snowman);
   }

   public ByteBuf readBytes(byte[] var1, int var2, int var3) {
      return this.a.readBytes(snowman, snowman, snowman);
   }

   public ByteBuf readBytes(ByteBuffer var1) {
      return this.a.readBytes(snowman);
   }

   public ByteBuf readBytes(OutputStream var1, int var2) throws IOException {
      return this.a.readBytes(snowman, snowman);
   }

   public int readBytes(GatheringByteChannel var1, int var2) throws IOException {
      return this.a.readBytes(snowman, snowman);
   }

   public ByteBuf skipBytes(int var1) {
      return this.a.skipBytes(snowman);
   }

   public ByteBuf writeBoolean(boolean var1) {
      return this.a.writeBoolean(snowman);
   }

   public ByteBuf writeByte(int var1) {
      return this.a.writeByte(snowman);
   }

   public ByteBuf writeShort(int var1) {
      return this.a.writeShort(snowman);
   }

   public ByteBuf writeMedium(int var1) {
      return this.a.writeMedium(snowman);
   }

   public ByteBuf writeInt(int var1) {
      return this.a.writeInt(snowman);
   }

   public ByteBuf writeLong(long var1) {
      return this.a.writeLong(snowman);
   }

   public ByteBuf writeChar(int var1) {
      return this.a.writeChar(snowman);
   }

   public ByteBuf writeFloat(float var1) {
      return this.a.writeFloat(snowman);
   }

   public ByteBuf writeDouble(double var1) {
      return this.a.writeDouble(snowman);
   }

   public ByteBuf writeBytes(ByteBuf var1) {
      return this.a.writeBytes(snowman);
   }

   public ByteBuf writeBytes(ByteBuf var1, int var2) {
      return this.a.writeBytes(snowman, snowman);
   }

   public ByteBuf writeBytes(ByteBuf var1, int var2, int var3) {
      return this.a.writeBytes(snowman, snowman, snowman);
   }

   public ByteBuf writeBytes(byte[] var1) {
      return this.a.writeBytes(snowman);
   }

   public ByteBuf writeBytes(byte[] var1, int var2, int var3) {
      return this.a.writeBytes(snowman, snowman, snowman);
   }

   public ByteBuf writeBytes(ByteBuffer var1) {
      return this.a.writeBytes(snowman);
   }

   public int writeBytes(InputStream var1, int var2) throws IOException {
      return this.a.writeBytes(snowman, snowman);
   }

   public int writeBytes(ScatteringByteChannel var1, int var2) throws IOException {
      return this.a.writeBytes(snowman, snowman);
   }

   public ByteBuf writeZero(int var1) {
      return this.a.writeZero(snowman);
   }

   public int indexOf(int var1, int var2, byte var3) {
      return this.a.indexOf(snowman, snowman, snowman);
   }

   public int bytesBefore(byte var1) {
      return this.a.bytesBefore(snowman);
   }

   public int bytesBefore(int var1, byte var2) {
      return this.a.bytesBefore(snowman, snowman);
   }

   public int bytesBefore(int var1, int var2, byte var3) {
      return this.a.bytesBefore(snowman, snowman, snowman);
   }

   public int forEachByte(ByteBufProcessor var1) {
      return this.a.forEachByte(snowman);
   }

   public int forEachByte(int var1, int var2, ByteBufProcessor var3) {
      return this.a.forEachByte(snowman, snowman, snowman);
   }

   public int forEachByteDesc(ByteBufProcessor var1) {
      return this.a.forEachByteDesc(snowman);
   }

   public int forEachByteDesc(int var1, int var2, ByteBufProcessor var3) {
      return this.a.forEachByteDesc(snowman, snowman, snowman);
   }

   public ByteBuf copy() {
      return this.a.copy();
   }

   public ByteBuf copy(int var1, int var2) {
      return this.a.copy(snowman, snowman);
   }

   public ByteBuf slice() {
      return this.a.slice();
   }

   public ByteBuf slice(int var1, int var2) {
      return this.a.slice(snowman, snowman);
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
      return this.a.nioBuffer(snowman, snowman);
   }

   public ByteBuffer internalNioBuffer(int var1, int var2) {
      return this.a.internalNioBuffer(snowman, snowman);
   }

   public ByteBuffer[] nioBuffers() {
      return this.a.nioBuffers();
   }

   public ByteBuffer[] nioBuffers(int var1, int var2) {
      return this.a.nioBuffers(snowman, snowman);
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
      return this.a.toString(snowman);
   }

   public String toString(int var1, int var2, Charset var3) {
      return this.a.toString(snowman, snowman, snowman);
   }

   public int hashCode() {
      return this.a.hashCode();
   }

   public boolean equals(Object var1) {
      return this.a.equals(snowman);
   }

   public int compareTo(ByteBuf var1) {
      return this.a.compareTo(snowman);
   }

   public String toString() {
      return this.a.toString();
   }

   public ByteBuf retain(int var1) {
      return this.a.retain(snowman);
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
      return this.a.release(snowman);
   }
}
