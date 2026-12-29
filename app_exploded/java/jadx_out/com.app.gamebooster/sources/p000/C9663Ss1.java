package p000;

import com.safedk.android.internal.partials.OkHttpNetworkBridge;
import okhttp3.MediaType;
import okhttp3.ResponseBody;
import okio.BufferedSource;
import okio.DeprecatedUpgrade;

/* renamed from: Ss1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C9663Ss1 extends ResponseBody {

    /* renamed from: d */
    public final ResponseBody f14180d;

    /* renamed from: e */
    public final C14159z81 f14181e;

    /* renamed from: f */
    public BufferedSource f14182f;

    /* renamed from: g */
    public long f14183g;

    public C9663Ss1(ResponseBody responseBody, C14159z81 c14159z81) {
        this.f14180d = responseBody;
        this.f14181e = c14159z81;
    }

    @Override // okhttp3.ResponseBody
    /* renamed from: contentLength */
    public final long getContentLength() {
        return this.f14180d.getContentLength();
    }

    @Override // okhttp3.ResponseBody
    /* renamed from: contentType */
    public final MediaType get$contentType() {
        return this.f14180d.get$contentType();
    }

    @Override // okhttp3.ResponseBody
    /* renamed from: source */
    public final BufferedSource getSource() {
        if (this.f14182f == null) {
            this.f14182f = DeprecatedUpgrade.getOkio().buffer(new C9609Rs1(OkHttpNetworkBridge.retrofitExceptionCatchingRequestBody_source(this.f14180d), this));
        }
        BufferedSource bufferedSource = this.f14182f;
        if (bufferedSource != null) {
            return bufferedSource;
        }
        AbstractC10379bz0.m10851d0("bufferedSource");
        throw null;
    }
}
