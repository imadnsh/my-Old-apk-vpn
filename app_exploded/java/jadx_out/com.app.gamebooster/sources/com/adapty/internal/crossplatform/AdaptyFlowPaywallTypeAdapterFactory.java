package com.adapty.internal.crossplatform;

import com.adapty.internal.data.cache.CacheKeysKt;
import com.adapty.models.AdaptyFlowPaywall;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC10379bz0;
import p000.AbstractC12607pf2;
import p000.C11071gC0;
import p000.C11886lC0;
import p000.C14167zB0;
import p000.HC0;
import p000.PB0;

@Metadata(m32049d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000 \u00132\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0013B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J5\u0010\u000b\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0006\u001a\u00020\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00020\u00072\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u0007H\u0016¢\u0006\u0004\b\u000b\u0010\fJ;\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u00022\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00020\u00072\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u0007H\u0016¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, m32050d2 = {"Lcom/adapty/internal/crossplatform/AdaptyFlowPaywallTypeAdapterFactory;", "Lcom/adapty/internal/crossplatform/BaseTypeAdapterFactory;", "Lcom/adapty/models/AdaptyFlowPaywall;", "<init>", "()V", "LpC0;", "in", "Lpf2;", "delegateAdapter", "LPB0;", "elementAdapter", "read", "(LpC0;Lpf2;Lpf2;)Lcom/adapty/models/AdaptyFlowPaywall;", "LHC0;", "out", "value", "LTi2;", "write", "(LHC0;Lcom/adapty/models/AdaptyFlowPaywall;Lpf2;Lpf2;)V", "Companion", "crossplatform_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class AdaptyFlowPaywallTypeAdapterFactory extends BaseTypeAdapterFactory<AdaptyFlowPaywall> {

    @Deprecated
    public static final String BASE_PLAN_ID = "base_plan_id";
    private static final Companion Companion = new Companion(null);

    @Deprecated
    public static final String IS_CONSUMABLE = "is_consumable";

    @Deprecated
    public static final String OFFER_ID = "offer_id";

    @Deprecated
    public static final String PRODUCTS = "products";

    @Deprecated
    public static final String TYPE = "type";

    @Metadata(m32049d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\t"}, m32050d2 = {"Lcom/adapty/internal/crossplatform/AdaptyFlowPaywallTypeAdapterFactory$Companion;", "", "()V", "BASE_PLAN_ID", "", "IS_CONSUMABLE", "OFFER_ID", CacheKeysKt.PRODUCTS, "TYPE", "crossplatform_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public AdaptyFlowPaywallTypeAdapterFactory() {
        super(AdaptyFlowPaywall.class);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0065 A[Catch: all -> 0x005c, TryCatch #0 {all -> 0x005c, blocks: (B:3:0x001f, B:5:0x0027, B:6:0x002d, B:8:0x0033, B:13:0x0045, B:15:0x004f, B:19:0x0057, B:20:0x005f, B:22:0x0065, B:26:0x006d, B:27:0x0073, B:29:0x0079, B:33:0x0081, B:35:0x0089, B:37:0x0092, B:38:0x0098, B:40:0x00a1, B:42:0x00a6, B:43:0x00a9), top: B:2:0x001f }] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0079 A[Catch: all -> 0x005c, TryCatch #0 {all -> 0x005c, blocks: (B:3:0x001f, B:5:0x0027, B:6:0x002d, B:8:0x0033, B:13:0x0045, B:15:0x004f, B:19:0x0057, B:20:0x005f, B:22:0x0065, B:26:0x006d, B:27:0x0073, B:29:0x0079, B:33:0x0081, B:35:0x0089, B:37:0x0092, B:38:0x0098, B:40:0x00a1, B:42:0x00a6, B:43:0x00a9), top: B:2:0x001f }] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0092 A[Catch: all -> 0x005c, TryCatch #0 {all -> 0x005c, blocks: (B:3:0x001f, B:5:0x0027, B:6:0x002d, B:8:0x0033, B:13:0x0045, B:15:0x004f, B:19:0x0057, B:20:0x005f, B:22:0x0065, B:26:0x006d, B:27:0x0073, B:29:0x0079, B:33:0x0081, B:35:0x0089, B:37:0x0092, B:38:0x0098, B:40:0x00a1, B:42:0x00a6, B:43:0x00a9), top: B:2:0x001f }] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00a1 A[Catch: all -> 0x005c, TryCatch #0 {all -> 0x005c, blocks: (B:3:0x001f, B:5:0x0027, B:6:0x002d, B:8:0x0033, B:13:0x0045, B:15:0x004f, B:19:0x0057, B:20:0x005f, B:22:0x0065, B:26:0x006d, B:27:0x0073, B:29:0x0079, B:33:0x0081, B:35:0x0089, B:37:0x0092, B:38:0x0098, B:40:0x00a1, B:42:0x00a6, B:43:0x00a9), top: B:2:0x001f }] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0097  */
    @Override // com.adapty.internal.crossplatform.BaseTypeAdapterFactory
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.adapty.models.AdaptyFlowPaywall read(p000.C12541pC0 r10, p000.AbstractC12607pf2 r11, p000.AbstractC12607pf2 r12) {
        /*
            r9 = this;
            java.lang.String r0 = "is_consumable"
            java.lang.String r1 = "offer_id"
            java.lang.String r2 = "base_plan_id"
            java.lang.String r3 = "in"
            p000.AbstractC10379bz0.m10865q(r10, r3)
            java.lang.String r3 = "delegateAdapter"
            p000.AbstractC10379bz0.m10865q(r11, r3)
            java.lang.String r3 = "elementAdapter"
            p000.AbstractC10379bz0.m10865q(r12, r3)
            java.lang.Object r10 = r12.read(r10)
            PB0 r10 = (p000.PB0) r10
            gC0 r10 = r10.m5557j()
            java.lang.String r12 = "products"
            zB0 r12 = r10.m29754u(r12)     // Catch: java.lang.Throwable -> L5c
            if (r12 == 0) goto Lb0
            java.util.ArrayList r12 = r12.f61712a     // Catch: java.lang.Throwable -> L5c
            java.util.Iterator r12 = r12.iterator()     // Catch: java.lang.Throwable -> L5c
        L2d:
            boolean r3 = r12.hasNext()     // Catch: java.lang.Throwable -> L5c
            if (r3 == 0) goto Lb0
            java.lang.Object r3 = r12.next()     // Catch: java.lang.Throwable -> L5c
            PB0 r3 = (p000.PB0) r3     // Catch: java.lang.Throwable -> L5c
            r3.getClass()     // Catch: java.lang.Throwable -> L5c
            boolean r4 = r3 instanceof p000.C11071gC0     // Catch: java.lang.Throwable -> L5c
            r5 = 0
            if (r4 == 0) goto L42
            goto L43
        L42:
            r3 = r5
        L43:
            if (r3 == 0) goto L2d
            gC0 r3 = r3.m5557j()     // Catch: java.lang.Throwable -> L5c
            PB0 r4 = r3.m29757x(r2)     // Catch: java.lang.Throwable -> L5c
            if (r4 == 0) goto L5e
            boolean r6 = r4 instanceof p000.C11886lC0     // Catch: java.lang.Throwable -> L5c
            if (r6 == 0) goto L54
            goto L55
        L54:
            r4 = r5
        L55:
            if (r4 == 0) goto L5e
            java.lang.String r4 = r4.mo5561n()     // Catch: java.lang.Throwable -> L5c
            goto L5f
        L5c:
            r12 = move-exception
            goto Lad
        L5e:
            r4 = r5
        L5f:
            PB0 r6 = r3.m29757x(r1)     // Catch: java.lang.Throwable -> L5c
            if (r6 == 0) goto L72
            boolean r7 = r6 instanceof p000.C11886lC0     // Catch: java.lang.Throwable -> L5c
            if (r7 == 0) goto L6a
            goto L6b
        L6a:
            r6 = r5
        L6b:
            if (r6 == 0) goto L72
            java.lang.String r6 = r6.mo5561n()     // Catch: java.lang.Throwable -> L5c
            goto L73
        L72:
            r6 = r5
        L73:
            PB0 r7 = r3.m29757x(r0)     // Catch: java.lang.Throwable -> L5c
            if (r7 == 0) goto L89
            boolean r8 = r7 instanceof p000.C11886lC0     // Catch: java.lang.Throwable -> L5c
            if (r8 == 0) goto L7e
            goto L7f
        L7e:
            r7 = r5
        L7f:
            if (r7 == 0) goto L89
            boolean r5 = r7.mo5554b()     // Catch: java.lang.Throwable -> L5c
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r5)     // Catch: java.lang.Throwable -> L5c
        L89:
            java.lang.String r7 = "type"
            gC0 r8 = new gC0     // Catch: java.lang.Throwable -> L5c
            r8.<init>()     // Catch: java.lang.Throwable -> L5c
            if (r5 == 0) goto L97
            boolean r5 = r5.booleanValue()     // Catch: java.lang.Throwable -> L5c
            goto L98
        L97:
            r5 = 0
        L98:
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r5)     // Catch: java.lang.Throwable -> L5c
            r8.m29751r(r0, r5)     // Catch: java.lang.Throwable -> L5c
            if (r4 == 0) goto La9
            r8.m29752s(r2, r4)     // Catch: java.lang.Throwable -> L5c
            if (r6 == 0) goto La9
            r8.m29752s(r1, r6)     // Catch: java.lang.Throwable -> L5c
        La9:
            r3.m29749o(r7, r8)     // Catch: java.lang.Throwable -> L5c
            goto L2d
        Lad:
            p000.AbstractC13426uh0.m34972o(r12)
        Lb0:
            java.lang.Object r10 = r11.fromJsonTree(r10)
            com.adapty.models.AdaptyFlowPaywall r10 = (com.adapty.models.AdaptyFlowPaywall) r10
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adapty.internal.crossplatform.AdaptyFlowPaywallTypeAdapterFactory.read(pC0, pf2, pf2):com.adapty.models.AdaptyFlowPaywall");
    }

    @Override // com.adapty.internal.crossplatform.BaseTypeAdapterFactory
    public void write(HC0 out, AdaptyFlowPaywall value, AbstractC12607pf2 delegateAdapter, AbstractC12607pf2 elementAdapter) {
        C11071gC0 m5557j;
        PB0 m29757x;
        String mo5561n;
        String mo5561n2;
        AbstractC10379bz0.m10865q(out, "out");
        AbstractC10379bz0.m10865q(value, "value");
        AbstractC10379bz0.m10865q(delegateAdapter, "delegateAdapter");
        AbstractC10379bz0.m10865q(elementAdapter, "elementAdapter");
        C11071gC0 m5557j2 = delegateAdapter.toJsonTree(value).m5557j();
        C14167zB0<PB0> m29754u = m5557j2.m29754u(PRODUCTS);
        if (m29754u != null) {
            for (PB0 pb0 : m29754u) {
                pb0.getClass();
                if (!(pb0 instanceof C11071gC0)) {
                    pb0 = null;
                }
                if (pb0 != null && (m29757x = (m5557j = pb0.m5557j()).m29757x("type")) != null) {
                    if (!(m29757x instanceof C11071gC0)) {
                        m29757x = null;
                    }
                    if (m29757x != null) {
                        C11071gC0 m5557j3 = m29757x.m5557j();
                        PB0 m29753t = m5557j3.m29753t(IS_CONSUMABLE);
                        if (m29753t != null) {
                            if (!(m29753t instanceof C11886lC0)) {
                                m29753t = null;
                            }
                            if (m29753t != null) {
                                m5557j.m29751r(IS_CONSUMABLE, Boolean.valueOf(m29753t.mo5554b()));
                            }
                        }
                        PB0 m29753t2 = m5557j3.m29753t(BASE_PLAN_ID);
                        if (m29753t2 != null) {
                            if (!(m29753t2 instanceof C11886lC0)) {
                                m29753t2 = null;
                            }
                            if (m29753t2 != null && (mo5561n2 = m29753t2.mo5561n()) != null) {
                                m5557j.m29752s(BASE_PLAN_ID, mo5561n2);
                            }
                        }
                        PB0 m29753t3 = m5557j3.m29753t(OFFER_ID);
                        if (m29753t3 != null) {
                            PB0 pb02 = m29753t3 instanceof C11886lC0 ? m29753t3 : null;
                            if (pb02 != null && (mo5561n = pb02.mo5561n()) != null) {
                                m5557j.m29752s(OFFER_ID, mo5561n);
                            }
                        }
                    }
                }
            }
        }
        elementAdapter.write(out, m5557j2);
    }
}
