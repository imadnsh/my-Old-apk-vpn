package com.speedchecker.android.sdk.Services;

import android.app.Service;
import android.content.Intent;
import android.location.Location;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import androidx.media3.common.C1848C;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.speedchecker.android.sdk.Models.LocationHelperType;
import com.speedchecker.android.sdk.Public.EDebug;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Timer;
import p000.C10251bA2;
import p000.C11707k62;
import p000.C13132sr2;
import p000.C7623lf;
import p000.HandlerC0745L6;
import p000.HandlerThreadC13476ux2;
import p000.InterfaceC13313tx2;
import p000.Or2;
import p000.RunnableC10668dm1;
import p000.Sw2;
import p000.V92;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class PassiveMeasurementsService extends Service {

    /* renamed from: p */
    public static boolean f41279p;

    /* renamed from: q */
    public static boolean f41280q;

    /* renamed from: m */
    public Timer f41302m;

    /* renamed from: o */
    public long f41304o;

    /* renamed from: r */
    public static Double f41281r = Double.valueOf(1.0d);

    /* renamed from: s */
    public static Double f41282s = Double.valueOf(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE);

    /* renamed from: t */
    public static String f41283t = null;

    /* renamed from: u */
    public static Long f41284u = 60L;

    /* renamed from: v */
    public static Integer f41285v = 10;

    /* renamed from: w */
    public static Integer f41286w = null;

    /* renamed from: x */
    public static Integer f41287x = null;

    /* renamed from: y */
    public static volatile boolean f41288y = false;

    /* renamed from: z */
    public static volatile boolean f41289z = false;

    /* renamed from: A */
    public static Long f41273A = null;

    /* renamed from: B */
    public static Long f41274B = null;

    /* renamed from: C */
    public static Long f41275C = null;

    /* renamed from: D */
    public static boolean f41276D = true;

    /* renamed from: E */
    public static final ArrayList f41277E = new ArrayList();

    /* renamed from: F */
    public static int f41278F = 0;

    /* renamed from: a */
    public long f41290a = 10000;

    /* renamed from: b */
    public final Messenger f41291b = new Messenger(new HandlerC0745L6(this, 3));

    /* renamed from: c */
    public Thread f41292c = null;

    /* renamed from: d */
    public Thread f41293d = null;

    /* renamed from: e */
    public HandlerThreadC13476ux2 f41294e = null;

    /* renamed from: f */
    public InterfaceC13313tx2 f41295f = null;

    /* renamed from: g */
    public C13132sr2 f41296g = null;

    /* renamed from: h */
    public boolean f41297h = false;

    /* renamed from: i */
    public C7623lf f41298i = null;

    /* renamed from: j */
    public C11707k62 f41299j = null;

    /* renamed from: k */
    public Location f41300k = null;

    /* renamed from: l */
    public Long f41301l = Long.valueOf(System.currentTimeMillis());

    /* renamed from: n */
    public int f41303n = 0;

    /* renamed from: a */
    public final void m27059a() {
        EDebug.m27038l("@ PassiveMeasurementsService: Start passive location updates");
        InterfaceC13313tx2 m5409a = Or2.m5409a(getApplicationContext(), LocationHelperType.SC_PASSIVE);
        this.f41295f = m5409a;
        C13132sr2 c13132sr2 = new C13132sr2(this, 23);
        this.f41296g = c13132sr2;
        m5409a.mo5076a(10000L, c13132sr2);
        this.f41297h = true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x001e, code lost:
    
        if (java.lang.System.currentTimeMillis() > com.speedchecker.android.sdk.Services.PassiveMeasurementsService.f41274B.longValue()) goto L9;
     */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean m27060b() {
        /*
            r7 = this;
            r0 = 0
            android.content.Context r1 = r7.getApplicationContext()     // Catch: java.lang.Exception -> L22
            java.lang.Boolean r1 = p000.Sw2.m6832Q(r1)     // Catch: java.lang.Exception -> L22
            r2 = 1
            if (r1 == 0) goto L24
            boolean r1 = r1.booleanValue()     // Catch: java.lang.Exception -> L22
            if (r1 == 0) goto L24
            long r3 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Exception -> L22
            java.lang.Long r1 = com.speedchecker.android.sdk.Services.PassiveMeasurementsService.f41274B     // Catch: java.lang.Exception -> L22
            long r5 = r1.longValue()     // Catch: java.lang.Exception -> L22
            int r1 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r1 <= 0) goto L33
        L20:
            r0 = r2
            goto L33
        L22:
            r1 = move-exception
            goto L58
        L24:
            long r3 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Exception -> L22
            java.lang.Long r1 = com.speedchecker.android.sdk.Services.PassiveMeasurementsService.f41273A     // Catch: java.lang.Exception -> L22
            long r5 = r1.longValue()     // Catch: java.lang.Exception -> L22
            int r1 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r1 <= 0) goto L33
            goto L20
        L33:
            vy2 r1 = p000.C13642vy2.m35254b()     // Catch: java.lang.Exception -> L22
            android.content.Context r3 = r7.getApplicationContext()     // Catch: java.lang.Exception -> L22
            Tp r1 = r1.m35255a(r3)     // Catch: java.lang.Exception -> L22
            boolean r1 = r1.f14998c     // Catch: java.lang.Exception -> L22
            if (r1 == 0) goto L57
            java.lang.String r1 = "!!! PassiveMeasurementsService::startCounterThread: reachMaxCollectionTime == true"
            com.speedchecker.android.sdk.Public.EDebug.m27038l(r1)     // Catch: java.lang.Exception -> L22
            Oz2 r1 = p000.Oz2.m5474b()     // Catch: java.lang.Exception -> L22
            android.content.Context r3 = r7.getApplicationContext()     // Catch: java.lang.Exception -> L22
            Lz2 r4 = p000.Lz2.f9069a     // Catch: java.lang.Exception -> L22
            r5 = 0
            r1.m5478d(r3, r4, r5)     // Catch: java.lang.Exception -> L22
            return r2
        L57:
            return r0
        L58:
            com.speedchecker.android.sdk.Public.EDebug.m27040l(r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.speedchecker.android.sdk.Services.PassiveMeasurementsService.m27060b():boolean");
    }

    /* renamed from: c */
    public final void m27061c() {
        EDebug.m27038l("!!! PassiveService timeout. KILL SERVICE!");
        try {
            HandlerThreadC13476ux2 handlerThreadC13476ux2 = this.f41294e;
            if (handlerThreadC13476ux2 != null) {
                Message message = new Message();
                message.what = 2;
                handlerThreadC13476ux2.f58735a.sendMessage(message);
                Thread.sleep(C1848C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS);
            }
        } catch (Exception e) {
            EDebug.m27040l(e);
        }
        m27062d();
    }

    /* renamed from: d */
    public final void m27062d() {
        try {
            Timer timer = this.f41302m;
            if (timer != null) {
                timer.cancel();
                this.f41302m = null;
            }
        } catch (Exception unused) {
        }
        try {
            EDebug.m27038l("@@@ PassiveMeasurementsService::finishService()");
            InterfaceC13313tx2 interfaceC13313tx2 = this.f41295f;
            if (interfaceC13313tx2 != null) {
                interfaceC13313tx2.mo5075a();
            }
            HandlerThreadC13476ux2 handlerThreadC13476ux2 = this.f41294e;
            if (handlerThreadC13476ux2 != null) {
                handlerThreadC13476ux2.quit();
            }
            InterfaceC13313tx2 interfaceC13313tx22 = this.f41295f;
            if (interfaceC13313tx22 != null) {
                interfaceC13313tx22.mo5075a();
            }
            Thread thread = this.f41292c;
            if (thread != null) {
                thread.interrupt();
                this.f41292c = null;
            }
            Thread thread2 = this.f41293d;
            if (thread2 != null) {
                thread2.interrupt();
                this.f41293d = null;
            }
            try {
                C7623lf c7623lf = this.f41298i;
                if (c7623lf != null) {
                    unregisterReceiver(c7623lf);
                }
            } catch (Exception unused2) {
            }
            try {
                C11707k62 c11707k62 = this.f41299j;
                if (c11707k62 != null) {
                    unregisterReceiver(c11707k62);
                }
            } catch (Exception unused3) {
            }
            f41277E.clear();
        } catch (Exception e) {
            EDebug.m27040l(e);
        }
        try {
            stopSelf();
            onDestroy();
        } catch (Exception e2) {
            EDebug.m27040l(e2);
        }
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        return this.f41291b.getBinder();
    }

    @Override // android.app.Service
    public final void onCreate() {
        super.onCreate();
        this.f41304o = System.currentTimeMillis();
        f41278F = Sw2.m6835T(getApplicationContext());
        getApplicationContext();
        Thread.setDefaultUncaughtExceptionHandler(new V92(1));
        EDebug.initWritableLogs(getApplicationContext());
        ((HashMap) C10251bA2.m10591A().f21691a).put("F_PM_TOTAL_ACTIVE_TIME", Long.valueOf(System.currentTimeMillis()));
        EDebug.m27038l("PassiveMeasurementsService : Start");
        new Thread(new RunnableC10668dm1(this, 0)).start();
    }

    /* JADX WARN: Can't wrap try/catch for region: R(8:11|(7:30|31|14|15|16|17|18)|13|14|15|16|17|18) */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0054, code lost:
    
        r2 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0055, code lost:
    
        com.speedchecker.android.sdk.Public.EDebug.m27040l(r2);
     */
    @Override // android.app.Service
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onDestroy() {
        /*
            r10 = this;
            bA2 r0 = p000.C10251bA2.m10591A()
            android.content.Context r1 = r10.getApplicationContext()
            java.lang.String r2 = "F_PM_TOTAL_ACTIVE_TIME"
            monitor-enter(r0)
            long r3 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> L43 java.lang.Exception -> L4a
            if (r1 == 0) goto L78
            java.lang.Object r5 = r0.f21691a     // Catch: java.lang.Throwable -> L43 java.lang.Exception -> L4a
            java.util.HashMap r5 = (java.util.HashMap) r5     // Catch: java.lang.Throwable -> L43 java.lang.Exception -> L4a
            boolean r5 = r5.containsKey(r2)     // Catch: java.lang.Throwable -> L43 java.lang.Exception -> L4a
            if (r5 == 0) goto L71
            java.lang.Object r5 = r0.f21691a     // Catch: java.lang.Throwable -> L43 java.lang.Exception -> L4a
            java.util.HashMap r5 = (java.util.HashMap) r5     // Catch: java.lang.Throwable -> L43 java.lang.Exception -> L4a
            java.lang.Object r5 = r5.get(r2)     // Catch: java.lang.Throwable -> L43 java.lang.Exception -> L4a
            if (r5 != 0) goto L26
            goto L71
        L26:
            java.lang.Object r5 = r0.f21691a     // Catch: java.lang.Throwable -> L43 java.lang.Exception -> L4a
            java.util.HashMap r5 = (java.util.HashMap) r5     // Catch: java.lang.Throwable -> L43 java.lang.Exception -> L4a
            java.lang.Object r5 = r5.get(r2)     // Catch: java.lang.Throwable -> L43 java.lang.Exception -> L4a
            java.lang.Long r5 = (java.lang.Long) r5     // Catch: java.lang.Throwable -> L43 java.lang.Exception -> L4a
            long r5 = r5.longValue()     // Catch: java.lang.Throwable -> L43 java.lang.Exception -> L4a
            org.json.JSONObject r7 = r0.m10593B(r1)     // Catch: java.lang.Throwable -> L43 java.lang.Exception -> L4a
            boolean r8 = r7.has(r2)     // Catch: java.lang.Throwable -> L43 java.lang.Exception -> L4a
            if (r8 == 0) goto L4c
            long r8 = r7.getLong(r2)     // Catch: java.lang.Throwable -> L43 java.lang.Exception -> L45
            goto L4e
        L43:
            r1 = move-exception
            goto L9a
        L45:
            r8 = move-exception
            com.speedchecker.android.sdk.Public.EDebug.m27040l(r8)     // Catch: java.lang.Throwable -> L43 java.lang.Exception -> L4a
            goto L4c
        L4a:
            r1 = move-exception
            goto L7f
        L4c:
            r8 = 0
        L4e:
            long r3 = r3 - r5
            long r3 = r3 + r8
            r7.put(r2, r3)     // Catch: java.lang.Throwable -> L43 java.lang.Exception -> L54
            goto L58
        L54:
            r2 = move-exception
            com.speedchecker.android.sdk.Public.EDebug.m27040l(r2)     // Catch: java.lang.Throwable -> L43 java.lang.Exception -> L4a
        L58:
            java.lang.String r2 = r7.toString()     // Catch: java.lang.Throwable -> L43 java.lang.Exception -> L4a
            r0.m10596F(r1, r2)     // Catch: java.lang.Throwable -> L43 java.lang.Exception -> L4a
            java.lang.String r1 = "F_PM_TOTAL_ACTIVE_TIME"
            java.lang.Object r2 = r0.f21691a     // Catch: java.lang.Throwable -> L43 java.lang.Exception -> L4a
            java.util.HashMap r2 = (java.util.HashMap) r2     // Catch: java.lang.Throwable -> L43 java.lang.Exception -> L4a
            long r3 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> L43 java.lang.Exception -> L4a
            java.lang.Long r3 = java.lang.Long.valueOf(r3)     // Catch: java.lang.Throwable -> L43 java.lang.Exception -> L4a
            r2.put(r1, r3)     // Catch: java.lang.Throwable -> L43 java.lang.Exception -> L4a
            goto L82
        L71:
            java.lang.String r1 = "@ TimerHelper::saveLap: map != key name"
            com.speedchecker.android.sdk.Public.EDebug.m27038l(r1)     // Catch: java.lang.Throwable -> L43 java.lang.Exception -> L4a
            monitor-exit(r0)
            goto L83
        L78:
            java.lang.String r1 = "@ TimerHelper::saveLap: context == null || name == null"
            com.speedchecker.android.sdk.Public.EDebug.m27038l(r1)     // Catch: java.lang.Throwable -> L43 java.lang.Exception -> L4a
            monitor-exit(r0)
            goto L83
        L7f:
            com.speedchecker.android.sdk.Public.EDebug.m27040l(r1)     // Catch: java.lang.Throwable -> L43
        L82:
            monitor-exit(r0)
        L83:
            Oz2 r0 = p000.Oz2.m5474b()     // Catch: java.lang.Exception -> L92
            android.content.Context r1 = r10.getApplicationContext()     // Catch: java.lang.Exception -> L92
            Lz2 r2 = p000.Lz2.f9086r     // Catch: java.lang.Exception -> L92
            r3 = 0
            r0.m5478d(r1, r2, r3)     // Catch: java.lang.Exception -> L92
            goto L96
        L92:
            r0 = move-exception
            com.speedchecker.android.sdk.Public.EDebug.m27040l(r0)
        L96:
            super.onDestroy()
            return
        L9a:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L43
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.speedchecker.android.sdk.Services.PassiveMeasurementsService.onDestroy():void");
    }

    @Override // android.app.Service, android.content.ComponentCallbacks
    public final void onLowMemory() {
        super.onLowMemory();
        EDebug.m27038l("@@@ PassiveMeasurementsService::onLowMemory()");
        m27062d();
    }

    @Override // android.app.Service
    public final void onTaskRemoved(Intent intent) {
        super.onTaskRemoved(intent);
        m27062d();
    }
}
