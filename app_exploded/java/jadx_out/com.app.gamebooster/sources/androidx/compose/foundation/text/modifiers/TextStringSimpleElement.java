package androidx.compose.foundation.text.modifiers;

import com.ironsource.C5126m4;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.AbstractC11039g11;
import p000.AbstractC11854l11;
import p000.AbstractC13186t92;
import p000.AbstractC9327Mm1;
import p000.C10537cx0;
import p000.D92;
import p000.F92;
import p000.GD0;
import p000.InterfaceC0528Hz;
import p000.InterfaceC9033Hb0;

@Metadata(m32049d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m32050d2 = {"Landroidx/compose/foundation/text/modifiers/TextStringSimpleElement;", "Ll11;", "LD92;", "LHz;", C5126m4.i.f35949V, "LHz;", "foundation"}, m32051k = 1, m32052mv = {2, 0, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class TextStringSimpleElement extends AbstractC11854l11 {

    /* renamed from: a */
    public final String f20593a;

    /* renamed from: b */
    public final F92 f20594b;

    /* renamed from: c */
    public final InterfaceC9033Hb0 f20595c;
    private final InterfaceC0528Hz color;

    /* renamed from: d */
    public final int f20596d;

    /* renamed from: e */
    public final boolean f20597e;

    /* renamed from: f */
    public final int f20598f;

    /* renamed from: g */
    public final int f20599g;

    public TextStringSimpleElement(String str, F92 f92, InterfaceC9033Hb0 interfaceC9033Hb0, int i, boolean z, int i2, int i3, InterfaceC0528Hz interfaceC0528Hz) {
        this.f20593a = str;
        this.f20594b = f92;
        this.f20595c = interfaceC9033Hb0;
        this.f20596d = i;
        this.f20597e = z;
        this.f20598f = i2;
        this.f20599g = i3;
        this.color = interfaceC0528Hz;
    }

    @Override // p000.AbstractC11854l11
    public final AbstractC11039g11 create() {
        InterfaceC0528Hz interfaceC0528Hz = this.color;
        D92 d92 = new D92();
        d92.f2478a = this.f20593a;
        d92.f2479b = this.f20594b;
        d92.f2480c = this.f20595c;
        d92.f2481d = this.f20596d;
        d92.f2482e = this.f20597e;
        d92.f2483f = this.f20598f;
        d92.f2484g = this.f20599g;
        d92.f2485h = interfaceC0528Hz;
        return d92;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TextStringSimpleElement)) {
            return false;
        }
        TextStringSimpleElement textStringSimpleElement = (TextStringSimpleElement) obj;
        return AbstractC10379bz0.m10859k(this.color, textStringSimpleElement.color) && AbstractC10379bz0.m10859k(this.f20593a, textStringSimpleElement.f20593a) && AbstractC10379bz0.m10859k(this.f20594b, textStringSimpleElement.f20594b) && AbstractC10379bz0.m10859k(this.f20595c, textStringSimpleElement.f20595c) && this.f20596d == textStringSimpleElement.f20596d && this.f20597e == textStringSimpleElement.f20597e && this.f20598f == textStringSimpleElement.f20598f && this.f20599g == textStringSimpleElement.f20599g;
    }

    public final int hashCode() {
        int m34587e = (((AbstractC13186t92.m34587e(GD0.m2519a(this.f20596d, (this.f20595c.hashCode() + AbstractC9327Mm1.m4800g(this.f20593a.hashCode() * 31, 31, this.f20594b)) * 31, 31), 31, this.f20597e) + this.f20598f) * 31) + this.f20599g) * 31;
        InterfaceC0528Hz interfaceC0528Hz = this.color;
        return m34587e + (interfaceC0528Hz != null ? interfaceC0528Hz.hashCode() : 0);
    }

    @Override // p000.AbstractC11854l11
    public final void inspectableProperties(C10537cx0 c10537cx0) {
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x001e, code lost:
    
        if (r3.f4060a.m5648b(r1.f4060a) != false) goto L10;
     */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:43:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0071  */
    @Override // p000.AbstractC11854l11
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void update(p000.AbstractC11039g11 r12) {
        /*
            Method dump skipped, instructions count: 205
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.modifiers.TextStringSimpleElement.update(g11):void");
    }
}
