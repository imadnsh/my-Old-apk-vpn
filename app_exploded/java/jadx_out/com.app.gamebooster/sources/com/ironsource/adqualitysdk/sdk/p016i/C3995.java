package com.ironsource.adqualitysdk.sdk.p016i;

import android.content.Context;
import android.os.SystemClock;
import com.ironsource.adqualitysdk.sdk.StringFog;
import com.safedk.android.internal.partials.IronSourceNetworkBridge;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ʌ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C3995 extends AbstractRunnableC4637 {

    /* renamed from: ｋ */
    public final /* synthetic */ C3989 f31367;

    /* renamed from: ﾇ */
    public final /* synthetic */ boolean f31368;

    public C3995(C3989 c3989, boolean z) {
        this.f31367 = c3989;
        this.f31368 = z;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractRunnableC4637
    /* renamed from: ﾒ */
    public final void mo20469() {
        String str;
        HashMap hashMap;
        C4490 c4490 = this.f31367.f31353.f31350.f31156.f31148.f34403;
        String decrypt = StringFog.decrypt("Ep9Z0KZa1g==\n", "Zu8Gucgzoqw=\n");
        C3906 c3906 = this.f31367.f31353.f31350.f31156;
        if (c3906.f31151) {
            str = c3906.f31150;
            if (str == null) {
                str = StringFog.decrypt("EZ8+kQ==\n", "f+pS/SwjO/A=\n");
            }
        } else {
            str = null;
        }
        C4145 c4145 = this.f31367.f31353.f31350.f31156.f31148.f34406;
        new C4741(this.f31367.f31353.f31350.f31156.f31148.f34408);
        C4869 c4869 = this.f31367.f31353.f31350.f31156.f31148;
        Context context = c4869.f34408;
        boolean z = this.f31368;
        C3836d0 m21077 = C4869.m21077(c4869);
        String str2 = AbstractC4045.f31580;
        JSONObject jsonObjectInit = IronSourceNetworkBridge.jsonObjectInit();
        if (z) {
            try {
                jsonObjectInit.put(StringFog.decrypt("z2M=\n", "qRCN9BktdA4=\n"), true);
            } catch (JSONException e) {
                String str3 = AbstractC4045.f31580;
                AbstractC4050.m20627(str3, str3, StringFog.decrypt("GsAwuZYt2VM60za/imqaVTreJ6aLf84BNtwrosRH6W4R\n", "X7JC1uQNuiE=\n"), e, null, false);
            }
        }
        if (m21077.f30759) {
            jsonObjectInit.put(StringFog.decrypt("avcQUiY=\n", "C4JkO0LPdOM=\n"), true);
        }
        jsonObjectInit.put(StringFog.decrypt("JiCgng==\n", "VlXJ+s9wYxo=\n"), str);
        long j = ((C4623) AbstractC4622.m20895()).f33565;
        if (j > 0) {
            String decrypt2 = StringFog.decrypt("x2Xh\n", "rheF3NbW+vY=\n");
            String str4 = AbstractC3929.f31263;
            jsonObjectInit.put(decrypt2, SystemClock.elapsedRealtime() - j);
        }
        AbstractC4666.m20965(jsonObjectInit, c4145.m20674(), false);
        JSONObject jsonObjectInit2 = IronSourceNetworkBridge.jsonObjectInit();
        JSONObject jsonObjectInit3 = IronSourceNetworkBridge.jsonObjectInit();
        try {
            synchronized (c4145) {
                hashMap = c4145.f31931;
            }
            Iterator it = new HashSet(hashMap.keySet()).iterator();
            while (it.hasNext()) {
                String str5 = (String) it.next();
                jsonObjectInit3.put(str5, (String) c4145.m20675().get(str5));
            }
            jsonObjectInit2.put(StringFog.decrypt("CNdWTw==\n", "baUkPBJJM/c=\n"), jsonObjectInit3);
        } catch (JSONException e2) {
            String str6 = C4145.f31922;
            AbstractC4050.m20627(str6, str6, StringFog.decrypt("bCPFiaMoml1NONmB8WuUV0c01JK+ettcWyPYlKI=\n", "KVG35tEI+zk=\n"), e2, null, false);
        }
        AbstractC4666.m20965(jsonObjectInit, jsonObjectInit2, false);
        c4490.m20858(decrypt, jsonObjectInit);
        C3906 c39062 = this.f31367.f31353.f31350.f31156;
        if (c39062.f31149) {
            C4490 c44902 = c39062.f31148.f34403;
            c44902.getClass();
            AbstractC3865n.m20533(new C4606(c44902));
        }
    }
}
