package p000;

import android.os.Build;
import android.security.keystore.KeyGenParameterSpec;
import android.security.keystore.KeyInfo;
import android.security.keystore.UserNotAuthenticatedException;
import android.util.Log;
import com.applovin.sdk.AppLovinEventParameters;
import com.facebook.react.bridge.ReactApplicationContext;
import com.google.android.gms.stats.CodePackage;
import java.nio.charset.Charset;
import java.security.Key;
import java.security.spec.KeySpec;
import java.util.concurrent.atomic.AtomicInteger;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import kotlin.NoWhenBranchMatchedException;

/* renamed from: Iw */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0588Iw extends AbstractC0459Gw {

    /* renamed from: e */
    public final boolean f6716e;

    public C0588Iw(ReactApplicationContext reactApplicationContext, boolean z) {
        super(reactApplicationContext);
        this.f6716e = z;
    }

    @Override // p000.InterfaceC0388Fw
    /* renamed from: a */
    public final boolean mo2460a() {
        return this.f6716e;
    }

    @Override // p000.AbstractC0459Gw, p000.InterfaceC0388Fw
    /* renamed from: b */
    public final void mo2461b() {
        TO1 to1 = TO1.f14683a;
    }

    @Override // p000.InterfaceC0388Fw
    /* renamed from: c */
    public final String mo2462c() {
        boolean z = this.f6716e;
        if (z) {
            return "KeystoreAESGCM";
        }
        if (z) {
            throw new NoWhenBranchMatchedException();
        }
        return "KeystoreAESGCM_NoAuth";
    }

    @Override // p000.InterfaceC0388Fw
    /* renamed from: d */
    public final void mo2463d(InterfaceC11737kI1 interfaceC11737kI1, String str, String str2, String str3, TO1 to1) {
        UserNotAuthenticatedException userNotAuthenticatedException;
        Key key;
        Key m2820j;
        AbstractC10379bz0.m10865q(interfaceC11737kI1, "handler");
        AbstractC10379bz0.m10865q(str, "alias");
        AbstractC10379bz0.m10865q(str2, AppLovinEventParameters.USER_ACCOUNT_IDENTIFIER);
        AbstractC10379bz0.m10865q(str3, "password");
        AbstractC10379bz0.m10865q(to1, "level");
        m2830t(to1);
        String mo2462c = str.length() == 0 ? mo2462c() : str;
        try {
            try {
                m2820j = m2820j(mo2462c, to1, new AtomicInteger(1));
            } catch (UserNotAuthenticatedException e) {
                userNotAuthenticatedException = e;
                key = null;
            }
            try {
                interfaceC11737kI1.mo31907g(new C0323Ew(mo2818h(str2, m2820j), mo2818h(str3, m2820j), this), null);
            } catch (UserNotAuthenticatedException e2) {
                userNotAuthenticatedException = e2;
                key = m2820j;
                Log.d(this.f5366b, "Unlock of keystore is needed. Error: " + userNotAuthenticatedException.getMessage(), userNotAuthenticatedException);
                AbstractC10379bz0.m10862n(key);
                Charset charset = AbstractC6595fw.f45310a;
                byte[] bytes = str3.getBytes(charset);
                AbstractC10379bz0.m10864p(bytes, "getBytes(...)");
                byte[] bytes2 = str2.getBytes(charset);
                AbstractC10379bz0.m10864p(bytes2, "getBytes(...)");
                interfaceC11737kI1.mo31904b(new C0482HH(mo2462c, key, bytes, bytes2, EnumC1086QH.f12381a));
            }
        } catch (Throwable th) {
            interfaceC11737kI1.mo31907g(null, th);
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
        String mo2462c = str.length() == 0 ? mo2462c() : str;
        try {
            try {
                m2820j = m2820j(mo2462c, to1, new AtomicInteger(1));
            } catch (Throwable th) {
                interfaceC11737kI1.mo31903a(null, th);
                return;
            }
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
            interfaceC11737kI1.mo31904b(new C0482HH(mo2462c, key, bArr2, bArr, EnumC1086QH.f12382b));
        }
    }

    @Override // p000.AbstractC0459Gw
    /* renamed from: f */
    public final String mo2816f(Key key, byte[] bArr) {
        AbstractC10379bz0.m10865q(bArr, "bytes");
        return mo2817g(key, bArr, AbstractC10075a61.f19811c);
    }

    @Override // p000.AbstractC0459Gw
    /* renamed from: h */
    public final byte[] mo2818h(String str, Key key) {
        AbstractC10379bz0.m10865q(str, "value");
        return m2819i(key, str, AbstractC10075a61.f19810b);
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
    /* renamed from: o */
    public final String mo2825o() {
        return "AES";
    }

    @Override // p000.AbstractC0459Gw
    /* renamed from: p */
    public final String mo2826p() {
        return "AES/GCM/NoPadding";
    }

    @Override // p000.AbstractC0459Gw
    /* renamed from: q */
    public final KeyGenParameterSpec.Builder mo2827q(String str) {
        KeyGenParameterSpec.Builder keySize = new KeyGenParameterSpec.Builder(str, 3).setBlockModes(CodePackage.GCM).setEncryptionPaddings("NoPadding").setRandomizedEncryptionRequired(true).setKeySize(256);
        AbstractC10379bz0.m10864p(keySize, "setKeySize(...)");
        if (this.f6716e) {
            keySize.setUserAuthenticationRequired(true);
            if (Build.VERSION.SDK_INT >= 30) {
                keySize.setUserAuthenticationParameters(5, 3);
                return keySize;
            }
            keySize.setUserAuthenticationValidityDurationSeconds(5);
        }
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
