package p000;

import android.util.SparseArray;
import java.util.HashMap;

/* renamed from: ds1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public abstract class AbstractC10686ds1 {

    /* renamed from: a */
    public static final SparseArray f43675a = new SparseArray();

    /* renamed from: b */
    public static final HashMap f43676b;

    static {
        HashMap hashMap = new HashMap();
        f43676b = hashMap;
        hashMap.put(EnumC10196as1.f21551a, 0);
        hashMap.put(EnumC10196as1.f21552b, 1);
        hashMap.put(EnumC10196as1.f21553c, 2);
        for (EnumC10196as1 enumC10196as1 : hashMap.keySet()) {
            f43675a.append(((Integer) f43676b.get(enumC10196as1)).intValue(), enumC10196as1);
        }
    }

    /* renamed from: a */
    public static int m28930a(EnumC10196as1 enumC10196as1) {
        Integer num = (Integer) f43676b.get(enumC10196as1);
        if (num != null) {
            return num.intValue();
        }
        throw new IllegalStateException("PriorityMapping is missing known Priority value " + enumC10196as1);
    }

    /* renamed from: b */
    public static EnumC10196as1 m28931b(int i) {
        EnumC10196as1 enumC10196as1 = (EnumC10196as1) f43675a.get(i);
        if (enumC10196as1 != null) {
            return enumC10196as1;
        }
        throw new IllegalArgumentException(AbstractC9327Mm1.m4805l(i, "Unknown Priority for value "));
    }
}
