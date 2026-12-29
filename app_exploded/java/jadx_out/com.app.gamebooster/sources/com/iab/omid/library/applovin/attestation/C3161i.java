package com.iab.omid.library.applovin.attestation;

import android.content.Context;
import com.amazon.privacypass.PrivacyPass;
import com.amazon.privacypass.VerificationContext;
import com.amazon.privacypass.callback.AttestAPICallback;
import com.iab.omid.library.applovin.utils.C3194d;
import com.safedk.android.analytics.brandsafety.creatives.discoveries.AbstractC5606d;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.Collections;
import java.util.List;

/* renamed from: com.iab.omid.library.applovin.attestation.i */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public class C3161i implements InterfaceC3154b {

    /* renamed from: a */
    private final Context f27627a;

    /* renamed from: b */
    private final C3162j f27628b;

    public C3161i(Context context) {
        if (context == null) {
            throw new IllegalArgumentException("Application context cannot be null");
        }
        this.f27627a = context;
        this.f27628b = C3162j.m16881a(context);
    }

    @Override // com.iab.omid.library.applovin.attestation.InterfaceC3154b
    /* renamed from: a */
    public String mo16864a() {
        return "FireTVFOSDAT";
    }

    @Override // com.iab.omid.library.applovin.attestation.InterfaceC3154b
    /* renamed from: b */
    public EnumC3160h mo16866b() {
        return EnumC3160h.NATIVE;
    }

    @Override // com.iab.omid.library.applovin.attestation.InterfaceC3154b
    /* renamed from: c */
    public List<String> mo16867c() {
        return Collections.singletonList("1.0");
    }

    /* renamed from: a */
    private String m16879a(String str) {
        return (str == null || str.trim().isEmpty()) ? "1.0" : str;
    }

    /* renamed from: b */
    private boolean m16880b(String str) {
        try {
            new URL(str);
            if (str.startsWith(AbstractC5606d.f39678u)) {
                return true;
            }
            return str.startsWith(AbstractC5606d.f39679v);
        } catch (MalformedURLException unused) {
            return false;
        }
    }

    @Override // com.iab.omid.library.applovin.attestation.InterfaceC3154b
    /* renamed from: a */
    public void mo16865a(C3153a c3153a) {
        String str;
        String str2;
        if (!this.f27628b.m16883b()) {
            str = "Attestation failed: Full attestation capability not available";
        } else if (c3153a == null) {
            str = "Attestation failed: AttestationArgs is null";
        } else if (c3153a.m16863a() == null) {
            str = "Attestation failed: attestationData is null";
        } else {
            String str3 = c3153a.m16863a().get("verifierurl");
            String m16879a = m16879a(c3153a.m16863a().get("version"));
            if (str3 == null || str3.trim().isEmpty()) {
                str = "Attestation failed: verifier URL is null or empty";
            } else {
                if (m16880b(str3)) {
                    C3194d.m17065a("Starting FireTV's FOS device attestation with verifier URL: ".concat(str3));
                    try {
                        if (this.f27627a == null) {
                            C3194d.m17067b("Attestation failed: application context is null");
                            return;
                        } else {
                            PrivacyPass.getInstance(this.f27627a).attest(new VerificationContext(Collections.singletonList(str3)), (AttestAPICallback) null, m16879a);
                            return;
                        }
                    } catch (IllegalArgumentException e) {
                        e = e;
                        str2 = "Attestation failed: Invalid input parameters";
                        C3194d.m17066a(str2, e);
                        return;
                    } catch (Exception e2) {
                        e = e2;
                        str2 = "Attestation failed: unexpected error";
                        C3194d.m17066a(str2, e);
                        return;
                    }
                }
                str = "Attestation failed: invalid verifier URL format: ".concat(str3);
            }
        }
        C3194d.m17067b(str);
    }
}
