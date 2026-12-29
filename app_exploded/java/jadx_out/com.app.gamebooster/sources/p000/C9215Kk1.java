package p000;

import com.unity3d.services.UnityAdsConstants;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;

/* renamed from: Kk1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C9215Kk1 implements InterfaceC12420oX0 {

    /* renamed from: a */
    public final List f8158a;

    /* renamed from: b */
    public final int f8159b;

    /* renamed from: c */
    public final int f8160c;

    /* renamed from: d */
    public final int f8161d;

    /* renamed from: e */
    public final EnumC8937Fg1 f8162e;

    /* renamed from: f */
    public final int f8163f;

    /* renamed from: g */
    public final int f8164g;

    /* renamed from: h */
    public final int f8165h;

    /* renamed from: i */
    public final C12747qX0 f8166i;

    /* renamed from: j */
    public final C12747qX0 f8167j;

    /* renamed from: k */
    public final float f8168k;

    /* renamed from: l */
    public final int f8169l;

    /* renamed from: m */
    public final boolean f8170m;

    /* renamed from: n */
    public final MW1 f8171n;

    /* renamed from: o */
    public final InterfaceC12420oX0 f8172o;

    /* renamed from: p */
    public final boolean f8173p;

    /* renamed from: q */
    public final List f8174q;

    /* renamed from: r */
    public final List f8175r;

    /* renamed from: s */
    public final InterfaceC1218SG f8176s;

    /* renamed from: t */
    public final InterfaceC2015cR f8177t;

    /* renamed from: u */
    public final long f8178u;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public /* synthetic */ C9215Kk1(int r24, int r25, int r26, int r27, int r28, int r29, p000.MW1 r30, p000.InterfaceC12420oX0 r31, p000.InterfaceC1218SG r32, p000.InterfaceC2015cR r33, long r34) {
        /*
            r23 = this;
            Fg1 r5 = p000.EnumC8937Fg1.f4455b
            r13 = 0
            r16 = 0
            s00 r1 = p000.C12994s00.f56619a
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r17 = r1
            r18 = r1
            r0 = r23
            r2 = r24
            r3 = r25
            r4 = r26
            r6 = r27
            r7 = r28
            r8 = r29
            r14 = r30
            r15 = r31
            r19 = r32
            r20 = r33
            r21 = r34
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C9215Kk1.<init>(int, int, int, int, int, int, MW1, oX0, SG, cR, long):void");
    }

    @Override // p000.InterfaceC12420oX0
    /* renamed from: a */
    public final Map mo510a() {
        return this.f8172o.mo510a();
    }

    @Override // p000.InterfaceC12420oX0
    /* renamed from: b */
    public final void mo511b() {
        this.f8172o.mo511b();
    }

    @Override // p000.InterfaceC12420oX0
    /* renamed from: c */
    public final Function1 mo512c() {
        return this.f8172o.mo512c();
    }

    /* renamed from: d */
    public final C9215Kk1 m4171d(int i) {
        int i2;
        int i3 = this.f8159b + this.f8160c;
        if (this.f8173p) {
            return null;
        }
        List list = this.f8158a;
        if (list.isEmpty() || this.f8166i == null || (i2 = this.f8169l - i) < 0 || i2 >= i3) {
            return null;
        }
        float f = this.f8168k - (i3 != 0 ? i / i3 : UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        if (this.f8167j == null || f >= 0.5f || f <= -0.5f) {
            return null;
        }
        C12747qX0 c12747qX0 = (C12747qX0) AbstractC8207tz.m34795Q0(list);
        C12747qX0 c12747qX02 = (C12747qX0) AbstractC8207tz.m34804Z0(list);
        int i4 = this.f8164g;
        int i5 = this.f8163f;
        if (i < 0) {
            if (Math.min((c12747qX0.f55643j + i3) - i5, (c12747qX02.f55643j + i3) - i4) <= (-i)) {
                return null;
            }
        } else if (Math.min(i5 - c12747qX0.f55643j, i4 - c12747qX02.f55643j) <= i) {
            return null;
        }
        int size = list.size();
        for (int i6 = 0; i6 < size; i6++) {
            ((C12747qX0) list.get(i6)).m33543a(i);
        }
        List list2 = this.f8174q;
        int size2 = list2.size();
        for (int i7 = 0; i7 < size2; i7++) {
            ((C12747qX0) list2.get(i7)).m33543a(i);
        }
        List list3 = this.f8175r;
        int size3 = list3.size();
        for (int i8 = 0; i8 < size3; i8++) {
            ((C12747qX0) list3.get(i8)).m33543a(i);
        }
        return new C9215Kk1(this.f8158a, this.f8159b, this.f8160c, this.f8161d, this.f8162e, this.f8163f, this.f8164g, this.f8165h, this.f8166i, this.f8167j, f, i2, this.f8170m || i > 0, this.f8171n, this.f8172o, this.f8173p, this.f8174q, this.f8175r, this.f8176s, this.f8177t, this.f8178u);
    }

    /* renamed from: e */
    public final long m4172e() {
        InterfaceC12420oX0 interfaceC12420oX0 = this.f8172o;
        return (interfaceC12420oX0.getWidth() << 32) | (interfaceC12420oX0.getHeight() & 4294967295L);
    }

    @Override // p000.InterfaceC12420oX0
    public final int getHeight() {
        return this.f8172o.getHeight();
    }

    @Override // p000.InterfaceC12420oX0
    public final int getWidth() {
        return this.f8172o.getWidth();
    }

    public C9215Kk1(List list, int i, int i2, int i3, EnumC8937Fg1 enumC8937Fg1, int i4, int i5, int i6, C12747qX0 c12747qX0, C12747qX0 c12747qX02, float f, int i7, boolean z, MW1 mw1, InterfaceC12420oX0 interfaceC12420oX0, boolean z2, List list2, List list3, InterfaceC1218SG interfaceC1218SG, InterfaceC2015cR interfaceC2015cR, long j) {
        this.f8158a = list;
        this.f8159b = i;
        this.f8160c = i2;
        this.f8161d = i3;
        this.f8162e = enumC8937Fg1;
        this.f8163f = i4;
        this.f8164g = i5;
        this.f8165h = i6;
        this.f8166i = c12747qX0;
        this.f8167j = c12747qX02;
        this.f8168k = f;
        this.f8169l = i7;
        this.f8170m = z;
        this.f8171n = mw1;
        this.f8172o = interfaceC12420oX0;
        this.f8173p = z2;
        this.f8174q = list2;
        this.f8175r = list3;
        this.f8176s = interfaceC1218SG;
        this.f8177t = interfaceC2015cR;
        this.f8178u = j;
    }
}
