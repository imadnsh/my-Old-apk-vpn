package com.vungle.ads.internal.network;

import okhttp3.Response;
import p000.AbstractC10379bz0;

/* renamed from: com.vungle.ads.internal.network.n */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public abstract class AbstractC6169n {
    /* renamed from: a */
    public static C6170o m28130a(Object obj, Response response) {
        AbstractC10379bz0.m10865q(response, "rawResponse");
        if (response.isSuccessful()) {
            return new C6170o(response, obj, 0);
        }
        throw new IllegalArgumentException("rawResponse must be successful response");
    }

    /* renamed from: a */
    public static C6170o m28131a(Response response) {
        AbstractC10379bz0.m10865q(response, "rawResponse");
        if (!response.isSuccessful()) {
            return new C6170o(response, null, 0);
        }
        throw new IllegalArgumentException("rawResponse should not be successful response");
    }
}
