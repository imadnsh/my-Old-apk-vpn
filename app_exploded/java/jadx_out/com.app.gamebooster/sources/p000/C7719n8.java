package p000;

import android.os.Handler;
import android.os.Looper;
import androidx.compose.p003ui.platform.AndroidComposeView;
import kotlin.jvm.functions.Function1;

/* renamed from: n8 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C7719n8 extends EI0 implements Function1 {

    /* renamed from: i */
    public final /* synthetic */ int f52953i;

    /* renamed from: j */
    public final /* synthetic */ AndroidComposeView f52954j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C7719n8(AndroidComposeView androidComposeView, int i) {
        super(1);
        this.f52953i = i;
        this.f52954j = androidComposeView;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f52953i) {
            case 0:
                int i = ((C9184Jw0) obj).f7520a;
                AndroidComposeView androidComposeView = this.f52954j;
                boolean z = true;
                if (i == 1) {
                    z = androidComposeView.isInTouchMode();
                } else if (i != 2) {
                    z = false;
                } else if (androidComposeView.isInTouchMode()) {
                    z = androidComposeView.requestFocusFromTouch();
                }
                return Boolean.valueOf(z);
            case 1:
                ((C9786Va0) this.f52954j.getFocusOwner()).m7679g(((C9030Ha0) obj).f5857a, false);
                return Ti2.f14964a;
            case 2:
                InterfaceC13254te0 interfaceC13254te0 = (InterfaceC13254te0) obj;
                AndroidComposeView androidComposeView2 = this.f52954j;
                androidComposeView2.getUncaughtExceptionHandler$ui();
                Handler handler = androidComposeView2.getHandler();
                if ((handler != null ? handler.getLooper() : null) == Looper.myLooper()) {
                    interfaceC13254te0.invoke();
                } else {
                    Handler handler2 = androidComposeView2.getHandler();
                    if (handler2 != null) {
                        handler2.post(new RunnableC7441j(interfaceC13254te0, 2));
                    }
                }
                return Ti2.f14964a;
            default:
                AndroidComposeView androidComposeView3 = this.f52954j;
                return new C7818oa(androidComposeView3, androidComposeView3.getTextInputService(), (InterfaceC1218SG) obj);
        }
    }
}
