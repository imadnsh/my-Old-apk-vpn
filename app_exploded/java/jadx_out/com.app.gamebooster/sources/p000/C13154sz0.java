package p000;

import android.os.Process;
import android.text.TextUtils;
import android.util.Log;
import com.google.common.util.concurrent.ListenableFuture;
import com.ironsource.C5126m4;
import io.sentry.android.core.AbstractC6925S;
import java.util.IllegalFormatException;
import java.util.Locale;

/* renamed from: sz0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C13154sz0 implements InterfaceC13317tz0 {

    /* renamed from: a */
    public final String f57455a;

    public C13154sz0(String str, int i) {
        switch (i) {
            case 1:
                this.f57455a = GD0.m2525g(Process.myUid(), "UID: [", Process.myPid(), "]  PID: [", "] ").concat(str);
                break;
            default:
                this.f57455a = str;
                break;
        }
    }

    /* renamed from: c */
    public static String m34517c(String str, String str2, Object... objArr) {
        if (objArr.length > 0) {
            try {
                str2 = String.format(Locale.US, str2, objArr);
            } catch (IllegalFormatException e) {
                AbstractC6925S.m30752i("PlayCore", "Unable to format ".concat(str2), e);
                str2 = AbstractC13186t92.m34592j(str2, " [", TextUtils.join(", ", objArr), C5126m4.j.f36039e);
            }
        }
        return AbstractC8323vk.m35212w(str, " : ", str2);
    }

    @Override // p000.InterfaceC13317tz0
    /* renamed from: K */
    public ListenableFuture mo7039K(String str) {
        throw new IllegalStateException("Calling evaluateJavaScriptAsync() when " + this.f57455a);
    }

    /* renamed from: a */
    public void m34518a(String str, Object... objArr) {
        if (Log.isLoggable("PlayCore", 4)) {
            Log.i("PlayCore", m34517c(this.f57455a, str, objArr));
        }
    }

    @Override // p000.InterfaceC13317tz0
    /* renamed from: b */
    public boolean mo7041b() {
        return false;
    }

    @Override // p000.InterfaceC13317tz0
    public void close() {
    }
}
