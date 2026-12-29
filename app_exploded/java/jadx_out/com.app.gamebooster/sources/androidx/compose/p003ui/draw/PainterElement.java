package androidx.compose.p003ui.draw;

import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC0262Dz;
import p000.AbstractC10216az0;
import p000.AbstractC10379bz0;
import p000.AbstractC11039g11;
import p000.AbstractC11317hl1;
import p000.AbstractC11854l11;
import p000.AbstractC13186t92;
import p000.AbstractC8432xM;
import p000.C10537cx0;
import p000.C12417oV1;
import p000.C7826oi;
import p000.IK1;
import p000.InterfaceC2003cF;
import p000.InterfaceC7869p7;

@Metadata(m32049d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0082\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m32050d2 = {"Landroidx/compose/ui/draw/PainterElement;", "Ll11;", "Landroidx/compose/ui/draw/PainterNode;", "Lhl1;", "painter", "Lhl1;", "getPainter", "()Lhl1;", "ui"}, m32051k = 1, m32052mv = {2, 0, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
final /* data */ class PainterElement extends AbstractC11854l11 {

    /* renamed from: a */
    public final InterfaceC7869p7 f20621a;

    /* renamed from: b */
    public final InterfaceC2003cF f20622b;

    /* renamed from: c */
    public final float f20623c;

    /* renamed from: d */
    public final AbstractC0262Dz f20624d;
    private final AbstractC11317hl1 painter;

    public PainterElement(AbstractC11317hl1 abstractC11317hl1, InterfaceC7869p7 interfaceC7869p7, InterfaceC2003cF interfaceC2003cF, float f, AbstractC0262Dz abstractC0262Dz) {
        this.painter = abstractC11317hl1;
        this.f20621a = interfaceC7869p7;
        this.f20622b = interfaceC2003cF;
        this.f20623c = f;
        this.f20624d = abstractC0262Dz;
    }

    @Override // p000.AbstractC11854l11
    public final AbstractC11039g11 create() {
        return new PainterNode(this.painter, this.f20621a, this.f20622b, this.f20623c, this.f20624d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PainterElement)) {
            return false;
        }
        PainterElement painterElement = (PainterElement) obj;
        return AbstractC10379bz0.m10859k(this.painter, painterElement.painter) && AbstractC10379bz0.m10859k(this.f20621a, painterElement.f20621a) && AbstractC10379bz0.m10859k(this.f20622b, painterElement.f20622b) && Float.compare(this.f20623c, painterElement.f20623c) == 0 && AbstractC10379bz0.m10859k(this.f20624d, painterElement.f20624d);
    }

    public final int hashCode() {
        int m35716b = AbstractC8432xM.m35716b(this.f20623c, (this.f20622b.hashCode() + ((this.f20621a.hashCode() + AbstractC13186t92.m34587e(this.painter.hashCode() * 31, 31, true)) * 31)) * 31, 31);
        AbstractC0262Dz abstractC0262Dz = this.f20624d;
        return m35716b + (abstractC0262Dz == null ? 0 : abstractC0262Dz.hashCode());
    }

    @Override // p000.AbstractC11854l11
    public final void inspectableProperties(C10537cx0 c10537cx0) {
        c10537cx0.f42949a = "paint";
        C7826oi c7826oi = c10537cx0.f42951c;
        c7826oi.m33063c(this.painter, "painter");
        c7826oi.m33063c(Boolean.TRUE, "sizeToIntrinsics");
        c7826oi.m33063c(this.f20621a, "alignment");
        c7826oi.m33063c(this.f20622b, "contentScale");
        c7826oi.m33063c(Float.valueOf(this.f20623c), "alpha");
        c7826oi.m33063c(this.f20624d, "colorFilter");
    }

    public final String toString() {
        return "PainterElement(painter=" + this.painter + ", sizeToIntrinsics=true, alignment=" + this.f20621a + ", contentScale=" + this.f20622b + ", alpha=" + this.f20623c + ", colorFilter=" + this.f20624d + ')';
    }

    @Override // p000.AbstractC11854l11
    public final void update(AbstractC11039g11 abstractC11039g11) {
        PainterNode painterNode = (PainterNode) abstractC11039g11;
        painterNode.getClass();
        boolean m33002a = C12417oV1.m33002a(painterNode.getPainter().mo9454d(), this.painter.mo9454d());
        painterNode.m9450w0(this.painter);
        painterNode.f20625a = this.f20621a;
        painterNode.f20626b = this.f20622b;
        painterNode.f20627c = this.f20623c;
        painterNode.f20628d = this.f20624d;
        if (!m33002a) {
            IK1.m3494s0(painterNode).m9466G();
        }
        AbstractC10216az0.m10525u(painterNode);
    }
}
