package com.ironsource;

import com.ironsource.InterfaceC3384F7;
import kotlin.NoWhenBranchMatchedException;
import p000.AbstractC10379bz0;
import p000.Ti2;

/* renamed from: com.ironsource.T3 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C3631T3 implements InterfaceC3384F7, InterfaceC3384F7.a {

    /* renamed from: a */
    private final C5350td f29873a;

    /* renamed from: b */
    private final C3536Nf f29874b;

    /* renamed from: com.ironsource.T3$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f29875a;

        static {
            int[] iArr = new int[EnumC3703X3.values().length];
            try {
                iArr[EnumC3703X3.f30169a.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC3703X3.f30170b.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC3703X3.f30171c.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f29875a = iArr;
        }
    }

    public C3631T3() {
        this(null, null, null, 7, null);
    }

    @Override // com.ironsource.InterfaceC3384F7
    /* renamed from: a */
    public synchronized C3667V3 mo18343a(String str) {
        AbstractC10379bz0.m10865q(str, "identifier");
        C3667V3 mo18343a = this.f29873a.mo18343a(str);
        if (mo18343a.m19915d()) {
            return mo18343a;
        }
        return this.f29874b.mo18343a(str);
    }

    @Override // com.ironsource.InterfaceC3384F7.a
    /* renamed from: b */
    public synchronized void mo18345b(String str) {
        AbstractC10379bz0.m10865q(str, "identifier");
        this.f29873a.mo18345b(str);
        this.f29874b.mo18345b(str);
    }

    public C3631T3(InterfaceC3363E4 interfaceC3363E4, InterfaceC3743Z7 interfaceC3743Z7, InterfaceC5014g9 interfaceC5014g9) {
        AbstractC10379bz0.m10865q(interfaceC3363E4, "currentTimeProvider");
        AbstractC10379bz0.m10865q(interfaceC3743Z7, "pacingDataRepository");
        AbstractC10379bz0.m10865q(interfaceC5014g9, "showCountDataRepository");
        this.f29873a = new C5350td(interfaceC3363E4, interfaceC3743Z7);
        this.f29874b = new C3536Nf(interfaceC3363E4, interfaceC5014g9);
    }

    @Override // com.ironsource.InterfaceC3384F7.a
    /* renamed from: a */
    public synchronized Object mo18344a(String str, EnumC3703X3 enumC3703X3, InterfaceC3348D7 interfaceC3348D7) {
        Object mo18344a;
        try {
            AbstractC10379bz0.m10865q(str, "identifier");
            AbstractC10379bz0.m10865q(enumC3703X3, "cappingType");
            AbstractC10379bz0.m10865q(interfaceC3348D7, "cappingConfig");
            int i = a.f29875a[enumC3703X3.ordinal()];
            if (i == 1) {
                mo18344a = this.f29873a.mo18344a(str, enumC3703X3, interfaceC3348D7);
            } else if (i == 2) {
                mo18344a = this.f29874b.mo18344a(str, enumC3703X3, interfaceC3348D7);
            } else if (i == 3) {
                mo18344a = Ti2.f14964a;
            } else {
                throw new NoWhenBranchMatchedException();
            }
        } catch (Throwable th) {
            throw th;
        }
        return mo18344a;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public /* synthetic */ C3631T3(com.ironsource.InterfaceC3363E4 r8, com.ironsource.InterfaceC3743Z7 r9, com.ironsource.InterfaceC5014g9 r10, int r11, kotlin.jvm.internal.DefaultConstructorMarker r12) {
        /*
            r7 = this;
            r12 = r11 & 1
            if (r12 == 0) goto L9
            com.ironsource.E4$a r8 = new com.ironsource.E4$a
            r8.<init>()
        L9:
            r12 = r11 & 2
            java.lang.String r0 = "getApplicationContext(...)"
            if (r12 == 0) goto L29
            com.ironsource.ud r9 = new com.ironsource.ud
            com.ironsource.Hf r1 = new com.ironsource.Hf
            com.ironsource.environment.ContextProvider r12 = com.ironsource.environment.ContextProvider.getInstance()
            android.content.Context r2 = r12.getApplicationContext()
            p000.AbstractC10379bz0.m10864p(r2, r0)
            r5 = 4
            r6 = 0
            java.lang.String r3 = "pacing_service"
            r4 = 0
            r1.<init>(r2, r3, r4, r5, r6)
            r9.<init>(r1)
        L29:
            r11 = r11 & 4
            if (r11 == 0) goto L47
            com.ironsource.Lf r10 = new com.ironsource.Lf
            com.ironsource.Hf r1 = new com.ironsource.Hf
            com.ironsource.environment.ContextProvider r11 = com.ironsource.environment.ContextProvider.getInstance()
            android.content.Context r2 = r11.getApplicationContext()
            p000.AbstractC10379bz0.m10864p(r2, r0)
            r5 = 4
            r6 = 0
            java.lang.String r3 = "capping_service"
            r4 = 0
            r1.<init>(r2, r3, r4, r5, r6)
            r10.<init>(r1)
        L47:
            r7.<init>(r8, r9, r10)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.C3631T3.<init>(com.ironsource.E4, com.ironsource.Z7, com.ironsource.g9, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
