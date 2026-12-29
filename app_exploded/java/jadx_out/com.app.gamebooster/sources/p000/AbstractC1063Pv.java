package p000;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: Pv */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public abstract class AbstractC1063Pv {

    /* renamed from: a */
    public final C12161mv0 f12037a;

    /* renamed from: b */
    public EnumC12653pv0 f12038b;

    /* renamed from: c */
    public JSONArray f12039c;

    /* renamed from: d */
    public String f12040d;

    public AbstractC1063Pv(C12161mv0 c12161mv0, InterfaceC11817kp0 interfaceC11817kp0) {
        AbstractC10379bz0.m10865q(c12161mv0, "dataRepository");
        AbstractC10379bz0.m10865q(interfaceC11817kp0, "timeProvider");
        this.f12037a = c12161mv0;
    }

    /* renamed from: a */
    public abstract void mo5756a();

    /* renamed from: b */
    public abstract int mo5757b();

    /* renamed from: c */
    public abstract EnumC11672jv0 mo5758c();

    /* renamed from: d */
    public final C11509iv0 m5759d() {
        C7875pD c7875pD = this.f12037a.f52823b;
        EnumC11672jv0 mo5758c = mo5758c();
        EnumC12653pv0 enumC12653pv0 = EnumC12653pv0.DISABLED;
        C11509iv0 c11509iv0 = new C11509iv0(mo5758c, enumC12653pv0, null);
        if (this.f12038b == null) {
            mo5765j();
        }
        EnumC12653pv0 enumC12653pv02 = this.f12038b;
        if (enumC12653pv02 != null) {
            enumC12653pv0 = enumC12653pv02;
        }
        enumC12653pv0.getClass();
        EnumC12653pv0 enumC12653pv03 = EnumC12653pv0.DIRECT;
        if (enumC12653pv0 != enumC12653pv03) {
            EnumC12653pv0 enumC12653pv04 = EnumC12653pv0.INDIRECT;
            if (enumC12653pv0 == enumC12653pv04) {
                if (((C7791oD) c7875pD.m32482a()).getInfluenceParams().isIndirectEnabled()) {
                    c11509iv0.f49636c = this.f12039c;
                    AbstractC10379bz0.m10865q(enumC12653pv04, "<set-?>");
                    c11509iv0.f49634a = enumC12653pv04;
                    return c11509iv0;
                }
            } else if (((C7791oD) c7875pD.m32482a()).getInfluenceParams().isUnattributedEnabled()) {
                EnumC12653pv0 enumC12653pv05 = EnumC12653pv0.UNATTRIBUTED;
                AbstractC10379bz0.m10865q(enumC12653pv05, "<set-?>");
                c11509iv0.f49634a = enumC12653pv05;
            }
        } else if (((C7791oD) c7875pD.m32482a()).getInfluenceParams().isDirectEnabled()) {
            c11509iv0.f49636c = new JSONArray().put(this.f12040d);
            AbstractC10379bz0.m10865q(enumC12653pv03, "<set-?>");
            c11509iv0.f49634a = enumC12653pv03;
            return c11509iv0;
        }
        return c11509iv0;
    }

    /* renamed from: e */
    public abstract String mo5760e();

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !getClass().equals(obj.getClass())) {
            return false;
        }
        AbstractC1063Pv abstractC1063Pv = (AbstractC1063Pv) obj;
        return this.f12038b == abstractC1063Pv.f12038b && abstractC1063Pv.mo5760e().equals(mo5760e());
    }

    /* renamed from: f */
    public abstract int mo5761f();

    /* renamed from: g */
    public abstract JSONArray mo5762g();

    /* renamed from: h */
    public abstract JSONArray mo5763h(String str);

    public final int hashCode() {
        EnumC12653pv0 enumC12653pv0 = this.f12038b;
        return mo5760e().hashCode() + ((enumC12653pv0 != null ? enumC12653pv0.hashCode() : 0) * 31);
    }

    /* renamed from: i */
    public final JSONArray m5764i() {
        JSONArray jSONArray = new JSONArray();
        try {
            JSONArray mo5762g = mo5762g();
            PS0.m5634a("ChannelTracker.getLastReceivedIds: lastChannelObjectReceived: " + mo5762g, null);
            long mo5761f = ((long) (mo5761f() * 60)) * 1000;
            long currentTimeMillis = System.currentTimeMillis();
            int length = mo5762g.length();
            for (int i = 0; i < length; i++) {
                JSONObject jSONObject = mo5762g.getJSONObject(i);
                if (currentTimeMillis - jSONObject.getLong("time") <= mo5761f) {
                    jSONArray.put(jSONObject.getString(mo5760e()));
                }
            }
            return jSONArray;
        } catch (JSONException e) {
            PS0.m5635b("ChannelTracker.getLastReceivedIds: Generating tracker getLastReceivedIds JSONObject ", e);
            return jSONArray;
        }
    }

    /* renamed from: j */
    public abstract void mo5765j();

    /* renamed from: k */
    public final void m5766k() {
        this.f12040d = null;
        JSONArray m5764i = m5764i();
        this.f12039c = m5764i;
        this.f12038b = m5764i.length() > 0 ? EnumC12653pv0.INDIRECT : EnumC12653pv0.UNATTRIBUTED;
        mo5756a();
        PS0.m5634a("ChannelTracker.resetAndInitInfluence: " + mo5760e() + " finish with influenceType: " + this.f12038b, null);
    }

    /* renamed from: l */
    public abstract void mo5767l(JSONArray jSONArray);

    /* renamed from: m */
    public final void m5768m(String str) {
        StringBuilder m4597n = AbstractC0804Lz.m4597n("ChannelTracker.saveLastId(id: ", str, "): idTag=");
        m4597n.append(mo5760e());
        PS0.m5634a(m4597n.toString(), null);
        if (str == null || str.length() == 0) {
            return;
        }
        JSONArray mo5763h = mo5763h(str);
        PS0.m5634a("ChannelTracker.saveLastId: for " + mo5760e() + " saveLastId with lastChannelObjectsReceived: " + mo5763h, null);
        try {
            mo5763h.put(new JSONObject().put(mo5760e(), str).put("time", System.currentTimeMillis()));
            if (mo5763h.length() > mo5757b()) {
                JSONArray jSONArray = new JSONArray();
                int length = mo5763h.length();
                for (int length2 = mo5763h.length() - mo5757b(); length2 < length; length2++) {
                    try {
                        jSONArray.put(mo5763h.get(length2));
                    } catch (JSONException e) {
                        PS0.m5635b("ChannelTracker.saveLastId: Generating tracker lastChannelObjectsReceived get JSONObject ", e);
                    }
                }
                mo5763h = jSONArray;
            }
            PS0.m5634a("ChannelTracker.saveLastId: for " + mo5760e() + " with channelObjectToSave: " + mo5763h, null);
            mo5767l(mo5763h);
        } catch (JSONException e2) {
            PS0.m5635b("ChannelTracker.saveLastId: Generating tracker newInfluenceId JSONObject ", e2);
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ChannelTracker{tag=");
        sb.append(mo5760e());
        sb.append(", influenceType=");
        sb.append(this.f12038b);
        sb.append(", indirectIds=");
        sb.append(this.f12039c);
        sb.append(", directId=");
        return GD0.m2531m(sb, this.f12040d, '}');
    }
}
