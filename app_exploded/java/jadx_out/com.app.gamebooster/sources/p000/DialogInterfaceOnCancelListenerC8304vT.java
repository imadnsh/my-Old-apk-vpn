package p000;

import android.app.Dialog;
import android.content.DialogInterface;
import androidx.fragment.app.DialogInterfaceOnCancelListenerC1816i;

/* renamed from: vT */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class DialogInterfaceOnCancelListenerC8304vT implements DialogInterface.OnCancelListener {

    /* renamed from: a */
    public final /* synthetic */ DialogInterfaceOnCancelListenerC1816i f59077a;

    public DialogInterfaceOnCancelListenerC8304vT(DialogInterfaceOnCancelListenerC1816i dialogInterfaceOnCancelListenerC1816i) {
        this.f59077a = dialogInterfaceOnCancelListenerC1816i;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        Dialog dialog;
        Dialog dialog2;
        DialogInterfaceOnCancelListenerC1816i dialogInterfaceOnCancelListenerC1816i = this.f59077a;
        dialog = dialogInterfaceOnCancelListenerC1816i.mDialog;
        if (dialog != null) {
            dialog2 = dialogInterfaceOnCancelListenerC1816i.mDialog;
            dialogInterfaceOnCancelListenerC1816i.onCancel(dialog2);
        }
    }
}
