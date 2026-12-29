package com.ironsource.sdk.controller;

import com.ironsource.C3319Be;
import com.ironsource.C3327C4;
import com.ironsource.C3421H8;
import com.ironsource.C3511M8;
import com.ironsource.C3565P8;
import com.ironsource.C3597R5;
import com.ironsource.C5126m4;
import com.ironsource.C5361u5;
import com.ironsource.sdk.utils.IronSourceStorageUtils;
import com.ironsource.sdk.utils.SDKUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.ironsource.sdk.controller.d */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
class C5310d {

    /* renamed from: h */
    static final String f37375h = "controllerSourceData";

    /* renamed from: i */
    private static final String f37376i = "next_";

    /* renamed from: j */
    private static final String f37377j = "fallback_";

    /* renamed from: k */
    private static final String f37378k = "controllerSourceCode";

    /* renamed from: a */
    private long f37379a;

    /* renamed from: b */
    private int f37380b;

    /* renamed from: c */
    private c f37381c;

    /* renamed from: d */
    private d f37382d = d.NONE;

    /* renamed from: e */
    private String f37383e;

    /* renamed from: f */
    private String f37384f;

    /* renamed from: g */
    private C5361u5 f37385g;

    /* renamed from: com.ironsource.sdk.controller.d$a */
    public class a extends JSONObject {
        public a() throws JSONException {
            putOpt(C5126m4.a.f35769j, Integer.valueOf(C5310d.this.f37380b));
            putOpt(C5310d.f37378k, Integer.valueOf(C5310d.this.f37382d.m23799b()));
        }
    }

