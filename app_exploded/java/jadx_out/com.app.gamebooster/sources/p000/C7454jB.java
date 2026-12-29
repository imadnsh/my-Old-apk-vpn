package p000;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import androidx.activity.ComponentActivity;

/* renamed from: jB */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C7454jB extends EI0 implements InterfaceC13254te0 {

    /* renamed from: i */
    public final /* synthetic */ int f49856i;

    /* renamed from: j */
    public final /* synthetic */ ComponentActivity f49857j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C7454jB(ComponentActivity componentActivity, int i) {
        super(0);
        this.f49856i = i;
        this.f49857j = componentActivity;
    }

    @Override // p000.InterfaceC13254te0
    public final Object invoke() {
        InterfaceExecutorC6547fB interfaceExecutorC6547fB;
        switch (this.f49856i) {
            case 0:
                ComponentActivity componentActivity = this.f49857j;
                return new IL1(componentActivity.getApplication(), componentActivity, componentActivity.getIntent() != null ? componentActivity.getIntent().getExtras() : null);
            case 1:
                this.f49857j.reportFullyDrawn();
                return Ti2.f14964a;
            case 2:
                ComponentActivity componentActivity2 = this.f49857j;
                interfaceExecutorC6547fB = componentActivity2.reportFullyDrawnExecutor;
                return new C13091se0(interfaceExecutorC6547fB, new C7454jB(componentActivity2, 1));
            default:
                ComponentActivity componentActivity3 = this.f49857j;
                C9741Ud1 c9741Ud1 = new C9741Ud1(new RunnableC1471WA(componentActivity3, 1));
                if (Build.VERSION.SDK_INT >= 33) {
                    if (AbstractC10379bz0.m10859k(Looper.myLooper(), Looper.getMainLooper())) {
                        componentActivity3.getLifecycle().mo3078a(new C1735aB(0, c9741Ud1, componentActivity3));
                    } else {
                        new Handler(Looper.getMainLooper()).post(new RunnableC7579l(22, componentActivity3, c9741Ud1));
                    }
                }
                return c9741Ud1;
        }
    }
}
