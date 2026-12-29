package com.ironsource.adqualitysdk.sdk.p016i;

import android.content.Context;
import android.text.TextUtils;
import com.ironsource.adqualitysdk.sdk.StringFog;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import org.json.JSONObject;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ⁿ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C4656 {

    /* renamed from: ﺙ */
    public C3811S0 f33679;

    /* renamed from: ﻏ */
    public final ArrayList f33680 = new ArrayList();

    /* renamed from: ﻐ */
    public final Context f33681;

    /* renamed from: ﻛ */
    public final AbstractC4076 f33682;

    /* renamed from: ｋ */
    public final C4156 f33683;

    /* renamed from: ﾇ */
    public final C4662 f33684;

    /* renamed from: ﾒ */
    public final C4393 f33685;

    public C4656(Context context, C4393 c4393, C4662 c4662, C4156 c4156, AbstractC4076 abstractC4076) {
        this.f33685 = c4393;
        this.f33684 = c4662;
        this.f33683 = c4156;
        this.f33682 = abstractC4076;
        this.f33681 = context.getApplicationContext();
    }

    /* renamed from: ﻐ */
    public final void m20951() {
        Iterator it = this.f33680.iterator();
        while (it.hasNext()) {
            C4740 c4740 = (C4740) it.next();
            C4693 c4693 = c4740.f34070;
            c4693.getClass();
            AbstractC3865n.m20532(new C4716(c4693));
            C4693 c46932 = c4740.f34070;
            c46932.getClass();
            AbstractC3865n.m20532(new C4694(c46932));
            C4693 c46933 = c4740.f34070;
            c46933.getClass();
            AbstractC3865n.m20532(new C4704(c46933));
            if (c4740.f34074 != null) {
                AbstractC4768 m21015 = AbstractC4768.m21015();
                C4149 c4149 = c4740.f34074;
                synchronized (m21015) {
                    m21015.f34179.remove(c4149);
                }
                c4740.f34074 = null;
            }
            C4382 c4382 = c4740.f34073;
            if (c4382 != null) {
                c4382.m20757();
                c4740.f34073 = null;
            }
            c4740.f34075 = null;
        }
        AbstractC3865n.m20532(new C4663(this));
    }

    /* renamed from: ﻛ */
    public final synchronized boolean m20952() {
        return this.f33682.mo20589();
    }

    /* renamed from: ｋ */
    public final String m20953() {
        LinkedHashMap linkedHashMap;
        String m20647 = this.f33682.m20647();
        String str = null;
        if (TextUtils.isEmpty(m20647) || StringFog.decrypt("/eqBNFTicw==\n", "uKTAdhinN9k=\n").equals(m20647) || StringFog.decrypt("VqWNBrxG7Z8=\n", "EuzeR/4KqNs=\n").equals(m20647)) {
            return null;
        }
        C4393 c4393 = this.f33685;
        String m206472 = this.f33682.m20647();
        if (c4393.f32705 == null) {
            JSONObject optJSONObject = c4393.f32712.optJSONObject(C4393.f32701);
            if (optJSONObject != null) {
                linkedHashMap = new LinkedHashMap();
                Iterator<String> keys = optJSONObject.keys();
                while (keys.hasNext()) {
                    String next = keys.next();
                    linkedHashMap.put(next, optJSONObject.optString(next, null));
                }
            } else {
                linkedHashMap = null;
            }
            if (linkedHashMap != null) {
                ArrayList arrayList = new ArrayList(linkedHashMap.keySet());
                Collections.sort(arrayList, new C4395());
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    String str2 = (String) it.next();
                    if (AbstractC4334.m20739(m206472, str2) >= 0) {
                        str = (String) linkedHashMap.get(str2);
                    }
                }
                c4393.f32705 = str;
            }
        }
        return c4393.f32705;
    }

    /* renamed from: ﾇ */
    public final synchronized ArrayList m20954() {
        if (this.f33680 != null) {
            return new ArrayList(this.f33680);
        }
        return new ArrayList();
    }

    /* renamed from: ﾒ */
    public final C4361 m20955(C4315 c4315) {
        if (c4315 != null) {
            return new C4361(c4315, m20955((C4315) this.f33685.m20761().get(c4315.f32496)));
        }
        return null;
    }

    /* renamed from: ﾒ */
    public final synchronized void m20956() {
        if (this.f33682.mo20589()) {
            Iterator it = m20954().iterator();
            while (it.hasNext()) {
                C4740 c4740 = (C4740) it.next();
                this.f33685.m20762().f32836.m20776(c4740.f34079.f32626.f32498, c4740);
            }
        }
    }
}
