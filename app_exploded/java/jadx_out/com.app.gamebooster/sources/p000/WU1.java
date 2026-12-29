package p000;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.util.Log;
import com.bumptech.glide.load.engine.GlideException;
import com.ironsource.C5126m4;
import io.sentry.android.core.AbstractC6925S;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class WU1 implements InterfaceC11572jH1, InterfaceC14209zV1 {

    /* renamed from: B */
    public static final boolean f16961B = Log.isLoggable("GlideRequest", 2);

    /* renamed from: A */
    public int f16962A;

    /* renamed from: a */
    public final String f16963a;

    /* renamed from: b */
    public final C12996s02 f16964b;

    /* renamed from: c */
    public final Object f16965c;

    /* renamed from: d */
    public final InterfaceC12389oH1 f16966d;

    /* renamed from: e */
    public final C13589vh0 f16967e;

    /* renamed from: f */
    public final Object f16968f;

    /* renamed from: g */
    public final Class f16969g;

    /* renamed from: h */
    public final AbstractC0653Jm f16970h;

    /* renamed from: i */
    public final int f16971i;

    /* renamed from: j */
    public final int f16972j;

    /* renamed from: k */
    public final EnumC10359bs1 f16973k;

    /* renamed from: l */
    public final InterfaceC11218h62 f16974l;

    /* renamed from: m */
    public final List f16975m;

    /* renamed from: n */
    public final C10084a91 f16976n;

    /* renamed from: o */
    public final ExecutorC8284v9 f16977o;

    /* renamed from: p */
    public JH1 f16978p;

    /* renamed from: q */
    public C7473jU f16979q;

    /* renamed from: r */
    public long f16980r;

    /* renamed from: s */
    public volatile S00 f16981s;

    /* renamed from: t */
    public Drawable f16982t;

    /* renamed from: u */
    public Drawable f16983u;

    /* renamed from: v */
    public Drawable f16984v;

    /* renamed from: w */
    public int f16985w;

    /* renamed from: x */
    public int f16986x;

    /* renamed from: y */
    public boolean f16987y;

    /* renamed from: z */
    public final RuntimeException f16988z;

    public WU1(Context context, C13589vh0 c13589vh0, Object obj, Object obj2, Class cls, AbstractC0653Jm abstractC0653Jm, int i, int i2, EnumC10359bs1 enumC10359bs1, InterfaceC11218h62 interfaceC11218h62, ArrayList arrayList, InterfaceC12389oH1 interfaceC12389oH1, S00 s00, C10084a91 c10084a91) {
        ExecutorC8284v9 executorC8284v9 = Y51.f18238e;
        this.f16963a = f16961B ? String.valueOf(hashCode()) : null;
        this.f16964b = new C12996s02();
        this.f16965c = obj;
        this.f16967e = c13589vh0;
        this.f16968f = obj2;
        this.f16969g = cls;
        this.f16970h = abstractC0653Jm;
        this.f16971i = i;
        this.f16972j = i2;
        this.f16973k = enumC10359bs1;
        this.f16974l = interfaceC11218h62;
        this.f16975m = arrayList;
        this.f16966d = interfaceC12389oH1;
        this.f16981s = s00;
        this.f16976n = c10084a91;
        this.f16977o = executorC8284v9;
        this.f16962A = 1;
        if (this.f16988z == null && c13589vh0.f59280h.f452a.containsKey(AbstractC13100sh0.class)) {
            this.f16988z = new RuntimeException("Glide request origin trace");
        }
    }

    @Override // p000.InterfaceC11572jH1
    /* renamed from: a */
    public final boolean mo1537a() {
        boolean z;
        synchronized (this.f16965c) {
            z = this.f16962A == 4;
        }
        return z;
    }

    @Override // p000.InterfaceC11572jH1
    /* renamed from: b */
    public final boolean mo1538b() {
        boolean z;
        synchronized (this.f16965c) {
            z = this.f16962A == 4;
        }
        return z;
    }

    /* renamed from: c */
    public final void m7945c() {
        if (this.f16987y) {
            throw new IllegalStateException("You can't start or clear loads in RequestListener or Target callbacks. If you're trying to start a fallback request when a load fails, use RequestBuilder#error(RequestBuilder). Otherwise consider posting your into() or clear() calls to the main thread using a Handler instead.");
        }
        this.f16964b.m34045a();
        this.f16974l.mo1395b(this);
        C7473jU c7473jU = this.f16979q;
        if (c7473jU != null) {
            synchronized (((S00) c7473jU.f50022d)) {
                ((W00) c7473jU.f50020b).m7811h((WU1) c7473jU.f50021c);
            }
            this.f16979q = null;
        }
    }

    @Override // p000.InterfaceC11572jH1
    public final void clear() {
        synchronized (this.f16965c) {
            try {
                if (this.f16987y) {
                    throw new IllegalStateException("You can't start or clear loads in RequestListener or Target callbacks. If you're trying to start a fallback request when a load fails, use RequestBuilder#error(RequestBuilder). Otherwise consider posting your into() or clear() calls to the main thread using a Handler instead.");
                }
                this.f16964b.m34045a();
                if (this.f16962A == 6) {
                    return;
                }
                m7945c();
                JH1 jh1 = this.f16978p;
                if (jh1 != null) {
                    this.f16978p = null;
                } else {
                    jh1 = null;
                }
                InterfaceC12389oH1 interfaceC12389oH1 = this.f16966d;
                if (interfaceC12389oH1 == null || interfaceC12389oH1.mo1539c(this)) {
                    this.f16974l.mo1398e(m7946f());
                }
                this.f16962A = 6;
                if (jh1 != null) {
                    this.f16981s.getClass();
                    S00.m6559f(jh1);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p000.InterfaceC11572jH1
    /* renamed from: d */
    public final boolean mo1540d() {
        boolean z;
        synchronized (this.f16965c) {
            z = this.f16962A == 6;
        }
        return z;
    }

    @Override // p000.InterfaceC11572jH1
    /* renamed from: e */
    public final boolean mo1541e(InterfaceC11572jH1 interfaceC11572jH1) {
        int i;
        int i2;
        Object obj;
        Class cls;
        AbstractC0653Jm abstractC0653Jm;
        EnumC10359bs1 enumC10359bs1;
        int size;
        int i3;
        int i4;
        Object obj2;
        Class cls2;
        AbstractC0653Jm abstractC0653Jm2;
        EnumC10359bs1 enumC10359bs12;
        int size2;
        if (!(interfaceC11572jH1 instanceof WU1)) {
            return false;
        }
        synchronized (this.f16965c) {
            try {
                i = this.f16971i;
                i2 = this.f16972j;
                obj = this.f16968f;
                cls = this.f16969g;
                abstractC0653Jm = this.f16970h;
                enumC10359bs1 = this.f16973k;
                List list = this.f16975m;
                size = list != null ? list.size() : 0;
            } finally {
            }
        }
        WU1 wu1 = (WU1) interfaceC11572jH1;
        synchronized (wu1.f16965c) {
            try {
                i3 = wu1.f16971i;
                i4 = wu1.f16972j;
                obj2 = wu1.f16968f;
                cls2 = wu1.f16969g;
                abstractC0653Jm2 = wu1.f16970h;
                enumC10359bs12 = wu1.f16973k;
                List list2 = wu1.f16975m;
                size2 = list2 != null ? list2.size() : 0;
            } finally {
            }
        }
        if (i == i3 && i2 == i4) {
            char[] cArr = AbstractC10992fl2.f45181a;
            if ((obj == null ? obj2 == null : obj.equals(obj2)) && cls.equals(cls2)) {
                if ((abstractC0653Jm == null ? abstractC0653Jm2 == null : abstractC0653Jm.m3893e(abstractC0653Jm2)) && enumC10359bs1 == enumC10359bs12 && size == size2) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: f */
    public final Drawable m7946f() {
        if (this.f16983u == null) {
            this.f16970h.getClass();
            this.f16983u = null;
        }
        return this.f16983u;
    }

    /* renamed from: g */
    public final void m7947g(String str) {
        StringBuilder m4816w = AbstractC9327Mm1.m4816w(str, " this: ");
        m4816w.append(this.f16963a);
        Log.v("GlideRequest", m4816w.toString());
    }

    /* renamed from: h */
    public final void m7948h(GlideException glideException, int i) {
        Drawable drawable;
        this.f16964b.m34045a();
        synchronized (this.f16965c) {
            try {
                glideException.getClass();
                int i2 = this.f16967e.f59281i;
                if (i2 <= i) {
                    AbstractC6925S.m30742A("Glide", "Load failed for [" + this.f16968f + "] with dimensions [" + this.f16985w + "x" + this.f16986x + C5126m4.j.f36039e, glideException);
                    if (i2 <= 4) {
                        glideException.m16015d();
                    }
                }
                this.f16979q = null;
                this.f16962A = 5;
                InterfaceC12389oH1 interfaceC12389oH1 = this.f16966d;
                if (interfaceC12389oH1 != null) {
                    interfaceC12389oH1.mo1542f(this);
                }
                boolean z = true;
                this.f16987y = true;
                try {
                    List list = this.f16975m;
                    if (list != null) {
                        Iterator it = list.iterator();
                        if (it.hasNext()) {
                            if (it.next() != null) {
                                throw new ClassCastException();
                            }
                            InterfaceC12389oH1 interfaceC12389oH12 = this.f16966d;
                            if (interfaceC12389oH12 == null) {
                                throw null;
                            }
                            interfaceC12389oH12.getRoot().mo1537a();
                            throw null;
                        }
                    }
                    InterfaceC12389oH1 interfaceC12389oH13 = this.f16966d;
                    if (interfaceC12389oH13 != null && !interfaceC12389oH13.mo1544h(this)) {
                        z = false;
                    }
                    if (this.f16968f == null) {
                        if (this.f16984v == null) {
                            this.f16970h.getClass();
                            this.f16984v = null;
                        }
                        drawable = this.f16984v;
                    } else {
                        drawable = null;
                    }
                    if (drawable == null) {
                        if (this.f16982t == null) {
                            this.f16970h.getClass();
                            this.f16982t = null;
                        }
                        drawable = this.f16982t;
                    }
                    if (drawable == null) {
                        drawable = m7946f();
                    }
                    this.f16974l.mo1401h(drawable);
                } finally {
                    this.f16987y = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: i */
    public final void m7949i(JH1 jh1, int i, boolean z) {
        this.f16964b.m34045a();
        JH1 jh12 = null;
        try {
            synchronized (this.f16965c) {
                try {
                    this.f16979q = null;
                    if (jh1 == null) {
                        m7948h(new GlideException("Expected to receive a Resource<R> with an object of " + this.f16969g + " inside, but instead got null."), 5);
                        return;
                    }
                    Object obj = jh1.get();
                    try {
                        if (obj != null && this.f16969g.isAssignableFrom(obj.getClass())) {
                            InterfaceC12389oH1 interfaceC12389oH1 = this.f16966d;
                            if (interfaceC12389oH1 == null || interfaceC12389oH1.mo1545i(this)) {
                                m7950k(jh1, obj, i);
                                return;
                            }
                            this.f16978p = null;
                            this.f16962A = 4;
                            this.f16981s.getClass();
                            S00.m6559f(jh1);
                        }
                        this.f16978p = null;
                        StringBuilder sb = new StringBuilder("Expected to receive an object of ");
                        sb.append(this.f16969g);
                        sb.append(" but instead got ");
                        sb.append(obj != null ? obj.getClass() : "");
                        sb.append("{");
                        sb.append(obj);
                        sb.append("} inside Resource{");
                        sb.append(jh1);
                        sb.append("}.");
                        sb.append(obj != null ? "" : " To indicate failure return a null Resource object, rather than a Resource object containing null data.");
                        m7948h(new GlideException(sb.toString()), 5);
                        this.f16981s.getClass();
                        S00.m6559f(jh1);
                    } catch (Throwable th) {
                        jh12 = jh1;
                        th = th;
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            }
        } catch (Throwable th3) {
            if (jh12 != null) {
                this.f16981s.getClass();
                S00.m6559f(jh12);
            }
            throw th3;
        }
    }

    @Override // p000.InterfaceC11572jH1
    public final boolean isRunning() {
        boolean z;
        synchronized (this.f16965c) {
            int i = this.f16962A;
            z = i == 2 || i == 3;
        }
        return z;
    }

    @Override // p000.InterfaceC11572jH1
    /* renamed from: j */
    public final void mo1546j() {
        synchronized (this.f16965c) {
            try {
                if (this.f16987y) {
                    throw new IllegalStateException("You can't start or clear loads in RequestListener or Target callbacks. If you're trying to start a fallback request when a load fails, use RequestBuilder#error(RequestBuilder). Otherwise consider posting your into() or clear() calls to the main thread using a Handler instead.");
                }
                this.f16964b.m34045a();
                int i = AbstractC13715wS0.f59737b;
                this.f16980r = SystemClock.elapsedRealtimeNanos();
                if (this.f16968f == null) {
                    if (AbstractC10992fl2.m29631i(this.f16971i, this.f16972j)) {
                        this.f16985w = this.f16971i;
                        this.f16986x = this.f16972j;
                    }
                    if (this.f16984v == null) {
                        this.f16970h.getClass();
                        this.f16984v = null;
                    }
                    m7948h(new GlideException("Received null model"), this.f16984v == null ? 5 : 3);
                    return;
                }
                int i2 = this.f16962A;
                if (i2 == 2) {
                    throw new IllegalArgumentException("Cannot restart a running request");
                }
                if (i2 == 4) {
                    m7949i(this.f16978p, 5, false);
                    return;
                }
                List list = this.f16975m;
                if (list != null) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        if (it.next() != null) {
                            throw new ClassCastException();
                        }
                    }
                }
                this.f16962A = 3;
                if (AbstractC10992fl2.m29631i(this.f16971i, this.f16972j)) {
                    m7951l(this.f16971i, this.f16972j);
                } else {
                    this.f16974l.mo1399f(this);
                }
                int i3 = this.f16962A;
                if (i3 == 2 || i3 == 3) {
                    InterfaceC12389oH1 interfaceC12389oH1 = this.f16966d;
                    if (interfaceC12389oH1 == null || interfaceC12389oH1.mo1544h(this)) {
                        this.f16974l.mo1397d(m7946f());
                    }
                }
                if (f16961B) {
                    m7947g("finished run method in " + AbstractC13715wS0.m35396a(this.f16980r));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: k */
    public final void m7950k(JH1 jh1, Object obj, int i) {
        InterfaceC12389oH1 interfaceC12389oH1 = this.f16966d;
        if (interfaceC12389oH1 != null) {
            interfaceC12389oH1.getRoot().mo1537a();
        }
        this.f16962A = 4;
        this.f16978p = jh1;
        if (this.f16967e.f59281i <= 3) {
            Log.d("Glide", "Finished loading " + obj.getClass().getSimpleName() + " from " + AbstractC8323vk.m35215z(i) + " for " + this.f16968f + " with size [" + this.f16985w + "x" + this.f16986x + "] in " + AbstractC13715wS0.m35396a(this.f16980r) + " ms");
        }
        if (interfaceC12389oH1 != null) {
            interfaceC12389oH1.mo1543g(this);
        }
        this.f16987y = true;
        try {
            List list = this.f16975m;
            if (list != null) {
                Iterator it = list.iterator();
                if (it.hasNext()) {
                    if (it.next() != null) {
                        throw new ClassCastException();
                    }
                    throw null;
                }
            }
            this.f16976n.getClass();
            this.f16974l.mo1396c(obj);
            this.f16987y = false;
        } catch (Throwable th) {
            this.f16987y = false;
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: l */
    public final void m7951l(int i, int i2) {
        WU1 wu1 = this;
        int i3 = i;
        wu1.f16964b.m34045a();
        Object obj = wu1.f16965c;
        synchronized (obj) {
            try {
                try {
                    boolean z = f16961B;
                    if (z) {
                        wu1.m7947g("Got onSizeReady in " + AbstractC13715wS0.m35396a(wu1.f16980r));
                    }
                    if (wu1.f16962A == 3) {
                        wu1.f16962A = 2;
                        wu1.f16970h.getClass();
                        if (i3 != Integer.MIN_VALUE) {
                            i3 = Math.round(i3 * 1.0f);
                        }
                        wu1.f16985w = i3;
                        wu1.f16986x = i2 == Integer.MIN_VALUE ? i2 : Math.round(1.0f * i2);
                        if (z) {
                            wu1.m7947g("finished setup for calling load in " + AbstractC13715wS0.m35396a(wu1.f16980r));
                        }
                        S00 s00 = wu1.f16981s;
                        C13589vh0 c13589vh0 = wu1.f16967e;
                        Object obj2 = wu1.f16968f;
                        AbstractC0653Jm abstractC0653Jm = wu1.f16970h;
                        KF0 kf0 = abstractC0653Jm.f7409g;
                        try {
                            int i4 = wu1.f16985w;
                            int i5 = wu1.f16986x;
                            Class cls = abstractC0653Jm.f7413k;
                            try {
                                Class cls2 = wu1.f16969g;
                                EnumC10359bs1 enumC10359bs1 = wu1.f16973k;
                                C7741nU c7741nU = abstractC0653Jm.f7404b;
                                try {
                                    C1452Vs c1452Vs = abstractC0653Jm.f7412j;
                                    boolean z2 = abstractC0653Jm.f7410h;
                                    boolean z3 = abstractC0653Jm.f7416n;
                                    try {
                                        C8721Bg1 c8721Bg1 = abstractC0653Jm.f7411i;
                                        boolean z4 = abstractC0653Jm.f7406d;
                                        boolean z5 = abstractC0653Jm.f7417o;
                                        ExecutorC8284v9 executorC8284v9 = wu1.f16977o;
                                        wu1 = obj;
                                        try {
                                            wu1.f16979q = s00.m6560a(c13589vh0, obj2, kf0, i4, i5, cls, cls2, enumC10359bs1, c7741nU, c1452Vs, z2, z3, c8721Bg1, z4, z5, wu1, executorC8284v9);
                                            if (wu1.f16962A != 2) {
                                                wu1.f16979q = null;
                                            }
                                            if (z) {
                                                wu1.m7947g("finished onSizeReady in " + AbstractC13715wS0.m35396a(wu1.f16980r));
                                            }
                                        } catch (Throwable th) {
                                            th = th;
                                            throw th;
                                        }
                                    } catch (Throwable th2) {
                                        th = th2;
                                        wu1 = obj;
                                    }
                                } catch (Throwable th3) {
                                    th = th3;
                                    wu1 = obj;
                                }
                            } catch (Throwable th4) {
                                th = th4;
                                wu1 = obj;
                            }
                        } catch (Throwable th5) {
                            th = th5;
                            wu1 = obj;
                        }
                    }
                } catch (Throwable th6) {
                    th = th6;
                }
            } catch (Throwable th7) {
                th = th7;
                wu1 = obj;
            }
        }
    }

    @Override // p000.InterfaceC11572jH1
    public final void pause() {
        synchronized (this.f16965c) {
            try {
                if (isRunning()) {
                    clear();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final String toString() {
        Object obj;
        Class cls;
        synchronized (this.f16965c) {
            obj = this.f16968f;
            cls = this.f16969g;
        }
        return super.toString() + "[model=" + obj + ", transcodeClass=" + cls + C5126m4.j.f36039e;
    }
}
