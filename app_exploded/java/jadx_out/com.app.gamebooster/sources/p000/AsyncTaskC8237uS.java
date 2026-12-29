package p000;

import android.content.Context;
import android.net.Uri;
import android.os.AsyncTask;
import com.facebook.react.devsupport.CxxInspectorPackagerConnection;
import com.facebook.react.devsupport.InspectorFlags;
import java.util.Arrays;
import java.util.Locale;
import okhttp3.WebSocket;

/* renamed from: uS */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class AsyncTaskC8237uS extends AsyncTask {

    /* renamed from: a */
    public final /* synthetic */ int f58448a;

    /* renamed from: b */
    public final /* synthetic */ C8438xS f58449b;

    public /* synthetic */ AsyncTaskC8237uS(C8438xS c8438xS, int i) {
        this.f58448a = i;
        this.f58449b = c8438xS;
    }

    @Override // android.os.AsyncTask
    public final Object doInBackground(Object[] objArr) {
        switch (this.f58448a) {
            case 0:
                AbstractC10379bz0.m10865q((Void[]) objArr, "params");
                C8438xS c8438xS = this.f58449b;
                CxxInspectorPackagerConnection cxxInspectorPackagerConnection = c8438xS.f60385i;
                if (cxxInspectorPackagerConnection != null) {
                    cxxInspectorPackagerConnection.closeQuietly();
                }
                c8438xS.f60385i = null;
                break;
            case 1:
                AbstractC10379bz0.m10865q((Void[]) objArr, "params");
                C8438xS c8438xS2 = this.f58449b;
                C9568Qz0 c9568Qz0 = c8438xS2.f60384h;
                if (c9568Qz0 != null) {
                    WD1 wd1 = (WD1) c9568Qz0.f12838b;
                    wd1.f16811e = true;
                    try {
                        WebSocket webSocket = wd1.f16813g;
                        if (webSocket != null) {
                            webSocket.close(1000, "End of session");
                        }
                    } catch (Exception unused) {
                    }
                    wd1.f16813g = null;
                    wd1.f16808b = null;
                }
                c8438xS2.f60384h = null;
                break;
            default:
                AbstractC10379bz0.m10865q((Void[]) objArr, "params");
                C8438xS c8438xS3 = this.f58449b;
                Context context = c8438xS3.f60378b;
                String str = c8438xS3.f60383g;
                String str2 = (String) V81.m7577l(context).get("deviceName");
                if (str2 != null) {
                    CxxInspectorPackagerConnection cxxInspectorPackagerConnection2 = new CxxInspectorPackagerConnection(String.format(Locale.US, "http://%s/inspector/device?name=%s&app=%s&device=%s&profiling=%b", Arrays.copyOf(new Object[]{c8438xS3.f60379c.m7123Y(), Uri.encode(V81.m7576k()), Uri.encode(str), Uri.encode(c8438xS3.m35751b()), Boolean.valueOf(InspectorFlags.getIsProfilingBuild())}, 5)), str2, str);
                    cxxInspectorPackagerConnection2.connect();
                    c8438xS3.f60385i = cxxInspectorPackagerConnection2;
                    break;
                } else {
                    AbstractC13498v50.m35073s("ReactNative", "Could not get device name from Inspector Host Metadata.");
                    break;
                }
        }
        return null;
    }
}
