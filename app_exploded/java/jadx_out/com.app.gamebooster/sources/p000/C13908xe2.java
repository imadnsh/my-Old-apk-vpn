package p000;

import android.content.Context;
import com.adjust.sdk.Constants;
import java.nio.charset.Charset;
import java.util.Collections;
import java.util.Set;

/* renamed from: xe2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C13908xe2 {

    /* renamed from: e */
    public static volatile C6487eJ f60498e;

    /* renamed from: a */
    public final InterfaceC0128By f60499a;

    /* renamed from: b */
    public final InterfaceC0128By f60500b;

    /* renamed from: c */
    public final InterfaceC11256hM1 f60501c;

    /* renamed from: d */
    public final C14250zk2 f60502d;

    public C13908xe2(InterfaceC0128By interfaceC0128By, InterfaceC0128By interfaceC0128By2, InterfaceC11256hM1 interfaceC11256hM1, C14250zk2 c14250zk2, Xu2 xu2) {
        this.f60499a = interfaceC0128By;
        this.f60500b = interfaceC0128By2;
        this.f60501c = interfaceC11256hM1;
        this.f60502d = c14250zk2;
        xu2.f18105a.execute(new Zn2(xu2, 5));
    }

    /* renamed from: a */
    public static C13908xe2 m35815a() {
        C6487eJ c6487eJ = f60498e;
        if (c6487eJ != null) {
            return (C13908xe2) c6487eJ.f44013g.get();
        }
        throw new IllegalStateException("Not initialized!");
    }

    /* renamed from: b */
    public static void m35816b(Context context) {
        if (f60498e == null) {
            synchronized (C13908xe2.class) {
                try {
                    if (f60498e == null) {
                        Dz2 dz2 = new Dz2(1);
                        context.getClass();
                        dz2.f3088b = context;
                        f60498e = dz2.m1709s();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* renamed from: c */
    public final C13745we2 m35817c(E00 e00) {
        byte[] bytes;
        Set unmodifiableSet = e00 != null ? Collections.unmodifiableSet(C8532ys.f61454d) : Collections.singleton(new L00("proto"));
        C0495HS m8248a = C1572Xk.m8248a();
        e00.getClass();
        m8248a.f5793a = "cct";
        C8532ys c8532ys = (C8532ys) e00;
        String str = c8532ys.f61457a;
        String str2 = c8532ys.f61458b;
        if (str2 == null && str == null) {
            bytes = null;
        } else {
            if (str2 == null) {
                str2 = "";
            }
            bytes = AbstractC9327Mm1.m4812s("1$", str, "\\", str2).getBytes(Charset.forName(Constants.ENCODING));
        }
        m8248a.f5794b = bytes;
        return new C13745we2(unmodifiableSet, m8248a.m3183l(), this);
    }
}
