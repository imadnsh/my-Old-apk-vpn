package com.ironsource;

import com.ironsource.C5126m4;
import java.util.concurrent.ConcurrentHashMap;
import p000.AbstractC10379bz0;

/* renamed from: com.ironsource.Lf */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C3500Lf implements InterfaceC5014g9 {

    /* renamed from: a */
    private final InterfaceC3578Q3 f28903a;

    /* renamed from: b */
    private ConcurrentHashMap<String, Integer> f28904b;

    /* renamed from: c */
    private ConcurrentHashMap<String, Long> f28905c;

    public C3500Lf(InterfaceC3578Q3 interfaceC3578Q3) {
        AbstractC10379bz0.m10865q(interfaceC3578Q3, C5126m4.a.f35770k);
        this.f28903a = interfaceC3578Q3;
        this.f28904b = new ConcurrentHashMap<>();
        this.f28905c = new ConcurrentHashMap<>();
    }

    @Override // com.ironsource.InterfaceC5014g9
    /* renamed from: a */
    public void mo18972a(int i, String str) {
        AbstractC10379bz0.m10865q(str, "identifier");
        this.f28904b.put(str, Integer.valueOf(i));
        this.f28903a.mo18546a(str, i);
    }

    @Override // com.ironsource.InterfaceC5014g9
    /* renamed from: b */
    public Long mo18974b(String str) {
        AbstractC10379bz0.m10865q(str, "identifier");
        Long l = this.f28905c.get(str);
        if (l != null) {
            return Long.valueOf(l.longValue());
        }
        Long mo18545a = this.f28903a.mo18545a(str);
        if (mo18545a == null) {
            return null;
        }
        long longValue = mo18545a.longValue();
        this.f28905c.put(str, Long.valueOf(longValue));
        return Long.valueOf(longValue);
    }

    @Override // com.ironsource.InterfaceC5014g9
    /* renamed from: a */
    public int mo18971a(String str) {
        AbstractC10379bz0.m10865q(str, "identifier");
        Integer num = this.f28904b.get(str);
        if (num != null) {
            return num.intValue();
        }
        Integer mo18550c = this.f28903a.mo18550c(str);
        if (mo18550c != null) {
            int intValue = mo18550c.intValue();
            this.f28904b.put(str, Integer.valueOf(intValue));
            return intValue;
        }
        this.f28904b.put(str, 0);
        return 0;
    }

    @Override // com.ironsource.InterfaceC5014g9
    /* renamed from: a */
    public void mo18973a(long j, String str) {
        AbstractC10379bz0.m10865q(str, "identifier");
        this.f28905c.put(str, Long.valueOf(j));
        this.f28903a.mo18549b(str, j);
    }
}
