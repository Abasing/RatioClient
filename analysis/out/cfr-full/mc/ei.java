/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.netty.buffer.ByteBuf
 *  io.netty.buffer.Unpooled
 *  io.netty.channel.ChannelHandlerContext
 *  io.netty.handler.codec.ByteToMessageDecoder
 *  io.netty.handler.codec.DecoderException
 */
import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.ByteToMessageDecoder;
import io.netty.handler.codec.DecoderException;
import java.util.List;
import java.util.zip.Inflater;

public class ei
extends ByteToMessageDecoder {
    private final Inflater a;
    private int b;

    public ei(int n2) {
        this.b = n2;
        this.a = new Inflater();
    }

    protected void decode(ChannelHandlerContext channelHandlerContext, ByteBuf byteBuf, List<Object> list) throws Exception {
        if (byteBuf.readableBytes() == 0) {
            return;
        }
        em em2 = new em(byteBuf);
        int cfr_renamed_0 = em2.e();
        if (cfr_renamed_0 == 0) {
            list.add(em2.readBytes(em2.readableBytes()));
        } else {
            if (cfr_renamed_0 < this.b) {
                throw new DecoderException("Badly compressed packet - size of " + cfr_renamed_0 + " is below server threshold of " + this.b);
            }
            if (cfr_renamed_0 > 0x200000) {
                throw new DecoderException("Badly compressed packet - size of " + cfr_renamed_0 + " is larger than protocol maximum of " + 0x200000);
            }
            byte[] byArray = new byte[em2.readableBytes()];
            em2.readBytes(byArray);
            this.a.setInput(byArray);
            cfr_renamed_1 = new byte[cfr_renamed_0];
            this.a.inflate(cfr_renamed_1);
            list.add(Unpooled.wrappedBuffer((byte[])cfr_renamed_1));
            this.a.reset();
        }
    }

    public void a(int n2) {
        this.b = n2;
    }
}

