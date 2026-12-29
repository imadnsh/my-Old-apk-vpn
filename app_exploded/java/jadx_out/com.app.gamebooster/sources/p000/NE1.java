package p000;

import android.net.Uri;
import android.os.AsyncTask;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class NE1 extends AsyncTask {

    /* renamed from: b */
    public static final MediaType f9991b = MediaType.INSTANCE.m36959deprecated_parse("application/json; charset=utf-8");

    /* renamed from: a */
    public final InterfaceC0096BS f9992a;

    public NE1(InterfaceC0096BS interfaceC0096BS) {
        AbstractC10379bz0.m10865q(interfaceC0096BS, "devSupportManager");
        this.f9992a = interfaceC0096BS;
    }

    @Override // android.os.AsyncTask
    public final Object doInBackground(Object[] objArr) {
        C12425oZ1[] c12425oZ1Arr = (C12425oZ1[]) objArr;
        AbstractC10379bz0.m10865q(c12425oZ1Arr, "stackFrames");
        try {
            String uri = Uri.parse(this.f9992a.mo613l()).buildUpon().path("/open-stack-frame").query(null).build().toString();
            AbstractC10379bz0.m10864p(uri, "toString(...)");
            OkHttpClient okHttpClient = new OkHttpClient();
            for (C12425oZ1 c12425oZ1 : c12425oZ1Arr) {
                if (c12425oZ1 == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                String jSONObject = C9523Qc1.m6068c(c12425oZ1).toString();
                AbstractC10379bz0.m10864p(jSONObject, "toString(...)");
                okHttpClient.newCall(new Request.Builder().url(uri).post(RequestBody.INSTANCE.create(f9991b, jSONObject)).build()).execute();
            }
            return null;
        } catch (Exception e) {
            AbstractC13498v50.m35063i("ReactNative", "Could not open stack frame", e);
            return null;
        }
    }
}
