package com.ironsource;

import android.content.Context;
import android.text.TextUtils;
import com.ironsource.InterfaceC4934c8;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import java.util.Calendar;
import java.util.TimeZone;

/* renamed from: com.ironsource.Gd */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class C3408Gd implements InterfaceC4934c8, InterfaceC4934c8.a {

    /* renamed from: a */
    private static final String f28531a = "CappingManager.IS_DELIVERY_ENABLED";

    /* renamed from: b */
    private static final String f28532b = "CappingManager.IS_CAPPING_ENABLED";

    /* renamed from: c */
    private static final String f28533c = "CappingManager.IS_PACING_ENABLED";

    /* renamed from: d */
    private static final String f28534d = "CappingManager.MAX_NUMBER_OF_SHOWS";

    /* renamed from: e */
    private static final String f28535e = "CappingManager.CAPPING_TYPE";

    /* renamed from: f */
    private static final String f28536f = "CappingManager.SECONDS_BETWEEN_SHOWS";

    /* renamed from: g */
    private static final String f28537g = "CappingManager.CURRENT_NUMBER_OF_SHOWS";

    /* renamed from: h */
    private static final String f28538h = "CappingManager.CAPPING_TIME_THRESHOLD";

    /* renamed from: i */
    private static final String f28539i = "CappingManager.TIME_OF_THE_PREVIOUS_SHOW";

    /* renamed from: com.ironsource.Gd$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        static final /* synthetic */ int[] f28540a;

        static {
            int[] iArr = new int[EnumC3426Hd.values().length];
            f28540a = iArr;
            try {
                iArr[EnumC3426Hd.PER_DAY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f28540a[EnumC3426Hd.PER_HOUR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* renamed from: com.ironsource.Gd$b */
    public enum b {
        CAPPED_PER_DELIVERY,
        CAPPED_PER_COUNT,
        CAPPED_PER_PACE,
        NOT_CAPPED
    }

    @Override // com.ironsource.InterfaceC4934c8
    /* renamed from: a */
    public synchronized b mo18442a(Context context, AbstractC3344D3 abstractC3344D3, IronSource.EnumC5137a enumC5137a) {
        if (context == null) {
            return b.NOT_CAPPED;
        }
        if (abstractC3344D3 == null) {
            return b.NOT_CAPPED;
        }
        String m18437a = m18437a(enumC5137a);
        if (abstractC3344D3.m18020c() == null) {
            return b.NOT_CAPPED;
        }
        if (abstractC3344D3.m18017a() == null) {
            return b.NOT_CAPPED;
        }
        return m18441b(context, m18437a, abstractC3344D3.m18020c());
    }

    @Override // com.ironsource.InterfaceC4934c8.a
    /* renamed from: b */
    public synchronized void mo18444b(Context context, AbstractC3344D3 abstractC3344D3, IronSource.EnumC5137a enumC5137a) {
        if (context == null || abstractC3344D3 == null) {
            return;
        }
        C3354Dd m18017a = abstractC3344D3.m18017a();
        if (m18017a == null) {
            return;
        }
        m18440a(context, m18437a(enumC5137a), abstractC3344D3.m18020c(), m18017a);
    }

    @Override // com.ironsource.InterfaceC4934c8
    /* renamed from: c */
    public synchronized boolean mo18445c(Context context, AbstractC3344D3 abstractC3344D3, IronSource.EnumC5137a enumC5137a) {
        return mo18442a(context, abstractC3344D3, enumC5137a) != b.NOT_CAPPED;
    }

    /* renamed from: b */
    private b m18441b(Context context, String str, String str2) {
        long currentTimeMillis = System.currentTimeMillis();
        if (!IronSourceUtils.m23034a(context, m18438a(str, f28531a, str2), true)) {
            return b.CAPPED_PER_DELIVERY;
        }
        if (IronSourceUtils.m23034a(context, m18438a(str, f28533c, str2), false)) {
            if (currentTimeMillis - IronSourceUtils.m23022a(context, m18438a(str, f28539i, str2), 0L) < IronSourceUtils.m23021a(context, m18438a(str, f28536f, str2), 0) * 1000) {
                return b.CAPPED_PER_PACE;
            }
        }
        if (IronSourceUtils.m23034a(context, m18438a(str, f28532b, str2), false)) {
            int m23021a = IronSourceUtils.m23021a(context, m18438a(str, f28534d, str2), 0);
            String m18438a = m18438a(str, f28537g, str2);
            int m23021a2 = IronSourceUtils.m23021a(context, m18438a, 0);
            String m18438a2 = m18438a(str, f28538h, str2);
            if (currentTimeMillis >= IronSourceUtils.m23022a(context, m18438a2, 0L)) {
                IronSourceUtils.m23044b(context, m18438a, 0);
                IronSourceUtils.m23045b(context, m18438a2, 0L);
            } else if (m23021a2 >= m23021a) {
                return b.CAPPED_PER_COUNT;
            }
        }
        return b.NOT_CAPPED;
    }

    @Override // com.ironsource.InterfaceC4934c8.a
    /* renamed from: a */
    public synchronized void mo18443a(Context context, String str, IronSource.EnumC5137a enumC5137a) {
        if (context == null) {
            return;
        }
        if (str == null) {
            return;
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        m18439a(context, m18437a(enumC5137a), str);
    }

    /* renamed from: a */
    private String m18438a(String str, String str2, String str3) {
        return str + "_" + str2 + "_" + str3;
    }

    /* renamed from: a */
    private void m18439a(Context context, String str, String str2) {
        EnumC3426Hd enumC3426Hd;
        int i = 0;
        if (IronSourceUtils.m23034a(context, m18438a(str, f28533c, str2), false)) {
            IronSourceUtils.m23045b(context, m18438a(str, f28539i, str2), System.currentTimeMillis());
        }
        if (IronSourceUtils.m23034a(context, m18438a(str, f28532b, str2), false)) {
            String m18438a = m18438a(str, f28537g, str2);
            int m23021a = IronSourceUtils.m23021a(context, m18438a, 0);
            if (m23021a == 0) {
                String m23050c = IronSourceUtils.m23050c(context, m18438a(str, f28535e, str2), EnumC3426Hd.PER_DAY.toString());
                EnumC3426Hd[] values = EnumC3426Hd.values();
                int length = values.length;
                while (true) {
                    if (i >= length) {
                        enumC3426Hd = null;
                        break;
                    }
                    enumC3426Hd = values[i];
                    if (enumC3426Hd.f28589a.equals(m23050c)) {
                        break;
                    } else {
                        i++;
                    }
                }
                IronSourceUtils.m23045b(context, m18438a(str, f28538h, str2), m18436a(enumC3426Hd));
            }
            IronSourceUtils.m23044b(context, m18438a, m23021a + 1);
        }
    }

    /* renamed from: a */
    private long m18436a(EnumC3426Hd enumC3426Hd) {
        Calendar calendar = Calendar.getInstance(TimeZone.getTimeZone("UTC"));
        int i = a.f28540a[enumC3426Hd.ordinal()];
        if (i == 1) {
            calendar.set(14, 0);
            calendar.set(13, 0);
            calendar.set(12, 0);
            calendar.set(11, 0);
            calendar.add(6, 1);
        } else if (i == 2) {
            calendar.set(14, 0);
            calendar.set(13, 0);
            calendar.set(12, 0);
            calendar.add(11, 1);
        }
        return calendar.getTimeInMillis();
    }

    /* renamed from: a */
    private void m18440a(Context context, String str, String str2, C3354Dd c3354Dd) {
        boolean m18144e = c3354Dd.m18144e();
        IronSourceUtils.m23046b(context, m18438a(str, f28531a, str2), m18144e);
        if (m18144e) {
            boolean m18143d = c3354Dd.m18143d();
            IronSourceUtils.m23046b(context, m18438a(str, f28532b, str2), m18143d);
            if (m18143d) {
                IronSourceUtils.m23044b(context, m18438a(str, f28534d, str2), c3354Dd.m18141b());
                IronSourceUtils.m23068f(context, m18438a(str, f28535e, str2), c3354Dd.m18140a().toString());
            }
            boolean m18145f = c3354Dd.m18145f();
            IronSourceUtils.m23046b(context, m18438a(str, f28533c, str2), m18145f);
            if (m18145f) {
                IronSourceUtils.m23044b(context, m18438a(str, f28536f, str2), c3354Dd.m18142c());
            }
        }
    }

    /* renamed from: a */
    private String m18437a(IronSource.EnumC5137a enumC5137a) {
        if (enumC5137a == IronSource.EnumC5137a.REWARDED_VIDEO) {
            return IronSourceConstants.REWARDED_VIDEO_AD_UNIT;
        }
        if (enumC5137a == IronSource.EnumC5137a.INTERSTITIAL) {
            return "Interstitial";
        }
        if (enumC5137a == IronSource.EnumC5137a.BANNER) {
            return "Banner";
        }
        if (enumC5137a == IronSource.EnumC5137a.NATIVE_AD) {
            return IronSourceConstants.NATIVE_AD_UNIT;
        }
        return enumC5137a.toString();
    }
}
