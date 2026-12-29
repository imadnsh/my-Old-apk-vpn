package p000;

import com.facebook.react.bridge.Dynamic;
import expo.modules.kotlin.exception.ArgumentCastException;
import expo.modules.kotlin.exception.CodedException;
import expo.modules.kotlin.exception.InvalidArgsNumberException;
import expo.modules.kotlin.exception.UnexpectedException;
import expo.modules.kotlin.jni.JavaScriptObject;
import expo.modules.kotlin.jni.decorators.JSDecoratorsBridgingObject;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* renamed from: he */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public abstract class AbstractC6707he {

    /* renamed from: a */
    public final String f46419a;

    /* renamed from: b */
    public final C7483je[] f46420b;

    /* renamed from: c */
    public boolean f46421c;

    /* renamed from: d */
    public InterfaceC14176zF0 f46422d;

    /* renamed from: e */
    public boolean f46423e;

    /* renamed from: f */
    public final int f46424f;

    public AbstractC6707he(String str, C7483je[] c7483jeArr) {
        List m32279Q0;
        AbstractC10379bz0.m10865q(str, "name");
        this.f46419a = str;
        this.f46420b = c7483jeArr;
        this.f46423e = true;
        if (c7483jeArr.length == 0) {
            m32279Q0 = C12994s00.f56619a;
        } else {
            m32279Q0 = AbstractC7626li.m32279Q0(c7483jeArr);
            Collections.reverse(m32279Q0);
        }
        Iterator it = m32279Q0.iterator();
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                i = -1;
                break;
            } else if (!((C7483je) it.next()).f50162a.mo491c()) {
                break;
            } else {
                i++;
            }
        }
        this.f46424f = i >= 0 ? this.f46420b.length - i : 0;
    }

    /* renamed from: b */
    public static Object[] m30079b(AbstractC6707he abstractC6707he, Object[] objArr, C6709hg c6709hg) {
        CodedException unexpectedException;
        CodedException codedException;
        C7483je[] c7483jeArr = abstractC6707he.f46420b;
        int i = abstractC6707he.f46424f;
        if (i > objArr.length || objArr.length > c7483jeArr.length) {
            int length = objArr.length;
            int length2 = c7483jeArr.length;
            throw new InvalidArgsNumberException(i < length2 ? AbstractC0804Lz.m4590g(i, " is required", GD0.m2533o(length, "Received ", length2, " arguments, but ", " was expected and at least ")) : GD0.m2525g(length, "Received ", length2, " arguments, but ", " was expected"), null);
        }
        Object[] objArr2 = c7483jeArr.length == objArr.length ? objArr : new Object[c7483jeArr.length];
        int length3 = objArr.length;
        for (int i2 = 0; i2 < length3; i2++) {
            Object obj = objArr[i2];
            C7483je c7483je = c7483jeArr[i2];
            try {
                C13497v42 c13497v42 = c7483je.f50164c;
                objArr2[i2] = (!((InterfaceC11955lg2) c13497v42.getValue()).mo57b() || (obj instanceof Dynamic)) ? ((InterfaceC11955lg2) c13497v42.getValue()).mo1262a(obj, c6709hg, false) : obj;
            } catch (Throwable th) {
                if (th instanceof CodedException) {
                    codedException = (CodedException) th;
                } else {
                    if (th instanceof expo.modules.core.errors.CodedException) {
                        expo.modules.core.errors.CodedException codedException2 = (expo.modules.core.errors.CodedException) th;
                        unexpectedException = new CodedException(codedException2.mo29222a(), codedException2.getMessage(), codedException2.getCause());
                    } else {
                        unexpectedException = new UnexpectedException(th);
                    }
                    codedException = unexpectedException;
                }
                InterfaceC14176zF0 interfaceC14176zF0 = c7483je.f50162a;
                String valueOf = String.valueOf(obj != null ? obj.getClass() : null);
                AbstractC10379bz0.m10865q(interfaceC14176zF0, "argDesiredType");
                int i3 = i2 + 1;
                int i4 = i3 % 100;
                String str = "th";
                if (11 > i4 || i4 >= 14) {
                    int i5 = i3 % 10;
                    if (i5 == 1) {
                        str = "st";
                    } else if (i5 == 2) {
                        str = "nd";
                    } else if (i5 == 3) {
                        str = "rd";
                    }
                }
                String m35198i = AbstractC8323vk.m35198i(i3, str);
                StringBuilder sb = new StringBuilder("The ");
                sb.append(m35198i);
                sb.append(" argument cannot be cast to type ");
                sb.append(interfaceC14176zF0);
                sb.append(" (received ");
                throw new ArgumentCastException(AbstractC0804Lz.m4595l(valueOf, ")", sb), codedException);
            }
        }
        return objArr2;
    }

    /* renamed from: a */
    public abstract void mo3654a(C6709hg c6709hg, JSDecoratorsBridgingObject jSDecoratorsBridgingObject, String str);

    /* renamed from: c */
    public final ArrayList m30080c() {
        C7483je[] c7483jeArr = this.f46420b;
        ArrayList arrayList = new ArrayList(c7483jeArr.length);
        for (C7483je c7483je : c7483jeArr) {
            arrayList.add(((InterfaceC11955lg2) c7483je.f50164c.getValue()).mo58c());
        }
        return arrayList;
    }

    /* renamed from: d */
    public final boolean m30081d() {
        InterfaceC14176zF0 interfaceC14176zF0;
        if (!this.f46421c) {
            return false;
        }
        C7483je c7483je = (C7483je) AbstractC7626li.m32304w0(this.f46420b);
        InterfaceC11728kE0 mo492f = (c7483je == null || (interfaceC14176zF0 = c7483je.f50162a) == null) ? null : interfaceC14176zF0.mo492f();
        XD0 xd0 = mo492f instanceof XD0 ? (XD0) mo492f : null;
        if (xd0 == null) {
            return false;
        }
        if (xd0.equals(IF1.f6249a.mo3768b(JavaScriptObject.class))) {
            return true;
        }
        InterfaceC14176zF0 interfaceC14176zF02 = this.f46422d;
        Object mo492f2 = interfaceC14176zF02 != null ? interfaceC14176zF02.mo492f() : null;
        XD0 xd02 = mo492f2 instanceof XD0 ? (XD0) mo492f2 : null;
        if (xd02 == null) {
            return false;
        }
        return xd0.equals(xd02);
    }

    /* renamed from: e */
    public final void m30082e() {
        this.f46421c = true;
    }

    /* renamed from: f */
    public final void m30083f(InterfaceC14176zF0 interfaceC14176zF0) {
        this.f46422d = interfaceC14176zF0;
    }
}
