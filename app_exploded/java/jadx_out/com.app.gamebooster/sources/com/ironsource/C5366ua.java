package com.ironsource;

import android.text.TextUtils;
import android.util.Pair;
import com.adapty.internal.crossplatform.AdaptyUIActionTypeAdapterFactory;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceLogger;
import com.ironsource.mediationsdk.logger.IronSourceLoggerManager;
import com.safedk.android.internal.partials.IronSourceNetworkBridge;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;
import p000.AbstractC0804Lz;
import p000.AbstractC8323vk;
import p000.AbstractC9327Mm1;
import p000.GD0;

/* renamed from: com.ironsource.ua */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public class C5366ua {

    /* renamed from: m */
    public static final String f37982m = "age";

    /* renamed from: n */
    public static final String f37983n = "gen";

    /* renamed from: o */
    public static final String f37984o = "lvl";

    /* renamed from: p */
    public static final String f37985p = "pay";

    /* renamed from: q */
    public static final String f37986q = "iapt";

    /* renamed from: r */
    public static final String f37987r = "ucd";

    /* renamed from: s */
    private static final String f37988s = "segName";

    /* renamed from: a */
    private String f37989a;

    /* renamed from: g */
    private String f37995g;

    /* renamed from: b */
    private int f37990b = 999999;

    /* renamed from: c */
    private double f37991c = 999999.99d;

    /* renamed from: d */
    private final String f37992d = AdaptyUIActionTypeAdapterFactory.TYPE_CUSTOM;

    /* renamed from: e */
    private final int f37993e = 5;

    /* renamed from: f */
    private int f37994f = -1;

    /* renamed from: h */
    private int f37996h = -1;

    /* renamed from: i */
    private AtomicBoolean f37997i = null;

    /* renamed from: j */
    private double f37998j = -1.0d;

    /* renamed from: k */
    private long f37999k = 0;

    /* renamed from: l */
    private ArrayList<Pair<String, String>> f38000l = new ArrayList<>();

    @Deprecated
    /* renamed from: a */
    public int m24378a() {
        return this.f37994f;
    }

    @Deprecated
    /* renamed from: b */
    public String m24385b() {
        return this.f37995g;
    }

    /* renamed from: c */
    public double m24386c() {
        return this.f37998j;
    }

    /* renamed from: d */
    public AtomicBoolean m24387d() {
        return this.f37997i;
    }

    /* renamed from: e */
    public int m24388e() {
        return this.f37996h;
    }

    /* renamed from: f */
    public ArrayList<Pair<String, String>> m24389f() {
        ArrayList<Pair<String, String>> arrayList = new ArrayList<>();
        if (this.f37994f != -1) {
            arrayList.add(new Pair<>(f37982m, AbstractC0804Lz.m4590g(this.f37994f, "", new StringBuilder())));
        }
        if (!TextUtils.isEmpty(this.f37995g)) {
            arrayList.add(new Pair<>(f37983n, this.f37995g));
        }
        if (this.f37996h != -1) {
            arrayList.add(new Pair<>("lvl", AbstractC0804Lz.m4590g(this.f37996h, "", new StringBuilder())));
        }
        if (this.f37997i != null) {
            arrayList.add(new Pair<>(f37985p, this.f37997i + ""));
        }
        if (this.f37998j != -1.0d) {
            arrayList.add(new Pair<>(f37986q, this.f37998j + ""));
        }
        if (this.f37999k != 0) {
            arrayList.add(new Pair<>(f37987r, GD0.m2527i(this.f37999k, "", new StringBuilder())));
        }
        if (!TextUtils.isEmpty(this.f37989a)) {
            arrayList.add(new Pair<>(f37988s, this.f37989a));
        }
        arrayList.addAll(this.f38000l);
        return arrayList;
    }

    /* renamed from: g */
    public String m24390g() {
        return this.f37989a;
    }

    /* renamed from: h */
    public long m24391h() {
        return this.f37999k;
    }

    /* renamed from: i */
    public JSONObject m24392i() {
        JSONObject jsonObjectInit = IronSourceNetworkBridge.jsonObjectInit();
        Iterator<Pair<String, String>> it = m24389f().iterator();
        while (it.hasNext()) {
            Pair<String, String> next = it.next();
            try {
                jsonObjectInit.put((String) next.first, next.second);
            } catch (JSONException e) {
                C3327C4.m17884d().m17887a(e);
                IronLog.INTERNAL.error("exception " + e.getMessage());
            }
        }
        return jsonObjectInit;
    }

    /* renamed from: b */
    private boolean m24377b(String str) {
        if (str == null) {
            return false;
        }
        return str.matches("^[a-zA-Z0-9]*$");
    }

    /* renamed from: a */
    public void m24380a(int i) {
        if (i > 0 && i < this.f37990b) {
            this.f37996h = i;
            return;
        }
        IronSourceLoggerManager logger = IronSourceLoggerManager.getLogger();
        IronSourceLogger.IronSourceTag ironSourceTag = IronSourceLogger.IronSourceTag.INTERNAL;
        StringBuilder m4814u = AbstractC9327Mm1.m4814u(i, "setLevel( ", " ) level must be between 1-");
        m4814u.append(this.f37990b);
        logger.log(ironSourceTag, m4814u.toString(), 2);
    }

    /* renamed from: a */
    public void m24384a(boolean z) {
        if (this.f37997i == null) {
            this.f37997i = new AtomicBoolean();
        }
        this.f37997i.set(z);
    }

    /* renamed from: a */
    public void m24379a(double d) {
        if (d > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE && d < this.f37991c) {
            this.f37998j = Math.floor(d * 100.0d) / 100.0d;
            return;
        }
        IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.INTERNAL, "setIAPTotal( " + d + " ) iapt must be between 0-" + this.f37991c, 2);
    }

    /* renamed from: a */
    public void m24381a(long j) {
        if (j > 0) {
            this.f37999k = j;
        } else {
            IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.INTERNAL, AbstractC9327Mm1.m4806m(j, "setUserCreationDate( ", " ) is an invalid timestamp"), 2);
        }
    }

    /* renamed from: a */
    public void m24382a(String str) {
        if (m24377b(str) && m24376a(str, 1, 32)) {
            this.f37989a = str;
        } else {
            IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.INTERNAL, AbstractC8323vk.m35203n("setSegmentName( ", str, " ) segment name must be alphanumeric and 1-32 in length"), 2);
        }
    }

    /* renamed from: a */
    public void m24383a(String str, String str2) {
        try {
            if (m24377b(str) && m24377b(str2) && m24376a(str, 1, 32) && m24376a(str2, 1, 32)) {
                String str3 = "custom_" + str;
                if (this.f38000l.size() >= 5) {
                    this.f38000l.remove(0);
                }
                this.f38000l.add(new Pair<>(str3, str2));
                return;
            }
            IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.INTERNAL, "setCustom( " + str + " , " + str2 + " ) key and value must be alphanumeric and 1-32 in length", 2);
        } catch (Exception e) {
            C3327C4.m17884d().m17887a(e);
            IronLog.INTERNAL.error(e.toString());
        }
    }

    /* renamed from: a */
    private boolean m24376a(String str, int i, int i2) {
        return str != null && str.length() >= i && str.length() <= i2;
    }
}
