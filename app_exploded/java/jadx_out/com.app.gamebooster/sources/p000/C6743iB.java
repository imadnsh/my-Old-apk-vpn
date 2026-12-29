package p000;

import android.content.Intent;
import android.content.IntentSender;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import androidx.activity.ComponentActivity;
import com.safedk.android.utils.Logger;

/* renamed from: iB */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C6743iB extends AbstractC1206S4 {

    /* renamed from: h */
    public final /* synthetic */ ComponentActivity f46971h;

    public C6743iB(ComponentActivity componentActivity) {
        this.f46971h = componentActivity;
    }

    /* renamed from: safedk_ComponentActivity_startActivityForResult_e42adb0e2f1f6ab5a31f68e8cb5ca256 */
    public static void m30252x8af6037f(ComponentActivity p0, Intent p1, int p2, Bundle p3) {
        Logger.m26786d("SafeDK-Special|SafeDK: Call> Landroidx/activity/ComponentActivity;->startActivityForResult(Landroid/content/Intent;ILandroid/os/Bundle;)V");
        if (p1 == null) {
            return;
        }
        p0.startActivityForResult(p1, p2, p3);
    }

    @Override // p000.AbstractC1206S4
    /* renamed from: b */
    public final void mo6634b(int i, AbstractC0397G4 abstractC0397G4, Object obj) {
        Bundle bundle;
        int i2;
        AbstractC10379bz0.m10865q(abstractC0397G4, "contract");
        ComponentActivity componentActivity = this.f46971h;
        C0332F4 mo2482b = abstractC0397G4.mo2482b(componentActivity, obj);
        if (mo2482b != null) {
            new Handler(Looper.getMainLooper()).post(new RunnableC6677hB(this, i, mo2482b, 0));
            return;
        }
        Intent mo2481a = abstractC0397G4.mo2481a(componentActivity, obj);
        if (mo2481a.getExtras() != null) {
            Bundle extras = mo2481a.getExtras();
            AbstractC10379bz0.m10862n(extras);
            if (extras.getClassLoader() == null) {
                mo2481a.setExtrasClassLoader(componentActivity.getClassLoader());
            }
        }
        if (mo2481a.hasExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE")) {
            bundle = mo2481a.getBundleExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
            mo2481a.removeExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
        } else {
            bundle = null;
        }
        Bundle bundle2 = bundle;
        if ("androidx.activity.result.contract.action.REQUEST_PERMISSIONS".equals(mo2481a.getAction())) {
            String[] stringArrayExtra = mo2481a.getStringArrayExtra("androidx.activity.result.contract.extra.PERMISSIONS");
            if (stringArrayExtra == null) {
                stringArrayExtra = new String[0];
            }
            AbstractC6490eM.m29073l0(componentActivity, stringArrayExtra, i);
            return;
        }
        if (!"androidx.activity.result.contract.action.INTENT_SENDER_REQUEST".equals(mo2481a.getAction())) {
            m30252x8af6037f(componentActivity, mo2481a, i, bundle2);
            return;
        }
        C9564Qx0 c9564Qx0 = (C9564Qx0) mo2481a.getParcelableExtra("androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST");
        try {
            AbstractC10379bz0.m10862n(c9564Qx0);
            i2 = i;
        } catch (IntentSender.SendIntentException e) {
            e = e;
            i2 = i;
        }
        try {
            componentActivity.startIntentSenderForResult(c9564Qx0.f12804a, i2, c9564Qx0.f12805b, c9564Qx0.f12806c, c9564Qx0.f12807d, 0, bundle2);
        } catch (IntentSender.SendIntentException e2) {
            e = e2;
            new Handler(Looper.getMainLooper()).post(new RunnableC6677hB(this, i2, e, 1));
        }
    }
}
