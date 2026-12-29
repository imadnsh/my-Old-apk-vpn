package com.onesignal.rnonesignalandroid;

import com.adapty.internal.crossplatform.AdaptyCallHandler;
import com.adapty.internal.crossplatform.p005ui.AdaptyUiEventListener;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.Callback;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.WritableMap;
import com.google.android.gms.common.Scopes;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import p000.AbstractC0624JU;
import p000.AbstractC10379bz0;
import p000.AbstractC10949fW0;
import p000.AbstractC11369i22;
import p000.AbstractC11925lV0;
import p000.AbstractC8432xM;
import p000.C0027AP;
import p000.C0215DF;
import p000.C0279EF;
import p000.C0343FF;
import p000.C0408GF;
import p000.C10157af1;
import p000.C10780eT0;
import p000.C10964fc1;
import p000.C11106gT0;
import p000.C11645jm0;
import p000.C12244nR1;
import p000.C12409oR1;
import p000.C12573pR1;
import p000.C12648pt1;
import p000.C12736qR1;
import p000.C12780qj0;
import p000.C12929re1;
import p000.C13228tT0;
import p000.C13654w22;
import p000.C13817x22;
import p000.C13980y22;
import p000.C14211zW1;
import p000.C2010cM;
import p000.C7729nI;
import p000.C7791oD;
import p000.C8310vZ;
import p000.C8697Av1;
import p000.C8751Bv1;
import p000.C9149Je1;
import p000.C9226Kq0;
import p000.C9280Lq0;
import p000.C9406Nz0;
import p000.C9473Pe1;
import p000.C9527Qe1;
import p000.C9591Rj1;
import p000.C9727Tx1;
import p000.C9799Vf1;
import p000.C9941Xw1;
import p000.EnumC10941fS0;
import p000.EnumC13142sv0;
import p000.GI0;
import p000.H02;
import p000.H91;
import p000.InterfaceC10343bn0;
import p000.InterfaceC10836eo0;
import p000.InterfaceC12472op0;
import p000.InterfaceC12635pp0;
import p000.InterfaceC14257zn0;
import p000.InterfaceC8896En0;
import p000.InterfaceC9002Gm0;
import p000.InterfaceC9056Hm0;
import p000.InterfaceC9060Ho0;
import p000.InterfaceC9706Tn0;
import p000.InterfaceC9760Un0;
import p000.InterfaceC9976Yn0;
import p000.K22;
import p000.Kk2;
import p000.L22;
import p000.LV1;
import p000.ND0;
import p000.Ok2;
import p000.PS0;
import p000.Q01;
import p000.Qc2;
import p000.Rk2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public class RNOneSignal extends NativeOneSignalSpec implements InterfaceC9060Ho0, InterfaceC10836eo0, InterfaceC12635pp0, InterfaceC8896En0 {
    private static final String LOCATION_MODULE_NOT_AVAILABLE = "OneSignal location module is not available. Add the location dependency to use OneSignal.Location.";
    public static final String NAME = "OneSignal";
    private static RNOneSignal currentInstance;
    private boolean hasAddedInAppMessageClickListener;
    private boolean hasAddedInAppMessageLifecycleListener;
    private boolean hasAddedNotificationClickListener;
    private boolean hasAddedNotificationForegroundListener;
    private boolean hasSetPermissionObserver;
    private boolean hasSetPushSubscriptionObserver;
    private boolean hasSetUserStateObserver;
    private final Map<String, InterfaceC9706Tn0> notificationWillDisplayCache;
    private boolean oneSignalInitDone;
    private final InterfaceC9002Gm0 rnInAppClickListener;
    private final InterfaceC9056Hm0 rnInAppLifecycleListener;
    private final InterfaceC14257zn0 rnNotificationClickListener;

    /* renamed from: com.onesignal.rnonesignalandroid.RNOneSignal$a */
    public class C5492a implements InterfaceC9002Gm0 {
        public C5492a() {
        }
    }

    /* renamed from: com.onesignal.rnonesignalandroid.RNOneSignal$b */
    public class C5493b implements InterfaceC9056Hm0 {
        public C5493b() {
        }
    }

    /* renamed from: com.onesignal.rnonesignalandroid.RNOneSignal$c */
    public class C5494c implements InterfaceC14257zn0 {
        public C5494c() {
        }
    }

    public RNOneSignal(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
        this.hasSetPermissionObserver = false;
        this.hasSetPushSubscriptionObserver = false;
        this.hasSetUserStateObserver = false;
        this.notificationWillDisplayCache = AbstractC8432xM.m35727m();
        this.hasAddedNotificationForegroundListener = false;
        this.hasAddedInAppMessageLifecycleListener = false;
        this.hasAddedNotificationClickListener = false;
        this.hasAddedInAppMessageClickListener = false;
        this.rnInAppClickListener = new C5492a();
        this.rnInAppLifecycleListener = new C5493b();
        this.rnNotificationClickListener = new C5494c();
        RNOneSignal rNOneSignal = currentInstance;
        if (rNOneSignal != null && rNOneSignal != this) {
            rNOneSignal.removeObservers();
        }
        currentInstance = this;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void lambda$requestNotificationPermission$0(Promise promise, C0408GF c0408gf) {
        if (c0408gf.f4860a) {
            promise.resolve(c0408gf.f4861b);
        } else {
            promise.reject(c0408gf.f4862c.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void logJSONException(String str, JSONException jSONException) {
        PS0.m5635b("Failed to serialize payload for " + str, jSONException);
    }

    private void logLocationModuleNotAvailable(Throwable th) {
        PS0.m5635b(LOCATION_MODULE_NOT_AVAILABLE, th);
    }

    private void removeObservers() {
        if (!this.oneSignalInitDone) {
            PS0.m5634a("OneSignal React-Native SDK not initialized yet. Could not remove observers.", null);
            return;
        }
        removePermissionObserver();
        removePushSubscriptionObserver();
        removeUserStateObserver();
        if (this.hasAddedInAppMessageClickListener) {
            C12929re1.m33854a().mo21d(this.rnInAppClickListener);
            this.hasAddedInAppMessageClickListener = false;
        }
        if (this.hasAddedInAppMessageLifecycleListener) {
            C12929re1.m33854a().mo20b(this.rnInAppLifecycleListener);
            this.hasAddedInAppMessageLifecycleListener = false;
        }
        if (this.hasAddedNotificationClickListener) {
            C12929re1.m33856c().mo953a(this.rnNotificationClickListener);
            this.hasAddedNotificationClickListener = false;
        }
        if (this.hasAddedNotificationForegroundListener) {
            C12929re1.m33856c().mo954b(this);
            this.hasAddedNotificationForegroundListener = false;
        }
    }

    private void removePermissionObserver() {
        if (this.hasSetPermissionObserver) {
            C12929re1.m33856c().mo960i(this);
            this.hasSetPermissionObserver = false;
        }
    }

    private void removePushSubscriptionObserver() {
        if (this.hasSetPushSubscriptionObserver) {
            C8697Av1 c8697Av1 = (C8697Av1) ((Ok2) C12929re1.m33860g()).m5362b();
            c8697Av1.getClass();
            c8697Av1.f669b.m2068e(this);
            this.hasSetPushSubscriptionObserver = false;
        }
    }

    private void removeUserStateObserver() {
        if (this.hasSetUserStateObserver) {
            ((Ok2) C12929re1.m33860g()).f11102f.m2068e(this);
            this.hasSetUserStateObserver = false;
        }
    }

    @Override // com.onesignal.rnonesignalandroid.NativeOneSignalSpec
    public void addAlias(String str, String str2) {
        Ok2 ok2 = (Ok2) C12929re1.m33860g();
        AbstractC10379bz0.m10865q(str, "label");
        AbstractC10379bz0.m10865q(str2, "id");
        PS0.m5637d(EnumC10941fS0.DEBUG, "setAlias(label: " + str + ", id: " + str2 + ')');
        if (str.length() == 0) {
            PS0.m5637d(EnumC10941fS0.ERROR, "Cannot add empty alias");
        } else if (str.equals("onesignal_id")) {
            PS0.m5637d(EnumC10941fS0.ERROR, "Cannot add 'onesignal_id' alias");
        } else {
            ok2.m5363d().put(str, str2);
        }
    }

    @Override // com.onesignal.rnonesignalandroid.NativeOneSignalSpec
    public void addAliases(ReadableMap readableMap) {
        InterfaceC12472op0 m33860g = C12929re1.m33860g();
        HashMap m7192k = C9727Tx1.m7192k(readableMap);
        Ok2 ok2 = (Ok2) m33860g;
        PS0.m5637d(EnumC10941fS0.DEBUG, "addAliases(aliases: " + m7192k);
        for (Map.Entry entry : m7192k.entrySet()) {
            if (((CharSequence) entry.getKey()).length() == 0) {
                PS0.m5637d(EnumC10941fS0.ERROR, "Cannot add empty alias");
                return;
            } else if (AbstractC10379bz0.m10859k(entry.getKey(), "onesignal_id")) {
                PS0.m5637d(EnumC10941fS0.ERROR, "Cannot add 'onesignal_id' alias");
                return;
            }
        }
        for (Map.Entry entry2 : m7192k.entrySet()) {
            ok2.m5363d().put(entry2.getKey(), entry2.getValue());
        }
    }

    @Override // com.onesignal.rnonesignalandroid.NativeOneSignalSpec
    public void addEmail(String str) {
        Ok2 ok2 = (Ok2) C12929re1.m33860g();
        AbstractC10379bz0.m10865q(str, Scopes.EMAIL);
        PS0.m5637d(EnumC10941fS0.DEBUG, "addEmail(email: " + str + ')');
        C10157af1.f20200a.getClass();
        if (C10157af1.m9309b(str)) {
            ((C13654w22) ok2.f11097a).m35305a(L22.EMAIL, str, null);
        } else {
            PS0.m5637d(EnumC10941fS0.ERROR, "Cannot add invalid email address as subscription: ".concat(str));
        }
    }

    @Override // com.onesignal.rnonesignalandroid.NativeOneSignalSpec
    public void addInAppMessageClickListener() {
        if (this.hasAddedInAppMessageClickListener) {
            return;
        }
        C12929re1.m33854a().mo28t(this.rnInAppClickListener);
        this.hasAddedInAppMessageClickListener = true;
    }

    @Override // com.onesignal.rnonesignalandroid.NativeOneSignalSpec
    public void addInAppMessagesLifecycleListener() {
        if (this.hasAddedInAppMessageLifecycleListener) {
            return;
        }
        C12929re1.m33854a().mo27s(this.rnInAppLifecycleListener);
        this.hasAddedInAppMessageLifecycleListener = true;
    }

    @Override // com.onesignal.rnonesignalandroid.NativeOneSignalSpec
    public void addNotificationClickListener() {
        if (this.hasAddedNotificationClickListener) {
            return;
        }
        C12929re1.m33856c().mo957e(this.rnNotificationClickListener);
        this.hasAddedNotificationClickListener = true;
    }

    @Override // com.onesignal.rnonesignalandroid.NativeOneSignalSpec
    public void addNotificationForegroundLifecycleListener() {
        if (this.hasAddedNotificationForegroundListener) {
            return;
        }
        C12929re1.m33856c().mo956d(this);
        this.hasAddedNotificationForegroundListener = true;
    }

    @Override // com.onesignal.rnonesignalandroid.NativeOneSignalSpec
    public void addOutcome(String str) {
        C12736qR1 c12736qR1 = (C12736qR1) C12929re1.m33859f();
        AbstractC10379bz0.m10865q(str, "name");
        PS0.m5637d(EnumC10941fS0.DEBUG, "sendOutcome(name: " + str + ')');
        LV1.m4384h0(new C12244nR1(c12736qR1, str, null), true);
    }

    @Override // com.onesignal.rnonesignalandroid.NativeOneSignalSpec
    public void addOutcomeWithValue(String str, double d) {
        float f = (float) d;
        C12736qR1 c12736qR1 = (C12736qR1) C12929re1.m33859f();
        AbstractC10379bz0.m10865q(str, "name");
        PS0.m5637d(EnumC10941fS0.DEBUG, "sendOutcomeWithValue(name: " + str + ", value: " + f + ')');
        LV1.m4384h0(new C12409oR1(c12736qR1, str, f, null), true);
    }

    @Override // com.onesignal.rnonesignalandroid.NativeOneSignalSpec
    public void addPermissionObserver() {
        if (this.hasSetPermissionObserver) {
            return;
        }
        C12929re1.m33856c().mo959h(this);
        this.hasSetPermissionObserver = true;
    }

    @Override // com.onesignal.rnonesignalandroid.NativeOneSignalSpec
    public void addPushSubscriptionObserver() {
        if (this.hasSetPushSubscriptionObserver) {
            return;
        }
        C8697Av1 c8697Av1 = (C8697Av1) ((Ok2) C12929re1.m33860g()).m5362b();
        c8697Av1.getClass();
        c8697Av1.f669b.mo2069i(this);
        this.hasSetPushSubscriptionObserver = true;
    }

    @Override // com.onesignal.rnonesignalandroid.NativeOneSignalSpec
    public void addSms(String str) {
        Ok2 ok2 = (Ok2) C12929re1.m33860g();
        AbstractC10379bz0.m10865q(str, "sms");
        PS0.m5637d(EnumC10941fS0.DEBUG, "addSms(sms: " + str + ')');
        C10157af1.f20200a.getClass();
        if (C10157af1.m9310c(str)) {
            ((C13654w22) ok2.f11097a).m35305a(L22.SMS, str, null);
        } else {
            PS0.m5637d(EnumC10941fS0.ERROR, "Cannot add invalid sms number as subscription: ".concat(str));
        }
    }

    @Override // com.onesignal.rnonesignalandroid.NativeOneSignalSpec
    public void addTag(String str, String str2) {
        Ok2 ok2 = (Ok2) C12929re1.m33860g();
        AbstractC10379bz0.m10865q(str, "key");
        AbstractC10379bz0.m10865q(str2, "value");
        PS0.m5637d(EnumC10941fS0.DEBUG, "setTag(key: " + str + ", value: " + str2 + ')');
        if (str.length() == 0) {
            PS0.m5637d(EnumC10941fS0.ERROR, "Cannot add tag with empty key");
        } else {
            ((C12648pt1) ok2.f11099c.m32482a()).getTags().put(str, str2);
        }
    }

    @Override // com.onesignal.rnonesignalandroid.NativeOneSignalSpec
    public void addTags(ReadableMap readableMap) {
        ((Ok2) C12929re1.m33860g()).m5361a(C9727Tx1.m7192k(readableMap));
    }

    @Override // com.onesignal.rnonesignalandroid.NativeOneSignalSpec
    public void addTrigger(String str, String str2) {
        C12929re1.m33854a().mo22i(str, str2);
    }

    @Override // com.onesignal.rnonesignalandroid.NativeOneSignalSpec
    public void addTriggers(ReadableMap readableMap) {
        C12929re1.m33854a().mo23j(C9727Tx1.m7192k(readableMap));
    }

    @Override // com.onesignal.rnonesignalandroid.NativeOneSignalSpec
    public void addUniqueOutcome(String str) {
        C12736qR1 c12736qR1 = (C12736qR1) C12929re1.m33859f();
        AbstractC10379bz0.m10865q(str, "name");
        PS0.m5637d(EnumC10941fS0.DEBUG, "sendUniqueOutcome(name: " + str + ')');
        LV1.m4384h0(new C12573pR1(c12736qR1, str, null), true);
    }

    @Override // com.onesignal.rnonesignalandroid.NativeOneSignalSpec
    public void addUserStateObserver() {
        if (this.hasSetUserStateObserver) {
            return;
        }
        ((Ok2) C12929re1.m33860g()).f11102f.mo2069i(this);
        this.hasSetUserStateObserver = true;
    }

    @Override // com.onesignal.rnonesignalandroid.NativeOneSignalSpec
    public void canRequestNotificationPermission(Promise promise) {
        promise.resolve(Boolean.valueOf(C12929re1.m33856c().mo964m()));
    }

    @Override // com.onesignal.rnonesignalandroid.NativeOneSignalSpec
    public void clearAllNotifications() {
        C12929re1.m33856c().mo955c();
    }

    @Override // com.onesignal.rnonesignalandroid.NativeOneSignalSpec
    public void clearTriggers() {
        C12929re1.m33854a().mo25m();
    }

    @Override // com.onesignal.rnonesignalandroid.NativeOneSignalSpec
    public void displayNotification(String str) {
        InterfaceC9706Tn0 remove = this.notificationWillDisplayCache.remove(str);
        if (remove != null) {
            ((C10964fc1) remove).f45074a.f5509a.m7429a(Boolean.TRUE);
            return;
        }
        PS0.m5635b("Could not find onWillDisplayNotification event for notification with id: " + str, null);
    }

    @Override // com.onesignal.rnonesignalandroid.NativeOneSignalSpec
    public void enterLiveActivity(String str, String str2, Callback callback) {
    }

    @Override // com.onesignal.rnonesignalandroid.NativeOneSignalSpec
    public void exitLiveActivity(String str, Callback callback) {
    }

    @Override // com.onesignal.rnonesignalandroid.NativeOneSignalSpec
    public void getExternalId(Promise promise) {
        String externalId = ((Ok2) C12929re1.m33860g()).m5363d().getExternalId();
        if (externalId == null) {
            externalId = "";
        }
        if (externalId.isEmpty()) {
            promise.resolve(null);
        } else {
            promise.resolve(externalId);
        }
    }

    @Override // com.onesignal.rnonesignalandroid.NativeOneSignalSpec, com.facebook.react.bridge.NativeModule
    public String getName() {
        return "OneSignal";
    }

    @Override // com.onesignal.rnonesignalandroid.NativeOneSignalSpec
    public void getOnesignalId(Promise promise) {
        Ok2 ok2 = (Ok2) C12929re1.m33860g();
        C11645jm0 c11645jm0 = C11645jm0.f50358a;
        String onesignalId = ok2.m5363d().getOnesignalId();
        c11645jm0.getClass();
        String onesignalId2 = C11645jm0.m31772b(onesignalId) ? "" : ok2.m5363d().getOnesignalId();
        if (onesignalId2 == null || onesignalId2.isEmpty()) {
            promise.resolve(null);
        } else {
            promise.resolve(onesignalId2);
        }
    }

    @Override // com.onesignal.rnonesignalandroid.NativeOneSignalSpec
    public void getOptedIn(Promise promise) {
        C13817x22 c13817x22 = ((C8697Av1) ((Ok2) C12929re1.m33860g()).m5362b()).f46786a;
        promise.resolve(Boolean.valueOf(c13817x22.getOptedIn() && c13817x22.getStatus() != K22.NO_PERMISSION && c13817x22.getRemoteDisabledReason() == 0));
    }

    @Override // com.onesignal.rnonesignalandroid.NativeOneSignalSpec
    public void getPaused(Promise promise) {
        promise.resolve(Boolean.valueOf(C12929re1.m33854a().mo29u()));
    }

    @Override // com.onesignal.rnonesignalandroid.NativeOneSignalSpec
    public void getPushSubscriptionId(Promise promise) {
        String m30166a = ((AbstractC11369i22) ((Ok2) C12929re1.m33860g()).m5362b()).m30166a();
        if (m30166a == null || m30166a.isEmpty()) {
            promise.resolve(null);
        } else {
            promise.resolve(m30166a);
        }
    }

    @Override // com.onesignal.rnonesignalandroid.NativeOneSignalSpec
    public void getPushSubscriptionToken(Promise promise) {
        String address = ((C8697Av1) ((Ok2) C12929re1.m33860g()).m5362b()).f46786a.getAddress();
        if (address == null || address.isEmpty()) {
            promise.resolve(null);
        } else {
            promise.resolve(address);
        }
    }

    @Override // com.onesignal.rnonesignalandroid.NativeOneSignalSpec
    public void getTags(Promise promise) {
        Map m29448u0 = AbstractC10949fW0.m29448u0(((C12648pt1) ((Ok2) C12929re1.m33860g()).f11099c.m32482a()).getTags());
        WritableMap createMap = Arguments.createMap();
        for (Map.Entry entry : m29448u0.entrySet()) {
            createMap.putString((String) entry.getKey(), (String) entry.getValue());
        }
        promise.resolve(createMap);
    }

    @Override // com.onesignal.rnonesignalandroid.NativeOneSignalSpec
    public void hasNotificationPermission(Promise promise) {
        promise.resolve(Boolean.valueOf(C12929re1.m33856c().mo961j()));
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0086 A[Catch: all -> 0x008d, TRY_LEAVE, TryCatch #1 {, blocks: (B:12:0x0072, B:14:0x007c, B:19:0x0086, B:23:0x008f), top: B:11:0x0072 }] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x008f A[Catch: all -> 0x008d, TRY_ENTER, TRY_LEAVE, TryCatch #1 {, blocks: (B:12:0x0072, B:14:0x007c, B:19:0x0086, B:23:0x008f), top: B:11:0x0072 }] */
    @Override // com.onesignal.rnonesignalandroid.NativeOneSignalSpec
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void initialize(java.lang.String r10) {
        /*
            r9 = this;
            java.lang.String r0 = "reactnative"
            p000.C10320bf1.f21917a = r0
            java.lang.String r0 = "050514"
            p000.C10320bf1.f21918b = r0
            boolean r0 = r9.oneSignalInitDone
            r1 = 0
            if (r0 == 0) goto L13
            java.lang.String r10 = "Already initialized the OneSignal React-Native SDK"
            p000.PS0.m5634a(r10, r1)
            return
        L13:
            com.facebook.react.bridge.ReactApplicationContext r0 = r9.getReactApplicationContext()
            android.app.Activity r2 = r0.getCurrentActivity()
            if (r2 != 0) goto L21
            android.content.Context r2 = r0.getApplicationContext()
        L21:
            java.lang.Class r0 = r2.getClass()
            java.lang.String r0 = r0.getSimpleName()
            java.lang.String r3 = "OneSignal initialize using context: "
            java.lang.String r0 = r3.concat(r0)
            p000.PS0.m5634a(r0, r1)
            re1 r0 = p000.C12929re1.f56291a
            java.lang.String r0 = "appId"
            p000.AbstractC10379bz0.m10865q(r10, r0)
            re1 r0 = p000.C12929re1.f56291a
            r0.getClass()
            Wn0 r0 = p000.C12929re1.m33857d()
            Je1 r0 = (p000.C9149Je1) r0
            r0.getClass()
            fS0 r3 = p000.EnumC10941fS0.DEBUG
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "Calling deprecated initWithContext(context: "
            r4.<init>(r5)
            r4.append(r2)
            java.lang.String r5 = ", appId: "
            r4.append(r5)
            r4.append(r10)
            r5 = 41
            r4.append(r5)
            java.lang.String r4 = r4.toString()
            p000.PS0.m5637d(r3, r4)
            Ae1 r4 = p000.C8663Ae1.f381a
            r4.getClass()
            p000.C8663Ae1.m260d()
            java.lang.Object r4 = r0.f7303r
            monitor-enter(r4)
            sv0 r5 = r0.f7287b     // Catch: java.lang.Throwable -> L8d
            r5.getClass()     // Catch: java.lang.Throwable -> L8d
            sv0 r6 = p000.EnumC13142sv0.IN_PROGRESS     // Catch: java.lang.Throwable -> L8d
            r7 = 1
            if (r5 == r6) goto L83
            sv0 r8 = p000.EnumC13142sv0.SUCCESS     // Catch: java.lang.Throwable -> L8d
            if (r5 != r8) goto L81
            goto L83
        L81:
            r5 = 0
            goto L84
        L83:
            r5 = r7
        L84:
            if (r5 == 0) goto L8f
            java.lang.String r10 = "initWithContext: SDK already initialized or in progress"
            p000.PS0.m5637d(r3, r10)     // Catch: java.lang.Throwable -> L8d
            monitor-exit(r4)
            goto Lac
        L8d:
            r10 = move-exception
            goto Lbd
        L8f:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L8d
            java.lang.String r5 = "OneSignal initWithContext failed."
            r3.<init>(r5)     // Catch: java.lang.Throwable -> L8d
            r0.f7288c = r3     // Catch: java.lang.Throwable -> L8d
            r0.f7287b = r6     // Catch: java.lang.Throwable -> L8d
            QA r3 = p000.C90.m1075a()     // Catch: java.lang.Throwable -> L8d
            r0.f7286a = r3     // Catch: java.lang.Throwable -> L8d
            monitor-exit(r4)
            r0.m3858e(r2)     // Catch: java.lang.Exception -> Laf
            Me1 r3 = new Me1
            r3.<init>(r0, r2, r10, r1)
            p000.LV1.m4384h0(r3, r7)
        Lac:
            r9.oneSignalInitDone = r7
            return
        Laf:
            r10 = move-exception
            java.lang.IllegalStateException r1 = r0.f7288c
            if (r1 == 0) goto Lb7
            p000.C90.m1089h(r1, r10)
        Lb7:
            sv0 r1 = p000.EnumC13142sv0.FAILED
            r0.m3857d(r1)
            throw r10
        Lbd:
            monitor-exit(r4)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onesignal.rnonesignalandroid.RNOneSignal.initialize(java.lang.String):void");
    }

    @Override // com.facebook.react.bridge.BaseJavaModule, com.facebook.react.bridge.NativeModule
    public void invalidate() {
        removeObservers();
        this.notificationWillDisplayCache.clear();
        if (currentInstance == this) {
            currentInstance = null;
        }
        super.invalidate();
    }

    @Override // com.onesignal.rnonesignalandroid.NativeOneSignalSpec
    public void isLocationShared(Promise promise) {
        try {
            promise.resolve(Boolean.valueOf(C12929re1.m33855b().mo424c()));
        } catch (Throwable th) {
            logLocationModuleNotAvailable(th);
            promise.resolve(Boolean.FALSE);
        }
    }

    @Override // com.onesignal.rnonesignalandroid.NativeOneSignalSpec
    public void login(String str) {
        C10780eT0.C6499a c6499a;
        C12929re1 c12929re1 = C12929re1.f56291a;
        AbstractC10379bz0.m10865q(str, "externalId");
        C12929re1.f56291a.getClass();
        C9149Je1 c9149Je1 = (C9149Je1) C12929re1.m33857d();
        c9149Je1.getClass();
        PS0.m5637d(EnumC10941fS0.DEBUG, "Calling deprecated login(externalId: " + str + ", jwtBearerToken: ...null)");
        c9149Je1.m3861h("login");
        C10780eT0 c10780eT0 = (C10780eT0) c9149Je1.f7308w.getValue();
        c10780eT0.getClass();
        synchronized (c10780eT0.f44107e) {
            String externalId = ((C9226Kq0) c10780eT0.f44103a.m32482a()).getExternalId();
            String onesignalId = ((C9226Kq0) c10780eT0.f44103a.m32482a()).getOnesignalId();
            if (AbstractC10379bz0.m10859k(externalId, str)) {
                c6499a = null;
            } else {
                Rk2.m6472a(c10780eT0.f44104b, false, new C11106gT0(str), 1);
                String onesignalId2 = ((C9226Kq0) c10780eT0.f44103a.m32482a()).getOnesignalId();
                if (c10780eT0.f44106d.getUseIdentityVerification$com_onesignal_core() == ND0.REQUIRED || externalId != null) {
                    onesignalId = null;
                }
                c6499a = new C10780eT0.C6499a(c10780eT0.f44106d.getAppId(), onesignalId2, str, onesignalId);
            }
        }
        if (c6499a == null) {
            return;
        }
        LV1.m4384h0(new C9473Pe1(c9149Je1, c6499a, null), true);
    }

    @Override // com.onesignal.rnonesignalandroid.NativeOneSignalSpec
    public void logout() {
        C13228tT0.C8174a c8174a;
        C13817x22 c13817x22;
        C12929re1.f56291a.getClass();
        C9149Je1 c9149Je1 = (C9149Je1) C12929re1.m33857d();
        c9149Je1.getClass();
        PS0.m5637d(EnumC10941fS0.DEBUG, "Calling deprecated logout()");
        c9149Je1.m3861h(AdaptyCallHandler.LOGOUT);
        C13228tT0 c13228tT0 = (C13228tT0) c9149Je1.f7309x.getValue();
        synchronized (c13228tT0.f57745g) {
            if (((C9226Kq0) c13228tT0.f57739a.m32482a()).getExternalId() != null) {
                if (c13228tT0.f57744f.m6103b()) {
                    Rk2 rk2 = c13228tT0.f57740b;
                    C13980y22 c13980y22 = c13228tT0.f57743e;
                    C7791oD c7791oD = c13228tT0.f57742d;
                    if (c13228tT0.f57744f.m6102a()) {
                        String pushSubscriptionId = c7791oD.getPushSubscriptionId();
                        if (pushSubscriptionId != null && (c13817x22 = (C13817x22) c13980y22.m10930e(pushSubscriptionId)) != null) {
                            Q01.m5827y(c13817x22, "isDisabledInternally", true, 12);
                        }
                        Rk2.m6472a(rk2, true, null, 2);
                    }
                }
                Rk2.m6472a(c13228tT0.f57740b, false, null, 3);
                c8174a = new C13228tT0.C8174a(c13228tT0.f57742d.getAppId(), ((C9226Kq0) c13228tT0.f57739a.m32482a()).getOnesignalId());
            }
            c8174a = null;
        }
        if (c8174a == null) {
            return;
        }
        LV1.m4384h0(new C9527Qe1(c9149Je1, c8174a, null), true);
    }

    @Override // p000.InterfaceC10836eo0
    public void onNotificationPermissionChange(boolean z) {
        try {
            HashMap hashMap = new HashMap();
            hashMap.put(AdaptyUiEventListener.PERMISSION, Boolean.valueOf(z));
            emitOnPermissionChanged(C9727Tx1.m7182a(hashMap));
            PS0.m5634a("Sending permission change event", null);
        } catch (JSONException e) {
            logJSONException("onPermissionChanged", e);
        }
    }

    @Override // p000.InterfaceC9060Ho0
    public void onPushSubscriptionChange(C8751Bv1 c8751Bv1) {
        try {
            HashMap hashMap = new HashMap();
            hashMap.put("current", C9727Tx1.m7190i(c8751Bv1.f1416b));
            hashMap.put("previous", C9727Tx1.m7190i(c8751Bv1.f1415a));
            emitOnSubscriptionChanged(C9727Tx1.m7182a(hashMap));
            PS0.m5634a("Sending subscription change event", null);
        } catch (JSONException e) {
            logJSONException("onSubscriptionChanged", e);
        }
    }

    @Override // p000.InterfaceC12635pp0
    public void onUserStateChange(Kk2 kk2) {
        try {
            emitOnUserStateChanged(C9727Tx1.m7182a(C9727Tx1.m7193l(kk2)));
            PS0.m5634a("Sending user state change event", null);
        } catch (JSONException e) {
            logJSONException("onUserStateChanged", e);
        }
    }

    @Override // p000.InterfaceC8896En0
    public void onWillDisplay(InterfaceC9706Tn0 interfaceC9706Tn0) {
        if (!this.hasAddedNotificationForegroundListener) {
            ((C10964fc1) interfaceC9706Tn0).f45074a.f5509a.m7429a(Boolean.TRUE);
            return;
        }
        C10964fc1 c10964fc1 = (C10964fc1) interfaceC9706Tn0;
        H91 h91 = c10964fc1.f45074a;
        this.notificationWillDisplayCache.put(h91.f5512d, interfaceC9706Tn0);
        c10964fc1.getClass();
        PS0.m5634a("NotificationWillDisplayEvent.preventDefault(false)", null);
        c10964fc1.f45075b = true;
        try {
            emitOnNotificationWillDisplay(C9727Tx1.m7182a(C9727Tx1.m7189h(h91)));
        } catch (JSONException e) {
            logJSONException("onNotificationWillDisplay", e);
        }
    }

    @Override // com.onesignal.rnonesignalandroid.NativeOneSignalSpec
    public void optIn() {
        C8697Av1 c8697Av1 = (C8697Av1) ((Ok2) C12929re1.m33860g()).m5362b();
        c8697Av1.f46786a.f60102e = true;
        if (c8697Av1.f46786a.getRemoteDisabledReason() != 0) {
            Q01.m5813B(c8697Av1.f46786a, "remoteDisabledReason", 0, null, 12);
        }
        Q01.m5827y(c8697Av1.f46786a, "optedIn", true, 4);
    }

    @Override // com.onesignal.rnonesignalandroid.NativeOneSignalSpec
    public void optOut() {
        ((C8697Av1) ((Ok2) C12929re1.m33860g()).m5362b()).f46786a.m35643P(false);
    }

    @Override // com.onesignal.rnonesignalandroid.NativeOneSignalSpec
    public void paused(boolean z) {
        C12929re1.m33854a().mo24k(z);
    }

    @Override // com.onesignal.rnonesignalandroid.NativeOneSignalSpec
    public void permissionNative(Promise promise) {
        if (C12929re1.m33856c().mo961j()) {
            promise.resolve(2);
        } else {
            promise.resolve(1);
        }
    }

    @Override // com.onesignal.rnonesignalandroid.NativeOneSignalSpec
    public void preventDefault(String str) {
        InterfaceC9706Tn0 interfaceC9706Tn0 = this.notificationWillDisplayCache.get(str);
        if (interfaceC9706Tn0 != null) {
            PS0.m5634a("NotificationWillDisplayEvent.preventDefault(false)", null);
            ((C10964fc1) interfaceC9706Tn0).f45075b = true;
        } else {
            PS0.m5635b("Could not find onWillDisplayNotification event for notification with id: " + str, null);
        }
    }

    @Override // com.onesignal.rnonesignalandroid.NativeOneSignalSpec
    public void registerForProvisionalAuthorization(Callback callback) {
    }

    @Override // com.onesignal.rnonesignalandroid.NativeOneSignalSpec
    public void removeAlias(String str) {
        Ok2 ok2 = (Ok2) C12929re1.m33860g();
        AbstractC10379bz0.m10865q(str, "label");
        PS0.m5637d(EnumC10941fS0.DEBUG, "removeAlias(label: " + str + ')');
        if (str.length() == 0) {
            PS0.m5637d(EnumC10941fS0.ERROR, "Cannot remove empty alias");
        } else if (str.equals("onesignal_id")) {
            PS0.m5637d(EnumC10941fS0.ERROR, "Cannot remove 'onesignal_id' alias");
        } else {
            ok2.m5363d().remove(str);
        }
    }

    @Override // com.onesignal.rnonesignalandroid.NativeOneSignalSpec
    public void removeAliases(ReadableArray readableArray) {
        InterfaceC12472op0 m33860g = C12929re1.m33860g();
        ArrayList m7191j = C9727Tx1.m7191j(readableArray);
        Ok2 ok2 = (Ok2) m33860g;
        PS0.m5637d(EnumC10941fS0.DEBUG, "removeAliases(labels: " + m7191j + ')');
        Iterator it = m7191j.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            if (str.length() == 0) {
                PS0.m5637d(EnumC10941fS0.ERROR, "Cannot remove empty alias");
                return;
            } else if (str.equals("onesignal_id")) {
                PS0.m5637d(EnumC10941fS0.ERROR, "Cannot remove 'onesignal_id' alias");
                return;
            }
        }
        Iterator it2 = m7191j.iterator();
        while (it2.hasNext()) {
            ok2.m5363d().remove((String) it2.next());
        }
    }

    @Override // com.onesignal.rnonesignalandroid.NativeOneSignalSpec
    public void removeEmail(String str) {
        Object obj;
        Ok2 ok2 = (Ok2) C12929re1.m33860g();
        AbstractC10379bz0.m10865q(str, Scopes.EMAIL);
        PS0.m5637d(EnumC10941fS0.DEBUG, "removeEmail(email: " + str + ')');
        C10157af1.f20200a.getClass();
        if (!C10157af1.m9309b(str)) {
            PS0.m5637d(EnumC10941fS0.ERROR, "Cannot remove invalid email address as subscription: ".concat(str));
            return;
        }
        C13654w22 c13654w22 = (C13654w22) ok2.f11097a;
        C9591Rj1.f13307a.getClass();
        String m6470a = C9591Rj1.m6470a(str);
        List list = c13654w22.f59488e.f55277a;
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : list) {
            if (obj2 instanceof C8310vZ) {
                arrayList.add(obj2);
            }
        }
        Iterator it = arrayList.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            C8310vZ c8310vZ = (C8310vZ) obj;
            if (c8310vZ != null) {
                C13817x22 c13817x22 = c8310vZ.f46786a;
                if (AbstractC10379bz0.m10859k(c13817x22.getAddress(), str) || AbstractC10379bz0.m10859k(c13817x22.getAddress(), m6470a)) {
                    break;
                }
            }
        }
        C8310vZ c8310vZ2 = (C8310vZ) obj;
        if (c8310vZ2 != null) {
            c13654w22.m35307k(c8310vZ2);
        }
    }

    @Override // com.onesignal.rnonesignalandroid.NativeOneSignalSpec
    public void removeGroupedNotifications(String str) {
        C12929re1.m33856c().mo962k(str);
    }

    @Override // com.onesignal.rnonesignalandroid.NativeOneSignalSpec
    public void removeNotification(double d) {
        C12929re1.m33856c().mo963l((int) d);
    }

    @Override // com.onesignal.rnonesignalandroid.NativeOneSignalSpec
    public void removePushToStartToken(String str) {
    }

    @Override // com.onesignal.rnonesignalandroid.NativeOneSignalSpec
    public void removeSms(String str) {
        Object obj;
        Ok2 ok2 = (Ok2) C12929re1.m33860g();
        AbstractC10379bz0.m10865q(str, "sms");
        PS0.m5637d(EnumC10941fS0.DEBUG, "removeSms(sms: " + str + ')');
        C10157af1.f20200a.getClass();
        if (!C10157af1.m9310c(str)) {
            PS0.m5637d(EnumC10941fS0.ERROR, "Cannot remove invalid sms number as subscription: ".concat(str));
            return;
        }
        C13654w22 c13654w22 = (C13654w22) ok2.f11097a;
        C9591Rj1.f13307a.getClass();
        String m6470a = C9591Rj1.m6470a(str);
        List list = c13654w22.f59488e.f55277a;
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : list) {
            if (obj2 instanceof C14211zW1) {
                arrayList.add(obj2);
            }
        }
        Iterator it = arrayList.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            C14211zW1 c14211zW1 = (C14211zW1) obj;
            if (c14211zW1 != null) {
                C13817x22 c13817x22 = c14211zW1.f46786a;
                if (AbstractC10379bz0.m10859k(c13817x22.getAddress(), str) || AbstractC10379bz0.m10859k(c13817x22.getAddress(), m6470a)) {
                    break;
                }
            }
        }
        C14211zW1 c14211zW12 = (C14211zW1) obj;
        if (c14211zW12 != null) {
            c13654w22.m35307k(c14211zW12);
        }
    }

    @Override // com.onesignal.rnonesignalandroid.NativeOneSignalSpec
    public void removeTag(String str) {
        Ok2 ok2 = (Ok2) C12929re1.m33860g();
        AbstractC10379bz0.m10865q(str, "key");
        PS0.m5637d(EnumC10941fS0.DEBUG, "removeTag(key: " + str + ')');
        if (str.length() == 0) {
            PS0.m5637d(EnumC10941fS0.ERROR, "Cannot remove tag with empty key");
        } else {
            ((C12648pt1) ok2.f11099c.m32482a()).getTags().remove(str);
        }
    }

    @Override // com.onesignal.rnonesignalandroid.NativeOneSignalSpec
    public void removeTags(ReadableArray readableArray) {
        ((Ok2) C12929re1.m33860g()).m5364e(C9727Tx1.m7191j(readableArray));
    }

    @Override // com.onesignal.rnonesignalandroid.NativeOneSignalSpec
    public void removeTrigger(String str) {
        C12929re1.m33854a().mo26r(str);
    }

    @Override // com.onesignal.rnonesignalandroid.NativeOneSignalSpec
    public void removeTriggers(ReadableArray readableArray) {
        C12929re1.m33854a().mo19a(C9727Tx1.m7191j(readableArray));
    }

    @Override // com.onesignal.rnonesignalandroid.NativeOneSignalSpec
    public void requestLocationPermission() {
        try {
            InterfaceC10343bn0 m33855b = C12929re1.m33855b();
            int i = C0343FF.f4121a;
            m33855b.mo423b(new C0215DF());
        } catch (Throwable th) {
            logLocationModuleNotAvailable(th);
        }
    }

    @Override // com.onesignal.rnonesignalandroid.NativeOneSignalSpec
    public void requestNotificationPermission(boolean z, Promise promise) {
        if (C12929re1.m33856c().mo961j()) {
            promise.resolve(Boolean.TRUE);
            return;
        }
        InterfaceC9760Un0 m33856c = C12929re1.m33856c();
        C9941Xw1 c9941Xw1 = new C9941Xw1(promise, 0);
        int i = C0343FF.f4121a;
        C0027AP c0027ap = AbstractC0624JU.f7176a;
        C12780qj0 c12780qj0 = AbstractC11925lV0.f51611a;
        AbstractC10379bz0.m10865q(c12780qj0, "context");
        m33856c.mo958f(z, new C0279EF(c12780qj0, c9941Xw1));
    }

    @Override // com.onesignal.rnonesignalandroid.NativeOneSignalSpec
    public void setAlertLevel(double d) {
        C12929re1.f56291a.getClass();
        C2010cM c2010cM = ((C9149Je1) C12929re1.m33857d()).f7290e;
        EnumC10941fS0.Companion.getClass();
        EnumC10941fS0 enumC10941fS0 = EnumC10941fS0.values()[(int) d];
        c2010cM.getClass();
        AbstractC10379bz0.m10865q(enumC10941fS0, "value");
        PS0.f11585h = enumC10941fS0;
    }

    @Override // com.onesignal.rnonesignalandroid.NativeOneSignalSpec
    public void setLanguage(String str) {
        Ok2 ok2 = (Ok2) C12929re1.m33860g();
        AbstractC10379bz0.m10865q(str, "value");
        GI0 gi0 = (GI0) ok2.f11101e;
        C12648pt1 c12648pt1 = (C12648pt1) gi0.f4872a.m32482a();
        if (str.length() == 0) {
            str = gi0.f4873b.m3037a();
        }
        Q01.m5819I(c12648pt1, "language", str, null, 12);
    }

    @Override // com.onesignal.rnonesignalandroid.NativeOneSignalSpec
    public void setLocationShared(boolean z) {
        try {
            C12929re1.m33855b().mo422a(z);
        } catch (Throwable th) {
            logLocationModuleNotAvailable(th);
        }
    }

    @Override // com.onesignal.rnonesignalandroid.NativeOneSignalSpec
    public void setLogLevel(double d) {
        C12929re1.f56291a.getClass();
        C2010cM c2010cM = ((C9149Je1) C12929re1.m33857d()).f7290e;
        EnumC10941fS0.Companion.getClass();
        EnumC10941fS0 enumC10941fS0 = EnumC10941fS0.values()[(int) d];
        c2010cM.getClass();
        AbstractC10379bz0.m10865q(enumC10941fS0, "value");
        PS0.f11584g = enumC10941fS0;
    }

    @Override // com.onesignal.rnonesignalandroid.NativeOneSignalSpec
    public void setPrivacyConsentGiven(boolean z) {
        C12929re1.f56291a.getClass();
        C9149Je1 c9149Je1 = (C9149Je1) C12929re1.m33857d();
        Boolean bool = c9149Je1.f7302q;
        c9149Je1.f7302q = Boolean.valueOf(z);
        if (c9149Je1.f7287b == EnumC13142sv0.SUCCESS) {
            C7791oD m3859f = c9149Je1.m3859f();
            Boolean valueOf = Boolean.valueOf(z);
            m3859f.getClass();
            Q01.m5817G(m3859f, "consentGiven", valueOf);
            if (AbstractC10379bz0.m10859k(bool, Boolean.valueOf(z)) || !z) {
                return;
            }
            ((C9799Vf1) ((InterfaceC9976Yn0) c9149Je1.f7291f.getValue())).m7715g();
        }
    }

    @Override // com.onesignal.rnonesignalandroid.NativeOneSignalSpec
    public void setPrivacyConsentRequired(boolean z) {
        C12929re1.f56291a.getClass();
        C9149Je1 c9149Je1 = (C9149Je1) C12929re1.m33857d();
        c9149Je1.f7301p = Boolean.valueOf(z);
        if (c9149Je1.f7287b == EnumC13142sv0.SUCCESS) {
            C7791oD m3859f = c9149Je1.m3859f();
            Boolean valueOf = Boolean.valueOf(z);
            m3859f.getClass();
            Q01.m5817G(m3859f, "consentRequired", valueOf);
        }
    }

    @Override // com.onesignal.rnonesignalandroid.NativeOneSignalSpec
    public void setPushToStartToken(String str, String str2) {
    }

    @Override // com.onesignal.rnonesignalandroid.NativeOneSignalSpec
    public void setupDefaultLiveActivity(ReadableMap readableMap) {
    }

    @Override // com.onesignal.rnonesignalandroid.NativeOneSignalSpec
    public void startDefaultLiveActivity(String str, ReadableMap readableMap, ReadableMap readableMap2) {
    }

    @Override // com.onesignal.rnonesignalandroid.NativeOneSignalSpec
    public void trackEvent(String str, ReadableMap readableMap) {
        InterfaceC12472op0 m33860g = C12929re1.m33860g();
        HashMap<String, Object> hashMap = readableMap != null ? readableMap.toHashMap() : new HashMap<>();
        Ok2 ok2 = (Ok2) m33860g;
        AbstractC10379bz0.m10865q(str, "name");
        C9406Nz0.f10562a.getClass();
        if (!C9406Nz0.m5081c(hashMap)) {
            PS0.m5637d(EnumC10941fS0.ERROR, "Custom event properties are not JSON-serializable");
            return;
        }
        C7729nI c7729nI = (C7729nI) ok2.f11100d;
        String appId = ((C7791oD) c7729nI.f53104b.m32482a()).getAppId();
        C9280Lq0 c9280Lq0 = c7729nI.f53103a;
        H02.m2946u(c7729nI.f53105c, new Qc2(appId, ((C9226Kq0) c9280Lq0.m32482a()).getOnesignalId(), ((C9226Kq0) c9280Lq0.m32482a()).getExternalId(), System.currentTimeMillis(), str, hashMap != null ? C9406Nz0.m5082d(hashMap).toString() : null));
    }
}
