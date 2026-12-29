package com.adapty.internal.data.serialization.extractors;

import com.vungle.ads.internal.protos.Sdk;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC10379bz0;
import p000.AbstractC13426uh0;
import p000.C11071gC0;
import p000.C11411iI1;
import p000.C11886lC0;
import p000.C14167zB0;
import p000.PB0;

@Metadata(m32049d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000 \b2\u00020\u0001:\u0001\bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\t"}, m32050d2 = {"Lcom/adapty/internal/data/serialization/extractors/ProductPALMappingsExtractor;", "Lcom/adapty/internal/data/serialization/extractors/ResponseDataExtractor;", "<init>", "()V", "LPB0;", "jsonElement", "extract", "(LPB0;)LPB0;", "Companion", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class ProductPALMappingsExtractor implements ResponseDataExtractor {
    private static final Companion Companion = new Companion(null);

    @Deprecated
    public static final String accessLevelIdKey = "access_level_id";

    @Deprecated
    public static final String dataKey = "data";

    @Deprecated
    public static final String itemsKey = "items";

    @Deprecated
    public static final String productTypeKey = "product_type";

    @Deprecated
    public static final String vendorProductIdKey = "vendor_product_id";

    @Metadata(m32049d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\t"}, m32050d2 = {"Lcom/adapty/internal/data/serialization/extractors/ProductPALMappingsExtractor$Companion;", "", "()V", "accessLevelIdKey", "", "dataKey", "itemsKey", "productTypeKey", "vendorProductIdKey", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    @Override // com.adapty.internal.data.serialization.extractors.ResponseDataExtractor
    public PB0 extract(PB0 jsonElement) {
        Object m34972o;
        Object m34972o2;
        AbstractC10379bz0.m10865q(jsonElement, "jsonElement");
        try {
            m34972o = jsonElement.m5557j();
        } catch (Throwable th) {
            m34972o = AbstractC13426uh0.m34972o(th);
        }
        if (m34972o instanceof C11411iI1) {
            m34972o = null;
        }
        C11071gC0 c11071gC0 = (C11071gC0) m34972o;
        if (c11071gC0 != null) {
            if (c11071gC0.f45433a.containsKey("items")) {
                return c11071gC0;
            }
            try {
                m34972o2 = c11071gC0.m29754u("data");
            } catch (Throwable th2) {
                m34972o2 = AbstractC13426uh0.m34972o(th2);
            }
            if (m34972o2 instanceof C11411iI1) {
                m34972o2 = null;
            }
            C14167zB0 c14167zB0 = (C14167zB0) m34972o2;
            if (c14167zB0 != null) {
                C11071gC0 c11071gC02 = new C11071gC0();
                Iterator it = c14167zB0.f61712a.iterator();
                while (it.hasNext()) {
                    try {
                        C11071gC0 m5557j = ((PB0) it.next()).m5557j();
                        C11886lC0 m29756w = m5557j.m29756w(vendorProductIdKey);
                        C11886lC0 m29756w2 = m5557j.m29756w(productTypeKey);
                        C11886lC0 m29756w3 = m5557j.m29756w(accessLevelIdKey);
                        String mo5561n = m29756w.mo5561n();
                        C11071gC0 c11071gC03 = new C11071gC0();
                        c11071gC03.m29749o(productTypeKey, m29756w2);
                        c11071gC03.m29749o(accessLevelIdKey, m29756w3);
                        c11071gC02.m29749o(mo5561n, c11071gC03);
                    } catch (Throwable th3) {
                        AbstractC13426uh0.m34972o(th3);
                    }
                }
                if (c11071gC02.f45433a.f13083d == 0) {
                    return null;
                }
                C11071gC0 c11071gC04 = new C11071gC0();
                c11071gC04.m29749o("items", c11071gC02);
                return c11071gC04;
            }
        }
        return null;
    }
}
