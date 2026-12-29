package p000;

import android.app.Activity;
import android.content.Intent;
import com.app.gamebooster.BridgeModule;
import com.app.gamebooster.turbomodule.androidoverlay.NativeAndroidOverlayModule;
import com.app.gamebooster.turbomodule.vpn.NativeVpnModule;
import com.facebook.react.bridge.BaseActivityEventListener;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.google.android.gms.auth.api.signin.GoogleSignIn;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.tasks.Task;
import com.reactnativegooglesignin.NativeGoogleSigninSpec;
import com.reactnativegooglesignin.RNGoogleSigninModule;
import io.sentry.android.core.AbstractC6925S;

/* renamed from: mq */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C7700mq extends BaseActivityEventListener {

    /* renamed from: a */
    public final /* synthetic */ int f52758a;

    /* renamed from: b */
    public final /* synthetic */ ReactContextBaseJavaModule f52759b;

    public /* synthetic */ C7700mq(ReactContextBaseJavaModule reactContextBaseJavaModule, int i) {
        this.f52758a = i;
        this.f52759b = reactContextBaseJavaModule;
    }

    @Override // com.facebook.react.bridge.BaseActivityEventListener, com.facebook.react.bridge.ActivityEventListener
    public final void onActivityResult(Activity activity, int i, int i2, Intent intent) {
        C0743L4 c0743l4;
        C0743L4 c0743l42;
        C0743L4 c0743l43;
        C12156mt1 c12156mt1;
        C12156mt1 c12156mt12;
        C12156mt1 c12156mt13;
        C12156mt1 c12156mt14;
        switch (this.f52758a) {
            case 0:
                c0743l4 = ((BridgeModule) this.f52759b).activityResultDispatcher;
                c0743l4.m4239a(i, i2, intent);
                break;
            case 1:
                AbstractC10379bz0.m10865q(activity, "activity");
                c0743l42 = ((NativeAndroidOverlayModule) this.f52759b).activityResultDispatcher;
                c0743l42.m4239a(i, i2, intent);
                break;
            case 2:
                AbstractC10379bz0.m10865q(activity, "activity");
                c0743l43 = ((NativeVpnModule) this.f52759b).activityResultDispatcher;
                c0743l43.m4239a(i, i2, intent);
                break;
            default:
                RNGoogleSigninModule rNGoogleSigninModule = (RNGoogleSigninModule) this.f52759b;
                if (i != 9001) {
                    if (i != 53294) {
                        if (i == 53295) {
                            if (i2 != -1) {
                                c12156mt1 = rNGoogleSigninModule.signInOrAddScopesPromiseWrapper;
                                String str = c12156mt1.f52806b;
                                Promise promise = c12156mt1.f52805a;
                                if (promise != null) {
                                    c12156mt1.f52806b = null;
                                    c12156mt1.f52805a = null;
                                    promise.reject(str, "Failed to add scopes.");
                                    break;
                                } else {
                                    AbstractC6925S.m30751h(NativeGoogleSigninSpec.NAME, "cannot reject promise because it's null");
                                    break;
                                }
                            } else {
                                c12156mt12 = rNGoogleSigninModule.signInOrAddScopesPromiseWrapper;
                                c12156mt12.m32549b(Boolean.TRUE);
                                break;
                            }
                        }
                    } else if (i2 != -1) {
                        c12156mt13 = rNGoogleSigninModule.tokenRetrievalPromiseWrapper;
                        String str2 = c12156mt13.f52806b;
                        Promise promise2 = c12156mt13.f52805a;
                        if (promise2 != null) {
                            c12156mt13.f52806b = null;
                            c12156mt13.f52805a = null;
                            promise2.reject(str2, "Failed authentication recovery attempt, probably user-rejected.");
                            break;
                        } else {
                            AbstractC6925S.m30751h(NativeGoogleSigninSpec.NAME, "cannot reject promise because it's null");
                            break;
                        }
                    } else {
                        rNGoogleSigninModule.rerunFailedAuthTokenTask();
                        break;
                    }
                } else {
                    Task<GoogleSignInAccount> signedInAccountFromIntent = GoogleSignIn.getSignedInAccountFromIntent(intent);
                    c12156mt14 = rNGoogleSigninModule.signInOrAddScopesPromiseWrapper;
                    rNGoogleSigninModule.handleSignInTaskResult(signedInAccountFromIntent, c12156mt14);
                    break;
                }
                break;
        }
    }
}
