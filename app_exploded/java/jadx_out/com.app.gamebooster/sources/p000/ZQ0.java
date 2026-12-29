package p000;

import android.content.Context;
import com.onesignal.core.internal.application.impl.ViewTreeObserverOnGlobalLayoutListenerC5477a;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class ZQ0 implements InterfaceC10343bn0, InterfaceC10839ep0 {

    /* renamed from: a */
    public final InterfaceC9864Wl0 f19261a;

    /* renamed from: b */
    public final InterfaceC10028Zm0 f19262b;

    /* renamed from: c */
    public final InterfaceC10180an0 f19263c;

    /* renamed from: d */
    public final C10449cR0 f19264d;

    /* renamed from: e */
    public final InterfaceC8790Co0 f19265e;

    /* renamed from: f */
    public boolean f19266f;

    public ZQ0(InterfaceC9864Wl0 interfaceC9864Wl0, InterfaceC10028Zm0 interfaceC10028Zm0, InterfaceC10180an0 interfaceC10180an0, C10449cR0 c10449cR0, InterfaceC8790Co0 interfaceC8790Co0) {
        AbstractC10379bz0.m10865q(interfaceC9864Wl0, "_applicationService");
        AbstractC10379bz0.m10865q(interfaceC10028Zm0, "_capturer");
        AbstractC10379bz0.m10865q(interfaceC10180an0, "_locationController");
        AbstractC10379bz0.m10865q(c10449cR0, "_locationPermissionController");
        AbstractC10379bz0.m10865q(interfaceC8790Co0, "_prefs");
        this.f19261a = interfaceC9864Wl0;
        this.f19262b = interfaceC10028Zm0;
        this.f19263c = interfaceC10180an0;
        this.f19264d = c10449cR0;
        this.f19265e = interfaceC8790Co0;
        Boolean m32326b = ((C11987lr1) interfaceC8790Co0).m32326b("OneSignal", "OS_LOCATION_SHARED", Boolean.FALSE);
        AbstractC10379bz0.m10862n(m32326b);
        this.f19266f = m32326b.booleanValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0057 A[Catch: all -> 0x002d, TRY_LEAVE, TryCatch #0 {all -> 0x002d, blocks: (B:10:0x0029, B:11:0x004f, B:13:0x0057, B:22:0x0044), top: B:7:0x0025 }] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0027  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object m8961d(p000.ZQ0 r6, p000.AbstractC0017AF r7) {
        /*
            r6.getClass()
            boolean r0 = r7 instanceof p000.YQ0
            if (r0 == 0) goto L16
            r0 = r7
            YQ0 r0 = (p000.YQ0) r0
            int r1 = r0.f18566h
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.f18566h = r1
            goto L1b
        L16:
            YQ0 r0 = new YQ0
            r0.<init>(r6, r7)
        L1b:
            java.lang.Object r7 = r0.f18564f
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r0.f18566h
            r3 = 0
            Ti2 r4 = p000.Ti2.f14964a
            r5 = 1
            if (r2 == 0) goto L37
            if (r2 != r5) goto L2f
            p000.AbstractC13426uh0.m34954S(r7)     // Catch: java.lang.Throwable -> L2d
            goto L4f
        L2d:
            r6 = move-exception
            goto L5d
        L2f:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L37:
            p000.AbstractC13426uh0.m34954S(r7)
            boolean r7 = r6.f19266f
            if (r7 != 0) goto L3f
            goto L5c
        L3f:
            java.lang.String r7 = "LocationManager.startGetLocation()"
            p000.PS0.m5634a(r7, r3)
            an0 r6 = r6.f19263c     // Catch: java.lang.Throwable -> L2d
            r0.f18566h = r5     // Catch: java.lang.Throwable -> L2d
            java.lang.Object r7 = r6.mo5357d(r0)     // Catch: java.lang.Throwable -> L2d
            if (r7 != r1) goto L4f
            return r1
        L4f:
            java.lang.Boolean r7 = (java.lang.Boolean) r7     // Catch: java.lang.Throwable -> L2d
            boolean r6 = r7.booleanValue()     // Catch: java.lang.Throwable -> L2d
            if (r6 != 0) goto L5c
            java.lang.String r6 = "LocationManager.startGetLocation: not possible, no location dependency found"
            p000.PS0.m5640g(r6, r3)     // Catch: java.lang.Throwable -> L2d
        L5c:
            return r4
        L5d:
            java.lang.String r7 = "LocationManager.startGetLocation: Location permission exists but there was an error initializing: "
            p000.PS0.m5640g(r7, r6)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.ZQ0.m8961d(ZQ0, AF):java.lang.Object");
    }

    @Override // p000.InterfaceC10343bn0
    /* renamed from: a */
    public final void mo422a(boolean z) {
        PS0.m5634a("LocationManager.setIsShared(value: " + z + ')', null);
        ((C11987lr1) this.f19265e).m32329e(Boolean.valueOf(z), "OneSignal", "OS_LOCATION_SHARED");
        this.f19266f = z;
        if (z) {
            LV1.m4384h0(new UQ0(this, null), true);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    @Override // p000.InterfaceC10343bn0
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object mo423b(p000.InterfaceC8489yF r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof p000.VQ0
            if (r0 == 0) goto L13
            r0 = r7
            VQ0 r0 = (p000.VQ0) r0
            int r1 = r0.f16246i
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f16246i = r1
            goto L18
        L13:
            VQ0 r0 = new VQ0
            r0.<init>(r6, r7)
        L18:
            java.lang.Object r7 = r0.f16244g
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r0.f16246i
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            TE1 r0 = r0.f16243f
            p000.AbstractC13426uh0.m34954S(r7)
            goto L54
        L29:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L31:
            p000.AbstractC13426uh0.m34954S(r7)
            fS0 r7 = p000.EnumC10941fS0.DEBUG
            java.lang.String r2 = "LocationManager.requestPermission()"
            p000.PS0.m5637d(r7, r2)
            TE1 r7 = new TE1
            r7.<init>()
            qj0 r2 = p000.AbstractC11925lV0.f51611a
            WQ0 r4 = new WQ0
            r5 = 0
            r4.<init>(r6, r7, r5)
            r0.f16243f = r7
            r0.f16246i = r3
            java.lang.Object r0 = p000.AbstractC13263th0.m34711c0(r2, r4, r0)
            if (r0 != r1) goto L53
            return r1
        L53:
            r0 = r7
        L54:
            boolean r7 = r0.f14597a
            java.lang.Boolean r7 = java.lang.Boolean.valueOf(r7)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.ZQ0.mo423b(yF):java.lang.Object");
    }

    @Override // p000.InterfaceC10343bn0
    /* renamed from: c */
    public final boolean mo424c() {
        return this.f19266f;
    }

    @Override // p000.InterfaceC10839ep0
    public final void start() {
        this.f19264d.f22501d.mo2069i(this);
        C12243nR0 c12243nR0 = C12243nR0.f53210a;
        Context context = ((ViewTreeObserverOnGlobalLayoutListenerC5477a) this.f19261a).f38468e;
        AbstractC10379bz0.m10862n(context);
        c12243nR0.getClass();
        if (AbstractC6490eM.m29076n(context, "android.permission.ACCESS_FINE_LOCATION") == 0 || AbstractC6490eM.m29076n(context, "android.permission.ACCESS_COARSE_LOCATION") == 0) {
            LV1.m4384h0(new XQ0(this, null), true);
        }
    }
}
