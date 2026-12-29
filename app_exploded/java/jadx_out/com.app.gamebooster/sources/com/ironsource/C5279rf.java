package com.ironsource;

import com.ironsource.InterfaceC4916b9;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p000.AbstractC10379bz0;

/* renamed from: com.ironsource.rf */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C5279rf implements InterfaceC4916b9, InterfaceC4916b9.a {

    /* renamed from: a */
    private final Map<String, Integer> f37184a = new HashMap();

    /* renamed from: b */
    private final Map<String, Integer> f37185b = new HashMap();

    @Override // com.ironsource.InterfaceC4916b9.a
    /* renamed from: a */
    public void mo21201a(List<? extends InterfaceC4916b9.b> list) {
        AbstractC10379bz0.m10865q(list, "smashes");
        for (InterfaceC4916b9.b bVar : list) {
            this.f37184a.put(bVar.mo21203c(), 0);
            this.f37185b.put(bVar.mo21203c(), Integer.valueOf(bVar.mo21202b()));
        }
    }

    @Override // com.ironsource.InterfaceC4916b9
    /* renamed from: b */
    public boolean mo21199b(InterfaceC4916b9.b bVar) {
        boolean z;
        AbstractC10379bz0.m10865q(bVar, "smash");
        synchronized (this) {
            String mo21203c = bVar.mo21203c();
            if (this.f37184a.containsKey(mo21203c)) {
                Integer num = this.f37184a.get(mo21203c);
                AbstractC10379bz0.m10862n(num);
                z = num.intValue() >= bVar.mo21202b();
            }
        }
        return z;
    }

    @Override // com.ironsource.InterfaceC4916b9.a
    /* renamed from: a */
    public void mo21200a(InterfaceC4916b9.b bVar) {
        AbstractC10379bz0.m10865q(bVar, "smash");
        synchronized (this) {
            String mo21203c = bVar.mo21203c();
            if (this.f37184a.containsKey(mo21203c)) {
                Map<String, Integer> map = this.f37184a;
                Integer num = map.get(mo21203c);
                AbstractC10379bz0.m10862n(num);
                map.put(mo21203c, Integer.valueOf(num.intValue() + 1));
            }
        }
    }

    @Override // com.ironsource.InterfaceC4916b9
    /* renamed from: a */
    public boolean mo21198a() {
        for (String str : this.f37185b.keySet()) {
            AbstractC10379bz0.m10864p(str, "next(...)");
            String str2 = str;
            Integer num = this.f37184a.get(str2);
            AbstractC10379bz0.m10862n(num);
            int intValue = num.intValue();
            Integer num2 = this.f37185b.get(str2);
            AbstractC10379bz0.m10862n(num2);
            if (intValue < num2.intValue()) {
                return false;
            }
        }
        return true;
    }
}
