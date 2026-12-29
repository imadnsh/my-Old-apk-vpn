package p000;

import android.security.keystore.KeyGenParameterSpec;
import android.security.keystore.KeyInfo;
import com.applovin.sdk.AppLovinEventParameters;
import com.oblador.keychain.exceptions.CryptoFailedException;
import io.sentry.android.core.AbstractC6925S;
import java.io.IOException;
import java.security.GeneralSecurityException;
import java.security.Key;
import java.security.spec.KeySpec;
import java.util.concurrent.atomic.AtomicInteger;
import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.IvParameterSpec;

/* renamed from: Hw */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0525Hw extends AbstractC0459Gw {
    @Override // p000.InterfaceC0388Fw
    /* renamed from: a */
    public final boolean mo2460a() {
        return false;
    }

    @Override // p000.AbstractC0459Gw, p000.InterfaceC0388Fw
    /* renamed from: b */
    public final void mo2461b() {
        TO1 to1 = TO1.f14683a;
    }

    @Override // p000.InterfaceC0388Fw
    /* renamed from: c */
    public final String mo2462c() {
        return "KeystoreAESCBC";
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
        try {
            Key m2820j = m2820j(str.length() == 0 ? "RN_KEYCHAIN_DEFAULT_ALIAS" : str, to1, new AtomicInteger(1));
            interfaceC11737kI1.mo31907g(new C0323Ew(mo2818h(str2, m2820j), mo2818h(str3, m2820j), this), null);
        } catch (GeneralSecurityException e) {
            throw new CryptoFailedException("Could not encrypt data with alias: ".concat(str), e);
        } catch (Throwable th) {
            throw new CryptoFailedException(AbstractC9327Mm1.m4812s("Unknown error with alias: ", str, ", error: ", th.getMessage()), th);
        }
    }

    @Override // p000.InterfaceC0388Fw
    /* renamed from: e */
    public final void mo2464e(InterfaceC11737kI1 interfaceC11737kI1, String str, byte[] bArr, byte[] bArr2) {
        TO1 to1 = TO1.f14683a;
        AbstractC10379bz0.m10865q(interfaceC11737kI1, "handler");
        AbstractC10379bz0.m10865q(str, "alias");
        AbstractC10379bz0.m10865q(bArr, AppLovinEventParameters.USER_ACCOUNT_IDENTIFIER);
        AbstractC10379bz0.m10865q(bArr2, "password");
        m2830t(to1);
        try {
            Key m2820j = m2820j(str.length() == 0 ? "RN_KEYCHAIN_DEFAULT_ALIAS" : str, to1, new AtomicInteger(1));
            interfaceC11737kI1.mo31903a(new C0259Dw(mo2816f(m2820j, bArr), mo2816f(m2820j, bArr2), mo2828r(m2820j).isInsideSecureHardware() ? TO1.f14685c : TO1.f14684b), null);
        } catch (GeneralSecurityException e) {
            throw new CryptoFailedException("Could not decrypt data with alias: ".concat(str), e);
        } catch (Throwable th) {
            interfaceC11737kI1.mo31903a(null, th);
        }
    }

    @Override // p000.AbstractC0459Gw
    /* renamed from: f */
    public final String mo2816f(Key key, byte[] bArr) {
        AbstractC10379bz0.m10865q(bArr, "bytes");
        return mo2817g(key, bArr, Y51.f18237d);
    }

    @Override // p000.AbstractC0459Gw
    /* renamed from: g */
    public final String mo2817g(Key key, byte[] bArr, C1058Ps c1058Ps) {
        AbstractC10379bz0.m10865q(bArr, "bytes");
        Cipher m2823m = m2823m();
        try {
            byte[] bArr2 = new byte[16];
            if (16 >= bArr.length) {
                throw new IOException("Insufficient length of input data for IV extracting.");
            }
            System.arraycopy(bArr, 0, bArr2, 0, 16);
            m2823m.init(2, key, new IvParameterSpec(bArr2));
            byte[] doFinal = m2823m.doFinal(bArr, 16, bArr.length - 16);
            AbstractC10379bz0.m10862n(doFinal);
            return new String(doFinal, AbstractC0459Gw.f5364d);
        } catch (Throwable th) {
            AbstractC6925S.m30742A(this.f5366b, th.getMessage(), th);
            throw th;
        }
    }

    @Override // p000.AbstractC0459Gw
    /* renamed from: h */
    public final byte[] mo2818h(String str, Key key) {
        AbstractC10379bz0.m10865q(str, "value");
        return m2819i(key, str, Y51.f18236c);
    }

    @Override // p000.AbstractC0459Gw
    /* renamed from: k */
    public final Key mo2821k(KeyGenParameterSpec keyGenParameterSpec) {
        KeyGenerator keyGenerator = KeyGenerator.getInstance("AES", "AndroidKeyStore");
        keyGenerator.init(keyGenParameterSpec);
        SecretKey generateKey = keyGenerator.generateKey();
        AbstractC10379bz0.m10864p(generateKey, "generateKey(...)");
        return generateKey;
    }

    @Override // p000.AbstractC0459Gw
    /* renamed from: n */
    public final String mo2824n() {
        return "RN_KEYCHAIN_DEFAULT_ALIAS";
    }

    @Override // p000.AbstractC0459Gw
    /* renamed from: o */
    public final String mo2825o() {
        return "AES";
    }

    @Override // p000.AbstractC0459Gw
    /* renamed from: p */
    public final String mo2826p() {
        return "AES/CBC/PKCS7Padding";
    }

    @Override // p000.AbstractC0459Gw
    /* renamed from: q */
    public final KeyGenParameterSpec.Builder mo2827q(String str) {
        KeyGenParameterSpec.Builder keySize = new KeyGenParameterSpec.Builder(str, 3).setBlockModes("CBC").setEncryptionPaddings("PKCS7Padding").setRandomizedEncryptionRequired(true).setKeySize(256);
        AbstractC10379bz0.m10864p(keySize, "setKeySize(...)");
        return keySize;
    }

    @Override // p000.AbstractC0459Gw
    /* renamed from: r */
    public final KeyInfo mo2828r(Key key) {
        KeySpec keySpec = SecretKeyFactory.getInstance(key.getAlgorithm(), "AndroidKeyStore").getKeySpec((SecretKey) key, KeyInfo.class);
        AbstractC10379bz0.m10864p(keySpec, "getKeySpec(...)");
        return (KeyInfo) keySpec;
    }
}
