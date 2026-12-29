package com.adapty.internal.data.serialization;

import com.adapty.internal.data.cache.CacheEntity;
import com.google.android.gms.ads.RequestConfiguration;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC10379bz0;
import p000.AbstractC12607pf2;
import p000.AbstractC13426uh0;
import p000.C11071gC0;
import p000.C11411iI1;
import p000.C12541pC0;
import p000.C9696Ti0;
import p000.HC0;
import p000.InterfaceC12770qf2;
import p000.PB0;
import p000.Rg2;

@Metadata(m32049d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u0000 \f2\u00020\u0001:\u0001\fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J3\u0010\n\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\t\"\u0004\b\u0000\u0010\u00042\u0006\u0010\u0006\u001a\u00020\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\r"}, m32050d2 = {"Lcom/adapty/internal/data/serialization/CacheEntityTypeAdapterFactory;", "Lqf2;", "<init>", "()V", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "LTi0;", "gson", "LRg2;", "type", "Lpf2;", "create", "(LTi0;LRg2;)Lpf2;", "Companion", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class CacheEntityTypeAdapterFactory implements InterfaceC12770qf2 {

    @Deprecated
    public static final String CACHED_AT = "cached_at";
    private static final Companion Companion = new Companion(null);

    @Deprecated
    public static final String VALUE = "value";

    @Deprecated
    public static final String VERSION = "version";

    @Metadata(m32049d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, m32050d2 = {"Lcom/adapty/internal/data/serialization/CacheEntityTypeAdapterFactory$Companion;", "", "()V", "CACHED_AT", "", "VALUE", "VERSION", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    @Override // p000.InterfaceC12770qf2
    public <T> AbstractC12607pf2 create(C9696Ti0 gson, Rg2<T> type) {
        AbstractC10379bz0.m10865q(gson, "gson");
        AbstractC10379bz0.m10865q(type, "type");
        if (!CacheEntity.class.isAssignableFrom(type.getRawType())) {
            return null;
        }
        final AbstractC12607pf2 m7078h = gson.m7078h(this, type);
        final AbstractC12607pf2 m7077g = gson.m7077g(PB0.class);
        AbstractC12607pf2 nullSafe = new AbstractC12607pf2() { // from class: com.adapty.internal.data.serialization.CacheEntityTypeAdapterFactory$create$result$1
            /* JADX WARN: Type inference failed for: r8v7, types: [T, java.lang.Object] */
            @Override // p000.AbstractC12607pf2
            public T read(C12541pC0 in) {
                Object m34972o;
                Object m34972o2;
                AbstractC10379bz0.m10865q(in, "in");
                C11071gC0 m5557j = ((PB0) m7077g.read(in)).m5557j();
                try {
                    PB0 m29753t = m5557j.m29753t(CacheEntityTypeAdapterFactory.CACHED_AT);
                    m34972o = m29753t != null ? Long.valueOf(m29753t.mo5559l()) : null;
                } catch (Throwable th) {
                    m34972o = AbstractC13426uh0.m34972o(th);
                }
                if (m34972o instanceof C11411iI1) {
                    m34972o = null;
                }
                Long l = (Long) m34972o;
                try {
                    PB0 m29753t2 = m5557j.m29753t("version");
                    m34972o2 = m29753t2 != null ? Integer.valueOf(m29753t2.mo5555d()) : null;
                } catch (Throwable th2) {
                    m34972o2 = AbstractC13426uh0.m34972o(th2);
                }
                Integer num = (Integer) (m34972o2 instanceof C11411iI1 ? null : m34972o2);
                if (l == null) {
                    C11071gC0 c11071gC0 = new C11071gC0();
                    c11071gC0.m29749o("value", m5557j);
                    c11071gC0.m29750q(0L, CacheEntityTypeAdapterFactory.CACHED_AT);
                    c11071gC0.m29750q(1, "version");
                    m5557j = c11071gC0;
                } else if (num == null) {
                    m5557j.m29750q(1, "version");
                }
                return AbstractC12607pf2.this.fromJsonTree(m5557j);
            }

            @Override // p000.AbstractC12607pf2
            public void write(HC0 out, T value) {
                AbstractC10379bz0.m10865q(out, "out");
                AbstractC12607pf2.this.write(out, value);
            }
        }.nullSafe();
        AbstractC10379bz0.m10863o(nullSafe, "null cannot be cast to non-null type com.google.gson.TypeAdapter<T of com.adapty.internal.data.serialization.CacheEntityTypeAdapterFactory.create>");
        return nullSafe;
    }
}
