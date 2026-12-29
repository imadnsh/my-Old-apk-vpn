package p000;

import android.view.animation.Animation;
import android.view.animation.Transformation;

/* renamed from: e42, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C10723e42 extends Animation {

    /* renamed from: a */
    public final /* synthetic */ int f43807a;

    /* renamed from: b */
    public final /* synthetic */ C12213nC1 f43808b;

    public /* synthetic */ C10723e42(C12213nC1 c12213nC1, int i) {
        this.f43807a = i;
        this.f43808b = c12213nC1;
    }

    @Override // android.view.animation.Animation
    public final void applyTransformation(float f, Transformation transformation) {
        switch (this.f43807a) {
            case 0:
                C12213nC1 c12213nC1 = this.f43808b;
                int abs = !c12213nC1.f46873G ? c12213nC1.f46900x - Math.abs(c12213nC1.f46899w) : c12213nC1.f46900x;
                c12213nC1.setTargetOffsetTopAndBottom((c12213nC1.f46898v + ((int) ((abs - r1) * f))) - c12213nC1.f46896t.getTop());
                C1260Sw c1260Sw = c12213nC1.f46902z;
                float f2 = 1.0f - f;
                C1197Rw c1197Rw = c1260Sw.f14245a;
                if (f2 != c1197Rw.f13525p) {
                    c1197Rw.f13525p = f2;
                }
                c1260Sw.invalidateSelf();
                break;
            default:
                this.f43808b.m30176k(f);
                break;
        }
    }
}
