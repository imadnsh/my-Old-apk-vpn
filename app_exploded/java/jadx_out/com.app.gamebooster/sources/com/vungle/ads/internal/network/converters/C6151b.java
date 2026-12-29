package com.vungle.ads.internal.network.converters;

import com.vungle.ads.internal.network.C6165j;
import p000.AbstractC8978Ga2;

/* renamed from: com.vungle.ads.internal.network.converters.b */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C6151b implements InterfaceC6150a {
    @Override // com.vungle.ads.internal.network.converters.InterfaceC6150a
    /* renamed from: a */
    public final Object mo28100a(C6165j c6165j) {
        try {
            c6165j.close();
            c6165j.close();
            return null;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                AbstractC8978Ga2.m2713q(c6165j, th);
                throw th2;
            }
        }
    }
}
