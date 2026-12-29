package p000;

import android.view.MotionEvent;
import androidx.compose.p003ui.platform.AndroidComposeView;
import kotlin.jvm.functions.Function1;

/* renamed from: tb */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C8182tb extends EI0 implements Function1 {

    /* renamed from: i */
    public final /* synthetic */ int f57824i;

    /* renamed from: j */
    public final /* synthetic */ En2 f57825j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C8182tb(En2 en2, int i) {
        super(1);
        this.f57824i = i;
        this.f57825j = en2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        boolean dispatchTouchEvent;
        switch (this.f57824i) {
            case 0:
                InterfaceC9159Jj1 interfaceC9159Jj1 = (InterfaceC9159Jj1) obj;
                AndroidComposeView androidComposeView = interfaceC9159Jj1 instanceof AndroidComposeView ? (AndroidComposeView) interfaceC9159Jj1 : null;
                En2 en2 = this.f57825j;
                if (androidComposeView != null) {
                    androidComposeView.getAndroidViewsHandler$ui().removeViewInLayout(en2);
                    Cg2.m1334m(androidComposeView.getAndroidViewsHandler$ui().getLayoutNodeToHolder()).remove(androidComposeView.getAndroidViewsHandler$ui().getHolderToLayoutNode().remove(en2));
                    en2.setImportantForAccessibility(0);
                }
                en2.removeAllViewsInLayout();
                return Ti2.f14964a;
            case 1:
                this.f57825j.f61275q = (Function1) obj;
                return Ti2.f14964a;
            default:
                MotionEvent motionEvent = (MotionEvent) obj;
                int actionMasked = motionEvent.getActionMasked();
                En2 en22 = this.f57825j;
                switch (actionMasked) {
                    case 0:
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                        dispatchTouchEvent = en22.dispatchTouchEvent(motionEvent);
                        break;
                    default:
                        dispatchTouchEvent = en22.dispatchGenericMotionEvent(motionEvent);
                        break;
                }
                return Boolean.valueOf(dispatchTouchEvent);
        }
    }
}
