package com.vungle.ads.fpd;

import com.adapty.internal.data.models.AnalyticsEvent;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.Map;
import kotlin.Metadata;
import kotlinx.serialization.UnknownFieldException;
import p000.AQ1;
import p000.AbstractC10379bz0;
import p000.AbstractC11188gw2;
import p000.C13488v12;
import p000.C8726Bj0;
import p000.C9009Gp1;
import p000.I00;
import p000.InterfaceC0415GM;
import p000.InterfaceC14014yF0;
import p000.InterfaceC7519kC;
import p000.InterfaceC7592lC;
import p000.InterfaceC7607lR;
import p000.InterfaceC9798Vf0;

@Metadata(m32049d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u001a\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0003HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0018\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ \u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0014\u001a\u00020\u00118VXÖ\u0005¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, m32050d2 = {"com/vungle/ads/fpd/FirstPartyData.$serializer", "LVf0;", "Lcom/vungle/ads/fpd/FirstPartyData;", "", "LyF0;", "childSerializers", "()[LyF0;", "LGM;", "decoder", "deserialize", "(LGM;)Lcom/vungle/ads/fpd/FirstPartyData;", "LI00;", "encoder", "value", "LTi2;", "serialize", "(LI00;Lcom/vungle/ads/fpd/FirstPartyData;)V", "LAQ1;", "getDescriptor", "()LAQ1;", "descriptor", "vungle-ads_release"}, m32051k = 1, m32052mv = {1, 7, 1})
@InterfaceC7607lR
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class FirstPartyData$$serializer implements InterfaceC9798Vf0 {
    public static final FirstPartyData$$serializer INSTANCE;
    public static final /* synthetic */ AQ1 descriptor;

    static {
        FirstPartyData$$serializer firstPartyData$$serializer = new FirstPartyData$$serializer();
        INSTANCE = firstPartyData$$serializer;
        C9009Gp1 c9009Gp1 = new C9009Gp1("com.vungle.ads.fpd.FirstPartyData", firstPartyData$$serializer, 6);
        c9009Gp1.m2796k("model_version", true);
        c9009Gp1.m2796k("session_context", true);
        c9009Gp1.m2796k("demographic", true);
        c9009Gp1.m2796k(FirebaseAnalytics.Param.LOCATION, true);
        c9009Gp1.m2796k("revenue", true);
        c9009Gp1.m2796k(AnalyticsEvent.CUSTOM_DATA, true);
        descriptor = c9009Gp1;
    }

    @Override // p000.InterfaceC9798Vf0
    public InterfaceC14014yF0[] childSerializers() {
        C13488v12 c13488v12 = C13488v12.f58779a;
        return new InterfaceC14014yF0[]{c13488v12, AbstractC10379bz0.m10824G(SessionContext$$serializer.INSTANCE), AbstractC10379bz0.m10824G(Demographic$$serializer.INSTANCE), AbstractC10379bz0.m10824G(Location$$serializer.INSTANCE), AbstractC10379bz0.m10824G(Revenue$$serializer.INSTANCE), AbstractC10379bz0.m10824G(new C8726Bj0(c13488v12, c13488v12, 1))};
    }

    @Override // p000.InterfaceC14014yF0
    public FirstPartyData deserialize(InterfaceC0415GM decoder) {
        AbstractC10379bz0.m10865q(decoder, "decoder");
        AQ1 descriptor2 = getDescriptor();
        InterfaceC7519kC mo2187c = decoder.mo2187c(descriptor2);
        Object obj = null;
        boolean z = true;
        int i = 0;
        Object obj2 = null;
        Object obj3 = null;
        String str = null;
        Object obj4 = null;
        Object obj5 = null;
        while (z) {
            int mo4084x = mo2187c.mo4084x(descriptor2);
            switch (mo4084x) {
                case -1:
                    z = false;
                    break;
                case 0:
                    str = mo2187c.mo2194i(descriptor2, 0);
                    i |= 1;
                    break;
                case 1:
                    obj = mo2187c.mo2199o(descriptor2, 1, SessionContext$$serializer.INSTANCE, obj);
                    i |= 2;
                    break;
                case 2:
                    obj2 = mo2187c.mo2199o(descriptor2, 2, Demographic$$serializer.INSTANCE, obj2);
                    i |= 4;
                    break;
                case 3:
                    obj3 = mo2187c.mo2199o(descriptor2, 3, Location$$serializer.INSTANCE, obj3);
                    i |= 8;
                    break;
                case 4:
                    obj4 = mo2187c.mo2199o(descriptor2, 4, Revenue$$serializer.INSTANCE, obj4);
                    i |= 16;
                    break;
                case 5:
                    C13488v12 c13488v12 = C13488v12.f58779a;
                    obj5 = mo2187c.mo2199o(descriptor2, 5, new C8726Bj0(c13488v12, c13488v12, 1), obj5);
                    i |= 32;
                    break;
                default:
                    throw new UnknownFieldException(mo4084x);
            }
        }
        mo2187c.mo2186b(descriptor2);
        return new FirstPartyData(i, str, (SessionContext) obj, (Demographic) obj2, (Location) obj3, (Revenue) obj4, (Map) obj5, null);
    }

    @Override // p000.InterfaceC14014yF0
    public AQ1 getDescriptor() {
        return descriptor;
    }

    @Override // p000.InterfaceC14014yF0
    public void serialize(I00 encoder, FirstPartyData value) {
        AbstractC10379bz0.m10865q(encoder, "encoder");
        AbstractC10379bz0.m10865q(value, "value");
        AQ1 descriptor2 = getDescriptor();
        InterfaceC7592lC mo3397c = encoder.mo3397c(descriptor2);
        FirstPartyData.write$Self(value, mo3397c, descriptor2);
        mo3397c.mo3508b(descriptor2);
    }

    @Override // p000.InterfaceC9798Vf0
    public InterfaceC14014yF0[] typeParametersSerializers() {
        return AbstractC11188gw2.f45938b;
    }
}
