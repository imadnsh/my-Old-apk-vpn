package p000;

import androidx.activity.ComponentActivity;

/* renamed from: WA */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final /* synthetic */ class RunnableC1471WA implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f16776a;

    /* renamed from: b */
    public final /* synthetic */ ComponentActivity f16777b;

    public /* synthetic */ RunnableC1471WA(ComponentActivity componentActivity, int i) {
        this.f16776a = i;
        this.f16777b = componentActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f16776a;
        ComponentActivity componentActivity = this.f16777b;
        switch (i) {
            case 0:
                int i2 = ComponentActivity.f20382a;
                AbstractC10379bz0.m10865q(componentActivity, "this$0");
                componentActivity.invalidateMenu();
                return;
            default:
                AbstractC10379bz0.m10865q(componentActivity, "this$0");
                try {
                    super/*android.app.Activity*/.onBackPressed();
                    return;
                } catch (IllegalStateException e) {
                    if (!AbstractC10379bz0.m10859k(e.getMessage(), "Can not perform this action after onSaveInstanceState")) {
                        throw e;
                    }
                    return;
                } catch (NullPointerException e2) {
                    if (!AbstractC10379bz0.m10859k(e2.getMessage(), "Attempt to invoke virtual method 'android.os.Handler android.app.FragmentHostCallback.getHandler()' on a null object reference")) {
                        throw e2;
                    }
                    return;
                }
        }
    }
}
