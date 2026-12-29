package p000;

import android.content.Context;
import android.location.Location;
import android.net.TrafficStats;
import android.os.Bundle;
import android.os.HandlerThread;
import com.speedchecker.android.sdk.Models.DebugCounters;
import com.speedchecker.android.sdk.Models.Passive.PState;
import com.speedchecker.android.sdk.Public.EDebug;
import com.speedchecker.android.sdk.Room.AppDatabase;
import com.speedchecker.android.sdk.Services.PassiveMeasurementsService;
import com.speedchecker.android.sdk.Workers.PassiveWorker;
import com.unity3d.services.UnityAdsConstants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Random;

/* renamed from: ux2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class HandlerThreadC13476ux2 extends HandlerThread {

    /* renamed from: n */
    public static HandlerThreadC13476ux2 f58732n;

    /* renamed from: o */
    public static List f58733o = new ArrayList();

    /* renamed from: p */
    public static final HashMap f58734p = new HashMap();

    /* renamed from: a */
    public HandlerC0745L6 f58735a;

    /* renamed from: b */
    public ArrayList f58736b;

    /* renamed from: c */
    public Context f58737c;

    /* renamed from: d */
    public AppDatabase f58738d;

    /* renamed from: e */
    public Location f58739e;

    /* renamed from: f */
    public long f58740f;

    /* renamed from: g */
    public String f58741g;

    /* renamed from: h */
    public String f58742h;

    /* renamed from: i */
    public String f58743i;

    /* renamed from: j */
    public Thread f58744j;

    /* renamed from: k */
    public Rw2 f58745k;

    /* renamed from: l */
    public volatile boolean f58746l;

    /* renamed from: m */
    public long f58747m;

    public HandlerThreadC13476ux2() {
        super("MainHandlerThread");
        this.f58735a = null;
        this.f58739e = null;
        this.f58740f = 0L;
        this.f58741g = null;
        this.f58742h = null;
        this.f58743i = null;
        this.f58744j = null;
        this.f58746l = false;
    }

    /* renamed from: a */
    public final synchronized void m35014a(String str) {
        if (str != null) {
            try {
                if (!str.isEmpty()) {
                    try {
                        Gw2 gw2 = new Gw2();
                        gw2.f5374b = System.currentTimeMillis();
                        gw2.f5375c = "logPassive";
                        gw2.f5376d = str;
                        this.f58738d.mo27047c().m8354n(gw2);
                        EDebug.m27038l("PassiveMeasurement::insertToDb: JSON -> " + gw2.f5376d);
                        long totalRxBytes = TrafficStats.getTotalRxBytes() + TrafficStats.getTotalTxBytes();
                        float m1699e = Dz2.m1692h(this.f58737c).m1699e("SPROBE_USED_PM_MB_MOBILE_CONNECTION_KEY");
                        if (AbstractC10684dr2.f43665a == 128) {
                            AbstractC11502is2.m31344a(this.f58737c, 1);
                        }
                        if (Sw2.m6824I(this.f58737c) || m1699e < PassiveWorker.f41314i) {
                            AbstractC11502is2.m31344a(this.f58737c, 10);
                        }
                        float totalRxBytes2 = (((TrafficStats.getTotalRxBytes() + TrafficStats.getTotalTxBytes()) - totalRxBytes) / 1024.0f) / 1024.0f;
                        if (!Sw2.m6824I(this.f58737c)) {
                            if (System.currentTimeMillis() - 2592000000L > Dz2.m1692h(this.f58737c).m1700f("SPROBE_PM_LAST_MONTHLY_UPDATE_TIME_USED_MB_MOBILE_CONNECTION_KEY", 0L)) {
                                Dz2.m1692h(this.f58737c).m1706p("SPROBE_PM_LAST_MONTHLY_UPDATE_TIME_USED_MB_MOBILE_CONNECTION_KEY", System.currentTimeMillis());
                                Dz2.m1692h(this.f58737c).m1704n("SPROBE_USED_PM_MB_MOBILE_CONNECTION_KEY", UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                            } else {
                                float m1699e2 = Dz2.m1692h(this.f58737c).m1699e("SPROBE_USED_PM_MB_MOBILE_CONNECTION_KEY") + totalRxBytes2;
                                EDebug.m27038l("PassiveMeasurement:usedMb-> " + totalRxBytes2);
                                Dz2.m1692h(this.f58737c).m1704n("SPROBE_USED_PM_MB_MOBILE_CONNECTION_KEY", m1699e2);
                            }
                        }
                        Bundle bundle = new Bundle();
                        bundle.putString("state", "MHT_VALID_SAMPLE");
                        if (AbstractC13968xy2.m35961j(this.f58737c).contentEquals("com.speedchecker.drivetests")) {
                            bundle.putString("sample", str);
                        }
                        Sw2.m6850o(this.f58737c, bundle);
                        Oz2.m5474b().m5478d(this.f58737c, Lz2.f9085q, C13642vy2.m35254b().m35255a(this.f58737c).toString());
                        Oz2.m5474b().m5477c(this.f58737c, DebugCounters.Counter.DB_LOG_PM);
                    } catch (Exception e) {
                        EDebug.m27040l(e);
                    }
                    return;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        EDebug.m27038l("MainHandlerThread::insertToDb: nothing to save. jsonStr.isEmpty == true");
    }

    /* renamed from: b */
    public final void m35015b() {
        HashMap hashMap = f58734p;
        hashMap.clear();
        List<PState> pStatePerSIMList = PState.getPStatePerSIMList(this.f58737c);
        f58733o = pStatePerSIMList;
        for (PState pState : pStatePerSIMList) {
            hashMap.put(Integer.valueOf(pState.subscriptionId), new PState(pState));
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(14:(5:67|68|(1:70)|71|(1:73))|(3:75|76|(1:78))|80|(23:82|(1:84)|85|(1:87)(1:135)|88|(1:92)|93|(1:97)|98|99|1ef|(1:107)|108|(1:110)|(1:112)|113|(1:117)|118|119|(1:121)|123|124|(1:126))|136|85|(0)(0)|88|(2:90|92)|93|(2:95|97)|98|99|1ef) */
    /* JADX WARN: Code restructure failed: missing block: B:133:0x022a, code lost:
    
        r4 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:134:0x022f, code lost:
    
        com.speedchecker.android.sdk.Public.EDebug.m27040l(r4);
     */
    /* JADX WARN: Removed duplicated region for block: B:101:0x01f0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:135:0x01c3 A[Catch: Exception -> 0x01b1, TryCatch #8 {Exception -> 0x01b1, blocks: (B:80:0x01a6, B:82:0x01aa, B:85:0x01b8, B:88:0x01c5, B:90:0x01c9, B:92:0x01cf, B:93:0x01d6, B:95:0x01da, B:97:0x01e0, B:108:0x0232, B:110:0x024b, B:112:0x0252, B:113:0x0257, B:115:0x027f, B:117:0x0285, B:123:0x02b0, B:134:0x022f, B:135:0x01c3, B:136:0x01b4, B:138:0x01a3, B:145:0x018a, B:99:0x01e7, B:100:0x01ef, B:103:0x0213, B:105:0x0216, B:107:0x0224, B:132:0x022e, B:102:0x01f0, B:76:0x018d, B:78:0x0191), top: B:144:0x018a, outer: #5, inners: #2, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01c0  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m35016c() {
        /*
            Method dump skipped, instructions count: 926
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.HandlerThreadC13476ux2.m35016c():void");
    }

    @Override // android.os.HandlerThread
    public final void onLooperPrepared() {
        this.f58738d = AppDatabase.m27046d(this.f58737c);
        Context context = this.f58737c;
        Rw2 rw2 = new Rw2(2);
        rw2.f13536b = null;
        rw2.f13537c = -1L;
        rw2.f13539e = new HashMap();
        context.getApplicationContext();
        rw2.mo5779d();
        this.f58745k = rw2;
        ArrayList arrayList = new ArrayList();
        this.f58736b = arrayList;
        arrayList.add(new Rw2(this.f58737c, 0));
        ArrayList arrayList2 = this.f58736b;
        Context context2 = this.f58737c;
        Rw2 rw22 = new Rw2(4);
        rw22.f13537c = -1L;
        rw22.f13539e = new HashMap();
        rw22.f13536b = context2.getApplicationContext();
        rw22.mo5779d();
        arrayList2.add(rw22);
        ArrayList arrayList3 = this.f58736b;
        Context context3 = this.f58737c;
        Rw2 rw23 = new Rw2(3);
        rw23.f13536b = null;
        rw23.f13537c = -1L;
        rw23.f13539e = new HashMap();
        context3.getApplicationContext();
        rw23.mo5779d();
        arrayList3.add(rw23);
        this.f58736b.add(new Qx2(this.f58737c, 1));
        ArrayList arrayList4 = this.f58736b;
        Context context4 = this.f58737c;
        Qx2 qx2 = new Qx2();
        qx2.f12811b = null;
        qx2.f12814e = -1L;
        qx2.f12815f = new HashMap();
        qx2.f12812c = context4.getApplicationContext();
        qx2.mo5779d();
        arrayList4.add(qx2);
        this.f58736b.add(new C13841xA2(this.f58737c));
        this.f58736b.add(new Rw2(this.f58737c, 1));
        ArrayList arrayList5 = this.f58736b;
        Context context5 = this.f58737c;
        Vz2 vz2 = new Vz2();
        vz2.f16604a = new HashMap();
        vz2.f16605b = -1L;
        context5.getApplicationContext();
        vz2.mo5779d();
        arrayList5.add(vz2);
        this.f58736b.add(new Qx2(this.f58737c, 2));
        ArrayList arrayList6 = this.f58736b;
        Context context6 = this.f58737c;
        C12045mA2 c12045mA2 = new C12045mA2();
        c12045mA2.f52179l = null;
        c12045mA2.f52182o = null;
        c12045mA2.f52183p = true;
        c12045mA2.f52184q = 0;
        c12045mA2.f52185r = -1L;
        c12045mA2.f52168a = context6.getApplicationContext();
        c12045mA2.mo5779d();
        arrayList6.add(c12045mA2);
        ArrayList arrayList7 = this.f58736b;
        Context context7 = this.f58737c;
        C13026sA2 c13026sA2 = new C13026sA2();
        c13026sA2.f56781b = null;
        c13026sA2.f56783d = -1L;
        c13026sA2.f56780a = context7.getApplicationContext();
        c13026sA2.mo5779d();
        arrayList7.add(c13026sA2);
        if (PassiveMeasurementsService.f41279p) {
            ArrayList arrayList8 = this.f58736b;
            Context context8 = this.f58737c;
            Integer num = PassiveMeasurementsService.f41285v;
            Long l = PassiveMeasurementsService.f41284u;
            String str = PassiveMeasurementsService.f41283t;
            C13805wy2 c13805wy2 = new C13805wy2();
            c13805wy2.f60048a = -1L;
            c13805wy2.f60052e = 10;
            c13805wy2.f60053f = 100L;
            c13805wy2.f60055h = null;
            context8.getApplicationContext();
            c13805wy2.f60052e = num;
            c13805wy2.f60053f = l;
            c13805wy2.f60054g = str;
            c13805wy2.mo5779d();
            arrayList8.add(c13805wy2);
        }
        this.f58736b.add(this.f58745k);
        if (PassiveMeasurementsService.f41280q && AbstractC10684dr2.m28923a(this.f58737c).m35943g() && new Random().nextInt(100) < PassiveMeasurementsService.f41281r.doubleValue() * 100.0d) {
            Bz2.m946a(this.f58737c).m950e();
        }
        m35015b();
        this.f58735a = new HandlerC0745L6(this, getLooper(), 5);
    }
}
