package p000;

import com.adapty.internal.crossplatform.SerializationExclusionStrategy;
import java.lang.reflect.Modifier;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class M20 implements InterfaceC12770qf2, Cloneable {

    /* renamed from: c */
    public static final M20 f9139c = new M20();

    /* renamed from: a */
    public List f9140a;

    /* renamed from: b */
    public final List f9141b;

    public M20() {
        List list = Collections.EMPTY_LIST;
        this.f9140a = list;
        this.f9141b = list;
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final M20 clone() {
        try {
            return (M20) super.clone();
        } catch (CloneNotSupportedException e) {
            throw new AssertionError(e);
        }
    }

    /* renamed from: b */
    public final boolean m4616b(Class cls, boolean z) {
        if (!z && !Enum.class.isAssignableFrom(cls)) {
            AbstractC6490eM abstractC6490eM = NF1.f10043a;
            if (!Modifier.isStatic(cls.getModifiers()) && (cls.isAnonymousClass() || cls.isLocalClass())) {
                return true;
            }
        }
        Iterator it = (z ? this.f9140a : this.f9141b).iterator();
        while (it.hasNext()) {
            if (((SerializationExclusionStrategy) it.next()).shouldSkipClass(cls)) {
                return true;
            }
        }
        return false;
    }

    @Override // p000.InterfaceC12770qf2
    public final AbstractC12607pf2 create(C9696Ti0 c9696Ti0, Rg2 rg2) {
        Class rawType = rg2.getRawType();
        boolean m4616b = m4616b(rawType, true);
        boolean m4616b2 = m4616b(rawType, false);
        if (m4616b || m4616b2) {
            return new L20(this, m4616b2, m4616b, c9696Ti0, rg2);
        }
        return null;
    }
}
