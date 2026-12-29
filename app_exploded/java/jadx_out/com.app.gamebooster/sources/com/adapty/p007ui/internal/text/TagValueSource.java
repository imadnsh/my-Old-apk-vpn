package com.adapty.p007ui.internal.text;

import com.adapty.p007ui.internal.utils.Scope;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC10379bz0;

@Metadata(m32049d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001:\u0002\u0007\bB\u0007\b\u0004¢\u0006\u0002\u0010\u0002R\u0014\u0010\u0003\u001a\u0004\u0018\u00010\u0004X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006\u0082\u0001\u0002\t\n¨\u0006\u000b"}, m32050d2 = {"Lcom/adapty/ui/internal/text/TagValueSource;", "", "()V", "defaultConverter", "Lcom/adapty/ui/internal/text/ConverterSpec;", "getDefaultConverter", "()Lcom/adapty/ui/internal/text/ConverterSpec;", "Binding", "Literal", "Lcom/adapty/ui/internal/text/TagValueSource$Binding;", "Lcom/adapty/ui/internal/text/TagValueSource$Literal;", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract class TagValueSource {

    @Metadata(m32049d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B/\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0002\u0010\nR\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0016\u0010\b\u001a\u0004\u0018\u00010\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0016\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0005\u001a\u00020\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\f¨\u0006\u0016"}, m32050d2 = {"Lcom/adapty/ui/internal/text/TagValueSource$Binding;", "Lcom/adapty/ui/internal/text/TagValueSource;", "Lcom/adapty/ui/internal/utils/Binding;", "variable", "", "scope", "Lcom/adapty/ui/internal/utils/Scope;", "converter", "converterParams", "", "(Ljava/lang/String;Lcom/adapty/ui/internal/utils/Scope;Ljava/lang/String;Ljava/lang/Object;)V", "getConverter", "()Ljava/lang/String;", "getConverterParams", "()Ljava/lang/Object;", "defaultConverter", "Lcom/adapty/ui/internal/text/ConverterSpec;", "getDefaultConverter", "()Lcom/adapty/ui/internal/text/ConverterSpec;", "getScope", "()Lcom/adapty/ui/internal/utils/Scope;", "getVariable", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class Binding extends TagValueSource implements com.adapty.p007ui.internal.utils.Binding {
        public static final int $stable = 8;
        private final String converter;
        private final Object converterParams;
        private final ConverterSpec defaultConverter;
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

        @Override // com.adapty.p007ui.internal.text.TagValueSource
        public ConverterSpec getDefaultConverter() {
            return this.defaultConverter;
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

    @Metadata(m32049d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006R\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, m32050d2 = {"Lcom/adapty/ui/internal/text/TagValueSource$Literal;", "Lcom/adapty/ui/internal/text/TagValueSource;", "value", "", "defaultConverter", "Lcom/adapty/ui/internal/text/ConverterSpec;", "(Ljava/lang/Object;Lcom/adapty/ui/internal/text/ConverterSpec;)V", "getDefaultConverter", "()Lcom/adapty/ui/internal/text/ConverterSpec;", "getValue", "()Ljava/lang/Object;", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class Literal extends TagValueSource {
        public static final int $stable = 8;
        private final ConverterSpec defaultConverter;
        private final Object value;

        public /* synthetic */ Literal(Object obj, ConverterSpec converterSpec, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(obj, (i & 2) != 0 ? null : converterSpec);
        }

        @Override // com.adapty.p007ui.internal.text.TagValueSource
        public ConverterSpec getDefaultConverter() {
            return this.defaultConverter;
        }

        public final Object getValue() {
            return this.value;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Literal(Object obj, ConverterSpec converterSpec) {
            super(null);
            AbstractC10379bz0.m10865q(obj, "value");
            this.value = obj;
            this.defaultConverter = converterSpec;
        }
    }

    public /* synthetic */ TagValueSource(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public abstract ConverterSpec getDefaultConverter();

    private TagValueSource() {
    }
}
