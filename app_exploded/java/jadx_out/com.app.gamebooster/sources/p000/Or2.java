package p000;

import android.content.Context;
import com.speedchecker.android.sdk.Models.LocationHelperType;
import com.speedchecker.android.sdk.Public.EDebug;
import com.unity3d.ads.adplayer.DisplayRecoverer;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract class Or2 {
    /* renamed from: a */
    public static InterfaceC13313tx2 m5409a(Context context, String str) {
        EDebug.m27038l("LocationHelperFactory:createByType: " + str);
        str.getClass();
        if (str.equals(LocationHelperType.SC_PASSIVE)) {
            C11686jz2 c11686jz2 = new C11686jz2();
            c11686jz2.f50523f = null;
            c11686jz2.f50524g = null;
            c11686jz2.f50525h = 0L;
            c11686jz2.f50526i = new C11194gy2(c11686jz2, 1);
            c11686jz2.f50527j = new Vy2(c11686jz2);
            c11686jz2.f50520c = context.getApplicationContext();
            c11686jz2.f50519b = Dz2.m1692h(context.getApplicationContext()).m1698d();
            c11686jz2.f50518a = Dz2.m1692h(context.getApplicationContext()).m1700f("LOCATION_HELPER_MAX_VALID_TIME_MS", 60000L);
            return c11686jz2;
        }
        int i = 0;
        if (str.equals(LocationHelperType.SC_OLD_LOCATION_MANAGER)) {
            Ny2 ny2 = new Ny2();
            ny2.f10554e = null;
            ny2.f10555f = null;
            ny2.f10557h = false;
            ny2.f10558i = new Jy2(ny2);
            ny2.f10556g = context.getApplicationContext();
            ny2.f10551b = 200;
            ny2.f10550a = DisplayRecoverer.DEFAULT_MAX_BACKGROUND_AGE_MS;
            return ny2;
        }
        C13479uy2 c13479uy2 = new C13479uy2();
        c13479uy2.f58765e = null;
        c13479uy2.f58766f = null;
        c13479uy2.f58769i = false;
        c13479uy2.f58770j = new C11194gy2(c13479uy2, i);
        int m1698d = Dz2.m1692h(context.getApplicationContext()).m1698d();
        c13479uy2.f58762b = m1698d;
        c13479uy2.f58761a = Dz2.m1692h(context.getApplicationContext()).m1700f("LOCATION_HELPER_MAX_VALID_TIME_MS", 60000L);
        EDebug.m27038l("SCLocationHelper::MIN_ACCURACY = " + m1698d);
        Context applicationContext = context.getApplicationContext();
        c13479uy2.f58767g = applicationContext;
        c13479uy2.f58763c = c13479uy2.m35020c(applicationContext);
        return c13479uy2;
    }

    /* renamed from: b */
    public static boolean m5410b(String str) {
        C0305Ee c0305Ee = Rr2.f13398a;
        Set<InterfaceC6614gD> unmodifiableSet = Collections.unmodifiableSet(AbstractC0370Fe.f4432c);
        HashSet hashSet = new HashSet();
        for (InterfaceC6614gD interfaceC6614gD : unmodifiableSet) {
            if (((AbstractC0370Fe) interfaceC6614gD).f4433a.equals(str)) {
                hashSet.add(interfaceC6614gD);
            }
        }
        if (hashSet.isEmpty()) {
            throw new RuntimeException("Unknown feature ".concat(str));
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            AbstractC0370Fe abstractC0370Fe = (AbstractC0370Fe) ((InterfaceC6614gD) it.next());
            if (abstractC0370Fe.mo1933a() || abstractC0370Fe.mo2325b()) {
                return true;
            }
        }
        return false;
    }
}
