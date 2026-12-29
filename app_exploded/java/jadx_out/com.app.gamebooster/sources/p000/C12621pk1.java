package p000;

import com.unity3d.services.UnityAdsConstants;

/* renamed from: pk1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C12621pk1 implements InterfaceC10815eh0 {

    /* renamed from: a */
    public final C11966lk1 f55035a;

    /* renamed from: b */
    public final C11966lk1 f55036b;

    /* renamed from: c */
    public final C11966lk1 f55037c;

    /* renamed from: d */
    public final C11966lk1 f55038d;

    /* renamed from: e */
    public final C11966lk1 f55039e;

    /* renamed from: f */
    public final C11966lk1 f55040f;

    public C12621pk1(C11966lk1 c11966lk1, C11966lk1 c11966lk12, C11966lk1 c11966lk13, C11966lk1 c11966lk14, C11966lk1 c11966lk15, C11966lk1 c11966lk16) {
        this.f55035a = c11966lk1;
        this.f55036b = c11966lk12;
        this.f55037c = c11966lk13;
        this.f55038d = c11966lk14;
        this.f55039e = c11966lk15;
        this.f55040f = c11966lk16;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C12621pk1)) {
            return false;
        }
        C12621pk1 c12621pk1 = (C12621pk1) obj;
        return AbstractC10379bz0.m10859k(this.f55035a, c12621pk1.f55035a) && AbstractC10379bz0.m10859k(this.f55036b, c12621pk1.f55036b) && AbstractC10379bz0.m10859k(this.f55037c, c12621pk1.f55037c) && AbstractC10379bz0.m10859k(this.f55038d, c12621pk1.f55038d) && AbstractC10379bz0.m10859k(this.f55039e, c12621pk1.f55039e) && AbstractC10379bz0.m10859k(this.f55040f, c12621pk1.f55040f);
    }

    public final int hashCode() {
        return this.f55040f.hashCode() + ((this.f55039e.hashCode() + ((this.f55038d.hashCode() + ((this.f55037c.hashCode() + ((this.f55036b.hashCode() + (this.f55035a.hashCode() * 31)) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "PaddingModifier(left=" + this.f55035a + ", start=" + this.f55036b + ", top=" + this.f55037c + ", right=" + this.f55038d + ", end=" + this.f55039e + ", bottom=" + this.f55040f + ')';
    }

    public /* synthetic */ C12621pk1(C11966lk1 c11966lk1, C11966lk1 c11966lk12, C11966lk1 c11966lk13, C11966lk1 c11966lk14) {
        this(new C11966lk1(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 3), c11966lk1, c11966lk12, new C11966lk1(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 3), c11966lk13, c11966lk14);
    }
}
