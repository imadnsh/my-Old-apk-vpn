package p000;

import com.google.android.gms.ads.RequestConfiguration;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract class O32 {

    /* renamed from: a */
    public static final C11534j31 f10624a;

    static {
        X10 x10 = X10.f17359a;
        C13320u00 c13320u00 = new C13320u00(X10.f17360b, GZ1.f5076f, 0);
        EnumC7707mx enumC7707mx = EnumC7707mx.f52833a;
        C12352o41 m6762f = GZ1.f5077g.f13237a.m6762f();
        C12572pR0 c12572pR0 = C14038yR0.f61140e;
        C11534j31 c11534j31 = new C11534j31(c13320u00, m6762f, c12572pR0);
        c11534j31.f49731h = N01.f9828e;
        C0621JR c0621jr = AbstractC0696KR.f7910e;
        if (c0621jr == null) {
            C11534j31.m31414R(9);
            throw null;
        }
        c11534j31.f49732i = c0621jr;
        List m7483R = Uv2.m7483R(Fg2.m2333K0(c11534j31, Rl2.f13334d, C12352o41.m32908e(RequestConfiguration.MAX_AD_CONTENT_RATING_T), 0, c12572pR0));
        if (c11534j31.f49734k != null) {
            throw new IllegalStateException("Type parameters are already set for " + c11534j31.getName());
        }
        ArrayList arrayList = new ArrayList(m7483R);
        c11534j31.f49734k = arrayList;
        c11534j31.f49733j = new C8136sx(c11534j31, arrayList, c11534j31.f49735l, c11534j31.f49736m);
        Set set = Collections.EMPTY_SET;
        if (set == null) {
            C11534j31.m31414R(13);
            throw null;
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            ((C1652Yw) ((InterfaceC9850We0) it.next())).f18718h = c11534j31.mo2810h();
        }
        f10624a = c11534j31;
    }
}
