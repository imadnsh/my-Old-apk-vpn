package p000;

import android.os.Bundle;
import java.lang.ref.WeakReference;
import kotlin.NoWhenBranchMatchedException;

/* renamed from: Hz0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C9082Hz0 extends AbstractC10451cS0 {

    /* renamed from: a */
    public final WeakReference f6121a;

    public C9082Hz0(C9136Iz0 c9136Iz0) {
        this.f6121a = new WeakReference(c9136Iz0);
    }

    @Override // p000.AbstractC10451cS0
    /* renamed from: a */
    public final void mo2309a(EnumC13878xS0 enumC13878xS0, String str, Throwable th) {
        String str2;
        AbstractC10379bz0.m10865q(str, "message");
        if (th != null) {
            str = AbstractC8323vk.m35212w(str, ". ", th.getMessage());
        }
        C9136Iz0 c9136Iz0 = (C9136Iz0) this.f6121a.get();
        if (c9136Iz0 != null) {
            switch (enumC13878xS0.ordinal()) {
                case 0:
                case 2:
                    str2 = "ExpoModulesCoreJSLogger.onNewTrace";
                    break;
                case 1:
                case 3:
                    str2 = "ExpoModulesCoreJSLogger.onNewDebug";
                    break;
                case 4:
                    str2 = "ExpoModulesCoreJSLogger.onNewInfo";
                    break;
                case 5:
                    str2 = "ExpoModulesCoreJSLogger.onNewWarning";
                    break;
                case 6:
                case 7:
                    str2 = "ExpoModulesCoreJSLogger.onNewError";
                    break;
                default:
                    throw new NoWhenBranchMatchedException();
            }
            Bundle bundle = new Bundle();
            bundle.putString("message", str);
            c9136Iz0.m32572c(bundle, str2);
        }
    }
}
