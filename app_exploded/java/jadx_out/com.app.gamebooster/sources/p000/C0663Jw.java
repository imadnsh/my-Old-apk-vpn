package p000;

import android.os.Build;
import android.security.keystore.KeyGenParameterSpec;
import android.security.keystore.KeyInfo;
import android.security.keystore.UserNotAuthenticatedException;
import android.util.Log;
import com.applovin.sdk.AppLovinEventParameters;
import com.ironsource.C5347ta;
import com.oblador.keychain.exceptions.CryptoFailedException;
import com.oblador.keychain.exceptions.KeyStoreAccessException;
import java.io.IOException;
import java.security.GeneralSecurityException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.KeyFactory;
import java.security.KeyPairGenerator;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.cert.Certificate;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.KeySpec;
import java.security.spec.X509EncodedKeySpec;
import java.util.concurrent.atomic.AtomicInteger;
import javax.crypto.NoSuchPaddingException;

/* renamed from: Jw */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0663Jw extends AbstractC0459Gw {
    @Override // p000.InterfaceC0388Fw
    /* renamed from: a */
    public final boolean mo2460a() {
        return true;
    }

    @Override // p000.InterfaceC0388Fw
    /* renamed from: c */
    public final String mo2462c() {
        return "KeystoreRSAECB";
    }

    @Override // p000.InterfaceC0388Fw
    /* renamed from: d */
    public final void mo2463d(InterfaceC11737kI1 interfaceC11737kI1, String str, String str2, String str3, TO1 to1) {
        AbstractC10379bz0.m10865q(interfaceC11737kI1, "handler");
        AbstractC10379bz0.m10865q(str, "alias");
        AbstractC10379bz0.m10865q(str2, AppLovinEventParameters.USER_ACCOUNT_IDENTIFIER);
        AbstractC10379bz0.m10865q(str3, "password");
        AbstractC10379bz0.m10865q(to1, "level");
        m2830t(to1);
        String str4 = str.length() == 0 ? "KeystoreRSAECB" : str;
        try {
            m2820j(str4, to1, new AtomicInteger(1));
            interfaceC11737kI1.mo31907g(m3931v(str4, str3, str2), null);
        } catch (Exception e) {
            if ((e instanceof NoSuchAlgorithmException) || (e instanceof InvalidKeySpecException) || (e instanceof NoSuchPaddingException) || (e instanceof InvalidKeyException)) {
                throw new CryptoFailedException("Could not encrypt data for service ".concat(str), e);
            }
            if ((e instanceof KeyStoreException) || (e instanceof KeyStoreAccessException)) {
                throw new CryptoFailedException("Could not access Keystore for service ".concat(str), e);
            }
            if (!(e instanceof IOException)) {
                throw new CryptoFailedException(AbstractC8323vk.m35202m("Unknown error: ", e.getMessage()), e);
            }
            throw new CryptoFailedException(AbstractC8323vk.m35202m("I/O error: ", e.getMessage()), e);
        }
    }

    @Override // p000.InterfaceC0388Fw
    /* renamed from: e */
    public final void mo2464e(InterfaceC11737kI1 interfaceC11737kI1, String str, byte[] bArr, byte[] bArr2) {
        Key key;
        Key m2820j;
        TO1 to1 = TO1.f14683a;
        AbstractC10379bz0.m10865q(interfaceC11737kI1, "handler");
        AbstractC10379bz0.m10865q(str, "alias");
        AbstractC10379bz0.m10865q(bArr, AppLovinEventParameters.USER_ACCOUNT_IDENTIFIER);
        AbstractC10379bz0.m10865q(bArr2, "password");
        m2830t(to1);
        if (str.length() == 0) {
            str = "KeystoreRSAECB";
        }
        String str2 = str;
        try {
            try {
                m2820j = m2820j(str2, to1, new AtomicInteger(1));
            } catch (UserNotAuthenticatedException e) {
                e = e;
                key = null;
            }
            try {
                interfaceC11737kI1.mo31903a(new C0259Dw(mo2816f(m2820j, bArr), mo2816f(m2820j, bArr2)), null);
            } catch (UserNotAuthenticatedException e2) {
                e = e2;
                key = m2820j;
                Log.d(this.f5366b, "Unlock of keystore is needed. Error: " + e.getMessage(), e);
                AbstractC10379bz0.m10862n(key);
                interfaceC11737kI1.mo31904b(new C0482HH(str2, key, bArr2, bArr, EnumC1086QH.f12382b));
            }
        } catch (Throwable th) {
            interfaceC11737kI1.mo31903a(null, th);
        }
    }

    @Override // p000.AbstractC0459Gw
    /* renamed from: k */
    public final Key mo2821k(KeyGenParameterSpec keyGenParameterSpec) {
        KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance("RSA", "AndroidKeyStore");
        keyPairGenerator.initialize(keyGenParameterSpec);
        PrivateKey privateKey = keyPairGenerator.generateKeyPair().getPrivate();
        AbstractC10379bz0.m10864p(privateKey, "getPrivate(...)");
        return privateKey;
    }

    @Override // p000.AbstractC0459Gw
    /* renamed from: o */
    public final String mo2825o() {
        return "RSA";
    }

    @Override // p000.AbstractC0459Gw
    /* renamed from: p */
    public final String mo2826p() {
        return C5347ta.f37920b;
    }

    @Override // p000.AbstractC0459Gw
    /* renamed from: q */
    public final KeyGenParameterSpec.Builder mo2827q(String str) {
        KeyGenParameterSpec.Builder keySize = new KeyGenParameterSpec.Builder(str, 3).setBlockModes("ECB").setEncryptionPaddings("PKCS1Padding").setRandomizedEncryptionRequired(true).setUserAuthenticationRequired(true).setKeySize(2048);
        AbstractC10379bz0.m10864p(keySize, "setKeySize(...)");
        if (Build.VERSION.SDK_INT >= 30) {
            keySize.setUserAuthenticationParameters(5, 3);
            return keySize;
        }
        keySize.setUserAuthenticationValidityDurationSeconds(5);
        return keySize;
    }

    @Override // p000.AbstractC0459Gw
    /* renamed from: r */
    public final KeyInfo mo2828r(Key key) {
        KeySpec keySpec = KeyFactory.getInstance(key.getAlgorithm(), "AndroidKeyStore").getKeySpec(key, KeyInfo.class);
        AbstractC10379bz0.m10864p(keySpec, "getKeySpec(...)");
        return (KeyInfo) keySpec;
    }

    /* renamed from: v */
    public final C0323Ew m3931v(String str, String str2, String str3) {
        Certificate certificate = m2829s().getCertificate(str);
        if (certificate == null) {
            throw new GeneralSecurityException("Certificate is null for alias ".concat(str));
        }
        PublicKey generatePublic = KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(certificate.getPublicKey().getEncoded()));
        AbstractC10379bz0.m10862n(generatePublic);
        return new C0323Ew(mo2818h(str3, generatePublic), mo2818h(str2, generatePublic), this);
    }
}
