package com.adapty.internal.crossplatform;

import com.vungle.ads.internal.protos.Sdk;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC10379bz0;
import p000.AbstractC12607pf2;
import p000.AbstractC13426uh0;
import p000.AbstractC8207tz;
import p000.C11071gC0;
import p000.C11411iI1;
import p000.C12541pC0;
import p000.HC0;
import p000.PB0;

@Metadata(m32049d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000 \u00132\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0013B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J;\u0010\r\u001a\u00020\f2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00022\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00020\b2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ5\u0010\u0011\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0010\u001a\u00020\u000f2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00020\b2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\bH\u0016¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, m32050d2 = {"Lcom/adapty/internal/crossplatform/SetIntegrationIdArgsTypeAdapterFactory;", "Lcom/adapty/internal/crossplatform/BaseTypeAdapterFactory;", "Lcom/adapty/internal/crossplatform/SetIntegrationIdArgs;", "<init>", "()V", "LHC0;", "out", "value", "Lpf2;", "delegateAdapter", "LPB0;", "elementAdapter", "LTi2;", "write", "(LHC0;Lcom/adapty/internal/crossplatform/SetIntegrationIdArgs;Lpf2;Lpf2;)V", "LpC0;", "in", "read", "(LpC0;Lpf2;Lpf2;)Lcom/adapty/internal/crossplatform/SetIntegrationIdArgs;", "Companion", "crossplatform_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class SetIntegrationIdArgsTypeAdapterFactory extends BaseTypeAdapterFactory<SetIntegrationIdArgs> {
    private static final Companion Companion = new Companion(null);

    @Deprecated
    public static final String KEY = "key";

    @Deprecated
    public static final String KEY_VALUES = "key_values";

    @Deprecated
    public static final String VALUE = "value";

    @Metadata(m32049d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, m32050d2 = {"Lcom/adapty/internal/crossplatform/SetIntegrationIdArgsTypeAdapterFactory$Companion;", "", "()V", "KEY", "", "KEY_VALUES", "VALUE", "crossplatform_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public SetIntegrationIdArgsTypeAdapterFactory() {
        super(SetIntegrationIdArgs.class);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.adapty.internal.crossplatform.BaseTypeAdapterFactory
    public SetIntegrationIdArgs read(C12541pC0 in, AbstractC12607pf2 delegateAdapter, AbstractC12607pf2 elementAdapter) {
        Object m34972o;
        Object m34972o2;
        AbstractC10379bz0.m10865q(in, "in");
        AbstractC10379bz0.m10865q(delegateAdapter, "delegateAdapter");
        AbstractC10379bz0.m10865q(elementAdapter, "elementAdapter");
        C11071gC0 m5557j = ((PB0) elementAdapter.read(in)).m5557j();
        try {
            PB0 m29757x = m5557j.m29757x(KEY_VALUES);
            m34972o = m29757x != null ? m29757x.m5557j() : null;
        } catch (Throwable th) {
            m34972o = AbstractC13426uh0.m34972o(th);
        }
        if (m34972o instanceof C11411iI1) {
            m34972o = null;
        }
        C11071gC0 c11071gC0 = (C11071gC0) m34972o;
        if (c11071gC0 != null) {
            Map.Entry entry = (Map.Entry) AbstractC8207tz.m34796R0(c11071gC0.f45433a.entrySet());
            if (entry != null) {
                String str = (String) entry.getKey();
                if (str != null) {
                    try {
                        m34972o2 = ((PB0) entry.getValue()).m5558k().mo5561n();
                    } catch (Throwable th2) {
                        m34972o2 = AbstractC13426uh0.m34972o(th2);
                    }
                    if (m34972o2 instanceof C11411iI1) {
                        m34972o2 = null;
                    }
                    String str2 = (String) m34972o2;
                    if (str2 != null) {
                        m5557j.m29752s("key", str);
                        m5557j.m29752s("value", str2);
                    }
                }
            }
            return (SetIntegrationIdArgs) delegateAdapter.fromJsonTree(m5557j);
        }
        return null;
    }

    @Override // com.adapty.internal.crossplatform.BaseTypeAdapterFactory
    public void write(HC0 out, SetIntegrationIdArgs value, AbstractC12607pf2 delegateAdapter, AbstractC12607pf2 elementAdapter) {
        AbstractC10379bz0.m10865q(out, "out");
        AbstractC10379bz0.m10865q(value, "value");
        AbstractC10379bz0.m10865q(delegateAdapter, "delegateAdapter");
        AbstractC10379bz0.m10865q(elementAdapter, "elementAdapter");
        delegateAdapter.write(out, value);
    }
}
