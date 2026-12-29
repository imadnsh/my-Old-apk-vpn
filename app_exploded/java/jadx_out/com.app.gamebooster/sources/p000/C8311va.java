package p000;

import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;

/* renamed from: va */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C8311va implements InterfaceC12255nX0 {

    /* renamed from: a */
    public final /* synthetic */ int f59151a;

    /* renamed from: b */
    public final Object f59152b;

    /* renamed from: c */
    public final Object f59153c;

    public /* synthetic */ C8311va(int i, Object obj, Object obj2) {
        this.f59151a = i;
        this.f59152b = obj;
        this.f59153c = obj2;
    }

    @Override // p000.InterfaceC12255nX0
    /* renamed from: measure-3p2s80s */
    public final InterfaceC12420oX0 mo36418measure3p2s80s(InterfaceC12584pX0 interfaceC12584pX0, List list, long j) {
        ArrayList arrayList;
        ArrayList arrayList2;
        Pair pair;
        switch (this.f59151a) {
            case 0:
                ((C13943xq1) this.f59152b).setParentLayoutDirection((EnumC10270bJ0) this.f59153c);
                return interfaceC12584pX0.mo3059R(0, 0, C13157t00.f57499a, C6734i3.f46807q);
            default:
                ArrayList arrayList3 = new ArrayList(list.size());
                List list2 = list;
                int size = list2.size();
                for (int i = 0; i < size; i++) {
                    Object obj = list.get(i);
                    if (!(((InterfaceC11440iX0) obj).mo3081t() instanceof C13675w92)) {
                        arrayList3.add(obj);
                    }
                }
                List list3 = (List) ((InterfaceC13254te0) this.f59153c).invoke();
                if (list3 != null) {
                    ArrayList arrayList4 = new ArrayList(list3.size());
                    int size2 = list3.size();
                    int i2 = 0;
                    while (i2 < size2) {
                        C11403iE1 c11403iE1 = (C11403iE1) list3.get(i2);
                        if (c11403iE1 != null) {
                            float f = c11403iE1.f47006b;
                            float f2 = c11403iE1.f47005a;
                            arrayList2 = arrayList4;
                            pair = new Pair(((InterfaceC11440iX0) arrayList3.get(i2)).mo936P(AbstractC8158tE.m34612b((int) Math.floor(c11403iE1.f47007c - f2), (int) Math.floor(c11403iE1.f47008d - f), 5)), new C14125yx0((Math.round(f) & 4294967295L) | (Math.round(f2) << 32)));
                        } else {
                            arrayList2 = arrayList4;
                            pair = null;
                        }
                        ArrayList arrayList5 = arrayList2;
                        if (pair != null) {
                            arrayList5.add(pair);
                        }
                        i2++;
                        arrayList4 = arrayList5;
                    }
                    arrayList = arrayList4;
                } else {
                    arrayList = null;
                }
                ArrayList arrayList6 = new ArrayList(list.size());
                int size3 = list2.size();
                for (int i3 = 0; i3 < size3; i3++) {
                    Object obj2 = list.get(i3);
                    if (((InterfaceC11440iX0) obj2).mo3081t() instanceof C13675w92) {
                        arrayList6.add(obj2);
                    }
                }
                return interfaceC12584pX0.mo3059R(C7945qE.m33513h(j), C7945qE.m33512g(j), C13157t00.f57499a, new UN1(6, arrayList, Uv2.m7508i(arrayList6, (InterfaceC13254te0) this.f59152b)));
        }
    }
}
