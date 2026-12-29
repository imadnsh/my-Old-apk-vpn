package p000;

import android.os.Build;
import android.view.animation.Interpolator;

/* renamed from: ut2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C13464ut2 {

    /* renamed from: a */
    public AbstractC13301tt2 f58704a;

    public C13464ut2(int i, Interpolator interpolator, long j) {
        if (Build.VERSION.SDK_INT >= 30) {
            this.f58704a = new C13138st2(AbstractC13726wX1.m35420i(i, interpolator, j));
        } else {
            this.f58704a = new C12812qt2(i, interpolator, j);
        }
    }
}
