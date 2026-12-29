package com.adapty.p007ui.internal.p008ui.element;

import com.adapty.internal.utils.InternalAdaptyApi;
import com.adapty.p007ui.internal.utils.Scope;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Map;
import kotlin.Metadata;
import p000.AbstractC10379bz0;

@Metadata(m32049d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B-\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0014\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bR\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\"\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\u0006\u001a\u00020\u0007X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m32050d2 = {"Lcom/adapty/ui/internal/ui/element/Action;", "", "func", "", "params", "", "scope", "Lcom/adapty/ui/internal/utils/Scope;", "(Ljava/lang/String;Ljava/util/Map;Lcom/adapty/ui/internal/utils/Scope;)V", "getFunc$adapty_ui_release", "()Ljava/lang/String;", "getParams$adapty_ui_release", "()Ljava/util/Map;", "getScope$adapty_ui_release", "()Lcom/adapty/ui/internal/utils/Scope;", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
@InternalAdaptyApi
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class Action {
    public static final int $stable = 8;
    private final String func;
    private final Map<String, Object> params;
    private final Scope scope;

    public Action(String str, Map<String, ? extends Object> map, Scope scope) {
        AbstractC10379bz0.m10865q(str, "func");
        AbstractC10379bz0.m10865q(map, "params");
        AbstractC10379bz0.m10865q(scope, "scope");
        this.func = str;
        this.params = map;
        this.scope = scope;
    }

    /* renamed from: getFunc$adapty_ui_release, reason: from getter */
    public final String getFunc() {
        return this.func;
    }

    public final Map<String, Object> getParams$adapty_ui_release() {
        return this.params;
    }

    /* renamed from: getScope$adapty_ui_release, reason: from getter */
    public final Scope getScope() {
        return this.scope;
    }
}
