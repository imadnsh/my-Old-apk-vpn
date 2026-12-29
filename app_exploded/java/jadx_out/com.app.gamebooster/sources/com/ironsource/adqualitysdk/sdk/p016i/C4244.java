package com.ironsource.adqualitysdk.sdk.p016i;

import com.ironsource.adqualitysdk.sdk.StringFog;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ऽ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C4244 extends AbstractC4639 {
    static {
        StringFog.decrypt("20tfY975Ih8=\n", "vC4rJbecTns=\n");
        StringFog.decrypt("IGzWyirXCn80\n", "RwmijEOyZhs=\n");
        StringFog.decrypt("R79NvhDuuJdms1yUHdOtt1mqXA==\n", "INo5+Hmcy+M=\n");
        StringFog.decrypt("GCknwjAaqAQ5JTboPT+yBBccIeE/AaM=\n", "f0xThFlo23A=\n");
        StringFog.decrypt("gvBDiwCk4b6E7kKuEafloojuQo8G\n", "4YIm6nTBp9c=\n");
    }

    /* renamed from: ﻛ */
    public static Field m20709(ArrayList arrayList) {
        Field[] fields;
        Class cls = (Class) AbstractC4639.m20936(arrayList, 0, Class.class);
        String str = (String) AbstractC4639.m20936(arrayList, 1, String.class);
        C4285 c4285 = C4432.m20778().f32840;
        synchronized (C4285.class) {
            try {
                if (c4285.f32386 == null) {
                    c4285.f32386 = new ArrayList();
                }
                c4285.f32386.clear();
                ArrayList arrayList2 = c4285.f32386;
                try {
                    fields = cls.getDeclaredFields();
                } catch (Error unused) {
                    fields = cls.getFields();
                }
                for (Field field : fields) {
                    if (field.getType().getName().toLowerCase().startsWith(str.toLowerCase())) {
                        field.setAccessible(true);
                        arrayList2.add(field);
                    }
                }
                if (c4285.f32386.isEmpty()) {
                    return null;
                }
                return (Field) c4285.f32386.get(0);
            } finally {
            }
        }
    }

    /* renamed from: ｋ */
    public static Field m20710(ArrayList arrayList) {
        if (!(arrayList.get(0) instanceof Class)) {
            Object m20936 = AbstractC4639.m20936(arrayList, 0, Object.class);
            return C4432.m20778().f32840.m20726(m20936.getClass(), (Class) AbstractC4639.m20936(arrayList, 1, Class.class));
        }
        Class cls = (Class) AbstractC4639.m20936(arrayList, 0, Class.class);
        if (arrayList.get(1) instanceof Class) {
            return C4432.m20778().f32840.m20726(cls, (Class) AbstractC4639.m20936(arrayList, 1, Class.class));
        }
        return C4432.m20778().f32840.m20725(cls, (C4302) AbstractC4639.m20936(arrayList, 1, C4302.class));
    }

    /* renamed from: ﾇ */
    public static List m20711(ArrayList arrayList) {
        if (!(arrayList.get(0) instanceof Class)) {
            Object m20936 = AbstractC4639.m20936(arrayList, 0, Object.class);
            boolean booleanValue = arrayList.size() > 1 ? ((Boolean) AbstractC4639.m20936(arrayList, 1, Boolean.class)).booleanValue() : false;
            C4285 c4285 = C4432.m20778().f32840;
            return Arrays.asList(C4285.m20724(m20936.getClass(), booleanValue, -1, null));
        }
        if (arrayList.size() <= 1) {
            return new ArrayList();
        }
        Class cls = (Class) AbstractC4639.m20936(arrayList, 0, Class.class);
        C4302 c4302 = (C4302) AbstractC4639.m20936(arrayList, 1, C4302.class);
        C4285 c42852 = C4432.m20778().f32840;
        ArrayList arrayList2 = new ArrayList();
        c42852.m20727(cls, c4302, arrayList2);
        return arrayList2;
    }

    /* renamed from: ﾒ */
    public static Field m20713(ArrayList arrayList) {
        return C4432.m20778().f32840.m20725((Class) AbstractC4639.m20936(arrayList, 0, Class.class), (C4302) AbstractC4639.m20936(arrayList, 1, C4302.class));
    }

    /* renamed from: ﾒ */
    public static C4339 m20712() {
        C4285 c4285 = C4432.m20778().f32840;
        return new C4339();
    }
}
