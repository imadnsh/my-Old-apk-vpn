package p000;

import android.view.View;
import com.facebook.react.bridge.Dynamic;
import expo.modules.kotlin.exception.CodedException;
import expo.modules.kotlin.exception.PropSetException;
import expo.modules.kotlin.exception.UnexpectedException;
import kotlin.jvm.functions.Function2;

/* renamed from: bD */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C1937bD {

    /* renamed from: a */
    public final String f21709a;

    /* renamed from: b */
    public final C7483je f21710b;

    /* renamed from: c */
    public final Function2 f21711c;

    public C1937bD(String str, C7483je c7483je, Function2 function2) {
        AbstractC10379bz0.m10865q(str, "name");
        this.f21709a = str;
        this.f21710b = c7483je;
        this.f21711c = function2;
        c7483je.f50162a.mo491c();
    }

    /* renamed from: a */
    public final void m10630a(Dynamic dynamic, View view, C6709hg c6709hg) {
        CodedException codedException;
        AbstractC10379bz0.m10865q(dynamic, "prop");
        AbstractC10379bz0.m10865q(view, "onView");
        try {
            Function2 function2 = this.f21711c;
            C13497v42 c13497v42 = this.f21710b.f50164c;
            ((InterfaceC11955lg2) c13497v42.getValue()).mo57b();
            function2.invoke(view, ((InterfaceC11955lg2) c13497v42.getValue()).mo1262a(dynamic, c6709hg, false));
        } catch (Throwable th) {
            if (th instanceof CodedException) {
                codedException = (CodedException) th;
            } else if (th instanceof expo.modules.core.errors.CodedException) {
                expo.modules.core.errors.CodedException codedException2 = (expo.modules.core.errors.CodedException) th;
                codedException = new CodedException(codedException2.mo29222a(), codedException2.getMessage(), codedException2.getCause());
            } else {
                codedException = new UnexpectedException(th);
            }
            XD0 mo3768b = IF1.f6249a.mo3768b(view.getClass());
            String str = this.f21709a;
            AbstractC10379bz0.m10865q(str, "propName");
            throw new PropSetException("Cannot set prop '" + str + "' on view '" + mo3768b + "'", codedException);
        }
    }
}
