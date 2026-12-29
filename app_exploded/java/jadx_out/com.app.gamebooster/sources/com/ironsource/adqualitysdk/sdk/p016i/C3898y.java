package com.ironsource.adqualitysdk.sdk.p016i;

import android.content.Context;
import com.ironsource.adqualitysdk.sdk.StringFog;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import p000.MA2;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.y */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C3898y {

    /* renamed from: ﱡ */
    public volatile C4274 f30973;

    /* renamed from: ﺙ */
    public C4314 f30974;

    /* renamed from: ﻏ */
    public Context f30975;

    /* renamed from: ﻐ */
    public final C4267 f30976;

    /* renamed from: ﻛ */
    public final C4846 f30977;

    /* renamed from: ｋ */
    public final C4589 f30978;

    /* renamed from: ﾇ */
    public final C4640 f30979;

    /* renamed from: ﾒ */
    public final C4425 f30980;

    public C3898y(C4425 c4425) {
        C4640 c4640 = new C4640();
        this.f30973 = new C4274(new C4295());
        this.f30980 = c4425;
        this.f30979 = c4640;
        C4589 c4589 = new C4589();
        this.f30978 = c4589;
        this.f30977 = new C4846(c4640, c4589, c4425);
        this.f30976 = new C4267();
    }

    /* renamed from: ﾒ */
    public final void m20580(Context context) {
        this.f30975 = context.getApplicationContext();
        Context context2 = this.f30975;
        C4636 c4636 = new C4636(this.f30975);
        C4417 c4417 = new C4417(this.f30975);
        Context context3 = this.f30975;
        this.f30974 = new C4314(context2, Arrays.asList(c4636, c4417, new C4845(context3), new C4217(context3)));
        m20579();
    }

    /* renamed from: ﾒ */
    public final C4274 m20579() {
        C4540 c4540;
        C4365 c4365;
        C4314 c4314 = this.f30974;
        if (c4314 != null) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            int i = 1;
            try {
                C4480 c4480 = c4314.f32489;
                Context context = c4314.f32490;
                c4480.getClass();
                c4540 = C4480.m20834(context);
            } catch (Exception e) {
                arrayList.add(StringFog.decrypt("JZivK8GDBfgehLQ26pVKqg==\n", "d/fAX4nmcIo=\n") + e.getMessage());
                ArrayList arrayList3 = new ArrayList();
                arrayList3.add(7);
                c4540 = new C4540(true, true, arrayList3);
            }
            arrayList2.addAll(c4540.f33290);
            try {
                C4363 c4363 = c4314.f32488;
                Context context2 = c4314.f32490;
                c4363.getClass();
                c4365 = C4363.m20753(context2);
            } catch (Exception e2) {
                arrayList.add(StringFog.decrypt("Pw4UbSDZPrQYFAZtO8M9mRMVFXAh2DqyBVpH\n", "dmBnGVKsU9E=\n") + e2.getMessage());
                ArrayList arrayList4 = new ArrayList();
                arrayList4.add(21);
                c4365 = new C4365(true, true, true, true, arrayList4);
            }
            arrayList2.addAll(c4365.f32639);
            HashMap hashMap = new HashMap();
            ArrayList arrayList5 = new ArrayList();
            ArrayList arrayList6 = new ArrayList();
            ArrayList arrayList7 = new ArrayList();
            for (InterfaceC4300 interfaceC4300 : c4314.f32487) {
                try {
                    C4612 mo20699 = interfaceC4300.mo20699();
                    arrayList7.add(new C4316(interfaceC4300.getName(), mo20699));
                    arrayList2.addAll(mo20699.f33544);
                    if (!mo20699.f33545 && mo20699.f33542 != null) {
                        arrayList.add(interfaceC4300.getName() + StringFog.decrypt("E6Q=\n", "KYQK4xQo9DA=\n") + mo20699.f33542);
                    }
                    if (mo20699.f33543 != null) {
                        hashMap.put(interfaceC4300.getName(), mo20699.f33543);
                    }
                    interfaceC4300.getName();
                    for (Integer num : mo20699.f33544) {
                        int intValue = num.intValue();
                        if (intValue != 30 && intValue != 31 && intValue != 33 && intValue != 32 && intValue != 40 && intValue != 42 && intValue != 44 && intValue != 41) {
                            if (intValue != 63 && intValue != 64 && intValue != 61 && intValue != 62 && intValue != 60) {
                                if (intValue >= 50 && intValue <= 56) {
                                    arrayList6.add(num);
                                }
                            }
                            arrayList5.add(num);
                        }
                    }
                } catch (Exception e3) {
                    arrayList.add(interfaceC4300.getName() + StringFog.decrypt("ua4=\n", "g44HRNgB/cA=\n") + e3.getMessage());
                    arrayList7.add(new C4316(interfaceC4300.getName(), new C4612(false, Collections.EMPTY_LIST, null, null)));
                    i = i;
                }
            }
            int i2 = i;
            boolean z = c4540.f33292;
            boolean z2 = c4540.f33291;
            boolean z3 = c4365.f32643;
            boolean z4 = c4365.f32642;
            boolean z5 = c4365.f32641;
            boolean z6 = c4365.f32640;
            int i3 = !z ? 1 : 0;
            if (!z2) {
                i3++;
            }
            if (!z3 && !z4 && !z5 && !z6) {
                i3 += 2;
            }
            Iterator it = arrayList7.iterator();
            while (it.hasNext()) {
                C4316 c4316 = (C4316) it.next();
                if (c4316.f32499.f33545) {
                    Integer num2 = (Integer) C4314.f32485.get(c4316.f32500);
                    i3 += num2 != null ? num2.intValue() : i2;
                }
            }
            C4295 c4295 = new C4295();
            c4295.f32449 = i3;
            c4295.f32448 = arrayList5;
            c4295.f32447 = arrayList6;
            c4295.f32446 = hashMap;
            c4295.f32445 = arrayList2;
            c4295.f32444 = arrayList;
            C4274 c4274 = new C4274(c4295);
            this.f30973 = c4274;
            return c4274;
        }
        throw new IllegalStateException(StringFog.decrypt("VXxyzZstrvcgU1no+Cuy+3RUV/CxOLn2Lh11/bQu/PtuVEL1uS616GUVVfO2NrnqdBQW+rEwr+Yu\n", "AD02nNhC3JI=\n"));
    }

    /* renamed from: ﾒ */
    public final byte[] m20581(byte[] bArr, String str) {
        C4267 c4267 = this.f30976;
        C4736 c4736 = (C4736) c4267.f32366.remove(str);
        if (c4736 == null || System.currentTimeMillis() - c4736.f34048 > c4267.f32367) {
            c4736 = null;
        }
        if (c4736 != null) {
            return AbstractC4724.m21000(bArr, c4736, this.f30979);
        }
        throw new IllegalStateException(MA2.m4662k("Of9bA1F2q50Y/lsWW3C2kFf2FAIUd72FAvUIBH1h4tQ=\n", "d5B7cDQF2PQ=\n", str));
    }
}
