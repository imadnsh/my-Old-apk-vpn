package p000;

import android.view.View;
import androidx.fragment.app.FragmentActivity;
import java.util.Collections;
import java.util.Set;
import java.util.WeakHashMap;

/* renamed from: r80, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C12855r80 implements InterfaceC9740Ud0 {

    /* renamed from: a */
    public final Set f55974a = Collections.newSetFromMap(new WeakHashMap());

    /* renamed from: b */
    public volatile boolean f55975b;

    @Override // p000.InterfaceC9740Ud0
    /* renamed from: g */
    public final void mo7368g(FragmentActivity fragmentActivity) {
        if (!this.f55975b && this.f55974a.add(fragmentActivity)) {
            View decorView = fragmentActivity.getWindow().getDecorView();
            decorView.getViewTreeObserver().addOnDrawListener(new ViewTreeObserverOnDrawListenerC12692q80(this, decorView));
        }
    }
}
