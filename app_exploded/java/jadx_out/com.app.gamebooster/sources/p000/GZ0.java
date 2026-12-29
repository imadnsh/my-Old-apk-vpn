package p000;

import android.content.Context;
import android.os.Build;
import android.util.Log;
import android.view.MenuItem;
import android.widget.PopupWindow;
import java.lang.reflect.Method;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class GZ0 extends C12894rP0 implements InterfaceC13403uZ0 {

    /* renamed from: D */
    public static final Method f5069D;

    /* renamed from: C */
    public C13893xZ1 f5070C;

    static {
        try {
            if (Build.VERSION.SDK_INT <= 28) {
                f5069D = PopupWindow.class.getDeclaredMethod("setTouchModal", Boolean.TYPE);
            }
        } catch (NoSuchMethodException unused) {
            Log.i("MenuPopupWindow", "Could not find method setTouchModal() on PopupWindow. Oh well.");
        }
    }

    @Override // p000.InterfaceC13403uZ0
    /* renamed from: d */
    public final void mo2664d(MenuC12588pZ0 menuC12588pZ0, MenuItem menuItem) {
        C13893xZ1 c13893xZ1 = this.f5070C;
        if (c13893xZ1 != null) {
            c13893xZ1.mo2664d(menuC12588pZ0, menuItem);
        }
    }

    @Override // p000.C12894rP0
    /* renamed from: o */
    public final C0297EX mo2665o(Context context, boolean z) {
        FZ0 fz0 = new FZ0(context, z);
        fz0.setHoverListener(this);
        return fz0;
    }

    @Override // p000.InterfaceC13403uZ0
    /* renamed from: p */
    public final void mo2666p(MenuC12588pZ0 menuC12588pZ0, C13566vZ0 c13566vZ0) {
        C13893xZ1 c13893xZ1 = this.f5070C;
        if (c13893xZ1 != null) {
            c13893xZ1.mo2666p(menuC12588pZ0, c13566vZ0);
        }
    }
}
