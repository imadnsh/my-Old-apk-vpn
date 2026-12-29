package p000;

import android.content.DialogInterface;
import java.lang.ref.WeakReference;

/* renamed from: oo */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class DialogInterfaceOnClickListenerC7838oo implements DialogInterface.OnClickListener {

    /* renamed from: a */
    public final /* synthetic */ int f54277a = 1;

    /* renamed from: b */
    public final Object f54278b;

    public DialogInterfaceOnClickListenerC7838oo(C7914po c7914po) {
        this.f54278b = new WeakReference(c7914po);
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        switch (this.f54277a) {
            case 0:
                WeakReference weakReference = (WeakReference) this.f54278b;
                if (weakReference.get() != null) {
                    ((C7914po) weakReference.get()).m33432e(true);
                    break;
                }
                break;
            default:
                ((C10406c80) this.f54278b).f22278c.m33432e(true);
                break;
        }
    }

    public DialogInterfaceOnClickListenerC7838oo(C10406c80 c10406c80) {
        this.f54278b = c10406c80;
    }
}
