package p000;

import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.List;

/* renamed from: gF1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C11079gF1 extends AbstractC10753eF1 implements InterfaceC10000Yz0 {

    /* renamed from: b */
    public final Object[] f45481b;

    public C11079gF1(C12352o41 c12352o41, Object[] objArr) {
        super(c12352o41);
        this.f45481b = objArr;
    }

    /* renamed from: a */
    public final ArrayList m29759a() {
        Object[] objArr = this.f45481b;
        ArrayList arrayList = new ArrayList(objArr.length);
        for (Object obj : objArr) {
            AbstractC10379bz0.m10862n(obj);
            Class<?> cls = obj.getClass();
            List list = AbstractC10426cF1.f22345a;
            arrayList.add(Enum.class.isAssignableFrom(cls) ? new C13038sF1(null, (Enum) obj) : obj instanceof Annotation ? new C10916fF1(null, (Annotation) obj) : obj instanceof Object[] ? new C11079gF1(null, (Object[]) obj) : obj instanceof Class ? new C12385oF1(null, (Class) obj) : new C13364uF1(null, obj));
        }
        return arrayList;
    }
}
