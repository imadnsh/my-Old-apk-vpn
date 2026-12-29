package p000;

import android.os.SystemClock;
import android.os.Trace;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.UiThreadUtil;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: ei2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C10820ei2 {

    /* renamed from: A */
    public static final String f44311A;

    /* renamed from: b */
    public final N61 f44313b;

    /* renamed from: e */
    public final Th2 f44316e;

    /* renamed from: f */
    public final ReactApplicationContext f44317f;

    /* renamed from: k */
    public E91 f44322k;

    /* renamed from: o */
    public long f44326o;

    /* renamed from: p */
    public long f44327p;

    /* renamed from: q */
    public long f44328q;

    /* renamed from: r */
    public long f44329r;

    /* renamed from: s */
    public long f44330s;

    /* renamed from: t */
    public long f44331t;

    /* renamed from: u */
    public long f44332u;

    /* renamed from: v */
    public long f44333v;

    /* renamed from: w */
    public long f44334w;

    /* renamed from: x */
    public long f44335x;

    /* renamed from: y */
    public long f44336y;

    /* renamed from: z */
    public long f44337z;

    /* renamed from: a */
    public final int[] f44312a = new int[4];

    /* renamed from: c */
    public final Object f44314c = new Object();

    /* renamed from: d */
    public final Object f44315d = new Object();

    /* renamed from: g */
    public ArrayList f44318g = new ArrayList();

    /* renamed from: h */
    public ArrayList f44319h = new ArrayList();

    /* renamed from: i */
    public ArrayList f44320i = new ArrayList();

    /* renamed from: j */
    public ArrayDeque f44321j = new ArrayDeque();

    /* renamed from: l */
    public boolean f44323l = false;

    /* renamed from: m */
    public boolean f44324m = false;

    /* renamed from: n */
    public boolean f44325n = false;

    static {
        YM0[] ym0Arr = YM0.f18507a;
        f44311A = C10820ei2.class.getSimpleName();
    }

    public C10820ei2(ReactApplicationContext reactApplicationContext, N61 n61, int i) {
        this.f44313b = n61;
        this.f44316e = new Th2(this, reactApplicationContext, i == -1 ? 8 : i);
        this.f44317f = reactApplicationContext;
    }

    /* renamed from: a */
    public final void m29178a(int i, long j, long j2) {
        ArrayList arrayList;
        ArrayList arrayList2;
        new ArrayList().add("batchId: " + String.valueOf(i));
        AbstractC11621je0.m31682i("UIViewOperationQueue.dispatchViewUpdates".concat(""));
        try {
            long uptimeMillis = SystemClock.uptimeMillis();
            long currentThreadTimeMillis = SystemClock.currentThreadTimeMillis();
            ArrayDeque arrayDeque = null;
            if (this.f44318g.isEmpty()) {
                arrayList = null;
            } else {
                ArrayList arrayList3 = this.f44318g;
                this.f44318g = new ArrayList();
                arrayList = arrayList3;
            }
            if (this.f44319h.isEmpty()) {
                arrayList2 = null;
            } else {
                ArrayList arrayList4 = this.f44319h;
                this.f44319h = new ArrayList();
                arrayList2 = arrayList4;
            }
            synchronized (this.f44315d) {
                try {
                    if (!this.f44321j.isEmpty()) {
                        arrayDeque = this.f44321j;
                        this.f44321j = new ArrayDeque();
                    }
                } finally {
                }
            }
            E91 e91 = this.f44322k;
            if (e91 != null) {
                C0359FT c0359ft = (C0359FT) e91;
                synchronized (c0359ft) {
                    c0359ft.f4268c.add(Long.valueOf(System.nanoTime()));
                }
            }
            Mh2 mh2 = new Mh2(this, i, arrayList, arrayDeque, arrayList2, j, j2, uptimeMillis, currentThreadTimeMillis);
            new ArrayList().add("batchId: " + String.valueOf(i));
            AbstractC11621je0.m31682i("acquiring mDispatchRunnablesLock".concat(""));
            synchronized (this.f44314c) {
                Trace.endSection();
                this.f44320i.add(mh2);
            }
            if (!this.f44323l) {
                UiThreadUtil.runOnUiThread(new C6638gb(this, this.f44317f, 2));
            }
            Trace.endSection();
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }

    /* renamed from: b */
    public final void m29179b(S92 s92, int i, String str, C11398iC1 c11398iC1) {
        synchronized (this.f44315d) {
            this.f44336y++;
            this.f44321j.addLast(new Ph2(this, s92, i, str, c11398iC1));
        }
    }

    /* renamed from: c */
    public final void m29180c() {
        if (this.f44324m) {
            AbstractC13498v50.m35073s("ReactNative", "Not flushing pending UI operations because of previously thrown Exception");
            return;
        }
        synchronized (this.f44314c) {
            if (this.f44320i.isEmpty()) {
                return;
            }
            ArrayList arrayList = this.f44320i;
            this.f44320i = new ArrayList();
            long uptimeMillis = SystemClock.uptimeMillis();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((Runnable) it.next()).run();
            }
            if (this.f44325n) {
                this.f44333v = SystemClock.uptimeMillis() - uptimeMillis;
                this.f44334w = this.f44326o;
                this.f44325n = false;
                AbstractC13263th0.m34716g("batchedExecutionTime", 0);
                AbstractC13263th0.m34725r("batchedExecutionTime", 0);
            }
            this.f44326o = 0L;
        }
    }
}
