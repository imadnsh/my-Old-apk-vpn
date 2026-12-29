package com.ironsource;

import com.ironsource.InterfaceC4935c9;
import com.ironsource.mediationsdk.IronSource;
import java.util.HashMap;
import java.util.Map;
import p000.EnumC12072mN0;
import p000.Uw2;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.ironsource.sf */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public class C5333sf implements InterfaceC4935c9, InterfaceC4935c9.a {

    /* renamed from: c */
    private static final int f37806c = 1;

    /* renamed from: a */
    private final Map<IronSource.EnumC5137a, Integer> f37807a = new HashMap();

    /* renamed from: b */
    private final C5385va f37808b = new C5385va();

    /* renamed from: com.ironsource.sf$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        static final /* synthetic */ int[] f37809a;

        static {
            int[] iArr = new int[IronSource.EnumC5137a.values().length];
            f37809a = iArr;
            try {
                iArr[IronSource.EnumC5137a.REWARDED_VIDEO.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f37809a[IronSource.EnumC5137a.INTERSTITIAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f37809a[IronSource.EnumC5137a.BANNER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f37809a[IronSource.EnumC5137a.NATIVE_AD.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public C5333sf() {
        for (IronSource.EnumC5137a enumC5137a : IronSource.EnumC5137a.values()) {
            m24183a(enumC5137a, 1);
        }
    }

    /* renamed from: a */
    private void m24183a(IronSource.EnumC5137a enumC5137a, int i) {
        this.f37807a.put(enumC5137a, Integer.valueOf(i));
        int i2 = a.f37809a[enumC5137a.ordinal()];
        if (i2 == 1) {
            this.f37808b.m24528d(i);
            return;
        }
        if (i2 == 2) {
            this.f37808b.m24526b(i);
        } else if (i2 == 3) {
            this.f37808b.m24525a(i);
        } else {
            if (i2 != 4) {
                return;
            }
            this.f37808b.m24527c(i);
        }
    }

    @Override // com.ironsource.InterfaceC4935c9.a
    /* renamed from: b */
    public synchronized void mo21299b(IronSource.EnumC5137a enumC5137a) {
        if (enumC5137a == null) {
            return;
        }
        m24183a(enumC5137a, this.f37807a.get(enumC5137a).intValue() + 1);
    }

    @Override // com.ironsource.InterfaceC4935c9
    /* renamed from: a */
    public synchronized int mo21297a(IronSource.EnumC5137a enumC5137a) {
        int i = -1;
        if (enumC5137a == null) {
            return -1;
        }
        Integer num = this.f37807a.get(enumC5137a);
        if (num != null) {
            i = num.intValue();
        }
        return i;
    }

    @Override // com.ironsource.InterfaceC4935c9
    /* renamed from: a */
    public int mo21298a(EnumC12072mN0 enumC12072mN0) {
        if (enumC12072mN0 == null) {
            return -1;
        }
        return mo21297a(Uw2.m7538a(enumC12072mN0)) - 1;
    }
}
