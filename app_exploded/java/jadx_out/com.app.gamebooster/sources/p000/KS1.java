package p000;

import android.graphics.Path;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class KS1 implements InterfaceC1604YE {

    /* renamed from: a */
    public final boolean f7955a;

    /* renamed from: b */
    public final Path.FillType f7956b;

    /* renamed from: c */
    public final String f7957c;

    /* renamed from: d */
    public final C0909Nb f7958d;

    /* renamed from: e */
    public final C0909Nb f7959e;

    /* renamed from: f */
    public final boolean f7960f;

    public KS1(String str, boolean z, Path.FillType fillType, C0909Nb c0909Nb, C0909Nb c0909Nb2, boolean z2) {
        this.f7957c = str;
        this.f7955a = z;
        this.f7956b = fillType;
        this.f7958d = c0909Nb;
        this.f7959e = c0909Nb2;
        this.f7960f = z2;
    }

    @Override // p000.InterfaceC1604YE
    /* renamed from: a */
    public final InterfaceC0278EE mo4126a(IU0 iu0, C13393uU0 c13393uU0, AbstractC8526ym abstractC8526ym) {
        return new H70(iu0, abstractC8526ym, this);
    }

    public final String toString() {
        return GD0.m2532n(new StringBuilder("ShapeFill{color=, fillEnabled="), this.f7955a, '}');
    }
}
