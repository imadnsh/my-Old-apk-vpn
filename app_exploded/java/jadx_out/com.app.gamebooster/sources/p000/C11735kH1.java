package p000;

import java.io.IOException;
import java.io.InputStream;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import okio.BufferedSink;
import okio.DeprecatedUpgrade;
import okio.Source;

/* renamed from: kH1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C11735kH1 extends RequestBody {

    /* renamed from: c */
    public final /* synthetic */ MediaType f50743c;

    /* renamed from: d */
    public final /* synthetic */ InputStream f50744d;

    public C11735kH1(MediaType mediaType, InputStream inputStream) {
        this.f50743c = mediaType;
        this.f50744d = inputStream;
    }

    @Override // okhttp3.RequestBody
    public final long contentLength() {
        try {
            return this.f50744d.available();
        } catch (IOException unused) {
            return 0L;
        }
    }

    @Override // okhttp3.RequestBody
    /* renamed from: contentType */
    public final MediaType getContentType() {
        return this.f50743c;
    }

    @Override // okhttp3.RequestBody
    public final void writeTo(BufferedSink bufferedSink) {
        AbstractC10379bz0.m10865q(bufferedSink, "sink");
        Source source = null;
        try {
            source = DeprecatedUpgrade.getOkio().source(this.f50744d);
            bufferedSink.writeAll(source);
            if (source != null) {
                try {
                    source.close();
                } catch (RuntimeException e) {
                    throw e;
                } catch (Exception unused) {
                }
            }
        } catch (Throwable th) {
            if (source != null) {
                try {
                    source.close();
                } catch (RuntimeException e2) {
                    throw e2;
                } catch (Exception unused2) {
                }
            }
            throw th;
        }
    }
}
