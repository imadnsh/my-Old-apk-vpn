package p000;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import com.unity3d.services.UnityAdsConstants;
import java.util.LinkedHashMap;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;

/* renamed from: Zq */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1711Zq {

    /* renamed from: a */
    public final AbstractC12141mo1 f19609a;

    /* renamed from: b */
    public final C8112sc f19610b;

    /* renamed from: c */
    public final C13996y80 f19611c;

    /* renamed from: d */
    public final C13893xZ1 f19612d;

    /* renamed from: e */
    public final int f19613e;

    /* renamed from: f */
    public final ConcurrentHashMap f19614f;

    /* renamed from: g */
    public volatile int f19615g;

    /* renamed from: h */
    public volatile boolean f19616h;

    /* renamed from: i */
    public final C13996y80 f19617i;

    /* renamed from: j */
    public int f19618j;

    /* renamed from: k */
    public Object f19619k;

    /* renamed from: l */
    public Set f19620l;

    public C1711Zq(AbstractC12141mo1 abstractC12141mo1, C8112sc c8112sc, C13996y80 c13996y80, C13893xZ1 c13893xZ1, int i) {
        AbstractC10379bz0.m10865q(abstractC12141mo1, "platformBitmapFactory");
        this.f19609a = abstractC12141mo1;
        this.f19610b = c8112sc;
        this.f19611c = c13996y80;
        this.f19612d = c13893xZ1;
        int m9070d = (m9070d(c13893xZ1) * i) / 1000;
        m9070d = m9070d < 1 ? 1 : m9070d;
        this.f19613e = m9070d;
        this.f19614f = new ConcurrentHashMap();
        this.f19617i = new C13996y80(c13893xZ1.m35803T(), 3);
        this.f19618j = -1;
        this.f19619k = C13157t00.f57499a;
        this.f19620l = C13972y00.f60869a;
        m9071a(m9070d(c13893xZ1));
        this.f19615g = (int) (m9070d * 0.5f);
    }

    /* renamed from: d */
    public static int m9070d(C13893xZ1 c13893xZ1) {
        long millis = TimeUnit.SECONDS.toMillis(1L) / (((C8183tc) c13893xZ1.f60442b).f57846f / c13893xZ1.m35803T());
        return (int) (millis >= 1 ? millis : 1L);
    }

    /* renamed from: a */
    public final void m9071a(int i) {
        C13893xZ1 c13893xZ1 = this.f19612d;
        int i2 = ((C8183tc) c13893xZ1.f60442b).f57846f;
        int m35804U = c13893xZ1.m35804U();
        if (m35804U < 1) {
            m35804U = 1;
        }
        int i3 = i2 * m35804U;
        int m35803T = c13893xZ1.m35803T();
        int m9070d = m9070d(c13893xZ1);
        if (i > m9070d) {
            i = m9070d;
        }
        int i4 = i >= 1 ? i : 1;
        int i5 = this.f19611c.f60941b;
        if (i4 > i5) {
            i4 = i5;
        }
        float f = (i3 / 1000.0f) * i4;
        if (f < UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            f = 0.0f;
        }
        float f2 = m35803T;
        if (f > f2) {
            f = f2;
        }
        float f3 = f2 / f;
        int i6 = 0;
        C8754Bx0 m29598w0 = C10987fk0.m29598w0(0, m35803T);
        int m29786e0 = AbstractC11112gW0.m29786e0(AbstractC8272uz.m35021t0(m29598w0, 10));
        if (m29786e0 < 16) {
            m29786e0 = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(m29786e0);
        C8700Ax0 it = m29598w0.iterator();
        while (it.f700c) {
            Object next = it.next();
            int intValue = ((Number) next).intValue();
            if (((int) (intValue % f3)) == 0) {
                i6 = intValue;
            }
            linkedHashMap.put(next, Integer.valueOf(i6));
        }
        this.f19619k = linkedHashMap;
        this.f19620l = AbstractC8207tz.m34829y1(linkedHashMap.values());
    }

    /* renamed from: b */
    public final C1367Uc m9072b(int i) {
        C1367Uc c1367Uc;
        C13996y80 c13996y80 = this.f19617i;
        C8700Ax0 it = new C8754Bx0(0, c13996y80.f60941b, 1).iterator();
        do {
            c1367Uc = null;
            if (!it.f700c) {
                break;
            }
            int m35994j = c13996y80.m35994j(i - it.nextInt());
            C1645Yq c1645Yq = (C1645Yq) this.f19614f.get(Integer.valueOf(m35994j));
            if (c1645Yq != null) {
                if (c1645Yq.f18849b || !c1645Yq.f18848a.m166A()) {
                    c1645Yq = null;
                }
                if (c1645Yq != null) {
                    c1367Uc = new C1367Uc(m35994j, c1645Yq.f18848a);
                }
            }
        } while (c1367Uc == null);
        return c1367Uc;
    }

    /* renamed from: c */
    public final C9568Qz0 m9073c(int i) {
        C1367Uc m9072b = m9072b(i);
        if (m9072b == null) {
            return new C9568Qz0(null, EnumC9686Td0.f14863c);
        }
        C0025AN clone = m9072b.f15594b.clone();
        this.f19618j = m9072b.f15593a;
        return new C9568Qz0(clone, EnumC9686Td0.f14862b);
    }

    /* renamed from: e */
    public final void m9074e(int i, int i2) {
        if (this.f19616h) {
            return;
        }
        this.f19616h = true;
        AbstractC6444dd.f43479a.execute(new RunnableC1578Xq(i, i2, 0, this));
    }

    /* renamed from: f */
    public final void m9075f(int i, C0025AN c0025an) {
        C0025AN m168e;
        C1367Uc m9072b = m9072b(i);
        C8112sc c8112sc = this.f19610b;
        if (m9072b != null && (m168e = m9072b.f15594b.m168e()) != null) {
            try {
                int i2 = m9072b.f15593a;
                if (i2 < i) {
                    Bitmap bitmap = (Bitmap) m168e.m169p();
                    if (c0025an.m166A() && !c0025an.m169p().equals(bitmap)) {
                        Canvas canvas = new Canvas((Bitmap) c0025an.m169p());
                        canvas.drawColor(0, PorterDuff.Mode.CLEAR);
                        canvas.drawBitmap(bitmap, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, (Paint) null);
                    }
                    C8700Ax0 it = new C8754Bx0(i2 + 1, i, 1).iterator();
                    while (it.f700c) {
                        c8112sc.m34274f(it.nextInt(), (Bitmap) c0025an.m169p());
                    }
                    m168e.close();
                    return;
                }
                m168e.close();
            } finally {
            }
        }
        if (c0025an.m166A()) {
            new Canvas((Bitmap) c0025an.m169p()).drawColor(0, PorterDuff.Mode.CLEAR);
        }
        C8700Ax0 it2 = new C8754Bx0(0, i, 1).iterator();
        while (it2.f700c) {
            c8112sc.m34274f(it2.nextInt(), (Bitmap) c0025an.m169p());
        }
    }
}
