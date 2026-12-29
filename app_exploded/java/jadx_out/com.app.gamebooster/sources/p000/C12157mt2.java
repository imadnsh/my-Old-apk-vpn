package p000;

import android.graphics.Insets;
import android.view.WindowInsetsAnimation;

/* renamed from: mt2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C12157mt2 {

    /* renamed from: a */
    public final C9670Sw0 f52807a;

    /* renamed from: b */
    public final C9670Sw0 f52808b;

    public C12157mt2(C9670Sw0 c9670Sw0, C9670Sw0 c9670Sw02) {
        this.f52807a = c9670Sw0;
        this.f52808b = c9670Sw02;
    }

    public final String toString() {
        return "Bounds{lower=" + this.f52807a + " upper=" + this.f52808b + "}";
    }

    public C12157mt2(WindowInsetsAnimation.Bounds bounds) {
        Insets lowerBound;
        Insets upperBound;
        lowerBound = bounds.getLowerBound();
        this.f52807a = C9670Sw0.m6814d(lowerBound);
        upperBound = bounds.getUpperBound();
        this.f52808b = C9670Sw0.m6814d(upperBound);
    }
}
