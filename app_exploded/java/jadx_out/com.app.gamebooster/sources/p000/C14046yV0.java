package p000;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.security.keystore.KeyGenParameterSpec;
import android.util.Log;
import android.webkit.WebView;
import com.google.android.gms.stats.CodePackage;
import com.unity3d.services.UnityAdsConstants;
import expo.modules.securestore.SecureStoreOptions;
import io.sentry.android.core.AbstractC6925S;
import java.io.File;
import java.io.IOException;
import java.net.URI;
import java.security.KeyStore;
import java.security.UnrecoverableEntryException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import javax.crypto.KeyGenerator;
import org.chromium.support_lib_boundary.ProfileStoreBoundaryInterface;
import org.chromium.support_lib_boundary.StaticsBoundaryInterface;
import org.chromium.support_lib_boundary.WebViewProviderBoundaryInterface;
import org.chromium.support_lib_boundary.WebkitToCompatConverterBoundaryInterface;

/* renamed from: yV0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C14046yV0 implements DU1, InterfaceC11991ls2, O10, MF0, InterfaceC0719Kh, W01, InterfaceC9469Pc1, DD1, InterfaceC0232DV, InterfaceC13169t40, SH1, InterfaceC11192gy0 {

    /* renamed from: b */
    public static final C0250Dn f61191b = new C0250Dn(-1.0f, -1.0f);

    /* renamed from: c */
    public static final C0250Dn f61192c = new C0250Dn(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -1.0f);

    /* renamed from: d */
    public static final C0250Dn f61193d = new C0250Dn(1.0f, -1.0f);

    /* renamed from: e */
    public static final C0250Dn f61194e = new C0250Dn(-1.0f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);

    /* renamed from: f */
    public static final C0250Dn f61195f = new C0250Dn(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);

    /* renamed from: g */
    public static final C0250Dn f61196g = new C0250Dn(1.0f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);

    /* renamed from: h */
    public static final C0250Dn f61197h = new C0250Dn(-1.0f, 1.0f);

    /* renamed from: i */
    public static final C0250Dn f61198i = new C0250Dn(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f);

    /* renamed from: j */
    public static final C0250Dn f61199j = new C0250Dn(1.0f, 1.0f);

    /* renamed from: k */
    public static final C0184Cn f61200k = new C0184Cn(-1.0f);

    /* renamed from: l */
    public static final C0184Cn f61201l = new C0184Cn(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);

    /* renamed from: m */
    public static final C0184Cn f61202m = new C0184Cn(1.0f);

    /* renamed from: n */
    public static final C0117Bn f61203n = new C0117Bn(-1.0f);

    /* renamed from: o */
    public static final C0117Bn f61204o = new C0117Bn(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);

    /* renamed from: p */
    public static final C0117Bn f61205p = new C0117Bn(1.0f);

    /* renamed from: q */
    public static final C1273T8 f61206q = new C1273T8(1);

    /* renamed from: r */
    public static final C1273T8 f61207r = new C1273T8(2);

    /* renamed from: s */
    public static final C14046yV0 f61208s = new C14046yV0(3);

    /* renamed from: t */
    public static final String[] f61209t = new String[0];

    /* renamed from: u */
    public static final C14046yV0 f61210u = new C14046yV0(5);

    /* renamed from: v */
    public static final C14046yV0 f61211v = new C14046yV0(6);

    /* renamed from: w */
    public static final C14046yV0 f61212w = new C14046yV0(7);

    /* renamed from: x */
    public static final C14046yV0 f61213x = new C14046yV0(8);

    /* renamed from: y */
    public static final C14046yV0 f61214y = new C14046yV0(9);

    /* renamed from: z */
    public static final C14046yV0 f61215z = new C14046yV0(10);

    /* renamed from: a */
    public final /* synthetic */ int f61216a;

    public /* synthetic */ C14046yV0(int i) {
        this.f61216a = i;
    }

    /* renamed from: j */
    public static int m36104j(double d, double[] dArr) {
        int i = 1;
        while (i < dArr.length - 1 && dArr[i] < d) {
            i++;
        }
        return i - 1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0038, code lost:
    
        if (r21.equals("extend") != false) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x006a, code lost:
    
        if (r22.equals("extend") != false) goto L38;
     */
    /* renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static double m36105l(double r11, double r13, double r15, double r17, double r19, java.lang.String r21, java.lang.String r22) {
        /*
            r0 = r21
            r1 = r22
            int r2 = (r11 > r13 ? 1 : (r11 == r13 ? 0 : -1))
            java.lang.String r3 = "Invalid extrapolation type "
            java.lang.String r4 = "extend"
            java.lang.String r5 = "identity"
            java.lang.String r6 = "clamp"
            r7 = 94742715(0x5a5a8bb, float:1.5578507E-35)
            r8 = -135761730(0xfffffffff7e870be, float:-9.428903E33)
            r9 = -1289044198(0xffffffffb32abf1a, float:-3.9755015E-8)
            if (r2 >= 0) goto L47
            if (r0 == 0) goto L3b
            int r10 = r0.hashCode()
            if (r10 == r9) goto L34
            if (r10 == r8) goto L2d
            if (r10 != r7) goto L3b
            boolean r11 = r0.equals(r6)
            if (r11 == 0) goto L3b
            r11 = r13
            goto L47
        L2d:
            boolean r13 = r0.equals(r5)
            if (r13 == 0) goto L3b
            return r11
        L34:
            boolean r10 = r0.equals(r4)
            if (r10 == 0) goto L3b
            goto L47
        L3b:
            com.facebook.react.bridge.JSApplicationIllegalArgumentException r11 = new com.facebook.react.bridge.JSApplicationIllegalArgumentException
            java.lang.String r12 = "for left extrapolation"
            java.lang.String r12 = p000.AbstractC8323vk.m35203n(r3, r0, r12)
            r11.<init>(r12)
            throw r11
        L47:
            int r0 = (r11 > r15 ? 1 : (r11 == r15 ? 0 : -1))
            if (r0 <= 0) goto L79
            if (r1 == 0) goto L6d
            int r0 = r1.hashCode()
            if (r0 == r9) goto L66
            if (r0 == r8) goto L5f
            if (r0 != r7) goto L6d
            boolean r11 = r1.equals(r6)
            if (r11 == 0) goto L6d
            r11 = r15
            goto L79
        L5f:
            boolean r13 = r1.equals(r5)
            if (r13 == 0) goto L6d
            return r11
        L66:
            boolean r0 = r1.equals(r4)
            if (r0 == 0) goto L6d
            goto L79
        L6d:
            com.facebook.react.bridge.JSApplicationIllegalArgumentException r11 = new com.facebook.react.bridge.JSApplicationIllegalArgumentException
            java.lang.String r12 = "for right extrapolation"
            java.lang.String r12 = p000.AbstractC8323vk.m35203n(r3, r1, r12)
            r11.<init>(r12)
            throw r11
        L79:
            int r0 = (r17 > r19 ? 1 : (r17 == r19 ? 0 : -1))
            if (r0 != 0) goto L7e
            goto L84
        L7e:
            int r0 = (r13 > r15 ? 1 : (r13 == r15 ? 0 : -1))
            if (r0 != 0) goto L86
            if (r2 > 0) goto L85
        L84:
            return r17
        L85:
            return r19
        L86:
            double r0 = r19 - r17
            double r11 = r11 - r13
            double r11 = r11 * r0
            double r13 = r15 - r13
            double r11 = r11 / r13
            double r11 = r11 + r17
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C14046yV0.m36105l(double, double, double, double, double, java.lang.String, java.lang.String):double");
    }

    /* renamed from: n */
    private final void m36106n(InterfaceC6464dx interfaceC6464dx, ArrayList arrayList) {
    }

    @Override // p000.MF0
    /* renamed from: C */
    public KeyStore.Entry mo4702C(KeyStore keyStore, SecureStoreOptions secureStoreOptions) {
        AbstractC10379bz0.m10865q(keyStore, "keyStore");
        AbstractC10379bz0.m10865q(secureStoreOptions, "options");
        String mo4703k = mo4703k(secureStoreOptions, secureStoreOptions.getRequireAuthentication());
        KeyGenParameterSpec build = new KeyGenParameterSpec.Builder(mo4703k, 3).setKeySize(256).setBlockModes(CodePackage.GCM).setEncryptionPaddings("NoPadding").setUserAuthenticationRequired(secureStoreOptions.getRequireAuthentication()).build();
        AbstractC10379bz0.m10864p(build, "build(...)");
        KeyGenerator keyGenerator = KeyGenerator.getInstance("AES", keyStore.getProvider());
        keyGenerator.init(build);
        keyGenerator.generateKey();
        KeyStore.Entry entry = keyStore.getEntry(mo4703k, null);
        KeyStore.SecretKeyEntry secretKeyEntry = entry instanceof KeyStore.SecretKeyEntry ? (KeyStore.SecretKeyEntry) entry : null;
        if (secretKeyEntry != null) {
            return secretKeyEntry;
        }
        throw new UnrecoverableEntryException("Could not retrieve the newly generated secret key entry");
    }

    @Override // p000.W01
    /* renamed from: G */
    public V01 mo8G(C1320Ts c1320Ts) {
        return new Ui2(1);
    }

    @Override // p000.O10
    /* renamed from: a */
    public void mo5107a(InterfaceC6464dx interfaceC6464dx, ArrayList arrayList) {
        switch (this.f61216a) {
            case 8:
                throw new IllegalStateException("Incomplete hierarchy for class " + interfaceC6464dx.getName() + ", unresolved classes " + arrayList);
            default:
                return;
        }
    }

    @Override // p000.InterfaceC0232DV
    /* renamed from: b */
    public void mo1522b() {
    }

    @Override // p000.O10
    /* renamed from: c */
    public void mo5108c(InterfaceC7703mt interfaceC7703mt) {
        switch (this.f61216a) {
            case 8:
                AbstractC10379bz0.m10865q(interfaceC7703mt, "descriptor");
                throw new IllegalStateException("Cannot infer visibility for " + interfaceC7703mt);
            default:
                if (interfaceC7703mt == null) {
                    throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "descriptor", "kotlin/reflect/jvm/internal/impl/serialization/deserialization/ErrorReporter$1", "reportCannotInferVisibility"));
                }
                return;
        }
    }

    @Override // p000.InterfaceC11192gy0
    public Object convert(Object obj) {
        EnumC7960qT m33536a = EnumC7960qT.m33536a(((Integer) obj).intValue());
        return m33536a == null ? EnumC7960qT.UNRECOGNIZED : m33536a;
    }

    @Override // p000.InterfaceC11991ls2
    public WebViewProviderBoundaryInterface createWebView(WebView webView) {
        throw new UnsupportedOperationException("This should never happen, if this method was called it means we're trying to reach into WebView APK code on an incompatible device. This most likely means the current method is being called too early, or is being called on start-up rather than lazily");
    }

    @Override // p000.InterfaceC11991ls2
    /* renamed from: e */
    public String[] mo1580e() {
        return f61209t;
    }

    @Override // p000.InterfaceC0719Kh
    /* renamed from: f */
    public void mo3276f(InterfaceC2015cR interfaceC2015cR, int i, int[] iArr, int[] iArr2) {
        AbstractC0785Lh.m4468c(i, iArr, iArr2, false);
    }

    @Override // p000.InterfaceC0232DV
    /* renamed from: g */
    public void mo1523g(InterfaceC0655Jo interfaceC0655Jo, Bitmap bitmap) {
    }

    @Override // p000.InterfaceC11991ls2
    public ProfileStoreBoundaryInterface getProfileStore() {
        throw new UnsupportedOperationException("This should never happen, if this method was called it means we're trying to reach into WebView APK code on an incompatible device. This most likely means the current method is being called too early, or is being called on start-up rather than lazily");
    }

    @Override // p000.InterfaceC11991ls2
    public StaticsBoundaryInterface getStatics() {
        throw new UnsupportedOperationException("This should never happen, if this method was called it means we're trying to reach into WebView APK code on an incompatible device. This most likely means the current method is being called too early, or is being called on start-up rather than lazily");
    }

    @Override // p000.DD1
    public AbstractC13206tI0 getType() {
        throw new IllegalStateException("This method should not be called");
    }

    @Override // p000.InterfaceC11991ls2
    public WebkitToCompatConverterBoundaryInterface getWebkitToCompatConverter() {
        throw new UnsupportedOperationException("This should never happen, if this method was called it means we're trying to reach into WebView APK code on an incompatible device. This most likely means the current method is being called too early, or is being called on start-up rather than lazily");
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object m36107h(java.lang.String r6, java.security.KeyStore.SecretKeyEntry r7, boolean r8, java.lang.String r9, p000.C11437iV1 r10, p000.AbstractC0017AF r11) {
        /*
            r5 = this;
            boolean r0 = r11 instanceof p000.C7776o
            if (r0 == 0) goto L13
            r0 = r11
            o r0 = (p000.C7776o) r0
            int r1 = r0.f53691j
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f53691j = r1
            goto L18
        L13:
            o r0 = new o
            r0.<init>(r5, r11)
        L18:
            java.lang.Object r11 = r0.f53689h
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r0.f53691j
            r3 = 1
            if (r2 == 0) goto L36
            if (r2 != r3) goto L2e
            javax.crypto.spec.GCMParameterSpec r6 = r0.f53688g
            java.lang.String r7 = r0.f53687f
            p000.AbstractC13426uh0.m34954S(r11)
            r4 = r7
            r7 = r6
            r6 = r4
            goto L5f
        L2e:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L36:
            p000.AbstractC13426uh0.m34954S(r11)
            javax.crypto.SecretKey r7 = r7.getSecretKey()
            java.lang.String r11 = "AES/GCM/NoPadding"
            javax.crypto.Cipher r11 = javax.crypto.Cipher.getInstance(r11)
            r11.init(r3, r7)
            java.security.AlgorithmParameters r7 = r11.getParameters()
            java.lang.Class<javax.crypto.spec.GCMParameterSpec> r2 = javax.crypto.spec.GCMParameterSpec.class
            java.security.spec.AlgorithmParameterSpec r7 = r7.getParameterSpec(r2)
            javax.crypto.spec.GCMParameterSpec r7 = (javax.crypto.spec.GCMParameterSpec) r7
            r0.f53687f = r6
            r0.f53688g = r7
            r0.f53691j = r3
            java.lang.Object r11 = r10.m30298d(r11, r8, r9, r0)
            if (r11 != r1) goto L5f
            return r1
        L5f:
            javax.crypto.Cipher r11 = (javax.crypto.Cipher) r11
            p000.AbstractC10379bz0.m10862n(r7)
            java.lang.String r8 = "plaintextValue"
            p000.AbstractC10379bz0.m10865q(r6, r8)
            java.lang.String r8 = "cipher"
            p000.AbstractC10379bz0.m10865q(r11, r8)
            java.nio.charset.Charset r8 = java.nio.charset.StandardCharsets.UTF_8
            java.lang.String r9 = "UTF_8"
            p000.AbstractC10379bz0.m10864p(r8, r9)
            byte[] r6 = r6.getBytes(r8)
            java.lang.String r8 = "getBytes(...)"
            p000.AbstractC10379bz0.m10864p(r6, r8)
            byte[] r6 = r11.doFinal(r6)
            r8 = 2
            java.lang.String r6 = android.util.Base64.encodeToString(r6, r8)
            byte[] r9 = r7.getIV()
            java.lang.String r8 = android.util.Base64.encodeToString(r9, r8)
            int r7 = r7.getTLen()
            org.json.JSONObject r9 = new org.json.JSONObject
            r9.<init>()
            java.lang.String r10 = "ct"
            org.json.JSONObject r6 = r9.put(r10, r6)
            java.lang.String r9 = "iv"
            org.json.JSONObject r6 = r6.put(r9, r8)
            java.lang.String r8 = "tlen"
            org.json.JSONObject r6 = r6.put(r8, r7)
            java.lang.String r7 = "put(...)"
            p000.AbstractC10379bz0.m10864p(r6, r7)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C14046yV0.m36107h(java.lang.String, java.security.KeyStore$SecretKeyEntry, boolean, java.lang.String, iV1, AF):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object m36108i(java.lang.String r9, org.json.JSONObject r10, java.security.KeyStore.SecretKeyEntry r11, expo.modules.securestore.SecureStoreOptions r12, p000.C11437iV1 r13, p000.AbstractC0017AF r14) {
        /*
            r8 = this;
            boolean r0 = r14 instanceof p000.C7861p
            if (r0 == 0) goto L13
            r0 = r14
            p r0 = (p000.C7861p) r0
            int r1 = r0.f54519i
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f54519i = r1
            goto L18
        L13:
            p r0 = new p
            r0.<init>(r8, r14)
        L18:
            java.lang.Object r14 = r0.f54517g
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r0.f54519i
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            byte[] r9 = r0.f54516f
            p000.AbstractC13426uh0.m34954S(r14)
            goto L7e
        L29:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L31:
            p000.AbstractC13426uh0.m34954S(r14)
            java.lang.String r14 = "ct"
            java.lang.String r14 = r10.getString(r14)
            java.lang.String r2 = "iv"
            java.lang.String r2 = r10.getString(r2)
            java.lang.String r4 = "tlen"
            int r4 = r10.getInt(r4)
            r5 = 0
            byte[] r14 = android.util.Base64.decode(r14, r5)
            byte[] r2 = android.util.Base64.decode(r2, r5)
            javax.crypto.spec.GCMParameterSpec r5 = new javax.crypto.spec.GCMParameterSpec
            r5.<init>(r4, r2)
            java.lang.String r2 = "AES/GCM/NoPadding"
            javax.crypto.Cipher r2 = javax.crypto.Cipher.getInstance(r2)
            java.lang.String r6 = "requireAuthentication"
            boolean r10 = r10.optBoolean(r6)
            r6 = 96
            if (r4 < r6) goto L96
            r9 = 2
            javax.crypto.SecretKey r11 = r11.getSecretKey()
            r2.init(r9, r11, r5)
            java.lang.String r9 = r12.getAuthenticationPrompt()
            r0.f54516f = r14
            r0.f54519i = r3
            java.lang.Object r9 = r13.m30298d(r2, r10, r9, r0)
            if (r9 != r1) goto L7b
            return r1
        L7b:
            r7 = r14
            r14 = r9
            r9 = r7
        L7e:
            javax.crypto.Cipher r14 = (javax.crypto.Cipher) r14
            byte[] r9 = r14.doFinal(r9)
            java.lang.String r10 = "doFinal(...)"
            p000.AbstractC10379bz0.m10864p(r9, r10)
            java.nio.charset.Charset r10 = java.nio.charset.StandardCharsets.UTF_8
            java.lang.String r11 = "UTF_8"
            p000.AbstractC10379bz0.m10864p(r10, r11)
            java.lang.String r11 = new java.lang.String
            r11.<init>(r9, r10)
            return r11
        L96:
            expo.modules.securestore.DecryptException r10 = new expo.modules.securestore.DecryptException
            java.lang.String r11 = r12.getKeychainService()
            r12 = 0
            java.lang.String r13 = "Authentication tag length must be at least 96 bits long"
            r10.<init>(r13, r9, r11, r12)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C14046yV0.m36108i(java.lang.String, org.json.JSONObject, java.security.KeyStore$SecretKeyEntry, expo.modules.securestore.SecureStoreOptions, iV1, AF):java.lang.Object");
    }

    @Override // p000.MF0
    /* renamed from: k */
    public String mo4703k(SecureStoreOptions secureStoreOptions, boolean z) {
        AbstractC10379bz0.m10865q(secureStoreOptions, "options");
        return AbstractC8323vk.m35212w(mo4704y(secureStoreOptions), ":", z ? "keystoreAuthenticated" : "keystoreUnauthenticated");
    }

    @Override // p000.DU1
    public void lock() {
    }

    @Override // p000.J00
    /* renamed from: m */
    public boolean mo3362m(Object obj, File file, C8721Bg1 c8721Bg1) {
        try {
            AbstractC6656gs.m29853d(((C8666Ag0) ((C13260tg0) ((JH1) obj).get()).f57889a.f5867b).f417a.f2733d.asReadOnlyBuffer(), file);
            return true;
        } catch (IOException e) {
            if (!Log.isLoggable("GifEncoder", 5)) {
                return false;
            }
            AbstractC6925S.m30742A("GifEncoder", "Failed to encode GIF drawable data", e);
            return false;
        }
    }

    /* renamed from: o */
    public void m36109o(C10251bA2 c10251bA2, float f) {
        NJ1 nj1 = (NJ1) ((Drawable) c10251bA2.f21691a);
        C0523Hu c0523Hu = (C0523Hu) c10251bA2.f21692b;
        boolean useCompatPadding = c0523Hu.getUseCompatPadding();
        boolean preventCornerOverlap = c0523Hu.getPreventCornerOverlap();
        if (f != nj1.f10054e || nj1.f10055f != useCompatPadding || nj1.f10056g != preventCornerOverlap) {
            nj1.f10054e = f;
            nj1.f10055f = useCompatPadding;
            nj1.f10056g = preventCornerOverlap;
            nj1.m4930b(null);
            nj1.invalidateSelf();
        }
        if (!c0523Hu.getUseCompatPadding()) {
            c10251bA2.m10608T(0, 0, 0, 0);
            return;
        }
        NJ1 nj12 = (NJ1) ((Drawable) c10251bA2.f21691a);
        float f2 = nj12.f10054e;
        float f3 = nj12.f10050a;
        int ceil = (int) Math.ceil(OJ1.m5193a(f2, f3, c0523Hu.getPreventCornerOverlap()));
        int ceil2 = (int) Math.ceil(OJ1.m5194b(f2, f3, c0523Hu.getPreventCornerOverlap()));
        c10251bA2.m10608T(ceil, ceil2, ceil, ceil2);
    }

    @Override // p000.SH1
    /* renamed from: p */
    public int mo3365p(C8721Bg1 c8721Bg1) {
        return 1;
    }

    @Override // p000.InterfaceC13169t40
    /* renamed from: q */
    public Object mo6961q(Object obj) {
        switch (this.f61216a) {
            case 22:
                C1691ZX c1691zx = (C1691ZX) obj;
                if (c1691zx != null) {
                    return Double.valueOf(C1691ZX.m9004j(c1691zx.f19394a, EnumC6439dY.f43422e));
                }
                return null;
            default:
                URI uri = (URI) obj;
                if (uri == null) {
                    return null;
                }
                String uri2 = uri.toString();
                AbstractC10379bz0.m10864p(uri2, "toString(...)");
                return uri2;
        }
    }

    public String toString() {
        switch (this.f61216a) {
            case 12:
                return "Arrangement#Bottom";
            default:
                return super.toString();
        }
    }

    @Override // p000.DU1
    public void unlock() {
    }

    @Override // p000.InterfaceC9469Pc1
    /* renamed from: w */
    public Object mo5470w() {
        return new ArrayDeque();
    }

    @Override // p000.MF0
    /* renamed from: y */
    public String mo4704y(SecureStoreOptions secureStoreOptions) {
        AbstractC10379bz0.m10865q(secureStoreOptions, "options");
        return AbstractC8323vk.m35202m("AES/GCM/NoPadding:", secureStoreOptions.getKeychainService());
    }

    public C14046yV0(int i, int i2) {
        this.f61216a = 27;
    }
}
