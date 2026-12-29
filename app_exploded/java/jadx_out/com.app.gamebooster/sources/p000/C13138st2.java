package p000;

import android.view.WindowInsetsAnimation;

/* renamed from: st2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C13138st2 extends AbstractC13301tt2 {

    /* renamed from: e */
    public final WindowInsetsAnimation f57323e;

    public C13138st2(WindowInsetsAnimation windowInsetsAnimation) {
        super(0, null, 0L);
        this.f57323e = windowInsetsAnimation;
    }

    @Override // p000.AbstractC13301tt2
    /* renamed from: a */
    public final float mo34461a() {
        float alpha;
        alpha = this.f57323e.getAlpha();
        return alpha;
    }

    @Override // p000.AbstractC13301tt2
    /* renamed from: b */
    public final long mo34462b() {
        long durationMillis;
        durationMillis = this.f57323e.getDurationMillis();
        return durationMillis;
    }

    @Override // p000.AbstractC13301tt2
    /* renamed from: c */
    public final float mo34463c() {
        float interpolatedFraction;
        interpolatedFraction = this.f57323e.getInterpolatedFraction();
        return interpolatedFraction;
    }

    @Override // p000.AbstractC13301tt2
    /* renamed from: d */
    public final int mo34464d() {
        int typeMask;
        typeMask = this.f57323e.getTypeMask();
        return typeMask;
    }

    @Override // p000.AbstractC13301tt2
    /* renamed from: e */
    public final void mo34465e(float f) {
        this.f57323e.setFraction(f);
    }
}
