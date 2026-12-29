package com.applovin.impl;

import com.adapty.internal.crossplatform.AdaptyInstallationStatusTypeAdapterFactory;
import com.applovin.impl.sdk.C2782l;
import com.applovin.impl.sdk.C2803p;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.shadow.okhttp3.OkHttpClient;
import com.applovin.shadow.okhttp3.Request;
import com.applovin.shadow.okhttp3.Response;
import com.applovin.shadow.okhttp3.ResponseBody;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import p000.AbstractC13186t92;

/* renamed from: com.applovin.impl.i4 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public class C2607i4 implements InterfaceC2625k2 {

    /* renamed from: a */
    private final C2782l f24463a;

    /* renamed from: b */
    private final C2803p f24464b;

    /* renamed from: c */
    private final AtomicReference f24465c = new AtomicReference();

    public C2607i4(C2782l c2782l) {
        this.f24463a = c2782l;
        this.f24464b = c2782l.m14635Q();
    }

    /* renamed from: a */
    private OkHttpClient m12617a() {
        Object obj = this.f24465c.get();
        if (obj == null) {
            synchronized (this.f24465c) {
                try {
                    obj = this.f24465c.get();
                    if (obj == null) {
                        OkHttpClient.Builder builder = new OkHttpClient.Builder();
                        long intValue = ((Integer) this.f24463a.m14652a(C2548c5.f23641b3)).intValue();
                        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                        obj = builder.connectTimeout(intValue, timeUnit).readTimeout(((Integer) this.f24463a.m14652a(C2548c5.f23650c3)).intValue(), timeUnit).followRedirects(true).followSslRedirects(true).build();
                        if (obj == null) {
                            obj = this.f24465c;
                        }
                        this.f24465c.set(obj);
                    }
                } finally {
                }
            }
        }
        if (obj == this.f24465c) {
            obj = null;
        }
        return (OkHttpClient) obj;
    }

    @Override // com.applovin.impl.InterfaceC2625k2
    /* renamed from: a */
    public InputStream mo12618a(String str, String str2, Map map) {
        Request.Builder builder = new Request.Builder().url(str).get();
        if (StringUtils.isValidString(str2)) {
            builder.addHeader("Range", "bytes=" + str2);
        }
        Response execute = m12617a().newCall(builder.build()).execute();
        int code = execute.code();
        this.f24463a.m14617E().m14051a("loadResource", str, code, execute.message());
        if (AbstractC2747s0.m14034a(code)) {
            return null;
        }
        if (C2803p.m15039a()) {
            AbstractC13186t92.m34600r("Opened stream to resource ", str, this.f24464b, "OkHttpLoader");
        }
        ResponseBody body = execute.body();
        if (body == null) {
            return null;
        }
        HashMap<String, String> hashMap = CollectionUtils.hashMap("url", str);
        hashMap.putAll(map);
        CollectionUtils.putStringIfValid("source", "OkHttpLoader", hashMap);
        CollectionUtils.putStringIfValid(AdaptyInstallationStatusTypeAdapterFactory.DETAILS, execute.protocol().name(), hashMap);
        this.f24463a.m14683g().m12568d(C2595h2.f24272T, hashMap);
        return body.byteStream();
    }
}
