package p000;

import java.util.HashMap;
import java.util.Map;

/* renamed from: vJ0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C13534vJ0 {

    /* renamed from: a */
    public final AbstractC10837eo1 f58960a;

    /* renamed from: c */
    public boolean f58962c;

    /* renamed from: d */
    public boolean f58963d;

    /* renamed from: e */
    public boolean f58964e;

    /* renamed from: f */
    public InterfaceC8216u7 f58965f;

    /* renamed from: h */
    public final /* synthetic */ int f58967h;

    /* renamed from: b */
    public boolean f58961b = true;

    /* renamed from: g */
    public final HashMap f58966g = new HashMap();

    /* JADX WARN: Multi-variable type inference failed */
    public C13534vJ0(InterfaceC8216u7 interfaceC8216u7, int i) {
        this.f58967h = i;
        this.f58960a = (AbstractC10837eo1) interfaceC8216u7;
    }

    /* JADX WARN: Type inference failed for: r12v5, types: [bf0, kotlin.jvm.functions.Function2] */
    /* JADX WARN: Type inference failed for: r3v7, types: [eo1, u7] */
    /* renamed from: a */
    public static final void m35110a(C13534vJ0 c13534vJ0, C9916Xk0 c9916Xk0, int i, AbstractC11715k91 abstractC11715k91) {
        HashMap hashMap = c13534vJ0.f58966g;
        float f = i;
        long floatToRawIntBits = Float.floatToRawIntBits(f) << 32;
        long floatToRawIntBits2 = Float.floatToRawIntBits(f) & 4294967295L;
        while (true) {
            long j = floatToRawIntBits | floatToRawIntBits2;
            do {
                switch (c13534vJ0.f58967h) {
                    case 0:
                        InterfaceC8943Fj1 interfaceC8943Fj1 = abstractC11715k91.f50652L;
                        if (interfaceC8943Fj1 != null) {
                            j = ((C13429ui0) interfaceC8943Fj1).m34984c(j, false);
                        }
                        j = FB1.m2170t0(j, abstractC11715k91.f50664z);
                        break;
                    default:
                        AbstractC10129aU0 mo1419S0 = abstractC11715k91.mo1419S0();
                        AbstractC10379bz0.m10862n(mo1419S0);
                        long j2 = mo1419S0.f20070p;
                        j = C13089sd1.m34282g((Float.floatToRawIntBits((int) (j2 & 4294967295L)) & 4294967295L) | (Float.floatToRawIntBits((int) (j2 >> 32)) << 32), j);
                        break;
                }
                abstractC11715k91 = abstractC11715k91.f50655q;
                AbstractC10379bz0.m10862n(abstractC11715k91);
                if (abstractC11715k91.equals(c13534vJ0.f58960a.mo29116J())) {
                    int round = Math.round(c9916Xk0 instanceof C9916Xk0 ? Float.intBitsToFloat((int) (j & 4294967295L)) : Float.intBitsToFloat((int) (j >> 32)));
                    if (hashMap.containsKey(c9916Xk0)) {
                        int intValue = ((Number) AbstractC10949fW0.m29435h0(c9916Xk0, hashMap)).intValue();
                        C9916Xk0 c9916Xk02 = AbstractC8081s7.f56703a;
                        round = ((Number) c9916Xk0.f17940a.invoke(Integer.valueOf(intValue), Integer.valueOf(round))).intValue();
                    }
                    hashMap.put(c9916Xk0, Integer.valueOf(round));
                    return;
                }
            } while (!c13534vJ0.m35111b(abstractC11715k91).containsKey(c9916Xk0));
            float m35112c = c13534vJ0.m35112c(abstractC11715k91, c9916Xk0);
            long floatToRawIntBits3 = Float.floatToRawIntBits(m35112c);
            long floatToRawIntBits4 = Float.floatToRawIntBits(m35112c);
            floatToRawIntBits = floatToRawIntBits3 << 32;
            floatToRawIntBits2 = floatToRawIntBits4 & 4294967295L;
        }
    }

    /* renamed from: b */
    public final Map m35111b(AbstractC11715k91 abstractC11715k91) {
        switch (this.f58967h) {
            case 0:
                return abstractC11715k91.mo8610C0().mo510a();
            default:
                AbstractC10129aU0 mo1419S0 = abstractC11715k91.mo1419S0();
                AbstractC10379bz0.m10862n(mo1419S0);
                return mo1419S0.mo8610C0().mo510a();
        }
    }

    /* renamed from: c */
    public final int m35112c(AbstractC11715k91 abstractC11715k91, C9916Xk0 c9916Xk0) {
        switch (this.f58967h) {
            case 0:
                return abstractC11715k91.m8620x0(c9916Xk0);
            default:
                AbstractC10129aU0 mo1419S0 = abstractC11715k91.mo1419S0();
                AbstractC10379bz0.m10862n(mo1419S0);
                return mo1419S0.m8620x0(c9916Xk0);
        }
    }

    /* renamed from: d */
    public final boolean m35113d() {
        return this.f58962c || this.f58963d || this.f58964e;
    }

    /* renamed from: e */
    public final boolean m35114e() {
        m35117h();
        return this.f58965f != null;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [eo1, u7] */
    /* renamed from: f */
    public final void m35115f() {
        this.f58961b = true;
        ?? r0 = this.f58960a;
        InterfaceC8216u7 mo29122j = r0.mo29122j();
        if (mo29122j == null) {
            return;
        }
        if (this.f58962c) {
            mo29122j.requestLayout();
        }
        if (this.f58963d) {
            r0.mo29120g0();
        }
        if (this.f58964e) {
            r0.requestLayout();
        }
        mo29122j.mo29119a().m35115f();
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [eo1, u7] */
    /* renamed from: g */
    public final void m35116g() {
        HashMap hashMap = this.f58966g;
        hashMap.clear();
        C8150t7 c8150t7 = new C8150t7(this, 0);
        ?? r2 = this.f58960a;
        r2.mo29118V(c8150t7);
        hashMap.putAll(m35111b(r2.mo29116J()));
        this.f58961b = false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0020, code lost:
    
        if (r0 != false) goto L29;
     */
    /* JADX WARN: Type inference failed for: r1v0, types: [eo1, u7] */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m35117h() {
        /*
            r2 = this;
            boolean r0 = r2.m35113d()
            eo1 r1 = r2.f58960a
            if (r0 == 0) goto L9
            goto L51
        L9:
            u7 r0 = r1.mo29122j()
            if (r0 != 0) goto L10
            goto L53
        L10:
            vJ0 r0 = r0.mo29119a()
            u7 r1 = r0.f58965f
            if (r1 == 0) goto L23
            vJ0 r0 = r1.mo29119a()
            boolean r0 = r0.m35113d()
            if (r0 == 0) goto L23
            goto L51
        L23:
            u7 r0 = r2.f58965f
            if (r0 == 0) goto L53
            vJ0 r1 = r0.mo29119a()
            boolean r1 = r1.m35113d()
            if (r1 == 0) goto L32
            goto L53
        L32:
            u7 r1 = r0.mo29122j()
            if (r1 == 0) goto L41
            vJ0 r1 = r1.mo29119a()
            if (r1 == 0) goto L41
            r1.m35117h()
        L41:
            u7 r0 = r0.mo29122j()
            if (r0 == 0) goto L50
            vJ0 r0 = r0.mo29119a()
            if (r0 == 0) goto L50
            u7 r1 = r0.f58965f
            goto L51
        L50:
            r1 = 0
        L51:
            r2.f58965f = r1
        L53:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C13534vJ0.m35117h():void");
    }
}
