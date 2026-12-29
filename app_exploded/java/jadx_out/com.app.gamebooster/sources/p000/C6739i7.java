package p000;

import android.R;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.view.WindowManager;
import java.util.Arrays;

/* renamed from: i7 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C6739i7 {

    /* renamed from: a */
    public static final C6739i7 f46920a = new C6739i7();

    private C6739i7() {
    }

    /* renamed from: a */
    public static void m30192a(Activity activity, String str, String str2, final InterfaceC6673h7 interfaceC6673h7) {
        AbstractC10379bz0.m10865q(activity, "activity");
        String string = activity.getString(2131952199);
        AbstractC10379bz0.m10864p(string, "getString(...)");
        String format = String.format(string, Arrays.copyOf(new Object[]{str}, 1));
        String string2 = activity.getString(2131952197);
        AbstractC10379bz0.m10864p(string2, "getString(...)");
        try {
            AlertDialog.Builder message = new AlertDialog.Builder(activity).setTitle(format).setMessage(String.format(string2, Arrays.copyOf(new Object[]{str2}, 1)));
            final int i = 0;
            AlertDialog.Builder positiveButton = message.setPositiveButton(2131952198, new DialogInterface.OnClickListener() { // from class: e7
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i2) {
                    int i3 = i;
                    InterfaceC6673h7 interfaceC6673h72 = interfaceC6673h7;
                    switch (i3) {
                        case 0:
                            C6739i7 c6739i7 = C6739i7.f46920a;
                            interfaceC6673h72.mo29982a();
                            break;
                        default:
                            C6739i7 c6739i72 = C6739i7.f46920a;
                            AbstractC10379bz0.m10865q(interfaceC6673h72, "$callback");
                            interfaceC6673h72.mo29983b();
                            break;
                    }
                }
            });
            final int i2 = 1;
            positiveButton.setNegativeButton(R.string.no, new DialogInterface.OnClickListener() { // from class: e7
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i22) {
                    int i3 = i2;
                    InterfaceC6673h7 interfaceC6673h72 = interfaceC6673h7;
                    switch (i3) {
                        case 0:
                            C6739i7 c6739i7 = C6739i7.f46920a;
                            interfaceC6673h72.mo29982a();
                            break;
                        default:
                            C6739i7 c6739i72 = C6739i7.f46920a;
                            AbstractC10379bz0.m10865q(interfaceC6673h72, "$callback");
                            interfaceC6673h72.mo29983b();
                            break;
                    }
                }
            }).setOnCancelListener(new DialogInterfaceOnCancelListenerC6543f7(interfaceC6673h7, 0)).setOnDismissListener(new DialogInterfaceOnDismissListenerC6607g7()).show();
        } catch (WindowManager.BadTokenException unused) {
            PS0.m5637d(EnumC10941fS0.ERROR, "Alert dialog for Android settings was skipped because the activity was unavailable to display it.");
            interfaceC6673h7.mo29983b();
        }
    }
}
