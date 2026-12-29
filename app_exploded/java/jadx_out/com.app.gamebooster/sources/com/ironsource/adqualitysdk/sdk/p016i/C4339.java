package com.ironsource.adqualitysdk.sdk.p016i;

import com.ironsource.adqualitysdk.sdk.StringFog;
import java.util.ArrayList;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ᐳ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C4339 extends AbstractC4891 implements InterfaceC4189 {

    /* renamed from: ﾒ */
    public final C4302 f32546 = new C4302();

    /* renamed from: ﾇ */
    public static final String f32545 = StringFog.decrypt("bmW0q2gYLbRgSLeRfhot\n", "DwHQ/xFoSOA=\n");

    /* renamed from: ｋ */
    public static final String f32544 = StringFog.decrypt("8ILFN+f3hPPxotwk5+uW5fOC\n", "g+ekRYSfwpw=\n");

    /* renamed from: ﻛ */
    public static final String f32543 = StringFog.decrypt("VnghhJaMWh1BYA==\n", "JRNI9NDlP3E=\n");

    /* renamed from: ﻐ */
    public static final String f32542 = StringFog.decrypt("Nlqr8bAhp6IqebbLrQ==\n", "RT/fpclRwvY=\n");

    @Override // com.ironsource.adqualitysdk.sdk.p016i.InterfaceC4189
    /* renamed from: ﾒ */
    public final Object mo20468(C4740 c4740, String str, ArrayList arrayList, C4293 c4293, C4431 c4431) {
        char c;
        try {
            switch (str.hashCode()) {
                case -1347544616:
                    if (str.equals(f32544)) {
                        c = 2;
                        break;
                    }
                    c = 65535;
                    break;
                case -923635536:
                    if (str.equals(f32542)) {
                        c = 0;
                        break;
                    }
                    c = 65535;
                    break;
                case -216533736:
                    if (str.equals(f32543)) {
                        c = 1;
                        break;
                    }
                    c = 65535;
                    break;
                case 94094958:
                    if (str.equals(StringFog.decrypt("liP1faw=\n", "9FacEcj7Ar4=\n"))) {
                        c = '\b';
                        break;
                    }
                    c = 65535;
                    break;
                case 108404047:
                    if (str.equals(StringFog.decrypt("5ropYZI=\n", "lN9aBOYzX5o=\n"))) {
                        c = 7;
                        break;
                    }
                    c = 65535;
                    break;
                case 387034026:
                    if (str.equals(StringFog.decrypt("vOUYZSOMTLGc9QlyModpvrzz\n", "z4B5F0DkBd8=\n"))) {
                        c = 5;
                        break;
                    }
                    c = 65535;
                    break;
                case 391966482:
                    if (str.equals(StringFog.decrypt("dlU0rs0Fw49+VCKQ9g7jh3RdJYfH\n", "FzFQ46Jhquk=\n"))) {
                        c = 3;
                        break;
                    }
                    c = 65535;
                    break;
                case 1067445448:
                    if (str.equals(f32545)) {
                        c = 6;
                        break;
                    }
                    c = 65535;
                    break;
                case 1423210564:
                    if (str.equals(StringFog.decrypt("ZuK89ld657tu46rIbHHLpWTqrd9d\n", "B4bYuzgejt0=\n"))) {
                        c = 4;
                        break;
                    }
                    c = 65535;
                    break;
                default:
                    c = 65535;
                    break;
            }
        } catch (Exception e) {
            AbstractC4455.m20810(c4740.m21007(), AbstractC4697.m20998("iA==\n", "r5mgvaUru5k=\n", AbstractC4229.m20707("442PEP+qbdDPk5hf6PJ/29OLlBHqqlzRw5OZO+jsc9bPi5QQ46p02dKWixqt53/MzpCZX6o=\n", "pv/9f42KGrg=\n", new StringBuilder(), str)), e, null);
        }
        switch (c) {
            case 0:
                this.f32546.f32460 = (Class) AbstractC4639.m20936(arrayList, 0, Class.class);
                return this;
            case 1:
                this.f32546.f32459 = ((Integer) AbstractC4639.m20936(arrayList, 0, Integer.class)).intValue();
                return this;
            case 2:
                this.f32546.f32458 = ((Boolean) AbstractC4639.m20936(arrayList, 0, Boolean.class)).booleanValue();
                return this;
            case 3:
                int intValue = ((Integer) AbstractC4639.m20936(arrayList, 0, Integer.class)).intValue();
                C4302 c4302 = this.f32546;
                c4302.f34463 = intValue | c4302.f34463;
                return this;
            case 4:
                int intValue2 = ((Integer) AbstractC4639.m20936(arrayList, 0, Integer.class)).intValue();
                C4302 c43022 = this.f32546;
                c43022.f34462 = intValue2 | c43022.f34462;
                return this;
            case 5:
                boolean booleanValue = ((Boolean) AbstractC4639.m20936(arrayList, 0, Boolean.class)).booleanValue();
                int intValue3 = arrayList.size() > 1 ? ((Integer) AbstractC4639.m20936(arrayList, 1, Integer.class)).intValue() : -1;
                C4302 c43023 = this.f32546;
                c43023.f34465 = booleanValue;
                c43023.f34464 = intValue3;
                return this;
            case 6:
                this.f32546.f32457.add((Class) AbstractC4639.m20936(arrayList, 0, Class.class));
                return this;
            case 7:
                this.f32546.m20729();
                return this;
            case '\b':
                return this.f32546;
            default:
                new C3833c0(c4740, c4431, StringFog.decrypt("l5DIQpDkPbq4l8Ranc82\n", "0fmtLvSgWNw=\n"), str).m20744(c4740.m21007());
                return null;
        }
    }
}
