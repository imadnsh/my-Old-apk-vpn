package p000;

import android.view.animation.Animation;
import android.view.animation.Transformation;

/* renamed from: d42, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C10560d42 extends Animation {

    /* renamed from: a */
    public final /* synthetic */ int f43061a;

    /* renamed from: b */
    public final /* synthetic */ int f43062b;

    /* renamed from: c */
    public final /* synthetic */ AbstractC11375i42 f43063c;

    public C10560d42(AbstractC11375i42 abstractC11375i42, int i, int i2) {
        this.f43063c = abstractC11375i42;
        this.f43061a = i;
        this.f43062b = i2;
    }

    @Override // android.view.animation.Animation
    public final void applyTransformation(float f, Transformation transformation) {
        this.f43063c.f46902z.setAlpha((int) (((this.f43062b - r0) * f) + this.f43061a));
    }
}
