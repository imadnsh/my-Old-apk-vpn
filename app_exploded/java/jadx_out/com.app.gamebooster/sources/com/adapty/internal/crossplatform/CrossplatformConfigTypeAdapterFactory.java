package com.adapty.internal.crossplatform;

import com.adapty.internal.p006di.Dependencies;
import com.google.android.gms.ads.RequestConfiguration;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.Pair;
import p000.AbstractC10379bz0;
import p000.AbstractC12607pf2;
import p000.AbstractC13814x12;
import p000.AbstractC8207tz;
import p000.C11071gC0;
import p000.C11886lC0;
import p000.C12541pC0;
import p000.C9696Ti0;
import p000.HC0;
import p000.InterfaceC12770qf2;
import p000.PB0;
import p000.Rg2;

@Metadata(m32049d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J3\u0010\f\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u000b\"\u0004\b\u0000\u0010\u00062\u0006\u0010\b\u001a\u00020\u00072\f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\tH\u0016¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000e¨\u0006\u000f"}, m32050d2 = {"Lcom/adapty/internal/crossplatform/CrossplatformConfigTypeAdapterFactory;", "Lqf2;", "", "hasAdaptyUi", "<init>", "(Z)V", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "LTi0;", "gson", "LRg2;", "type", "Lpf2;", "create", "(LTi0;LRg2;)Lpf2;", "Z", "crossplatform_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class CrossplatformConfigTypeAdapterFactory implements InterfaceC12770qf2 {
    private final boolean hasAdaptyUi;

    public CrossplatformConfigTypeAdapterFactory(boolean z) {
        this.hasAdaptyUi = z;
    }

    @Override // p000.InterfaceC12770qf2
    public <T> AbstractC12607pf2 create(final C9696Ti0 gson, Rg2<T> type) {
        AbstractC10379bz0.m10865q(gson, "gson");
        AbstractC10379bz0.m10865q(type, "type");
        if (!CrossplatformConfig.class.isAssignableFrom(type.getRawType())) {
            return null;
        }
        final AbstractC12607pf2 m7078h = gson.m7078h(this, Rg2.get(CrossplatformConfig.class));
        final AbstractC12607pf2 m7077g = gson.m7077g(PB0.class);
        AbstractC12607pf2 nullSafe = new AbstractC12607pf2() { // from class: com.adapty.internal.crossplatform.CrossplatformConfigTypeAdapterFactory$create$result$1
            @Override // p000.AbstractC12607pf2
            public CrossplatformConfig read(C12541pC0 in) {
                boolean z;
                AbstractC10379bz0.m10865q(in, "in");
                C11071gC0 m5557j = ((PB0) m7077g.read(in)).m5557j();
                C11071gC0 c11071gC0 = new C11071gC0();
                m5557j.m29749o("base_config", c11071gC0);
                Pair<String, PB0> removeNode = UtilsKt.removeNode(m5557j, "api_key");
                if (removeNode.f51158b == null) {
                    removeNode = null;
                }
                if (removeNode == null) {
                    return null;
                }
                UtilsKt.addNodeIfNotEmpty(c11071gC0, removeNode);
                String mo5561n = ((PB0) removeNode.f51158b).mo5561n();
                AbstractC10379bz0.m10864p(mo5561n, "apiKeyNode.second.asString");
                String str = (String) AbstractC8207tz.m34798T0(0, AbstractC13814x12.m35612X0(mo5561n, new String[]{"."}, 6));
                if (str == null) {
                    str = "";
                }
                UtilsKt.addNodeIfNotEmpty(c11071gC0, new Pair("api_key_prefix", new C11886lC0(str)));
                UtilsKt.moveNodeIfExists(m5557j, c11071gC0, "customer_user_id");
                Boolean bool = Boolean.FALSE;
                UtilsKt.moveNode(m5557j, c11071gC0, Dependencies.OBSERVER_MODE, new C11886lC0(bool));
                UtilsKt.moveNode(m5557j, c11071gC0, "ip_address_collection_disabled", new C11886lC0(bool));
                PB0 pb0 = (PB0) UtilsKt.removeNode(m5557j, "customer_identity_parameters").f51158b;
                if (pb0 instanceof C11071gC0) {
                    UtilsKt.addNodeIfNotEmpty(c11071gC0, Pair.m32056a(UtilsKt.removeNode((C11071gC0) pb0, "obfuscated_account_id"), "gp_obfuscated_account_id"));
                }
                UtilsKt.addNode(c11071gC0, Pair.m32056a(UtilsKt.removeNode(m5557j, "google_adid_collection_disabled"), "ad_id_collection_disabled"), new C11886lC0(bool));
                UtilsKt.addNode(c11071gC0, Pair.m32056a(UtilsKt.removeNode(m5557j, "google_enable_pending_prepaid_plans"), "enable_pending_prepaid_plans"), new C11886lC0(bool));
                UtilsKt.addNode(c11071gC0, Pair.m32056a(UtilsKt.removeNode(m5557j, "google_local_access_level_allowed"), "allow_local_p_a_l"), new C11886lC0(bool));
                UtilsKt.moveNode(m5557j, c11071gC0, "server_cluster", new C11886lC0(com.unity3d.ads.BuildConfig.FLAVOR));
                z = this.hasAdaptyUi;
                if (z) {
                    return (CrossplatformConfig) gson.m7078h(this, Rg2.get(CrossplatformConfigWithUi.class)).fromJsonTree(m5557j);
                }
                m5557j.m29757x("media_cache");
                return (CrossplatformConfig) AbstractC12607pf2.this.fromJsonTree(m5557j);
            }

            @Override // p000.AbstractC12607pf2
            public void write(HC0 out, CrossplatformConfig value) {
                AbstractC10379bz0.m10865q(out, "out");
                AbstractC10379bz0.m10865q(value, "value");
                AbstractC12607pf2.this.write(out, value);
            }
        }.nullSafe();
        AbstractC10379bz0.m10863o(nullSafe, "null cannot be cast to non-null type com.google.gson.TypeAdapter<T of com.adapty.internal.crossplatform.CrossplatformConfigTypeAdapterFactory.create>");
        return nullSafe;
    }
}
