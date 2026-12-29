package p000;

import com.android.billingclient.api.BillingClient;
import com.safedk.android.internal.SafeDKWebAppInterface;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONObject;

/* renamed from: y22, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class C13980y22 extends FU1 {

    /* renamed from: y22$a */
    public static final class C8476a extends EI0 implements InterfaceC13254te0 {

        /* renamed from: i */
        public static final C8476a f60886i = new C8476a();

        public C8476a() {
            super(0);
        }

        @Override // p000.InterfaceC13254te0
        public final Object invoke() {
            return new C13817x22();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C13980y22(InterfaceC8790Co0 interfaceC8790Co0) {
        super(C8476a.f60886i, BillingClient.FeatureType.SUBSCRIPTIONS, interfaceC8790Co0);
        AbstractC10379bz0.m10865q(interfaceC8790Co0, "prefs");
    }

    @Override // p000.AbstractC10386c11
    /* renamed from: m */
    public final void mo10936m(String str, ArrayList arrayList) {
        if (!str.equals("HYDRATE")) {
            super.mo10936m(str, arrayList);
            return;
        }
        synchronized (arrayList) {
            try {
                Iterator it = arrayList.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    C13817x22 c13817x22 = (C13817x22) it.next();
                    if (c13817x22.getType() == L22.PUSH) {
                        C13817x22 c13817x222 = (C13817x22) m10930e(c13817x22.getId());
                        if (c13817x222 != null) {
                            c13817x22.m35644R(c13817x222.getSdk());
                            c13817x22.m35642O(c13817x222.getDeviceOS());
                            c13817x22.m35641N(c13817x222.getCarrier());
                            c13817x22.m35640L(c13817x222.getAppVersion());
                            c13817x22.m35645S(c13817x222.getStatus());
                            Q01.m5813B(c13817x22, "remoteDisabledReason", c13817x222.getRemoteDisabledReason(), null, 12);
                        }
                    }
                }
                super.mo10936m(str, arrayList);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p000.AbstractC10386c11
    /* renamed from: n */
    public final JSONObject mo10937n(Q01 q01, JSONObject jSONObject) {
        String optString = jSONObject.optString("type", "");
        AbstractC10379bz0.m10862n(optString);
        if (optString.length() != 0 && !optString.equals(L22.PUSH.toString())) {
            String optString2 = jSONObject.optString(SafeDKWebAppInterface.f40850j, "");
            AbstractC10379bz0.m10862n(optString2);
            if (optString2.length() > 0) {
                C9591Rj1.f13307a.getClass();
                if (!C9591Rj1.f13308b.m11017c(optString2)) {
                    jSONObject.put(SafeDKWebAppInterface.f40850j, C9591Rj1.m6470a(optString2));
                }
            }
        }
        return jSONObject;
    }
}
