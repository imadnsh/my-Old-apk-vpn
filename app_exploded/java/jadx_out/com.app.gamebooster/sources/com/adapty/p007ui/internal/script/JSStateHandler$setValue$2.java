package com.adapty.p007ui.internal.script;

import com.vungle.ads.internal.protos.Sdk;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import p000.AbstractC10379bz0;
import p000.AbstractC8207tz;
import p000.AbstractC8323vk;
import p000.EI0;
import p000.InterfaceC13254te0;

@Metadata(m32049d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m32050d2 = {"<anonymous>", "", "invoke"}, m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class JSStateHandler$setValue$2 extends EI0 implements InterfaceC13254te0 {
    final /* synthetic */ List<PathComponent> $fullSetterPath;

    @Metadata(m32049d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m32050d2 = {"<anonymous>", "", "it", "Lcom/adapty/ui/internal/script/PathComponent;", "invoke"}, m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    /* renamed from: com.adapty.ui.internal.script.JSStateHandler$setValue$2$1 */
    public static final class C22201 extends EI0 implements Function1 {
        public static final C22201 INSTANCE = new C22201();

        public C22201() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final CharSequence invoke(PathComponent pathComponent) {
            AbstractC10379bz0.m10865q(pathComponent, "it");
            return pathComponent.getValue();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JSStateHandler$setValue$2(List<PathComponent> list) {
        super(0);
        this.$fullSetterPath = list;
    }

    @Override // p000.InterfaceC13254te0
    public final String invoke() {
        return AbstractC8323vk.m35203n("UI v4.0.2: Explicit setter '", AbstractC8207tz.m34802X0(this.$fullSetterPath, ".", null, null, C22201.INSTANCE, 30), "' not found");
    }
}
