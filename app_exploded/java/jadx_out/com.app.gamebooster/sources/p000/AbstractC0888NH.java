package p000;

import android.security.keystore.KeyGenParameterSpec;
import java.security.InvalidAlgorithmParameterException;
import javax.crypto.KeyGenerator;

/* renamed from: NH */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract class AbstractC0888NH {
    /* renamed from: a */
    public static KeyGenParameterSpec m4914a(KeyGenParameterSpec.Builder builder) {
        return builder.build();
    }

    /* renamed from: b */
    public static KeyGenParameterSpec.Builder m4915b(String str, int i) {
        return new KeyGenParameterSpec.Builder(str, i);
    }

    /* renamed from: c */
    public static void m4916c(KeyGenerator keyGenerator, KeyGenParameterSpec keyGenParameterSpec) throws InvalidAlgorithmParameterException {
        keyGenerator.init(keyGenParameterSpec);
    }

    /* renamed from: d */
    public static void m4917d(KeyGenParameterSpec.Builder builder) {
        builder.setBlockModes("CBC");
    }

    /* renamed from: e */
    public static void m4918e(KeyGenParameterSpec.Builder builder) {
        builder.setEncryptionPaddings("PKCS7Padding");
    }
}
