package com.ironsource;

import com.ironsource.C5126m4;
import java.util.concurrent.ConcurrentHashMap;
import p000.AbstractC10379bz0;

/* renamed from: com.ironsource.ud */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C5369ud implements InterfaceC3743Z7 {

    /* renamed from: a */
    private final InterfaceC3578Q3 f38003a;

    /* renamed from: b */
    private ConcurrentHashMap<String, Long> f38004b;

    public C5369ud(InterfaceC3578Q3 interfaceC3578Q3) {
        AbstractC10379bz0.m10865q(interfaceC3578Q3, C5126m4.a.f35770k);
        this.f38003a = interfaceC3578Q3;
        this.f38004b = new ConcurrentHashMap<>();
    }

    @Override // com.ironsource.InterfaceC3743Z7
    /* renamed from: a */
    public Long mo20347a(String str) {
        AbstractC10379bz0.m10865q(str, "identifier");
        Long l = this.f38004b.get(str);
        if (l != null) {
            return Long.valueOf(l.longValue());
        }
        Long mo18548b = this.f38003a.mo18548b(str);
        if (mo18548b == null) {
            return null;
        }
        long longValue = mo18548b.longValue();
        this.f38004b.put(str, Long.valueOf(longValue));
        return Long.valueOf(longValue);
    }

    @Override // com.ironsource.InterfaceC3743Z7
    /* renamed from: a */
    public void mo20348a(long j, String str) {
        AbstractC10379bz0.m10865q(str, "identifier");
        this.f38004b.put(str, Long.valueOf(j));
        this.f38003a.mo18547a(str, j);
    }
}
