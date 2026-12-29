package com.adapty.p007ui.internal.utils;

import com.adapty.internal.utils.InternalAdaptyApi;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC10379bz0;

@Metadata(m32049d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0002\u0010\tR\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0016\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000b¨\u0006\u0011"}, m32050d2 = {"Lcom/adapty/ui/internal/utils/OneWayBinding;", "Lcom/adapty/ui/internal/utils/Binding;", "variable", "", "scope", "Lcom/adapty/ui/internal/utils/Scope;", "converter", "converterParams", "", "(Ljava/lang/String;Lcom/adapty/ui/internal/utils/Scope;Ljava/lang/String;Ljava/lang/Object;)V", "getConverter", "()Ljava/lang/String;", "getConverterParams", "()Ljava/lang/Object;", "getScope", "()Lcom/adapty/ui/internal/utils/Scope;", "getVariable", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
@InternalAdaptyApi
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class OneWayBinding implements Binding {
    public static final int $stable = 8;
    private final String converter;
    private final Object converterParams;
    private final Scope scope;
    private final String variable;

    public OneWayBinding(String str, Scope scope, String str2, Object obj) {
        AbstractC10379bz0.m10865q(str, "variable");
        AbstractC10379bz0.m10865q(scope, "scope");
        this.variable = str;
        this.scope = scope;
        this.converter = str2;
        this.converterParams = obj;
    }

    @Override // com.adapty.p007ui.internal.utils.Binding
    public String getConverter() {
        return this.converter;
    }

    @Override // com.adapty.p007ui.internal.utils.Binding
    public Object getConverterParams() {
        return this.converterParams;
    }

    @Override // com.adapty.p007ui.internal.utils.Binding
    public Scope getScope() {
        return this.scope;
    }

    @Override // com.adapty.p007ui.internal.utils.Binding
    public String getVariable() {
        return this.variable;
    }

    public /* synthetic */ OneWayBinding(String str, Scope scope, String str2, Object obj, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, scope, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? null : obj);
    }
}
