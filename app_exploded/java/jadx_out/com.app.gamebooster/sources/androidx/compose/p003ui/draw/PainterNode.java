package androidx.compose.p003ui.draw;

import com.unity3d.services.UnityAdsConstants;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC0262Dz;
import p000.AbstractC10369bv2;
import p000.AbstractC10837eo1;
import p000.AbstractC11039g11;
import p000.AbstractC11317hl1;
import p000.AbstractC8158tE;
import p000.C12417oV1;
import p000.C13157t00;
import p000.C13697wJ0;
import p000.C7515k8;
import p000.C7945qE;
import p000.C8333vu;
import p000.InterfaceC0499HW;
import p000.InterfaceC0683KE;
import p000.InterfaceC11440iX0;
import p000.InterfaceC12227nJ0;
import p000.InterfaceC12420oX0;
import p000.InterfaceC12584pX0;
import p000.InterfaceC2003cF;
import p000.InterfaceC7869p7;
import p000.InterfaceC9674Sy0;
import p000.InterfaceC9728Ty0;
import p000.Q71;

@Metadata(m32049d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\n¨\u0006\u000b"}, m32050d2 = {"Landroidx/compose/ui/draw/PainterNode;", "LnJ0;", "Lg11;", "LHW;", "Lhl1;", "painter", "Lhl1;", "r0", "()Lhl1;", "w0", "(Lhl1;)V", "ui"}, m32051k = 1, m32052mv = {2, 0, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
final class PainterNode extends AbstractC11039g11 implements InterfaceC12227nJ0, InterfaceC0499HW {

    /* renamed from: a */
    public InterfaceC7869p7 f20625a;

    /* renamed from: b */
    public InterfaceC2003cF f20626b;

    /* renamed from: c */
    public float f20627c;

    /* renamed from: d */
    public AbstractC0262Dz f20628d;
    private AbstractC11317hl1 painter;

    public PainterNode(AbstractC11317hl1 abstractC11317hl1, InterfaceC7869p7 interfaceC7869p7, InterfaceC2003cF interfaceC2003cF, float f, AbstractC0262Dz abstractC0262Dz) {
        this.painter = abstractC11317hl1;
        this.f20625a = interfaceC7869p7;
        this.f20626b = interfaceC2003cF;
        this.f20627c = f;
        this.f20628d = abstractC0262Dz;
    }

    /* renamed from: t0 */
    public static boolean m9445t0(long j) {
        return !C12417oV1.m33002a(j, 9205357640488583168L) && (Float.floatToRawIntBits(Float.intBitsToFloat((int) (j & 4294967295L))) & Integer.MAX_VALUE) < 2139095040;
    }

    /* renamed from: u0 */
    public static boolean m9446u0(long j) {
        return !C12417oV1.m33002a(j, 9205357640488583168L) && (Float.floatToRawIntBits(Float.intBitsToFloat((int) (j >> 32))) & Integer.MAX_VALUE) < 2139095040;
    }

    @Override // p000.InterfaceC0499HW
    public final void draw(InterfaceC0683KE interfaceC0683KE) {
        long mo9454d = this.painter.mo9454d();
        float intBitsToFloat = m9446u0(mo9454d) ? Float.intBitsToFloat((int) (mo9454d >> 32)) : Float.intBitsToFloat((int) (((C13697wJ0) interfaceC0683KE).f59631a.mo3592b() >> 32));
        float intBitsToFloat2 = m9445t0(mo9454d) ? Float.intBitsToFloat((int) (mo9454d & 4294967295L)) : Float.intBitsToFloat((int) (((C13697wJ0) interfaceC0683KE).f59631a.mo3592b() & 4294967295L));
        long floatToRawIntBits = (Float.floatToRawIntBits(intBitsToFloat2) & 4294967295L) | (Float.floatToRawIntBits(intBitsToFloat) << 32);
        C13697wJ0 c13697wJ0 = (C13697wJ0) interfaceC0683KE;
        C8333vu c8333vu = c13697wJ0.f59631a;
        long m10772K = (Float.intBitsToFloat((int) (c8333vu.mo3592b() >> 32)) == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT || Float.intBitsToFloat((int) (c8333vu.mo3592b() & 4294967295L)) == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) ? 0L : AbstractC10369bv2.m10772K(floatToRawIntBits, this.f20626b.mo6958c(floatToRawIntBits, c8333vu.mo3592b()));
        long mo312a = this.f20625a.mo312a((Math.round(Float.intBitsToFloat((int) (m10772K >> 32))) << 32) | (Math.round(Float.intBitsToFloat((int) (m10772K & 4294967295L))) & 4294967295L), (Math.round(Float.intBitsToFloat((int) (c8333vu.mo3592b() >> 32))) << 32) | (Math.round(Float.intBitsToFloat((int) (c8333vu.mo3592b() & 4294967295L))) & 4294967295L), c13697wJ0.getLayoutDirection());
        float f = (int) (mo312a >> 32);
        float f2 = (int) (mo312a & 4294967295L);
        ((Q71) c8333vu.f59386b.f5793a).m5887I(f, f2);
        try {
            this.painter.m30125c((C13697wJ0) interfaceC0683KE, m10772K, this.f20627c, this.f20628d);
            ((Q71) c8333vu.f59386b.f5793a).m5887I(-f, -f2);
            c13697wJ0.m35344a();
        } catch (Throwable th) {
            ((Q71) c8333vu.f59386b.f5793a).m5887I(-f, -f2);
            throw th;
        }
    }

    @Override // p000.AbstractC11039g11
    public final boolean getShouldAutoInvalidate() {
        return false;
    }

    @Override // p000.InterfaceC12227nJ0
    public final int maxIntrinsicHeight(InterfaceC9728Ty0 interfaceC9728Ty0, InterfaceC9674Sy0 interfaceC9674Sy0, int i) {
        if (!m9448s0()) {
            return interfaceC9674Sy0.mo937c(i);
        }
        long m9449v0 = m9449v0(AbstractC8158tE.m34612b(i, 0, 13));
        return Math.max(C7945qE.m33514i(m9449v0), interfaceC9674Sy0.mo937c(i));
    }

    @Override // p000.InterfaceC12227nJ0
    public final int maxIntrinsicWidth(InterfaceC9728Ty0 interfaceC9728Ty0, InterfaceC9674Sy0 interfaceC9674Sy0, int i) {
        if (!m9448s0()) {
            return interfaceC9674Sy0.mo935N(i);
        }
        long m9449v0 = m9449v0(AbstractC8158tE.m34612b(0, i, 7));
        return Math.max(C7945qE.m33515j(m9449v0), interfaceC9674Sy0.mo935N(i));
    }

    @Override // p000.InterfaceC12227nJ0
    /* renamed from: measure-3p2s80s */
    public final InterfaceC12420oX0 mo36419measure3p2s80s(InterfaceC12584pX0 interfaceC12584pX0, InterfaceC11440iX0 interfaceC11440iX0, long j) {
        AbstractC10837eo1 mo936P = interfaceC11440iX0.mo936P(m9449v0(j));
        return interfaceC12584pX0.mo3059R(mo936P.f44409a, mo936P.f44410b, C13157t00.f57499a, new C7515k8(mo936P, 5));
    }

    @Override // p000.InterfaceC12227nJ0
    public final int minIntrinsicHeight(InterfaceC9728Ty0 interfaceC9728Ty0, InterfaceC9674Sy0 interfaceC9674Sy0, int i) {
        if (!m9448s0()) {
            return interfaceC9674Sy0.mo932E(i);
        }
        long m9449v0 = m9449v0(AbstractC8158tE.m34612b(i, 0, 13));
        return Math.max(C7945qE.m33514i(m9449v0), interfaceC9674Sy0.mo932E(i));
    }

    @Override // p000.InterfaceC12227nJ0
    public final int minIntrinsicWidth(InterfaceC9728Ty0 interfaceC9728Ty0, InterfaceC9674Sy0 interfaceC9674Sy0, int i) {
        if (!m9448s0()) {
            return interfaceC9674Sy0.mo934L(i);
        }
        long m9449v0 = m9449v0(AbstractC8158tE.m34612b(0, i, 7));
        return Math.max(C7945qE.m33515j(m9449v0), interfaceC9674Sy0.mo934L(i));
    }

    /* renamed from: r0, reason: from getter */
    public final AbstractC11317hl1 getPainter() {
        return this.painter;
    }

    /* renamed from: s0 */
    public final boolean m9448s0() {
        return this.painter.mo9454d() != 9205357640488583168L;
    }

    public final String toString() {
        return "PainterModifier(painter=" + this.painter + ", sizeToIntrinsics=true, alignment=" + this.f20625a + ", alpha=" + this.f20627c + ", colorFilter=" + this.f20628d + ')';
    }

    /* renamed from: v0 */
    public final long m9449v0(long j) {
        boolean z = false;
        boolean z2 = C7945qE.m33509d(j) && C7945qE.m33508c(j);
        if (C7945qE.m33511f(j) && C7945qE.m33510e(j)) {
            z = true;
        }
        if ((!m9448s0() && z2) || z) {
            return C7945qE.m33506a(j, C7945qE.m33513h(j), 0, C7945qE.m33512g(j), 0, 10);
        }
        long mo9454d = this.painter.mo9454d();
        int round = m9446u0(mo9454d) ? Math.round(Float.intBitsToFloat((int) (mo9454d >> 32))) : C7945qE.m33515j(j);
        int round2 = m9445t0(mo9454d) ? Math.round(Float.intBitsToFloat((int) (mo9454d & 4294967295L))) : C7945qE.m33514i(j);
        int m34617g = AbstractC8158tE.m34617g(round, j);
        long floatToRawIntBits = (Float.floatToRawIntBits(AbstractC8158tE.m34616f(round2, j)) & 4294967295L) | (Float.floatToRawIntBits(m34617g) << 32);
        if (m9448s0()) {
            long floatToRawIntBits2 = (Float.floatToRawIntBits(!m9446u0(this.painter.mo9454d()) ? Float.intBitsToFloat((int) (floatToRawIntBits >> 32)) : Float.intBitsToFloat((int) (this.painter.mo9454d() >> 32))) << 32) | (Float.floatToRawIntBits(!m9445t0(this.painter.mo9454d()) ? Float.intBitsToFloat((int) (floatToRawIntBits & 4294967295L)) : Float.intBitsToFloat((int) (this.painter.mo9454d() & 4294967295L))) & 4294967295L);
            floatToRawIntBits = (Float.intBitsToFloat((int) (floatToRawIntBits >> 32)) == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT || Float.intBitsToFloat((int) (floatToRawIntBits & 4294967295L)) == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) ? 0L : AbstractC10369bv2.m10772K(floatToRawIntBits2, this.f20626b.mo6958c(floatToRawIntBits2, floatToRawIntBits));
        }
        return C7945qE.m33506a(j, AbstractC8158tE.m34617g(Math.round(Float.intBitsToFloat((int) (floatToRawIntBits >> 32))), j), 0, AbstractC8158tE.m34616f(Math.round(Float.intBitsToFloat((int) (floatToRawIntBits & 4294967295L))), j), 0, 10);
    }

    /* renamed from: w0 */
    public final void m9450w0(AbstractC11317hl1 abstractC11317hl1) {
        this.painter = abstractC11317hl1;
    }
}
