package p000;

import android.accounts.Account;
import android.app.Activity;
import android.content.Intent;
import android.os.AsyncTask;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.WritableMap;
import com.google.android.gms.auth.GoogleAuthUtil;
import com.google.android.gms.auth.UserRecoverableAuthException;
import com.google.android.gms.common.Scopes;
import com.reactnativegooglesignin.NativeGoogleSigninSpec;
import com.reactnativegooglesignin.RNGoogleSigninModule;
import com.safedk.android.utils.Logger;
import io.sentry.android.core.AbstractC6925S;
import java.lang.ref.WeakReference;

/* renamed from: Ww1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class AsyncTaskC9887Ww1 extends AsyncTask {

    /* renamed from: a */
    public final /* synthetic */ int f17302a;

    /* renamed from: b */
    public final WeakReference f17303b;

    public AsyncTaskC9887Ww1(RNGoogleSigninModule rNGoogleSigninModule, int i) {
        this.f17302a = i;
        switch (i) {
            case 1:
                this.f17303b = new WeakReference(rNGoogleSigninModule);
                break;
            default:
                this.f17303b = new WeakReference(rNGoogleSigninModule);
                break;
        }
    }

    /* renamed from: a */
    public static void m8084a(RNGoogleSigninModule rNGoogleSigninModule, WritableMap writableMap) {
        ReactApplicationContext reactApplicationContext;
        String string = writableMap.getMap("user").getString(Scopes.EMAIL);
        reactApplicationContext = rNGoogleSigninModule.getReactApplicationContext();
        Account account = new Account(string, "com.google");
        ReadableArray array = writableMap.getArray("scopes");
        StringBuilder sb = new StringBuilder("oauth2:");
        for (int i = 0; i < array.size(); i++) {
            sb.append(array.getString(i));
            sb.append(" ");
        }
        writableMap.putString("accessToken", GoogleAuthUtil.getToken(reactApplicationContext, account, sb.toString().trim()));
    }

    /* renamed from: safedk_Activity_startActivityForResult_206f42f0b65887e835d87ee52d14d221 */
    public static void m8085xcc933c3a(Activity p0, Intent p1, int p2) {
        Logger.m26786d("SafeDK-Special|SafeDK: Call> Landroid/app/Activity;->startActivityForResult(Landroid/content/Intent;I)V");
        if (p1 == null) {
            return;
        }
        p0.startActivityForResult(p1, p2);
    }

    @Override // android.os.AsyncTask
    public final Object doInBackground(Object[] objArr) {
        Activity currentActivity;
        ReactApplicationContext reactApplicationContext;
        switch (this.f17302a) {
            case 0:
                WritableMap[] writableMapArr = (WritableMap[]) objArr;
                WritableMap writableMap = writableMapArr[0];
                RNGoogleSigninModule rNGoogleSigninModule = (RNGoogleSigninModule) this.f17303b.get();
                if (rNGoogleSigninModule != null) {
                    try {
                        m8084a(rNGoogleSigninModule, writableMap);
                        rNGoogleSigninModule.getTokenRetrievalPromiseWrapper().m32549b(writableMap);
                        break;
                    } catch (Exception e) {
                        WritableMap writableMap2 = writableMapArr.length >= 2 ? writableMapArr[1] : null;
                        if (!(e instanceof UserRecoverableAuthException)) {
                            rNGoogleSigninModule.getTokenRetrievalPromiseWrapper().m32548a(e);
                            break;
                        } else if (writableMap2 == null || !writableMap2.hasKey("SHOULD_RECOVER") || !writableMap2.getBoolean("SHOULD_RECOVER")) {
                            rNGoogleSigninModule.getTokenRetrievalPromiseWrapper().m32548a(e);
                            break;
                        } else {
                            currentActivity = rNGoogleSigninModule.getCurrentActivity();
                            if (currentActivity != null) {
                                rNGoogleSigninModule.pendingAuthRecovery = new C9813Vm1(writableMap);
                                m8085xcc933c3a(currentActivity, ((UserRecoverableAuthException) e).getIntent(), RNGoogleSigninModule.REQUEST_CODE_RECOVER_AUTH);
                                break;
                            } else {
                                rNGoogleSigninModule.pendingAuthRecovery = null;
                                C12156mt1 tokenRetrievalPromiseWrapper = rNGoogleSigninModule.getTokenRetrievalPromiseWrapper();
                                String str = "Cannot attempt recovery auth because app is not in foreground. " + e.getLocalizedMessage();
                                String str2 = tokenRetrievalPromiseWrapper.f52806b;
                                Promise promise = tokenRetrievalPromiseWrapper.f52805a;
                                if (promise != null) {
                                    tokenRetrievalPromiseWrapper.f52806b = null;
                                    tokenRetrievalPromiseWrapper.f52805a = null;
                                    promise.reject(str2, str);
                                    break;
                                } else {
                                    AbstractC6925S.m30751h(NativeGoogleSigninSpec.NAME, "cannot reject promise because it's null");
                                    break;
                                }
                            }
                        }
                    }
                }
                break;
            default:
                String[] strArr = (String[]) objArr;
                RNGoogleSigninModule rNGoogleSigninModule2 = (RNGoogleSigninModule) this.f17303b.get();
                if (rNGoogleSigninModule2 != null) {
                    C12156mt1 tokenClearingPromiseWrapper = rNGoogleSigninModule2.getTokenClearingPromiseWrapper();
                    try {
                        reactApplicationContext = rNGoogleSigninModule2.getReactApplicationContext();
                        GoogleAuthUtil.clearToken(reactApplicationContext, strArr[0]);
                        tokenClearingPromiseWrapper.m32549b(null);
                        break;
                    } catch (Exception e2) {
                        tokenClearingPromiseWrapper.m32548a(e2);
                        break;
                    }
                }
                break;
        }
        return null;
    }
}
