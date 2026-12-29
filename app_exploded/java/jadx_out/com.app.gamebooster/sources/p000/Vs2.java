package p000;

import android.os.Build;
import android.view.View;
import com.unity3d.services.UnityAdsConstants;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public abstract class Vs2 {
    /* renamed from: a */
    public static String m7769a(View view) {
        if (!view.isAttachedToWindow()) {
            return "notAttached";
        }
        int visibility = view.getVisibility();
        if (visibility == 8) {
            return "viewGone";
        }
        if (visibility == 4) {
            return "viewInvisible";
        }
        if (visibility != 0) {
            return "viewNotVisible";
        }
        if (view.getAlpha() == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            return "viewAlphaZero";
        }
        return null;
    }

    /* renamed from: b */
    public static final RJ0 m7770b(InterfaceC8578zZ interfaceC8578zZ) {
        SJ0 sj0;
        JJ0 jj0;
        QJ0 m6338w = RJ0.m6338w();
        C9267Lj1 c9267Lj1 = C9267Lj1.f8857u;
        if (interfaceC8578zZ instanceof C0037AZ) {
            sj0 = SJ0.BOX;
        } else if (interfaceC8578zZ instanceof C0299EZ) {
            sj0 = ((C0299EZ) interfaceC8578zZ).f3468c.any(c9267Lj1) ? SJ0.RADIO_ROW : SJ0.ROW;
        } else if (interfaceC8578zZ instanceof C0103BZ) {
            sj0 = ((C0103BZ) interfaceC8578zZ).f1140c.any(c9267Lj1) ? SJ0.RADIO_COLUMN : SJ0.COLUMN;
        } else if (interfaceC8578zZ instanceof C0502HZ) {
            sj0 = SJ0.TEXT;
        } else if (interfaceC8578zZ instanceof C0436GZ) {
            sj0 = SJ0.SPACER;
        } else if (interfaceC8578zZ instanceof C0236DZ) {
            sj0 = SJ0.IMAGE;
        } else if (interfaceC8578zZ instanceof KG1) {
            sj0 = SJ0.REMOTE_VIEWS_ROOT;
        } else {
            if (!(interfaceC8578zZ instanceof C0365FZ)) {
                throw new IllegalArgumentException("Unknown element type " + interfaceC8578zZ.getClass().getCanonicalName());
            }
            sj0 = SJ0.SIZE_BOX;
        }
        m6338w.m2763c();
        RJ0.m6326k((RJ0) m6338w.f5168b, sj0);
        Xs2 xs2 = (Xs2) interfaceC8578zZ.mo208b().foldIn(null, C14061yb2.f61292m);
        AbstractC0900NT abstractC0900NT = C0836MT.f9364a;
        KJ0 m7771c = m7771c(xs2 != null ? xs2.f18057a : abstractC0900NT);
        m6338w.m2763c();
        RJ0.m6327l((RJ0) m6338w.f5168b, m7771c);
        C9752Uj0 c9752Uj0 = (C9752Uj0) interfaceC8578zZ.mo208b().foldIn(null, C14061yb2.f61293n);
        if (c9752Uj0 != null) {
            abstractC0900NT = c9752Uj0.f15685a;
        }
        KJ0 m7771c2 = m7771c(abstractC0900NT);
        m6338w.m2763c();
        RJ0.m6328m((RJ0) m6338w.f5168b, m7771c2);
        boolean z = interfaceC8578zZ.mo208b().foldIn(null, C14061yb2.f61290k) != null;
        m6338w.m2763c();
        RJ0.m6333r((RJ0) m6338w.f5168b, z);
        if (interfaceC8578zZ.mo208b().foldIn(null, C14061yb2.f61291l) != null) {
            m6338w.m2763c();
            RJ0.m6332q((RJ0) m6338w.f5168b);
        }
        if (interfaceC8578zZ instanceof C0236DZ) {
            C0236DZ c0236dz = (C0236DZ) interfaceC8578zZ;
            int i = c0236dz.f2729d;
            if (i == 1) {
                jj0 = JJ0.FIT;
            } else if (i == 0) {
                jj0 = JJ0.CROP;
            } else {
                if (i != 2) {
                    throw new IllegalStateException(("Unknown content scale " + ((Object) C1940bF.m10633a(c0236dz.f2729d))).toString());
                }
                jj0 = JJ0.FILL_BOUNDS;
            }
            m6338w.m2763c();
            RJ0.m6331p((RJ0) m6338w.f5168b, jj0);
            boolean z2 = !AbstractC0492HP.m3099C(c0236dz);
            m6338w.m2763c();
            RJ0.m6335t((RJ0) m6338w.f5168b, z2);
            boolean z3 = c0236dz.f2728c != null;
            m6338w.m2763c();
            RJ0.m6336u((RJ0) m6338w.f5168b, z3);
        } else if (interfaceC8578zZ instanceof C0103BZ) {
            LJ0 m7773e = m7773e(((C0103BZ) interfaceC8578zZ).f1142e);
            m6338w.m2763c();
            RJ0.m6329n((RJ0) m6338w.f5168b, m7773e);
        } else if (interfaceC8578zZ instanceof C0299EZ) {
            TJ0 m7772d = m7772d(((C0299EZ) interfaceC8578zZ).f3470e);
            m6338w.m2763c();
            RJ0.m6330o((RJ0) m6338w.f5168b, m7772d);
        } else if (interfaceC8578zZ instanceof C0037AZ) {
            C0037AZ c0037az = (C0037AZ) interfaceC8578zZ;
            LJ0 m7773e2 = m7773e(c0037az.f288d.f53758a);
            m6338w.m2763c();
            RJ0.m6329n((RJ0) m6338w.f5168b, m7773e2);
            TJ0 m7772d2 = m7772d(c0037az.f288d.f53759b);
            m6338w.m2763c();
            RJ0.m6330o((RJ0) m6338w.f5168b, m7772d2);
        }
        if (interfaceC8578zZ instanceof AbstractC0565IZ) {
            ArrayList arrayList = ((AbstractC0565IZ) interfaceC8578zZ).f6464b;
            ArrayList arrayList2 = new ArrayList(AbstractC8272uz.m35021t0(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(m7770b((InterfaceC8578zZ) it.next()));
            }
            m6338w.m2763c();
            RJ0.m6334s((RJ0) m6338w.f5168b, arrayList2);
        }
        return (RJ0) m6338w.m2761a();
    }

    /* renamed from: c */
    public static final KJ0 m7771c(AbstractC0900NT abstractC0900NT) {
        if (Build.VERSION.SDK_INT >= 31) {
            return Us2.f15783a.m7445a(abstractC0900NT);
        }
        Object obj = WJ0.f16843a;
        if (abstractC0900NT instanceof C0623JT) {
            return KJ0.EXACT;
        }
        if (abstractC0900NT instanceof C0836MT) {
            return KJ0.WRAP;
        }
        if (abstractC0900NT instanceof C0769LT) {
            return KJ0.FILL;
        }
        if (abstractC0900NT instanceof C0705KT) {
            return KJ0.EXPAND;
        }
        throw new IllegalStateException("After resolution, no other type should be present");
    }

    /* renamed from: d */
    public static final TJ0 m7772d(int i) {
        if (i == 0) {
            return TJ0.TOP;
        }
        if (i == 1) {
            return TJ0.CENTER_VERTICALLY;
        }
        if (i == 2) {
            return TJ0.BOTTOM;
        }
        throw new IllegalStateException(("unknown vertical alignment " + ((Object) C7655m7.m32389b(i))).toString());
    }

    /* renamed from: e */
    public static final LJ0 m7773e(int i) {
        if (i == 0) {
            return LJ0.START;
        }
        if (i == 1) {
            return LJ0.CENTER_HORIZONTALLY;
        }
        if (i == 2) {
            return LJ0.END;
        }
        throw new IllegalStateException(("unknown horizontal alignment " + ((Object) C7514k7.m31848b(i))).toString());
    }
}
