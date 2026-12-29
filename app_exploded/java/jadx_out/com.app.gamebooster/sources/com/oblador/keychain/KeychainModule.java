package com.oblador.keychain;

import android.os.Build;
import android.util.Log;
import com.applovin.sdk.AppLovinEventParameters;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.BaseJavaModule;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.ReadableMap;
import com.ironsource.C3766ac;
import com.ironsource.C5126m4;
import com.oblador.keychain.exceptions.CryptoFailedException;
import com.oblador.keychain.exceptions.KeyStoreAccessException;
import com.vungle.ads.internal.protos.Sdk;
import io.sentry.android.core.AbstractC6925S;
import java.security.GeneralSecurityException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlinx.coroutines.sync.Mutex;
import p000.AbstractC0459Gw;
import p000.AbstractC0492HP;
import p000.AbstractC0624JU;
import p000.AbstractC10356br1;
import p000.AbstractC10379bz0;
import p000.AbstractC11188gw2;
import p000.AbstractC11621je0;
import p000.AbstractC13263th0;
import p000.AbstractC1609YI;
import p000.AbstractC1676ZI;
import p000.AbstractC7626li;
import p000.AbstractC8272uz;
import p000.AbstractC9327Mm1;
import p000.C0088BK;
import p000.C0154CK;
import p000.C0193Cw;
import p000.C0259Dw;
import p000.C0323Ew;
import p000.C0495HS;
import p000.C0525Hw;
import p000.C0588Iw;
import p000.C0663Jw;
import p000.C10037Zq1;
import p000.C11537j41;
import p000.C12063mI1;
import p000.C12391oI1;
import p000.C12555pI1;
import p000.C13783wr1;
import p000.C7632lo;
import p000.C8224uF;
import p000.C9076Hw0;
import p000.E12;
import p000.InterfaceC0388Fw;
import p000.InterfaceC11737kI1;
import p000.InterfaceC1218SG;
import p000.InterfaceC13840xA1;
import p000.InterfaceC13946xr1;
import p000.InterfaceC8489yF;
import p000.MG0;
import p000.OG0;
import p000.QG0;
import p000.TO1;

