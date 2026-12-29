package com.ironsource;

import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;
import p000.AbstractC10379bz0;
import p000.C12994s00;

@InterfaceC3460Jb
/* renamed from: com.ironsource.Od */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C3552Od implements InterfaceC3570Pd, InterfaceC3376F {

    /* renamed from: a */
    private final String f29520a;

    /* renamed from: b */
    private final List<String> f29521b;

    /* renamed from: c */
    private final int f29522c;

    /* renamed from: d */
    private final InterfaceC3677Vd f29523d;

    /* renamed from: e */
    private final C4908b1 f29524e;

    /* renamed from: f */
    private boolean f29525f;

    /* renamed from: g */
    private Function1 f29526g;

    /* renamed from: h */
    private List<C5419x6> f29527h;

    /* renamed from: i */
    private int f29528i;

    /* renamed from: j */
    private int f29529j;

    /* renamed from: k */
    private Integer f29530k;

    /* renamed from: l */
    private boolean f29531l;

    public C3552Od(String str, List<String> list, int i, InterfaceC3677Vd interfaceC3677Vd, C4908b1 c4908b1) {
        AbstractC10379bz0.m10865q(str, "adUnitId");
        AbstractC10379bz0.m10865q(list, "instanceNames");
        AbstractC10379bz0.m10865q(interfaceC3677Vd, "fetcher");
        AbstractC10379bz0.m10865q(c4908b1, "adUnitTools");
        this.f29520a = str;
        this.f29521b = list;
        this.f29522c = i;
        this.f29523d = interfaceC3677Vd;
        this.f29524e = c4908b1;
        this.f29525f = true;
        this.f29527h = C12994s00.f56619a;
    }

    /* renamed from: d */
    private final void m19256d() {
        if (this.f29528i >= this.f29527h.size()) {
            return;
        }
        this.f29529j++;
        C5419x6 c5419x6 = this.f29527h.get(this.f29528i);
        this.f29528i++;
        c5419x6.m17534a(this);
    }

    @Override // com.ironsource.InterfaceC3570Pd
    /* renamed from: a */
    public boolean mo19259a() {
        return this.f29525f;
    }

    @Override // com.ironsource.InterfaceC3570Pd
    /* renamed from: b */
    public String mo19260b() {
        return this.f29520a;
    }

    @Override // com.ironsource.InterfaceC3570Pd
    /* renamed from: c */
    public C5419x6 mo19261c() {
        Integer num = this.f29530k;
        if (num == null) {
            return null;
        }
        int intValue = num.intValue();
        if (this.f29531l) {
            return null;
        }
        this.f29531l = true;
        return this.f29527h.get(intValue);
    }

    /* renamed from: b */
    private final void m19255b(boolean z) {
        if (this.f29529j > 0) {
            return;
        }
        if (!z) {
            this.f29524e.m24638f().m19310e().m19337a();
        }
        Function1 function1 = this.f29526g;
        if (function1 != null) {
            function1.invoke(Boolean.valueOf(z));
        }
        this.f29526g = null;
    }

    @Override // com.ironsource.InterfaceC3570Pd
    /* renamed from: a */
    public void mo19257a(Function1 function1) {
        AbstractC10379bz0.m10865q(function1, "callback");
        this.f29524e.m24638f().m19310e().m19352b();
        this.f29525f = false;
        this.f29526g = function1;
        List<C5419x6> mo19860a = this.f29523d.mo19860a(this.f29521b);
        if (mo19860a.isEmpty()) {
            m19255b(false);
            return;
        }
        this.f29527h = mo19860a;
        int min = Math.min(this.f29522c, mo19860a.size());
        for (int i = 0; i < min; i++) {
            m19256d();
        }
    }

    @Override // com.ironsource.InterfaceC3376F
    /* renamed from: b */
    public void mo18248b(AbstractC3286A abstractC3286A) {
        AbstractC10379bz0.m10865q(abstractC3286A, C3415H2.f28555p);
        int m19253a = m19253a(abstractC3286A);
        if (m19253a == -1) {
            abstractC3286A.mo17543c();
            IronLog.INTERNAL.warning("stale load success callback for adUnitId: " + mo19260b());
            return;
        }
        this.f29529j--;
        if (this.f29531l) {
            abstractC3286A.mo17543c();
        } else {
            m19254a(m19253a);
        }
        m19255b(true);
    }

    @Override // com.ironsource.InterfaceC3570Pd
    /* renamed from: a */
    public void mo19258a(boolean z) {
        if (!this.f29531l) {
            IronLog.INTERNAL.warning("reset before getting instance for adUnitId: " + mo19260b());
            return;
        }
        this.f29531l = false;
        this.f29528i = 0;
        this.f29529j = 0;
        this.f29526g = null;
        this.f29525f = z;
        if (z) {
            this.f29527h = C12994s00.f56619a;
            this.f29530k = null;
        }
    }

    /* renamed from: a */
    private final void m19254a(int i) {
        Integer num = this.f29530k;
        if (num == null) {
            this.f29524e.m24638f().m19310e().m19355c();
            this.f29530k = Integer.valueOf(i);
        } else {
            int min = Math.min(i, num.intValue());
            this.f29527h.get(Math.max(i, num.intValue())).mo17543c();
            this.f29530k = Integer.valueOf(min);
        }
    }

    @Override // com.ironsource.InterfaceC3376F
    /* renamed from: a */
    public void mo18247a(IronSourceError ironSourceError, AbstractC3286A abstractC3286A) {
        AbstractC10379bz0.m10865q(ironSourceError, "error");
        AbstractC10379bz0.m10865q(abstractC3286A, C3415H2.f28555p);
        if (m19253a(abstractC3286A) == -1) {
            IronLog.INTERNAL.warning("stale load failure callback for adUnitId: " + mo19260b());
            return;
        }
        this.f29529j--;
        if (this.f29530k != null) {
            m19255b(true);
        } else if (this.f29528i < this.f29527h.size()) {
            m19256d();
        } else {
            m19255b(false);
        }
    }

    /* renamed from: a */
    private final int m19253a(AbstractC3286A abstractC3286A) {
        Iterator<C5419x6> it = this.f29527h.iterator();
        int i = 0;
        while (it.hasNext()) {
            if (it.next() == abstractC3286A) {
                return i;
            }
            i++;
        }
        return -1;
    }
}
