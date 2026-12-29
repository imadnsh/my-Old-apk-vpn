package p000;

import android.content.ClipboardManager;
import android.content.Context;

/* renamed from: h8 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C6674h8 implements InterfaceC7504jy {

    /* renamed from: a */
    public final ClipboardManager f46121a;

    public C6674h8(Context context) {
        Object systemService = context.getSystemService("clipboard");
        AbstractC10379bz0.m10863o(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
        this.f46121a = (ClipboardManager) systemService;
    }
}
