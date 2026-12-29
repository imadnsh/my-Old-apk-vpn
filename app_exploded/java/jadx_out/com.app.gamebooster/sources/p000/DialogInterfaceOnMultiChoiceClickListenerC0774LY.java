package p000;

import android.content.DialogInterface;

/* renamed from: LY */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class DialogInterfaceOnMultiChoiceClickListenerC0774LY implements DialogInterface.OnMultiChoiceClickListener {

    /* renamed from: a */
    public final /* synthetic */ C6646gi f8746a;

    public DialogInterfaceOnMultiChoiceClickListenerC0774LY(C6646gi c6646gi) {
        this.f8746a = c6646gi;
    }

    @Override // android.content.DialogInterface.OnMultiChoiceClickListener
    public final void onClick(DialogInterface dialogInterface, int i, boolean z) {
        C6646gi c6646gi = this.f8746a;
        if (z) {
            c6646gi.add(Integer.valueOf(i));
        } else {
            c6646gi.remove(Integer.valueOf(i));
        }
    }
}
