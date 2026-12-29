package com.adapty.p007ui.internal.store;

import com.adapty.p007ui.AdaptyUI;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import p000.AbstractC10379bz0;
import p000.EI0;
import p000.InterfaceC7640lu;
import p000.Ti2;

@Metadata(m32049d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m32050d2 = {"Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Image;", "image", "LTi2;", "invoke", "(Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Image;)V", "<anonymous>"}, m32051k = 3, m32052mv = {1, 8, 0})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class DataLoadingEffectHandler$loadImage$2$1 extends EI0 implements Function1 {
    final /* synthetic */ InterfaceC7640lu $continuation;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DataLoadingEffectHandler$loadImage$2$1(InterfaceC7640lu interfaceC7640lu) {
        super(1);
        this.$continuation = interfaceC7640lu;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((AdaptyUI.FlowConfiguration.Asset.Image) obj);
        return Ti2.f14964a;
    }

    public final void invoke(AdaptyUI.FlowConfiguration.Asset.Image image) {
        AbstractC10379bz0.m10865q(image, "image");
        this.$continuation.resumeWith(image);
    }
}
