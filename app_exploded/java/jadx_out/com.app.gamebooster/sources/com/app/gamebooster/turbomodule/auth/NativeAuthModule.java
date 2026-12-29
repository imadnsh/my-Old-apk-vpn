package com.app.gamebooster.turbomodule.auth;

import com.app.gamebooster.Utils;
import com.app.gamebooster.turbomodule.NativeAuthSpec;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.BaseJavaModule;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.WritableMap;
import com.google.android.gms.common.Scopes;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import p000.AbstractC0624JU;
import p000.AbstractC10379bz0;
import p000.AbstractC13032sC2;
import p000.AbstractC13263th0;
import p000.AbstractC1609YI;
import p000.AbstractC1676ZI;
import p000.C0952OG;
import p000.C10617dT0;
import p000.C12514p30;
import p000.C6452dk;
import p000.InterfaceC0560IU;
import p000.InterfaceC1218SG;
import p000.InterfaceC12348o30;
import p000.InterfaceC7607lR;
import p000.O41;
import p000.P41;
import p000.Q41;
import p000.R41;
import p000.S41;
import p000.Ti2;

@Metadata(m32049d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 B2\u00020\u0001:\u0001CB'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ'\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J'\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0012H\u0017¢\u0006\u0004\b\u0017\u0010\u0015J\u001f\u0010\u0019\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001b\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u001b\u0010\u001aJ7\u0010\u001e\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u001c\u001a\u00020\u000f2\u0006\u0010\u001d\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ7\u0010 \u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u001c\u001a\u00020\u000f2\u0006\u0010\u001d\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b \u0010\u001fJ\u001f\u0010!\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b!\u0010\u001aJ\u001f\u0010\"\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\"\u0010\u001aJ\u001f\u0010#\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b#\u0010\u001aJ\u000f\u0010$\u001a\u00020\fH\u0016¢\u0006\u0004\b$\u0010\u000eJ\u000f\u0010&\u001a\u00020%H\u0016¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020%H\u0016¢\u0006\u0004\b(\u0010'J\u000f\u0010)\u001a\u00020%H\u0016¢\u0006\u0004\b)\u0010'J\u000f\u0010+\u001a\u00020*H\u0016¢\u0006\u0004\b+\u0010,J\u000f\u0010-\u001a\u00020*H\u0017¢\u0006\u0004\b-\u0010,J\u000f\u0010.\u001a\u00020*H\u0016¢\u0006\u0004\b.\u0010,J\u000f\u0010/\u001a\u00020*H\u0016¢\u0006\u0004\b/\u0010,J\u000f\u00100\u001a\u00020*H\u0016¢\u0006\u0004\b0\u0010,J\u000f\u00101\u001a\u00020*H\u0016¢\u0006\u0004\b1\u0010,J\u000f\u00102\u001a\u00020*H\u0016¢\u0006\u0004\b2\u0010,J\u000f\u00103\u001a\u00020*H\u0016¢\u0006\u0004\b3\u0010,J+\u00108\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u00122\u0012\u00107\u001a\u000e\u0012\u0004\u0012\u000205\u0012\u0004\u0012\u00020604H\u0002¢\u0006\u0004\b8\u00109J\u0019\u0010;\u001a\u00020*2\b\u0010:\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b;\u0010<R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010=R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010>R\u0014\u0010@\u001a\u00020?8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010A¨\u0006D"}, m32050d2 = {"Lcom/app/gamebooster/turbomodule/auth/NativeAuthModule;", "Lcom/app/gamebooster/turbomodule/NativeAuthSpec;", "Lcom/facebook/react/bridge/ReactApplicationContext;", "reactContext", "Ldk;", "repository", "Lo30;", "native", "LIU;", "dispatchers", "<init>", "(Lcom/facebook/react/bridge/ReactApplicationContext;Ldk;Lo30;LIU;)V", "LTi2;", "invalidate", "()V", "", Scopes.EMAIL, "password", "Lcom/facebook/react/bridge/Promise;", BaseJavaModule.METHOD_TYPE_PROMISE, "login", "(Ljava/lang/String;Ljava/lang/String;Lcom/facebook/react/bridge/Promise;)V", "encryptedPassword", "loginWithEncryptedPassword", "credential", "loginWithGoogle", "(Ljava/lang/String;Lcom/facebook/react/bridge/Promise;)V", "loginWithWhmcsJwt", "firstName", "lastName", "loginWithDiscord", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/facebook/react/bridge/Promise;)V", "loginWithApple", "linkGoogleAccount", "linkDiscordAccount", "linkAppleAccount", "logoutFromapp", "", "getLoginStatus", "()D", "getSocialAuthResultType", "getWhmcsHttpResponseStatusCode", "Lcom/facebook/react/bridge/WritableMap;", "getLoginHttpResponseBodyMessage", "()Lcom/facebook/react/bridge/WritableMap;", "getEncryptedPassword", "getLastSocialAccountLinkStatus", "getWhmcsAuthToken", "getWhmcsAuthSessionId", "getWhmcsHttpResponseBody", "getWhmcsHttpResponseBodyErrorCode", "getWhmcsHttpResponseBodyErrorMessage", "Lkotlin/Function1;", "LdT0;", "", "call", "runLogin", "(Lcom/facebook/react/bridge/Promise;Lkotlin/jvm/functions/Function1;)V", "value", "nullableStringResult", "(Ljava/lang/String;)Lcom/facebook/react/bridge/WritableMap;", "Ldk;", "Lo30;", "LSG;", "scope", "LSG;", "Companion", "R41", "app_productionRelease"}, m32051k = 1, m32052mv = {2, 2, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class NativeAuthModule extends NativeAuthSpec {
    public static final int $stable = 8;
    public static final R41 Companion = new R41();
    public static final String NAME = "NativeAuth";
    private final InterfaceC12348o30 native;
    private final C6452dk repository;
    private final InterfaceC1218SG scope;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NativeAuthModule(ReactApplicationContext reactApplicationContext, C6452dk c6452dk, InterfaceC12348o30 interfaceC12348o30, InterfaceC0560IU interfaceC0560IU) {
        super(reactApplicationContext);
        AbstractC10379bz0.m10865q(reactApplicationContext, "reactContext");
        AbstractC10379bz0.m10865q(c6452dk, "repository");
        AbstractC10379bz0.m10865q(interfaceC12348o30, "native");
        AbstractC10379bz0.m10865q(interfaceC0560IU, "dispatchers");
        this.repository = c6452dk;
        this.native = interfaceC12348o30;
        this.scope = AbstractC1676ZI.m8923b(AbstractC13032sC2.m34158L(AbstractC1609YI.m8520b(), AbstractC0624JU.f7176a).plus(new C0952OG("NativeAuth")));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int login$lambda$1(NativeAuthModule nativeAuthModule, String str, String str2, C10617dT0 c10617dT0) {
        AbstractC10379bz0.m10865q(c10617dT0, "it");
        InterfaceC12348o30 interfaceC12348o30 = nativeAuthModule.native;
        String str3 = c10617dT0.f43383a;
        String str4 = c10617dT0.f43384b;
        String str5 = c10617dT0.f43385c;
        String str6 = c10617dT0.f43386d;
        if (str6 == null) {
            str6 = "";
        }
        String str7 = c10617dT0.f43387e;
        boolean z = c10617dT0.f43388f;
        ((C12514p30) interfaceC12348o30).getClass();
        AbstractC10379bz0.m10865q(str, Scopes.EMAIL);
        AbstractC10379bz0.m10865q(str2, "password");
        AbstractC10379bz0.m10865q(str3, "hardwareId");
        AbstractC10379bz0.m10865q(str4, "cpuId");
        AbstractC10379bz0.m10865q(str5, "language");
        AbstractC10379bz0.m10865q(str7, "osVersion");
        return Utils.appLogin(str, str2, str3, str4, str5, str6, str7, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int loginWithApple$lambda$6(NativeAuthModule nativeAuthModule, String str, String str2, String str3, String str4, C10617dT0 c10617dT0) {
        AbstractC10379bz0.m10865q(c10617dT0, "it");
        InterfaceC12348o30 interfaceC12348o30 = nativeAuthModule.native;
        String str5 = c10617dT0.f43383a;
        String str6 = c10617dT0.f43384b;
        String str7 = c10617dT0.f43385c;
        String str8 = c10617dT0.f43386d;
        if (str8 == null) {
            str8 = "";
        }
        String str9 = c10617dT0.f43387e;
        boolean z = c10617dT0.f43388f;
        ((C12514p30) interfaceC12348o30).getClass();
        AbstractC10379bz0.m10865q(str, "credentials");
        AbstractC10379bz0.m10865q(str2, "firstName");
        AbstractC10379bz0.m10865q(str3, "lastName");
        AbstractC10379bz0.m10865q(str4, Scopes.EMAIL);
        AbstractC10379bz0.m10865q(str5, "hardwareId");
        AbstractC10379bz0.m10865q(str6, "cpuId");
        AbstractC10379bz0.m10865q(str7, "language");
        AbstractC10379bz0.m10865q(str9, "osVersion");
        return Utils.appLoginAppleAuth(str, str2, str3, str4, str5, str6, str7, str8, str9, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int loginWithDiscord$lambda$5(NativeAuthModule nativeAuthModule, String str, String str2, String str3, String str4, C10617dT0 c10617dT0) {
        AbstractC10379bz0.m10865q(c10617dT0, "it");
        InterfaceC12348o30 interfaceC12348o30 = nativeAuthModule.native;
        String str5 = c10617dT0.f43383a;
        String str6 = c10617dT0.f43384b;
        String str7 = c10617dT0.f43385c;
        String str8 = c10617dT0.f43386d;
        if (str8 == null) {
            str8 = "";
        }
        String str9 = c10617dT0.f43387e;
        boolean z = c10617dT0.f43388f;
        ((C12514p30) interfaceC12348o30).getClass();
        AbstractC10379bz0.m10865q(str, "credentials");
        AbstractC10379bz0.m10865q(str2, "firstName");
        AbstractC10379bz0.m10865q(str3, "lastName");
        AbstractC10379bz0.m10865q(str4, Scopes.EMAIL);
        AbstractC10379bz0.m10865q(str5, "hardwareId");
        AbstractC10379bz0.m10865q(str6, "cpuId");
        AbstractC10379bz0.m10865q(str7, "language");
        AbstractC10379bz0.m10865q(str9, "osVersion");
        return Utils.appLoginDiscordAuth(str, str2, str3, str4, str5, str6, str7, str8, str9, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int loginWithEncryptedPassword$lambda$2(NativeAuthModule nativeAuthModule, String str, String str2, C10617dT0 c10617dT0) {
        AbstractC10379bz0.m10865q(c10617dT0, "it");
        InterfaceC12348o30 interfaceC12348o30 = nativeAuthModule.native;
        String str3 = c10617dT0.f43383a;
        String str4 = c10617dT0.f43384b;
        String str5 = c10617dT0.f43385c;
        String str6 = c10617dT0.f43386d;
        if (str6 == null) {
            str6 = "";
        }
        String str7 = c10617dT0.f43387e;
        boolean z = c10617dT0.f43388f;
        ((C12514p30) interfaceC12348o30).getClass();
        AbstractC10379bz0.m10865q(str, Scopes.EMAIL);
        AbstractC10379bz0.m10865q(str2, "encryptedPassword");
        AbstractC10379bz0.m10865q(str3, "hardwareId");
        AbstractC10379bz0.m10865q(str4, "cpuId");
        AbstractC10379bz0.m10865q(str5, "language");
        AbstractC10379bz0.m10865q(str7, "osVersion");
        return Utils.appLoginEncrptedPassword(str, str2, str3, str4, str5, str6, str7, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int loginWithGoogle$lambda$3(NativeAuthModule nativeAuthModule, String str, C10617dT0 c10617dT0) {
        AbstractC10379bz0.m10865q(c10617dT0, "it");
        InterfaceC12348o30 interfaceC12348o30 = nativeAuthModule.native;
        String str2 = c10617dT0.f43383a;
        String str3 = c10617dT0.f43384b;
        String str4 = c10617dT0.f43385c;
        String str5 = c10617dT0.f43386d;
        if (str5 == null) {
            str5 = "";
        }
        String str6 = c10617dT0.f43387e;
        boolean z = c10617dT0.f43388f;
        ((C12514p30) interfaceC12348o30).getClass();
        AbstractC10379bz0.m10865q(str, "credentials");
        AbstractC10379bz0.m10865q(str2, "hardwareId");
        AbstractC10379bz0.m10865q(str3, "cpuId");
        AbstractC10379bz0.m10865q(str4, "language");
        AbstractC10379bz0.m10865q(str6, "osVersion");
        return Utils.appLoginGoogleAuth(str, str2, str3, str4, str5, str6, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int loginWithWhmcsJwt$lambda$4(NativeAuthModule nativeAuthModule, String str, C10617dT0 c10617dT0) {
        AbstractC10379bz0.m10865q(c10617dT0, "it");
        InterfaceC12348o30 interfaceC12348o30 = nativeAuthModule.native;
        String str2 = c10617dT0.f43383a;
        String str3 = c10617dT0.f43384b;
        String str4 = c10617dT0.f43385c;
        String str5 = c10617dT0.f43386d;
        if (str5 == null) {
            str5 = "";
        }
        String str6 = c10617dT0.f43387e;
        boolean z = c10617dT0.f43388f;
        ((C12514p30) interfaceC12348o30).getClass();
        AbstractC10379bz0.m10865q(str, "credential");
        AbstractC10379bz0.m10865q(str2, "hardwareId");
        AbstractC10379bz0.m10865q(str3, "cpuId");
        AbstractC10379bz0.m10865q(str4, "language");
        AbstractC10379bz0.m10865q(str6, "osVersion");
        return Utils.appLoginWhmcsJwt(str, str2, str3, str4, str5, str6, z);
    }

    private final WritableMap nullableStringResult(String value) {
        WritableMap createMap = Arguments.createMap();
        AbstractC10379bz0.m10864p(createMap, "createMap(...)");
        nullableStringResult$lambda$0(value, createMap);
        return createMap;
    }

    private static final Ti2 nullableStringResult$lambda$0(String str, WritableMap writableMap) {
        AbstractC10379bz0.m10865q(writableMap, "$this$ok");
        if (str == null) {
            writableMap.putNull("value");
        } else {
            writableMap.putString("value", str);
        }
        return Ti2.f14964a;
    }

    private final void runLogin(Promise promise, Function1 call) {
        AbstractC13263th0.m34687G(this.scope, null, null, new S41(promise, this, call, null), 3);
    }

    @Override // com.app.gamebooster.turbomodule.NativeAuthSpec
    @InterfaceC7607lR
    public WritableMap getEncryptedPassword() {
        ((C12514p30) this.native).getClass();
        return nullableStringResult(Utils.getBase64EncodedEncryptedPassword());
    }

    @Override // com.app.gamebooster.turbomodule.NativeAuthSpec
    public WritableMap getLastSocialAccountLinkStatus() {
        ((C12514p30) this.native).getClass();
        return nullableStringResult(Utils.getLinkGoogleAccountStatus());
    }

    @Override // com.app.gamebooster.turbomodule.NativeAuthSpec
    public WritableMap getLoginHttpResponseBodyMessage() {
        ((C12514p30) this.native).getClass();
        return nullableStringResult(Utils.getLoginHttpResponseBodyMessage());
    }

    @Override // com.app.gamebooster.turbomodule.NativeAuthSpec
    public double getLoginStatus() {
        ((C12514p30) this.native).getClass();
        return Utils.getLoginStatus();
    }

    @Override // com.app.gamebooster.turbomodule.NativeAuthSpec
    public double getSocialAuthResultType() {
        ((C12514p30) this.native).getClass();
        return Utils.getSocialAuthResultType();
    }

    @Override // com.app.gamebooster.turbomodule.NativeAuthSpec
    public WritableMap getWhmcsAuthSessionId() {
        ((C12514p30) this.native).getClass();
        return nullableStringResult(Utils.getWhmcsAuthSessionId());
    }

    @Override // com.app.gamebooster.turbomodule.NativeAuthSpec
    public WritableMap getWhmcsAuthToken() {
        ((C12514p30) this.native).getClass();
        return nullableStringResult(Utils.getWhmcsAuthToken());
    }

    @Override // com.app.gamebooster.turbomodule.NativeAuthSpec
    public WritableMap getWhmcsHttpResponseBody() {
        ((C12514p30) this.native).getClass();
        return nullableStringResult(Utils.getWhmcsHttpResponseBody());
    }

    @Override // com.app.gamebooster.turbomodule.NativeAuthSpec
    public WritableMap getWhmcsHttpResponseBodyErrorCode() {
        ((C12514p30) this.native).getClass();
        return nullableStringResult(Utils.getWhmcsHttpResponseBodyErrorCode());
    }

    @Override // com.app.gamebooster.turbomodule.NativeAuthSpec
    public WritableMap getWhmcsHttpResponseBodyErrorMessage() {
        ((C12514p30) this.native).getClass();
        return nullableStringResult(Utils.getWhmcsHttpResponseBodyErrorMessage());
    }

    @Override // com.app.gamebooster.turbomodule.NativeAuthSpec
    public double getWhmcsHttpResponseStatusCode() {
        ((C12514p30) this.native).getClass();
        return Utils.getWhmcsHttpResponseStatusCode();
    }

    @Override // com.facebook.react.bridge.BaseJavaModule, com.facebook.react.bridge.NativeModule
    public void invalidate() {
        AbstractC1676ZI.m8932k(this.scope, null);
        super.invalidate();
    }

    @Override // com.app.gamebooster.turbomodule.NativeAuthSpec
    public void linkAppleAccount(String credential, Promise promise) {
        AbstractC10379bz0.m10865q(credential, "credential");
        AbstractC10379bz0.m10865q(promise, BaseJavaModule.METHOD_TYPE_PROMISE);
        ((C12514p30) this.native).getClass();
        promise.resolve(Integer.valueOf(Utils.linkAppleAccount(credential)));
    }

    @Override // com.app.gamebooster.turbomodule.NativeAuthSpec
    public void linkDiscordAccount(String credential, Promise promise) {
        AbstractC10379bz0.m10865q(credential, "credential");
        AbstractC10379bz0.m10865q(promise, BaseJavaModule.METHOD_TYPE_PROMISE);
        ((C12514p30) this.native).getClass();
        promise.resolve(Integer.valueOf(Utils.linkDiscordAccount(credential)));
    }

    @Override // com.app.gamebooster.turbomodule.NativeAuthSpec
    public void linkGoogleAccount(String credential, Promise promise) {
        AbstractC10379bz0.m10865q(credential, "credential");
        AbstractC10379bz0.m10865q(promise, BaseJavaModule.METHOD_TYPE_PROMISE);
        ((C12514p30) this.native).getClass();
        promise.resolve(Integer.valueOf(Utils.linkGoogleAccount(credential)));
    }

    @Override // com.app.gamebooster.turbomodule.NativeAuthSpec
    public void login(String email, String password, Promise promise) {
        AbstractC10379bz0.m10865q(email, Scopes.EMAIL);
        AbstractC10379bz0.m10865q(password, "password");
        AbstractC10379bz0.m10865q(promise, BaseJavaModule.METHOD_TYPE_PROMISE);
        runLogin(promise, new Q41(this, email, password, 1));
    }

    @Override // com.app.gamebooster.turbomodule.NativeAuthSpec
    public void loginWithApple(String credential, String firstName, String lastName, String email, Promise promise) {
        AbstractC10379bz0.m10865q(credential, "credential");
        AbstractC10379bz0.m10865q(firstName, "firstName");
        AbstractC10379bz0.m10865q(lastName, "lastName");
        AbstractC10379bz0.m10865q(email, Scopes.EMAIL);
        AbstractC10379bz0.m10865q(promise, BaseJavaModule.METHOD_TYPE_PROMISE);
        runLogin(promise, new P41(this, credential, firstName, lastName, email, 0));
    }

    @Override // com.app.gamebooster.turbomodule.NativeAuthSpec
    public void loginWithDiscord(String credential, String firstName, String lastName, String email, Promise promise) {
        AbstractC10379bz0.m10865q(credential, "credential");
        AbstractC10379bz0.m10865q(firstName, "firstName");
        AbstractC10379bz0.m10865q(lastName, "lastName");
        AbstractC10379bz0.m10865q(email, Scopes.EMAIL);
        AbstractC10379bz0.m10865q(promise, BaseJavaModule.METHOD_TYPE_PROMISE);
        runLogin(promise, new P41(this, credential, firstName, lastName, email, 1));
    }

    @Override // com.app.gamebooster.turbomodule.NativeAuthSpec
    @InterfaceC7607lR
    public void loginWithEncryptedPassword(String email, String encryptedPassword, Promise promise) {
        AbstractC10379bz0.m10865q(email, Scopes.EMAIL);
        AbstractC10379bz0.m10865q(encryptedPassword, "encryptedPassword");
        AbstractC10379bz0.m10865q(promise, BaseJavaModule.METHOD_TYPE_PROMISE);
        runLogin(promise, new Q41(this, email, encryptedPassword, 0));
    }

    @Override // com.app.gamebooster.turbomodule.NativeAuthSpec
    public void loginWithGoogle(String credential, Promise promise) {
        AbstractC10379bz0.m10865q(credential, "credential");
        AbstractC10379bz0.m10865q(promise, BaseJavaModule.METHOD_TYPE_PROMISE);
        runLogin(promise, new O41(this, credential, 1));
    }

    @Override // com.app.gamebooster.turbomodule.NativeAuthSpec
    public void loginWithWhmcsJwt(String credential, Promise promise) {
        AbstractC10379bz0.m10865q(credential, "credential");
        AbstractC10379bz0.m10865q(promise, BaseJavaModule.METHOD_TYPE_PROMISE);
        runLogin(promise, new O41(this, credential, 0));
    }

    @Override // com.app.gamebooster.turbomodule.NativeAuthSpec
    public void logoutFromapp() {
        ((C12514p30) this.native).getClass();
        Utils.freeFinalServersList();
    }
}
