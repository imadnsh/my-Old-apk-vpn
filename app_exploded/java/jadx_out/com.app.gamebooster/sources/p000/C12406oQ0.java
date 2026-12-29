package p000;

import com.ironsource.C5126m4;
import java.io.FileDescriptor;
import java.io.PrintWriter;

/* renamed from: oQ0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C12406oQ0 extends AbstractC11752kQ0 {

    /* renamed from: a */
    public final Object f53982a;

    /* renamed from: b */
    public final C12241nQ0 f53983b;

    public C12406oQ0(XN0 xn0, C13286to2 c13286to2) {
        this.f53982a = xn0;
        AbstractC10379bz0.m10865q(c13286to2, C5126m4.i.f35951X);
        C8014rH c8014rH = C8014rH.f56040b;
        AbstractC10379bz0.m10865q(c8014rH, "defaultCreationExtras");
        RQ1 rq1 = new RQ1(c13286to2, C12241nQ0.f53200c, c8014rH);
        XD0 m34068K = AbstractC13019s81.m34068K(C12241nQ0.class);
        String mo8167h = m34068K.mo8167h();
        if (mo8167h == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        this.f53983b = (C12241nQ0) rq1.m6389g("androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(mo8167h), m34068K);
    }

    /* renamed from: b */
    public final void m32992b(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        C12241nQ0 c12241nQ0 = this.f53983b;
        if (c12241nQ0.f53201a.f17006c <= 0) {
            return;
        }
        printWriter.print(str);
        printWriter.println("Loaders:");
        String str2 = str + "    ";
        int i = 0;
        while (true) {
            WX1 wx1 = c12241nQ0.f53201a;
            if (i >= wx1.f17006c) {
                return;
            }
            C11915lQ0 c11915lQ0 = (C11915lQ0) wx1.m7964e(i);
            printWriter.print(str);
            printWriter.print("  #");
            printWriter.print(c12241nQ0.f53201a.f17004a[i]);
            printWriter.print(": ");
            printWriter.println(c11915lQ0.toString());
            printWriter.print(str2);
            printWriter.print("mId=");
            printWriter.print(0);
            printWriter.print(" mArgs=");
            printWriter.println((Object) null);
            printWriter.print(str2);
            printWriter.print("mLoader=");
            printWriter.println(c11915lQ0.f51556l);
            c11915lQ0.f51556l.dump(AbstractC0804Lz.m4593j(str2, "  "), fileDescriptor, printWriter, strArr);
            if (c11915lQ0.f51558n != null) {
                printWriter.print(str2);
                printWriter.print("mCallbacks=");
                printWriter.println(c11915lQ0.f51558n);
                C12078mQ0 c12078mQ0 = c11915lQ0.f51558n;
                c12078mQ0.getClass();
                printWriter.print(str2 + "  ");
                printWriter.print("mDeliveredData=");
                printWriter.println(c12078mQ0.f52467c);
            }
            printWriter.print(str2);
            printWriter.print("mData=");
            AbstractC11426iQ0 abstractC11426iQ0 = c11915lQ0.f51556l;
            Object obj = c11915lQ0.f13863e;
            printWriter.println(abstractC11426iQ0.dataToString(obj != SP0.f13858k ? obj : null));
            printWriter.print(str2);
            printWriter.print("mStarted=");
            printWriter.println(c11915lQ0.f13861c > 0);
            i++;
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("LoaderManager{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" in ");
        Class<?> cls = this.f53982a.getClass();
        sb.append(cls.getSimpleName());
        sb.append("{");
        sb.append(Integer.toHexString(System.identityHashCode(cls)));
        sb.append("}}");
        return sb.toString();
    }
}
