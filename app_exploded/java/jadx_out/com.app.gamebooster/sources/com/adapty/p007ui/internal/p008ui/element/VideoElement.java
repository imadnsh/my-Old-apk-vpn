package com.adapty.p007ui.internal.p008ui.element;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.p004ui.PlayerView;
import com.adapty.p007ui.internal.p008ui.attributes.AspectRatio;
import com.adapty.p007ui.internal.p008ui.element.UIElement;
import com.adapty.p007ui.internal.utils.UtilsKt;
import com.adapty.p007ui.internal.utils.VisualValue;
import com.adapty.p007ui.video.C2347R;
import com.adapty.utils.AdaptyLogLevel;
import com.vungle.ads.internal.protos.Sdk;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC10379bz0;
import p000.AbstractC13426uh0;
import p000.C11574jI1;
import p000.C8352wB;
import p000.InterfaceC11202h11;
import p000.InterfaceC11741kK1;
import p000.InterfaceC13254te0;
import p000.InterfaceC1537XB;
import p000.InterfaceC1934bA;

@Metadata(m32049d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0015\b\u0007\u0018\u0000 32\u00020\u00012\u00020\u0002:\u00013B7\b\u0000\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J5\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00180\u001c*\u00020\u00152\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00180\u00162\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ5\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00180\u001c*\u00020\u001f2\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00180\u00162\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b \u0010!J1\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00180\u001c2\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00180\u00162\u0006\u0010\u001b\u001a\u00020\u001aH\u0017¢\u0006\u0004\b\"\u0010#R\u001a\u0010\u0004\u001a\u00020\u00038\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0004\u0010$\u001a\u0004\b%\u0010&R\u001a\u0010\u0006\u001a\u00020\u00058\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0006\u0010'\u001a\u0004\b(\u0010)R\u001a\u0010\b\u001a\u00020\u00078\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\b\u0010*\u001a\u0004\b+\u0010,R \u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000b\u0010-\u001a\u0004\b.\u0010/R\u001a\u0010\r\u001a\u00020\f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\r\u00100\u001a\u0004\b1\u00102¨\u00064"}, m32050d2 = {"Lcom/adapty/ui/internal/ui/element/VideoElement;", "Lcom/adapty/ui/internal/ui/element/UIElement;", "Lcom/adapty/ui/internal/ui/element/SizeDrivenElement;", "Lcom/adapty/ui/internal/utils/VisualValue;", "assetId", "Lcom/adapty/ui/internal/ui/attributes/AspectRatio;", "aspectRatio", "", "loop", "", "Lcom/adapty/ui/internal/ui/element/Action;", "actions", "Lcom/adapty/ui/internal/ui/element/BaseProps;", "baseProps", "<init>", "(Lcom/adapty/ui/internal/utils/VisualValue;Lcom/adapty/ui/internal/ui/attributes/AspectRatio;ZLjava/util/List;Lcom/adapty/ui/internal/ui/element/BaseProps;)V", "Landroid/content/Context;", "context", "Landroidx/media3/ui/PlayerView;", "createPlayerView", "(Landroid/content/Context;)Landroidx/media3/ui/PlayerView;", "LbA;", "Lkotlin/Function1;", "Lcom/adapty/ui/internal/store/Message;", "LTi2;", "dispatch", "Lh11;", "modifier", "Lkotlin/Function0;", "toComposableInColumn", "(LbA;Lkotlin/jvm/functions/Function1;Lh11;)Lkotlin/jvm/functions/Function2;", "LkK1;", "toComposableInRow", "(LkK1;Lkotlin/jvm/functions/Function1;Lh11;)Lkotlin/jvm/functions/Function2;", "toComposable", "(Lkotlin/jvm/functions/Function1;Lh11;)Lkotlin/jvm/functions/Function2;", "Lcom/adapty/ui/internal/utils/VisualValue;", "getAssetId$adapty_ui_video_release", "()Lcom/adapty/ui/internal/utils/VisualValue;", "Lcom/adapty/ui/internal/ui/attributes/AspectRatio;", "getAspectRatio$adapty_ui_video_release", "()Lcom/adapty/ui/internal/ui/attributes/AspectRatio;", "Z", "getLoop$adapty_ui_video_release", "()Z", "Ljava/util/List;", "getActions$adapty_ui_video_release", "()Ljava/util/List;", "Lcom/adapty/ui/internal/ui/element/BaseProps;", "getBaseProps", "()Lcom/adapty/ui/internal/ui/element/BaseProps;", "Companion", "adapty-ui-video_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class VideoElement implements UIElement, SizeDrivenElement {
    public static final int $stable = 0;
    private static final Companion Companion = new Companion(null);

    @Deprecated
    public static final String VIDEO_PREVIEW_ASSET_SUFFIX = "$$preview";
    private final List<Action> actions;
    private final AspectRatio aspectRatio;
    private final VisualValue assetId;
    private final BaseProps baseProps;
    private final boolean loop;

    @Metadata(m32049d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, m32050d2 = {"Lcom/adapty/ui/internal/ui/element/VideoElement$Companion;", "", "()V", "VIDEO_PREVIEW_ASSET_SUFFIX", "", "adapty-ui-video_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public VideoElement(VisualValue visualValue, AspectRatio aspectRatio, boolean z, List<Action> list, BaseProps baseProps) {
        AbstractC10379bz0.m10865q(visualValue, "assetId");
        AbstractC10379bz0.m10865q(aspectRatio, "aspectRatio");
        AbstractC10379bz0.m10865q(list, "actions");
        AbstractC10379bz0.m10865q(baseProps, "baseProps");
        this.assetId = visualValue;
        this.aspectRatio = aspectRatio;
        this.loop = z;
        this.actions = list;
        this.baseProps = baseProps;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final PlayerView createPlayerView(Context context) {
        Object m34972o;
        Object obj = null;
        try {
            View inflate = LayoutInflater.from(context).inflate(C2347R.layout.adapty_player, (ViewGroup) null);
            AbstractC10379bz0.m10863o(inflate, "null cannot be cast to non-null type androidx.media3.ui.PlayerView");
            m34972o = (PlayerView) inflate;
        } catch (Throwable th) {
            m34972o = AbstractC13426uh0.m34972o(th);
        }
        Throwable m31478a = C11574jI1.m31478a(m34972o);
        if (m31478a == null) {
            obj = m34972o;
        } else {
            UtilsKt.log(AdaptyLogLevel.ERROR, new VideoElement$createPlayerView$2$1(m31478a));
        }
        return (PlayerView) obj;
    }

    @Override // com.adapty.p007ui.internal.p008ui.element.UIElement
    public boolean anyLayoutVariant(Function1 function1) {
        return UIElement.DefaultImpls.anyLayoutVariant(this, function1);
    }

    public final List<Action> getActions$adapty_ui_video_release() {
        return this.actions;
    }

    /* renamed from: getAspectRatio$adapty_ui_video_release, reason: from getter */
    public final AspectRatio getAspectRatio() {
        return this.aspectRatio;
    }

    /* renamed from: getAssetId$adapty_ui_video_release, reason: from getter */
    public final VisualValue getAssetId() {
        return this.assetId;
    }

    @Override // com.adapty.p007ui.internal.p008ui.element.UIElement
    public BaseProps getBaseProps() {
        return this.baseProps;
    }

    @Override // com.adapty.p007ui.internal.p008ui.element.UIElement
    public BaseProps getLayoutRelevantProps() {
        return UIElement.DefaultImpls.getLayoutRelevantProps(this);
    }

    /* renamed from: getLoop$adapty_ui_video_release, reason: from getter */
    public final boolean getLoop() {
        return this.loop;
    }

    @Override // com.adapty.p007ui.internal.p008ui.element.UIElement
    public BaseProps layoutRelevantPropsResolved(InterfaceC1537XB interfaceC1537XB, int i) {
        return UIElement.DefaultImpls.layoutRelevantPropsResolved(this, interfaceC1537XB, i);
    }

    @Override // com.adapty.p007ui.internal.p008ui.element.UIElement
    @UnstableApi
    public Function2 toComposable(Function1 dispatch, InterfaceC11202h11 modifier) {
        AbstractC10379bz0.m10865q(dispatch, "dispatch");
        AbstractC10379bz0.m10865q(modifier, "modifier");
        return new C8352wB(new VideoElement$toComposable$1(this, modifier, dispatch), true, -2087078774);
    }

    /* renamed from: toComposableInColumn, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ InterfaceC13254te0 m36597toComposableInColumn(InterfaceC1934bA interfaceC1934bA, Function1 function1, InterfaceC11202h11 interfaceC11202h11) {
        return (InterfaceC13254te0) toComposableInColumn(interfaceC1934bA, function1, interfaceC11202h11);
    }

    /* renamed from: toComposableInRow, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ InterfaceC13254te0 m36598toComposableInRow(InterfaceC11741kK1 interfaceC11741kK1, Function1 function1, InterfaceC11202h11 interfaceC11202h11) {
        return (InterfaceC13254te0) toComposableInRow(interfaceC11741kK1, function1, interfaceC11202h11);
    }

    /* JADX WARN: Code restructure failed: missing block: B:3:0x0019, code lost:
    
        r2 = ((p000.C6415dA) r2).m28785b(r4, r0.floatValue(), true);
     */
    @Override // com.adapty.p007ui.internal.p008ui.element.UIElement
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public kotlin.jvm.functions.Function2 toComposableInColumn(p000.InterfaceC1934bA r2, kotlin.jvm.functions.Function1 r3, p000.InterfaceC11202h11 r4) {
        /*
            r1 = this;
            java.lang.String r0 = "<this>"
            p000.AbstractC10379bz0.m10865q(r2, r0)
            java.lang.String r0 = "dispatch"
            p000.AbstractC10379bz0.m10865q(r3, r0)
            java.lang.String r0 = "modifier"
            p000.AbstractC10379bz0.m10865q(r4, r0)
            com.adapty.ui.internal.ui.element.BaseProps r0 = r1.getBaseProps()
            java.lang.Float r0 = r0.getWeight$adapty_ui_release()
            if (r0 == 0) goto L25
            float r0 = r0.floatValue()
            h11 r2 = p000.InterfaceC1934bA.m10590a(r2, r4, r0)
            if (r2 != 0) goto L24
            goto L25
        L24:
            r4 = r2
        L25:
            kotlin.jvm.functions.Function2 r2 = r1.toComposable(r3, r4)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adapty.p007ui.internal.p008ui.element.VideoElement.toComposableInColumn(bA, kotlin.jvm.functions.Function1, h11):kotlin.jvm.functions.Function2");
    }

    @Override // com.adapty.p007ui.internal.p008ui.element.UIElement
    public Function2 toComposableInRow(InterfaceC11741kK1 interfaceC11741kK1, Function1 function1, InterfaceC11202h11 interfaceC11202h11) {
        InterfaceC11202h11 mo690a;
        AbstractC10379bz0.m10865q(interfaceC11741kK1, "<this>");
        AbstractC10379bz0.m10865q(function1, "dispatch");
        AbstractC10379bz0.m10865q(interfaceC11202h11, "modifier");
        Float weight$adapty_ui_release = getBaseProps().getWeight$adapty_ui_release();
        if (weight$adapty_ui_release != null && (mo690a = interfaceC11741kK1.mo690a(interfaceC11202h11, weight$adapty_ui_release.floatValue())) != null) {
            interfaceC11202h11 = mo690a;
        }
        return toComposable(function1, interfaceC11202h11);
    }
}
