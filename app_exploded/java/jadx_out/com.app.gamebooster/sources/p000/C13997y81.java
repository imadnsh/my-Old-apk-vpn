package p000;

import com.facebook.react.bridge.ReactApplicationContext;
import okhttp3.Interceptor;
import okhttp3.Response;
import okhttp3.ResponseBody;

/* renamed from: y81, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C13997y81 implements Interceptor {

    /* renamed from: a */
    public final /* synthetic */ String f60942a;

    /* renamed from: b */
    public final /* synthetic */ ReactApplicationContext f60943b;

    /* renamed from: c */
    public final /* synthetic */ int f60944c;

    public C13997y81(String str, ReactApplicationContext reactApplicationContext, int i) {
        this.f60942a = str;
        this.f60943b = reactApplicationContext;
        this.f60944c = i;
    }

    @Override // okhttp3.Interceptor
    public final Response intercept(Interceptor.Chain chain) {
        AbstractC10379bz0.m10865q(chain, "chain");
        Response proceed = chain.proceed(chain.request());
        ResponseBody body = proceed.getBody();
        if (body == null) {
            throw new IllegalStateException("Required value was null.");
        }
        return proceed.newBuilder().body(new C9663Ss1(body, new C14159z81(this.f60942a, this.f60943b, this.f60944c))).build();
    }
}
