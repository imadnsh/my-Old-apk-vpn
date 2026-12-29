package com.adapty.react;

import com.adapty.internal.crossplatform.p005ui.DIObject;
import com.adapty.internal.crossplatform.p005ui.Dependencies;
import com.adapty.internal.crossplatform.p005ui.OnboardingUiManager;
import com.adapty.internal.utils.LibraryGroupInternalsKt;
import com.adapty.utils.AdaptyLogLevel;
import com.google.android.gms.ads.RequestConfiguration;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Map;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.AbstractC13426uh0;
import p000.AbstractC8323vk;
import p000.C11411iI1;
import p000.C11574jI1;
import p000.EI0;
import p000.InterfaceC13254te0;

@Metadata(m32049d1 = {"\u0000\f\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0010\u0000\u001a\u0004\u0018\u0001H\u0001\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0002H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m32050d2 = {"<anonymous>", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "", "invoke", "()Ljava/lang/Object;", "com/adapty/internal/crossplatform/ui/Dependencies$safeInject$1"}, m32051k = 3, m32052mv = {2, 2, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* renamed from: com.adapty.react.AdaptyOnboardingViewManager$special$$inlined$safeInject$crossplatform_release$default$1 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C2200xc7d5d7a3 extends EI0 implements InterfaceC13254te0 {
    final /* synthetic */ String $named;

    @Metadata(m32049d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, m32050d2 = {"<anonymous>", "", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "", "invoke", "com/adapty/internal/crossplatform/ui/Dependencies$safeInject$1$2$1"}, m32051k = 3, m32052mv = {2, 2, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    /* renamed from: com.adapty.react.AdaptyOnboardingViewManager$special$$inlined$safeInject$crossplatform_release$default$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends EI0 implements InterfaceC13254te0 {
        final /* synthetic */ String $named;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(String str) {
            super(0);
            this.$named = str;
        }

        @Override // p000.InterfaceC13254te0
        public final String invoke() {
            return AbstractC8323vk.m35203n("could not find instance of OnboardingUiManager(", this.$named, ")");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2200xc7d5d7a3(String str) {
        super(0);
        this.$named = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000.InterfaceC13254te0
    public final OnboardingUiManager invoke() {
        OnboardingUiManager onboardingUiManager;
        Dependencies dependencies = Dependencies.INSTANCE;
        String str = this.$named;
        try {
            Object obj = dependencies.getMap$crossplatform_release().get(OnboardingUiManager.class);
            AbstractC10379bz0.m10862n(obj);
            Object obj2 = ((Map) obj).get(str);
            AbstractC10379bz0.m10863o(obj2, "null cannot be cast to non-null type com.adapty.internal.crossplatform.ui.DIObject<T of com.adapty.internal.crossplatform.ui.Dependencies.injectInternal>");
            onboardingUiManager = ((DIObject) obj2).provide();
        } catch (Throwable th) {
            onboardingUiManager = AbstractC13426uh0.m34972o(th);
        }
        String str2 = this.$named;
        if (C11574jI1.m31478a(onboardingUiManager) != null) {
            LibraryGroupInternalsKt.log(AdaptyLogLevel.ERROR, new AnonymousClass1(str2));
        }
        if (onboardingUiManager instanceof C11411iI1) {
            return null;
        }
        return onboardingUiManager;
    }
}