@InterfaceC13840xA1(name = KeychainModule.KEYCHAIN_MODULE)
@Metadata(m32049d1 = {"\u0000\u009e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u001e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010%\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u0000 i2\u00020\u0001:\u0001jB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001b\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\r0\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ1\u0010\u0016\u001a\u00020\t2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u0014H\u0007¢\u0006\u0004\b\u0016\u0010\u0017J!\u0010\u0018\u001a\u00020\t2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0015\u001a\u00020\u0014H\u0007¢\u0006\u0004\b\u0018\u0010\u0019J!\u0010\u001a\u001a\u00020\t2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0015\u001a\u00020\u0014H\u0007¢\u0006\u0004\b\u001a\u0010\u0019J!\u0010\u001b\u001a\u00020\t2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0015\u001a\u00020\u0014H\u0007¢\u0006\u0004\b\u001b\u0010\u0019J\u001f\u0010\u001c\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u0014H\u0007¢\u0006\u0004\b\u001c\u0010\u0019J!\u0010\u001d\u001a\u00020\t2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0015\u001a\u00020\u0014H\u0007¢\u0006\u0004\b\u001d\u0010\u0019J9\u0010\u001f\u001a\u00020\t2\u0006\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u00062\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0015\u001a\u00020\u0014H\u0007¢\u0006\u0004\b\u001f\u0010 J)\u0010!\u001a\u00020\t2\u0006\u0010\u001e\u001a\u00020\u00062\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0015\u001a\u00020\u0014H\u0007¢\u0006\u0004\b!\u0010\"J\u001f\u0010#\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u0014H\u0007¢\u0006\u0004\b#\u0010\u0019J\u0017\u0010$\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\u0014H\u0007¢\u0006\u0004\b$\u0010%J\u0017\u0010&\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\u0014H\u0007¢\u0006\u0004\b&\u0010%J!\u0010'\u001a\u00020\t2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0015\u001a\u00020\u0014H\u0007¢\u0006\u0004\b'\u0010\u0019J\u001d\u0010,\u001a\u00020+2\u0006\u0010)\u001a\u00020(2\u0006\u0010*\u001a\u00020(¢\u0006\u0004\b,\u0010-J\u0019\u0010/\u001a\u0004\u0018\u00010+2\b\b\u0001\u0010.\u001a\u00020\u0006¢\u0006\u0004\b/\u00100J9\u00102\u001a\u00020\t2\u0006\u00101\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u00062\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b2\u0010 J\u0019\u00103\u001a\u00020+2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0004\b3\u00104J)\u00105\u001a\u00020\t2\u0006\u00101\u001a\u00020\u00062\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b5\u0010\"J\u0015\u00107\u001a\b\u0012\u0004\u0012\u00020\u000606H\u0002¢\u0006\u0004\b7\u00108J\u001f\u00109\u001a\u00020\t2\u0006\u00101\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b9\u0010:J\u0017\u0010<\u001a\u00020\t2\u0006\u0010;\u001a\u00020+H\u0002¢\u0006\u0004\b<\u0010=J0\u0010D\u001a\u00020C2\u0006\u00101\u001a\u00020\u00062\u0006\u0010>\u001a\u00020+2\u0006\u0010@\u001a\u00020?2\u0006\u0010B\u001a\u00020AH\u0082@¢\u0006\u0004\bD\u0010EJ0\u0010G\u001a\u00020C2\u0006\u00101\u001a\u00020\u00062\u0006\u0010F\u001a\u00020+2\u0006\u0010@\u001a\u00020?2\u0006\u0010B\u001a\u00020AH\u0082@¢\u0006\u0004\bG\u0010EJ@\u0010K\u001a\u00020J2\u0006\u00101\u001a\u00020\u00062\u0006\u0010F\u001a\u00020+2\u0006\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u00062\u0006\u0010I\u001a\u00020H2\u0006\u0010B\u001a\u00020AH\u0082@¢\u0006\u0004\bK\u0010LJ\u001f\u0010N\u001a\u00020M2\u0006\u0010>\u001a\u00020+2\u0006\u0010B\u001a\u00020AH\u0002¢\u0006\u0004\bN\u0010OJ8\u0010T\u001a\u00020\t2\u0006\u0010P\u001a\u00020\u00062\u0006\u0010Q\u001a\u00020+2\u0006\u0010R\u001a\u00020+2\u0006\u0010S\u001a\u00020C2\u0006\u0010B\u001a\u00020AH\u0082@¢\u0006\u0004\bT\u0010UJ\u001f\u0010'\u001a\u00020H2\u0006\u0010)\u001a\u00020(2\u0006\u0010*\u001a\u00020(H\u0002¢\u0006\u0004\b'\u0010VR \u0010X\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020+0W8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bX\u0010YR\u0014\u0010[\u001a\u00020Z8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b[\u0010\\R\u0014\u0010^\u001a\u00020]8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b^\u0010_R\u0014\u0010a\u001a\u00020`8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\ba\u0010bR\u0011\u0010c\u001a\u00020(8F¢\u0006\u0006\u001a\u0004\bc\u0010dR\u0011\u0010e\u001a\u00020(8F¢\u0006\u0006\u001a\u0004\be\u0010dR\u0011\u0010f\u001a\u00020(8F¢\u0006\u0006\u001a\u0004\bf\u0010dR\u0011\u0010g\u001a\u00020(8F¢\u0006\u0006\u001a\u0004\bg\u0010dR\u0011\u0010h\u001a\u00020(8F¢\u0006\u0006\u001a\u0004\bh\u0010d¨\u0006k"}, m32050d2 = {"Lcom/oblador/keychain/KeychainModule;", "Lcom/facebook/react/bridge/ReactContextBaseJavaModule;", "Lcom/facebook/react/bridge/ReactApplicationContext;", "reactContext", "<init>", "(Lcom/facebook/react/bridge/ReactApplicationContext;)V", "", "getName", "()Ljava/lang/String;", "LTi2;", "invalidate", "()V", "", "", "getConstants", "()Ljava/util/Map;", "Lcom/facebook/react/bridge/ReadableMap;", "options", AppLovinEventParameters.USER_ACCOUNT_IDENTIFIER, "password", "Lcom/facebook/react/bridge/Promise;", BaseJavaModule.METHOD_TYPE_PROMISE, "setGenericPasswordForOptions", "(Lcom/facebook/react/bridge/ReadableMap;Ljava/lang/String;Ljava/lang/String;Lcom/facebook/react/bridge/Promise;)V", "getAllGenericPasswordServices", "(Lcom/facebook/react/bridge/ReadableMap;Lcom/facebook/react/bridge/Promise;)V", "getGenericPasswordForOptions", "resetGenericPasswordForOptions", "hasInternetCredentialsForOptions", "hasGenericPasswordForOptions", C3766ac.f30452a, "setInternetCredentialsForServer", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;Lcom/facebook/react/bridge/Promise;)V", "getInternetCredentialsForServer", "(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;Lcom/facebook/react/bridge/Promise;)V", "resetInternetCredentialsForOptions", "isPasscodeAuthAvailable", "(Lcom/facebook/react/bridge/Promise;)V", "getSupportedBiometryType", "getSecurityLevel", "", "useBiometry", "usePasscode", "LFw;", "getCipherStorageForCurrentAPILevel", "(ZZ)LFw;", "knownName", "getCipherStorageByName", "(Ljava/lang/String;)LFw;", "alias", "setGenericPassword", "getSelectedStorage", "(Lcom/facebook/react/bridge/ReadableMap;)LFw;", "getGenericPassword", "", "doGetAllGenericPasswordServices", "()Ljava/util/Collection;", "resetGenericPassword", "(Ljava/lang/String;Lcom/facebook/react/bridge/Promise;)V", "cipherStorage", "addCipherStorageToMap", "(LFw;)V", "current", "Lwr1;", "resultSet", "Llo;", "promptInfo", "LDw;", "decryptCredentials", "(Ljava/lang/String;LFw;Lwr1;Llo;LyF;)Ljava/lang/Object;", C5126m4.a.f35770k, "decryptToResult", "LTO1;", "securityLevel", "LEw;", "encryptToResult", "(Ljava/lang/String;LFw;Ljava/lang/String;Ljava/lang/String;LTO1;Llo;LyF;)Ljava/lang/Object;", "LkI1;", "getInteractiveHandler", "(LFw;Llo;)LkI1;", "service", "newCipherStorage", "oldCipherStorage", "decryptionResult", "migrateCipherStorage", "(Ljava/lang/String;LFw;LFw;LDw;Llo;LyF;)Ljava/lang/Object;", "(ZZ)LTO1;", "", "cipherStorageMap", "Ljava/util/Map;", "Lxr1;", "prefsStorage", "Lxr1;", "LSG;", "coroutineScope", "LSG;", "Lkotlinx/coroutines/sync/Mutex;", "mutex", "Lkotlinx/coroutines/sync/Mutex;", "isFingerprintAuthAvailable", "()Z", "isFaceAuthAvailable", "isIrisAuthAvailable", "isSecureHardwareAvailable", "isPasscodeAvailable", "Companion", "MG0", "react-native-keychain_release"}, m32051k = 1, m32052mv = {2, 2, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class KeychainModule extends ReactContextBaseJavaModule {
    public static final MG0 Companion = new MG0();
    public static final String EMPTY_STRING = "";
    public static final String FACE_SUPPORTED_NAME = "Face";
    public static final String FINGERPRINT_SUPPORTED_NAME = "Fingerprint";
    public static final String IRIS_SUPPORTED_NAME = "Iris";
    public static final String KEYCHAIN_MODULE = "RNKeychainManager";
    private static final String LOG_TAG = "KeychainModule";
    private final Map<String, InterfaceC0388Fw> cipherStorageMap;
    private final InterfaceC1218SG coroutineScope;
    private final Mutex mutex;
    private final InterfaceC13946xr1 prefsStorage;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KeychainModule(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
        AbstractC10379bz0.m10865q(reactApplicationContext, "reactContext");
        this.cipherStorageMap = new HashMap();
        C8224uF m8923b = AbstractC1676ZI.m8923b(AbstractC0624JU.f7176a.plus(AbstractC1609YI.m8520b()));
        this.coroutineScope = m8923b;
        this.mutex = new C11537j41();
        this.prefsStorage = new C9076Hw0(reactApplicationContext, m8923b);
        addCipherStorageToMap(new C0525Hw(reactApplicationContext));
        addCipherStorageToMap(new C0588Iw(reactApplicationContext, false));
        addCipherStorageToMap(new C0588Iw(reactApplicationContext, true));
        addCipherStorageToMap(new C0663Jw(reactApplicationContext));
    }

    private final void addCipherStorageToMap(InterfaceC0388Fw cipherStorage) {
        this.cipherStorageMap.put(cipherStorage.mo2462c(), cipherStorage);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0068, code lost:
    
        if (r12 == r0) goto L28;
     */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object decryptCredentials(java.lang.String r8, p000.InterfaceC0388Fw r9, p000.C13783wr1 r10, p000.C7632lo r11, p000.InterfaceC8489yF r12) throws com.oblador.keychain.exceptions.CryptoFailedException, com.oblador.keychain.exceptions.KeyStoreAccessException {
        /*
            r7 = this;
            boolean r0 = r12 instanceof p000.NG0
            if (r0 == 0) goto L14
            r0 = r12
            NG0 r0 = (p000.NG0) r0
            int r1 = r0.f10047h
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.f10047h = r1
        L12:
            r6 = r0
            goto L1a
        L14:
            NG0 r0 = new NG0
            r0.<init>(r7, r12)
            goto L12
        L1a:
            java.lang.Object r12 = r6.f10045f
            TG r0 = p000.EnumC1281TG.f14601a
            int r1 = r6.f10047h
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L38
            if (r1 == r3) goto L34
            if (r1 != r2) goto L2c
            p000.AbstractC13426uh0.m34954S(r12)
            goto L6b
        L2c:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L34:
            p000.AbstractC13426uh0.m34954S(r12)
            return r12
        L38:
            p000.AbstractC13426uh0.m34954S(r12)
            java.lang.String r12 = r10.f59994c
            java.lang.String r1 = r9.mo2462c()
            boolean r1 = r12.equals(r1)
            if (r1 == 0) goto L56
            r6.f10047h = r3
            r1 = r7
            r2 = r8
            r3 = r9
            r4 = r10
            r5 = r11
            java.lang.Object r8 = r1.decryptToResult(r2, r3, r4, r5, r6)
            if (r8 != r0) goto L55
            goto L6a
        L55:
            return r8
        L56:
            r1 = r2
            r2 = r8
            r8 = r1
            r1 = r7
            r4 = r10
            r5 = r11
            Fw r3 = r7.getCipherStorageByName(r12)
            if (r3 == 0) goto L6e
            r6.f10047h = r8
            java.lang.Object r12 = r1.decryptToResult(r2, r3, r4, r5, r6)
            if (r12 != r0) goto L6b
        L6a:
            return r0
        L6b:
            Dw r12 = (p000.C0259Dw) r12
            return r12
        L6e:
            com.oblador.keychain.exceptions.KeyStoreAccessException r8 = new com.oblador.keychain.exceptions.KeyStoreAccessException
            java.lang.String r9 = "Wrong cipher storage name '"
            java.lang.String r10 = "' or cipher not available"
            java.lang.String r9 = p000.AbstractC8323vk.m35203n(r9, r12, r10)
            r8.<init>(r9)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oblador.keychain.KeychainModule.decryptCredentials(java.lang.String, Fw, wr1, lo, yF):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object decryptToResult(String str, InterfaceC0388Fw interfaceC0388Fw, C13783wr1 c13783wr1, C7632lo c7632lo, InterfaceC8489yF interfaceC8489yF) throws CryptoFailedException {
        InterfaceC11737kI1 interactiveHandler = getInteractiveHandler(interfaceC0388Fw, c7632lo);
        Object obj = c13783wr1.f6810a;
        AbstractC10379bz0.m10862n(obj);
        Object obj2 = c13783wr1.f6811b;
        AbstractC10379bz0.m10862n(obj2);
        TO1 to1 = TO1.f14683a;
        interfaceC0388Fw.mo2464e(interactiveHandler, str, (byte[]) obj, (byte[]) obj2);
        int i = CryptoFailedException.f38449a;
        AbstractC11621je0.m31651L(interactiveHandler.getError());
        if (interactiveHandler.mo31905c() == null) {
            throw new CryptoFailedException("No decryption results and no error. Something deeply wrong!");
        }
        C0259Dw mo31905c = interactiveHandler.mo31905c();
        AbstractC10379bz0.m10862n(mo31905c);
        return mo31905c;
    }

    private final Collection<String> doGetAllGenericPasswordServices() throws KeyStoreAccessException {
        C9076Hw0 c9076Hw0 = (C9076Hw0) this.prefsStorage;
        c9076Hw0.getClass();
        HashSet hashSet = new HashSet();
        C0154CK c0154ck = new C0154CK(c9076Hw0, null);
        C8224uF c8224uF = (C8224uF) c9076Hw0.f6090b;
        Set keySet = ((AbstractC10356br1) AbstractC13263th0.m34699T(c8224uF.f58306a, new C0088BK(c0154ck, null))).mo3409a().keySet();
        ArrayList arrayList = new ArrayList(AbstractC8272uz.m35021t0(keySet, 10));
        Iterator it = keySet.iterator();
        while (it.hasNext()) {
            arrayList.add(((C10037Zq1) it.next()).f19626a);
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            String str = (String) it2.next();
            AbstractC10379bz0.m10865q(str, "key");
            if (E12.m1724k0(str, ":c", false)) {
                hashSet.add((String) ((AbstractC10356br1) AbstractC13263th0.m34699T(c8224uF.f58306a, new C0088BK(new C0154CK(c9076Hw0, null), null))).mo3410b(AbstractC11188gw2.m29889Z(str)));
            }
        }
        ArrayList arrayList2 = new ArrayList(hashSet.size());
        Iterator it3 = hashSet.iterator();
        while (it3.hasNext()) {
            String str2 = (String) it3.next();
            AbstractC10379bz0.m10862n(str2);
            arrayList2.add(getCipherStorageByName(str2));
        }
        HashSet hashSet2 = new HashSet();
        Iterator it4 = arrayList2.iterator();
        while (it4.hasNext()) {
            InterfaceC0388Fw interfaceC0388Fw = (InterfaceC0388Fw) it4.next();
            AbstractC10379bz0.m10862n(interfaceC0388Fw);
            KeyStore m2829s = ((AbstractC0459Gw) interfaceC0388Fw).m2829s();
            try {
                Iterator it5 = new HashSet(Collections.list(m2829s.aliases())).iterator();
                while (it5.hasNext()) {
                    hashSet2.add((String) it5.next());
                }
            } catch (KeyStoreException e) {
                throw new KeyStoreAccessException("Error accessing aliases in keystore " + m2829s, e);
            }
        }
        return hashSet2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object encryptToResult(String str, InterfaceC0388Fw interfaceC0388Fw, String str2, String str3, TO1 to1, C7632lo c7632lo, InterfaceC8489yF interfaceC8489yF) throws CryptoFailedException {
        InterfaceC11737kI1 interactiveHandler = getInteractiveHandler(interfaceC0388Fw, c7632lo);
        interfaceC0388Fw.mo2463d(interactiveHandler, str, str2, str3, to1);
        int i = CryptoFailedException.f38449a;
        AbstractC11621je0.m31651L(interactiveHandler.getError());
        if (interactiveHandler.mo31906e() == null) {
            throw new CryptoFailedException("No decryption results and no error. Something deeply wrong!");
        }
        C0323Ew mo31906e = interactiveHandler.mo31906e();
        AbstractC10379bz0.m10862n(mo31906e);
        return mo31906e;
    }

    private final void getGenericPassword(String alias, ReadableMap options, Promise promise) {
        AbstractC13263th0.m34687G(this.coroutineScope, null, null, new OG0(this, alias, promise, options, null), 3);
    }

    private final InterfaceC11737kI1 getInteractiveHandler(InterfaceC0388Fw current, C7632lo promptInfo) {
        ReactApplicationContext reactApplicationContext = getReactApplicationContext();
        AbstractC10379bz0.m10864p(reactApplicationContext, "getReactApplicationContext(...)");
        AbstractC10379bz0.m10865q(current, C5126m4.a.f35770k);
        AbstractC10379bz0.m10865q(promptInfo, "promptInfo");
        return current.mo2460a() ? (!E12.m1726m0(Build.BRAND, "oneplus", true) || AbstractC7626li.m32285d0(AbstractC11621je0.f50169e, Build.MODEL)) ? new C12063mI1(reactApplicationContext, current, promptInfo) : new C12391oI1(reactApplicationContext, current, promptInfo) : new C12555pI1(0, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final InterfaceC0388Fw getSelectedStorage(ReadableMap options) throws CryptoFailedException {
        String m4705a = MG0.m4705a(Companion, options);
        boolean m4709e = MG0.m4709e(m4705a);
        boolean m4710f = MG0.m4710f(m4705a);
        String string = (options == null || !options.hasKey(C5126m4.a.f35770k)) ? null : options.getString(C5126m4.a.f35770k);
        InterfaceC0388Fw cipherStorageByName = string != null ? getCipherStorageByName(string) : null;
        return cipherStorageByName == null ? getCipherStorageForCurrentAPILevel(m4709e, m4710f) : cipherStorageByName;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't wrap try/catch for region: R(15:0|1|(2:3|(12:5|6|7|(1:(1:10)(2:24|25))(2:26|(2:28|(2:30|(1:32)(1:33))(2:34|35))(2:36|37))|11|(1:13)|14|15|16|(1:18)|20|21))|38|6|7|(0)(0)|11|(0)|14|15|16|(0)|20|21) */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0080 A[Catch: GeneralSecurityException -> 0x0083, TRY_LEAVE, TryCatch #0 {GeneralSecurityException -> 0x0083, blocks: (B:16:0x007a, B:18:0x0080), top: B:15:0x007a }] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object migrateCipherStorage(java.lang.String r10, p000.InterfaceC0388Fw r11, p000.InterfaceC0388Fw r12, p000.C0259Dw r13, p000.C7632lo r14, p000.InterfaceC8489yF r15) throws com.oblador.keychain.exceptions.KeyStoreAccessException, com.oblador.keychain.exceptions.CryptoFailedException, java.lang.IllegalArgumentException {
        /*
            r9 = this;
            boolean r0 = r15 instanceof p000.PG0
            if (r0 == 0) goto L14
            r0 = r15
            PG0 r0 = (p000.PG0) r0
            int r1 = r0.f11461j
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.f11461j = r1
        L12:
            r8 = r0
            goto L1a
        L14:
            PG0 r0 = new PG0
            r0.<init>(r9, r15)
            goto L12
        L1a:
            java.lang.Object r15 = r8.f11459h
            TG r0 = p000.EnumC1281TG.f14601a
            int r1 = r8.f11461j
            r2 = 1
            if (r1 == 0) goto L36
            if (r1 != r2) goto L2e
            Fw r12 = r8.f11458g
            java.lang.String r10 = r8.f11457f
            p000.AbstractC13426uh0.m34954S(r15)
            r1 = r9
            goto L5b
        L2e:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L36:
            p000.AbstractC13426uh0.m34954S(r15)
            java.lang.Object r15 = r13.f6810a
            r4 = r15
            java.lang.String r4 = (java.lang.String) r4
            if (r4 == 0) goto L8f
            java.lang.Object r15 = r13.f6811b
            r5 = r15
            java.lang.String r5 = (java.lang.String) r5
            if (r5 == 0) goto L86
            TO1 r6 = r13.f3016c
            r8.f11457f = r10
            r8.f11458g = r12
            r8.f11461j = r2
            r1 = r9
            r2 = r10
            r3 = r11
            r7 = r14
            java.lang.Object r15 = r1.encryptToResult(r2, r3, r4, r5, r6, r7, r8)
            if (r15 != r0) goto L5a
            return r0
        L5a:
            r10 = r2
        L5b:
            Ew r15 = (p000.C0323Ew) r15
            xr1 r11 = r1.prefsStorage
            Hw0 r11 = (p000.C9076Hw0) r11
            r11.m3350Q(r10, r15)
            Gw r12 = (p000.AbstractC0459Gw) r12
            java.lang.String r11 = r12.mo2824n()
            java.lang.String r13 = "fallback"
            p000.AbstractC10379bz0.m10865q(r11, r13)
            int r13 = r10.length()
            if (r13 != 0) goto L76
            r10 = r11
        L76:
            java.security.KeyStore r11 = r12.m2829s()
            boolean r12 = r11.containsAlias(r10)     // Catch: java.security.GeneralSecurityException -> L83
            if (r12 == 0) goto L83
            r11.deleteEntry(r10)     // Catch: java.security.GeneralSecurityException -> L83
        L83:
            Ti2 r10 = p000.Ti2.f14964a
            return r10
        L86:
            r1 = r9
            java.lang.IllegalArgumentException r10 = new java.lang.IllegalArgumentException
            java.lang.String r11 = "Password cannot be null"
            r10.<init>(r11)
            throw r10
        L8f:
            r1 = r9
            java.lang.IllegalArgumentException r10 = new java.lang.IllegalArgumentException
            java.lang.String r11 = "Username cannot be null"
            r10.<init>(r11)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oblador.keychain.KeychainModule.migrateCipherStorage(java.lang.String, Fw, Fw, Dw, lo, yF):java.lang.Object");
    }

    private final void resetGenericPassword(String alias, Promise promise) {
        InterfaceC0388Fw cipherStorageByName;
        try {
            try {
                C13783wr1 m3336B = ((C9076Hw0) this.prefsStorage).m3336B(alias);
                if (m3336B != null && (cipherStorageByName = getCipherStorageByName(m3336B.f59994c)) != null) {
                    AbstractC0459Gw abstractC0459Gw = (AbstractC0459Gw) cipherStorageByName;
                    String mo2824n = abstractC0459Gw.mo2824n();
                    AbstractC10379bz0.m10865q(mo2824n, "fallback");
                    if (alias.length() != 0) {
                        mo2824n = alias;
                    }
                    KeyStore m2829s = abstractC0459Gw.m2829s();
                    try {
                        if (m2829s.containsAlias(mo2824n)) {
                            m2829s.deleteEntry(mo2824n);
                        }
                    } catch (GeneralSecurityException unused) {
                    }
                }
                ((C9076Hw0) this.prefsStorage).m3345L(alias);
                promise.resolve(Boolean.TRUE);
            } catch (KeyStoreAccessException e) {
                String message = e.getMessage();
                AbstractC10379bz0.m10862n(message);
                AbstractC6925S.m30751h(KEYCHAIN_MODULE, message);
                promise.reject("E_KEYSTORE_ACCESS_ERROR", e);
            }
        } catch (Throwable th) {
            AbstractC6925S.m30752i(KEYCHAIN_MODULE, th.getMessage(), th);
            promise.reject("E_UNKNOWN_ERROR", th);
        }
    }

    private final void setGenericPassword(String alias, String username, String password, ReadableMap options, Promise promise) {
        AbstractC13263th0.m34687G(this.coroutineScope, null, null, new QG0(this, username, password, options, alias, promise, null), 3);
    }

    @ReactMethod
    public final void getAllGenericPasswordServices(ReadableMap options, Promise promise) {
        AbstractC10379bz0.m10865q(promise, BaseJavaModule.METHOD_TYPE_PROMISE);
        try {
            promise.resolve(Arguments.makeNativeArray(doGetAllGenericPasswordServices().toArray(new String[0])));
        } catch (KeyStoreAccessException e) {
            promise.reject("E_KEYSTORE_ACCESS_ERROR", e);
        }
    }

    public final InterfaceC0388Fw getCipherStorageByName(String knownName) {
        AbstractC10379bz0.m10865q(knownName, "knownName");
        return this.cipherStorageMap.get(knownName);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final InterfaceC0388Fw getCipherStorageForCurrentAPILevel(boolean useBiometry, boolean usePasscode) throws CryptoFailedException {
        boolean z = false;
        Object[] objArr = useBiometry && (isFingerprintAuthAvailable() || isFaceAuthAvailable() || isIrisAuthAvailable());
        if (usePasscode && isPasscodeAvailable()) {
            z = true;
        }
        InterfaceC0388Fw interfaceC0388Fw = null;
        for (InterfaceC0388Fw interfaceC0388Fw2 : this.cipherStorageMap.values()) {
            Log.d(KEYCHAIN_MODULE, "Probe cipher storage: ".concat(interfaceC0388Fw2.mo2462c()));
            int i = ((((AbstractC0459Gw) interfaceC0388Fw2).mo2460a() ? 1 : 0) * 1000) + 23;
            if (interfaceC0388Fw == null || i >= ((((AbstractC0459Gw) interfaceC0388Fw).mo2460a() ? 1 : 0) * 1000) + 23) {
                if (!interfaceC0388Fw2.mo2460a() || objArr != false || z) {
                    interfaceC0388Fw = interfaceC0388Fw2;
                }
            }
        }
        if (interfaceC0388Fw == null) {
            throw new CryptoFailedException(AbstractC9327Mm1.m4805l(Build.VERSION.SDK_INT, "Unsupported Android SDK "));
        }
        Log.d(KEYCHAIN_MODULE, "Selected storage: ".concat(interfaceC0388Fw.mo2462c()));
        return interfaceC0388Fw;
    }

    @Override // com.facebook.react.bridge.BaseJavaModule
    public Map<String, Object> getConstants() {
        HashMap hashMap = new HashMap();
        TO1 to1 = TO1.f14683a;
        hashMap.put(String.format("SECURITY_LEVEL_%s", Arrays.copyOf(new Object[]{"ANY"}, 1)), "ANY");
        TO1 to12 = TO1.f14683a;
        hashMap.put(String.format("SECURITY_LEVEL_%s", Arrays.copyOf(new Object[]{"SECURE_SOFTWARE"}, 1)), "SECURE_SOFTWARE");
        TO1 to13 = TO1.f14683a;
        hashMap.put(String.format("SECURITY_LEVEL_%s", Arrays.copyOf(new Object[]{"SECURE_HARDWARE"}, 1)), "SECURE_HARDWARE");
        return hashMap;
    }

    @ReactMethod
    public final void getGenericPasswordForOptions(ReadableMap options, Promise promise) {
        AbstractC10379bz0.m10865q(promise, BaseJavaModule.METHOD_TYPE_PROMISE);
        getGenericPassword(MG0.m4708d(Companion, options), options, promise);
    }

    @ReactMethod
    public final void getInternetCredentialsForServer(String server, ReadableMap options, Promise promise) {
        AbstractC10379bz0.m10865q(server, C3766ac.f30452a);
        AbstractC10379bz0.m10865q(promise, BaseJavaModule.METHOD_TYPE_PROMISE);
        getGenericPassword(server, options, promise);
    }

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return KEYCHAIN_MODULE;
    }

    @ReactMethod
    public final void getSecurityLevel(ReadableMap options, Promise promise) {
        AbstractC10379bz0.m10865q(promise, BaseJavaModule.METHOD_TYPE_PROMISE);
        String m4705a = MG0.m4705a(Companion, options);
        promise.resolve(getSecurityLevel(MG0.m4709e(m4705a), MG0.m4710f(m4705a)).name());
    }

    @ReactMethod
    public final void getSupportedBiometryType(Promise promise) {
        AbstractC10379bz0.m10865q(promise, BaseJavaModule.METHOD_TYPE_PROMISE);
        try {
            ReactApplicationContext reactApplicationContext = getReactApplicationContext();
            AbstractC10379bz0.m10864p(reactApplicationContext, "getReactApplicationContext(...)");
            String str = null;
            if (C0495HS.m3151A(reactApplicationContext).m3184p(15) == 0) {
                if (isFingerprintAuthAvailable()) {
                    str = FINGERPRINT_SUPPORTED_NAME;
                } else if (isFaceAuthAvailable()) {
                    str = FACE_SUPPORTED_NAME;
                } else if (isIrisAuthAvailable()) {
                    str = IRIS_SUPPORTED_NAME;
                }
            }
            promise.resolve(str);
        } catch (Exception e) {
            AbstractC6925S.m30752i(KEYCHAIN_MODULE, e.getMessage(), e);
            promise.reject("E_SUPPORTED_BIOMETRY_ERROR", e);
        } catch (Throwable th) {
            AbstractC6925S.m30752i(KEYCHAIN_MODULE, th.getMessage(), th);
            promise.reject("E_UNKNOWN_ERROR", th);
        }
    }

    @ReactMethod
    public final void hasGenericPasswordForOptions(ReadableMap options, Promise promise) {
        AbstractC10379bz0.m10865q(promise, BaseJavaModule.METHOD_TYPE_PROMISE);
        String m4708d = MG0.m4708d(Companion, options);
        if (((C9076Hw0) this.prefsStorage).m3336B(m4708d) != null) {
            promise.resolve(Boolean.TRUE);
        } else {
            AbstractC6925S.m30751h(KEYCHAIN_MODULE, "No entry found for service: ".concat(m4708d));
            promise.resolve(Boolean.FALSE);
        }
    }

    @ReactMethod
    public final void hasInternetCredentialsForOptions(ReadableMap options, Promise promise) {
        AbstractC10379bz0.m10865q(options, "options");
        AbstractC10379bz0.m10865q(promise, BaseJavaModule.METHOD_TYPE_PROMISE);
        String string = options.getString(C3766ac.f30452a);
        Companion.getClass();
        if (string == null) {
            string = "";
        }
        if (((C9076Hw0) this.prefsStorage).m3336B(string) != null) {
            promise.resolve(Boolean.TRUE);
        } else {
            AbstractC6925S.m30751h(KEYCHAIN_MODULE, "No entry found for service: ".concat(string));
            promise.resolve(Boolean.FALSE);
        }
    }

    @Override // com.facebook.react.bridge.BaseJavaModule, com.facebook.react.bridge.NativeModule
    public void invalidate() {
        super.invalidate();
        if (AbstractC1676ZI.m8906F(this.coroutineScope)) {
            AbstractC1676ZI.m8932k(this.coroutineScope, AbstractC0492HP.m3120b("RNKeychainManager has been destroyed.", null));
        }
        try {
            C0193Cw.f2309b.remove();
        } catch (Exception e) {
            AbstractC6925S.m30769z("Cw", "Failed to clear cipher cache: " + e.getMessage());
        }
    }

    public final boolean isFaceAuthAvailable() {
        ReactApplicationContext reactApplicationContext = getReactApplicationContext();
        AbstractC10379bz0.m10864p(reactApplicationContext, "getReactApplicationContext(...)");
        if (C0495HS.m3151A(reactApplicationContext).m3184p(15) != 0) {
            return false;
        }
        ReactApplicationContext reactApplicationContext2 = getReactApplicationContext();
        AbstractC10379bz0.m10864p(reactApplicationContext2, "getReactApplicationContext(...)");
        return reactApplicationContext2.getPackageManager().hasSystemFeature("android.hardware.biometrics.face");
    }

    public final boolean isFingerprintAuthAvailable() {
        ReactApplicationContext reactApplicationContext = getReactApplicationContext();
        AbstractC10379bz0.m10864p(reactApplicationContext, "getReactApplicationContext(...)");
        if (C0495HS.m3151A(reactApplicationContext).m3184p(15) != 0) {
            return false;
        }
        ReactApplicationContext reactApplicationContext2 = getReactApplicationContext();
        AbstractC10379bz0.m10864p(reactApplicationContext2, "getReactApplicationContext(...)");
        return reactApplicationContext2.getPackageManager().hasSystemFeature("android.hardware.fingerprint");
    }

    public final boolean isIrisAuthAvailable() {
        ReactApplicationContext reactApplicationContext = getReactApplicationContext();
        AbstractC10379bz0.m10864p(reactApplicationContext, "getReactApplicationContext(...)");
        if (C0495HS.m3151A(reactApplicationContext).m3184p(15) != 0) {
            return false;
        }
        ReactApplicationContext reactApplicationContext2 = getReactApplicationContext();
        AbstractC10379bz0.m10864p(reactApplicationContext2, "getReactApplicationContext(...)");
        return reactApplicationContext2.getPackageManager().hasSystemFeature("android.hardware.biometrics.iris");
    }

    @ReactMethod
    public final void isPasscodeAuthAvailable(Promise promise) {
        AbstractC10379bz0.m10865q(promise, BaseJavaModule.METHOD_TYPE_PROMISE);
        try {
            ReactApplicationContext reactApplicationContext = getReactApplicationContext();
            AbstractC10379bz0.m10864p(reactApplicationContext, "getReactApplicationContext(...)");
            boolean z = false;
            if (Build.VERSION.SDK_INT >= 30 && C0495HS.m3151A(reactApplicationContext).m3184p(32768) == 0) {
                z = true;
            }
            promise.resolve(Boolean.valueOf(z));
        } catch (Throwable th) {
            AbstractC6925S.m30752i(KEYCHAIN_MODULE, th.getMessage(), th);
            promise.reject("E_UNKNOWN_ERROR", th);
        }
    }

    public final boolean isPasscodeAvailable() {
        ReactApplicationContext reactApplicationContext = getReactApplicationContext();
        AbstractC10379bz0.m10864p(reactApplicationContext, "getReactApplicationContext(...)");
        return Build.VERSION.SDK_INT >= 30 && C0495HS.m3151A(reactApplicationContext).m3184p(32768) == 0;
    }

    public final boolean isSecureHardwareAvailable() {
        ReactApplicationContext reactApplicationContext = getReactApplicationContext();
        AbstractC10379bz0.m10864p(reactApplicationContext, "getReactApplicationContext(...)");
        if (Build.VERSION.SDK_INT >= 28) {
            return reactApplicationContext.getPackageManager().hasSystemFeature("android.hardware.strongbox_keystore");
        }
        return false;
    }

    @ReactMethod
    public final void resetGenericPasswordForOptions(ReadableMap options, Promise promise) {
        AbstractC10379bz0.m10865q(promise, BaseJavaModule.METHOD_TYPE_PROMISE);
        resetGenericPassword(MG0.m4708d(Companion, options), promise);
    }

    @ReactMethod
    public final void resetInternetCredentialsForOptions(ReadableMap options, Promise promise) {
        AbstractC10379bz0.m10865q(options, "options");
        AbstractC10379bz0.m10865q(promise, BaseJavaModule.METHOD_TYPE_PROMISE);
        String string = options.getString(C3766ac.f30452a);
        Companion.getClass();
        if (string == null) {
            string = "";
        }
        resetGenericPassword(string, promise);
    }

    @ReactMethod
    public final void setGenericPasswordForOptions(ReadableMap options, String username, String password, Promise promise) {
        AbstractC10379bz0.m10865q(username, AppLovinEventParameters.USER_ACCOUNT_IDENTIFIER);
        AbstractC10379bz0.m10865q(password, "password");
        AbstractC10379bz0.m10865q(promise, BaseJavaModule.METHOD_TYPE_PROMISE);
        setGenericPassword(MG0.m4708d(Companion, options), username, password, options, promise);
    }

    @ReactMethod
    public final void setInternetCredentialsForServer(String server, String username, String password, ReadableMap options, Promise promise) {
        AbstractC10379bz0.m10865q(server, C3766ac.f30452a);
        AbstractC10379bz0.m10865q(username, AppLovinEventParameters.USER_ACCOUNT_IDENTIFIER);
        AbstractC10379bz0.m10865q(password, "password");
        AbstractC10379bz0.m10865q(promise, BaseJavaModule.METHOD_TYPE_PROMISE);
        setGenericPassword(server, username, password, options, promise);
    }

    private final TO1 getSecurityLevel(boolean useBiometry, boolean usePasscode) {
        try {
            getCipherStorageForCurrentAPILevel(useBiometry, usePasscode).mo2461b();
            TO1 to1 = TO1.f14685c;
            TO1 to12 = TO1.f14684b;
            if (to1.m6996a(to12)) {
                return isSecureHardwareAvailable() ? to1 : to12;
            }
            return TO1.f14683a;
        } catch (CryptoFailedException e) {
            AbstractC6925S.m30742A(KEYCHAIN_MODULE, "Security Level Exception: " + e.getMessage(), e);
            return TO1.f14683a;
        }
    }
}
