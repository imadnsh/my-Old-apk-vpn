package com.adapty.p007ui.internal.utils;

import com.adapty.internal.utils.InternalAdaptyApi;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC10379bz0;

@Metadata(m32049d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0002\u0010\nR\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0016\u0010\b\u001a\u0004\u0018\u00010\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\fR\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\f¨\u0006\u0013"}, m32050d2 = {"Lcom/adapty/ui/internal/utils/TwoWayBinding;", "Lcom/adapty/ui/internal/utils/Binding;", "variable", "", "scope", "Lcom/adapty/ui/internal/utils/Scope;", "setter", "converter", "converterParams", "", "(Ljava/lang/String;Lcom/adapty/ui/internal/utils/Scope;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V", "getConverter", "()Ljava/lang/String;", "getConverterParams", "()Ljava/lang/Object;", "getScope", "()Lcom/adapty/ui/internal/utils/Scope;", "getSetter", "getVariable", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
@InternalAdaptyApi
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class TwoWayBinding implements Binding {
    public static final int $stable = 8;
    private final String converter;
    private final Object converterParams;
    private final Scope scope;
    private final String setter;
    private final String variable;

    public TwoWayBinding(String str, Scope scope, String str2, String str3, Object obj) {
        AbstractC10379bz0.m10865q(str, "variable");
        AbstractC10379bz0.m10865q(scope, "scope");
        this.variable = str;
        this.scope = scope;
        this.setter = str2;
        this.converter = str3;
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

    public final String getSetter() {
        return this.setter;
    }

    @Override // com.adapty.p007ui.internal.utils.Binding
    public String getVariable() {
        return this.variable;
    }

    public /* synthetic */ TwoWayBinding(String str, Scope scope, String str2, String str3, Object obj, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, scope, str2, (i & 8) != 0 ? null : str3, (i & 16) != 0 ? null : obj);
    }
}
