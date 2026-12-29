package p000;

import android.content.Context;
import androidx.media3.common.C1848C;
import androidx.media3.common.util.Clock;
import androidx.media3.common.util.NetworkTypeObserver;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: pN */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C7885pN implements InterfaceC1376Ul, InterfaceC13416ud2 {

    /* renamed from: n */
    public static final C11081gG1 f54763n = AbstractC12315ns0.m32845t(4300000L, 3200000L, 2400000L, 1700000L, 860000L);

    /* renamed from: o */
    public static final C11081gG1 f54764o = AbstractC12315ns0.m32845t(1500000L, 980000L, 750000L, 520000L, 290000L);

    /* renamed from: p */
    public static final C11081gG1 f54765p;

    /* renamed from: q */
    public static final C11081gG1 f54766q;

    /* renamed from: r */
    public static final C11081gG1 f54767r;

    /* renamed from: s */
    public static final C11081gG1 f54768s;

    /* renamed from: t */
    public static C7885pN f54769t;

    /* renamed from: a */
    public final AbstractC12970rs0 f54770a;

    /* renamed from: b */
    public final Ow2 f54771b = new Ow2(7);

    /* renamed from: c */
    public final Clock f54772c;

    /* renamed from: d */
    public final boolean f54773d;

    /* renamed from: e */
    public final C10787eW1 f54774e;

    /* renamed from: f */
    public int f54775f;

    /* renamed from: g */
    public long f54776g;

    /* renamed from: h */
    public long f54777h;

    /* renamed from: i */
    public long f54778i;

    /* renamed from: j */
    public long f54779j;

    /* renamed from: k */
    public long f54780k;

    /* renamed from: l */
    public long f54781l;

    /* renamed from: m */
    public int f54782m;

    static {
        Long valueOf = Long.valueOf(C1848C.MICROS_PER_SECOND);
        f54765p = AbstractC12315ns0.m32845t(2000000L, 1300000L, valueOf, 860000L, 610000L);
        f54766q = AbstractC12315ns0.m32845t(2500000L, 1700000L, 1200000L, 970000L, 680000L);
        f54767r = AbstractC12315ns0.m32845t(4700000L, 2800000L, 2100000L, 1700000L, 980000L);
        f54768s = AbstractC12315ns0.m32845t(2700000L, 2000000L, 1600000L, 1300000L, valueOf);
    }

    public C7885pN(Context context, Map map, int i, Clock clock, boolean z) {
        this.f54770a = AbstractC12970rs0.m33976b(map);
        this.f54774e = new C10787eW1(i);
        this.f54772c = clock;
        this.f54773d = z;
        if (context == null) {
            this.f54782m = 0;
            this.f54780k = m33217a(0);
            return;
        }
        NetworkTypeObserver networkTypeObserver = NetworkTypeObserver.getInstance(context);
        int networkType = networkTypeObserver.getNetworkType();
        this.f54782m = networkType;
        this.f54780k = m33217a(networkType);
        networkTypeObserver.register(new NetworkTypeObserver.Listener() { // from class: nN
            @Override // androidx.media3.common.util.NetworkTypeObserver.Listener
            public final void onNetworkTypeChanged(int i2) {
                C7885pN c7885pN = C7885pN.this;
                synchronized (c7885pN) {
                    int i3 = c7885pN.f54782m;
                    if (i3 == 0 || c7885pN.f54773d) {
                        if (i3 == i2) {
                            return;
                        }
                        c7885pN.f54782m = i2;
                        if (i2 != 1 && i2 != 0 && i2 != 8) {
                            c7885pN.f54780k = c7885pN.m33217a(i2);
                            long elapsedRealtime = c7885pN.f54772c.elapsedRealtime();
                            c7885pN.m33218b(c7885pN.f54775f > 0 ? (int) (elapsedRealtime - c7885pN.f54776g) : 0, c7885pN.f54777h, c7885pN.f54780k);
                            c7885pN.f54776g = elapsedRealtime;
                            c7885pN.f54777h = 0L;
                            c7885pN.f54779j = 0L;
                            c7885pN.f54778i = 0L;
                            C10787eW1 c10787eW1 = c7885pN.f54774e;
                            c10787eW1.f44162b.clear();
                            c10787eW1.f44164d = -1;
                            c10787eW1.f44165e = 0;
                            c10787eW1.f44166f = 0;
                        }
                    }
                }
            }
        });
    }

    /* renamed from: a */
    public final long m33217a(int i) {
        Integer valueOf = Integer.valueOf(i);
        AbstractC12970rs0 abstractC12970rs0 = this.f54770a;
        Long l = (Long) abstractC12970rs0.get(valueOf);
        if (l == null) {
            l = (Long) abstractC12970rs0.get(0);
        }
        if (l == null) {
            l = Long.valueOf(C1848C.MICROS_PER_SECOND);
        }
        return l.longValue();
    }

    /* renamed from: b */
    public final void m33218b(int i, long j, long j2) {
        int i2;
        long j3;
        long j4;
        if (i == 0 && j == 0 && j2 == this.f54781l) {
            return;
        }
        this.f54781l = j2;
        Iterator it = ((CopyOnWriteArrayList) this.f54771b.f11278a).iterator();
        while (it.hasNext()) {
            C1249Sl c1249Sl = (C1249Sl) it.next();
            if (c1249Sl.f14111c) {
                i2 = i;
                j3 = j;
                j4 = j2;
            } else {
                i2 = i;
                j3 = j;
                j4 = j2;
                c1249Sl.f14109a.post(new RunnableC1374Uj(c1249Sl, i2, j3, j4, 1));
            }
            i = i2;
            j = j3;
            j2 = j4;
        }
    }
}
