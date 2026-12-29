package p000;

import android.content.Context;
import android.location.Location;
import android.os.Handler;
import android.os.HandlerThread;
import com.speedchecker.android.sdk.Models.Config.Config;
import com.speedchecker.android.sdk.Models.Passive.PState;
import com.speedchecker.android.sdk.Public.EDebug;
import java.lang.Thread;
import java.util.Collection;
import java.util.HashMap;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: mA2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C12045mA2 implements Pw2 {

    /* renamed from: a */
    public Context f52168a;

    /* renamed from: b */
    public HashMap f52169b;

    /* renamed from: c */
    public HashMap f52170c;

    /* renamed from: d */
    public HashMap f52171d;

    /* renamed from: e */
    public HashMap f52172e;

    /* renamed from: f */
    public HashMap f52173f;

    /* renamed from: g */
    public HashMap f52174g;

    /* renamed from: h */
    public HashMap f52175h;

    /* renamed from: i */
    public HashMap f52176i;

    /* renamed from: j */
    public HashMap f52177j;

    /* renamed from: k */
    public HashMap f52178k;

    /* renamed from: l */
    public Location f52179l;

    /* renamed from: m */
    public HandlerThread f52180m;

    /* renamed from: n */
    public Tz2 f52181n;

    /* renamed from: o */
    public Config f52182o;

    /* renamed from: p */
    public boolean f52183p;

    /* renamed from: q */
    public int f52184q;

    /* renamed from: r */
    public volatile long f52185r;

    @Override // p000.Pw2
    /* renamed from: a */
    public final void mo5775a(JSONObject jSONObject) {
        if (!mo5776a()) {
            EDebug.m27038l("ThroughputModule::getJsonResult: INVALID result");
            return;
        }
        System.currentTimeMillis();
        try {
            if (!jSONObject.has(PState.SUB_PREFIX_STR + this.f52184q)) {
                jSONObject.put(PState.SUB_PREFIX_STR + this.f52184q, new JSONObject());
            }
            JSONObject jSONObject2 = (JSONObject) jSONObject.get(PState.SUB_PREFIX_STR + this.f52184q);
            for (String str : this.f52171d.keySet()) {
                HashMap hashMap = (HashMap) this.f52171d.get(str);
                this.f52169b = hashMap;
                if (!hashMap.isEmpty()) {
                    JSONObject jSONObject3 = new JSONObject();
                    for (Integer num : this.f52169b.keySet()) {
                        jSONObject3.put(String.valueOf(num), this.f52169b.get(num));
                    }
                    if (jSONObject3.length() > 0) {
                        jSONObject2.put("DL_" + str, jSONObject3);
                    }
                }
            }
            for (String str2 : this.f52172e.keySet()) {
                HashMap hashMap2 = (HashMap) this.f52172e.get(str2);
                this.f52170c = hashMap2;
                if (!hashMap2.isEmpty()) {
                    JSONObject jSONObject4 = new JSONObject();
                    for (Integer num2 : this.f52170c.keySet()) {
                        jSONObject4.put(String.valueOf(num2), this.f52170c.get(num2));
                    }
                    if (jSONObject4.length() > 0) {
                        jSONObject2.put("UL_" + str2, jSONObject4);
                    }
                }
            }
            JSONObject jSONObject5 = new JSONObject();
            for (String str3 : this.f52175h.keySet()) {
                HashMap hashMap3 = (HashMap) this.f52175h.get(str3);
                this.f52173f = hashMap3;
                if (!hashMap3.isEmpty()) {
                    JSONObject jSONObject6 = new JSONObject();
                    for (Integer num3 : this.f52173f.keySet()) {
                        jSONObject6.put(String.valueOf(num3), this.f52173f.get(num3));
                    }
                    if (jSONObject6.length() > 0) {
                        jSONObject5.put("DL_" + str3, jSONObject6);
                    }
                }
            }
            for (String str4 : this.f52176i.keySet()) {
                HashMap hashMap4 = (HashMap) this.f52176i.get(str4);
                this.f52174g = hashMap4;
                if (!hashMap4.isEmpty()) {
                    JSONObject jSONObject7 = new JSONObject();
                    for (Integer num4 : this.f52174g.keySet()) {
                        jSONObject7.put(String.valueOf(num4), this.f52174g.get(num4));
                    }
                    if (jSONObject7.length() > 0) {
                        jSONObject5.put("UL_" + str4, jSONObject7);
                    }
                }
            }
            if (jSONObject5.length() > 0) {
                jSONObject2.put("DetailedSamples", jSONObject5);
            }
            JSONObject jSONObject8 = new JSONObject();
            for (String str5 : this.f52177j.keySet()) {
                JSONArray jSONArray = new JSONArray((Collection) this.f52177j.get(str5));
                if (jSONArray.length() > 0) {
                    jSONObject8.put("DL_" + str5, jSONArray);
                }
            }
            for (String str6 : this.f52178k.keySet()) {
                JSONArray jSONArray2 = new JSONArray((Collection) this.f52178k.get(str6));
                if (jSONArray2.length() > 0) {
                    jSONObject8.put("UL_" + str6, jSONArray2);
                }
            }
            if (jSONObject8.length() > 0) {
                jSONObject2.put("DetailedSamplesArrays", jSONObject8);
            }
        } catch (Exception e) {
            EDebug.m27040l(e);
        }
        Tz2.m7207b().m7209d();
        this.f52185r = -1L;
    }

    @Override // p000.Pw2
    /* renamed from: b */
    public final String mo5777b() {
        return "Throughput";
    }

    @Override // p000.Pw2
    /* renamed from: c */
    public final void mo5778c() {
        HandlerThread handlerThread = this.f52180m;
        if (handlerThread != null) {
            handlerThread.quit();
        }
        Tz2.m7207b().m7209d();
        Tz2 m7207b = Tz2.m7207b();
        synchronized (m7207b) {
            m7207b.f15122m = false;
            m7207b.f15120k.clear();
            m7207b.f15121l.clear();
        }
    }

    @Override // p000.Pw2
    /* renamed from: d */
    public final void mo5779d() {
        this.f52169b = new HashMap();
        this.f52170c = new HashMap();
        this.f52171d = new HashMap();
        this.f52172e = new HashMap();
        this.f52173f = new HashMap();
        this.f52174g = new HashMap();
        this.f52175h = new HashMap();
        this.f52176i = new HashMap();
        this.f52184q = 0;
        this.f52177j = new HashMap();
        this.f52178k = new HashMap();
        this.f52185r = -1L;
    }

    @Override // p000.Pw2
    /* renamed from: a */
    public final boolean mo5776a() {
        return ((this.f52171d.isEmpty() && this.f52172e.isEmpty() && this.f52175h.isEmpty() && this.f52176i.isEmpty() && this.f52177j.isEmpty() && this.f52178k.isEmpty()) || this.f52179l == null) ? false : true;
    }

    @Override // p000.Pw2
    /* renamed from: a */
    public final void mo5774a(Location location, PState... pStateArr) {
        if (pStateArr == null) {
            EDebug.m27038l("@ ThroughputModule::start(): pState == null");
            return;
        }
        HandlerThread handlerThread = this.f52180m;
        if (handlerThread == null || handlerThread.getState() == Thread.State.TERMINATED) {
            HandlerThread handlerThread2 = new HandlerThread("Throughput");
            this.f52180m = handlerThread2;
            handlerThread2.start();
        }
        if (location != null) {
            this.f52179l = new Location(location);
        }
        new Handler(this.f52180m.getLooper()).post(new RunnableC11357hy2(this, false, pStateArr, 9));
    }
}
