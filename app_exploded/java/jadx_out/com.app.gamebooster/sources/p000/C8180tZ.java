package p000;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/* renamed from: tZ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C8180tZ implements InterfaceC8032rZ {

    /* renamed from: a */
    public InputStream f57799a;

    /* renamed from: b */
    public final ZipEntry f57800b;

    /* renamed from: c */
    public final ZipFile f57801c;

    /* renamed from: d */
    public final long f57802d;

    /* renamed from: e */
    public boolean f57803e = true;

    /* renamed from: f */
    public long f57804f = 0;

    public C8180tZ(ZipFile zipFile, ZipEntry zipEntry) {
        this.f57801c = zipFile;
        this.f57800b = zipEntry;
        this.f57802d = zipEntry.getSize();
        InputStream inputStream = zipFile.getInputStream(zipEntry);
        this.f57799a = inputStream;
        if (inputStream != null) {
            return;
        }
        throw new IOException(zipEntry.getName() + "'s InputStream is null");
    }

    @Override // java.nio.channels.Channel, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        InputStream inputStream = this.f57799a;
        if (inputStream != null) {
            inputStream.close();
            this.f57803e = false;
        }
    }

    @Override // java.nio.channels.Channel
    public final boolean isOpen() {
        return this.f57803e;
    }

    @Override // java.nio.channels.ReadableByteChannel
    public final int read(ByteBuffer byteBuffer) {
        return mo33838s(byteBuffer, this.f57804f);
    }

    @Override // p000.InterfaceC8032rZ
    /* renamed from: s */
    public final int mo33838s(ByteBuffer byteBuffer, long j) {
        if (this.f57799a == null) {
            throw new IOException("InputStream is null");
        }
        int remaining = byteBuffer.remaining();
        long j2 = this.f57802d;
        long j3 = j2 - j;
        if (j3 <= 0) {
            return -1;
        }
        int i = (int) j3;
        if (remaining > i) {
            remaining = i;
        }
        InputStream inputStream = this.f57799a;
        ZipEntry zipEntry = this.f57800b;
        if (inputStream == null) {
            throw new IOException(zipEntry.getName() + "'s InputStream is null");
        }
        long j4 = this.f57804f;
        if (j != j4) {
            if (j > j2) {
                j = j2;
            }
            if (j >= j4) {
                inputStream.skip(j - j4);
            } else {
                inputStream.close();
                InputStream inputStream2 = this.f57801c.getInputStream(zipEntry);
                this.f57799a = inputStream2;
                if (inputStream2 == null) {
                    throw new IOException(zipEntry.getName() + "'s InputStream is null");
                }
                inputStream2.skip(j);
            }
            this.f57804f = j;
        }
        if (byteBuffer.hasArray()) {
            this.f57799a.read(byteBuffer.array(), 0, remaining);
            byteBuffer.position(byteBuffer.position() + remaining);
        } else {
            byte[] bArr = new byte[remaining];
            this.f57799a.read(bArr, 0, remaining);
            byteBuffer.put(bArr, 0, remaining);
        }
        this.f57804f += remaining;
        return remaining;
    }

    @Override // java.nio.channels.WritableByteChannel
    public final int write(ByteBuffer byteBuffer) {
        throw new UnsupportedOperationException("ElfZipFileChannel doesn't support write");
    }
}
