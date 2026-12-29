package p000;

import java.util.List;

/* renamed from: sK0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C13047sK0 extends AbstractC0000A {

    /* renamed from: c */
    public final C12558pK0 f56904c;

    /* renamed from: d */
    public final HL0 f56905d;

    /* renamed from: e */
    public final int f56906e;

    /* renamed from: f */
    public final /* synthetic */ HL0 f56907f;

    /* renamed from: g */
    public final /* synthetic */ HK0 f56908g;

    /* renamed from: h */
    public final /* synthetic */ int f56909h;

    /* renamed from: i */
    public final /* synthetic */ int f56910i;

    /* renamed from: j */
    public final /* synthetic */ long f56911j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C13047sK0(C12558pK0 c12558pK0, HL0 hl0, int i, HK0 hk0, int i2, int i3, long j) {
        super(7);
        this.f56907f = hl0;
        this.f56908g = hk0;
        this.f56909h = i2;
        this.f56910i = i3;
        this.f56911j = j;
        this.f56904c = c12558pK0;
        this.f56905d = hl0;
        this.f56906e = i;
    }

    /* renamed from: F0 */
    public final C13862xK0 m34218F0(int i, int i2, int i3, long j, int i4) {
        int m33514i;
        C12558pK0 c12558pK0 = this.f56904c;
        Object mo1856e = c12558pK0.mo1856e(i);
        Object m2189e0 = c12558pK0.f54727b.m2189e0(i);
        List m5C0 = m5C0(this.f56905d, i, j);
        if (C7945qE.m33511f(j)) {
            m33514i = C7945qE.m33515j(j);
        } else {
            if (!C7945qE.m33510e(j)) {
                AbstractC13634vw0.m35244a("does not have fixed height");
            }
            m33514i = C7945qE.m33514i(j);
        }
        int i5 = m33514i;
        EnumC10270bJ0 layoutDirection = this.f56907f.f5665b.getLayoutDirection();
        BL0 bl0 = this.f56908g.f5643m;
        return new C13862xK0(i, mo1856e, i5, i4, layoutDirection, this.f56909h, this.f56910i, m5C0, this.f56911j, m2189e0, bl0, j, i2, i3);
    }
}
