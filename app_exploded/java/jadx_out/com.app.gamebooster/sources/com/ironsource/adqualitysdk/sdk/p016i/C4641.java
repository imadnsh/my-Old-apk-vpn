package com.ironsource.adqualitysdk.sdk.p016i;

import com.ironsource.adqualitysdk.sdk.StringFog;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ΐ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C4641 extends AbstractC4639 {
    static {
        StringFog.decrypt("PZZ8\n", "U/MLrJHxX4Y=\n");
        StringFog.decrypt("zpcGWQ==\n", "rf9nK05BPmA=\n");
        StringFog.decrypt("1NU/nVCxBTvQ\n", "tadN/CnlfEs=\n");
        StringFog.decrypt("eq0lh2MVFHBmgiqWaA44\n", "Fc9P4gBhXBE=\n");
    }

    /* renamed from: ﾒ */
    public static Object m20945(C4740 c4740, ArrayList arrayList) {
        String str;
        int i = 0;
        Class cls = (Class) AbstractC4639.m20936(arrayList, 0, Class.class);
        List arrayList2 = new ArrayList();
        if (arrayList.size() > 1) {
            arrayList2 = (List) AbstractC4639.m20936(arrayList, 1, List.class);
        }
        Constructor<?> constructor = null;
        List list = arrayList.size() > 2 ? (List) AbstractC4639.m20936(arrayList, 2, List.class) : null;
        try {
            if (list != null) {
                Class<?>[] clsArr = new Class[list.size()];
                list.toArray(clsArr);
                String str2 = AbstractC4492.f33021;
                return cls.getConstructor(clsArr).newInstance(arrayList2.toArray());
            }
            String str3 = AbstractC4492.f33021;
            Constructor<?>[] constructors = cls.getConstructors();
            int length = constructors.length;
            while (true) {
                if (i >= length) {
                    break;
                }
                Constructor<?> constructor2 = constructors[i];
                if (constructor2.getParameterTypes().length == arrayList2.size() && AbstractC4492.m20866(constructor2.getParameterTypes(), arrayList2)) {
                    constructor = constructor2;
                    break;
                }
                i++;
            }
            return constructor.newInstance(arrayList2.toArray());
        } catch (Exception e) {
            StringBuilder sb = new StringBuilder();
            sb.append(StringFog.decrypt("aiJzEor9VP5KMXUUlroX4konIQ==\n", "L1ABffjdN4w=\n"));
            sb.append(cls.getName());
            sb.append(StringFog.decrypt("1Ua0DxlPV5mSQv0=\n", "9THde3FvNus=\n"));
            sb.append(arrayList2);
            if (list != null) {
                str = StringFog.decrypt("Bb2NTni88IdWr4ZZeA==\n", "JdzjKljfnOY=\n") + list;
            } else {
                str = "";
            }
            sb.append(str);
            throw new C4833(c4740, c4740.f34078, sb.toString(), e);
        }
    }
}
