package com.ironsource;

import com.ironsource.InterfaceC3762a8;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC10379bz0;
import p000.EnumC12072mN0;

/* renamed from: com.ironsource.Ed */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C3372Ed implements InterfaceC3762a8, InterfaceC3762a8.a {

    /* renamed from: a */
    private final C3631T3 f28346a;

    /* renamed from: b */
    private final C4931c5 f28347b;

    /* renamed from: com.ironsource.Ed$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f28348a;

        static {
            int[] iArr = new int[EnumC3703X3.values().length];
            try {
                iArr[EnumC3703X3.f30171c.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC3703X3.f30169a.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC3703X3.f30170b.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f28348a = iArr;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C3372Ed() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    @Override // com.ironsource.InterfaceC3762a8
    /* renamed from: a */
    public synchronized C3667V3 mo18229a(String str, EnumC12072mN0 enumC12072mN0) {
        AbstractC10379bz0.m10865q(str, "placementName");
        AbstractC10379bz0.m10865q(enumC12072mN0, C5216o9.f36907f);
        String m18721a = new C3462Jd(str, enumC12072mN0).m18721a();
        C3667V3 mo18343a = this.f28347b.mo18343a(m18721a);
        if (mo18343a.m19915d()) {
            return mo18343a;
        }
        return this.f28346a.mo18343a(m18721a);
    }

    @Override // com.ironsource.InterfaceC3762a8.a
    /* renamed from: b */
    public synchronized void mo18231b(String str, EnumC12072mN0 enumC12072mN0) {
        AbstractC10379bz0.m10865q(str, "placementName");
        AbstractC10379bz0.m10865q(enumC12072mN0, C5216o9.f36907f);
        String m18721a = new C3462Jd(str, enumC12072mN0).m18721a();
        if (!this.f28347b.mo18343a(m18721a).m19915d()) {
            this.f28346a.mo18345b(m18721a);
        }
    }

    public C3372Ed(C3631T3 c3631t3, C4931c5 c4931c5) {
        AbstractC10379bz0.m10865q(c3631t3, "cappingService");
        AbstractC10379bz0.m10865q(c4931c5, "deliveryHandler");
        this.f28346a = c3631t3;
        this.f28347b = c4931c5;
    }

    public /* synthetic */ C3372Ed(C3631T3 c3631t3, C4931c5 c4931c5, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? new C3631T3(null, null, null, 7, null) : c3631t3, (i & 2) != 0 ? new C4931c5() : c4931c5);
    }

    @Override // com.ironsource.InterfaceC3762a8.a
    /* renamed from: a */
    public synchronized Object mo18230a(String str, EnumC12072mN0 enumC12072mN0, EnumC3703X3 enumC3703X3, InterfaceC3348D7 interfaceC3348D7) {
        Object mo18344a;
        try {
            AbstractC10379bz0.m10865q(str, "placementName");
            AbstractC10379bz0.m10865q(enumC12072mN0, C5216o9.f36907f);
            AbstractC10379bz0.m10865q(enumC3703X3, "cappingType");
            AbstractC10379bz0.m10865q(interfaceC3348D7, "cappingConfig");
            String m18721a = new C3462Jd(str, enumC12072mN0).m18721a();
            int i = a.f28348a[enumC3703X3.ordinal()];
            if (i != 1) {
                if (i != 2 && i != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                mo18344a = this.f28346a.mo18344a(m18721a, enumC3703X3, interfaceC3348D7);
            } else {
                mo18344a = this.f28347b.mo18344a(m18721a, enumC3703X3, interfaceC3348D7);
            }
        } catch (Throwable th) {
            throw th;
        }
        return mo18344a;
    }
}
