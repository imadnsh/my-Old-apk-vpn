package p000;

import android.location.Location;
import android.os.Handler;
import android.os.HandlerThread;
import com.speedchecker.android.sdk.Models.Passive.PState;
import com.speedchecker.android.sdk.Public.EDebug;
import java.lang.Thread;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONObject;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class Vz2 implements Pw2 {

    /* renamed from: a */
    public HashMap f16604a;

    /* renamed from: b */
    public volatile long f16605b;

    /* renamed from: c */
    public HandlerThread f16606c;

    @Override // p000.Pw2
    /* renamed from: a */
    public final void mo5775a(JSONObject jSONObject) {
        EDebug.m27038l("PhoneState::getJsonResult()");
        if (!mo5776a()) {
            EDebug.m27038l("PhoneState::getJsonResult: INVALID result");
            return;
        }
        System.currentTimeMillis();
        try {
            for (Integer num : this.f16604a.keySet()) {
                Sz2 sz2 = (Sz2) this.f16604a.get(num);
                if (sz2 != null) {
                    if (!jSONObject.has(PState.SUB_PREFIX_STR + num)) {
                        jSONObject.put(PState.SUB_PREFIX_STR + num, new JSONObject());
                    }
                    JSONObject jSONObject2 = (JSONObject) jSONObject.get(PState.SUB_PREFIX_STR + num);
                    int i = sz2.f14295a;
                    if (i != 0) {
                        jSONObject2.put("state_idle", i);
                    }
                    int i2 = sz2.f14296b;
                    if (i2 != 0) {
                        jSONObject2.put("state_call", i2);
                    }
                    int i3 = sz2.f14297c;
                    if (i3 != 0) {
                        jSONObject2.put("state_session", i3);
                    }
                    int i4 = sz2.f14298d;
                    if (i4 != 0) {
                        jSONObject2.put("state_call_and_session", i4);
                    }
                }
            }
        } catch (Exception e) {
            EDebug.m27040l(e);
        }
        this.f16605b = -1L;
    }

    @Override // p000.Pw2
    /* renamed from: b */
    public final String mo5777b() {
        return "PhoneState";
    }

    @Override // p000.Pw2
    /* renamed from: c */
    public final void mo5778c() {
        HandlerThread handlerThread = this.f16606c;
        if (handlerThread != null) {
            handlerThread.quit();
        }
    }

    @Override // p000.Pw2
    /* renamed from: d */
    public final void mo5779d() {
        this.f16604a.clear();
        this.f16605b = -1L;
    }

    @Override // p000.Pw2
    /* renamed from: a */
    public final boolean mo5776a() {
        HashMap hashMap = this.f16604a;
        Iterator it = hashMap.keySet().iterator();
        while (it.hasNext()) {
            InterfaceC10545cz2 interfaceC10545cz2 = (InterfaceC10545cz2) hashMap.get((Integer) it.next());
            if (interfaceC10545cz2 != null && interfaceC10545cz2.mo3713a()) {
                return true;
            }
        }
        return false;
    }

    @Override // p000.Pw2
    /* renamed from: a */
    public final void mo5774a(Location location, PState... pStateArr) {
        if (pStateArr == null) {
            EDebug.m27038l("@ PhoneState::start(): pState == null");
            return;
        }
        HandlerThread handlerThread = this.f16606c;
        if (handlerThread == null || handlerThread.getState() == Thread.State.TERMINATED) {
            HandlerThread handlerThread2 = new HandlerThread("PhoneState");
            this.f16606c = handlerThread2;
            handlerThread2.start();
        }
        if (location != null) {
            new Location(location);
        }
        new Handler(this.f16606c.getLooper()).post(new RunnableC11357hy2(this, false, pStateArr, 7));
    }
}
