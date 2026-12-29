package androidx.compose.p003ui.graphics.painter;

import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC0262Dz;
import p000.AbstractC10379bz0;
import p000.AbstractC11317hl1;
import p000.AbstractC9327Mm1;
import p000.C0402G9;
import p000.C14125yx0;
import p000.C9024Gx0;
import p000.H02;
import p000.InterfaceC0562IW;
import p000.InterfaceC9928Xq0;

@Metadata(m32049d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m32050d2 = {"Landroidx/compose/ui/graphics/painter/BitmapPainter;", "Lhl1;", "ui-graphics"}, m32051k = 1, m32052mv = {2, 0, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class BitmapPainter extends AbstractC11317hl1 {

    /* renamed from: e */
    public final InterfaceC9928Xq0 f20629e;

    /* renamed from: f */
    public final long f20630f;

    /* renamed from: g */
    public int f20631g = 1;

    /* renamed from: h */
    public final long f20632h;

    /* renamed from: i */
    public float f20633i;

    /* renamed from: j */
    public AbstractC0262Dz f20634j;

    public BitmapPainter(InterfaceC9928Xq0 interfaceC9928Xq0, long j) {
        int i;
        int i2;
        this.f20629e = interfaceC9928Xq0;
        this.f20630f = j;
        if (((int) 0) >= 0 && ((int) 0) >= 0 && (i = (int) (j >> 32)) >= 0 && (i2 = (int) (4294967295L & j)) >= 0) {
            C0402G9 c0402g9 = (C0402G9) interfaceC9928Xq0;
            if (i <= c0402g9.f4794a.getWidth() && i2 <= c0402g9.f4794a.getHeight()) {
                this.f20632h = j;
                this.f20633i = 1.0f;
                return;
            }
        }
        throw new IllegalArgumentException("Failed requirement.");
    }

    @Override // p000.AbstractC11317hl1
    /* renamed from: a */
    public final void mo9452a(float f) {
        this.f20633i = f;
    }

    @Override // p000.AbstractC11317hl1
    /* renamed from: b */
    public final void mo9453b(AbstractC0262Dz abstractC0262Dz) {
        this.f20634j = abstractC0262Dz;
    }

    @Override // p000.AbstractC11317hl1
    /* renamed from: d */
    public final long mo9454d() {
        return H02.m2931c0(this.f20632h);
    }

    @Override // p000.AbstractC11317hl1
    /* renamed from: e */
    public final void mo9455e(InterfaceC0562IW interfaceC0562IW) {
        int round = Math.round(Float.intBitsToFloat((int) (interfaceC0562IW.mo3592b() >> 32)));
        int round2 = Math.round(Float.intBitsToFloat((int) (interfaceC0562IW.mo3592b() & 4294967295L)));
        InterfaceC0562IW.m3583d(interfaceC0562IW, this.f20629e, this.f20630f, (round << 32) | (round2 & 4294967295L), this.f20633i, this.f20634j, this.f20631g, Sdk.SDKError.Reason.EMBEDDED_BROWSER_NAVIGATION_FAILED_VALUE);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BitmapPainter)) {
            return false;
        }
        BitmapPainter bitmapPainter = (BitmapPainter) obj;
        return AbstractC10379bz0.m10859k(this.f20629e, bitmapPainter.f20629e) && C14125yx0.m36232a(0L, 0L) && C9024Gx0.m2832a(this.f20630f, bitmapPainter.f20630f) && this.f20631g == bitmapPainter.f20631g;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f20631g) + AbstractC9327Mm1.m4799f(AbstractC9327Mm1.m4799f(this.f20629e.hashCode() * 31, 31, 0L), 31, this.f20630f);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BitmapPainter(image=");
        sb.append(this.f20629e);
        sb.append(", srcOffset=");
        sb.append((Object) C14125yx0.m36235d(0L));
        sb.append(", srcSize=");
        sb.append((Object) C9024Gx0.m2833b(this.f20630f));
        sb.append(", filterQuality=");
        int i = this.f20631g;
        sb.append((Object) (i == 0 ? "None" : i == 1 ? "Low" : i == 2 ? "Medium" : i == 3 ? "High" : "Unknown"));
        sb.append(')');
        return sb.toString();
    }
}
