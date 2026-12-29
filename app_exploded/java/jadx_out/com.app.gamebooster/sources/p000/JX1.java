package p000;

import android.os.SystemClock;
import android.util.Log;
import java.util.Collections;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class JX1 implements InterfaceC0021AJ, InterfaceC8561zJ {

    /* renamed from: a */
    public final C8297vM f7206a;

    /* renamed from: b */
    public final RunnableC8496yM f7207b;

    /* renamed from: c */
    public volatile int f7208c;

    /* renamed from: d */
    public volatile C8228uJ f7209d;

    /* renamed from: e */
    public volatile Object f7210e;

    /* renamed from: f */
    public volatile U01 f7211f;

    /* renamed from: g */
    public volatile C8294vJ f7212g;

    public JX1(C8297vM c8297vM, RunnableC8496yM runnableC8496yM) {
        this.f7206a = c8297vM;
        this.f7207b = runnableC8496yM;
    }

    @Override // p000.InterfaceC8561zJ
    /* renamed from: a */
    public final void mo3818a(KF0 kf0, Object obj, InterfaceC8493yJ interfaceC8493yJ, int i, KF0 kf02) {
        this.f7207b.mo3818a(kf0, obj, interfaceC8493yJ, this.f7211f.f15134c.mo2373e(), kf0);
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x000e, code lost:
    
        if (m3820d(r0) == false) goto L16;
     */
    @Override // p000.InterfaceC0021AJ
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean mo136b() {
        /*
            r6 = this;
            java.lang.Object r0 = r6.f7210e
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L20
            java.lang.Object r0 = r6.f7210e
            r6.f7210e = r1
            boolean r0 = r6.m3820d(r0)     // Catch: java.io.IOException -> L11
            if (r0 != 0) goto L20
            goto L2c
        L11:
            r0 = move-exception
            r3 = 3
            java.lang.String r4 = "SourceGenerator"
            boolean r3 = android.util.Log.isLoggable(r4, r3)
            if (r3 == 0) goto L20
            java.lang.String r3 = "Failed to properly rewind or write data to cache"
            android.util.Log.d(r4, r3, r0)
        L20:
            uJ r0 = r6.f7209d
            if (r0 == 0) goto L2d
            uJ r0 = r6.f7209d
            boolean r0 = r0.mo136b()
            if (r0 == 0) goto L2d
        L2c:
            return r2
        L2d:
            r6.f7209d = r1
            r6.f7211f = r1
            r0 = 0
        L32:
            if (r0 != 0) goto L91
            int r1 = r6.f7208c
            vM r3 = r6.f7206a
            java.util.ArrayList r3 = r3.m35121b()
            int r3 = r3.size()
            if (r1 >= r3) goto L91
            vM r1 = r6.f7206a
            java.util.ArrayList r1 = r1.m35121b()
            int r3 = r6.f7208c
            int r4 = r3 + 1
            r6.f7208c = r4
            java.lang.Object r1 = r1.get(r3)
            U01 r1 = (p000.U01) r1
            r6.f7211f = r1
            U01 r1 = r6.f7211f
            if (r1 == 0) goto L32
            vM r1 = r6.f7206a
            nU r1 = r1.f59011p
            U01 r3 = r6.f7211f
            yJ r3 = r3.f15134c
            int r3 = r3.mo2373e()
            boolean r1 = r1.m32725a(r3)
            if (r1 != 0) goto L7c
            vM r1 = r6.f7206a
            U01 r3 = r6.f7211f
            yJ r3 = r3.f15134c
            java.lang.Class r3 = r3.mo2370a()
            ZP0 r1 = r1.m35122c(r3)
            if (r1 == 0) goto L32
        L7c:
            U01 r0 = r6.f7211f
            U01 r1 = r6.f7211f
            yJ r1 = r1.f15134c
            vM r3 = r6.f7206a
            bs1 r3 = r3.f59010o
            PH1 r4 = new PH1
            r5 = 0
            r4.<init>(r5, r6, r0)
            r1.mo2372d(r3, r4)
            r0 = r2
            goto L32
        L91:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.JX1.mo136b():boolean");
    }

    @Override // p000.InterfaceC8561zJ
    /* renamed from: c */
    public final void mo3819c(KF0 kf0, Exception exc, InterfaceC8493yJ interfaceC8493yJ, int i) {
        this.f7207b.mo3819c(kf0, exc, interfaceC8493yJ, this.f7211f.f15134c.mo2373e());
    }

    @Override // p000.InterfaceC0021AJ
    public final void cancel() {
        U01 u01 = this.f7211f;
        if (u01 != null) {
            u01.f15134c.cancel();
        }
    }

    /* renamed from: d */
    public final boolean m3820d(Object obj) {
        Throwable th;
        int i = AbstractC13715wS0.f59737b;
        long elapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
        boolean z = false;
        try {
            InterfaceC0549IJ m29413g = this.f7206a.f58998c.m35184a().m29413g(obj);
            Object mo3444d = m29413g.mo3444d();
            J00 m35123d = this.f7206a.m35123d(mo3444d);
            C0495HS c0495hs = new C0495HS(m35123d, mo3444d, this.f7206a.f59004i);
            KF0 kf0 = this.f7211f.f15132a;
            C8297vM c8297vM = this.f7206a;
            C8294vJ c8294vJ = new C8294vJ(kf0, c8297vM.f59009n);
            InterfaceC6697hU m35259f = c8297vM.f59003h.m35259f();
            m35259f.mo10890j(c8294vJ, c0495hs);
            if (Log.isLoggable("SourceGenerator", 2)) {
                Log.v("SourceGenerator", "Finished encoding source to cache, key: " + c8294vJ + ", data: " + obj + ", encoder: " + m35123d + ", duration: " + AbstractC13715wS0.m35396a(elapsedRealtimeNanos));
            }
            if (m35259f.mo10889d(c8294vJ) != null) {
                this.f7212g = c8294vJ;
                this.f7209d = new C8228uJ(Collections.singletonList(this.f7211f.f15132a), this.f7206a, this);
                this.f7211f.f15134c.mo2371b();
                return true;
            }
            if (Log.isLoggable("SourceGenerator", 3)) {
                Log.d("SourceGenerator", "Attempt to write: " + this.f7212g + ", data: " + obj + " to the disk cache failed, maybe the disk cache is disabled? Trying to decode the data directly...");
            }
            try {
                this.f7207b.mo3818a(this.f7211f.f15132a, m29413g.mo3444d(), this.f7211f.f15134c, this.f7211f.f15134c.mo2373e(), this.f7211f.f15132a);
                return false;
            } catch (Throwable th2) {
                th = th2;
                z = true;
                if (z) {
                    throw th;
                }
                this.f7211f.f15134c.mo2371b();
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }
}
