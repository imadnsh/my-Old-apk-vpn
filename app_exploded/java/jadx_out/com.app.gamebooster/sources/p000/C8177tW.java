package p000;

import com.ironsource.C5126m4;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;

@Metadata(m32049d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, m32050d2 = {"LtW;", "Ll11;", "LzW;", "foundation"}, m32051k = 1, m32052mv = {2, 0, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* renamed from: tW */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C8177tW extends AbstractC11854l11 {

    /* renamed from: h */
    public static final C0301Eb f57782h = new C0301Eb(20);

    /* renamed from: a */
    public final C10297bW1 f57783a;

    /* renamed from: b */
    public final boolean f57784b;

    /* renamed from: c */
    public final InterfaceC13004s31 f57785c;

    /* renamed from: d */
    public final boolean f57786d;

    /* renamed from: e */
    public final InterfaceC9040He0 f57787e;

    /* renamed from: f */
    public final InterfaceC9040He0 f57788f;

    /* renamed from: g */
    public final boolean f57789g;

    public C8177tW(C10297bW1 c10297bW1, boolean z, InterfaceC13004s31 interfaceC13004s31, boolean z2, InterfaceC9040He0 interfaceC9040He0, InterfaceC9040He0 interfaceC9040He02, boolean z3) {
        EnumC8937Fg1 enumC8937Fg1 = EnumC8937Fg1.f4454a;
        this.f57783a = c10297bW1;
        this.f57784b = z;
        this.f57785c = interfaceC13004s31;
        this.f57786d = z2;
        this.f57787e = interfaceC9040He0;
        this.f57788f = interfaceC9040He02;
        this.f57789g = z3;
    }

    @Override // p000.AbstractC11854l11
    public final AbstractC11039g11 create() {
        EnumC8937Fg1 enumC8937Fg1 = EnumC8937Fg1.f4455b;
        C8575zW c8575zW = new C8575zW(f57782h, this.f57784b, this.f57785c, enumC8937Fg1);
        c8575zW.f61854u = this.f57783a;
        c8575zW.f61855v = enumC8937Fg1;
        c8575zW.f61856w = this.f57786d;
        c8575zW.f61857x = this.f57787e;
        c8575zW.f61858y = this.f57788f;
        c8575zW.f61859z = this.f57789g;
        return c8575zW;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C8177tW.class != obj.getClass()) {
            return false;
        }
        C8177tW c8177tW = (C8177tW) obj;
        if (!this.f57783a.equals(c8177tW.f57783a)) {
            return false;
        }
        EnumC8937Fg1 enumC8937Fg1 = EnumC8937Fg1.f4454a;
        return this.f57784b == c8177tW.f57784b && AbstractC10379bz0.m10859k(this.f57785c, c8177tW.f57785c) && this.f57786d == c8177tW.f57786d && AbstractC10379bz0.m10859k(this.f57787e, c8177tW.f57787e) && AbstractC10379bz0.m10859k(this.f57788f, c8177tW.f57788f) && this.f57789g == c8177tW.f57789g;
    }

    public final int hashCode() {
        int m34587e = AbstractC13186t92.m34587e((EnumC8937Fg1.f4455b.hashCode() + (this.f57783a.hashCode() * 31)) * 31, 31, this.f57784b);
        InterfaceC13004s31 interfaceC13004s31 = this.f57785c;
        return Boolean.hashCode(this.f57789g) + ((this.f57788f.hashCode() + ((this.f57787e.hashCode() + AbstractC13186t92.m34587e((m34587e + (interfaceC13004s31 != null ? interfaceC13004s31.hashCode() : 0)) * 31, 31, this.f57786d)) * 31)) * 31);
    }

    @Override // p000.AbstractC11854l11
    public final void inspectableProperties(C10537cx0 c10537cx0) {
        c10537cx0.f42949a = "draggable";
        C7826oi c7826oi = c10537cx0.f42951c;
        c7826oi.m33063c(EnumC8937Fg1.f4455b, C5126m4.i.f35979n);
        c7826oi.m33063c(Boolean.valueOf(this.f57784b), "enabled");
        c7826oi.m33063c(Boolean.valueOf(this.f57789g), "reverseDirection");
        c7826oi.m33063c(this.f57785c, "interactionSource");
        c7826oi.m33063c(Boolean.valueOf(this.f57786d), "startDragImmediately");
        c7826oi.m33063c(this.f57787e, "onDragStarted");
        c7826oi.m33063c(this.f57788f, "onDragStopped");
        c7826oi.m33063c(this.f57783a, "state");
    }

    @Override // p000.AbstractC11854l11
    public final void update(AbstractC11039g11 abstractC11039g11) {
        boolean z;
        boolean z2;
        C8575zW c8575zW = (C8575zW) abstractC11039g11;
        EnumC8937Fg1 enumC8937Fg1 = EnumC8937Fg1.f4455b;
        C10297bW1 c10297bW1 = c8575zW.f61854u;
        C10297bW1 c10297bW12 = this.f57783a;
        if (AbstractC10379bz0.m10859k(c10297bW1, c10297bW12)) {
            z = false;
        } else {
            c8575zW.f61854u = c10297bW12;
            z = true;
        }
        if (c8575zW.f61855v != enumC8937Fg1) {
            c8575zW.f61855v = enumC8937Fg1;
            z = true;
        }
        boolean z3 = c8575zW.f61859z;
        boolean z4 = this.f57789g;
        if (z3 != z4) {
            c8575zW.f61859z = z4;
            z2 = true;
        } else {
            z2 = z;
        }
        c8575zW.f61857x = this.f57787e;
        c8575zW.f61858y = this.f57788f;
        c8575zW.f61856w = this.f57786d;
        c8575zW.m32737L0(f57782h, this.f57784b, this.f57785c, enumC8937Fg1, z2);
    }
}
