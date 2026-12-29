package p000;

import android.location.Location;
import android.os.Handler;
import android.os.HandlerThread;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.speedchecker.android.sdk.Models.Passive.PState;
import com.speedchecker.android.sdk.Models.Probe.Ping;
import com.speedchecker.android.sdk.Public.EDebug;
import com.speedchecker.android.sdk.Public.PingResult;
import com.unity3d.services.UnityAdsConstants;
import java.lang.Thread;
import org.json.JSONObject;

/* renamed from: wy2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C13805wy2 implements Pw2 {

    /* renamed from: a */
    public volatile long f60048a;

    /* renamed from: b */
    public PingResult f60049b;

    /* renamed from: c */
    public Ping f60050c;

    /* renamed from: d */
    public HandlerThread f60051d;

    /* renamed from: e */
    public Integer f60052e;

    /* renamed from: f */
    public Long f60053f;

    /* renamed from: g */
    public String f60054g;

    /* renamed from: h */
    public Long f60055h;

    @Override // p000.Pw2
    /* renamed from: a */
    public final void mo5775a(JSONObject jSONObject) {
        if (mo5776a()) {
            System.currentTimeMillis();
            try {
                jSONObject.put("PingSamples", this.f60049b.array);
                jSONObject.put("Ping", this.f60049b.min);
                jSONObject.put("Jitter", Sw2.m6838c(this.f60049b.array));
                jSONObject.put("Domain", this.f60054g);
                jSONObject.put("PacketDiscard", this.f60049b.getPacketDiscard());
                jSONObject.put("OutOfOrderCount", this.f60049b.packetsOutOfOrder);
                jSONObject.put("PacketLoss", this.f60049b.getPacketLoss());
                Ping ping = this.f60050c;
                if (ping != null) {
                    double d = ping.MinPing;
                    if (d > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                        float f = this.f60049b.min;
                        if (f > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                            double d2 = f;
                            if (d > d2) {
                                jSONObject.put("PingBandwidth", (1.6384E8d / Math.max(d - d2, 1.0d)) / 1000000.0d);
                                jSONObject.put("PingSamplesLarge", this.f60050c.PingTimes);
                            }
                        }
                    }
                }
                Long l = this.f60055h;
                if (l != null) {
                    jSONObject.put("TTFB", l);
                }
            } catch (Exception e) {
                EDebug.m27040l(e);
            }
            this.f60049b = null;
            this.f60050c = null;
            this.f60055h = null;
        }
    }

    @Override // p000.Pw2
    /* renamed from: b */
    public final String mo5777b() {
        return "ICMPPingBlock";
    }

    @Override // p000.Pw2
    /* renamed from: c */
    public final void mo5778c() {
        HandlerThread handlerThread = this.f60051d;
        if (handlerThread != null) {
            handlerThread.quit();
        }
    }

    @Override // p000.Pw2
    /* renamed from: d */
    public final void mo5779d() {
        if (System.currentTimeMillis() - this.f60048a > this.f60053f.longValue()) {
            this.f60048a = -1L;
        }
    }

    @Override // p000.Pw2
    /* renamed from: a */
    public final boolean mo5776a() {
        PingResult pingResult = this.f60049b;
        if (pingResult == null) {
            return false;
        }
        float f = pingResult.min;
        return f > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT && f < 10000.0f && pingResult.packetsReceived <= pingResult.packetsTransmitted;
    }

    @Override // p000.Pw2
    /* renamed from: a */
    public final void mo5774a(Location location, PState... pStateArr) {
        if (this.f60048a > 0) {
            return;
        }
        HandlerThread handlerThread = this.f60051d;
        if (handlerThread == null || handlerThread.getState() == Thread.State.TERMINATED) {
            HandlerThread handlerThread2 = new HandlerThread("ICMPPingBlock");
            this.f60051d = handlerThread2;
            handlerThread2.start();
        }
        if (location != null) {
            new Location(location);
        }
        try {
            new Handler(this.f60051d.getLooper()).post(new Zn2(this, 14));
        } catch (Exception unused) {
        }
    }
}
