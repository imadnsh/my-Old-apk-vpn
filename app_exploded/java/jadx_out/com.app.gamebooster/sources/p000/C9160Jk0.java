package p000;

import androidx.media3.common.DataReader;
import androidx.media3.common.Format;
import androidx.media3.common.MimeTypes;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.Util;
import java.io.EOFException;
import java.util.Arrays;

/* renamed from: Jk0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C9160Jk0 implements Yc2 {

    /* renamed from: f */
    public static final Format f7366f = new Format.Builder().setSampleMimeType(MimeTypes.APPLICATION_ID3).build();

    /* renamed from: g */
    public static final Format f7367g = new Format.Builder().setSampleMimeType(MimeTypes.APPLICATION_EMSG).build();

    /* renamed from: a */
    public final Yc2 f7368a;

    /* renamed from: b */
    public final Format f7369b;

    /* renamed from: c */
    public Format f7370c;

    /* renamed from: d */
    public byte[] f7371d;

    /* renamed from: e */
    public int f7372e;

    public C9160Jk0(Yc2 yc2, int i) {
        this.f7368a = yc2;
        if (i == 1) {
            this.f7369b = f7366f;
        } else {
            if (i != 3) {
                throw new IllegalArgumentException(AbstractC9327Mm1.m4805l(i, "Unknown metadataType: "));
            }
            this.f7369b = f7367g;
        }
        this.f7371d = new byte[0];
        this.f7372e = 0;
    }

    @Override // p000.Yc2
    /* renamed from: a */
    public final void mo3878a(long j, int i, int i2, int i3, Xc2 xc2) {
        Assertions.checkNotNull(this.f7370c);
        int i4 = this.f7372e - i3;
        ParsableByteArray parsableByteArray = new ParsableByteArray(Arrays.copyOfRange(this.f7371d, i4 - i2, i4));
        byte[] bArr = this.f7371d;
        System.arraycopy(bArr, i4, bArr, 0, i3);
        this.f7372e = i3;
        String str = this.f7370c.sampleMimeType;
        Format format = this.f7369b;
        if (!Util.areEqual(str, format.sampleMimeType)) {
            if (!MimeTypes.APPLICATION_EMSG.equals(this.f7370c.sampleMimeType)) {
                Log.m10132w("HlsSampleStreamWrapper", "Ignoring sample for unsupported format: " + this.f7370c.sampleMimeType);
                return;
            }
            C13978y20 m36269c = C14140z20.m36269c(parsableByteArray);
            Format wrappedMetadataFormat = m36269c.getWrappedMetadataFormat();
            if (wrappedMetadataFormat == null || !Util.areEqual(format.sampleMimeType, wrappedMetadataFormat.sampleMimeType)) {
                Log.m10132w("HlsSampleStreamWrapper", "Ignoring EMSG. Expected it to contain wrapped " + format.sampleMimeType + " but actual wrapped format: " + m36269c.getWrappedMetadataFormat());
                return;
            }
            parsableByteArray = new ParsableByteArray((byte[]) Assertions.checkNotNull(m36269c.getWrappedMetadataBytes()));
        }
        int bytesLeft = parsableByteArray.bytesLeft();
        Yc2 yc2 = this.f7368a;
        yc2.mo3879b(parsableByteArray, bytesLeft, 0);
        yc2.mo3878a(j, i, bytesLeft, 0, xc2);
    }

    @Override // p000.Yc2
    /* renamed from: b */
    public final void mo3879b(ParsableByteArray parsableByteArray, int i, int i2) {
        int i3 = this.f7372e + i;
        byte[] bArr = this.f7371d;
        if (bArr.length < i3) {
            this.f7371d = Arrays.copyOf(bArr, (i3 / 2) + i3);
        }
        parsableByteArray.readBytes(this.f7371d, this.f7372e, i);
        this.f7372e += i;
    }

    @Override // p000.Yc2
    /* renamed from: c */
    public final void mo3880c(Format format) {
        this.f7370c = format;
        this.f7368a.mo3880c(this.f7369b);
    }

    @Override // p000.Yc2
    /* renamed from: d */
    public final int mo3881d(DataReader dataReader, int i, boolean z) {
        int i2 = this.f7372e + i;
        byte[] bArr = this.f7371d;
        if (bArr.length < i2) {
            this.f7371d = Arrays.copyOf(bArr, (i2 / 2) + i2);
        }
        int read = dataReader.read(this.f7371d, this.f7372e, i);
        if (read != -1) {
            this.f7372e += read;
            return read;
        }
        if (z) {
            return -1;
        }
        throw new EOFException();
    }
}
