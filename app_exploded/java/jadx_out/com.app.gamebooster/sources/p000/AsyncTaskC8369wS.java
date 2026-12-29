package p000;

import android.net.Uri;
import android.os.AsyncTask;
import com.ironsource.C5126m4;
import com.safedk.android.analytics.brandsafety.creatives.infos.PangleCreativeInfo;
import java.util.LinkedHashMap;

/* renamed from: wS */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class AsyncTaskC8369wS extends AsyncTask {

    /* renamed from: a */
    public final /* synthetic */ C13316ty2 f59733a;

    /* renamed from: b */
    public final /* synthetic */ String f59734b;

    /* renamed from: c */
    public final /* synthetic */ C8438xS f59735c;

    public AsyncTaskC8369wS(C13316ty2 c13316ty2, String str, C8438xS c8438xS) {
        this.f59733a = c13316ty2;
        this.f59734b = str;
        this.f59735c = c8438xS;
    }

    @Override // android.os.AsyncTask
    public final Object doInBackground(Object[] objArr) {
        AbstractC10379bz0.m10865q((Void[]) objArr, "backgroundParams");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        C13316ty2 c13316ty2 = this.f59733a;
        linkedHashMap.put("reload", new C8303vS(c13316ty2, 0));
        linkedHashMap.put("devMenu", new C8303vS(c13316ty2, 1));
        linkedHashMap.putAll(new Z60().f19015d);
        X81 x81 = new X81(c13316ty2);
        C8438xS c8438xS = this.f59735c;
        C1320Ts c1320Ts = c8438xS.f60379c;
        AbstractC10379bz0.m10865q(c1320Ts, "settings");
        C9568Qz0 c9568Qz0 = new C9568Qz0();
        c9568Qz0.f12837a = linkedHashMap;
        String uri = new Uri.Builder().scheme("ws").encodedAuthority(c1320Ts.m7123Y()).appendPath("message").appendQueryParameter(C5126m4.i.f35930J, V81.m7576k()).appendQueryParameter(PangleCreativeInfo.f40277a, (String) c1320Ts.f15040d).appendQueryParameter("clientid", this.f59734b).build().toString();
        AbstractC10379bz0.m10864p(uri, "toString(...)");
        c9568Qz0.f12838b = new WD1(uri, c9568Qz0, x81);
        ((WD1) c9568Qz0.f12838b).m7887a();
        c8438xS.f60384h = c9568Qz0;
        return null;
    }
}
