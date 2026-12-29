package p000;

import android.location.Location;
import android.os.Handler;
import android.os.HandlerThread;
import com.huawei.hms.location.FusedLocationProviderClient;
import com.huawei.hms.location.LocationCallback;
import com.huawei.hms.location.LocationRequest;
import com.onesignal.core.internal.application.impl.ViewTreeObserverOnGlobalLayoutListenerC5477a;
import java.io.Closeable;

/* renamed from: Ok0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C9430Ok0 implements InterfaceC10180an0 {

    /* renamed from: a */
    public final InterfaceC9864Wl0 f11087a;

    /* renamed from: b */
    public final HandlerThreadC0984a f11088b;

    /* renamed from: c */
    public final C11537j41 f11089c;

    /* renamed from: d */
    public final F20 f11090d;

    /* renamed from: e */
    public FusedLocationProviderClient f11091e;

    /* renamed from: Ok0$a */
    public static final class HandlerThreadC0984a extends HandlerThread {
        public HandlerThreadC0984a() {
            super("OSH_LocationHandlerThread");
            start();
            new Handler(getLooper());
        }
    }

    /* renamed from: Ok0$b */
    public static final class C0985b extends LocationCallback implements InterfaceC9810Vl0, Closeable {

        /* renamed from: a */
        public final C9430Ok0 f11092a;

        /* renamed from: b */
        public final InterfaceC9864Wl0 f11093b;

        /* renamed from: c */
        public final FusedLocationProviderClient f11094c;

        /* renamed from: d */
        public boolean f11095d;

        public C0985b(C9430Ok0 c9430Ok0, InterfaceC9864Wl0 interfaceC9864Wl0, FusedLocationProviderClient fusedLocationProviderClient) {
            AbstractC10379bz0.m10865q(c9430Ok0, "_parent");
            AbstractC10379bz0.m10865q(interfaceC9864Wl0, "_applicationService");
            AbstractC10379bz0.m10865q(fusedLocationProviderClient, "huaweiFusedLocationProviderClient");
            this.f11092a = c9430Ok0;
            this.f11093b = interfaceC9864Wl0;
            this.f11094c = fusedLocationProviderClient;
            ((ViewTreeObserverOnGlobalLayoutListenerC5477a) interfaceC9864Wl0).m24992b(this);
            m5358c();
        }

        /* renamed from: c */
        public final void m5358c() {
            if (this.f11095d) {
                this.f11094c.removeLocationUpdates(this);
            }
            long j = ((ViewTreeObserverOnGlobalLayoutListenerC5477a) this.f11093b).m24995e() ? 270000L : 570000L;
            LocationRequest priority = LocationRequest.create().setFastestInterval(j).setInterval(j).setMaxWaitTime((long) (j * 1.5d)).setPriority(102);
            PS0.m5634a("HMSLocationController Huawei LocationServices requestLocationUpdates!", null);
            this.f11094c.requestLocationUpdates(priority, this, this.f11092a.f11088b.getLooper());
            this.f11095d = true;
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
            ((ViewTreeObserverOnGlobalLayoutListenerC5477a) this.f11093b).f38465b.m2068e(this);
            if (this.f11095d) {
                this.f11094c.removeLocationUpdates(this);
            }
        }

        @Override // p000.InterfaceC9810Vl0
        /* renamed from: g */
        public final void mo3149g() {
            PS0.m5637d(EnumC10941fS0.DEBUG, "LocationUpdateListener.onUnfocused()");
            m5358c();
        }

        @Override // p000.InterfaceC9810Vl0
        /* renamed from: p */
        public final void mo3150p(boolean z) {
            PS0.m5637d(EnumC10941fS0.DEBUG, "LocationUpdateListener.onFocus()");
            m5358c();
        }
    }

    public C9430Ok0(InterfaceC9864Wl0 interfaceC9864Wl0) {
        AbstractC10379bz0.m10865q(interfaceC9864Wl0, "_applicationService");
        this.f11087a = interfaceC9864Wl0;
        this.f11088b = new HandlerThreadC0984a();
        this.f11089c = new C11537j41();
        this.f11090d = new F20();
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    @Override // p000.InterfaceC10180an0
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object mo5357d(p000.InterfaceC8489yF r8) {
        /*
            r7 = this;
            boolean r0 = r8 instanceof p000.C9646Sk0
            if (r0 == 0) goto L13
            r0 = r8
            Sk0 r0 = (p000.C9646Sk0) r0
            int r1 = r0.f14101i
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f14101i = r1
            goto L18
        L13:
            Sk0 r0 = new Sk0
            r0.<init>(r7, r8)
        L18:
            java.lang.Object r8 = r0.f14099g
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r0.f14101i
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            TE1 r0 = r0.f14098f
            p000.AbstractC13426uh0.m34954S(r8)
            goto L56
        L29:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L31:
            p000.AbstractC13426uh0.m34954S(r8)
            YE1 r8 = new YE1
            r8.<init>()
            r8.f18428a = r7
            TE1 r2 = new TE1
            r2.<init>()
            AP r4 = p000.AbstractC0624JU.f7176a
            IO r4 = p000.ExecutorC0554IO.f6345b
            Uk0 r5 = new Uk0
            r6 = 0
            r5.<init>(r7, r2, r8, r6)
            r0.f14098f = r2
            r0.f14101i = r3
            java.lang.Object r8 = p000.AbstractC13263th0.m34711c0(r4, r5, r0)
            if (r8 != r1) goto L55
            return r1
        L55:
            r0 = r2
        L56:
            boolean r8 = r0.f14597a
            java.lang.Boolean r8 = java.lang.Boolean.valueOf(r8)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C9430Ok0.mo5357d(yF):java.lang.Object");
    }

    @Override // p000.InterfaceC10180an0
    public final Location getLastLocation() {
        FusedLocationProviderClient fusedLocationProviderClient = this.f11091e;
        if (fusedLocationProviderClient == null) {
            return null;
        }
        YE1 ye1 = new YE1();
        LV1.m4384h0(new C9592Rk0(fusedLocationProviderClient, ye1, null), true);
        return (Location) ye1.f18428a;
    }

    @Override // p000.InterfaceC12463om0
    /* renamed from: i */
    public final void mo2069i(Object obj) {
        this.f11090d.mo2069i((TQ0) obj);
    }
}
