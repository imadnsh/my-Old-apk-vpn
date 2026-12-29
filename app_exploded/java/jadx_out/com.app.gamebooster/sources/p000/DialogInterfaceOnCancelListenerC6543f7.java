package p000;

import android.content.DialogInterface;

/* renamed from: f7 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final /* synthetic */ class DialogInterfaceOnCancelListenerC6543f7 implements DialogInterface.OnCancelListener {

    /* renamed from: a */
    public final /* synthetic */ int f44654a;

    /* renamed from: b */
    public final /* synthetic */ Object f44655b;

    public /* synthetic */ DialogInterfaceOnCancelListenerC6543f7(Object obj, int i) {
        this.f44654a = i;
        this.f44655b = obj;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        int i = this.f44654a;
        Object obj = this.f44655b;
        switch (i) {
            case 0:
                InterfaceC6673h7 interfaceC6673h7 = (InterfaceC6673h7) obj;
                C6739i7 c6739i7 = C6739i7.f46920a;
                AbstractC10379bz0.m10865q(interfaceC6673h7, "$callback");
                interfaceC6673h7.mo29983b();
                break;
            default:
                ((AbstractC0622JS) obj).f7158r = null;
                break;
        }
    }
}
