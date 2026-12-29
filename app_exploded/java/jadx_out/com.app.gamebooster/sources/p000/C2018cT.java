package p000;

import android.content.res.AssetManager;
import android.os.Build;
import android.view.ViewConfiguration;
import com.unity3d.services.UnityAdsConstants;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.Serializable;
import java.util.Collection;
import java.util.concurrent.Executor;

/* renamed from: cT */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C2018cT {

    /* renamed from: a */
    public boolean f22507a;

    /* renamed from: b */
    public final Object f22508b;

    /* renamed from: c */
    public final Object f22509c;

    /* renamed from: d */
    public final Serializable f22510d;

    /* renamed from: e */
    public Object f22511e;

    /* renamed from: f */
    public final Object f22512f;

    /* renamed from: g */
    public Object f22513g;

    /* renamed from: h */
    public Object f22514h;

    public C2018cT(C11912lO1 c11912lO1, C0941O5 c0941o5, C8286vB c8286vB, InterfaceC2015cR interfaceC2015cR) {
        this.f22508b = c11912lO1;
        this.f22509c = c0941o5;
        this.f22510d = c8286vB;
        this.f22511e = interfaceC2015cR;
        this.f22512f = AbstractC13426uh0.m34960a(Integer.MAX_VALUE, 6, null);
        this.f22514h = new C11197gz2(24, (byte) 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0123 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0124 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0032  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object m11040a(p000.C2018cT r16, p000.C11912lO1 r17, p000.C11368i21 r18, float r19, float r20, p000.AbstractC0017AF r21) {
        /*
            Method dump skipped, instructions count: 293
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C2018cT.m11040a(cT, lO1, i21, float, float, AF):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object m11041b(p000.C2018cT r14, p000.YE1 r15, p000.VE1 r16, p000.C11912lO1 r17, p000.YE1 r18, long r19, p000.AbstractC0017AF r21) {
        /*
            r0 = r19
            r2 = r21
            boolean r3 = r2 instanceof p000.C12183n21
            if (r3 == 0) goto L17
            r3 = r2
            n21 r3 = (p000.C12183n21) r3
            int r4 = r3.f52892l
            r5 = -2147483648(0xffffffff80000000, float:-0.0)
            r6 = r4 & r5
            if (r6 == 0) goto L17
            int r4 = r4 - r5
            r3.f52892l = r4
            goto L1c
        L17:
            n21 r3 = new n21
            r3.<init>(r2)
        L1c:
            java.lang.Object r2 = r3.f52891k
            TG r4 = p000.EnumC1281TG.f14601a
            int r5 = r3.f52892l
            r6 = 1
            if (r5 == 0) goto L40
            if (r5 != r6) goto L38
            YE1 r14 = r3.f52890j
            lO1 r0 = r3.f52889i
            VE1 r1 = r3.f52888h
            YE1 r4 = r3.f52887g
            cT r3 = r3.f52886f
            p000.AbstractC13426uh0.m34954S(r2)
            r9 = r14
            r8 = r0
            r14 = r3
            goto L6d
        L38:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r14.<init>(r0)
            throw r14
        L40:
            p000.AbstractC13426uh0.m34954S(r2)
            r7 = 0
            int r2 = (r0 > r7 ? 1 : (r0 == r7 ? 0 : -1))
            if (r2 >= 0) goto L4c
            java.lang.Boolean r14 = java.lang.Boolean.FALSE
            return r14
        L4c:
            o21 r2 = new o21
            r5 = 0
            r2.<init>(r14, r5)
            r3.f52886f = r14
            r3.f52887g = r15
            r7 = r16
            r3.f52888h = r7
            r8 = r17
            r3.f52889i = r8
            r9 = r18
            r3.f52890j = r9
            r3.f52892l = r6
            java.lang.Object r2 = p000.C90.m1100m0(r0, r2, r3)
            if (r2 != r4) goto L6b
            return r4
        L6b:
            r4 = r15
            r1 = r7
        L6d:
            i21 r2 = (p000.C11368i21) r2
            if (r2 == 0) goto La8
            java.lang.Object r0 = r4.f18428a
            i21 r0 = (p000.C11368i21) r0
            boolean r0 = r0.f46785c
            long r10 = r2.f46783a
            long r12 = r2.f46784b
            i21 r3 = new i21
            r20 = r0
            r15 = r3
            r16 = r10
            r18 = r12
            r15.<init>(r16, r18, r20)
            r0 = r15
            r4.f18428a = r0
            long r3 = r8.m32206e(r10)
            float r0 = r8.m32210i(r3)
            r1.f16160a = r0
            r0 = 30
            r3 = 0
            jd r0 = p000.LV1.m4371a(r3, r3, r0)
            r9.f18428a = r0
            r14.m11047h(r2)
            float r14 = r1.f16160a
            boolean r14 = p000.AbstractC11205h21.m29978a(r14)
            r14 = r14 ^ r6
            goto La9
        La8:
            r14 = 0
        La9:
            java.lang.Boolean r14 = java.lang.Boolean.valueOf(r14)
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C2018cT.m11041b(cT, YE1, VE1, lO1, YE1, long, AF):java.lang.Object");
    }

    /* renamed from: g */
    public static C11368i21 m11042g(C7496jr c7496jr) {
        C11368i21 c11368i21 = null;
        C12734qQ1 m10831N = AbstractC10379bz0.m10831N(new C12675q21(new C6552fG(c7496jr, 17), null));
        while (m10831N.hasNext()) {
            C11368i21 c11368i212 = (C11368i21) m10831N.next();
            if (c11368i21 != null) {
                c11368i212 = c11368i21.m30165a(c11368i212);
            }
            c11368i21 = c11368i212;
        }
        return c11368i21;
    }

    /* renamed from: c */
    public float m11043c(C11423iO1 c11423iO1, float f) {
        C11912lO1 c11912lO1 = (C11912lO1) this.f22508b;
        long m32209h = c11912lO1.m32209h(c11912lO1.m32205d(f));
        C11912lO1 c11912lO12 = c11423iO1.f47097a;
        return c11912lO1.m32208g(c11912lO1.m32206e(c11912lO12.m32204c(c11912lO12.f51547k, m32209h, 1)));
    }

    /* JADX WARN: Type inference failed for: r13v2, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Object, java.util.List] */
    /* renamed from: d */
    public boolean m11044d(C9279Lp1 c9279Lp1) {
        long j;
        ViewConfiguration viewConfiguration = (ViewConfiguration) ((C0941O5) this.f22509c).f10640b;
        float f = -viewConfiguration.getScaledVerticalScrollFactor();
        float f2 = -viewConfiguration.getScaledHorizontalScrollFactor();
        ?? r2 = c9279Lp1.f8964a;
        C13089sd1 c13089sd1 = new C13089sd1(0L);
        int size = ((Collection) r2).size();
        int i = 0;
        while (true) {
            j = c13089sd1.f57104a;
            if (i >= size) {
                break;
            }
            c13089sd1 = new C13089sd1(C13089sd1.m34282g(j, ((C9765Up1) r2.get(i)).f15753j));
            i++;
        }
        long floatToRawIntBits = (Float.floatToRawIntBits(Float.intBitsToFloat((int) (j >> 32)) * f2) << 32) | (Float.floatToRawIntBits(Float.intBitsToFloat((int) (j & 4294967295L)) * f) & 4294967295L);
        C11912lO1 c11912lO1 = (C11912lO1) this.f22508b;
        float m32210i = c11912lO1.m32210i(c11912lO1.m32206e(floatToRawIntBits));
        return m32210i != UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT ? (m32210i > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT ? 1 : (m32210i == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT ? 0 : -1)) > 0 ? c11912lO1.f51537a.mo3055d() : c11912lO1.f51537a.mo3054c() : false ? !(((C7496jr) this.f22512f).mo30060l(new C11368i21(floatToRawIntBits, ((C9765Up1) AbstractC8207tz.m34795Q0(c9279Lp1.f8964a)).f15745b, false)) instanceof C0864Mv) : this.f22507a;
    }

    /* renamed from: e */
    public FileInputStream m11045e(AssetManager assetManager, String str) {
        try {
            return assetManager.openFd(str).createInputStream();
        } catch (FileNotFoundException e) {
            String message = e.getMessage();
            if (message == null || !message.contains("compressed")) {
                return null;
            }
            ((InterfaceC8853Ds1) this.f22509c).mo1666e();
            return null;
        }
    }

    /* renamed from: f */
    public void m11046f(int i, Serializable serializable) {
        ((Executor) this.f22508b).execute(new RunnableC6677hB(this, i, serializable, 2));
    }

    /* renamed from: h */
    public void m11047h(C11368i21 c11368i21) {
        C11197gz2 c11197gz2 = (C11197gz2) this.f22514h;
        long j = c11368i21.f46784b;
        long j2 = c11368i21.f46783a;
        ((C13769wm2) c11197gz2.f45979b).m35507a(Float.intBitsToFloat((int) (j2 >> 32)), j);
        ((C13769wm2) c11197gz2.f45980c).m35507a(Float.intBitsToFloat((int) (j2 & 4294967295L)), j);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object m11048i(p000.C11912lO1 r5, p000.C12020m21 r6, p000.AbstractC0017AF r7) {
        /*
            r4 = this;
            boolean r0 = r7 instanceof p000.C12838r21
            if (r0 == 0) goto L13
            r0 = r7
            r21 r0 = (p000.C12838r21) r0
            int r1 = r0.f55914h
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f55914h = r1
            goto L18
        L13:
            r21 r0 = new r21
            r0.<init>(r4, r7)
        L18:
            java.lang.Object r7 = r0.f55912f
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r0.f55914h
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            p000.AbstractC13426uh0.m34954S(r7)
            goto L4d
        L27:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L2f:
            p000.AbstractC13426uh0.m34954S(r7)
            r4.f22507a = r3
            s21 r7 = new s21
            r2 = 0
            r7.<init>(r5, r6, r2)
            r0.f55914h = r3
            B90 r5 = new B90
            HG r6 = r0.getContext()
            r2 = 1
            r5.<init>(r6, r0, r2)
            java.lang.Object r5 = p000.AbstractC6490eM.m29079o0(r5, r3, r5, r7)
            if (r5 != r1) goto L4d
            return r1
        L4d:
            r5 = 0
            r4.f22507a = r5
            Ti2 r5 = p000.Ti2.f14964a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C2018cT.m11048i(lO1, m21, AF):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6, types: [java.io.Serializable] */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9 */
    public C2018cT(AssetManager assetManager, Executor executor, InterfaceC8853Ds1 interfaceC8853Ds1, String str, File file) {
        ?? r1;
        this.f22507a = false;
        this.f22508b = executor;
        this.f22509c = interfaceC8853Ds1;
        this.f22513g = str;
        this.f22512f = file;
        int i = Build.VERSION.SDK_INT;
        if (i >= 31) {
            r1 = AbstractC1609YI.f18463l;
        } else {
            switch (i) {
                case 27:
                    r1 = AbstractC1609YI.f18465n;
                    break;
                case 28:
                case 29:
                case 30:
                    r1 = AbstractC1609YI.f18464m;
                    break;
                default:
                    r1 = 0;
                    break;
            }
        }
        this.f22510d = r1;
    }
}
