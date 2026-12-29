package com.vungle.ads.internal.network;

import okhttp3.Response;

/* renamed from: com.vungle.ads.internal.network.o */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C6170o {

    /* renamed from: a */
    public final Response f42307a;

    /* renamed from: b */
    public final Object f42308b;

    public /* synthetic */ C6170o(Response response, Object obj, int i) {
        this(response, obj);
    }

    /* renamed from: a */
    public final Object m28132a() {
        return this.f42308b;
    }

    /* renamed from: b */
    public final int m28133b() {
        return this.f42307a.code();
    }

    /* renamed from: c */
    public final boolean m28134c() {
        return this.f42307a.isSuccessful();
    }

    /* renamed from: d */
    public final String m28135d() {
        return this.f42307a.message();
    }

    /* renamed from: e */
    public final Response m28136e() {
        return this.f42307a;
    }

    public final String toString() {
        return this.f42307a.toString();
    }

    public C6170o(Response response, Object obj) {
        this.f42307a = response;
        this.f42308b = obj;
    }
}
