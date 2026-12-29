package com.ironsource.adqualitysdk.sdk.p016i;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.text.TextUtils;
import com.ironsource.adqualitysdk.sdk.StringFog;
import java.lang.Thread;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ᘦ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C4490 {

    /* renamed from: סּ */
    public final C4171 f33002;

    /* renamed from: ףּ */
    public final String f33003;

    /* renamed from: ﭖ */
    public C4382 f33004;

    /* renamed from: ﭸ */
    public final C3871p f33006;

    /* renamed from: ﮉ */
    public C4518 f33007;

    /* renamed from: ﮌ */
    public final Context f33008;

    /* renamed from: ﱡ */
    public boolean f33011;

    /* renamed from: ﺙ */
    public boolean f33012;

    /* renamed from: ﻏ */
    public final Handler f33013;

    /* renamed from: ﻐ */
    public final C4474 f33014;

    /* renamed from: ﻛ */
    public final C4799 f33015;

    /* renamed from: ｋ */
    public final C4592 f33016;

    /* renamed from: ﾇ */
    public boolean f33017;

    /* renamed from: ﾒ */
    public final C3829b f33018;

    /* renamed from: טּ */
    public static final String f33001 = StringFog.decrypt("DWcy+orYmzs/\n", "TAlTlvOs8lg=\n");

    /* renamed from: ﬤ */
    public static final String f33000 = StringFog.decrypt("lF04+oF1x5WLATLvynPE2IFBOPWdY8+Vkw==\n", "4C9ZmeQXpvY=\n");

    /* renamed from: 爫 */
    public static final String f32999 = StringFog.decrypt("4KLFFO9Nf2/2rtgc9wFmff2sxgD3RTFv\n", "k82qeYMsUhw=\n");

    /* renamed from: 乁 */
    public static final String f32998 = StringFog.decrypt("ZzkUPfcwRIRHMw==\n", "DldgE4RVN/c=\n");

    /* renamed from: 丫 */
    public static final String f32997 = StringFog.decrypt("l3UJuSNZhW+Lbha8LGvCeA==\n", "5AF70E0+qxw=\n");

    /* renamed from: ﱟ */
    public final ArrayList f33010 = new ArrayList();

    /* renamed from: ﮐ */
    public final ArrayList f33009 = new ArrayList();

    /* renamed from: ﭴ */
    public final Thread.UncaughtExceptionHandler f33005 = Thread.getDefaultUncaughtExceptionHandler();

    public C4490(Context context, C3836d0 c3836d0, C3829b c3829b, boolean z, String str, C4171 c4171) {
        this.f33002 = c4171;
        Thread.setDefaultUncaughtExceptionHandler(new C4614(this));
        this.f33018 = c3829b;
        this.f33008 = context;
        C4510 c4510 = new C4510(context, StringFog.decrypt("bg4QyX4XP3lxUhrcNRE8NHsSEMZiATd5aQ==\n", "Gnxxqht1Xho=\n"), StringFog.decrypt("iAhugL4+jX+eBHOIpnKUbZUGbZSmNsN/\n", "+2cB7dJfoAw=\n"));
        this.f33015 = new C4799(c4510, StringFog.decrypt("wa4BFjtxzb8=\n", "iflEYF4fucw=\n"), StringFog.decrypt("JOPYaIIH\n", "QZW9BvYpE4E=\n"));
        String str2 = f32998;
        String m20871 = c4510.m20871(str2);
        int parseInt = !TextUtils.isEmpty(m20871) ? Integer.parseInt(m20871) + 1 : 1;
        c4510.m20872(str2, "" + parseInt);
        String str3 = f32997;
        String m208712 = c4510.m20871(str3);
        if (TextUtils.isEmpty(m208712)) {
            m208712 = UUID.randomUUID().toString();
            c4510.m20872(str3, m208712);
        }
        String m208713 = ((C4623) AbstractC4622.m20895()).f33582.m20871(C4623.f33559);
        this.f33014 = new C4474(context, c3836d0, parseInt, m208712, !TextUtils.isEmpty(m208713) ? Long.parseLong(m208713) : 0L);
        this.f33016 = new C4592(context);
        this.f33017 = false;
        HandlerThread handlerThread = new HandlerThread(StringFog.decrypt("cFS1wMvKJNZQUKXbweg=\n", "MzXWqK6aVrk=\n"));
        handlerThread.start();
        Handler handler = new Handler(handlerThread.getLooper());
        this.f33013 = handler;
        this.f33006 = new C3871p(parseInt);
        this.f33012 = !z;
        this.f33003 = str;
        synchronized (this) {
            handler.removeCallbacksAndMessages(null);
            handler.postDelayed(new C4689(this), 0);
        }
        m20849();
    }

    /* renamed from: ﾇ */
    public static void m20843(C4490 c4490) {
        synchronized (c4490) {
            c4490.f33011 = false;
        }
    }

    /* renamed from: ﾒ */
    public static void m20844(C4490 c4490) {
        synchronized (c4490) {
            if (c4490.m20852() && !TextUtils.isEmpty(c4490.f33014.f31589.m20493()) && !c4490.m20854()) {
                c4490.m20848();
                AbstractC4050.m20625(f33001, StringFog.decrypt("7zMK1k2zCRTZIAHcUK5OUs45CZJHvA1c2Q==\n", "vFZksiTdbjQ=\n"));
                C4799 c4799 = c4490.f33015;
                int m20828 = c4490.m20855().m20828();
                C4679 c4679 = new C4679(c4490);
                c4799.getClass();
                C4510.m20869().post(new C4856(c4799, m20828, c4679));
            }
        }
    }

    /* renamed from: ﱟ */
    public final void m20846() {
        C4518 c4518 = this.f33007;
        if (c4518 != null) {
            C4535 c4535 = this.f33016.f33489;
            synchronized (c4535) {
                c4535.f33282.remove(c4518);
            }
        }
        this.f33004.m20757();
        this.f33004 = null;
    }

    /* renamed from: ﱡ */
    public final synchronized void m20847() {
        try {
            this.f33017 = false;
            Handler handler = this.f33013;
            if (handler != null) {
                handler.removeCallbacksAndMessages(null);
            }
            C4592 c4592 = this.f33016;
            C4535 c4535 = c4592.f33489;
            c4535.f33284.unregisterReceiver(c4535);
            c4592.f33488 = true;
            m20846();
        } catch (Throwable th) {
            throw th;
        }
    }

    /* renamed from: ﺙ */
    public final synchronized void m20848() {
        this.f33011 = true;
    }

    /* renamed from: ﻏ */
    public final void m20849() {
        C4518 c4518 = new C4518(this);
        this.f33007 = c4518;
        C4535 c4535 = this.f33016.f33489;
        synchronized (c4535) {
            c4535.f33282.add(c4518);
        }
        this.f33004 = new C4382(new C4509(this));
        AbstractC4768.m21015().m21020(new C4507(this));
        AbstractC4622 m20895 = AbstractC4622.m20895();
        C4499 c4499 = new C4499(this);
        C4623 c4623 = (C4623) m20895;
        Handler handler = c4623.f33580;
        if (handler != null) {
            handler.post(new C4676(c4623, c4499));
        }
    }

    /* renamed from: ﻐ */
    public final void m20850() {
        synchronized (this) {
            try {
                Handler handler = this.f33013;
                if (handler != null) {
                    handler.removeCallbacksAndMessages(null);
                }
                m20861(true);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: ﻛ */
    public final void m20851() {
        try {
            this.f33012 = true;
            AbstractC3865n.m20533(new C4607(this));
            m20850();
        } catch (Exception e) {
            AbstractC4831.m21035(f33001, StringFog.decrypt("CzqEQrQttdFuJ5hstn2I0AwplUahf7PKICw=\n", "Tkj2LcYN3L8=\n"), (Throwable) e, false);
        }
    }

    /* renamed from: ｋ */
    public final synchronized boolean m20852() {
        return this.f33017;
    }

    /* renamed from: ﾇ */
    public final synchronized boolean m20854() {
        return this.f33011;
    }

    /* renamed from: ﾇ */
    public final void m20853(JSONObject jSONObject) {
        ArrayList arrayList;
        if (C4869.m21078().m21088()) {
            synchronized (this) {
                arrayList = new ArrayList(this.f33010);
            }
            AbstractC3865n.m20532(new C4617(arrayList, jSONObject));
        }
    }

    /* renamed from: ﾒ */
    public static void m20845(C4490 c4490, ArrayList arrayList, C4685 c4685) {
        JSONObject jSONObject;
        c4490.getClass();
        JSONArray jSONArray = new JSONArray();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            C4487 c4487 = (C4487) it.next();
            synchronized (c4487) {
                jSONObject = c4487.f32994.f34394;
            }
            if (!jSONObject.has(StringFog.decrypt("7Sic\n", "iVzv4rtHm+U=\n"))) {
                try {
                    jSONObject.put(StringFog.decrypt("Kck+\n", "Tb1N9EQ+HBI=\n"), jSONObject.optLong(AbstractC4760.f34159));
                } catch (JSONException unused) {
                }
            }
            if (c4490.f33006.m20559(jSONObject)) {
                c4490.f33015.m21029(c4487.f32994, null);
            }
            jSONArray.put(jSONObject);
        }
        C4474 c4474 = c4490.f33014;
        c4474.f32962.post(new C4475(c4474, c4490.f33016.f33489.m20883(), jSONArray, new C4632(c4490, jSONArray, arrayList, c4685)));
    }

    /* renamed from: ﾒ */
    public final synchronized void m20857(C4148 c4148) {
        this.f33010.add(c4148);
    }

    /* renamed from: ﾒ */
    public final synchronized void m20856(C4105 c4105) {
        this.f33009.add(c4105);
    }

    /* renamed from: ﾒ */
    public final void m20858(String str, JSONObject jSONObject) {
        m20859(str, jSONObject, null, null);
    }

    /* renamed from: ﾒ */
    public final void m20859(String str, JSONObject jSONObject, JSONObject jSONObject2, C4707 c4707) {
        boolean z;
        String str2 = f33001;
        AbstractC4050.m20626(str2, str2, AbstractC4697.m20998("8GGCF61cJlGkZIpDrBIlRuo=\n", "0BbrY8V8Qyk=\n", AbstractC4229.m20707("E5goHx4KposoyiITHgmmmjGPPwJKTQ==\n", "R+pRdnBthv8=\n", new StringBuilder(), str)), jSONObject, true);
        try {
            if (m20855().m20830().contains(str)) {
                AbstractC4050.m20625(str2, StringFog.decrypt("iBiLpcoJMk6vGZil3Bo5RLJXiOzNBHxEpxqav5k=\n", "xnf/hblsXCo=\n") + str + StringFog.decrypt("wsCtRhVKM7KHjOhcDwY1s5CerUxf\n", "4ujIPnYmRtY=\n"));
                return;
            }
            AbstractC4050.m20625(str2, StringFog.decrypt("HQeIUKBEW0ImVYJcoEdbUz8Qn03uVBJCIVWfWKNGQRY=\n", "SXXxOc4jezY=\n") + str);
            C4474 c4474 = this.f33014;
            C4535 c4535 = this.f33016.f33489;
            synchronized (c4535) {
                z = c4535.f33283;
            }
            c4474.m20832(str, jSONObject, jSONObject2, z, new C4598(this, c4707));
        } catch (Exception e) {
            AbstractC4831.m21036(f33001, StringFog.decrypt("26Ux17E+KaK+pCbWp1s2qfCj\n", "ntdDuMMeQMw=\n"), e, false, false, true);
        }
    }

    /* renamed from: ﾒ */
    public final synchronized C4469 m20855() {
        return ((C4623) AbstractC4622.m20895()).f33578;
    }

    /* renamed from: ﾒ */
    public final synchronized void m20861(boolean z) {
        try {
            if (z) {
                this.f33013.removeCallbacksAndMessages(null);
                this.f33013.postDelayed(new C4689(this), 0);
            } else {
                C4799 c4799 = this.f33015;
                C4491 c4491 = new C4491(this);
                c4799.getClass();
                C4510.m20869().post(new C4828(c4799, c4491));
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* renamed from: ﾒ */
    public final void m20860(JSONObject jSONObject) {
        JSONObject jSONObject2;
        C4469 m20855 = m20855();
        C4668 c4668 = m20855.f32992;
        JSONObject jSONObject3 = c4668.f33720;
        String str = c4668.f33722;
        List arrayList = new ArrayList();
        String str2 = AbstractC4666.f33714;
        JSONArray optJSONArray = jSONObject3.optJSONArray(str);
        if (optJSONArray != null) {
            arrayList = AbstractC4666.m20961(optJSONArray);
        }
        synchronized (m20855) {
            jSONObject2 = m20855.f32993;
        }
        String decrypt = StringFog.decrypt("40V8\n", "hTEEnbxkuXo=\n");
        List arrayList2 = new ArrayList();
        JSONArray optJSONArray2 = jSONObject2.optJSONArray(decrypt);
        if (optJSONArray2 != null) {
            arrayList2 = AbstractC4666.m20961(optJSONArray2);
        }
        arrayList.addAll(arrayList2);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            jSONObject.remove((String) it.next());
        }
    }
}
