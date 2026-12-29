package p000;

import java.util.ArrayList;
import org.koin.core.error.InstanceCreationException;

/* renamed from: gx0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract class AbstractC11189gx0 {

    /* renamed from: a */
    public final C8459xn f45946a;

    public AbstractC11189gx0(C8459xn c8459xn) {
        this.f45946a = c8459xn;
    }

    /* renamed from: a */
    public Object mo5642a(Xx2 xx2) {
        Z81 z81 = (Z81) xx2.f18148a;
        StringBuilder sb = new StringBuilder("| (+) '");
        C8459xn c8459xn = this.f45946a;
        sb.append(c8459xn);
        sb.append('\'');
        z81.m8828u(sb.toString());
        try {
            C13765wl1 c13765wl1 = (C13765wl1) xx2.f18152e;
            if (c13765wl1 == null) {
                c13765wl1 = new C13765wl1(3, null);
            }
            return c8459xn.f60601d.invoke((C13052sM1) xx2.f18149b, c13765wl1);
        } catch (Exception e) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(e);
            sb2.append("\n\t");
            StackTraceElement[] stackTrace = e.getStackTrace();
            AbstractC10379bz0.m10864p(stackTrace, "getStackTrace(...)");
            ArrayList arrayList = new ArrayList();
            for (StackTraceElement stackTraceElement : stackTrace) {
                String className = stackTraceElement.getClassName();
                AbstractC10379bz0.m10864p(className, "getClassName(...)");
                if (AbstractC13814x12.m35631y0(className, "sun.reflect", false)) {
                    break;
                }
                arrayList.add(stackTraceElement);
            }
            sb2.append(AbstractC8207tz.m34802X0(arrayList, "\n\t", null, null, null, 62));
            String str = "* Instance creation error : could not create instance for '" + c8459xn + "': " + sb2.toString();
            AbstractC10379bz0.m10865q(str, "msg");
            z81.m8829z(EnumC11909lN0.f51527d, str);
            String str2 = "Could not create instance for '" + c8459xn + '\'';
            AbstractC10379bz0.m10865q(str2, "msg");
            throw new InstanceCreationException(str2, e);
        }
    }

    /* renamed from: b */
    public abstract Object mo1463b(Xx2 xx2);
}
