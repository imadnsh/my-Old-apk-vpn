package p000;

import android.view.animation.Animation;
import android.view.animation.Transformation;

/* renamed from: c42, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C10396c42 extends Animation {

    /* renamed from: a */
    public final /* synthetic */ int f22249a;

    /* renamed from: b */
    public final Object f22250b;

    public /* synthetic */ C10396c42(AbstractC11375i42 abstractC11375i42, int i) {
        this.f22249a = i;
        this.f22250b = abstractC11375i42;
    }

    @Override // android.view.animation.Animation
    public final void applyTransformation(float f, Transformation transformation) {
        switch (this.f22249a) {
            case 0:
                ((AbstractC11375i42) this.f22250b).setAnimationProgress(f);
                break;
            case 1:
                ((AbstractC11375i42) this.f22250b).setAnimationProgress(1.0f - f);
                break;
            default:
                AbstractC10379bz0.m10865q(transformation, "t");
                super.applyTransformation(f, transformation);
                ((RM1) this.f22250b).m6350j(f, !r3.isResumed());
                break;
        }
    }

    public C10396c42(RM1 rm1) {
        this.f22249a = 2;
        AbstractC10379bz0.m10865q(rm1, "mFragment");
        this.f22250b = rm1;
    }
}
