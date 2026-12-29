package p000;

import com.google.firebase.analytics.FirebaseAnalytics;

/* renamed from: ft0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C11014ft0 extends AbstractC11992lt0 {

    /* renamed from: b */
    public final InterfaceC10343bn0 f45258b;

    public C11014ft0(InterfaceC10343bn0 interfaceC10343bn0) {
        AbstractC10379bz0.m10865q(interfaceC10343bn0, "_locationManager");
        this.f45258b = interfaceC10343bn0;
    }

    @Override // p000.AbstractC11992lt0
    /* renamed from: a */
    public final String mo29653a() {
        return FirebaseAnalytics.Param.LOCATION;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    @Override // p000.AbstractC11992lt0
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Enum mo29654b(p000.AbstractC0017AF r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof p000.C10851et0
            if (r0 == 0) goto L13
            r0 = r5
            et0 r0 = (p000.C10851et0) r0
            int r1 = r0.f44450h
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f44450h = r1
            goto L18
        L13:
            et0 r0 = new et0
            r0.<init>(r4, r5)
        L18:
            java.lang.Object r5 = r0.f44448f
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r0.f44450h
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            p000.AbstractC13426uh0.m34954S(r5)
            goto L3d
        L27:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L2f:
            p000.AbstractC13426uh0.m34954S(r5)
            r0.f44450h = r3
            bn0 r5 = r4.f45258b
            java.lang.Object r5 = r5.mo423b(r0)
            if (r5 != r1) goto L3d
            return r1
        L3d:
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r5 = r5.booleanValue()
            if (r5 != r3) goto L48
            lt0$a r5 = p000.AbstractC11992lt0.EnumC7639a.PERMISSION_GRANTED
            return r5
        L48:
            if (r5 != 0) goto L4d
            lt0$a r5 = p000.AbstractC11992lt0.EnumC7639a.PERMISSION_DENIED
            return r5
        L4d:
            kotlin.NoWhenBranchMatchedException r5 = new kotlin.NoWhenBranchMatchedException
            r5.<init>()
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C11014ft0.mo29654b(AF):java.lang.Enum");
    }
}
