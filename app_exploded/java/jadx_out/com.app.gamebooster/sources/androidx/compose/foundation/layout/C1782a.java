package androidx.compose.foundation.layout;

import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC11039g11;
import p000.AbstractC11854l11;
import p000.AbstractC8432xM;
import p000.C0432GV;
import p000.C10537cx0;
import p000.C14047yV1;
import p000.C7952qL;

@Metadata(m32049d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, m32050d2 = {"Landroidx/compose/foundation/layout/a;", "Ll11;", "LyV1;", "foundation-layout"}, m32051k = 1, m32052mv = {2, 0, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* renamed from: androidx.compose.foundation.layout.a */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
final class C1782a extends AbstractC11854l11 {

    /* renamed from: a */
    public final float f20559a;

    /* renamed from: b */
    public final float f20560b;

    /* renamed from: c */
    public final float f20561c;

    /* renamed from: d */
    public final float f20562d;

    /* renamed from: e */
    public final boolean f20563e;

    /* renamed from: f */
    public final C7952qL f20564f;

    public C1782a(float f, float f2, float f3, float f4, boolean z) {
        C7952qL c7952qL = C7952qL.f55450A;
        this.f20559a = f;
        this.f20560b = f2;
        this.f20561c = f3;
        this.f20562d = f4;
        this.f20563e = z;
        this.f20564f = c7952qL;
    }

    @Override // p000.AbstractC11854l11
    public final AbstractC11039g11 create() {
        C14047yV1 c14047yV1 = new C14047yV1();
        c14047yV1.f61217a = this.f20559a;
        c14047yV1.f61218b = this.f20560b;
        c14047yV1.f61219c = this.f20561c;
        c14047yV1.f61220d = this.f20562d;
        c14047yV1.f61221e = this.f20563e;
        return c14047yV1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1782a)) {
            return false;
        }
        C1782a c1782a = (C1782a) obj;
        return C0432GV.m2636b(this.f20559a, c1782a.f20559a) && C0432GV.m2636b(this.f20560b, c1782a.f20560b) && C0432GV.m2636b(this.f20561c, c1782a.f20561c) && C0432GV.m2636b(this.f20562d, c1782a.f20562d) && this.f20563e == c1782a.f20563e;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f20563e) + AbstractC8432xM.m35716b(this.f20562d, AbstractC8432xM.m35716b(this.f20561c, AbstractC8432xM.m35716b(this.f20560b, Float.hashCode(this.f20559a) * 31, 31), 31), 31);
    }

    @Override // p000.AbstractC11854l11
    public final void inspectableProperties(C10537cx0 c10537cx0) {
        this.f20564f.getClass();
    }

    @Override // p000.AbstractC11854l11
    public final void update(AbstractC11039g11 abstractC11039g11) {
        C14047yV1 c14047yV1 = (C14047yV1) abstractC11039g11;
        c14047yV1.f61217a = this.f20559a;
        c14047yV1.f61218b = this.f20560b;
        c14047yV1.f61219c = this.f20561c;
        c14047yV1.f61220d = this.f20562d;
        c14047yV1.f61221e = this.f20563e;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public /* synthetic */ C1782a(float r3, float r4, float r5, float r6, boolean r7, int r8) {
        /*
            r2 = this;
            r0 = r8 & 1
            r1 = 2143289344(0x7fc00000, float:NaN)
            if (r0 == 0) goto L7
            r3 = r1
        L7:
            r0 = r8 & 2
            if (r0 == 0) goto Lc
            r4 = r1
        Lc:
            r0 = r8 & 4
            if (r0 == 0) goto L11
            r5 = r1
        L11:
            r8 = r8 & 8
            if (r8 == 0) goto L1c
            r8 = r7
            r7 = r1
        L17:
            r6 = r5
            r5 = r4
            r4 = r3
            r3 = r2
            goto L1f
        L1c:
            r8 = r7
            r7 = r6
            goto L17
        L1f:
            r3.<init>(r4, r5, r6, r7, r8)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.layout.C1782a.<init>(float, float, float, float, boolean, int):void");
    }
}
