package com.ironsource.adqualitysdk.sdk.p016i;

import com.ironsource.adqualitysdk.sdk.StringFog;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.TreeSet;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.จ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C4274 {

    /* renamed from: ﾇ */
    public final List f32373;

    /* renamed from: ﾒ */
    public final int f32374;

    public C4274(C4295 c4295) {
        this.f32374 = c4295.f32449;
        Collections.unmodifiableList(new ArrayList(c4295.f32448));
        Collections.unmodifiableList(new ArrayList(c4295.f32447));
        Collections.unmodifiableMap(new HashMap(c4295.f32446));
        this.f32373 = Collections.unmodifiableList(new ArrayList(c4295.f32445));
        Collections.unmodifiableList(new ArrayList(c4295.f32444));
    }

    /* renamed from: ﾒ */
    public final String m20722() {
        String sb;
        List<Integer> list = this.f32373;
        if (list.isEmpty()) {
            sb = StringFog.decrypt("UiAuMA==\n", "PE9AVQ9Mcr4=\n");
        } else {
            TreeSet treeSet = new TreeSet();
            for (Integer num : list) {
                if (num != null) {
                    treeSet.add(num);
                }
            }
            if (treeSet.isEmpty()) {
                sb = StringFog.decrypt("tZW9hQ==\n", "2/rT4ExTXoA=\n");
            } else {
                StringBuilder sb2 = new StringBuilder();
                Iterator it = treeSet.iterator();
                boolean z = true;
                while (it.hasNext()) {
                    Integer num2 = (Integer) it.next();
                    if (!z) {
                        sb2.append(',');
                    }
                    sb2.append(num2);
                    z = false;
                }
                sb = sb2.toString();
            }
        }
        StringBuilder sb3 = new StringBuilder();
        sb3.append(StringFog.decrypt("CWFAlg/DkLxF\n", "f1N75Wys4tk=\n"));
        sb3.append(this.f32374);
        sb3.append(StringFog.decrypt("UA==\n", "f/S2evRrTFU=\n"));
        sb3.append(13);
        return AbstractC4070.m20645("xAezrZ1CiJTF\n", "/3TayvMj5Oc=\n", sb3, sb);
    }
}
