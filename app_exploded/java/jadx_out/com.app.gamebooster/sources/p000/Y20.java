package p000;

import android.util.Log;
import java.io.DataInput;
import java.io.DataInputStream;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteOrder;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class Y20 extends InputStream implements DataInput {

    /* renamed from: e */
    public static final ByteOrder f18210e = ByteOrder.LITTLE_ENDIAN;

    /* renamed from: f */
    public static final ByteOrder f18211f = ByteOrder.BIG_ENDIAN;

    /* renamed from: a */
    public final DataInputStream f18212a;

    /* renamed from: b */
    public ByteOrder f18213b;

    /* renamed from: c */
    public int f18214c;

    /* renamed from: d */
    public byte[] f18215d;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public Y20(byte[] r2) {
        /*
            r1 = this;
            java.io.ByteArrayInputStream r0 = new java.io.ByteArrayInputStream
            r0.<init>(r2)
            java.nio.ByteOrder r2 = java.nio.ByteOrder.BIG_ENDIAN
            r2 = 0
            r1.<init>(r0, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.Y20.<init>(byte[]):void");
    }

    @Override // java.io.InputStream
    public final int available() {
        return this.f18212a.available();
    }

    /* renamed from: c */
    public final void m8380c(int i) {
        int i2 = 0;
        while (i2 < i) {
            int i3 = i - i2;
            DataInputStream dataInputStream = this.f18212a;
            int skip = (int) dataInputStream.skip(i3);
            if (skip <= 0) {
                if (this.f18215d == null) {
                    this.f18215d = new byte[8192];
                }
                skip = dataInputStream.read(this.f18215d, 0, Math.min(8192, i3));
                if (skip == -1) {
                    throw new EOFException(GD0.m2526h(i, "Reached EOF while skipping ", " bytes."));
                }
            }
            i2 += skip;
        }
        this.f18214c += i2;
    }

    @Override // java.io.InputStream
    public final void mark(int i) {
        throw new UnsupportedOperationException("Mark is currently unsupported");
    }

    @Override // java.io.InputStream
    public final int read() {
        this.f18214c++;
        return this.f18212a.read();
    }

    @Override // java.io.DataInput
    public final boolean readBoolean() {
        this.f18214c++;
        return this.f18212a.readBoolean();
    }

    @Override // java.io.DataInput
    public final byte readByte() {
        this.f18214c++;
        int read = this.f18212a.read();
        if (read >= 0) {
            return (byte) read;
        }
        throw new EOFException();
    }

    @Override // java.io.DataInput
    public final char readChar() {
        this.f18214c += 2;
        return this.f18212a.readChar();
    }

    @Override // java.io.DataInput
    public final double readDouble() {
        return Double.longBitsToDouble(readLong());
    }

    @Override // java.io.DataInput
    public final float readFloat() {
        return Float.intBitsToFloat(readInt());
    }

    @Override // java.io.DataInput
    public final void readFully(byte[] bArr, int i, int i2) {
        this.f18214c += i2;
        this.f18212a.readFully(bArr, i, i2);
    }

    @Override // java.io.DataInput
    public final int readInt() {
        this.f18214c += 4;
        DataInputStream dataInputStream = this.f18212a;
        int read = dataInputStream.read();
        int read2 = dataInputStream.read();
        int read3 = dataInputStream.read();
        int read4 = dataInputStream.read();
        if ((read | read2 | read3 | read4) < 0) {
            throw new EOFException();
        }
        ByteOrder byteOrder = this.f18213b;
        if (byteOrder == f18210e) {
            return (read4 << 24) + (read3 << 16) + (read2 << 8) + read;
        }
        if (byteOrder == f18211f) {
            return (read << 24) + (read2 << 16) + (read3 << 8) + read4;
        }
        throw new IOException("Invalid byte order: " + this.f18213b);
    }

    @Override // java.io.DataInput
    public final String readLine() {
        Log.d("ExifInterface", "Currently unsupported");
        return null;
    }

    @Override // java.io.DataInput
    public final long readLong() {
        long j;
        long j2;
        this.f18214c += 8;
        DataInputStream dataInputStream = this.f18212a;
        int read = dataInputStream.read();
        int read2 = dataInputStream.read();
        int read3 = dataInputStream.read();
        int read4 = dataInputStream.read();
        int read5 = dataInputStream.read();
        int read6 = dataInputStream.read();
        int read7 = dataInputStream.read();
        int read8 = dataInputStream.read();
        if ((read | read2 | read3 | read4 | read5 | read6 | read7 | read8) < 0) {
            throw new EOFException();
        }
        ByteOrder byteOrder = this.f18213b;
        if (byteOrder == f18210e) {
            j = (read8 << 56) + (read7 << 48) + (read6 << 40) + (read5 << 32) + (read4 << 24) + (read3 << 16) + (read2 << 8);
            j2 = read;
        } else {
            if (byteOrder != f18211f) {
                throw new IOException("Invalid byte order: " + this.f18213b);
            }
            j = (read << 56) + (read2 << 48) + (read3 << 40) + (read4 << 32) + (read5 << 24) + (read6 << 16) + (read7 << 8);
            j2 = read8;
        }
        return j + j2;
    }

    @Override // java.io.DataInput
    public final short readShort() {
        this.f18214c += 2;
        DataInputStream dataInputStream = this.f18212a;
        int read = dataInputStream.read();
        int read2 = dataInputStream.read();
        if ((read | read2) < 0) {
            throw new EOFException();
        }
        ByteOrder byteOrder = this.f18213b;
        if (byteOrder == f18210e) {
            return (short) ((read2 << 8) + read);
        }
        if (byteOrder == f18211f) {
            return (short) ((read << 8) + read2);
        }
        throw new IOException("Invalid byte order: " + this.f18213b);
    }

    @Override // java.io.DataInput
    public final String readUTF() {
        this.f18214c += 2;
        return this.f18212a.readUTF();
    }

    @Override // java.io.DataInput
    public final int readUnsignedByte() {
        this.f18214c++;
        return this.f18212a.readUnsignedByte();
    }

    @Override // java.io.DataInput
    public final int readUnsignedShort() {
        this.f18214c += 2;
        DataInputStream dataInputStream = this.f18212a;
        int read = dataInputStream.read();
        int read2 = dataInputStream.read();
        if ((read | read2) < 0) {
            throw new EOFException();
        }
        ByteOrder byteOrder = this.f18213b;
        if (byteOrder == f18210e) {
            return (read2 << 8) + read;
        }
        if (byteOrder == f18211f) {
            return (read << 8) + read2;
        }
        throw new IOException("Invalid byte order: " + this.f18213b);
    }

    @Override // java.io.InputStream
    public final void reset() {
        throw new UnsupportedOperationException("Reset is currently unsupported");
    }

    @Override // java.io.DataInput
    public final int skipBytes(int i) {
        throw new UnsupportedOperationException("skipBytes is currently unsupported");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Y20(InputStream inputStream) {
        this(inputStream, 0);
        ByteOrder byteOrder = ByteOrder.BIG_ENDIAN;
    }

    public Y20(InputStream inputStream, int i) {
        ByteOrder byteOrder = ByteOrder.BIG_ENDIAN;
        this.f18213b = byteOrder;
        DataInputStream dataInputStream = new DataInputStream(inputStream);
        this.f18212a = dataInputStream;
        dataInputStream.mark(0);
        this.f18214c = 0;
        this.f18213b = byteOrder;
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) {
        int read = this.f18212a.read(bArr, i, i2);
        this.f18214c += read;
        return read;
    }

    @Override // java.io.DataInput
    public final void readFully(byte[] bArr) {
        this.f18214c += bArr.length;
        this.f18212a.readFully(bArr);
    }
}
