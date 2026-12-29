package p000;

import android.hardware.biometrics.BiometricPrompt;
import java.security.Signature;
import javax.crypto.Cipher;
import javax.crypto.Mac;

/* renamed from: OH */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public abstract class AbstractC0953OH {
    /* renamed from: a */
    public static BiometricPrompt.CryptoObject m5185a(Signature signature) {
        return new BiometricPrompt.CryptoObject(signature);
    }

    /* renamed from: b */
    public static BiometricPrompt.CryptoObject m5186b(Cipher cipher) {
        return new BiometricPrompt.CryptoObject(cipher);
    }

    /* renamed from: c */
    public static BiometricPrompt.CryptoObject m5187c(Mac mac) {
        return new BiometricPrompt.CryptoObject(mac);
    }

    /* renamed from: d */
    public static Cipher m5188d(BiometricPrompt.CryptoObject cryptoObject) {
        return cryptoObject.getCipher();
    }

    /* renamed from: e */
    public static Mac m5189e(BiometricPrompt.CryptoObject cryptoObject) {
        return cryptoObject.getMac();
    }

    /* renamed from: f */
    public static Signature m5190f(BiometricPrompt.CryptoObject cryptoObject) {
        return cryptoObject.getSignature();
    }
}