    /* renamed from: com.ironsource.sdk.controller.d$b */
    public static /* synthetic */ class b {

        /* renamed from: a */
        static final /* synthetic */ int[] f37387a;

        static {
            int[] iArr = new int[c.values().length];
            f37387a = iArr;
            try {
                iArr[c.FETCH_FROM_SERVER_NO_FALLBACK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f37387a[c.FETCH_FROM_SERVER_WITH_LOCAL_FALLBACK.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f37387a[c.FETCH_FOR_NEXT_SESSION_LOAD_FROM_LOCAL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* renamed from: com.ironsource.sdk.controller.d$c */
    public enum c {
        FETCH_FROM_SERVER_NO_FALLBACK,
        FETCH_FROM_SERVER_WITH_LOCAL_FALLBACK,
        FETCH_FOR_NEXT_SESSION_LOAD_FROM_LOCAL
    }

    /* renamed from: com.ironsource.sdk.controller.d$d */
    public enum d {
        NONE(0),
        PREPARED_CONTROLLER_LOADED(1),
        CONTROLLER_FROM_SERVER(2),
        MISSING_PREPARED_CONTROLLER_LOAD_LAST_USED_CONTROLLER(3),
        FAILED_RENAME_PREPARED_CONTROLLER_LOAD_LAST_USED_CONTROLLER(4),
        FALLBACK_CONTROLLER_RECOVERY(5);


        /* renamed from: a */
        private int f37399a;

        d(int i) {
            this.f37399a = i;
        }

        /* renamed from: b */
        public int m23799b() {
            return this.f37399a;
        }
    }

    public C5310d(JSONObject jSONObject, String str, String str2, C5361u5 c5361u5) {
        int optInt = jSONObject.optInt(C5126m4.a.f35769j, -1);
        this.f37380b = optInt;
        this.f37381c = m23777a(optInt);
        this.f37383e = str;
        this.f37384f = str2;
        this.f37385g = c5361u5;
    }

    /* renamed from: c */
    private void m23783c() {
        try {
            C3565P8 m23794g = m23794g();
            if (m23794g.exists()) {
                C3565P8 m23786h = m23786h();
                if (m23786h.exists()) {
                    m23786h.delete();
                }
                IronSourceStorageUtils.renameFile(m23794g.getPath(), m23786h.getPath());
            }
        } catch (Exception e) {
            C3327C4.m17884d().m17887a(e);
        }
    }

    /* renamed from: d */
    private void m23784d() {
        IronSourceStorageUtils.deleteFile(m23786h());
    }

    /* renamed from: e */
    private void m23785e() {
        IronSourceStorageUtils.deleteFile(m23794g());
    }

    /* renamed from: h */
    private C3565P8 m23786h() {
        return new C3565P8(this.f37383e, "fallback_mobileController.html");
    }

    /* renamed from: i */
    private C3565P8 m23787i() {
        return new C3565P8(this.f37383e, "next_mobileController.html");
    }

    /* renamed from: j */
    private boolean m23788j() {
        return m23786h().exists();
    }

    /* renamed from: l */
    private void m23789l() {
        C3421H8 m18526a = new C3421H8().m18526a(C3597R5.f29703y, Integer.valueOf(this.f37380b));
        if (this.f37379a > 0) {
            m18526a.m18526a(C3597R5.f29658B, Long.valueOf(System.currentTimeMillis() - this.f37379a));
        }
        C3511M8.m19033a(C3319Be.f28180x, m18526a.m18527a());
    }

    /* renamed from: f */
    public JSONObject m23793f() throws JSONException {
        return SafeIronSourceControllerBridge.com_ironsource_sdk_controller_d$a_jsonObjectInit(this);
    }

    /* renamed from: g */
    public C3565P8 m23794g() {
        return new C3565P8(this.f37383e, C5126m4.f35740f);
    }

    /* renamed from: k */
    public boolean m23795k() {
        int i = b.f37387a[this.f37381c.ordinal()];
        if (i == 1) {
            m23785e();
            m23778a(new C3565P8(this.f37383e, SDKUtils.getFileName(this.f37384f)));
            return false;
        }
        if (i == 2) {
            m23783c();
            m23778a(new C3565P8(this.f37383e, SDKUtils.getFileName(this.f37384f)));
            return false;
        }
        if (i == 3) {
            try {
                C3565P8 m23794g = m23794g();
                C3565P8 m23787i = m23787i();
                if (!m23787i.exists() && !m23794g.exists()) {
                    m23778a(new C3565P8(this.f37383e, SDKUtils.getFileName(this.f37384f)));
                    return false;
                }
                if (!m23787i.exists() && m23794g.exists()) {
                    d dVar = d.MISSING_PREPARED_CONTROLLER_LOAD_LAST_USED_CONTROLLER;
                    this.f37382d = dVar;
                    m23779a(dVar);
                    m23778a(new C3565P8(this.f37383e, m23787i.getName()));
                    return true;
                }
                m23783c();
                if (m23782b()) {
                    d dVar2 = d.PREPARED_CONTROLLER_LOADED;
                    this.f37382d = dVar2;
                    m23779a(dVar2);
                    m23784d();
                    m23778a(new C3565P8(this.f37383e, m23787i.getName()));
                    return true;
                }
                if (!m23780a()) {
                    m23778a(new C3565P8(this.f37383e, SDKUtils.getFileName(this.f37384f)));
                    return false;
                }
                d dVar3 = d.FAILED_RENAME_PREPARED_CONTROLLER_LOAD_LAST_USED_CONTROLLER;
                this.f37382d = dVar3;
                m23779a(dVar3);
                m23778a(new C3565P8(this.f37383e, m23787i.getName()));
                return true;
            } catch (Exception e) {
                C3327C4.m17884d().m17887a(e);
            }
        }
        return false;
    }

    /* renamed from: m */
    public boolean m23796m() {
        return this.f37382d != d.NONE;
    }

    /* renamed from: a */
    private c m23777a(int i) {
        return i != 1 ? i != 2 ? c.FETCH_FROM_SERVER_NO_FALLBACK : c.FETCH_FOR_NEXT_SESSION_LOAD_FROM_LOCAL : c.FETCH_FROM_SERVER_WITH_LOCAL_FALLBACK;
    }

    /* renamed from: b */
    private boolean m23782b() throws Exception {
        return IronSourceStorageUtils.renameFile(m23787i().getPath(), m23794g().getPath());
    }

    /* renamed from: a */
    public void m23791a(Runnable runnable) {
        if (m23796m()) {
            return;
        }
        if (this.f37381c == c.FETCH_FROM_SERVER_WITH_LOCAL_FALLBACK) {
            m23784d();
        }
        d dVar = d.CONTROLLER_FROM_SERVER;
        this.f37382d = dVar;
        m23779a(dVar);
        runnable.run();
    }

    /* renamed from: a */
    public void m23792a(Runnable runnable, Runnable runnable2) {
        if (m23796m()) {
            return;
        }
        if (this.f37381c == c.FETCH_FROM_SERVER_WITH_LOCAL_FALLBACK && m23780a()) {
            d dVar = d.FALLBACK_CONTROLLER_RECOVERY;
            this.f37382d = dVar;
            m23779a(dVar);
            runnable.run();
            return;
        }
        m23789l();
        runnable2.run();
    }

    /* renamed from: a */
    private void m23778a(C3565P8 c3565p8) {
        if (this.f37385g.m24351c()) {
            return;
        }
        this.f37385g.mo19233a(c3565p8, this.f37384f);
    }

    /* renamed from: a */
    public void m23790a(C3421H8 c3421h8) {
        c3421h8.m18526a(C3597R5.f29703y, Integer.valueOf(this.f37380b));
        C3511M8.m19033a(C3319Be.f28178v, c3421h8.m18527a());
        this.f37379a = System.currentTimeMillis();
    }

    /* renamed from: a */
    private void m23779a(d dVar) {
        C3421H8 m18526a = new C3421H8().m18526a(C3597R5.f29703y, Integer.valueOf(this.f37380b)).m18526a(C3597R5.f29704z, Integer.valueOf(dVar.m23799b()));
        if (this.f37379a > 0) {
            m18526a.m18526a(C3597R5.f29658B, Long.valueOf(System.currentTimeMillis() - this.f37379a));
        }
        C3511M8.m19033a(C3319Be.f28179w, m18526a.m18527a());
    }

    /* renamed from: a */
    private boolean m23780a() {
        try {
            if (m23788j()) {
                return IronSourceStorageUtils.renameFile(m23786h().getPath(), m23794g().getPath());
            }
            return false;
        } catch (Exception e) {
            C3327C4.m17884d().m17887a(e);
            return false;
        }
    }
}
