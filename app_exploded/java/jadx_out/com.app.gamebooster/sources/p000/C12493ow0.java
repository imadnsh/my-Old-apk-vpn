package p000;

import java.util.Arrays;

/* renamed from: ow0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C12493ow0 extends C9009Gp1 {

    /* renamed from: l */
    public final boolean f54432l;

    public C12493ow0(String str, C12656pw0 c12656pw0) {
        super(str, c12656pw0, 1);
        this.f54432l = true;
    }

    /* JADX WARN: Type inference failed for: r2v3, types: [java.lang.Object, kotlin.Lazy] */
    /* JADX WARN: Type inference failed for: r6v3, types: [java.lang.Object, kotlin.Lazy] */
    @Override // p000.C9009Gp1
    public final boolean equals(Object obj) {
        int i;
        if (this == obj) {
            return true;
        }
        if (obj instanceof C12493ow0) {
            AQ1 aq1 = (AQ1) obj;
            if (this.f5284a.equals(aq1.mo113i())) {
                C12493ow0 c12493ow0 = (C12493ow0) obj;
                if (c12493ow0.f54432l && Arrays.equals((AQ1[]) this.f5293j.getValue(), (AQ1[]) c12493ow0.f5293j.getValue())) {
                    int mo109e = aq1.mo109e();
                    int i2 = this.f5286c;
                    if (i2 == mo109e) {
                        for (0; i < i2; i + 1) {
                            i = (AbstractC10379bz0.m10859k(mo112h(i).mo113i(), aq1.mo112h(i).mo113i()) && AbstractC10379bz0.m10859k(mo112h(i).mo106b(), aq1.mo112h(i).mo106b())) ? i + 1 : 0;
                        }
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override // p000.C9009Gp1
    public final int hashCode() {
        return super.hashCode() * 31;
    }

    @Override // p000.C9009Gp1, p000.AQ1
    public final boolean isInline() {
        return this.f54432l;
    }
}
