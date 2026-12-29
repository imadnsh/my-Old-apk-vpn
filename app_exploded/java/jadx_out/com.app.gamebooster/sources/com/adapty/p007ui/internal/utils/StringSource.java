package com.adapty.p007ui.internal.utils;

import com.adapty.internal.utils.InternalAdaptyApi;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC10379bz0;

@Metadata(m32049d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0003\u0004B\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u0002\u0005\u0006¨\u0006\u0007"}, m32050d2 = {"Lcom/adapty/ui/internal/utils/StringSource;", "", "()V", "Binding", "Value", "Lcom/adapty/ui/internal/utils/StringSource$Binding;", "Lcom/adapty/ui/internal/utils/StringSource$Value;", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
@InternalAdaptyApi
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public abstract class StringSource {
    public static final int $stable = 0;

    @Metadata(m32049d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B/\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0002\u0010\nR\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0016\u0010\b\u001a\u0004\u0018\u00010\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u0005\u001a\u00020\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\f¨\u0006\u0012"}, m32050d2 = {"Lcom/adapty/ui/internal/utils/StringSource$Binding;", "Lcom/adapty/ui/internal/utils/StringSource;", "Lcom/adapty/ui/internal/utils/Binding;", "variable", "", "scope", "Lcom/adapty/ui/internal/utils/Scope;", "converter", "converterParams", "", "(Ljava/lang/String;Lcom/adapty/ui/internal/utils/Scope;Ljava/lang/String;Ljava/lang/Object;)V", "getConverter", "()Ljava/lang/String;", "getConverterParams", "()Ljava/lang/Object;", "getScope", "()Lcom/adapty/ui/internal/utils/Scope;", "getVariable", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class Binding extends StringSource implements com.adapty.p007ui.internal.utils.Binding {
        public static final int $stable = 8;
        private final String converter;
        private final Object converterParams;
        private final Scope scope;
        private final String variable;

        public /* synthetic */ Binding(String str, Scope scope, String str2, Object obj, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, scope, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? null : obj);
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

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Binding(String str, Scope scope, String str2, Object obj) {
            super(null);
            AbstractC10379bz0.m10865q(str, "variable");
            AbstractC10379bz0.m10865q(scope, "scope");
            this.variable = str;
            this.scope = scope;
            this.converter = str2;
            this.converterParams = obj;
        }
    }

    @Metadata(m32049d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u000f\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m32050d2 = {"Lcom/adapty/ui/internal/utils/StringSource$Value;", "Lcom/adapty/ui/internal/utils/StringSource;", "value", "", "(Ljava/lang/String;)V", "getValue", "()Ljava/lang/String;", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class Value extends StringSource {
        public static final int $stable = 0;
        private final String value;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Value(String str) {
            super(null);
            AbstractC10379bz0.m10865q(str, "value");
            this.value = str;
        }

        public final String getValue() {
            return this.value;
        }
    }

    public /* synthetic */ StringSource(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private StringSource() {
    }
}
