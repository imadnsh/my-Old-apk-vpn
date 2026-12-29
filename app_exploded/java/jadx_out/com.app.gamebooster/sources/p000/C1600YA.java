package p000;

import android.os.Bundle;
import androidx.activity.ComponentActivity;
import androidx.fragment.app.AbstractC1831x;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;

/* renamed from: YA */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final /* synthetic */ class C1600YA implements DL1 {

    /* renamed from: a */
    public final /* synthetic */ int f18318a;

    /* renamed from: b */
    public final /* synthetic */ Object f18319b;

    public /* synthetic */ C1600YA(Object obj, int i) {
        this.f18318a = i;
        this.f18319b = obj;
    }

    @Override // p000.DL1
    /* renamed from: a */
    public final Bundle mo155a() {
        Pair[] pairArr;
        switch (this.f18318a) {
            case 0:
                return ComponentActivity.m9371d((ComponentActivity) this.f18319b);
            case 1:
                Map mo1167d = ((C13376uL1) this.f18319b).mo1167d();
                Bundle bundle = new Bundle();
                for (Map.Entry entry : mo1167d.entrySet()) {
                    String str = (String) entry.getKey();
                    List list = (List) entry.getValue();
                    bundle.putParcelableArrayList(str, list instanceof ArrayList ? (ArrayList) list : new ArrayList<>(list));
                }
                return bundle;
            case 2:
                return ((AbstractC1831x) this.f18319b).m9866a0();
            default:
                C8097sN c8097sN = (C8097sN) this.f18319b;
                for (Map.Entry entry2 : AbstractC10949fW0.m29448u0((LinkedHashMap) c8097sN.f56941e).entrySet()) {
                    c8097sN.m34222d(((C11037g02) ((W31) entry2.getValue())).getValue(), (String) entry2.getKey());
                }
                for (Map.Entry entry3 : AbstractC10949fW0.m29448u0((LinkedHashMap) c8097sN.f56939c).entrySet()) {
                    c8097sN.m34222d(((DL1) entry3.getValue()).mo155a(), (String) entry3.getKey());
                }
                LinkedHashMap linkedHashMap = (LinkedHashMap) c8097sN.f56938b;
                if (linkedHashMap.isEmpty()) {
                    pairArr = new Pair[0];
                } else {
                    ArrayList arrayList = new ArrayList(linkedHashMap.size());
                    for (Map.Entry entry4 : linkedHashMap.entrySet()) {
                        arrayList.add(new Pair((String) entry4.getKey(), entry4.getValue()));
                    }
                    pairArr = (Pair[]) arrayList.toArray(new Pair[0]);
                }
                return C10987fk0.m29569i((Pair[]) Arrays.copyOf(pairArr, pairArr.length));
        }
    }
}
