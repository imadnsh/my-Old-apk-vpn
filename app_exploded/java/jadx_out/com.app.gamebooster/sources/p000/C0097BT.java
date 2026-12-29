package p000;

import androidx.fragment.app.AbstractC1831x;
import com.facebook.react.modules.dialog.DialogModule;

/* renamed from: BT */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0097BT {

    /* renamed from: a */
    public final AbstractC1831x f1070a;

    /* renamed from: b */
    public DialogInterfaceOnClickListenerC7450j7 f1071b;

    /* renamed from: c */
    public final /* synthetic */ DialogModule f1072c;

    public C0097BT(DialogModule dialogModule, AbstractC1831x abstractC1831x) {
        this.f1072c = dialogModule;
        this.f1070a = abstractC1831x;
    }

    /* renamed from: a */
    public final void m634a() {
        DialogInterfaceOnClickListenerC7450j7 dialogInterfaceOnClickListenerC7450j7;
        if (this.f1072c.isInForeground && (dialogInterfaceOnClickListenerC7450j7 = (DialogInterfaceOnClickListenerC7450j7) this.f1070a.m9848E(DialogModule.FRAGMENT_TAG)) != null && dialogInterfaceOnClickListenerC7450j7.isResumed()) {
            dialogInterfaceOnClickListenerC7450j7.dismiss();
        }
    }
}
