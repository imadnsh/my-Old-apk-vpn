package p000;

import android.os.Build;
import androidx.core.widget.NestedScrollView;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class BN1 {

    /* renamed from: a */
    public final AN1 f1016a;

    public BN1(NestedScrollView nestedScrollView) {
        if (Build.VERSION.SDK_INT >= 35) {
            this.f1016a = new C14193zN1(nestedScrollView);
        } else {
            this.f1016a = new C13916xh1();
        }
    }
}
