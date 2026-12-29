package p000;

import android.content.Context;
import android.view.PointerIcon;
import android.view.View;

/* renamed from: I8 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0538I8 {

    /* renamed from: a */
    public static final C0538I8 f6202a = new C0538I8();

    /* renamed from: a */
    public final void m3433a(View view, InterfaceC9657Sp1 interfaceC9657Sp1) {
        Context context = view.getContext();
        PointerIcon systemIcon = interfaceC9657Sp1 instanceof C7899pa ? PointerIcon.getSystemIcon(context, ((C7899pa) interfaceC9657Sp1).f54911b) : PointerIcon.getSystemIcon(context, 1000);
        if (AbstractC10379bz0.m10859k(view.getPointerIcon(), systemIcon)) {
            return;
        }
        view.setPointerIcon(systemIcon);
    }
}
