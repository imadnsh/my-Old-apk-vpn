package p000;

import androidx.media3.common.Format;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;
import java.io.IOException;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: wY0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C13727wY0 {

    /* renamed from: a */
    public final int f59768a;

    /* renamed from: b */
    public final C12912rY0 f59769b;

    /* renamed from: c */
    public final CopyOnWriteArrayList f59770c;

    public C13727wY0(CopyOnWriteArrayList copyOnWriteArrayList, int i, C12912rY0 c12912rY0) {
        this.f59770c = copyOnWriteArrayList;
        this.f59768a = i;
        this.f59769b = c12912rY0;
    }

    /* renamed from: a */
    public final void m35461a(C11279hY0 c11279hY0) {
        Iterator it = this.f59770c.iterator();
        while (it.hasNext()) {
            C13564vY0 c13564vY0 = (C13564vY0) it.next();
            Util.postOrRun(c13564vY0.f59107a, new RunnableC0400G7(this, c13564vY0.f59108b, c11279hY0, 24));
        }
    }

    /* renamed from: b */
    public final void m35462b(YP0 yp0, int i, int i2, Format format, int i3, Object obj, long j, long j2) {
        m35463c(yp0, new C11279hY0(i, i2, format, i3, obj, Util.usToMs(j), Util.usToMs(j2)));
    }

    /* JADX WARN: Type inference failed for: r4v0, types: [java.lang.Object, xY0] */
    /* renamed from: c */
    public final void m35463c(YP0 yp0, C11279hY0 c11279hY0) {
        Iterator it = this.f59770c.iterator();
        while (it.hasNext()) {
            C13564vY0 c13564vY0 = (C13564vY0) it.next();
            Util.postOrRun(c13564vY0.f59107a, new RunnableC13401uY0(this, c13564vY0.f59108b, yp0, c11279hY0, 2));
        }
    }

    /* renamed from: d */
    public final void m35464d(YP0 yp0, int i, int i2, Format format, int i3, Object obj, long j, long j2) {
        m35465e(yp0, new C11279hY0(i, i2, format, i3, obj, Util.usToMs(j), Util.usToMs(j2)));
    }

    /* JADX WARN: Type inference failed for: r4v0, types: [java.lang.Object, xY0] */
    /* renamed from: e */
    public final void m35465e(YP0 yp0, C11279hY0 c11279hY0) {
        Iterator it = this.f59770c.iterator();
        while (it.hasNext()) {
            C13564vY0 c13564vY0 = (C13564vY0) it.next();
            Util.postOrRun(c13564vY0.f59107a, new RunnableC13401uY0(this, c13564vY0.f59108b, yp0, c11279hY0, 1));
        }
    }

    /* renamed from: f */
    public final void m35466f(YP0 yp0, int i, int i2, Format format, int i3, Object obj, long j, long j2, IOException iOException, boolean z) {
        m35467g(yp0, new C11279hY0(i, i2, format, i3, obj, Util.usToMs(j), Util.usToMs(j2)), iOException, z);
    }

    /* renamed from: g */
    public final void m35467g(YP0 yp0, C11279hY0 c11279hY0, IOException iOException, boolean z) {
        Iterator it = this.f59770c.iterator();
        while (it.hasNext()) {
            C13564vY0 c13564vY0 = (C13564vY0) it.next();
            Util.postOrRun(c13564vY0.f59107a, new RunnableC8383wg(this, c13564vY0.f59108b, yp0, c11279hY0, iOException, z, 1));
        }
    }

    /* renamed from: h */
    public final void m35468h(YP0 yp0, int i, int i2, Format format, int i3, Object obj, long j, long j2) {
        m35469i(yp0, new C11279hY0(i, i2, format, i3, obj, Util.usToMs(j), Util.usToMs(j2)));
    }

    /* JADX WARN: Type inference failed for: r4v0, types: [java.lang.Object, xY0] */
    /* renamed from: i */
    public final void m35469i(YP0 yp0, C11279hY0 c11279hY0) {
        Iterator it = this.f59770c.iterator();
        while (it.hasNext()) {
            C13564vY0 c13564vY0 = (C13564vY0) it.next();
            Util.postOrRun(c13564vY0.f59107a, new RunnableC13401uY0(this, c13564vY0.f59108b, yp0, c11279hY0, 0));
        }
    }

    /* renamed from: j */
    public final void m35470j(C11279hY0 c11279hY0) {
        C12912rY0 c12912rY0 = (C12912rY0) Assertions.checkNotNull(this.f59769b);
        Iterator it = this.f59770c.iterator();
        while (it.hasNext()) {
            C13564vY0 c13564vY0 = (C13564vY0) it.next();
            Util.postOrRun(c13564vY0.f59107a, new RunnableC1397V5(this, c13564vY0.f59108b, c12912rY0, c11279hY0, 14));
        }
    }
}
