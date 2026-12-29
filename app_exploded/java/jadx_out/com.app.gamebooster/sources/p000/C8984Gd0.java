package p000;

import android.graphics.Rect;

/* renamed from: Gd0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C8984Gd0 extends AbstractC10216az0 {

    /* renamed from: k */
    public final /* synthetic */ int f5148k;

    /* renamed from: l */
    public final /* synthetic */ Rect f5149l;

    public /* synthetic */ C8984Gd0(int i, Rect rect) {
        this.f5148k = i;
        this.f5149l = rect;
    }

    @Override // p000.AbstractC10216az0
    /* renamed from: A */
    public final Rect mo2740A() {
        switch (this.f5148k) {
            case 0:
                return this.f5149l;
            default:
                Rect rect = this.f5149l;
                if (rect.isEmpty()) {
                    return null;
                }
                return rect;
        }
    }
}
