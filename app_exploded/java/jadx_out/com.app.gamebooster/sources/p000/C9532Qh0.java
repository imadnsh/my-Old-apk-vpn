package p000;

import android.location.Location;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.location.LocationListener;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.onesignal.core.internal.application.impl.ViewTreeObserverOnGlobalLayoutListenerC5477a;
import java.io.Closeable;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* renamed from: Qh0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C9532Qh0 implements InterfaceC10180an0 {

    /* renamed from: i */
    public static final C1115a f12599i = new C1115a(null);

    /* renamed from: j */
    public static final int f12600j = 30000;

    /* renamed from: a */
    public final InterfaceC9864Wl0 f12601a;

    /* renamed from: b */
    public final InterfaceC13441um0 f12602b;

    /* renamed from: c */
    public final HandlerThreadC1117c f12603c;

    /* renamed from: d */
    public final C11537j41 f12604d;

    /* renamed from: e */
    public final F20 f12605e;

    /* renamed from: f */
    public C9964Yh0 f12606f;

    /* renamed from: g */
    public C1118d f12607g;

    /* renamed from: h */
    public Location f12608h;

    /* renamed from: Qh0$a */
    public static final class C1115a {
        public /* synthetic */ C1115a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private C1115a() {
        }
    }

    /* renamed from: Qh0$b */
    public static final class C1116b implements GoogleApiClient.ConnectionCallbacks, GoogleApiClient.OnConnectionFailedListener {

        /* renamed from: a */
        public final C9532Qh0 f12609a;

        public C1116b(C9532Qh0 c9532Qh0) {
            AbstractC10379bz0.m10865q(c9532Qh0, "_parent");
            this.f12609a = c9532Qh0;
        }

        @Override // com.google.android.gms.common.api.internal.ConnectionCallbacks
        public final void onConnected(Bundle bundle) {
            PS0.m5634a("GMSLocationController GoogleApiClientListener onConnected", null);
        }

        @Override // com.google.android.gms.common.api.internal.OnConnectionFailedListener
        public final void onConnectionFailed(ConnectionResult connectionResult) {
            AbstractC10379bz0.m10865q(connectionResult, "connectionResult");
            PS0.m5634a("GMSLocationController GoogleApiClientListener onConnectionSuspended connectionResult: " + connectionResult, null);
            LV1.m4384h0(new C9586Rh0(this, null), true);
        }

        @Override // com.google.android.gms.common.api.internal.ConnectionCallbacks
        public final void onConnectionSuspended(int i) {
            PS0.m5634a("GMSLocationController GoogleApiClientListener onConnectionSuspended i: " + i, null);
        }
    }

    /* renamed from: Qh0$c */
    public static final class HandlerThreadC1117c extends HandlerThread {

        /* renamed from: a */
        public final Handler f12610a;

        public HandlerThreadC1117c() {
            super("OSH_LocationHandlerThread");
            start();
            this.f12610a = new Handler(getLooper());
        }
    }

    /* renamed from: Qh0$d */
    public static final class C1118d implements LocationListener, InterfaceC9810Vl0, Closeable {

        /* renamed from: a */
        public final InterfaceC9864Wl0 f12611a;

        /* renamed from: b */
        public final C9532Qh0 f12612b;

        /* renamed from: c */
        public final GoogleApiClient f12613c;

        /* renamed from: d */
        public final InterfaceC13441um0 f12614d;

        /* renamed from: e */
        public final Object f12615e;

        /* renamed from: f */
        public boolean f12616f;

        public C1118d(InterfaceC9864Wl0 interfaceC9864Wl0, C9532Qh0 c9532Qh0, GoogleApiClient googleApiClient, InterfaceC13441um0 interfaceC13441um0) {
            AbstractC10379bz0.m10865q(interfaceC9864Wl0, "_applicationService");
            AbstractC10379bz0.m10865q(c9532Qh0, "_parent");
            AbstractC10379bz0.m10865q(googleApiClient, "googleApiClient");
            AbstractC10379bz0.m10865q(interfaceC13441um0, "_fusedLocationApiWrapper");
            this.f12611a = interfaceC9864Wl0;
            this.f12612b = c9532Qh0;
            this.f12613c = googleApiClient;
            this.f12614d = interfaceC13441um0;
            this.f12615e = new Object();
            if (!googleApiClient.isConnected()) {
                throw new Exception("googleApiClient not connected, cannot listen!");
            }
            ((ViewTreeObserverOnGlobalLayoutListenerC5477a) interfaceC9864Wl0).m24992b(this);
            m6086c(false);
        }

        /* JADX WARN: Can't wrap try/catch for region: R(12:11|12|(2:(1:15)|16)|18|19|20|21|(1:23)|24|(2:26|27)|29|16) */
        /* JADX WARN: Code restructure failed: missing block: B:31:0x0065, code lost:
        
            r7 = move-exception;
         */
        /* JADX WARN: Code restructure failed: missing block: B:33:0x0074, code lost:
        
            p000.PS0.m5640g("FusedLocationApi.requestLocationUpdates failed!", r7);
         */
        /* renamed from: c */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void m6086c(boolean r7) {
            /*
                r6 = this;
                com.google.android.gms.common.api.GoogleApiClient r0 = r6.f12613c
                boolean r0 = r0.isConnected()
                r1 = 0
                if (r0 != 0) goto Lf
                java.lang.String r7 = "Attempt to refresh location request but not currently connected!"
                p000.PS0.m5640g(r7, r1)
                return
            Lf:
                Wl0 r0 = r6.f12611a
                com.onesignal.core.internal.application.impl.a r0 = (com.onesignal.core.internal.application.impl.ViewTreeObserverOnGlobalLayoutListenerC5477a) r0
                boolean r0 = r0.m24995e()
                if (r0 == 0) goto L1d
                r2 = 270000(0x41eb0, double:1.333977E-318)
                goto L20
            L1d:
                r2 = 570000(0x8b290, double:2.816174E-318)
            L20:
                com.google.android.gms.location.LocationRequest r0 = com.google.android.gms.location.LocationRequest.create()
                com.google.android.gms.location.LocationRequest r0 = r0.setFastestInterval(r2)
                com.google.android.gms.location.LocationRequest r0 = r0.setInterval(r2)
                double r2 = (double) r2
                r4 = 4609434218613702656(0x3ff8000000000000, double:1.5)
                double r2 = r2 * r4
                long r2 = (long) r2
                com.google.android.gms.location.LocationRequest r0 = r0.setMaxWaitTime(r2)
                r2 = 102(0x66, float:1.43E-43)
                com.google.android.gms.location.LocationRequest r0 = r0.setPriority(r2)
                java.lang.Object r2 = r6.f12615e
                monitor-enter(r2)
                boolean r3 = r6.f12616f     // Catch: java.lang.Throwable -> L4e
                if (r3 == 0) goto L50
                if (r7 != 0) goto L7b
                um0 r7 = r6.f12614d     // Catch: java.lang.Throwable -> L4e
                com.google.android.gms.common.api.GoogleApiClient r3 = r6.f12613c     // Catch: java.lang.Throwable -> L4e
                mf0 r7 = (p000.C12113mf0) r7     // Catch: java.lang.Throwable -> L4e
                r7.m32501a(r3, r6)     // Catch: java.lang.Throwable -> L4e
                goto L50
            L4e:
                r7 = move-exception
                goto L7d
            L50:
                java.lang.String r7 = "GMSLocationController GoogleApiClient requestLocationUpdates!"
                p000.PS0.m5634a(r7, r1)     // Catch: java.lang.Throwable -> L4e
                com.google.android.gms.common.api.GoogleApiClient r7 = r6.f12613c     // Catch: java.lang.Throwable -> L4e
                p000.AbstractC10379bz0.m10862n(r0)     // Catch: java.lang.Throwable -> L4e
                r1 = 0
                android.os.Looper r3 = android.os.Looper.myLooper()     // Catch: java.lang.Throwable -> L65
                if (r3 != 0) goto L67
                android.os.Looper.prepare()     // Catch: java.lang.Throwable -> L65
                goto L67
            L65:
                r7 = move-exception
                goto L74
            L67:
                boolean r3 = r7.isConnected()     // Catch: java.lang.Throwable -> L65
                if (r3 == 0) goto L79
                com.google.android.gms.location.FusedLocationProviderApi r3 = com.google.android.gms.location.LocationServices.FusedLocationApi     // Catch: java.lang.Throwable -> L65
                r3.requestLocationUpdates(r7, r0, r6)     // Catch: java.lang.Throwable -> L65
                r1 = 1
                goto L79
            L74:
                java.lang.String r0 = "FusedLocationApi.requestLocationUpdates failed!"
                p000.PS0.m5640g(r0, r7)     // Catch: java.lang.Throwable -> L4e
            L79:
                r6.f12616f = r1     // Catch: java.lang.Throwable -> L4e
            L7b:
                monitor-exit(r2)
                return
            L7d:
                monitor-exit(r2)
                throw r7
            */
            throw new UnsupportedOperationException("Method not decompiled: p000.C9532Qh0.C1118d.m6086c(boolean):void");
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
            ((ViewTreeObserverOnGlobalLayoutListenerC5477a) this.f12611a).f38465b.m2068e(this);
            synchronized (this.f12615e) {
                if (this.f12616f) {
                    ((C12113mf0) this.f12614d).m32501a(this.f12613c, this);
                    this.f12616f = false;
                }
            }
        }

        @Override // p000.InterfaceC9810Vl0
        /* renamed from: g */
        public final void mo3149g() {
            PS0.m5637d(EnumC10941fS0.DEBUG, "LocationUpdateListener.onUnfocused()");
            m6086c(false);
        }

        @Override // com.google.android.gms.location.LocationListener
        public final void onLocationChanged(Location location) {
            AbstractC10379bz0.m10865q(location, FirebaseAnalytics.Param.LOCATION);
            PS0.m5634a("GMSLocationController onLocationChanged: " + location, null);
            C9532Qh0.m6084a(this.f12612b, location);
        }

        @Override // p000.InterfaceC9810Vl0
        /* renamed from: p */
        public final void mo3150p(boolean z) {
            PS0.m5637d(EnumC10941fS0.DEBUG, "LocationUpdateListener.onFocus()");
            m6086c(false);
        }
    }

    public C9532Qh0(InterfaceC9864Wl0 interfaceC9864Wl0, InterfaceC13441um0 interfaceC13441um0) {
        AbstractC10379bz0.m10865q(interfaceC9864Wl0, "_applicationService");
        AbstractC10379bz0.m10865q(interfaceC13441um0, "_fusedLocationApiWrapper");
        this.f12601a = interfaceC9864Wl0;
        this.f12602b = interfaceC13441um0;
        this.f12603c = new HandlerThreadC1117c();
        this.f12604d = new C11537j41();
        this.f12605e = new F20();
    }

    /* renamed from: a */
    public static final void m6084a(C9532Qh0 c9532Qh0, Location location) {
        PS0.m5634a("GMSLocationController lastLocation: " + c9532Qh0.f12608h, null);
        c9532Qh0.f12608h = location;
        c9532Qh0.f12605e.m2065a(new C9640Sh0(location));
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x004c A[Catch: all -> 0x0052, TryCatch #0 {all -> 0x0052, blocks: (B:12:0x0048, B:14:0x004c, B:15:0x0054, B:24:0x006a, B:17:0x006c, B:27:0x0067, B:23:0x0058), top: B:11:0x0048, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0058 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m6085b(p000.AbstractC0017AF r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof p000.C9910Xh0
            if (r0 == 0) goto L13
            r0 = r6
            Xh0 r0 = (p000.C9910Xh0) r0
            int r1 = r0.f17889j
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f17889j = r1
            goto L18
        L13:
            Xh0 r0 = new Xh0
            r0.<init>(r5, r6)
        L18:
            java.lang.Object r6 = r0.f17887h
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r0.f17889j
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            j41 r1 = r0.f17886g
            Qh0 r0 = r0.f17885f
            p000.AbstractC13426uh0.m34954S(r6)
            goto L47
        L2b:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L33:
            p000.AbstractC13426uh0.m34954S(r6)
            r0.f17885f = r5
            j41 r6 = r5.f12604d
            r0.f17886g = r6
            r0.f17889j = r3
            java.lang.Object r0 = r6.m31419e(r0)
            if (r0 != r1) goto L45
            return r1
        L45:
            r0 = r5
            r1 = r6
        L47:
            r6 = 0
            Qh0$d r2 = r0.f12607g     // Catch: java.lang.Throwable -> L52
            if (r2 == 0) goto L54
            r2.close()     // Catch: java.lang.Throwable -> L52
            r0.f12607g = r6     // Catch: java.lang.Throwable -> L52
            goto L54
        L52:
            r0 = move-exception
            goto L74
        L54:
            Yh0 r2 = r0.f12606f     // Catch: java.lang.Throwable -> L52
            if (r2 == 0) goto L6c
            java.lang.Class r3 = r2.f18772b     // Catch: java.lang.Throwable -> L66
            java.lang.String r4 = "disconnect"
            java.lang.reflect.Method r3 = r3.getMethod(r4, r6)     // Catch: java.lang.Throwable -> L66
            com.google.android.gms.common.api.GoogleApiClient r2 = r2.f18771a     // Catch: java.lang.Throwable -> L66
            r3.invoke(r2, r6)     // Catch: java.lang.Throwable -> L66
            goto L6a
        L66:
            r2 = move-exception
            r2.printStackTrace()     // Catch: java.lang.Throwable -> L52
        L6a:
            r0.f12606f = r6     // Catch: java.lang.Throwable -> L52
        L6c:
            r0.f12608h = r6     // Catch: java.lang.Throwable -> L52
            r1.m31421g(r6)
            Ti2 r6 = p000.Ti2.f14964a
            return r6
        L74:
            r1.m31421g(r6)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C9532Qh0.m6085b(AF):java.lang.Object");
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
            boolean r0 = r8 instanceof p000.C9694Th0
            if (r0 == 0) goto L13
            r0 = r8
            Th0 r0 = (p000.C9694Th0) r0
            int r1 = r0.f14921i
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f14921i = r1
            goto L18
        L13:
            Th0 r0 = new Th0
            r0.<init>(r7, r8)
        L18:
            java.lang.Object r8 = r0.f14919g
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r0.f14921i
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            TE1 r0 = r0.f14918f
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
            Wh0 r5 = new Wh0
            r6 = 0
            r5.<init>(r7, r2, r8, r6)
            r0.f14918f = r2
            r0.f14921i = r3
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
        throw new UnsupportedOperationException("Method not decompiled: p000.C9532Qh0.mo5357d(yF):java.lang.Object");
    }

    @Override // p000.InterfaceC10180an0
    public final Location getLastLocation() {
        GoogleApiClient googleApiClient;
        C9964Yh0 c9964Yh0 = this.f12606f;
        if (c9964Yh0 == null || (googleApiClient = c9964Yh0.f18771a) == null) {
            return null;
        }
        return ((C12113mf0) this.f12602b).m32502b(googleApiClient);
    }

    @Override // p000.InterfaceC12463om0
    /* renamed from: i */
    public final void mo2069i(Object obj) {
        this.f12605e.mo2069i((TQ0) obj);
    }
}
