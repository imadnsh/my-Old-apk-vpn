package p000;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.os.Build;

/* renamed from: g8 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C6608g8 implements InterfaceC1921ay {

    /* renamed from: a */
    public final C6674h8 f45387a;

    public C6608g8(C6674h8 c6674h8) {
        this.f45387a = c6674h8;
    }

    /* renamed from: a */
    public final void m29735a(C1653Yx c1653Yx) {
        ClipboardManager clipboardManager = this.f45387a.f46121a;
        if (c1653Yx != null) {
            clipboardManager.setPrimaryClip(c1653Yx.f18924a);
        } else if (Build.VERSION.SDK_INT >= 28) {
            clipboardManager.clearPrimaryClip();
        } else {
            clipboardManager.setPrimaryClip(ClipData.newPlainText("", ""));
        }
    }
}
