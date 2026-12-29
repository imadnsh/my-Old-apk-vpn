package com.adjust.sdk.sig;

import android.content.Context;
import android.security.keystore.KeyGenParameterSpec;
import java.security.KeyStore;
import javax.crypto.KeyGenerator;
import javax.crypto.Mac;

/* renamed from: com.adjust.sdk.sig.t1 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C2459t1 implements InterfaceC2381d1 {
    /* renamed from: a */
    public final void m11422a(Context context) {
        KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
        keyStore.load(null);
        keyStore.deleteEntry("key2");
        context.getSharedPreferences("adjust_keys", 0).edit().remove("encrypted_key").apply();
    }

    /* renamed from: b */
    public final void m11424b(Context context) {
        KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
        keyStore.load(null);
        if (keyStore.containsAlias("key2")) {
            return;
        }
        KeyGenerator keyGenerator = KeyGenerator.getInstance("HmacSHA256", "AndroidKeyStore");
        keyGenerator.init(new KeyGenParameterSpec.Builder("key2", 4).build());
        keyGenerator.generateKey();
    }

    /* renamed from: a */
    public final byte[] m11423a(Context context, byte[] bArr) {
        Mac mac = Mac.getInstance("HmacSHA256");
        KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
        keyStore.load(null);
        mac.init(keyStore.getKey("key2", null));
        mac.update(bArr);
        return mac.doFinal();
    }
}
