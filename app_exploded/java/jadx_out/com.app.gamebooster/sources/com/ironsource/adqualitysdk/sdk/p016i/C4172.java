package com.ironsource.adqualitysdk.sdk.p016i;

import com.ironsource.adqualitysdk.sdk.StringFog;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ױ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C4172 extends AbstractC4639 {
    static {
        StringFog.decrypt("fK4MXY5eKvVIvwpyiUs=\n", "G8t4G+csWYE=\n");
        StringFog.decrypt("LEvpnxgjMOcuS++WKCMFwDpQ4JoJNA==\n", "TzmM/mxGY4I=\n");
        StringFog.decrypt("Vl9PT8ajCs1F\n", "MTo7AKTJb64=\n");
        StringFog.decrypt("etVLWkxMMPlpww==\n", "HbA/FS4mVZo=\n");
        StringFog.decrypt("JCMidH4jNwM3AD9ecC0=\n", "Q0ZWOxxJUmA=\n");
        StringFog.decrypt("MWoJuHyk+9EiWRyba6s=\n", "Vg999x7OnrI=\n");
        StringFog.decrypt("1uL8FVu7KpbFweE/VbU8\n", "sYeIWjnRT/U=\n");
        StringFog.decrypt("ilQZbLNeHH2ZZwxPpFEK\n", "7TFtI9E0eR4=\n");
        StringFog.decrypt("kTJnWh9g+uWyMmtKClL68p85bg==\n", "9lcJP20BjoA=\n");
    }

    /* renamed from: ﻐ */
    public static ArrayList m20687(ArrayList arrayList) {
        Object m20936;
        C4302 c4302;
        Class<?> cls;
        int size = arrayList.size();
        Class<?> cls2 = null;
        cls2 = null;
        Object m209362 = null;
        if (size == 2) {
            if (arrayList.get(0) instanceof Class) {
                cls2 = (Class) AbstractC4639.m20936(arrayList, 0, Class.class);
                m20936 = null;
            } else {
                m20936 = AbstractC4639.m20936(arrayList, 0, Object.class);
                if (m20936 != null) {
                    cls2 = m20936.getClass();
                }
            }
            c4302 = (C4302) AbstractC4639.m20936(arrayList, 1, C4302.class);
        } else if (size != 3) {
            c4302 = null;
            m20936 = null;
        } else {
            if (arrayList.get(0) instanceof Class) {
                cls = (Class) AbstractC4639.m20936(arrayList, 0, Class.class);
                if (arrayList.get(1) instanceof C4302) {
                    c4302 = (C4302) AbstractC4639.m20936(arrayList, 1, C4302.class);
                } else {
                    m209362 = AbstractC4639.m20936(arrayList, 1, Object.class);
                    c4302 = (C4302) AbstractC4639.m20936(arrayList, 2, C4302.class);
                }
            } else {
                m209362 = AbstractC4639.m20936(arrayList, 0, Object.class);
                cls = m209362.getClass();
                c4302 = (C4302) AbstractC4639.m20936(arrayList, 1, C4302.class);
            }
            Object obj = m209362;
            cls2 = cls;
            m20936 = obj;
        }
        C4220 c4220 = C4432.m20778().f32839;
        c4220.getClass();
        ArrayList arrayList2 = new ArrayList();
        try {
            C4285 c4285 = C4432.m20778().f32840;
            ArrayList arrayList3 = new ArrayList();
            c4285.m20727(cls2, c4302, arrayList3);
            Iterator it = arrayList3.iterator();
            while (it.hasNext()) {
                arrayList2.add(((Field) it.next()).get(m20936));
            }
            return arrayList2;
        } catch (Throwable unused) {
            AbstractC4050.m20618(c4220.f32189, StringFog.decrypt("SRJuys8Shsl4FHXL2hI=\n", "DGAcpb0y4aw=\n") + c4302.f32460 + StringFog.decrypt("W8vqRuqNUQoU0rM=\n", "e7+TNo+tN3g=\n") + cls2 + StringFog.decrypt("MCQUsW3l\n", "EEd40B6W/WI=\n"));
            return arrayList2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x00b2 A[Catch: all -> 0x00b7, TRY_LEAVE, TryCatch #0 {all -> 0x00b7, blocks: (B:10:0x00a6, B:12:0x00b2), top: B:9:0x00a6 }] */
    /* JADX WARN: Removed duplicated region for block: B:16:? A[RETURN, SYNTHETIC] */
    /* renamed from: ﻛ */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object m20688(java.util.ArrayList r11) {
        /*
            Method dump skipped, instructions count: 239
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.p016i.C4172.m20688(java.util.ArrayList):java.lang.Object");
    }

    /* renamed from: ｋ */
    public static ArrayList m20690(C4740 c4740, C4431 c4431, ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        Iterator it = m20694(c4740, c4431, arrayList).iterator();
        while (it.hasNext()) {
            InterfaceC4408 interfaceC4408 = (InterfaceC4408) it.next();
            if (interfaceC4408 != null) {
                arrayList2.add(((C4401) interfaceC4408).m20763());
            }
        }
        return arrayList2;
    }

    /* renamed from: ﾇ */
    public static Object m20691(C4740 c4740, C4431 c4431, ArrayList arrayList) {
        InterfaceC4408 interfaceC4408;
        Object m20936 = AbstractC4639.m20936(arrayList, 0, Object.class);
        C4791 c4791 = (C4791) AbstractC4639.m20936(arrayList, 1, C4791.class);
        List m20937 = AbstractC4639.m20937(arrayList, 2);
        if (c4791 != null) {
            interfaceC4408 = C4432.m20778().f32839.m20705(m20936, c4791.f34225.m20760(new C4202(c4791, c4431, c4740, m20937), null, c4791.f34223, c4791.f34222));
        } else {
            interfaceC4408 = null;
        }
        if (interfaceC4408 != null) {
            return ((C4401) interfaceC4408).m20763();
        }
        return null;
    }

    /* renamed from: ﾒ */
    public static C4792 m20693(ArrayList arrayList) {
        return new C4792((List) AbstractC4639.m20936(arrayList, 0, List.class), ((Integer) AbstractC4639.m20936(arrayList, 1, Integer.class)).intValue());
    }

    /* renamed from: ﾒ */
    public static ArrayList m20694(C4740 c4740, C4431 c4431, ArrayList arrayList) {
        Object m20936 = AbstractC4639.m20936(arrayList, 0, Object.class);
        C4791 c4791 = (C4791) AbstractC4639.m20936(arrayList, 1, C4791.class);
        List m20937 = AbstractC4639.m20937(arrayList, 2);
        if (c4791 == null) {
            return null;
        }
        C4299 m20760 = c4791.f34225.m20760(new C4201(c4791, c4431, c4740, m20937), null, c4791.f34223, c4791.f34222);
        C4220 c4220 = C4432.m20778().f32839;
        c4220.getClass();
        C4291 c4291 = new C4291(m20760);
        c4291.f32436 = true;
        c4220.m20704(m20936, c4291, 0, (C4401) null);
        return new ArrayList(c4291.f32434);
    }

    /* renamed from: ｋ */
    public static String m20689(ArrayList arrayList) {
        int i = 0;
        if (arrayList.get(0) instanceof Class) {
            Class cls = (Class) AbstractC4639.m20936(arrayList, 0, Class.class);
            String str = (String) AbstractC4639.m20936(arrayList, 1, String.class);
            C4432.m20778().f32839.getClass();
            return C4220.m20700((Object) null, cls, str);
        }
        Object m20936 = AbstractC4639.m20936(arrayList, 0, Object.class);
        if (arrayList.get(1) instanceof List) {
            JSONArray jSONArray = new JSONArray((Collection) AbstractC4639.m20936(arrayList, 1, List.class));
            C4432.m20778().f32839.getClass();
            while (i < jSONArray.length()) {
                String m20700 = C4220.m20700(m20936, m20936.getClass(), jSONArray.optString(i));
                if (m20700 != null) {
                    return m20700;
                }
                i++;
            }
            return null;
        }
        if (arrayList.get(1) instanceof JSONArray) {
            JSONArray jSONArray2 = (JSONArray) AbstractC4639.m20936(arrayList, 1, JSONArray.class);
            C4432.m20778().f32839.getClass();
            if (jSONArray2 != null) {
                while (i < jSONArray2.length()) {
                    String m207002 = C4220.m20700(m20936, m20936.getClass(), jSONArray2.optString(i));
                    if (m207002 != null) {
                        return m207002;
                    }
                    i++;
                }
            }
            return null;
        }
        String str2 = (String) AbstractC4639.m20936(arrayList, 1, String.class);
        C4432.m20778().f32839.getClass();
        return C4220.m20700(m20936, m20936.getClass(), str2);
    }

    /* renamed from: ﾇ */
    public static String m20692(ArrayList arrayList) {
        Object m20936 = AbstractC4639.m20936(arrayList, 0, Object.class);
        List list = (List) AbstractC4639.m20936(arrayList, 1, List.class);
        int intValue = ((Integer) AbstractC4639.m20936(arrayList, 2, Integer.class)).intValue();
        C4432.m20778().f32839.getClass();
        return new C4897(list, intValue).m21108(m20936);
    }
}
