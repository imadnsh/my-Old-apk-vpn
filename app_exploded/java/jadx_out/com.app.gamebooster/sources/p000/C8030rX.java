package p000;

import androidx.media3.common.util.Util;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: rX */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C8030rX {

    /* renamed from: a */
    public final int f56191a;

    /* renamed from: b */
    public final C12912rY0 f56192b;

    /* renamed from: c */
    public final CopyOnWriteArrayList f56193c;

    public C8030rX(CopyOnWriteArrayList copyOnWriteArrayList, int i, C12912rY0 c12912rY0) {
        this.f56193c = copyOnWriteArrayList;
        this.f56191a = i;
        this.f56192b = c12912rY0;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Object, sX] */
    /* renamed from: a */
    public final void m33830a() {
        Iterator it = this.f56193c.iterator();
        while (it.hasNext()) {
            C7964qX c7964qX = (C7964qX) it.next();
            Util.postOrRun(c7964qX.f55632a, new RunnableC7896pX(this, c7964qX.f55633b, 2));
        }
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Object, sX] */
    /* renamed from: b */
    public final void m33831b() {
        Iterator it = this.f56193c.iterator();
        while (it.hasNext()) {
            C7964qX c7964qX = (C7964qX) it.next();
            Util.postOrRun(c7964qX.f55632a, new RunnableC7896pX(this, c7964qX.f55633b, 1));
        }
    }

    /* renamed from: c */
    public final void m33832c(int i) {
        Iterator it = this.f56193c.iterator();
        while (it.hasNext()) {
            C7964qX c7964qX = (C7964qX) it.next();
            Util.postOrRun(c7964qX.f55632a, new RunnableC6677hB(this, c7964qX.f55633b, i, 3));
        }
    }

    /* renamed from: d */
    public final void m33833d(Exception exc) {
        Iterator it = this.f56193c.iterator();
        while (it.hasNext()) {
            C7964qX c7964qX = (C7964qX) it.next();
            Util.postOrRun(c7964qX.f55632a, new RunnableC0400G7(this, c7964qX.f55633b, exc, 14));
        }
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Object, sX] */
    /* renamed from: e */
    public final void m33834e() {
        Iterator it = this.f56193c.iterator();
        while (it.hasNext()) {
            C7964qX c7964qX = (C7964qX) it.next();
            Util.postOrRun(c7964qX.f55632a, new RunnableC7896pX(this, c7964qX.f55633b, 0));
        }
    }
}
