package p000;

import androidx.media3.common.DataReader;
import androidx.media3.common.Format;
import androidx.media3.common.MimeTypes;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.Util;
import java.io.EOFException;

/* renamed from: a32, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C10067a32 implements Yc2 {

    /* renamed from: a */
    public final Yc2 f19789a;

    /* renamed from: b */
    public final C1162RP f19790b;

    /* renamed from: g */
    public X22 f19795g;

    /* renamed from: h */
    public Format f19796h;

    /* renamed from: d */
    public int f19792d = 0;

    /* renamed from: e */
    public int f19793e = 0;

    /* renamed from: f */
    public byte[] f19794f = Util.EMPTY_BYTE_ARRAY;

    /* renamed from: c */
    public final ParsableByteArray f19791c = new ParsableByteArray();

    public C10067a32(Yc2 yc2, C1162RP c1162rp) {
        this.f19789a = yc2;
        this.f19790b = c1162rp;
    }

    @Override // p000.Yc2
    /* renamed from: a */
    public final void mo3878a(long j, int i, int i2, int i3, Xc2 xc2) {
        if (this.f19795g == null) {
            this.f19789a.mo3878a(j, i, i2, i3, xc2);
            return;
        }
        Assertions.checkArgument(xc2 == null, "DRM on subtitles is not supported");
        int i4 = (this.f19793e - i3) - i2;
        this.f19795g.mo67r(this.f19794f, i4, i2, W22.f16678c, new C1351UM(this, j, i));
        int i5 = i4 + i2;
        this.f19792d = i5;
        if (i5 == this.f19793e) {
            this.f19792d = 0;
            this.f19793e = 0;
        }
    }

    @Override // p000.Yc2
    /* renamed from: b */
    public final void mo3879b(ParsableByteArray parsableByteArray, int i, int i2) {
        if (this.f19795g == null) {
            this.f19789a.mo3879b(parsableByteArray, i, i2);
            return;
        }
        m9113e(i);
        parsableByteArray.readBytes(this.f19794f, this.f19793e, i);
        this.f19793e += i;
    }

    @Override // p000.Yc2
    /* renamed from: c */
    public final void mo3880c(Format format) {
        Assertions.checkNotNull(format.sampleMimeType);
        Assertions.checkArgument(MimeTypes.getTrackType(format.sampleMimeType) == 3);
        boolean equals = format.equals(this.f19796h);
        C1162RP c1162rp = this.f19790b;
        if (!equals) {
            this.f19796h = format;
            this.f19795g = c1162rp.m6378c(format) ? c1162rp.m6376a(format) : null;
        }
        X22 x22 = this.f19795g;
        Yc2 yc2 = this.f19789a;
        if (x22 == null) {
            yc2.mo3880c(format);
        } else {
            yc2.mo3880c(format.buildUpon().setSampleMimeType(MimeTypes.APPLICATION_MEDIA3_CUES).setCodecs(format.sampleMimeType).setSubsampleOffsetUs(Long.MAX_VALUE).setCueReplacementBehavior(c1162rp.m6377b(format)).build());
        }
    }

    @Override // p000.Yc2
    /* renamed from: d */
    public final int mo3881d(DataReader dataReader, int i, boolean z) {
        if (this.f19795g == null) {
            return this.f19789a.mo3881d(dataReader, i, z);
        }
        m9113e(i);
        int read = dataReader.read(this.f19794f, this.f19793e, i);
        if (read != -1) {
            this.f19793e += read;
            return read;
        }
        if (z) {
            return -1;
        }
        throw new EOFException();
    }

    /* renamed from: e */
    public final void m9113e(int i) {
        int length = this.f19794f.length;
        int i2 = this.f19793e;
        if (length - i2 >= i) {
            return;
        }
        int i3 = i2 - this.f19792d;
        int max = Math.max(i3 * 2, i + i3);
        byte[] bArr = this.f19794f;
        byte[] bArr2 = max <= bArr.length ? bArr : new byte[max];
        System.arraycopy(bArr, this.f19792d, bArr2, 0, i3);
        this.f19792d = 0;
        this.f19793e = i3;
        this.f19794f = bArr2;
    }
}
