package p000;

import java.util.Collection;
import kotlin.jvm.functions.Function2;

/* renamed from: gW */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public abstract class AbstractC6633gW {

    /* renamed from: a */
    public static final float f45626a = ((float) 0.125d) / 18;

    /* JADX WARN: Code restructure failed: missing block: B:44:0x00cb, code lost:
    
        if (p000.C13089sd1.m34277b(p000.AbstractC12586pY0.m33259B(r11, true), 0) == false) goto L47;
     */
    /* JADX WARN: Removed duplicated region for block: B:12:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0065 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x008f A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0026  */
    /* JADX WARN: Type inference failed for: r2v14, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:38:0x0066 -> B:10:0x006b). Please report as a decompilation issue!!! */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object m29779a(p000.InterfaceC7978ql r17, long r18, p000.AbstractC0017AF r20) {
        /*
            Method dump skipped, instructions count: 217
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.AbstractC6633gW.m29779a(ql, long, AF):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:14:0x00a3 A[Catch: PointerEventTimeoutCancellationException -> 0x00ac, TRY_LEAVE, TryCatch #0 {PointerEventTimeoutCancellationException -> 0x00ac, blocks: (B:11:0x002a, B:12:0x009f, B:14:0x00a3, B:34:0x0085), top: B:7:0x0020 }] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0022  */
    /* JADX WARN: Type inference failed for: r10v3, types: [YE1] */
    /* JADX WARN: Type inference failed for: r10v6 */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* JADX WARN: Type inference failed for: r12v7, types: [java.lang.Object, java.util.List] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object m29780b(p000.InterfaceC7978ql r9, long r10, p000.AbstractC0017AF r12) {
        /*
            boolean r0 = r12 instanceof p000.C1957bW
            if (r0 == 0) goto L13
            r0 = r12
            bW r0 = (p000.C1957bW) r0
            int r1 = r0.f21830j
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f21830j = r1
            goto L18
        L13:
            bW r0 = new bW
            r0.<init>(r12)
        L18:
            java.lang.Object r12 = r0.f21829i
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r0.f21830j
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L37
            if (r2 != r3) goto L2f
            TE1 r9 = r0.f21828h
            YE1 r10 = r0.f21827g
            Up1 r11 = r0.f21826f
            p000.AbstractC13426uh0.m34954S(r12)     // Catch: androidx.compose.p003ui.input.pointer.PointerEventTimeoutCancellationException -> Lac
            goto L9f
        L2f:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L37:
            p000.AbstractC13426uh0.m34954S(r12)
            X32 r9 = (p000.X32) r9
            Z32 r12 = r9.f17386f
            Lp1 r12 = r12.f18979f
            boolean r12 = m29784f(r12, r10)
            if (r12 == 0) goto L47
            goto Lab
        L47:
            Z32 r12 = r9.f17386f
            Lp1 r12 = r12.f18979f
            java.lang.Object r12 = r12.f8964a
            r2 = r12
            java.util.Collection r2 = (java.util.Collection) r2
            int r2 = r2.size()
            r5 = 0
        L55:
            if (r5 >= r2) goto L6a
            java.lang.Object r6 = r12.get(r5)
            r7 = r6
            Up1 r7 = (p000.C9765Up1) r7
            long r7 = r7.f15744a
            boolean r7 = p000.Y51.m8438w(r7, r10)
            if (r7 == 0) goto L67
            goto L6b
        L67:
            int r5 = r5 + 1
            goto L55
        L6a:
            r6 = r4
        L6b:
            r11 = r6
            Up1 r11 = (p000.C9765Up1) r11
            if (r11 != 0) goto L71
            goto Lab
        L71:
            YE1 r10 = new YE1
            r10.<init>()
            YE1 r12 = new YE1
            r12.<init>()
            r12.f18428a = r11
            Bn2 r2 = r9.m8121m()
            long r5 = r2.mo851b()
            TE1 r2 = new TE1     // Catch: androidx.compose.p003ui.input.pointer.PointerEventTimeoutCancellationException -> Lac
            r2.<init>()     // Catch: androidx.compose.p003ui.input.pointer.PointerEventTimeoutCancellationException -> Lac
            cW r7 = new cW     // Catch: androidx.compose.p003ui.input.pointer.PointerEventTimeoutCancellationException -> Lac
            r7.<init>(r2, r12, r10, r4)     // Catch: androidx.compose.p003ui.input.pointer.PointerEventTimeoutCancellationException -> Lac
            r0.f21826f = r11     // Catch: androidx.compose.p003ui.input.pointer.PointerEventTimeoutCancellationException -> Lac
            r0.f21827g = r10     // Catch: androidx.compose.p003ui.input.pointer.PointerEventTimeoutCancellationException -> Lac
            r0.f21828h = r2     // Catch: androidx.compose.p003ui.input.pointer.PointerEventTimeoutCancellationException -> Lac
            r0.f21830j = r3     // Catch: androidx.compose.p003ui.input.pointer.PointerEventTimeoutCancellationException -> Lac
            java.lang.Object r9 = r9.m8122t(r5, r7, r0)     // Catch: androidx.compose.p003ui.input.pointer.PointerEventTimeoutCancellationException -> Lac
            if (r9 != r1) goto L9e
            return r1
        L9e:
            r9 = r2
        L9f:
            boolean r9 = r9.f14597a     // Catch: androidx.compose.p003ui.input.pointer.PointerEventTimeoutCancellationException -> Lac
            if (r9 == 0) goto Lab
            java.lang.Object r9 = r10.f18428a     // Catch: androidx.compose.p003ui.input.pointer.PointerEventTimeoutCancellationException -> Lac
            Up1 r9 = (p000.C9765Up1) r9     // Catch: androidx.compose.p003ui.input.pointer.PointerEventTimeoutCancellationException -> Lac
            if (r9 != 0) goto Laa
            return r11
        Laa:
            return r9
        Lab:
            return r4
        Lac:
            java.lang.Object r9 = r10.f18428a
            Up1 r9 = (p000.C9765Up1) r9
            if (r9 != 0) goto Lb3
            goto Lb4
        Lb3:
            r11 = r9
        Lb4:
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.AbstractC6633gW.m29780b(ql, long, AF):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00d1 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0029  */
    /* JADX WARN: Type inference failed for: r2v9, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:49:0x015c -> B:11:0x0162). Please report as a decompilation issue!!! */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object m29781c(p000.InterfaceC7978ql r20, long r21, p000.C2025ca r23, p000.AbstractC7556km r24) {
        /*
            Method dump skipped, instructions count: 364
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.AbstractC6633gW.m29781c(ql, long, ca, km):java.lang.Object");
    }

    /* renamed from: d */
    public static Object m29782d(InterfaceC9981Yp1 interfaceC9981Yp1, C7684ma c7684ma, Function2 function2, InterfaceC8489yF interfaceC8489yF, int i) {
        C0301Eb c0301Eb = new C0301Eb(19);
        InterfaceC13254te0 interfaceC13254te0 = c7684ma;
        if ((i & 2) != 0) {
            interfaceC13254te0 = new C8475y2(20);
        }
        Object m7255n = U51.m7255n(interfaceC9981Yp1, new C6502eW(new C8475y2(21), new XE1(), null, new C7704mu(c0301Eb, 1), function2, new C8475y2(20), new C1689ZV(interfaceC13254te0, 0), null), interfaceC8489yF);
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        Ti2 ti2 = Ti2.f14964a;
        if (m7255n != enumC1281TG) {
            m7255n = ti2;
        }
        return m7255n == enumC1281TG ? m7255n : ti2;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0044 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x0042 -> B:10:0x0045). Please report as a decompilation issue!!! */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object m29783e(p000.InterfaceC7978ql r4, long r5, kotlin.jvm.functions.Function1 r7, p000.AbstractC0017AF r8) {
        /*
            boolean r0 = r8 instanceof p000.C6569fW
            if (r0 == 0) goto L13
            r0 = r8
            fW r0 = (p000.C6569fW) r0
            int r1 = r0.f45012i
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f45012i = r1
            goto L18
        L13:
            fW r0 = new fW
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.f45011h
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r0.f45012i
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            kotlin.jvm.functions.Function1 r4 = r0.f45010g
            ql r5 = r0.f45009f
            p000.AbstractC13426uh0.m34954S(r8)
            r7 = r4
            r4 = r5
            goto L45
        L2d:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L35:
            p000.AbstractC13426uh0.m34954S(r8)
        L38:
            r0.f45009f = r4
            r0.f45010g = r7
            r0.f45012i = r3
            java.lang.Object r8 = m29779a(r4, r5, r0)
            if (r8 != r1) goto L45
            return r1
        L45:
            Up1 r8 = (p000.C9765Up1) r8
            if (r8 != 0) goto L4c
            java.lang.Boolean r4 = java.lang.Boolean.FALSE
            return r4
        L4c:
            boolean r5 = p000.AbstractC12586pY0.m33281i(r8)
            if (r5 == 0) goto L55
            java.lang.Boolean r4 = java.lang.Boolean.TRUE
            return r4
        L55:
            r7.invoke(r8)
            long r5 = r8.f15744a
            goto L38
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.AbstractC6633gW.m29783e(ql, long, kotlin.jvm.functions.Function1, AF):java.lang.Object");
    }

    /* JADX WARN: Type inference failed for: r6v1, types: [java.lang.Object, java.util.List] */
    /* renamed from: f */
    public static final boolean m29784f(C9279Lp1 c9279Lp1, long j) {
        Object obj;
        ?? r6 = c9279Lp1.f8964a;
        int size = ((Collection) r6).size();
        boolean z = false;
        int i = 0;
        while (true) {
            if (i >= size) {
                obj = null;
                break;
            }
            obj = r6.get(i);
            if (Y51.m8438w(((C9765Up1) obj).f15744a, j)) {
                break;
            }
            i++;
        }
        C9765Up1 c9765Up1 = (C9765Up1) obj;
        if (c9765Up1 != null && c9765Up1.f15747d) {
            z = true;
        }
        return true ^ z;
    }

    /* renamed from: g */
    public static final float m29785g(Bn2 bn2, int i) {
        return i == 2 ? bn2.mo855f() * f45626a : bn2.mo855f();
    }
}
