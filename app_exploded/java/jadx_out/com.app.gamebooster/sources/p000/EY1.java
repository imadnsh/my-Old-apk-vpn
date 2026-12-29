package p000;

import android.graphics.PointF;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class EY1 extends AbstractC8458xm {

    /* renamed from: i */
    public final PointF f3462i;

    /* renamed from: j */
    public final PointF f3463j;

    /* renamed from: k */
    public final C13021s90 f3464k;

    /* renamed from: l */
    public final C13021s90 f3465l;

    /* renamed from: m */
    public C9076Hw0 f3466m;

    /* renamed from: n */
    public C9076Hw0 f3467n;

    public EY1(C13021s90 c13021s90, C13021s90 c13021s902) {
        super(Collections.EMPTY_LIST);
        this.f3462i = new PointF();
        this.f3463j = new PointF();
        this.f3464k = c13021s90;
        this.f3465l = c13021s902;
        mo1905i(this.f60588d);
    }

    @Override // p000.AbstractC8458xm
    /* renamed from: e */
    public final Object mo1903e() {
        return m1906l();
    }

    @Override // p000.AbstractC8458xm
    /* renamed from: f */
    public final /* bridge */ /* synthetic */ Object mo1904f(RG0 rg0, float f) {
        return m1906l();
    }

    @Override // p000.AbstractC8458xm
    /* renamed from: i */
    public final void mo1905i(float f) {
        C13021s90 c13021s90 = this.f3464k;
        c13021s90.mo1905i(f);
        C13021s90 c13021s902 = this.f3465l;
        c13021s902.mo1905i(f);
        this.f3462i.set(((Float) c13021s90.mo1903e()).floatValue(), ((Float) c13021s902.mo1903e()).floatValue());
        int i = 0;
        while (true) {
            ArrayList arrayList = this.f60585a;
            if (i >= arrayList.size()) {
                return;
            }
            ((InterfaceC8258um) arrayList.get(i)).mo1932a();
            i++;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x007e  */
    /* renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.graphics.PointF m1906l() {
        /*
            r12 = this;
            Hw0 r0 = r12.f3466m
            r1 = 0
            if (r0 == 0) goto L39
            s90 r0 = r12.f3464k
            vm r2 = r0.f60587c
            RG0 r2 = r2.mo4559f()
            if (r2 == 0) goto L39
            java.lang.Float r3 = r2.f12996h
            Hw0 r4 = r12.f3466m
            float r5 = r2.f12995g
            if (r3 != 0) goto L19
            r6 = r5
            goto L1e
        L19:
            float r3 = r3.floatValue()
            r6 = r3
        L1e:
            java.lang.Object r3 = r2.f12990b
            r7 = r3
            java.lang.Float r7 = (java.lang.Float) r7
            java.lang.Object r2 = r2.f12991c
            r8 = r2
            java.lang.Float r8 = (java.lang.Float) r8
            float r9 = r0.m35838c()
            float r10 = r0.m35839d()
            float r11 = r0.f60588d
            java.lang.Object r0 = r4.m3341G(r5, r6, r7, r8, r9, r10, r11)
            java.lang.Float r0 = (java.lang.Float) r0
            goto L3a
        L39:
            r0 = r1
        L3a:
            Hw0 r2 = r12.f3467n
            if (r2 == 0) goto L71
            s90 r2 = r12.f3465l
            vm r3 = r2.f60587c
            RG0 r3 = r3.mo4559f()
            if (r3 == 0) goto L71
            java.lang.Float r1 = r3.f12996h
            Hw0 r4 = r12.f3467n
            float r5 = r3.f12995g
            if (r1 != 0) goto L52
            r6 = r5
            goto L57
        L52:
            float r1 = r1.floatValue()
            r6 = r1
        L57:
            java.lang.Object r1 = r3.f12990b
            r7 = r1
            java.lang.Float r7 = (java.lang.Float) r7
            java.lang.Object r1 = r3.f12991c
            r8 = r1
            java.lang.Float r8 = (java.lang.Float) r8
            float r9 = r2.m35838c()
            float r10 = r2.m35839d()
            float r11 = r2.f60588d
            java.lang.Object r1 = r4.m3341G(r5, r6, r7, r8, r9, r10, r11)
            java.lang.Float r1 = (java.lang.Float) r1
        L71:
            r2 = 0
            android.graphics.PointF r3 = r12.f3462i
            android.graphics.PointF r4 = r12.f3463j
            if (r0 != 0) goto L7e
            float r0 = r3.x
            r4.set(r0, r2)
            goto L85
        L7e:
            float r0 = r0.floatValue()
            r4.set(r0, r2)
        L85:
            if (r1 != 0) goto L8f
            float r0 = r4.x
            float r1 = r3.y
            r4.set(r0, r1)
            return r4
        L8f:
            float r0 = r4.x
            float r1 = r1.floatValue()
            r4.set(r0, r1)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.EY1.m1906l():android.graphics.PointF");
    }
}
