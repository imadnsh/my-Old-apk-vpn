package com.ironsource.adqualitysdk.sdk.p016i;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.SystemClock;
import android.text.TextUtils;
import com.ironsource.adqualitysdk.sdk.StringFog;
import java.util.Calendar;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ᖽ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C4474 extends C4049 {

    /* renamed from: ﮐ */
    public static final String f32961 = StringFog.decrypt("NB282PzXJusGNqvR69cI7RsWr9XxzD0=\n", "dXPdtIWjT4g=\n");

    /* renamed from: ﱟ */
    public final Handler f32962;

    /* renamed from: ﱡ */
    public int f32963;

    /* renamed from: ﺙ */
    public int f32964;

    /* renamed from: ﻏ */
    public final int f32965;

    /* renamed from: ﻐ */
    public final String f32966;

    public C4474(Context context, C3836d0 c3836d0, int i, String str, long j) {
        super(context, c3836d0, j);
        this.f32965 = i;
        this.f32964 = 0;
        this.f32963 = 1;
        this.f32966 = str;
        HandlerThread handlerThread = new HandlerThread(StringFog.decrypt("qGvnRi82OXSaQPBPODYXcodg9EsiLSI=\n", "6QWGKlZCUBc=\n"));
        handlerThread.start();
        this.f32962 = new Handler(handlerThread.getLooper());
    }

    /* renamed from: ﾒ */
    public final synchronized void m20832(String str, JSONObject jSONObject, JSONObject jSONObject2, boolean z, C4598 c4598) {
        try {
            try {
                this.f32962.post(new C4478(this, str, jSONObject, jSONObject2, z, c4598));
            } catch (Throwable th) {
                th = th;
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            throw th;
        }
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.C4049
    /* renamed from: ﾒ */
    public final JSONObject mo20616(JSONObject jSONObject, boolean z, boolean z2, boolean z3) {
        long timeInMillis;
        long elapsedRealtime;
        synchronized (this) {
            String str = AbstractC3929.f31263;
            timeInMillis = Calendar.getInstance().getTimeInMillis();
            elapsedRealtime = SystemClock.elapsedRealtime();
        }
        JSONObject mo20616 = super.mo20616(jSONObject, z, z2, z3);
        try {
            String str2 = AbstractC4760.f34159;
            long optLong = mo20616.optLong(str2);
            mo20616.remove(str2);
            if (optLong != 0) {
                long j = elapsedRealtime - (timeInMillis - optLong);
                mo20616.put(StringFog.decrypt("g8Z/\n", "8LIM05ojz3E=\n"), timeInMillis);
                mo20616.put(StringFog.decrypt("wu8O\n", "sZp6OPVyTSY=\n"), elapsedRealtime);
                timeInMillis = optLong;
                elapsedRealtime = j;
            }
            mo20616.put(StringFog.decrypt("ui0f\n", "3llsA1D7C5c=\n"), timeInMillis);
            mo20616.put(StringFog.decrypt("fd8=\n", "CKu3pFThgcg=\n"), elapsedRealtime);
            mo20616.put(StringFog.decrypt("vP0I/A==\n", "z4hhmEV0dY4=\n"), this.f32966);
            mo20616.put(StringFog.decrypt("c2mi\n", "AADGnaNlRmk=\n"), this.f32965);
            String decrypt = StringFog.decrypt("/Xr4\n", "jhSVIDM4qL0=\n");
            int i = this.f32964;
            if (i == 0) {
                i = 1;
            }
            mo20616.put(decrypt, i);
            if (AbstractC4622.m20895().mo20896()) {
                mo20616.put(StringFog.decrypt("131H6Q==\n", "tA4rjZY4Hfg=\n"), true);
            }
            mo20616.put(StringFog.decrypt("s4VP\n", "0OI5+cT8ssE=\n"), AbstractC4622.m20895().mo20915());
            C4855 c4855 = ((C4623) AbstractC4622.m20895()).f33576;
            if (c4855 != null) {
                String m21040 = c4855.m21040();
                if (!TextUtils.isEmpty(m21040)) {
                    mo20616.put(StringFog.decrypt("TQ/A\n", "KHu0B8ue//k=\n"), m21040);
                }
                Object m21042 = c4855.m21042();
                if (m21042 != null) {
                    mo20616.put(StringFog.decrypt("a2p0BA==\n", "Dh4Ad3+yJsg=\n"), m21042);
                }
            }
            if (z2) {
                m20833(mo20616);
            }
            return mo20616;
        } catch (JSONException e) {
            String str3 = f32961;
            AbstractC4050.m20627(str3, str3, StringFog.decrypt("c+nr+M81MqlT+u3+03JxvkD+9+PwcCW6\n", "NpuZl70VUds=\n"), e, null, false);
            return mo20616;
        }
    }

    /* renamed from: ﾒ */
    public final synchronized void m20833(JSONObject jSONObject) {
        C3892w m20878 = C4533.m20873().m20878();
        try {
            jSONObject.put(StringFog.decrypt("hVGV83OOmEOB\n", "6TDmhyfh7SA=\n"), AbstractC4666.m20962(m20878.f30967, m20878.f30966, m20878.f30965, m20878.f30964));
        } catch (JSONException e) {
            String str = f32961;
            AbstractC4050.m20627(str, str, StringFog.decrypt("2Lsv2lMYCc3ZoDPSAVQJ2smmKNZJGBzGnawr0E9M\n", "vcldtSE4aKk=\n"), e, null, false);
        }
    }
}
