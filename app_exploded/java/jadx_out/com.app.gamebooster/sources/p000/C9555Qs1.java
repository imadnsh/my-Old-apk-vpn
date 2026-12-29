package p000;

import okhttp3.MediaType;
import okhttp3.RequestBody;
import okio.BufferedSink;
import okio.DeprecatedUpgrade;

/* renamed from: Qs1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C9555Qs1 extends RequestBody {

    /* renamed from: c */
    public final RequestBody f12746c;

    /* renamed from: d */
    public final C1131Qu f12747d;

    /* renamed from: e */
    public long f12748e;

    public C9555Qs1(RequestBody requestBody, C1131Qu c1131Qu) {
        this.f12746c = requestBody;
        this.f12747d = c1131Qu;
    }

    @Override // okhttp3.RequestBody
    public final long contentLength() {
        if (this.f12748e == 0) {
            this.f12748e = this.f12746c.contentLength();
        }
        return this.f12748e;
    }

    @Override // okhttp3.RequestBody
    /* renamed from: contentType */
    public final MediaType getContentType() {
        return this.f12746c.getContentType();
    }

    @Override // okhttp3.RequestBody
    public final void writeTo(BufferedSink bufferedSink) {
        AbstractC10379bz0.m10865q(bufferedSink, "sink");
        BufferedSink buffer = DeprecatedUpgrade.getOkio().buffer(DeprecatedUpgrade.getOkio().sink(new C9501Ps1(this, bufferedSink.outputStream())));
        contentLength();
        this.f12746c.writeTo(buffer);
        buffer.flush();
    }
}
