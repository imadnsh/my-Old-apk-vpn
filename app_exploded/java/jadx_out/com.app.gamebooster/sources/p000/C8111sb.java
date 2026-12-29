package p000;

import android.view.WindowInsets;
import androidx.compose.p003ui.node.LayoutNode;
import androidx.compose.p003ui.platform.AndroidComposeView;
import java.util.HashMap;
import kotlin.jvm.functions.Function1;

/* renamed from: sb */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C8111sb extends EI0 implements Function1 {

    /* renamed from: i */
    public final /* synthetic */ int f57072i;

    /* renamed from: j */
    public final /* synthetic */ En2 f57073j;

    /* renamed from: k */
    public final /* synthetic */ LayoutNode f57074k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C8111sb(En2 en2, LayoutNode layoutNode, int i) {
        super(1);
        this.f57072i = i;
        this.f57073j = en2;
        this.f57074k = layoutNode;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        WindowInsets m6118f;
        switch (this.f57072i) {
            case 0:
                InterfaceC9159Jj1 interfaceC9159Jj1 = (InterfaceC9159Jj1) obj;
                AndroidComposeView androidComposeView = interfaceC9159Jj1 instanceof AndroidComposeView ? (AndroidComposeView) interfaceC9159Jj1 : null;
                En2 en2 = this.f57073j;
                if (androidComposeView != null) {
                    HashMap<AbstractC8515yb, LayoutNode> holderToLayoutNode = androidComposeView.getAndroidViewsHandler$ui().getHolderToLayoutNode();
                    LayoutNode layoutNode = this.f57074k;
                    holderToLayoutNode.put(en2, layoutNode);
                    androidComposeView.getAndroidViewsHandler$ui().addView(en2);
                    androidComposeView.getAndroidViewsHandler$ui().getLayoutNodeToHolder().put(layoutNode, en2);
                    en2.setImportantForAccessibility(1);
                    AbstractC13935xn2.m35857q(en2, new C7786o8(androidComposeView, layoutNode, androidComposeView));
                }
                if (en2.getView().getParent() != en2) {
                    en2.addView(en2.getView());
                }
                break;
            case 1:
                AbstractC11621je0.m31672d(this.f57073j, this.f57074k);
                break;
            default:
                LayoutNode layoutNode2 = this.f57074k;
                En2 en22 = this.f57073j;
                AbstractC11621je0.m31672d(en22, layoutNode2);
                ((AndroidComposeView) en22.f61261c).f20707G = true;
                int[] iArr = en22.f61272n;
                int i = iArr[0];
                int i2 = iArr[1];
                en22.getView().getLocationOnScreen(iArr);
                long j = en22.f61273o;
                long mo8555o = ((YI0) obj).mo8555o();
                en22.f61273o = mo8555o;
                Qt2 qt2 = en22.f61274p;
                if (qt2 != null && ((i != iArr[0] || i2 != iArr[1] || !C9024Gx0.m2832a(j, mo8555o)) && (m6118f = en22.m36164n(qt2).m6118f()) != null)) {
                    en22.getView().dispatchApplyWindowInsets(m6118f);
                }
                break;
        }
        return Ti2.f14964a;
    }
}
