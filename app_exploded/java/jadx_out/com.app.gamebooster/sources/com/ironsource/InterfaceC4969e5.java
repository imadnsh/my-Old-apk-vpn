package com.ironsource;

import com.ironsource.C5126m4;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.util.Map;
import kotlin.Pair;
import org.json.JSONObject;
import p000.AbstractC10379bz0;
import p000.AbstractC10949fW0;

/* renamed from: com.ironsource.e5 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public interface InterfaceC4969e5 {

    /* renamed from: com.ironsource.e5$a */
    public static final class a {

        /* renamed from: a */
        private final Map<String, Object> f34923a;

        public a(String str) {
            AbstractC10379bz0.m10865q(str, "providerName");
            this.f34923a = AbstractC10949fW0.m29439l0(new Pair(IronSourceConstants.EVENTS_PROVIDER, str), new Pair(IronSourceConstants.EVENTS_DEMAND_ONLY, 1));
        }

        /* renamed from: a */
        public final void m21571a(String str, Object obj) {
            AbstractC10379bz0.m10865q(str, "key");
            AbstractC10379bz0.m10865q(obj, "value");
            this.f34923a.put(str, obj);
        }

        /* renamed from: a */
        public final Map<String, Object> m21570a() {
            return AbstractC10949fW0.m29450w0(this.f34923a);
        }
    }

    /* renamed from: a */
    void mo21568a(EnumC3544O5 enumC3544O5, EnumC3732Ye enumC3732Ye);

    /* renamed from: a */
    void mo21569a(EnumC3544O5 enumC3544O5, String str);

    /* renamed from: com.ironsource.e5$b */
    public static final class b implements InterfaceC4969e5 {

        /* renamed from: a */
        private final InterfaceC3599R7 f34924a;

        /* renamed from: b */
        private final a f34925b;

        public b(InterfaceC3599R7 interfaceC3599R7, a aVar) {
            AbstractC10379bz0.m10865q(interfaceC3599R7, "eventManager");
            AbstractC10379bz0.m10865q(aVar, "eventBaseData");
            this.f34924a = interfaceC3599R7;
            this.f34925b = aVar;
        }

        @Override // com.ironsource.InterfaceC4969e5
        /* renamed from: a */
        public void mo21569a(EnumC3544O5 enumC3544O5, String str) {
            AbstractC10379bz0.m10865q(enumC3544O5, C5126m4.i.f35978m0);
            AbstractC10379bz0.m10865q(str, "instanceId");
            Map<String, Object> m21570a = this.f34925b.m21570a();
            m21570a.put("spId", str);
            this.f34924a.mo17760a(new C3526N5(enumC3544O5, new JSONObject(AbstractC10949fW0.m29448u0(m21570a))));
        }

        @Override // com.ironsource.InterfaceC4969e5
        /* renamed from: a */
        public void mo21568a(EnumC3544O5 enumC3544O5, EnumC3732Ye enumC3732Ye) {
            AbstractC10379bz0.m10865q(enumC3544O5, C5126m4.i.f35978m0);
            Map<String, Object> m21570a = this.f34925b.m21570a();
            if (enumC3732Ye != null) {
                m21570a.put(IronSourceConstants.EVENTS_EXT1, enumC3732Ye.toString());
            }
            this.f34924a.mo17760a(new C3526N5(enumC3544O5, new JSONObject(AbstractC10949fW0.m29448u0(m21570a))));
        }
    }
}
