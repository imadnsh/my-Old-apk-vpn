package p000;

import android.content.Context;
import android.os.Build;
import android.security.keystore.KeyGenParameterSpec;
import android.security.keystore.KeyInfo;
import android.security.keystore.UserNotAuthenticatedException;
import com.adjust.sdk.Constants;
import com.facebook.react.bridge.ReactApplicationContext;
import com.oblador.keychain.exceptions.CryptoFailedException;
import com.oblador.keychain.exceptions.KeyStoreAccessException;
import io.sentry.android.core.AbstractC6925S;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.nio.charset.Charset;
import java.security.GeneralSecurityException;
import java.security.Key;
import java.security.KeyStore;
import java.security.UnrecoverableKeyException;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import javax.crypto.AEADBadTagException;
import javax.crypto.Cipher;
import javax.crypto.CipherOutputStream;

/* renamed from: Gw */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract class AbstractC0459Gw implements InterfaceC0388Fw {

    /* renamed from: d */
    public static final Charset f5364d;

    /* renamed from: a */
    public final Context f5365a;

    /* renamed from: b */
    public final String f5366b;

    /* renamed from: c */
    public transient KeyStore f5367c;

    static {
        Charset forName = Charset.forName(Constants.ENCODING);
        AbstractC10379bz0.m10864p(forName, "forName(...)");
        f5364d = forName;
    }

    public AbstractC0459Gw(ReactApplicationContext reactApplicationContext) {
        AbstractC10379bz0.m10865q(reactApplicationContext, "applicationContext");
        this.f5365a = reactApplicationContext;
        this.f5366b = AbstractC0459Gw.class.getSimpleName();
    }

    @Override // p000.InterfaceC0388Fw
    /* renamed from: b */
    public void mo2461b() {
        TO1 to1 = TO1.f14683a;
    }

    /* renamed from: f */
    public String mo2816f(Key key, byte[] bArr) {
        AbstractC10379bz0.m10865q(bArr, "bytes");
        return mo2817g(key, bArr, U51.f15180b);
    }

    /* renamed from: g */
    public String mo2817g(Key key, byte[] bArr, C1058Ps c1058Ps) {
        Throwable cause;
        String message;
        AbstractC10379bz0.m10865q(bArr, "bytes");
        Cipher m2823m = m2823m();
        try {
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                try {
                    c1058Ps.m5719f(m2823m, key, byteArrayInputStream);
                    try {
                        byteArrayOutputStream.write(m2823m.doFinal(FB1.m2173w0(byteArrayInputStream)));
                        byte[] byteArray = byteArrayOutputStream.toByteArray();
                        AbstractC10379bz0.m10864p(byteArray, "toByteArray(...)");
                        String str = new String(byteArray, f5364d);
                        byteArrayOutputStream.close();
                        byteArrayInputStream.close();
                        return str;
                    } catch (Exception e) {
                        if (e instanceof UserNotAuthenticatedException) {
                            throw e;
                        }
                        if (AbstractC1139R2.m6195z(e.getCause()) && (cause = e.getCause()) != null && (message = cause.getMessage()) != null && AbstractC13814x12.m35631y0(message, "Key user not authenticated", false)) {
                            throw new UserNotAuthenticatedException();
                        }
                        if (e instanceof AEADBadTagException) {
                            throw new CryptoFailedException("Decryption failed: Authentication tag verification failed. This usually indicates that the encrypted data was modified, corrupted, or is being decrypted with the wrong key.", e);
                        }
                        throw e;
                    }
                } finally {
                }
            } finally {
            }
        } catch (Throwable th) {
            AbstractC6925S.m30742A(this.f5366b, th.getMessage(), th);
            throw th;
        }
    }

    /* renamed from: h */
    public byte[] mo2818h(String str, Key key) {
        AbstractC10379bz0.m10865q(str, "value");
        return m2819i(key, str, U51.f15179a);
    }

    /* renamed from: i */
    public final byte[] m2819i(Key key, String str, C1058Ps c1058Ps) {
        AbstractC10379bz0.m10865q(str, "value");
        Cipher m2823m = m2823m();
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                switch (c1058Ps.f11937a) {
                    case 10:
                        m2823m.init(1, key);
                        break;
                    case 11:
                    default:
                        m2823m.init(1, key);
                        byte[] iv = m2823m.getIV();
                        byteArrayOutputStream.write(iv, 0, iv.length);
                        break;
                    case 12:
                        m2823m.init(1, key);
                        byte[] iv2 = m2823m.getIV();
                        byteArrayOutputStream.write(iv2, 0, iv2.length);
                        break;
                }
                byteArrayOutputStream.flush();
                CipherOutputStream cipherOutputStream = new CipherOutputStream(byteArrayOutputStream, m2823m);
                try {
                    byte[] bytes = str.getBytes(f5364d);
                    AbstractC10379bz0.m10864p(bytes, "getBytes(...)");
                    cipherOutputStream.write(bytes);
                    cipherOutputStream.close();
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    AbstractC10379bz0.m10864p(byteArray, "toByteArray(...)");
                    byteArrayOutputStream.close();
                    return byteArray;
                } finally {
                }
            } finally {
            }
        } catch (Throwable th) {
            AbstractC6925S.m30752i(this.f5366b, th.getMessage(), th);
            throw th;
        }
    }

    /* renamed from: j */
    public final Key m2820j(String str, TO1 to1, AtomicInteger atomicInteger) {
        Key key;
        int i;
        AbstractC10379bz0.m10865q(to1, "level");
        do {
            KeyStore m2829s = m2829s();
            key = null;
            if (m2829s.containsAlias(str)) {
                Key key2 = m2829s.getKey(str, null);
                if (key2 != null) {
                    boolean m1726m0 = E12.m1726m0(key2.getAlgorithm(), mo2825o(), true);
                    String str2 = this.f5366b;
                    if (m1726m0) {
                        try {
                            KeyInfo mo2828r = mo2828r(key2);
                            String[] blockModes = mo2828r.getBlockModes();
                            AbstractC10379bz0.m10864p(blockModes, "getBlockModes(...)");
                            if (mo2828r.isUserAuthenticationRequired() == mo2460a()) {
                                String str3 = (String) AbstractC13814x12.m35612X0(mo2826p(), new String[]{"/"}, 6).get(1);
                                int length = blockModes.length;
                                while (i < length) {
                                    i = E12.m1726m0(blockModes[i], str3, true) ? 0 : i + 1;
                                }
                            }
                        } catch (GeneralSecurityException e) {
                            AbstractC6925S.m30769z(str2, "Failed to check cipher configuration: " + e.getMessage());
                        }
                    }
                    AbstractC6925S.m30769z(str2, AbstractC0804Lz.m4594k("Incompatible key found for alias: ", str, ". Expected cipher: ", mo2826p(), ". This can happen if you try to overwrite credentials that were previously saved with a different encryption algorithm."));
                    m2829s.deleteEntry(str);
                    m2822l(str, to1);
                }
            } else {
                m2822l(str, to1);
            }
            try {
                key = m2829s.getKey(str, null);
                if (key == null) {
                    throw new KeyStoreAccessException("Empty key extracted!");
                }
            } catch (UnrecoverableKeyException e2) {
                if (atomicInteger.getAndDecrement() <= 0) {
                    throw e2;
                }
                m2829s.deleteEntry(str);
            }
        } while (key == null);
        return key;
    }

    /* renamed from: k */
    public abstract Key mo2821k(KeyGenParameterSpec keyGenParameterSpec);

    /* JADX WARN: Removed duplicated region for block: B:11:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x005d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0055  */
    /* renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m2822l(java.lang.String r5, p000.TO1 r6) {
        /*
            r4 = this;
            java.lang.String r0 = "StrongBox security storage is not available."
            java.lang.String r1 = "requiredLevel"
            p000.AbstractC10379bz0.m10865q(r6, r1)
            java.lang.String r1 = "context"
            android.content.Context r2 = r4.f5365a
            p000.AbstractC10379bz0.m10865q(r2, r1)
            int r1 = android.os.Build.VERSION.SDK_INT
            r3 = 28
            if (r1 < r3) goto L1f
            android.content.pm.PackageManager r1 = r2.getPackageManager()
            java.lang.String r2 = "android.hardware.strongbox_keystore"
            boolean r1 = r1.hasSystemFeature(r2)
            goto L20
        L1f:
            r1 = 0
        L20:
            java.lang.String r2 = r4.f5366b
            if (r1 == 0) goto L32
            java.security.Key r0 = r4.m2831u(r5)     // Catch: java.security.ProviderException -> L29 java.security.GeneralSecurityException -> L2e
            goto L33
        L29:
            r3 = move-exception
            io.sentry.android.core.AbstractC6925S.m30742A(r2, r0, r3)
            goto L32
        L2e:
            r3 = move-exception
            io.sentry.android.core.AbstractC6925S.m30742A(r2, r0, r3)
        L32:
            r0 = 0
        L33:
            if (r0 == 0) goto L37
            if (r1 != 0) goto L48
        L37:
            android.security.keystore.KeyGenParameterSpec$Builder r5 = r4.mo2827q(r5)     // Catch: java.security.GeneralSecurityException -> L66
            android.security.keystore.KeyGenParameterSpec r5 = r5.build()     // Catch: java.security.GeneralSecurityException -> L66
            java.lang.String r0 = "build(...)"
            p000.AbstractC10379bz0.m10864p(r5, r0)     // Catch: java.security.GeneralSecurityException -> L66
            java.security.Key r0 = r4.mo2821k(r5)     // Catch: java.security.GeneralSecurityException -> L66
        L48:
            android.security.keystore.KeyInfo r5 = r4.mo2828r(r0)
            boolean r5 = r5.isInsideSecureHardware()
            if (r5 == 0) goto L55
            TO1 r5 = p000.TO1.f14685c
            goto L57
        L55:
            TO1 r5 = p000.TO1.f14684b
        L57:
            boolean r5 = r5.m6996a(r6)
            if (r5 == 0) goto L5e
            return
        L5e:
            com.oblador.keychain.exceptions.CryptoFailedException r5 = new com.oblador.keychain.exceptions.CryptoFailedException
            java.lang.String r6 = "Cannot generate keys with required security guarantees"
            r5.<init>(r6)
            throw r5
        L66:
            r5 = move-exception
            java.lang.String r6 = "Regular security storage is not available."
            io.sentry.android.core.AbstractC6925S.m30752i(r2, r6, r5)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.AbstractC0459Gw.m2822l(java.lang.String, TO1):void");
    }

    /* renamed from: m */
    public final Cipher m2823m() {
        Cipher cipher;
        C0193Cw c0193Cw = C0193Cw.f2308a;
        String mo2826p = mo2826p();
        synchronized (c0193Cw) {
            try {
                ThreadLocal threadLocal = C0193Cw.f2309b;
                Map map = (Map) threadLocal.get();
                if (map == null) {
                    map = new LinkedHashMap();
                    threadLocal.set(map);
                }
                Object obj = map.get(mo2826p);
                if (obj == null) {
                    obj = Cipher.getInstance(mo2826p);
                    AbstractC10379bz0.m10864p(obj, "getInstance(...)");
                    map.put(mo2826p, obj);
                }
                cipher = (Cipher) obj;
            } catch (Throwable th) {
                throw th;
            }
        }
        return cipher;
    }

    /* renamed from: n */
    public String mo2824n() {
        return mo2462c();
    }

    /* renamed from: o */
    public abstract String mo2825o();

    /* renamed from: p */
    public abstract String mo2826p();

    /* renamed from: q */
    public abstract KeyGenParameterSpec.Builder mo2827q(String str);

    /* renamed from: r */
    public abstract KeyInfo mo2828r(Key key);

    /* renamed from: s */
    public final KeyStore m2829s() {
        KeyStoreAccessException keyStoreAccessException;
        if (this.f5367c == null) {
            synchronized (this) {
                if (this.f5367c == null) {
                    try {
                        KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
                        keyStore.load(null);
                        this.f5367c = keyStore;
                    } finally {
                    }
                }
            }
        }
        KeyStore keyStore2 = this.f5367c;
        AbstractC10379bz0.m10862n(keyStore2);
        return keyStore2;
    }

    /* renamed from: t */
    public final void m2830t(TO1 to1) {
        AbstractC10379bz0.m10865q(to1, "level");
        mo2461b();
        TO1 to12 = TO1.f14685c;
        if (to12.m6996a(to1)) {
            return;
        }
        mo2461b();
        throw new CryptoFailedException("Insufficient security level (wants " + to1 + "; got " + to12 + ")");
    }

    /* renamed from: u */
    public final Key m2831u(String str) {
        KeyGenParameterSpec.Builder isStrongBoxBacked;
        int i = Build.VERSION.SDK_INT;
        if (i < 28) {
            throw new KeyStoreAccessException(GD0.m2526h(i, "Strong box security keystore is not supported for old API", "."));
        }
        isStrongBoxBacked = mo2827q(str).setIsStrongBoxBacked(true);
        KeyGenParameterSpec build = isStrongBoxBacked.build();
        AbstractC10379bz0.m10864p(build, "build(...)");
        return mo2821k(build);
    }
}
