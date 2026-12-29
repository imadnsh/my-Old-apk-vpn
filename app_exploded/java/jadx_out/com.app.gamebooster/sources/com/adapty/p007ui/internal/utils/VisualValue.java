package com.adapty.p007ui.internal.utils;

import com.adapty.internal.utils.InternalAdaptyApi;
import com.adapty.p007ui.internal.utils.StringSource;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC10379bz0;
import p000.AbstractC13019s81;
import p000.AbstractC7626li;
import p000.C10428cG1;
import p000.EI0;

@Metadata(m32049d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 \f2\u00020\u0001:\u0002\f\rB\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0002\u0010\u0007R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u000e"}, m32050d2 = {"Lcom/adapty/ui/internal/utils/VisualValue;", "", "source", "Lcom/adapty/ui/internal/utils/StringSource;", "orderedTypes", "", "Lcom/adapty/ui/internal/utils/VisualValue$Type;", "(Lcom/adapty/ui/internal/utils/StringSource;Ljava/util/Set;)V", "getOrderedTypes", "()Ljava/util/Set;", "getSource", "()Lcom/adapty/ui/internal/utils/StringSource;", "Companion", "Type", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
@InternalAdaptyApi
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class VisualValue {
    private final Set<Type> orderedTypes;
    private final StringSource source;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final C10428cG1 ColorRegex = new C10428cG1("^#([0-9A-Fa-f]{2}){3,4}$");

    @Metadata(m32049d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\bJ\u0015\u0010\t\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\t\u0010\u000bR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m32050d2 = {"Lcom/adapty/ui/internal/utils/VisualValue$Companion;", "", "<init>", "()V", "Lcom/adapty/ui/internal/utils/StringSource;", "source", "Lcom/adapty/ui/internal/utils/VisualValue;", "any", "(Lcom/adapty/ui/internal/utils/StringSource;)Lcom/adapty/ui/internal/utils/VisualValue;", "assetId", "", "(Ljava/lang/String;)Lcom/adapty/ui/internal/utils/VisualValue;", "LcG1;", "ColorRegex", "LcG1;", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final VisualValue any(StringSource source) {
            AbstractC10379bz0.m10865q(source, "source");
            return new VisualValue(source, AbstractC7626li.m32280R0(new Type[]{Type.ColorLiteral, Type.AssetId}));
        }

        public final VisualValue assetId(StringSource source) {
            AbstractC10379bz0.m10865q(source, "source");
            return new VisualValue(source, AbstractC13019s81.m34095f0(Type.AssetId));
        }

        private Companion() {
        }

        public final VisualValue assetId(String assetId) {
            AbstractC10379bz0.m10865q(assetId, "assetId");
            return assetId(new StringSource.Value(assetId));
        }
    }

    @Metadata(m32049d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u001b\b\u0002\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\u0010\u0006R\u001d\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, m32050d2 = {"Lcom/adapty/ui/internal/utils/VisualValue$Type;", "", "condition", "Lkotlin/Function1;", "", "", "(Ljava/lang/String;ILkotlin/jvm/functions/Function1;)V", "getCondition", "()Lkotlin/jvm/functions/Function1;", "ColorLiteral", "AssetId", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public enum Type {
        ColorLiteral(C23251.INSTANCE),
        AssetId(C23262.INSTANCE);

        private final Function1 condition;

        @Metadata(m32049d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m32050d2 = {"<anonymous>", "", "value", "", "invoke", "(Ljava/lang/String;)Ljava/lang/Boolean;"}, m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
        /* renamed from: com.adapty.ui.internal.utils.VisualValue$Type$1 */
        public static final class C23251 extends EI0 implements Function1 {
            public static final C23251 INSTANCE = new C23251();

            public C23251() {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Boolean invoke(String str) {
                AbstractC10379bz0.m10865q(str, "value");
                return Boolean.valueOf(VisualValue.ColorRegex.m11017c(str));
            }
        }

        @Metadata(m32049d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m32050d2 = {"<anonymous>", "", "it", "", "invoke", "(Ljava/lang/String;)Ljava/lang/Boolean;"}, m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
        /* renamed from: com.adapty.ui.internal.utils.VisualValue$Type$2 */
        public static final class C23262 extends EI0 implements Function1 {
            public static final C23262 INSTANCE = new C23262();

            public C23262() {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Boolean invoke(String str) {
                AbstractC10379bz0.m10865q(str, "it");
                return Boolean.TRUE;
            }
        }

        Type(Function1 function1) {
            this.condition = function1;
        }

        public final Function1 getCondition() {
            return this.condition;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public VisualValue(StringSource stringSource, Set<? extends Type> set) {
        AbstractC10379bz0.m10865q(stringSource, "source");
        AbstractC10379bz0.m10865q(set, "orderedTypes");
        this.source = stringSource;
        this.orderedTypes = set;
    }

    public final Set<Type> getOrderedTypes() {
        return this.orderedTypes;
    }

    public final StringSource getSource() {
        return this.source;
    }
}
