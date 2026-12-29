package p000;

import android.os.Process;
import android.text.TextUtils;
import android.util.Log;
import com.ironsource.C5126m4;
import io.sentry.android.core.AbstractC6925S;
import java.io.IOException;
import java.util.IllegalFormatException;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Objects;

/* renamed from: pB0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C12538pB0 {

    /* renamed from: a */
    public final String f54630a;

    public C12538pB0(String str, int i) {
        switch (i) {
            case 1:
                this.f54630a = GD0.m2525g(Process.myUid(), "UID: [", Process.myPid(), "]  PID: [", "] ").concat(str);
                break;
            default:
                str.getClass();
                this.f54630a = str;
                break;
        }
    }

    /* renamed from: e */
    public static String m33168e(String str, String str2, Object... objArr) {
        if (objArr.length > 0) {
            try {
                str2 = String.format(Locale.US, str2, objArr);
            } catch (IllegalFormatException e) {
                AbstractC6925S.m30752i("PlayCore", "Unable to format ".concat(String.valueOf(str2)), e);
                str2 = AbstractC13186t92.m34592j(str2, " [", TextUtils.join(", ", objArr), C5126m4.j.f36039e);
            }
        }
        return AbstractC8323vk.m35212w(str, " : ", str2);
    }

    /* renamed from: a */
    public void m33169a(StringBuilder sb, Iterator it) {
        try {
            if (it.hasNext()) {
                Object next = it.next();
                Objects.requireNonNull(next);
                sb.append(next instanceof CharSequence ? (CharSequence) next : next.toString());
                while (it.hasNext()) {
                    sb.append((CharSequence) this.f54630a);
                    Object next2 = it.next();
                    Objects.requireNonNull(next2);
                    sb.append(next2 instanceof CharSequence ? (CharSequence) next2 : next2.toString());
                }
            }
        } catch (IOException e) {
            throw new AssertionError(e);
        }
    }

    /* renamed from: b */
    public String m33170b(List list) {
        Iterator it = list.iterator();
        StringBuilder sb = new StringBuilder();
        m33169a(sb, it);
        return sb.toString();
    }

    /* renamed from: c */
    public void m33171c(String str, Object... objArr) {
        if (Log.isLoggable("PlayCore", 4)) {
            Log.i("PlayCore", m33168e(this.f54630a, str, objArr));
        }
    }

    /* renamed from: d */
    public void m33172d(String str, Object... objArr) {
        if (Log.isLoggable("PlayCore", 5)) {
            AbstractC6925S.m30769z("PlayCore", m33168e(this.f54630a, str, objArr));
        }
    }
}
