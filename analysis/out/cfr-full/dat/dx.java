/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  c
 *  dq
 *  dw
 *  e
 *  eb
 */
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
    public static dn a(InputStream inputStream) {
        dn dn2;
        try (DataInputStream dataInputStream = new DataInputStream(new BufferedInputStream(new GZIPInputStream(inputStream)));){
            dn2 = dx.a(dataInputStream, new dw(0x6400000L));
        }
        return dn2;
    }

    public static void a(dn dn2, OutputStream outputStream) {
        try (DataOutputStream dataOutputStream = new DataOutputStream(new BufferedOutputStream(new GZIPOutputStream(outputStream)));){
            dx.a(dn2, (DataOutput)dataOutputStream);
        }
    }

    public static void a(dn dn2, File file) {
        File file2 = new File(file.getAbsolutePath() + "_tmp");
        if (file2.exists()) {
            file2.delete();
        }
        dx.b(dn2, file2);
        if (file.exists()) {
            file.delete();
        }
        if (file.exists()) {
            throw new IOException("Failed to delete " + file);
        }
        file2.renameTo(file);
    }

    public static void b(dn dn2, File file) {
        try (DataOutputStream dataOutputStream = new DataOutputStream(new FileOutputStream(file));){
            dx.a(dn2, (DataOutput)dataOutputStream);
        }
    }

    public static dn a(File file) {
        dn dn2;
        if (!file.exists()) {
            return null;
        }
        try (DataInputStream dataInputStream = new DataInputStream(new FileInputStream(file));){
            dn2 = dx.a(dataInputStream, new dw(0x6400000L));
        }
        return dn2;
    }

    public static dn a(DataInputStream dataInputStream) {
        return dx.a(dataInputStream, new dw(0x6400000L));
    }

    public static dn a(DataInput dataInput, dw dw2) {
        eb eb2 = dx.a(dataInput, 0, dw2);
        if (eb2 instanceof dn) {
            return (dn)eb2;
        }
        throw new IOException("Root tag must be a named compound tag");
    }

    public static void a(dn dn2, DataOutput dataOutput) {
        dx.a((eb)dn2, dataOutput);
    }

    private static void a(eb eb2, DataOutput dataOutput) {
        dataOutput.writeByte(eb2.a());
        if (eb2.a() != 0) {
            dataOutput.writeUTF("");
            eb2.a(dataOutput);
        }
    }

    private static eb a(DataInput dataInput, int n2, dw dw2) {
        byte by2 = dataInput.readByte();
        if (by2 == 0) {
            return new dq();
        }
        dataInput.readUTF();
        eb eb2 = eb.a((byte)by2);
        try {
            eb2.a(dataInput, n2, dw2);
            return eb2;
        }
        catch (IOException iOException) {
            b b2 = b.a(iOException, "Loading NBT data");
            c c2 = b2.a("NBT Tag");
            c2.a("Tag name", (Object)"[UNNAMED TAG]");
            c2.a("Tag type", (Object)by2);
            throw new e(b2);
        }
    }
}

