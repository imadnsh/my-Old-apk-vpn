package com.ironsource;

import com.ironsource.C5115lf;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import org.json.JSONObject;
import p000.AbstractC10379bz0;
import p000.EnumC12828qz0;

/* renamed from: com.ironsource.D9 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C3350D9 {

    /* renamed from: com.ironsource.D9$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f28284a;

        static {
            int[] iArr = new int[EnumC12828qz0.values().length];
            try {
                EnumC12828qz0 enumC12828qz0 = EnumC12828qz0.f55878a;
                iArr[0] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                EnumC12828qz0 enumC12828qz02 = EnumC12828qz0.f55878a;
                iArr[1] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                EnumC12828qz0 enumC12828qz03 = EnumC12828qz0.f55878a;
                iArr[2] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f28284a = iArr;
        }
    }

    /* renamed from: a */
    public final void m18121a(Runnable runnable) {
        AbstractC10379bz0.m10865q(runnable, "runnable");
        C5032h8.m21877a(C5032h8.f35160a, runnable, 0L, 2, (Object) null);
    }

    /* renamed from: b */
    public final void m18124b(Runnable runnable) {
        AbstractC10379bz0.m10865q(runnable, "callback");
        C5032h8.f35160a.mo21886a(runnable);
    }

    /* renamed from: a */
    public final IronSource.EnumC5137a[] m18122a(List<? extends EnumC12828qz0> list) {
        AbstractC10379bz0.m10865q(list, "adFormats");
        ArrayList arrayList = new ArrayList();
        Iterator<? extends EnumC12828qz0> it = list.iterator();
        while (it.hasNext()) {
            int i = a.f28284a[it.next().ordinal()];
            if (i == 1) {
                arrayList.add(IronSource.EnumC5137a.BANNER);
            } else if (i == 2) {
                arrayList.add(IronSource.EnumC5137a.INTERSTITIAL);
            } else {
                if (i != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                arrayList.add(IronSource.EnumC5137a.REWARDED_VIDEO);
            }
        }
        return (IronSource.EnumC5137a[]) arrayList.toArray(new IronSource.EnumC5137a[0]);
    }

    /* renamed from: b */
    public final C3463Je m18123b(C3463Je c3463Je) {
        AbstractC10379bz0.m10865q(c3463Je, "error");
        return c3463Je.m18726c() == 2080 ? new C3463Je(c3463Je.m18726c(), "serverResponseIsNotValid") : c3463Je;
    }

    /* renamed from: a */
    public final IronSourceError m18117a(C3463Je c3463Je) {
        AbstractC10379bz0.m10865q(c3463Je, "error");
        if (c3463Je.m18726c() != 2070 && c3463Je.m18726c() != 2110) {
            if (c3463Je.m18726c() != 2080 && c3463Je.m18726c() != 2100) {
                if (c3463Je.m18726c() == 2090) {
                    return C3472K5.f28828a.m18802a();
                }
                return new IronSourceError(510, c3463Je.m18727d());
            }
            return C3472K5.f28828a.m18808c();
        }
        return C3472K5.f28828a.m18805b();
    }

    /* renamed from: a */
    public final void m18119a(long j, C5115lf.a aVar) {
        AbstractC10379bz0.m10865q(aVar, "responseOrigin");
        JSONObject m23043b = IronSourceUtils.m23043b(true);
        try {
            m23043b.put("isMultipleAdObjects", 1);
            m23043b.put("duration", j);
            m23043b.put(IronSourceConstants.EVENTS_EXT1, aVar.m22346b());
        } catch (Exception e) {
            C3327C4.m17884d().m17887a(e);
            IronLog.INTERNAL.error(e.toString());
        }
        C4957dc.f34873x.m21537d().mo20263q().mo17760a(new C3526N5(EnumC3544O5.f29219S, m23043b));
    }

    /* renamed from: a */
    public final void m18120a(C3463Je c3463Je, long j) {
        AbstractC10379bz0.m10865q(c3463Je, "error");
        JSONObject m23043b = IronSourceUtils.m23043b(true);
        try {
            m23043b.put("errorCode", c3463Je.m18726c());
            m23043b.put("reason", c3463Je.m18727d());
            m23043b.put("duration", j);
            m23043b.put("isMultipleAdObjects", 1);
        } catch (Exception e) {
            C3327C4.m17884d().m17887a(e);
            IronLog.INTERNAL.error(e.toString());
        }
        C4957dc.f34873x.m21537d().mo20263q().mo17760a(new C3526N5(EnumC3544O5.f29211R, m23043b));
    }

    /* renamed from: a */
    public final void m18118a(long j, long j2, long j3, long j4, long j5) {
        JSONObject m23043b = IronSourceUtils.m23043b(true);
        try {
            m23043b.put(IronSourceConstants.EVENTS_EXT1, "parsingDurationMs=" + j + ";javaHeapKb=" + j2 + ";nativeHeapKb=" + j3 + ";sharedOtherKb=" + j4 + ";initResponseJsonSizeKb=" + j5);
        } catch (Exception e) {
            C3327C4.m17884d().m17887a(e);
            IronLog.INTERNAL.error(e.toString());
        }
        C4957dc.f34873x.m21537d().mo20263q().mo17760a(new C3526N5(EnumC3544O5.f29255W3, m23043b));
    }
}
