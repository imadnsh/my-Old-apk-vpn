package com.google.android.gms.auth.api.signin.internal;

import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.os.Bundle;
import android.os.Looper;
import android.view.MotionEvent;
import android.view.accessibility.AccessibilityEvent;
import androidx.activity.ComponentActivity;
import androidx.fragment.app.FragmentActivity;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInApi;
import com.google.android.gms.auth.api.signin.GoogleSignInStatusCodes;
import com.google.android.gms.auth.api.signin.SignInAccount;
import com.google.android.gms.common.annotation.KeepName;
import com.google.android.gms.common.api.Status;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.utils.Logger;
import io.sentry.android.core.AbstractC6925S;
import java.lang.reflect.Modifier;
import p000.AbstractC11426iQ0;
import p000.AbstractC11752kQ0;
import p000.C11915lQ0;
import p000.C12078mQ0;
import p000.C12241nQ0;
import p000.C12406oQ0;
import p000.WX1;

@KeepName
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class SignInHubActivity extends FragmentActivity {
    private static boolean zba;
    private boolean zbb = false;
    private SignInConfiguration zbc;
    private boolean zbd;
    private int zbe;
    private Intent zbf;

    /* renamed from: safedk_ComponentActivity_startActivityForResult_400537aeb948a6492f65a13e4d0b0824 */
    public static void m16311x9fe139eb(ComponentActivity p0, Intent p1, int p2) {
        Logger.m26786d("SafeDK-Special|SafeDK: Call> Landroidx/activity/ComponentActivity;->startActivityForResult(Landroid/content/Intent;I)V");
        if (p1 == null) {
            return;
        }
        BrandSafetyUtils.detectAdClick(p1, "com.google.android.gms.auth");
        p0.startActivityForResult(p1, p2);
    }

    private final void zbc(String str) {
        Intent intent = new Intent(str);
        if (str.equals("com.google.android.gms.auth.GOOGLE_SIGN_IN")) {
            intent.setPackage("com.google.android.gms");
        } else {
            intent.setPackage(getPackageName());
        }
        intent.putExtra("config", this.zbc);
        try {
            m16311x9fe139eb(this, intent, 40962);
        } catch (ActivityNotFoundException unused) {
            this.zbb = true;
            AbstractC6925S.m30769z("AuthSignInClient", "Could not launch sign in Intent. Google Play Service is probably being updated...");
            zbe(17);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [XN0, java.lang.Object] */
    private final void zbd() {
        AbstractC11752kQ0 supportLoaderManager = getSupportLoaderManager();
        zbv zbvVar = new zbv(this, null);
        C12406oQ0 c12406oQ0 = (C12406oQ0) supportLoaderManager;
        ?? r3 = c12406oQ0.f53982a;
        C12241nQ0 c12241nQ0 = c12406oQ0.f53983b;
        boolean z = c12241nQ0.f53202b;
        WX1 wx1 = c12241nQ0.f53201a;
        if (z) {
            throw new IllegalStateException("Called while creating a loader");
        }
        if (Looper.getMainLooper() != Looper.myLooper()) {
            throw new IllegalStateException("initLoader must be called on the main thread");
        }
        C11915lQ0 c11915lQ0 = (C11915lQ0) wx1.m7962c(0);
        if (c11915lQ0 == 0) {
            try {
                c12241nQ0.f53202b = true;
                AbstractC11426iQ0 onCreateLoader = zbvVar.onCreateLoader(0, null);
                if (onCreateLoader == null) {
                    throw new IllegalArgumentException("Object returned from onCreateLoader must not be null");
                }
                if (onCreateLoader.getClass().isMemberClass() && !Modifier.isStatic(onCreateLoader.getClass().getModifiers())) {
                    throw new IllegalArgumentException("Object returned from onCreateLoader must not be a non-static inner member class: " + onCreateLoader);
                }
                C11915lQ0 c11915lQ02 = new C11915lQ0(onCreateLoader);
                wx1.m7963d(0, c11915lQ02);
                c12241nQ0.f53202b = false;
                C12078mQ0 c12078mQ0 = new C12078mQ0(c11915lQ02.f51556l, zbvVar);
                c11915lQ02.m6703d(r3, c12078mQ0);
                C12078mQ0 c12078mQ02 = c11915lQ02.f51558n;
                if (c12078mQ02 != null) {
                    c11915lQ02.mo6707h(c12078mQ02);
                }
                c11915lQ02.f51557m = r3;
                c11915lQ02.f51558n = c12078mQ0;
            } catch (Throwable th) {
                c12241nQ0.f53202b = false;
                throw th;
            }
        } else {
            C12078mQ0 c12078mQ03 = new C12078mQ0(c11915lQ0.f51556l, zbvVar);
            c11915lQ0.m6703d(r3, c12078mQ03);
            C12078mQ0 c12078mQ04 = c11915lQ0.f51558n;
            if (c12078mQ04 != null) {
                c11915lQ0.mo6707h(c12078mQ04);
            }
            c11915lQ0.f51557m = r3;
            c11915lQ0.f51558n = c12078mQ03;
        }
        zba = false;
    }

    private final void zbe(int i) {
        Status status = new Status(i);
        Intent intent = new Intent();
        intent.putExtra("googleSignInStatus", status);
        setResult(0, intent);
        finish();
        zba = false;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        return true;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.activityOnTouch(this, "com.google.android.gms.auth", me);
        return super.dispatchTouchEvent(me);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onActivityResult(int i, int i2, Intent intent) {
        if (this.zbb) {
            return;
        }
        setResult(0);
        if (i != 40962) {
            return;
        }
        if (intent != null) {
            SignInAccount signInAccount = (SignInAccount) intent.getParcelableExtra(GoogleSignInApi.EXTRA_SIGN_IN_ACCOUNT);
            if (signInAccount != null && signInAccount.zba() != null) {
                GoogleSignInAccount zba2 = signInAccount.zba();
                if (zba2 == null) {
                    AbstractC6925S.m30751h("AuthSignInClient", "Google account is null");
                    zbe(GoogleSignInStatusCodes.SIGN_IN_FAILED);
                    return;
                }
                zbn.zba(this).zbc(this.zbc.zba(), zba2);
                intent.removeExtra(GoogleSignInApi.EXTRA_SIGN_IN_ACCOUNT);
                intent.putExtra("googleSignInAccount", zba2);
                this.zbd = true;
                this.zbe = i2;
                this.zbf = intent;
                zbd();
                return;
            }
            if (intent.hasExtra("errorCode")) {
                int intExtra = intent.getIntExtra("errorCode", 8);
                if (intExtra == 13) {
                    intExtra = GoogleSignInStatusCodes.SIGN_IN_CANCELLED;
                }
                zbe(intExtra);
                return;
            }
        }
        zbe(8);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Intent intent = getIntent();
        String action = intent.getAction();
        if (action == null) {
            AbstractC6925S.m30751h("AuthSignInClient", "Null action");
            zbe(GoogleSignInStatusCodes.SIGN_IN_FAILED);
            return;
        }
        if (action.equals("com.google.android.gms.auth.NO_IMPL")) {
            AbstractC6925S.m30751h("AuthSignInClient", "Action not implemented");
            zbe(GoogleSignInStatusCodes.SIGN_IN_FAILED);
            return;
        }
        if (!action.equals("com.google.android.gms.auth.GOOGLE_SIGN_IN") && !action.equals("com.google.android.gms.auth.APPAUTH_SIGN_IN")) {
            AbstractC6925S.m30751h("AuthSignInClient", "Unknown action: ".concat(String.valueOf(intent.getAction())));
            finish();
            return;
        }
        Bundle bundleExtra = intent.getBundleExtra("config");
        if (bundleExtra == null) {
            AbstractC6925S.m30751h("AuthSignInClient", "Activity started with no configuration.");
            setResult(0);
            finish();
            return;
        }
        SignInConfiguration signInConfiguration = (SignInConfiguration) bundleExtra.getParcelable("config");
        if (signInConfiguration == null) {
            AbstractC6925S.m30751h("AuthSignInClient", "Activity started with invalid configuration.");
            setResult(0);
            finish();
            return;
        }
        this.zbc = signInConfiguration;
        if (bundle == null) {
            if (zba) {
                setResult(0);
                zbe(GoogleSignInStatusCodes.SIGN_IN_CURRENTLY_IN_PROGRESS);
                return;
            } else {
                zba = true;
                zbc(action);
                return;
            }
        }
        boolean z = bundle.getBoolean("signingInGoogleApiClients");
        this.zbd = z;
        if (z) {
            this.zbe = bundle.getInt("signInResultCode");
            Intent intent2 = (Intent) bundle.getParcelable("signInResultData");
            if (intent2 != null) {
                this.zbf = intent2;
                zbd();
            } else {
                AbstractC6925S.m30751h("AuthSignInClient", "Sign in result data cannot be null");
                setResult(0);
                finish();
            }
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        zba = false;
    }

    @Override // androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putBoolean("signingInGoogleApiClients", this.zbd);
        if (this.zbd) {
            bundle.putInt("signInResultCode", this.zbe);
            bundle.putParcelable("signInResultData", this.zbf);
        }
    }

    public final /* synthetic */ int zba() {
        return this.zbe;
    }

    public final /* synthetic */ Intent zbb() {
        return this.zbf;
    }
}
