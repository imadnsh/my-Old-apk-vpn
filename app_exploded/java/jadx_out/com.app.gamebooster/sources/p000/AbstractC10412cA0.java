package p000;

import java.util.ArrayList;
import java.util.EnumSet;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;

/* renamed from: cA0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public abstract class AbstractC10412cA0 {

    /* renamed from: a */
    public static final Object f22300a = AbstractC10949fW0.m29437j0(new Pair("PACKAGE", EnumSet.noneOf(EnumC13043sI0.class)), new Pair("TYPE", EnumSet.of(EnumC13043sI0.f56864o, EnumC13043sI0.f56840A)), new Pair("ANNOTATION_TYPE", EnumSet.of(EnumC13043sI0.f56865p)), new Pair("TYPE_PARAMETER", EnumSet.of(EnumC13043sI0.f56866q)), new Pair("FIELD", EnumSet.of(EnumC13043sI0.f56868s)), new Pair("LOCAL_VARIABLE", EnumSet.of(EnumC13043sI0.f56869t)), new Pair("PARAMETER", EnumSet.of(EnumC13043sI0.f56870u)), new Pair("CONSTRUCTOR", EnumSet.of(EnumC13043sI0.f56871v)), new Pair("METHOD", EnumSet.of(EnumC13043sI0.f56872w, EnumC13043sI0.f56873x, EnumC13043sI0.f56874y)), new Pair("TYPE_USE", EnumSet.of(EnumC13043sI0.f56875z)));

    /* renamed from: b */
    public static final Object f22301b = AbstractC10949fW0.m29437j0(new Pair("RUNTIME", EnumC12880rI0.f56045a), new Pair("CLASS", EnumC12880rI0.f56046b), new Pair("SOURCE", EnumC12880rI0.f56047c));

    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object, java.util.Map] */
    /* renamed from: a */
    public static C7552ki m11003a(List list) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (obj instanceof C13038sF1) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Iterable iterable = (EnumSet) f22300a.get(C12352o41.m32908e(((C13038sF1) it.next()).f56833b.name()).m32911b());
            if (iterable == null) {
                iterable = C13972y00.f60869a;
            }
            AbstractC8539yz.m36252x0(iterable, arrayList2);
        }
        ArrayList arrayList3 = new ArrayList(AbstractC8272uz.m35021t0(arrayList2, 10));
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            EnumC13043sI0 enumC13043sI0 = (EnumC13043sI0) it2.next();
            C9576Rc0 c9576Rc0 = FZ1.f4366u;
            AbstractC10379bz0.m10865q(c9576Rc0, "topLevelFqName");
            arrayList3.add(new B10(new C7576kx(c9576Rc0.m6439b(), c9576Rc0.f13237a.m6762f()), C12352o41.m32908e(enumC13043sI0.name())));
        }
        return new C7552ki(arrayList3, C10.f1517g);
    }
}
