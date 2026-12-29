package p000;

import android.util.Log;
import com.ironsource.C5126m4;
import io.sentry.android.core.AbstractC6925S;
import org.apache.commons.p027io.IOUtils;

/* renamed from: Fc1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C8929Fc1 extends AbstractC10451cS0 {
    @Override // p000.AbstractC10451cS0
    /* renamed from: a */
    public final void mo2309a(EnumC13878xS0 enumC13878xS0, String str, Throwable th) {
        AbstractC10379bz0.m10865q(str, "message");
        if (!AbstractC8983Gc1.f5135a) {
            System.out.println((Object) AbstractC9327Mm1.m4812s(C5126m4.j.f36037d, enumC13878xS0.f60391a, "] ExpoModulesCore\t", str));
            if (th != null) {
                System.out.println((Object) AbstractC8323vk.m35212w(AbstractC10075a61.m9194p0(th), IOUtils.LINE_SEPARATOR_UNIX, C90.m1082d0(th)));
                return;
            }
            return;
        }
        EnumC13878xS0.f60386b.getClass();
        int m10881F = C10381bz2.m10881F(enumC13878xS0);
        if (m10881F == 3) {
            Log.d("ExpoModulesCore", str, th);
            return;
        }
        if (m10881F == 4) {
            Log.i("ExpoModulesCore", str, th);
            return;
        }
        if (m10881F == 5) {
            AbstractC6925S.m30742A("ExpoModulesCore", str, th);
        } else if (m10881F == 6) {
            AbstractC6925S.m30752i("ExpoModulesCore", str, th);
        } else {
            if (m10881F != 7) {
                return;
            }
            AbstractC6925S.m30752i("ExpoModulesCore", str, th);
        }
    }
}
