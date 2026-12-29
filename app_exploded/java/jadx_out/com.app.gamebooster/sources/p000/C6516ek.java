package p000;

import android.hardware.biometrics.BiometricPrompt;
import android.hardware.biometrics.BiometricPrompt$AuthenticationCallback;
import android.os.Build;
import android.security.identity.IdentityCredential;
import java.lang.ref.WeakReference;
import java.security.Signature;
import javax.crypto.Cipher;
import javax.crypto.Mac;

/* renamed from: ek */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C6516ek extends BiometricPrompt$AuthenticationCallback {

    /* renamed from: a */
    public final /* synthetic */ AbstractC6713hk f44362a;

    public C6516ek(AbstractC6713hk abstractC6713hk) {
        this.f44362a = abstractC6713hk;
    }

    public void onAuthenticationError(int i, CharSequence charSequence) {
        this.f44362a.mo30116a(i, charSequence);
    }

    public void onAuthenticationFailed() {
        WeakReference weakReference = ((C7764no) this.f44362a).f53455a;
        if (weakReference.get() == null || !((C7914po) weakReference.get()).f55092k) {
            return;
        }
        C7914po c7914po = (C7914po) weakReference.get();
        if (c7914po.f55099r == null) {
            c7914po.f55099r = new C13330u31();
        }
        C7914po.m33427f(c7914po.f55099r, Boolean.TRUE);
    }

    public void onAuthenticationHelp(int i, CharSequence charSequence) {
    }

    public void onAuthenticationSucceeded(BiometricPrompt.AuthenticationResult authenticationResult) {
        BiometricPrompt.CryptoObject cryptoObject;
        IdentityCredential m5579b;
        C1320Ts c1320Ts = null;
        if (authenticationResult != null && (cryptoObject = authenticationResult.getCryptoObject()) != null) {
            Cipher m5188d = AbstractC0953OH.m5188d(cryptoObject);
            if (m5188d != null) {
                c1320Ts = new C1320Ts(m5188d);
            } else {
                Signature m5190f = AbstractC0953OH.m5190f(cryptoObject);
                if (m5190f != null) {
                    c1320Ts = new C1320Ts(m5190f);
                } else {
                    Mac m5189e = AbstractC0953OH.m5189e(cryptoObject);
                    if (m5189e != null) {
                        c1320Ts = new C1320Ts(m5189e);
                    } else if (Build.VERSION.SDK_INT >= 30 && (m5579b = AbstractC1019PH.m5579b(cryptoObject)) != null) {
                        c1320Ts = new C1320Ts(m5579b);
                    }
                }
            }
        }
        int i = Build.VERSION.SDK_INT;
        int i2 = -1;
        if (i >= 30) {
            if (authenticationResult != null) {
                i2 = AbstractC6648gk.m29828a(authenticationResult);
            }
        } else if (i != 29) {
            i2 = 2;
        }
        this.f44362a.mo30117b(new C7493jo(c1320Ts, i2));
    }
}
