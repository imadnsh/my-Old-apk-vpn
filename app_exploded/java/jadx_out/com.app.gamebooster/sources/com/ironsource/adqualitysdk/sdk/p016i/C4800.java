package com.ironsource.adqualitysdk.sdk.p016i;

import com.ironsource.adqualitysdk.sdk.StringFog;
import java.util.ArrayList;
import java.util.Iterator;
import p000.MA2;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ﺑ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C4800 extends AbstractC4787 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4800(String str, String str2, C4431 c4431) {
        super(str, str2);
        C4431 c44312 = c4431;
        if (c44312 != null) {
            C4740 c4740 = c44312.f32832;
            String str3 = c4740 != null ? c4740.f34079.f32626.f32498 : null;
            String str4 = c4740 != null ? c4740.f34072.f33685.f32710 : null;
            ArrayList arrayList = new ArrayList();
            while (c44312 != null && c44312.f32833 != null) {
                arrayList.add(c44312);
                c44312 = c44312.f32834;
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                C4671 c4671 = ((C4431) it.next()).f32833;
                C4315 c4315 = c4671.f33735;
                StringBuilder sb = new StringBuilder();
                MA2.m4668q(c4315.f32497, "VQ==\n", sb, "e1x+XxfGbBY=\n");
                sb.append(c4315.f32498);
                String sb2 = sb.toString();
                StringBuilder sb3 = new StringBuilder();
                sb3.append(StringFog.decrypt("8kNSGBtzOgk=\n", "ky02anQaXiQ=\n"));
                MA2.m4668q(c4315.f32497, "1w==\n", sb3, "+gdgygGipyE=\n");
                sb3.append(c4315.f32498);
                this.f34217.add(new C4783(sb2, c4671.f33736, AbstractC4697.m20998("aJ4O2g==\n", "Ru18tlR0dxc=\n", sb3), (r5.m20773() + r5.f32833.m20967()) - 1, (str3 == null || str4 == null || !str4.equals(c4315.f32497) || str3.equals(c4315.f32498)) ? null : str3));
            }
        } else {
            StringBuilder sb4 = new StringBuilder();
            sb4.append(str);
            this.f34217.add(new C4783(str, str2, AbstractC4697.m20998("AlI+ZztN865AQ39jJkf+\n", "LzFRCVUokNo=\n", sb4), 0, null));
        }
        StackTraceElement[] stackTrace = new Exception().getStackTrace();
        ArrayList arrayList2 = new ArrayList();
        String name = C4671.class.getName();
        for (int length = stackTrace.length - 1; length >= 0; length--) {
            StackTraceElement stackTraceElement = stackTrace[length];
            if (stackTraceElement.getClassName().equals(name)) {
                break;
            }
            arrayList2.add(0, stackTraceElement);
        }
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            StackTraceElement stackTraceElement2 = (StackTraceElement) it2.next();
            this.f34217.add(new C4783(stackTraceElement2.getClassName(), stackTraceElement2.getMethodName(), stackTraceElement2.getFileName(), stackTraceElement2.getLineNumber(), null));
        }
    }
}
