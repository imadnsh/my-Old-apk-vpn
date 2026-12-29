package p000;

import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import com.facebook.react.bridge.ReactApplicationContext;
import com.vungle.ads.internal.protos.Sdk;
import expo.modules.kotlin.exception.Exceptions$ReactContextLost;
import expo.modules.securestore.DeleteException;
import expo.modules.securestore.KeyStoreException;
import expo.modules.securestore.SecureStoreOptions;
import expo.modules.securestore.WriteException;
import io.sentry.android.core.AbstractC6925S;
import java.security.KeyStore;
import java.util.Map;
import kotlin.Metadata;
import org.json.JSONException;
import org.json.JSONObject;

@Metadata(m32049d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0016\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m32050d2 = {"LSO1;", "Ln11;", "<init>", "()V", "Lq11;", "a", "()Lq11;", "expo-secure-store_release"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public class SO1 extends AbstractC12180n11 {

    /* renamed from: c */
    public final C14046yV0 f13853c = new C14046yV0(11);

    /* renamed from: d */
    public KeyStore f13854d;

    /* renamed from: e */
    public C13893xZ1 f13855e;

    /* renamed from: f */
    public C11437iV1 f13856f;

    /* renamed from: d */
    public static final Object m6688d(SO1 so1, String str, SecureStoreOptions secureStoreOptions, P32 p32) {
        SharedPreferences m6696k = so1.m6696k();
        if (m6696k.contains(m6689e(str, secureStoreOptions.getKeychainService())) || m6696k.contains(str)) {
            return so1.m6697l(str, m6696k, secureStoreOptions, p32);
        }
        return null;
    }

    /* renamed from: e */
    public static String m6689e(String str, String str2) {
        return AbstractC8323vk.m35212w(str2, "-", str);
    }

    /* renamed from: n */
    public static void m6690n(JSONObject jSONObject, SharedPreferences sharedPreferences, String str, boolean z, String str2) {
        jSONObject.put("usesKeystoreSuffix", true);
        jSONObject.put("keystoreAlias", str2);
        jSONObject.put("requireAuthentication", z);
        String jSONObject2 = jSONObject.toString();
        AbstractC10379bz0.m10864p(jSONObject2, "toString(...)");
        if (jSONObject2.length() == 0) {
            throw new WriteException(AbstractC8323vk.m35203n("Could not JSON-encode the encrypted item for SecureStore - the string ", jSONObject2, " is null or empty"), str, str2, null);
        }
        sharedPreferences.edit().putString(str, jSONObject2).commit();
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x035a A[Catch: all -> 0x007a, TryCatch #0 {all -> 0x007a, blocks: (B:3:0x0030, B:5:0x0061, B:6:0x0083, B:8:0x0094, B:9:0x00ab, B:11:0x00be, B:12:0x00d9, B:14:0x0108, B:15:0x011a, B:17:0x012d, B:18:0x0144, B:20:0x016b, B:21:0x017e, B:23:0x018f, B:24:0x01a2, B:26:0x01b3, B:27:0x01c6, B:29:0x01da, B:30:0x01ea, B:32:0x020d, B:33:0x0220, B:35:0x0231, B:36:0x0249, B:38:0x0259, B:39:0x0269, B:41:0x0288, B:42:0x029b, B:44:0x02ac, B:45:0x02bf, B:47:0x02d3, B:49:0x0340, B:51:0x035a, B:52:0x036a, B:57:0x02e5, B:59:0x02ef, B:60:0x02f9, B:62:0x0301, B:63:0x030b, B:65:0x0313, B:66:0x031d, B:68:0x0323, B:69:0x0333), top: B:2:0x0030 }] */
    @Override // p000.AbstractC12180n11
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final p000.C12672q11 mo438a() {
        /*
            Method dump skipped, instructions count: 918
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.SO1.mo438a():q11");
    }

    /* renamed from: f */
    public final void m6691f(String str, SecureStoreOptions secureStoreOptions) {
        SharedPreferences m6696k = m6696k();
        String m6689e = m6689e(str, secureStoreOptions.getKeychainService());
        SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(m6695j());
        boolean commit = m6696k.contains(m6689e) ? m6696k.edit().remove(m6689e).commit() : true;
        if (m6696k.contains(str)) {
            commit = m6696k.edit().remove(str).commit() && commit;
        }
        if (defaultSharedPreferences.contains(str)) {
            commit = defaultSharedPreferences.edit().remove(str).commit() && commit;
        }
        if (!commit) {
            throw new DeleteException("Could not delete the item from SecureStore", str, secureStoreOptions.getKeychainService(), null);
        }
    }

    /* renamed from: g */
    public final KeyStore.Entry m6692g(Class cls, MF0 mf0, SecureStoreOptions secureStoreOptions, boolean z) {
        String mo4703k = mf0.mo4703k(secureStoreOptions, z);
        KeyStore keyStore = this.f13854d;
        if (keyStore == null) {
            AbstractC10379bz0.m10851d0("keyStore");
            throw null;
        }
        if (!keyStore.containsAlias(mo4703k)) {
            return null;
        }
        KeyStore keyStore2 = this.f13854d;
        if (keyStore2 == null) {
            AbstractC10379bz0.m10851d0("keyStore");
            throw null;
        }
        KeyStore.Entry entry = keyStore2.getEntry(mo4703k, null);
        if (!cls.isInstance(entry)) {
            throw new KeyStoreException(AbstractC9327Mm1.m4812s("The entry for the keystore alias \"", mo4703k, "\" is not a ", cls.getSimpleName()));
        }
        KeyStore.Entry entry2 = (KeyStore.Entry) cls.cast(entry);
        if (entry2 != null) {
            return entry2;
        }
        throw new KeyStoreException(AbstractC8323vk.m35203n("The entry for the keystore alias \"", mo4703k, "\" couldn't be cast to correct class"));
    }

    /* renamed from: h */
    public final KeyStore.Entry m6693h(Class cls, MF0 mf0, SecureStoreOptions secureStoreOptions, boolean z, boolean z2) {
        if (z2) {
            return m6692g(cls, mf0, secureStoreOptions, z);
        }
        String mo4704y = mf0.mo4704y(secureStoreOptions);
        KeyStore keyStore = this.f13854d;
        if (keyStore == null) {
            AbstractC10379bz0.m10851d0("keyStore");
            throw null;
        }
        if (keyStore.containsAlias(mf0.mo4704y(secureStoreOptions))) {
            KeyStore keyStore2 = this.f13854d;
            if (keyStore2 == null) {
                AbstractC10379bz0.m10851d0("keyStore");
                throw null;
            }
            KeyStore.Entry entry = keyStore2.getEntry(mo4704y, null);
            if (cls.isInstance(entry)) {
                return (KeyStore.Entry) cls.cast(entry);
            }
        }
        return null;
    }

    /* renamed from: i */
    public final KeyStore.Entry m6694i(MF0 mf0, SecureStoreOptions secureStoreOptions, boolean z) {
        KeyStore.Entry m6692g = m6692g(KeyStore.SecretKeyEntry.class, mf0, secureStoreOptions, z);
        if (m6692g != null) {
            return m6692g;
        }
        if (z) {
            C11437iV1 c11437iV1 = this.f13856f;
            if (c11437iV1 == null) {
                AbstractC10379bz0.m10851d0("authenticationHelper");
                throw null;
            }
            c11437iV1.m30297c();
        }
        KeyStore keyStore = this.f13854d;
        if (keyStore != null) {
            return mf0.mo4702C(keyStore, secureStoreOptions);
        }
        AbstractC10379bz0.m10851d0("keyStore");
        throw null;
    }

    /* renamed from: j */
    public final ReactApplicationContext m6695j() {
        ReactApplicationContext m30095b = m32571b().m30095b();
        if (m30095b != null) {
            return m30095b;
        }
        throw new Exceptions$ReactContextLost();
    }

    /* renamed from: k */
    public final SharedPreferences m6696k() {
        SharedPreferences sharedPreferences = m6695j().getSharedPreferences("SecureStore", 0);
        AbstractC10379bz0.m10864p(sharedPreferences, "getSharedPreferences(...)");
        return sharedPreferences;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't find top splitter block for handler:B:141:0x0056
        	at jadx.core.utils.BlockUtils.getTopSplitterForHandler(BlockUtils.java:1179)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.collectHandlerRegions(ExcHandlersRegionMaker.java:53)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.process(ExcHandlersRegionMaker.java:38)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:27)
        */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0066  */
    /* JADX WARN: Type inference failed for: r13v0 */
    /* JADX WARN: Type inference failed for: r13v10 */
    /* JADX WARN: Type inference failed for: r13v20, types: [SO1] */
    /* JADX WARN: Type inference failed for: r13v8 */
    /* JADX WARN: Type inference failed for: r13v9 */
    /* renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m6697l(java.lang.String r18, android.content.SharedPreferences r19, expo.modules.securestore.SecureStoreOptions r20, p000.AbstractC0017AF r21) {
        /*
            Method dump skipped, instructions count: 556
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.SO1.m6697l(java.lang.String, android.content.SharedPreferences, expo.modules.securestore.SecureStoreOptions, AF):java.lang.Object");
    }

    /* renamed from: m */
    public final void m6698m(String str, String str2) {
        KeyStore keyStore = this.f13854d;
        if (keyStore == null) {
            AbstractC10379bz0.m10851d0("keyStore");
            throw null;
        }
        keyStore.deleteEntry(str);
        SharedPreferences m6696k = m6696k();
        Map<String, ?> all = m6696k.getAll();
        AbstractC10379bz0.m10864p(all, "getAll(...)");
        for (Map.Entry<String, ?> entry : all.entrySet()) {
            String key = entry.getKey();
            Object value = entry.getValue();
            String str3 = value instanceof String ? (String) value : null;
            if (str3 != null) {
                try {
                    JSONObject jSONObject = new JSONObject(str3);
                    String optString = jSONObject.optString("keystoreAlias");
                    if (optString != null && jSONObject.optBoolean("requireAuthentication", false) && AbstractC10379bz0.m10859k(str2, optString)) {
                        m6696k.edit().remove(key).apply();
                        AbstractC6925S.m30769z("ExpoSecureStore", "Removing entry: " + key + " due to the encryption key being deleted");
                    }
                } catch (JSONException unused) {
                }
            }
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(13:0|1|(2:3|(9:5|6|7|8|(1:(1:(2:12|13)(2:15|16))(4:17|18|19|20))(2:48|(3:50|(2:52|53)|27)(5:54|(2:73|74)|56|57|(7:59|60|61|62|63|(1:65)|34)(2:70|71)))|21|22|(2:24|25)|27))|82|6|7|8|(0)(0)|21|22|(0)|27|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x011f, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0120, code lost:
    
        r3 = r7;
     */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0113 A[Catch: CodedException -> 0x005c, Exception -> 0x00ac, GeneralSecurityException -> 0x00af, KeyPermanentlyInvalidatedException -> 0x011f, TRY_LEAVE, TryCatch #0 {CodedException -> 0x005c, blocks: (B:19:0x004f, B:22:0x00f9, B:24:0x0113, B:74:0x009c, B:57:0x00b7, B:59:0x00d3, B:62:0x00ea, B:70:0x0129, B:71:0x012e), top: B:8:0x0031 }] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x006b  */
    /* renamed from: o */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m6699o(java.lang.String r19, java.lang.String r20, expo.modules.securestore.SecureStoreOptions r21, boolean r22, p000.AbstractC0017AF r23) {
        /*
            Method dump skipped, instructions count: 380
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.SO1.m6699o(java.lang.String, java.lang.String, expo.modules.securestore.SecureStoreOptions, boolean, AF):java.lang.Object");
    }
}
