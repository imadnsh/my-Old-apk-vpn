package p000;

import android.net.Uri;
import android.os.SystemClock;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableMapKeySetIterator;
import java.util.HashMap;
import java.util.concurrent.TimeUnit;
import kotlin.NoWhenBranchMatchedException;
import okhttp3.CacheControl;
import okhttp3.Headers;
import okhttp3.Request;

/* renamed from: jB1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C11558jB1 extends C9039Hd1 {
    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000.C9039Hd1, p000.Cg2
    /* renamed from: v0 */
    public final void mo1356K(C8985Gd1 c8985Gd1, C9568Qz0 c9568Qz0) {
        AbstractC10379bz0.m10865q(c8985Gd1, "fetchState");
        c8985Gd1.f5150g = SystemClock.elapsedRealtime();
        InterfaceC13623vs1 interfaceC13623vs1 = (InterfaceC13623vs1) c8985Gd1.f6184e;
        Uri uri = ((C0249Dm) interfaceC13623vs1).f2887a.f6636b;
        AbstractC10379bz0.m10864p(uri, "getUri(...)");
        CacheControl.Builder builder = new CacheControl.Builder();
        C9120Ir0 c9120Ir0 = ((C0249Dm) interfaceC13623vs1).f2887a;
        C13157t00 c13157t00 = null;
        if (c9120Ir0 instanceof C11395iB1) {
            AbstractC10379bz0.m10863o(c9120Ir0, "null cannot be cast to non-null type com.facebook.react.modules.fresco.ReactNetworkImageRequest");
            C11395iB1 c11395iB1 = (C11395iB1) c9120Ir0;
            ReadableMap readableMap = c11395iB1.f46976r;
            if (readableMap != null) {
                ReadableMapKeySetIterator keySetIterator = readableMap.keySetIterator();
                HashMap hashMap = new HashMap();
                while (keySetIterator.hasNextKey()) {
                    String nextKey = keySetIterator.nextKey();
                    String string = readableMap.getString(nextKey);
                    if (string != null) {
                        hashMap.put(nextKey, string);
                    }
                }
                c13157t00 = hashMap;
            }
            int ordinal = c11395iB1.f46977s.ordinal();
            if (ordinal == 0) {
                builder.noStore();
            } else if (ordinal == 1) {
                builder.noStore().noCache();
            } else if (ordinal == 2) {
                builder.maxStale(Integer.MAX_VALUE, TimeUnit.SECONDS);
            } else {
                if (ordinal != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                builder.onlyIfCached().maxStale(Integer.MAX_VALUE, TimeUnit.SECONDS);
            }
        } else {
            builder.noStore();
        }
        Headers.Companion companion = Headers.INSTANCE;
        if (c13157t00 == null) {
            c13157t00 = C13157t00.f57499a;
        }
        Request.Builder cacheControl = new Request.Builder().headers(companion.m36931deprecated_of(c13157t00)).cacheControl(builder.build());
        String uri2 = uri.toString();
        AbstractC10379bz0.m10864p(uri2, "toString(...)");
        m3245w0(c8985Gd1, c9568Qz0, cacheControl.url(uri2).get().build());
    }
}
