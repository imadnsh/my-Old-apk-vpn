package com.ironsource;

import com.ironsource.C3503M0;
import com.ironsource.C4902ae;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.logger.IronLog;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.apache.commons.p027io.IOUtils;
import p000.AbstractC10379bz0;
import p000.C90;
import p000.EnumC12072mN0;
import p000.Uw2;

/* renamed from: com.ironsource.Qd */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C3588Qd implements InterfaceC3605Rd {

    /* renamed from: a */
    private final EnumC12072mN0 f29624a;

    /* renamed from: com.ironsource.Qd$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f29625a;

        static {
            int[] iArr = new int[EnumC12072mN0.values().length];
            try {
                EnumC12072mN0 enumC12072mN0 = EnumC12072mN0.f52440b;
                iArr[1] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                EnumC12072mN0 enumC12072mN02 = EnumC12072mN0.f52440b;
                iArr[2] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f29625a = iArr;
        }
    }

    public C3588Qd(EnumC12072mN0 enumC12072mN0) {
        AbstractC10379bz0.m10865q(enumC12072mN0, C5216o9.f36907f);
        this.f29624a = enumC12072mN0;
    }

    @InterfaceC3460Jb
    /* renamed from: a */
    private final C3552Od m19410a(C4902ae.c cVar, int i, C5133mb c5133mb) {
        String m21122c = cVar.m21122c();
        if (m21122c == null) {
            IronLog.INTERNAL.warning("invalid adUnitId");
            return null;
        }
        List<String> m21123d = cVar.m21123d();
        if (m21123d == null) {
            IronLog.INTERNAL.warning("invalid instances");
            return null;
        }
        C5005g0 c5005g0 = new C5005g0(Uw2.m7538a(this.f29624a), C3492L7.f28882a.m18945a(), m21122c, null, null, null, 56, null);
        AbstractC3377F0 m19409a = m19409a(c5005g0, c5133mb);
        if (m19409a == null) {
            IronLog.INTERNAL.warning("adunit data is null");
            return null;
        }
        IronSource.EnumC5137a m7538a = Uw2.m7538a(this.f29624a);
        C3503M0.b bVar = C3503M0.b.MEDIATION;
        C4908b1 c4908b1 = new C4908b1(new C5413x0(m7538a, bVar), m19409a, bVar);
        c4908b1.m24638f().m19305a(new C3467K0(c4908b1, c5005g0, null, 4, null));
        return new C3552Od(m21122c, m21123d, i, new C3659Ud(c4908b1, m19409a, null, 4, null), c4908b1);
    }

    /* renamed from: a */
    private final AbstractC3377F0 m19409a(C5005g0 c5005g0, C5133mb c5133mb) {
        try {
            int i = a.f29625a[this.f29624a.ordinal()];
            if (i == 1) {
                return C3673V9.f30043A.m19926a(c5005g0, c5133mb, false);
            }
            if (i == 2) {
                return C5408we.f38174A.m24616a(c5005g0, c5133mb, false);
            }
            throw new IllegalArgumentException("Unsupported ad format for preload: " + this.f29624a);
        } catch (Exception e) {
            IronLog.INTERNAL.error("Failed to create AdUnitData for ad format " + this.f29624a + ": " + e.getMessage() + IOUtils.LINE_SEPARATOR_UNIX + C90.m1082d0(e));
            return null;
        }
    }

    @Override // com.ironsource.InterfaceC3605Rd
    /* renamed from: a */
    public List<InterfaceC3570Pd> mo19411a(List<C4902ae.c> list, int i, C5133mb c5133mb) {
        AbstractC10379bz0.m10865q(list, "config");
        AbstractC10379bz0.m10865q(c5133mb, "levelPlayConfig");
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            C3552Od m19410a = m19410a((C4902ae.c) it.next(), i, c5133mb);
            if (m19410a != null) {
                arrayList.add(m19410a);
            }
        }
        return arrayList;
    }
}
