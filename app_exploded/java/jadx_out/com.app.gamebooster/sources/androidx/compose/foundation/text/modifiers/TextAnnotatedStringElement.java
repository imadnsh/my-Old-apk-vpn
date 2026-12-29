package androidx.compose.foundation.text.modifiers;

import com.ironsource.C5126m4;
import com.vungle.ads.internal.protos.Sdk;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import p000.AbstractC10379bz0;
import p000.AbstractC11039g11;
import p000.AbstractC11854l11;
import p000.AbstractC13186t92;
import p000.AbstractC9327Mm1;
import p000.C10537cx0;
import p000.C8380wd;
import p000.F92;
import p000.GD0;
import p000.InterfaceC0528Hz;
import p000.InterfaceC9033Hb0;
import p000.O62;
import p000.W62;

@Metadata(m32049d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m32050d2 = {"Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;", "Ll11;", "LO62;", "LHz;", C5126m4.i.f35949V, "LHz;", "foundation"}, m32051k = 1, m32052mv = {2, 0, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class TextAnnotatedStringElement extends AbstractC11854l11 {

    /* renamed from: a */
    public final C8380wd f20581a;

    /* renamed from: b */
    public final F92 f20582b;

    /* renamed from: c */
    public final InterfaceC9033Hb0 f20583c;
    private final InterfaceC0528Hz color;

    /* renamed from: d */
    public final Function1 f20584d;

    /* renamed from: e */
    public final int f20585e;

    /* renamed from: f */
    public final boolean f20586f;

    /* renamed from: g */
    public final int f20587g;

    /* renamed from: h */
    public final int f20588h;

    /* renamed from: i */
    public final List f20589i;

    /* renamed from: j */
    public final Function1 f20590j;

    /* renamed from: k */
    public final W62 f20591k;

    /* renamed from: l */
    public final Function1 f20592l;

    public TextAnnotatedStringElement(C8380wd c8380wd, F92 f92, InterfaceC9033Hb0 interfaceC9033Hb0, Function1 function1, int i, boolean z, int i2, int i3, List list, Function1 function12, InterfaceC0528Hz interfaceC0528Hz, W62 w62, Function1 function13) {
        this.f20581a = c8380wd;
        this.f20582b = f92;
        this.f20583c = interfaceC9033Hb0;
        this.f20584d = function1;
        this.f20585e = i;
        this.f20586f = z;
        this.f20587g = i2;
        this.f20588h = i3;
        this.f20589i = list;
        this.f20590j = function12;
        this.color = interfaceC0528Hz;
        this.f20591k = w62;
        this.f20592l = function13;
    }

    @Override // p000.AbstractC11854l11
    public final AbstractC11039g11 create() {
        InterfaceC0528Hz interfaceC0528Hz = this.color;
        O62 o62 = new O62();
        o62.f10656a = this.f20581a;
        o62.f10657b = this.f20582b;
        o62.f10658c = this.f20583c;
        o62.f10659d = this.f20584d;
        o62.f10660e = this.f20585e;
        o62.f10661f = this.f20586f;
        o62.f10662g = this.f20587g;
        o62.f10663h = this.f20588h;
        o62.f10664i = this.f20589i;
        o62.f10665j = this.f20590j;
        o62.f10666k = interfaceC0528Hz;
        o62.f10667l = this.f20591k;
        o62.f10668m = this.f20592l;
        return o62;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TextAnnotatedStringElement)) {
            return false;
        }
        TextAnnotatedStringElement textAnnotatedStringElement = (TextAnnotatedStringElement) obj;
        return AbstractC10379bz0.m10859k(this.color, textAnnotatedStringElement.color) && AbstractC10379bz0.m10859k(this.f20581a, textAnnotatedStringElement.f20581a) && AbstractC10379bz0.m10859k(this.f20582b, textAnnotatedStringElement.f20582b) && AbstractC10379bz0.m10859k(this.f20589i, textAnnotatedStringElement.f20589i) && AbstractC10379bz0.m10859k(this.f20583c, textAnnotatedStringElement.f20583c) && this.f20584d == textAnnotatedStringElement.f20584d && this.f20592l == textAnnotatedStringElement.f20592l && this.f20585e == textAnnotatedStringElement.f20585e && this.f20586f == textAnnotatedStringElement.f20586f && this.f20587g == textAnnotatedStringElement.f20587g && this.f20588h == textAnnotatedStringElement.f20588h && this.f20590j == textAnnotatedStringElement.f20590j;
    }

    public final int hashCode() {
        int hashCode = (this.f20583c.hashCode() + AbstractC9327Mm1.m4800g(this.f20581a.hashCode() * 31, 31, this.f20582b)) * 31;
        Function1 function1 = this.f20584d;
        int m34587e = (((AbstractC13186t92.m34587e(GD0.m2519a(this.f20585e, (hashCode + (function1 != null ? function1.hashCode() : 0)) * 31, 31), 31, this.f20586f) + this.f20587g) * 31) + this.f20588h) * 31;
        List list = this.f20589i;
        int hashCode2 = (m34587e + (list != null ? list.hashCode() : 0)) * 31;
        Function1 function12 = this.f20590j;
        int hashCode3 = (hashCode2 + (function12 != null ? function12.hashCode() : 0)) * 961;
        InterfaceC0528Hz interfaceC0528Hz = this.color;
        int hashCode4 = (hashCode3 + (interfaceC0528Hz != null ? interfaceC0528Hz.hashCode() : 0)) * 31;
        Function1 function13 = this.f20592l;
        return hashCode4 + (function13 != null ? function13.hashCode() : 0);
    }

    @Override // p000.AbstractC11854l11
    public final void inspectableProperties(C10537cx0 c10537cx0) {
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x001c, code lost:
    
        if (r1.f4060a.m5648b(r0.f4060a) != false) goto L10;
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:65:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00a4  */
    @Override // p000.AbstractC11854l11
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void update(p000.AbstractC11039g11 r15) {
        /*
            Method dump skipped, instructions count: 308
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.modifiers.TextAnnotatedStringElement.update(g11):void");
    }
}
