package p000;

import android.content.Context;
import android.location.Location;
import android.os.Handler;
import android.os.HandlerThread;
import com.speedchecker.android.sdk.Models.Passive.PState;
import com.speedchecker.android.sdk.Public.EDebug;
import java.lang.Thread;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONObject;

/* renamed from: xA2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C13841xA2 implements Pw2 {

    /* renamed from: f */
    public static final HashMap f60199f = new HashMap();

    /* renamed from: c */
    public final Context f60202c;

    /* renamed from: d */
    public HandlerThread f60203d;

    /* renamed from: a */
    public volatile long f60200a = -1;

    /* renamed from: b */
    public Location f60201b = null;

    /* renamed from: e */
    public final HashMap f60204e = new HashMap();

    public C13841xA2(Context context) {
        this.f60202c = context.getApplicationContext();
        mo5779d();
    }

    @Override // p000.Pw2
    /* renamed from: a */
    public final void mo5775a(JSONObject jSONObject) {
        EDebug.m27038l("VoiceTrafficAndQualityModule::getJsonResult()");
        if (!mo5776a()) {
            EDebug.m27038l("VoiceTrafficAndQualityModule::getJsonResult: INVALID result");
            return;
        }
        System.currentTimeMillis();
        try {
            for (Integer num : this.f60204e.keySet()) {
                C13352uA2 c13352uA2 = (C13352uA2) this.f60204e.get(num);
                if (c13352uA2 != null) {
                    if (!jSONObject.has(PState.SUB_PREFIX_STR + num)) {
                        jSONObject.put(PState.SUB_PREFIX_STR + num, new JSONObject());
                    }
                    JSONObject jSONObject2 = (JSONObject) jSONObject.get(PState.SUB_PREFIX_STR + num);
                    int i = c13352uA2.f58240a;
                    if (i != 0) {
                        jSONObject2.put("MTC_Num", i);
                    }
                    int i2 = c13352uA2.f58241b;
                    if (i2 != 0) {
                        jSONObject2.put("MOC_Num", i2);
                    }
                    int i3 = c13352uA2.f58242c;
                    if (i3 != 0) {
                        jSONObject2.put("MTC_Dur", i3);
                    }
                    int i4 = c13352uA2.f58243d;
                    if (i4 != 0) {
                        jSONObject2.put("MOC_Dur", i4);
                    }
                    int i5 = c13352uA2.f58244e;
                    if (i5 != 0) {
                        jSONObject2.put("Camped_lte_tot", i5);
                    }
                    int i6 = c13352uA2.f58245f;
                    if (i6 != 0) {
                        jSONObject2.put("CDr_Num_gsm", i6);
                    }
                    int i7 = c13352uA2.f58246g;
                    if (i7 != 0) {
                        jSONObject2.put("CDr_Num_3g", i7);
                    }
                    int i8 = c13352uA2.f58247h;
                    if (i8 != 0) {
                        jSONObject2.put("CDr_Num_lte", i8);
                    }
                    int i9 = c13352uA2.f58248i;
                    if (i9 != 0) {
                        jSONObject2.put("BadMos_Num_gsm", i9);
                    }
                    int i10 = c13352uA2.f58249j;
                    if (i10 != 0) {
                        jSONObject2.put("BadMos_Num_3g", i10);
                    }
                    int i11 = c13352uA2.f58250k;
                    if (i11 != 0) {
                        jSONObject2.put("BadMos_Num_Lte", i11);
                    }
                    int i12 = c13352uA2.f58251l;
                    if (i12 != 0) {
                        jSONObject2.put("OffhookCounter", i12);
                    }
                }
            }
        } catch (Exception e) {
            EDebug.m27040l(e);
        }
        this.f60200a = -1L;
    }

    @Override // p000.Pw2
    /* renamed from: b */
    public final String mo5777b() {
        return "VoiceTrafficAndQuality";
    }

    @Override // p000.Pw2
    /* renamed from: c */
    public final void mo5778c() {
        HandlerThread handlerThread = this.f60203d;
        if (handlerThread != null) {
            handlerThread.quit();
        }
    }

    @Override // p000.Pw2
    /* renamed from: d */
    public final void mo5779d() {
        this.f60200a = -1L;
        this.f60204e.clear();
    }

    @Override // p000.Pw2
    /* renamed from: a */
    public final boolean mo5776a() {
        HashMap hashMap = this.f60204e;
        Iterator it = hashMap.keySet().iterator();
        while (it.hasNext()) {
            InterfaceC10545cz2 interfaceC10545cz2 = (InterfaceC10545cz2) hashMap.get((Integer) it.next());
            if (interfaceC10545cz2 != null && interfaceC10545cz2.mo3713a()) {
                return this.f60201b != null;
            }
        }
        return false;
    }

    @Override // p000.Pw2
    /* renamed from: a */
    public final void mo5774a(Location location, PState... pStateArr) {
        if (pStateArr == null) {
            EDebug.m27038l("@ VoiceTrafficAndQualityModule::start(): pState == null");
            return;
        }
        HandlerThread handlerThread = this.f60203d;
        if (handlerThread == null || handlerThread.getState() == Thread.State.TERMINATED) {
            HandlerThread handlerThread2 = new HandlerThread("VoiceTrafficAndQuality");
            this.f60203d = handlerThread2;
            handlerThread2.start();
        }
        if (location != null) {
            this.f60201b = new Location(location);
        }
        new Handler(this.f60203d.getLooper()).post(new RunnableC11357hy2(this, false, pStateArr, 10));
    }
}
