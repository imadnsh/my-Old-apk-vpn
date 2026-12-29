package p000;

import android.content.res.Resources;
import androidx.compose.p003ui.platform.AndroidComposeView;
import kotlin.jvm.functions.Function1;

/* renamed from: q8 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final /* synthetic */ class C7939q8 extends C10319bf0 implements InterfaceC9040He0 {
    @Override // p000.InterfaceC9040He0
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        if (obj != null) {
            throw new ClassCastException();
        }
        AndroidComposeView androidComposeView = (AndroidComposeView) this.receiver;
        Class cls = AndroidComposeView.f20689K0;
        Resources resources = androidComposeView.getContext().getResources();
        return Boolean.valueOf(C0336F8.f4041a.m2115a(androidComposeView, null, new C0404GB(new C6432dR(resources.getDisplayMetrics().density, resources.getConfiguration().fontScale), ((C12417oV1) obj2).f54032a, (Function1) obj3)));
    }
}
