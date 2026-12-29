package p000;

import android.os.Build;

/* renamed from: mn */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public abstract class AbstractC7697mn {

    /* renamed from: a */
    public static final D02 f52749a = new D02(new C8475y2(12));

    /* renamed from: b */
    public static Boolean f52750b;

    /* JADX WARN: Code restructure failed: missing block: B:32:0x0040, code lost:
    
        if (r0.m29349f(r13) == false) goto L10;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m32536a(p000.C8380wd r12, p000.F92 r13, p000.InterfaceC9033Hb0 r14, java.util.List r15, p000.InterfaceC1537XB r16, int r17) {
        /*
            r0 = r16
            fC r0 = (p000.C6548fC) r0
            D02 r1 = p000.AbstractC7697mn.f52749a
            java.lang.Object r1 = r0.m29357j(r1)
            java.util.concurrent.Executor r1 = (java.util.concurrent.Executor) r1
            r2 = 0
            if (r1 == 0) goto L95
            java.lang.String r3 = r12.f59823b
            int r3 = r3.length()
            boolean r3 = m32537b(r3)
            if (r3 == 0) goto L95
            r3 = -518761746(0xffffffffe11452ee, float:-1.7100586E20)
            r0.m29337Y(r3)
            D02 r3 = p000.AbstractC1277TC.f14557n
            java.lang.Object r3 = r0.m29357j(r3)
            r6 = r3
            bJ0 r6 = (p000.EnumC10270bJ0) r6
            D02 r3 = p000.AbstractC1277TC.f14551h
            java.lang.Object r3 = r0.m29357j(r3)
            r9 = r3
            cR r9 = (p000.InterfaceC2015cR) r9
            r3 = r17 & 112(0x70, float:1.57E-43)
            r3 = r3 ^ 48
            r4 = 1
            r5 = 32
            if (r3 <= r5) goto L42
            boolean r3 = r0.m29349f(r13)     // Catch: java.util.concurrent.RejectedExecutionException -> L91
            if (r3 != 0) goto L46
        L42:
            r3 = r17 & 48
            if (r3 != r5) goto L48
        L46:
            r3 = r4
            goto L49
        L48:
            r3 = r2
        L49:
            int r5 = r6.ordinal()     // Catch: java.util.concurrent.RejectedExecutionException -> L91
            boolean r5 = r0.m29345d(r5)     // Catch: java.util.concurrent.RejectedExecutionException -> L91
            r3 = r3 | r5
            boolean r5 = r0.m29353h(r15)     // Catch: java.util.concurrent.RejectedExecutionException -> L91
            r3 = r3 | r5
            r5 = r17 & 14
            r5 = r5 ^ 6
            r7 = 4
            if (r5 <= r7) goto L64
            boolean r5 = r0.m29349f(r12)     // Catch: java.util.concurrent.RejectedExecutionException -> L91
            if (r5 != 0) goto L6a
        L64:
            r5 = r17 & 6
            if (r5 != r7) goto L69
            goto L6a
        L69:
            r4 = r2
        L6a:
            r3 = r3 | r4
            boolean r4 = r0.m29349f(r9)     // Catch: java.util.concurrent.RejectedExecutionException -> L91
            r3 = r3 | r4
            boolean r4 = r0.m29353h(r14)     // Catch: java.util.concurrent.RejectedExecutionException -> L91
            r3 = r3 | r4
            java.lang.Object r4 = r0.m29325L()     // Catch: java.util.concurrent.RejectedExecutionException -> L91
            if (r3 != 0) goto L7f
            Z81 r3 = p000.C1472WB.f16785a     // Catch: java.util.concurrent.RejectedExecutionException -> L91
            if (r4 != r3) goto L8c
        L7f:
            ln r4 = new ln     // Catch: java.util.concurrent.RejectedExecutionException -> L91
            r11 = 0
            r8 = r12
            r5 = r13
            r10 = r14
            r7 = r15
            r4.<init>(r5, r6, r7, r8, r9, r10, r11)     // Catch: java.util.concurrent.RejectedExecutionException -> L91
            r0.m29358j0(r4)     // Catch: java.util.concurrent.RejectedExecutionException -> L91
        L8c:
            java.lang.Runnable r4 = (java.lang.Runnable) r4     // Catch: java.util.concurrent.RejectedExecutionException -> L91
            r1.execute(r4)     // Catch: java.util.concurrent.RejectedExecutionException -> L91
        L91:
            r0.m29367p(r2)
            return
        L95:
            r12 = -523310345(0xffffffffe0ceeaf7, float:-1.1928001E20)
            r0.m29337Y(r12)
            r0.m29367p(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.AbstractC7697mn.m32536a(wd, F92, Hb0, java.util.List, XB, int):void");
    }

    /* renamed from: b */
    public static final boolean m32537b(int i) {
        if (Build.VERSION.SDK_INT >= 28 && i >= 8 && i < 1000) {
            if (f52750b == null) {
                f52750b = Boolean.valueOf(Runtime.getRuntime().availableProcessors() >= 4);
            }
            Boolean bool = f52750b;
            AbstractC10379bz0.m10862n(bool);
            if (bool.booleanValue()) {
                return true;
            }
        }
        return false;
    }
}
