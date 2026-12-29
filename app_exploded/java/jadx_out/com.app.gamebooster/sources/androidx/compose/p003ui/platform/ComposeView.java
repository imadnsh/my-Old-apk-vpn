package androidx.compose.p003ui.platform;

import com.app.gamebooster.features.overlay.OverlayService;
import com.vungle.ads.internal.executor.FutureC5932b;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import p000.AbstractC11621je0;
import p000.AbstractC7777o0;
import p000.C6548fC;
import p000.C7711n0;
import p000.C9433Ol1;
import p000.InterfaceC1537XB;
import p000.ND1;

@Metadata(m32049d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u001b\u0010\b\u001a\u00020\u00062\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\b\u0010\tR*\u0010\u0012\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n8\u0014@RX\u0094\u000e¢\u0006\u0012\n\u0004\b\f\u0010\r\u0012\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0013"}, m32050d2 = {"Landroidx/compose/ui/platform/ComposeView;", "Lo0;", "", "getAccessibilityClassName", "()Ljava/lang/CharSequence;", "Lkotlin/Function0;", "LTi2;", "content", "setContent", "(Lkotlin/jvm/functions/Function2;)V", "", "value", FutureC5932b.f41786b, "Z", "getShouldCreateCompositionOnAttachedToWindow", "()Z", "getShouldCreateCompositionOnAttachedToWindow$annotations", "()V", "shouldCreateCompositionOnAttachedToWindow", "ui"}, m32051k = 1, m32052mv = {2, 0, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class ComposeView extends AbstractC7777o0 {

    /* renamed from: a */
    public final C9433Ol1 f20780a;

    /* renamed from: b, reason: from kotlin metadata */
    public boolean shouldCreateCompositionOnAttachedToWindow;

    public ComposeView(OverlayService overlayService) {
        super(overlayService, null, 0);
        this.f20780a = AbstractC11621je0.m31648I(null);
    }

    public static /* synthetic */ void getShouldCreateCompositionOnAttachedToWindow$annotations() {
    }

    @Override // p000.AbstractC7777o0
    public final void Content(InterfaceC1537XB interfaceC1537XB, int i) {
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29340a0(420213850);
        int i2 = (c6548fC.m29353h(this) ? 4 : 2) | i;
        if (c6548fC.m29327O(i2 & 1, (i2 & 3) != 2)) {
            Function2 function2 = (Function2) this.f20780a.getValue();
            if (function2 == null) {
                c6548fC.m29337Y(-1238823553);
            } else {
                c6548fC.m29337Y(98585282);
                function2.invoke(c6548fC, 0);
            }
            c6548fC.m29367p(false);
        } else {
            c6548fC.m29330R();
        }
        ND1 m29369r = c6548fC.m29369r();
        if (m29369r != null) {
            m29369r.f9985d = new C7711n0(this, i, 4);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        return "androidx.compose.ui.platform.ComposeView";
    }

    @Override // p000.AbstractC7777o0
    public boolean getShouldCreateCompositionOnAttachedToWindow() {
        return this.shouldCreateCompositionOnAttachedToWindow;
    }

    public final void setContent(Function2 content) {
        this.shouldCreateCompositionOnAttachedToWindow = true;
        this.f20780a.setValue(content);
        if (isAttachedToWindow()) {
            createComposition();
        }
    }
}
