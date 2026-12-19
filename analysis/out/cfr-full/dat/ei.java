/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.netty.buffer.ByteBuf
 *  io.netty.channel.ChannelHandlerContext
 *  io.netty.handler.codec.ByteToMessageDecoder
 *  io.netty.handler.codec.DecoderException
 */
import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.ByteToMessageDecoder;
import io.netty.handler.codec.DecoderException;
import java.util.List;
import java.util.zip.Inflater;
import net.badlion.clientcommon.util.bt;

public class ei
extends ByteToMessageDecoder {
    private final Inflater a;
    private int b;
    private byte[] buffer = new byte[0];

    public ei(int n2) {
        this.b = n2;
        this.a = new Inflater();
    }

    protected void decode(ChannelHandlerContext channelHandlerContext, ByteBuf byteBuf, List<Object> list) {
        if (byteBuf.readableBytes() != 0) {
            int n2 = bt.b(byteBuf);
            if (n2 == 0) {
                list.add(byteBuf.slice().retain());
                byteBuf.readerIndex(byteBuf.writerIndex());
            } else {
                Object object;
                if (n2 < this.b) {
                    throw new DecoderException("Badly compressed packet - size of " + n2 + " is below server threshold of " + this.b);
                }
                if (n2 > 0x200000) {
                    throw new DecoderException("Badly compressed packet - size of " + n2 + " is larger than protocol maximum of " + 0x200000);
                }
                int n3 = byteBuf.readableBytes();
                if (byteBuf.hasArray()) {
                    this.a.setInput(byteBuf.array(), byteBuf.arrayOffset() + byteBuf.readerIndex(), n3);
                    byteBuf.skipBytes(n3);
                } else {
                    object = this.buffer;
                    if (((byte[])object).length < n3) {
                        this.buffer = object = new byte[n3];
                    }
                    byteBuf.readBytes(object, 0, n3);
                    this.a.setInput((byte[])object, 0, n3);
                }
                object = channelHandlerContext.alloc().buffer(n2);
                int n4 = this.a.inflate(object.array(), object.arrayOffset(), n2);
                object.writerIndex(n4);
                list.add(object);
                this.a.reset();
            }
        }
    }

    public void a(int n2) {
        this.b = n2;
    }
}

