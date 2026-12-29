package com.adapty.internal.data.serialization;

import com.adapty.errors.AdaptyError;
import com.adapty.errors.AdaptyErrorCode;
import com.adapty.internal.data.models.RemoteConfigDto;
import com.vungle.ads.internal.protos.Sdk;
import java.lang.reflect.Type;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC10379bz0;
import p000.AbstractC13019s81;
import p000.AbstractC13426uh0;
import p000.AbstractC8323vk;
import p000.C11071gC0;
import p000.C11411iI1;
import p000.C11574jI1;
import p000.C13157t00;
import p000.GU1;
import p000.LB0;
import p000.MB0;
import p000.PB0;
import p000.U51;

@Metadata(m32049d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0000\u0018\u0000 \u00132\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0013B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J)\u0010\u000b\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fR#\u0010\u0012\u001a\n \r*\u0004\u0018\u00010\u00070\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0014"}, m32050d2 = {"Lcom/adapty/internal/data/serialization/RemoteConfigDtoDeserializer;", "LMB0;", "Lcom/adapty/internal/data/models/RemoteConfigDto;", "<init>", "()V", "LPB0;", "jsonElement", "Ljava/lang/reflect/Type;", "type", "LLB0;", "context", "deserialize", "(LPB0;Ljava/lang/reflect/Type;LLB0;)Lcom/adapty/internal/data/models/RemoteConfigDto;", "kotlin.jvm.PlatformType", "dataMapType$delegate", "Lkotlin/Lazy;", "getDataMapType", "()Ljava/lang/reflect/Type;", "dataMapType", "Companion", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class RemoteConfigDtoDeserializer implements MB0 {
    private static final Companion Companion = new Companion(null);

    @Deprecated
    public static final String DATA = "data";

    @Deprecated
    public static final String LANG = "lang";

    /* renamed from: dataMapType$delegate, reason: from kotlin metadata */
    private final Lazy dataMapType = AbstractC13019s81.m34078U(RemoteConfigDtoDeserializer$dataMapType$2.INSTANCE);

    @Metadata(m32049d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, m32050d2 = {"Lcom/adapty/internal/data/serialization/RemoteConfigDtoDeserializer$Companion;", "", "()V", "DATA", "", "LANG", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    private final Type getDataMapType() {
        return (Type) this.dataMapType.getValue();
    }

    @Override // p000.MB0
    public RemoteConfigDto deserialize(PB0 jsonElement, Type type, LB0 context) {
        Object m34972o;
        Object m34972o2;
        Object m34972o3;
        Object m34972o4;
        AbstractC10379bz0.m10865q(jsonElement, "jsonElement");
        AbstractC10379bz0.m10865q(type, "type");
        AbstractC10379bz0.m10865q(context, "context");
        if (jsonElement instanceof C11071gC0) {
            try {
                m34972o = ((C11071gC0) jsonElement).m29756w("lang").mo5561n();
            } catch (Throwable th) {
                m34972o = AbstractC13426uh0.m34972o(th);
            }
            if (m34972o instanceof C11411iI1) {
                m34972o = null;
            }
            String str = (String) m34972o;
            if (str == null) {
                throw new AdaptyError(null, "lang in RemoteConfig should not be null", AdaptyErrorCode.DECODING_FAILED, 1, null);
            }
            try {
                m34972o2 = ((C11071gC0) jsonElement).m29753t("data");
            } catch (Throwable th2) {
                m34972o2 = AbstractC13426uh0.m34972o(th2);
            }
            if (m34972o2 instanceof C11411iI1) {
                m34972o2 = null;
            }
            PB0 pb0 = (PB0) m34972o2;
            if (pb0 != null) {
                try {
                    m34972o3 = pb0.mo5561n();
                } catch (Throwable th3) {
                    m34972o3 = AbstractC13426uh0.m34972o(th3);
                }
                String str2 = (String) (m34972o3 instanceof C11411iI1 ? null : m34972o3);
                if (str2 == null) {
                    throw new AdaptyError(null, "data in RemoteConfig should not be null", AdaptyErrorCode.DECODING_FAILED, 1, null);
                }
                try {
                    m34972o4 = (Map) ((GU1) context).m2632b(U51.m7233F(str2), getDataMapType());
                    if (m34972o4 == null) {
                        m34972o4 = C13157t00.f57499a;
                    }
                } catch (Throwable th4) {
                    m34972o4 = AbstractC13426uh0.m34972o(th4);
                }
                Throwable m31478a = C11574jI1.m31478a(m34972o4);
                if (m31478a == null) {
                    return new RemoteConfigDto(str, str2, (Map) m34972o4);
                }
                throw new AdaptyError(m31478a, AbstractC8323vk.m35202m("Couldn't parse data string in RemoteConfig: ", m31478a.getLocalizedMessage()), AdaptyErrorCode.DECODING_FAILED);
            }
        }
        return null;
    }
}
