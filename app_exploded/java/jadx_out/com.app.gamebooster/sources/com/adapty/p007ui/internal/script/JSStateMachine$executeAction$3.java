package com.adapty.p007ui.internal.script;

import com.vungle.ads.internal.protos.Sdk;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import p000.AbstractC10379bz0;
import p000.AbstractC8207tz;
import p000.AbstractC9327Mm1;
import p000.EI0;
import p000.InterfaceC13254te0;

@Metadata(m32049d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m32050d2 = {"<anonymous>", "", "invoke"}, m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class JSStateMachine$executeAction$3 extends EI0 implements InterfaceC13254te0 {

    /* renamed from: $e */
    final /* synthetic */ Exception f22857$e;
    final /* synthetic */ List<PathComponent> $funcPath;

    @Metadata(m32049d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m32050d2 = {"<anonymous>", "", "it", "Lcom/adapty/ui/internal/script/PathComponent;", "invoke"}, m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    /* renamed from: com.adapty.ui.internal.script.JSStateMachine$executeAction$3$1 */
    public static final class C22221 extends EI0 implements Function1 {
        public static final C22221 INSTANCE = new C22221();

        public C22221() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final CharSequence invoke(PathComponent pathComponent) {
            AbstractC10379bz0.m10865q(pathComponent, "it");
            return pathComponent.getValue();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JSStateMachine$executeAction$3(List<PathComponent> list, Exception exc) {
        super(0);
        this.$funcPath = list;
        this.f22857$e = exc;
    }

    @Override // p000.InterfaceC13254te0
    public final String invoke() {
        return AbstractC9327Mm1.m4812s("UI v4.0.2 error: Error executing action '", AbstractC8207tz.m34802X0(this.$funcPath, ".", null, null, C22221.INSTANCE, 30), "': ", this.f22857$e.getLocalizedMessage());
    }
}
