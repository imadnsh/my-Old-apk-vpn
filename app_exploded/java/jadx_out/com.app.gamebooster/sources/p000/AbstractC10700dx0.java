package p000;

import com.facebook.react.devsupport.inspector.InspectorNetworkRequestListener;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import java.util.concurrent.TimeUnit;
import okhttp3.OkHttpClient;
import okhttp3.Request;

/* renamed from: dx0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public abstract class AbstractC10700dx0 {

    /* renamed from: a */
    public static OkHttpClient f43716a;

    /* renamed from: a */
    public static final void m28950a(String str, InspectorNetworkRequestListener inspectorNetworkRequestListener) {
        AbstractC10379bz0.m10865q(str, "url");
        AbstractC10379bz0.m10865q(inspectorNetworkRequestListener, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        if (f43716a == null) {
            OkHttpClient.Builder builder = new OkHttpClient.Builder();
            TimeUnit timeUnit = TimeUnit.SECONDS;
            f43716a = builder.connectTimeout(10L, timeUnit).writeTimeout(10L, timeUnit).readTimeout(0L, TimeUnit.MINUTES).build();
        }
        try {
            Request build = new Request.Builder().url(str).build();
            OkHttpClient okHttpClient = f43716a;
            if (okHttpClient != null) {
                okHttpClient.newCall(build).enqueue(new Q71(inspectorNetworkRequestListener));
            } else {
                AbstractC10379bz0.m10851d0("client");
                throw null;
            }
        } catch (IllegalArgumentException unused) {
            inspectorNetworkRequestListener.onError("Not a valid URL: ".concat(str));
        }
    }
}
