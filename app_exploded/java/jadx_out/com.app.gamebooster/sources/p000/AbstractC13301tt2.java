package p000;

import android.view.animation.Interpolator;

/* renamed from: tt2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public abstract class AbstractC13301tt2 {

    /* renamed from: a */
    public final int f58059a;

    /* renamed from: b */
    public float f58060b;

    /* renamed from: c */
    public final Interpolator f58061c;

    /* renamed from: d */
    public final long f58062d;

    public AbstractC13301tt2(int i, Interpolator interpolator, long j) {
        this.f58059a = i;
        this.f58061c = interpolator;
        this.f58062d = j;
    }

    /* renamed from: a */
    public float mo34461a() {
        return 1.0f;
    }

    /* renamed from: b */
    public long mo34462b() {
        return this.f58062d;
    }

    /* renamed from: c */
    public float mo34463c() {
        Interpolator interpolator = this.f58061c;
        return interpolator != null ? interpolator.getInterpolation(this.f58060b) : this.f58060b;
    }

    /* renamed from: d */
    public int mo34464d() {
        return this.f58059a;
    }

    /* renamed from: e */
    public void mo34465e(float f) {
        this.f58060b = f;
    }
}
