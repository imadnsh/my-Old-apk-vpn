package p000;

import java.io.FilterOutputStream;
import java.io.OutputStream;

/* renamed from: Ps1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C9501Ps1 extends FilterOutputStream {

    /* renamed from: a */
    public long f11948a;

    /* renamed from: b */
    public final /* synthetic */ C9555Qs1 f11949b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9501Ps1(C9555Qs1 c9555Qs1, OutputStream outputStream) {
        super(outputStream);
        this.f11949b = c9555Qs1;
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public final void write(byte[] bArr, int i, int i2) {
        AbstractC10379bz0.m10865q(bArr, "data");
        super.write(bArr, i, i2);
        long j = this.f11948a + i2;
        this.f11948a = j;
        C9555Qs1 c9555Qs1 = this.f11949b;
        long contentLength = c9555Qs1.contentLength();
        c9555Qs1.f12747d.m6119a(j, contentLength, j == contentLength);
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public final void write(int i) {
        super.write(i);
        long j = this.f11948a + 1;
        this.f11948a = j;
        C9555Qs1 c9555Qs1 = this.f11949b;
        long contentLength = c9555Qs1.contentLength();
        c9555Qs1.f12747d.m6119a(j, contentLength, j == contentLength);
    }
}
