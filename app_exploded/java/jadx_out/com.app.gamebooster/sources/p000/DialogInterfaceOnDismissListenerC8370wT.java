package p000;

import android.app.Dialog;
import android.content.DialogInterface;
import androidx.fragment.app.DialogInterfaceOnCancelListenerC1816i;

/* renamed from: wT */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class DialogInterfaceOnDismissListenerC8370wT implements DialogInterface.OnDismissListener {

    /* renamed from: a */
    public final /* synthetic */ DialogInterfaceOnCancelListenerC1816i f59742a;

    public DialogInterfaceOnDismissListenerC8370wT(DialogInterfaceOnCancelListenerC1816i dialogInterfaceOnCancelListenerC1816i) {
        this.f59742a = dialogInterfaceOnCancelListenerC1816i;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        Dialog dialog;
        Dialog dialog2;
        DialogInterfaceOnCancelListenerC1816i dialogInterfaceOnCancelListenerC1816i = this.f59742a;
        dialog = dialogInterfaceOnCancelListenerC1816i.mDialog;
        if (dialog != null) {
            dialog2 = dialogInterfaceOnCancelListenerC1816i.mDialog;
            dialogInterfaceOnCancelListenerC1816i.onDismiss(dialog2);
        }
    }
}
