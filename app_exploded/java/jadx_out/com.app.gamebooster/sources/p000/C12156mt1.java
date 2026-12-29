package p000;

import com.facebook.react.bridge.Promise;
import com.google.android.gms.auth.api.signin.GoogleSignInStatusCodes;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.UnsupportedApiCallException;
import com.reactnativegooglesignin.NativeGoogleSigninSpec;
import io.sentry.android.core.AbstractC6925S;
import java.util.regex.Pattern;

/* renamed from: mt1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C12156mt1 {

    /* renamed from: a */
    public Promise f52805a;

    /* renamed from: b */
    public String f52806b;

    /* renamed from: a */
    public final void m32548a(Exception exc) {
        Promise promise = this.f52805a;
        String str = this.f52806b;
        if (promise == null) {
            AbstractC6925S.m30751h(NativeGoogleSigninSpec.NAME, "cannot reject promise because it's null");
            return;
        }
        String localizedMessage = exc.getLocalizedMessage();
        if (localizedMessage == null) {
            localizedMessage = exc.getMessage();
        }
        if (exc instanceof ApiException) {
            ApiException apiException = (ApiException) exc;
            int statusCode = apiException.getStatusCode();
            if (localizedMessage == null || localizedMessage.length() <= 10) {
                localizedMessage = GoogleSignInStatusCodes.getStatusCodeString(statusCode);
                AbstractC10379bz0.m10864p(localizedMessage, "getStatusCodeString(...)");
            } else {
                String str2 = statusCode + ": ";
                AbstractC10379bz0.m10865q(str2, "pattern");
                Pattern compile = Pattern.compile(str2);
                AbstractC10379bz0.m10864p(compile, "compile(...)");
                localizedMessage = compile.matcher(localizedMessage).replaceFirst("");
                AbstractC10379bz0.m10864p(localizedMessage, "replaceFirst(...)");
            }
            if (statusCode == 12501 || apiException.getStatus().isCanceled()) {
                statusCode = 12501;
            }
            str = String.valueOf(statusCode);
        } else if (exc instanceof UnsupportedApiCallException) {
            localizedMessage = AbstractC0804Lz.m4593j(localizedMessage, " Make sure you have the latest version of Google Play Services installed.");
        }
        this.f52806b = null;
        this.f52805a = null;
        promise.reject(str, localizedMessage, exc);
    }

    /* renamed from: b */
    public final void m32549b(Object obj) {
        Promise promise = this.f52805a;
        if (promise == null) {
            AbstractC6925S.m30751h(NativeGoogleSigninSpec.NAME, "cannot resolve promise because it's null");
            return;
        }
        this.f52806b = null;
        this.f52805a = null;
        promise.resolve(obj);
    }

    /* renamed from: c */
    public final void m32550c(Promise promise, String str) {
        Promise promise2 = this.f52805a;
        if (promise2 != null) {
            StringBuilder m4597n = AbstractC0804Lz.m4597n("Warning: previous promise did not settle and was overwritten. You've called \"", str, "\" while \"");
            m4597n.append(this.f52806b);
            m4597n.append("\" was already in progress and has not completed yet.");
            promise2.reject("ASYNC_OP_IN_PROGRESS", m4597n.toString());
        }
        this.f52805a = promise;
        this.f52806b = str;
    }
}
