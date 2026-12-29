package com.reactnativegooglesignin;

import android.app.Activity;
import android.content.Intent;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.bridge.WritableMap;
import com.google.android.gms.auth.api.signin.GoogleSignIn;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInClient;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.auth.api.signin.GoogleSignInStatusCodes;
import com.google.android.gms.common.GoogleApiAvailability;
import com.google.android.gms.common.Scopes;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.tasks.Task;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.utils.Logger;
import io.sentry.android.core.AbstractC6925S;
import java.util.HashMap;
import java.util.Map;
import p000.AbstractC11807kl2;
import p000.AsyncTaskC9887Ww1;
import p000.C12156mt1;
import p000.C7700mq;
import p000.C9813Vm1;
import p000.C9833Vw1;
import p000.RunnableC10383c01;
import p000.RunnableC12416oV0;
import p000.WX0;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public class RNGoogleSigninModule extends NativeGoogleSigninSpec {
    public static final String PLAY_SERVICES_NOT_AVAILABLE = "PLAY_SERVICES_NOT_AVAILABLE";
    public static final int RC_SIGN_IN = 9001;
    public static final int REQUEST_CODE_ADD_SCOPES = 53295;
    public static final int REQUEST_CODE_RECOVER_AUTH = 53294;
    private static final String SHOULD_RECOVER = "SHOULD_RECOVER";
    private GoogleSignInClient _apiClient;
    private C9813Vm1 pendingAuthRecovery;
    private final C12156mt1 signInOrAddScopesPromiseWrapper;
    private final C12156mt1 silentSignInPromiseWrapper;
    private final C12156mt1 tokenClearingPromiseWrapper;
    private final C12156mt1 tokenRetrievalPromiseWrapper;

    public RNGoogleSigninModule(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
        this.signInOrAddScopesPromiseWrapper = new C12156mt1();
        this.silentSignInPromiseWrapper = new C12156mt1();
        this.tokenRetrievalPromiseWrapper = new C12156mt1();
        this.tokenClearingPromiseWrapper = new C12156mt1();
        reactApplicationContext.addActivityEventListener(new C7700mq(this, 3));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleSignInTaskResult(Task<GoogleSignInAccount> task, C12156mt1 c12156mt1) {
        try {
            GoogleSignInAccount result = task.getResult(ApiException.class);
            if (result != null) {
                c12156mt1.m32549b(AbstractC11807kl2.m32041a(result));
                return;
            }
            String str = c12156mt1.f52806b;
            Promise promise = c12156mt1.f52805a;
            if (promise == null) {
                AbstractC6925S.m30751h(NativeGoogleSigninSpec.NAME, "cannot reject promise because it's null");
                return;
            }
            c12156mt1.f52806b = null;
            c12156mt1.f52805a = null;
            promise.reject(str, "GoogleSignInAccount instance was null");
        } catch (ApiException e) {
            if (e.getStatusCode() != 10) {
                c12156mt1.m32548a(e);
                return;
            }
            String valueOf = String.valueOf(10);
            Promise promise2 = c12156mt1.f52805a;
            if (promise2 == null) {
                AbstractC6925S.m30751h(NativeGoogleSigninSpec.NAME, "cannot reject promise because it's null");
                return;
            }
            c12156mt1.f52806b = null;
            c12156mt1.f52805a = null;
            promise2.reject(valueOf, "DEVELOPER_ERROR: Follow troubleshooting instructions at https://react-native-google-signin.github.io/docs/troubleshooting");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: handleSignOutOrRevokeAccessTask, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public void lambda$signOut$3(Task<Void> task, Promise promise) {
        if (task.isSuccessful()) {
            promise.resolve(null);
            return;
        }
        Exception exception = task.getException();
        int statusCode = exception instanceof ApiException ? ((ApiException) exception).getStatusCode() : 8;
        promise.reject(String.valueOf(statusCode), GoogleSignInStatusCodes.getStatusCodeString(statusCode));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$signIn$2(Activity activity) {
        m25054xcc933c3a(activity, this._apiClient.getSignInIntent(), RC_SIGN_IN);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$signInSilently$0(Task task) {
        handleSignInTaskResult(task, this.silentSignInPromiseWrapper);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$signInSilently$1() {
        Task<GoogleSignInAccount> silentSignIn = this._apiClient.silentSignIn();
        if (silentSignIn.isSuccessful()) {
            handleSignInTaskResult(silentSignIn, this.silentSignInPromiseWrapper);
        } else {
            silentSignIn.addOnCompleteListener(new WX0(this, 10));
        }
    }

    public static void rejectWithNullActivity(Promise promise) {
        promise.reject("NULL_PRESENTER", "Current activity is null. Cannot present sign-in UI.");
    }

    private void rejectWithNullClientError(Promise promise) {
        promise.reject(NativeGoogleSigninSpec.NAME, "apiClient is null - call configure() first");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void rerunFailedAuthTokenTask() {
        WritableMap writableMap = this.pendingAuthRecovery.f16472a;
        if (writableMap != null) {
            new AsyncTaskC9887Ww1(this, 0).execute(writableMap, null);
            return;
        }
        C12156mt1 c12156mt1 = this.tokenRetrievalPromiseWrapper;
        String str = c12156mt1.f52806b;
        Promise promise = c12156mt1.f52805a;
        if (promise == null) {
            AbstractC6925S.m30751h(NativeGoogleSigninSpec.NAME, "cannot reject promise because it's null");
            return;
        }
        c12156mt1.f52806b = null;
        c12156mt1.f52805a = null;
        promise.reject(str, "rerunFailedAuthTokenTask: recovery failed");
    }

    /* renamed from: safedk_Activity_startActivityForResult_206f42f0b65887e835d87ee52d14d221 */
    public static void m25054xcc933c3a(Activity p0, Intent p1, int p2) {
        Logger.m26786d("SafeDK-Special|SafeDK: Call> Landroid/app/Activity;->startActivityForResult(Landroid/content/Intent;I)V");
        if (p1 == null) {
            return;
        }
        BrandSafetyUtils.detectAdClick(p1, "com.facebook.react");
        p0.startActivityForResult(p1, p2);
    }

    private void startTokenRetrievalTaskWithRecovery(GoogleSignInAccount googleSignInAccount) {
        WritableMap m32041a = AbstractC11807kl2.m32041a(googleSignInAccount);
        WritableMap createMap = Arguments.createMap();
        createMap.putBoolean(SHOULD_RECOVER, true);
        new AsyncTaskC9887Ww1(this, 0).execute(m32041a, createMap);
    }

    @Override // com.reactnativegooglesignin.NativeGoogleSigninSpec
    @ReactMethod
    public void addScopes(ReadableMap readableMap, Promise promise) {
        Activity currentActivity = getCurrentActivity();
        if (currentActivity == null) {
            rejectWithNullActivity(promise);
            return;
        }
        GoogleSignInAccount lastSignedInAccount = GoogleSignIn.getLastSignedInAccount(getReactApplicationContext());
        if (lastSignedInAccount == null) {
            promise.resolve(Boolean.FALSE);
            return;
        }
        this.signInOrAddScopesPromiseWrapper.m32550c(promise, "addScopes");
        ReadableArray array = readableMap.getArray("scopes");
        int size = array.size();
        Scope[] scopeArr = new Scope[size];
        for (int i = 0; i < size; i++) {
            scopeArr[i] = new Scope(array.getString(i));
        }
        GoogleSignIn.requestPermissions(currentActivity, REQUEST_CODE_ADD_SCOPES, lastSignedInAccount, scopeArr);
    }

    @Override // com.reactnativegooglesignin.NativeGoogleSigninSpec
    @ReactMethod
    public void clearCachedAccessToken(String str, Promise promise) {
        this.tokenClearingPromiseWrapper.m32550c(promise, "clearCachedAccessToken");
        new AsyncTaskC9887Ww1(this, 1).execute(str);
    }

    @Override // com.reactnativegooglesignin.NativeGoogleSigninSpec
    @ReactMethod
    public void configure(ReadableMap readableMap, Promise promise) {
        ReadableArray array = readableMap.hasKey("scopes") ? readableMap.getArray("scopes") : Arguments.createArray();
        String string = readableMap.hasKey("webClientId") ? readableMap.getString("webClientId") : null;
        boolean z = readableMap.hasKey("offlineAccess") && readableMap.getBoolean("offlineAccess");
        boolean z2 = readableMap.hasKey("forceCodeForRefreshToken") && readableMap.getBoolean("forceCodeForRefreshToken");
        String string2 = readableMap.hasKey("accountName") ? readableMap.getString("accountName") : null;
        String string3 = readableMap.hasKey("hostedDomain") ? readableMap.getString("hostedDomain") : null;
        int size = array.size();
        Scope[] scopeArr = new Scope[size];
        for (int i = 0; i < size; i++) {
            scopeArr[i] = new Scope(array.getString(i));
        }
        GoogleSignInOptions.Builder requestScopes = new GoogleSignInOptions.Builder(GoogleSignInOptions.DEFAULT_SIGN_IN).requestScopes(new Scope(Scopes.EMAIL), scopeArr);
        if (string != null && !string.isEmpty()) {
            requestScopes.requestIdToken(string);
            if (z) {
                requestScopes.requestServerAuthCode(string, z2);
            }
        }
        if (string2 != null && !string2.isEmpty()) {
            requestScopes.setAccountName(string2);
        }
        if (string3 != null && !string3.isEmpty()) {
            requestScopes.setHostedDomain(string3);
        }
        this._apiClient = GoogleSignIn.getClient(getReactApplicationContext(), requestScopes.build());
        promise.resolve(null);
    }

    @Override // com.reactnativegooglesignin.NativeGoogleSigninSpec
    @ReactMethod(isBlockingSynchronousMethod = true)
    public WritableMap getCurrentUser() {
        GoogleSignInAccount lastSignedInAccount = GoogleSignIn.getLastSignedInAccount(getReactApplicationContext());
        if (lastSignedInAccount == null) {
            return null;
        }
        return AbstractC11807kl2.m32041a(lastSignedInAccount);
    }

    public C12156mt1 getTokenClearingPromiseWrapper() {
        return this.tokenClearingPromiseWrapper;
    }

    public C12156mt1 getTokenRetrievalPromiseWrapper() {
        return this.tokenRetrievalPromiseWrapper;
    }

    @Override // com.reactnativegooglesignin.NativeGoogleSigninSpec
    @ReactMethod
    public void getTokens(Promise promise) {
        GoogleSignInAccount lastSignedInAccount = GoogleSignIn.getLastSignedInAccount(getReactApplicationContext());
        if (lastSignedInAccount == null) {
            promise.reject("getTokens", "getTokens requires a user to be signed in");
        } else {
            this.tokenRetrievalPromiseWrapper.m32550c(promise, "getTokens");
            startTokenRetrievalTaskWithRecovery(lastSignedInAccount);
        }
    }

    @Override // com.reactnativegooglesignin.NativeGoogleSigninSpec
    public Map<String, Object> getTypedExportedConstants() {
        HashMap hashMap = new HashMap();
        hashMap.put("BUTTON_SIZE_ICON", 2);
        hashMap.put("BUTTON_SIZE_STANDARD", 0);
        hashMap.put("BUTTON_SIZE_WIDE", 1);
        hashMap.put("SIGN_IN_CANCELLED", String.valueOf(GoogleSignInStatusCodes.SIGN_IN_CANCELLED));
        hashMap.put("SIGN_IN_REQUIRED", String.valueOf(4));
        hashMap.put("SCOPES_ALREADY_GRANTED", "NEVER_HAPPENS_ON_ANDROID");
        hashMap.put("ONE_TAP_START_FAILED", "ONE_TAP_START_FAILED");
        hashMap.put("NO_SAVED_CREDENTIAL_FOUND", "NO_SAVED_CREDENTIAL_FOUND");
        hashMap.put("IN_PROGRESS", "ASYNC_OP_IN_PROGRESS");
        hashMap.put(PLAY_SERVICES_NOT_AVAILABLE, PLAY_SERVICES_NOT_AVAILABLE);
        return hashMap;
    }

    @Override // com.reactnativegooglesignin.NativeGoogleSigninSpec
    @ReactMethod(isBlockingSynchronousMethod = true)
    public boolean hasPreviousSignIn() {
        return GoogleSignIn.getLastSignedInAccount(getReactApplicationContext()) != null;
    }

    @Override // com.reactnativegooglesignin.NativeGoogleSigninSpec
    @ReactMethod
    public void playServicesAvailable(boolean z, Promise promise) {
        Activity currentActivity = getCurrentActivity();
        if (currentActivity == null) {
            AbstractC6925S.m30769z(NativeGoogleSigninSpec.NAME, "could not determine playServicesAvailable, activity is null");
            rejectWithNullActivity(promise);
            return;
        }
        GoogleApiAvailability googleApiAvailability = GoogleApiAvailability.getInstance();
        int isGooglePlayServicesAvailable = googleApiAvailability.isGooglePlayServicesAvailable(currentActivity);
        if (isGooglePlayServicesAvailable == 0) {
            promise.resolve(Boolean.TRUE);
            return;
        }
        if (z && googleApiAvailability.isUserResolvableError(isGooglePlayServicesAvailable)) {
            googleApiAvailability.getErrorDialog(currentActivity, isGooglePlayServicesAvailable, 2404).show();
        }
        promise.reject(PLAY_SERVICES_NOT_AVAILABLE, "Play services not available");
    }

    @Override // com.reactnativegooglesignin.NativeGoogleSigninSpec
    @ReactMethod
    public void revokeAccess(Promise promise) {
        GoogleSignInClient googleSignInClient = this._apiClient;
        if (googleSignInClient == null) {
            rejectWithNullClientError(promise);
        } else {
            googleSignInClient.revokeAccess().addOnCompleteListener(new C9833Vw1(this, promise, 1));
        }
    }

    @Override // com.reactnativegooglesignin.NativeGoogleSigninSpec
    @ReactMethod
    public void signIn(ReadableMap readableMap, Promise promise) {
        if (this._apiClient == null) {
            rejectWithNullClientError(promise);
            return;
        }
        Activity currentActivity = getCurrentActivity();
        if (currentActivity == null) {
            rejectWithNullActivity(promise);
        } else {
            this.signInOrAddScopesPromiseWrapper.m32550c(promise, "signIn");
            UiThreadUtil.runOnUiThread(new RunnableC10383c01(21, this, currentActivity));
        }
    }

    @Override // com.reactnativegooglesignin.NativeGoogleSigninSpec
    @ReactMethod
    public void signInSilently(Promise promise) {
        if (this._apiClient == null) {
            rejectWithNullClientError(promise);
        } else {
            this.silentSignInPromiseWrapper.m32550c(promise, "signInSilently");
            UiThreadUtil.runOnUiThread(new RunnableC12416oV0(this, 25));
        }
    }

    @Override // com.reactnativegooglesignin.NativeGoogleSigninSpec
    @ReactMethod
    public void signOut(Promise promise) {
        GoogleSignInClient googleSignInClient = this._apiClient;
        if (googleSignInClient == null) {
            rejectWithNullClientError(promise);
        } else {
            googleSignInClient.signOut().addOnCompleteListener(new C9833Vw1(this, promise, 0));
        }
    }
}
