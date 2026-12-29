package p000;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* renamed from: vK0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final /* synthetic */ class C13536vK0 implements Function1 {

    /* renamed from: a */
    public final /* synthetic */ int f58975a;

    /* renamed from: b */
    public final /* synthetic */ V31 f58976b;

    /* renamed from: c */
    public final /* synthetic */ ArrayList f58977c;

    /* renamed from: d */
    public final /* synthetic */ Object f58978d;

    public /* synthetic */ C13536vK0(V31 v31, ArrayList arrayList, List list, boolean z, int i) {
        this.f58975a = i;
        this.f58976b = v31;
        this.f58977c = arrayList;
        this.f58978d = list;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r0v6, types: [java.lang.Object, java.util.List] */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        AbstractC10674do1 abstractC10674do1 = (AbstractC10674do1) obj;
        switch (this.f58975a) {
            case 0:
                abstractC10674do1.f43640a = true;
                ArrayList arrayList = this.f58977c;
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    ((C13862xK0) arrayList.get(i)).m35713a(abstractC10674do1);
                }
                ?? r0 = this.f58978d;
                int size2 = ((Collection) r0).size();
                for (int i2 = 0; i2 < size2; i2++) {
                    ((C13862xK0) r0.get(i2)).m35713a(abstractC10674do1);
                }
                abstractC10674do1.f43640a = false;
                this.f58976b.getValue();
                break;
            default:
                abstractC10674do1.f43640a = true;
                ArrayList arrayList2 = this.f58977c;
                int size3 = arrayList2.size();
                for (int i3 = 0; i3 < size3; i3++) {
                    ((C12562pM0) arrayList2.get(i3)).m33215a(abstractC10674do1);
                }
                ?? r02 = this.f58978d;
                int size4 = ((Collection) r02).size();
                for (int i4 = 0; i4 < size4; i4++) {
                    ((C12562pM0) r02.get(i4)).m33215a(abstractC10674do1);
                }
                abstractC10674do1.f43640a = false;
                this.f58976b.getValue();
                break;
        }
        return Ti2.f14964a;
    }
}
