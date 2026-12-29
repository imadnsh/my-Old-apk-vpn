package com.iab.omid.library.vungle.attestation;

import android.content.Context;
import com.amazon.privacypass.PrivacyPass;
import com.amazon.privacypass.VerificationContext;
import com.amazon.privacypass.callback.AttestAPICallback;
import com.iab.omid.library.vungle.utils.C3264d;
import com.safedk.android.analytics.brandsafety.creatives.discoveries.AbstractC5606d;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.Collections;
import java.util.List;

/* renamed from: com.iab.omid.library.vungle.attestation.i */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public class C3229i implements InterfaceC3222b {

    /* renamed from: a */
    private final Context f27795a;

    /* renamed from: b */
    private final C3230j f27796b;

    public C3229i(Context context) {
        if (context == null) {
            throw new IllegalArgumentException("Application context cannot be null");
        }
        this.f27795a = context;
        this.f27796b = C3230j.m17193a(context);
    }

    @Override // com.iab.omid.library.vungle.attestation.InterfaceC3222b
    /* renamed from: a */
    public EnumC3228h mo17176a() {
        return EnumC3228h.NATIVE;
    }

    @Override // com.iab.omid.library.vungle.attestation.InterfaceC3222b
    /* renamed from: b */
    public String mo17178b() {
        return "FireTVFOSDAT";
    }

    @Override // com.iab.omid.library.vungle.attestation.InterfaceC3222b
    /* renamed from: c */
    public List<String> mo17179c() {
        return Collections.singletonList("1.0");
    }

    /* renamed from: a */
    private String m17191a(String str) {
        return (str == null || str.trim().isEmpty()) ? "1.0" : str;
    }

    /* renamed from: b */
    private boolean m17192b(String str) {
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

    @Override // com.iab.omid.library.vungle.attestation.InterfaceC3222b
    /* renamed from: a */
    public void mo17177a(C3221a c3221a) {
        String str;
        String str2;
        if (!this.f27796b.m17195b()) {
            str = "Attestation failed: Full attestation capability not available";
        } else if (c3221a == null) {
            str = "Attestation failed: AttestationArgs is null";
        } else if (c3221a.m17175a() == null) {
            str = "Attestation failed: attestationData is null";
        } else {
            String str3 = c3221a.m17175a().get("verifierurl");
            String m17191a = m17191a(c3221a.m17175a().get("version"));
            if (str3 == null || str3.trim().isEmpty()) {
                str = "Attestation failed: verifier URL is null or empty";
            } else {
                if (m17192b(str3)) {
                    C3264d.m17390a("Starting FireTV's FOS device attestation with verifier URL: ".concat(str3));
                    try {
                        if (this.f27795a == null) {
                            C3264d.m17392b("Attestation failed: application context is null");
                            return;
                        } else {
                            PrivacyPass.getInstance(this.f27795a).attest(new VerificationContext(Collections.singletonList(str3)), (AttestAPICallback) null, m17191a);
                            return;
                        }
                    } catch (IllegalArgumentException e) {
                        e = e;
                        str2 = "Attestation failed: Invalid input parameters";
                        C3264d.m17391a(str2, e);
                        return;
                    } catch (Exception e2) {
                        e = e2;
                        str2 = "Attestation failed: unexpected error";
                        C3264d.m17391a(str2, e);
                        return;
                    }
                }
                str = "Attestation failed: invalid verifier URL format: ".concat(str3);
            }
        }
        C3264d.m17392b(str);
    }
}
