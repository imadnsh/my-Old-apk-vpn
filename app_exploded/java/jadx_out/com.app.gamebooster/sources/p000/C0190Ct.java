package p000;

import java.lang.reflect.Constructor;
import java.lang.reflect.Member;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Arrays;

/* renamed from: Ct */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0190Ct extends AbstractC1194Rt {

    /* renamed from: e */
    public final /* synthetic */ int f2263e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0190Ct(Member member, Type type, Class cls, Type[] typeArr, int i) {
        super(member, type, cls, typeArr);
        this.f2263e = i;
    }

    @Override // p000.InterfaceC0059At
    public final Object call(Object[] objArr) {
        switch (this.f2263e) {
            case 0:
                AbstractC10379bz0.m10865q(objArr, "args");
                mo2436d(objArr);
                Constructor constructor = (Constructor) this.f13420a;
                EH0 eh0 = new EH0(2);
                eh0.m1849b(objArr);
                eh0.m1848a(null);
                ArrayList arrayList = eh0.f3269a;
                return constructor.newInstance(arrayList.toArray(new Object[arrayList.size()]));
            default:
                AbstractC10379bz0.m10865q(objArr, "args");
                mo2436d(objArr);
                return ((Constructor) this.f13420a).newInstance(Arrays.copyOf(objArr, objArr.length));
        }
    }
}
