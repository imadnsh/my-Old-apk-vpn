package p000;

import java.util.ArrayList;
import java.util.List;

/* renamed from: kL0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C11742kL0 {

    /* renamed from: a */
    public final AbstractC13206tI0 f50773a;

    /* renamed from: b */
    public final List f50774b;

    /* renamed from: c */
    public final ArrayList f50775c;

    /* renamed from: d */
    public final List f50776d;

    public C11742kL0(AbstractC13206tI0 abstractC13206tI0, List list, ArrayList arrayList, List list2) {
        this.f50773a = abstractC13206tI0;
        this.f50774b = list;
        this.f50775c = arrayList;
        this.f50776d = list2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C11742kL0)) {
            return false;
        }
        C11742kL0 c11742kL0 = (C11742kL0) obj;
        return this.f50773a.equals(c11742kL0.f50773a) && this.f50774b.equals(c11742kL0.f50774b) && this.f50775c.equals(c11742kL0.f50775c) && this.f50776d.equals(c11742kL0.f50776d);
    }

    public final int hashCode() {
        return this.f50776d.hashCode() + AbstractC13186t92.m34587e((this.f50775c.hashCode() + AbstractC13186t92.m34586d(this.f50773a.hashCode() * 961, 31, this.f50774b)) * 31, 31, false);
    }

    public final String toString() {
        return "MethodSignatureData(returnType=" + this.f50773a + ", receiverType=null, valueParameters=" + this.f50774b + ", typeParameters=" + this.f50775c + ", hasStableParameterNames=false, errors=" + this.f50776d + ')';
    }
}
