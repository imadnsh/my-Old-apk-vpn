package p000;

import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;
import android.os.Looper;
import android.provider.Settings;
import android.view.View;
import java.util.LinkedHashMap;

/* renamed from: mu2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public abstract class AbstractC12160mu2 {

    /* renamed from: a */
    public static final LinkedHashMap f52815a = new LinkedHashMap();

    /* renamed from: a */
    public static final InterfaceC10711e02 m32551a(Context context) {
        InterfaceC10711e02 interfaceC10711e02;
        LinkedHashMap linkedHashMap = f52815a;
        synchronized (linkedHashMap) {
            try {
                Object obj = linkedHashMap.get(context);
                if (obj == null) {
                    ContentResolver contentResolver = context.getContentResolver();
                    Uri uriFor = Settings.Global.getUriFor("animator_duration_scale");
                    C7496jr m34960a = AbstractC13426uh0.m34960a(-1, 6, null);
                    C6556fK c6556fK = new C6556fK(new C11997lu2(contentResolver, uriFor, new C1478WH(m34960a, AbstractC12602pe0.m33375n(Looper.getMainLooper())), m34960a, context, null));
                    C8224uF m8924c = AbstractC1676ZI.m8924c();
                    WZ1 wz1 = new WZ1();
                    Float valueOf = Float.valueOf(Settings.Global.getFloat(context.getContentResolver(), "animator_duration_scale", 1.0f));
                    C1760aa m3135s = AbstractC0492HP.m3135s(c6556fK, 1);
                    C11037g02 m2690d = AbstractC8978Ga2.m2690d(valueOf);
                    InterfaceC0481HG interfaceC0481HG = (InterfaceC0481HG) m3135s.f20131d;
                    InterfaceC13999y90 interfaceC13999y90 = (InterfaceC13999y90) m3135s.f20129b;
                    EnumC1408VG enumC1408VG = wz1.equals(FT1.f4272a) ? EnumC1408VG.f16167a : EnumC1408VG.f16170d;
                    C12261na0 c12261na0 = new C12261na0(wz1, interfaceC13999y90, m2690d, valueOf, null);
                    InterfaceC0481HG m4022T = AbstractC0677K8.m4022T(m8924c, interfaceC0481HG);
                    AbstractC7931q0 fm0 = enumC1408VG == EnumC1408VG.f16168b ? new FM0(m4022T, c12261na0) : new C14217zZ1(m4022T, true);
                    fm0.m33463i0(enumC1408VG, fm0, c12261na0);
                    obj = new C13360uD1(m2690d);
                    linkedHashMap.put(context, obj);
                }
                interfaceC10711e02 = (InterfaceC10711e02) obj;
            } catch (Throwable th) {
                throw th;
            }
        }
        return interfaceC10711e02;
    }

    /* renamed from: b */
    public static final AbstractC0340FC m32552b(View view) {
        Object tag = view.getTag(2131361895);
        if (tag instanceof AbstractC0340FC) {
            return (AbstractC0340FC) tag;
        }
        return null;
    }
}
