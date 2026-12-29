package p000;

import android.net.Uri;
import android.os.Bundle;
import java.io.File;
import java.net.URI;
import java.net.URL;
import java.util.Collection;
import java.util.Map;
import kotlin.Pair;

/* renamed from: uI1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C13370uI1 {

    /* renamed from: a */
    public final InterfaceC13169t40 f58347a;

    public C13370uI1(XD0 xd0) {
        AbstractC10379bz0.m10865q(xd0, "klass");
        JF1 jf1 = IF1.f6249a;
        InterfaceC13169t40 c10381bz2 = xd0.equals(jf1.mo3768b(Ti2.class)) ? new C10381bz2(22) : xd0.equals(jf1.mo3768b(Bundle.class)) ? new TA1(21) : xd0.equals(jf1.mo3768b(int[].class)) ? new X81(22) : xd0.equals(jf1.mo3768b(float[].class)) ? new W81(22) : xd0.equals(jf1.mo3768b(double[].class)) ? new C6505eZ(22) : xd0.equals(jf1.mo3768b(boolean[].class)) ? new Z81(21) : xd0.equals(jf1.mo3768b(byte[].class)) ? new C10381bz2(21) : xd0.equals(jf1.mo3768b(URI.class)) ? new C14046yV0(23) : xd0.equals(jf1.mo3768b(URL.class)) ? new U81(23) : xd0.equals(jf1.mo3768b(Uri.class)) ? new W81(21) : xd0.equals(jf1.mo3768b(File.class)) ? new V81(22) : xd0.equals(jf1.mo3768b(Pair.class)) ? new TA1(22) : xd0.equals(jf1.mo3768b(Long.TYPE)) ? new Y81(22) : xd0.equals(jf1.mo3768b(C1691ZX.class)) ? new C14046yV0(22) : xd0.equals(jf1.mo3768b(Object.class)) ? new X81(21) : null;
        this.f58347a = c10381bz2 == null ? Map.class.isAssignableFrom(AbstractC13019s81.m34065H(xd0)) ? new Z81(22) : Enum.class.isAssignableFrom(AbstractC13019s81.m34065H(xd0)) ? new U81(22) : XD1.class.isAssignableFrom(AbstractC13019s81.m34065H(xd0)) ? new C6505eZ(23) : InterfaceC12500oy1.class.isAssignableFrom(AbstractC13019s81.m34065H(xd0)) ? new C8364wN(23) : Object[].class.isAssignableFrom(AbstractC13019s81.m34065H(xd0)) ? new Y81(21) : Collection.class.isAssignableFrom(AbstractC13019s81.m34065H(xd0)) ? new C8364wN(22) : new C10381bz2(22) : c10381bz2;
    }
}
