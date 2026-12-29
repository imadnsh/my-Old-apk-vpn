package p000;

import android.content.Context;
import android.os.Looper;
import com.speedchecker.android.sdk.Models.SignalStrengthValues;
import java.util.ArrayList;
import java.util.HashMap;
import org.apache.commons.net.ftp.FTPReply;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class Fx2 implements Runnable {

    /* renamed from: a */
    public String f4655a = "";

    /* renamed from: b */
    public String f4656b = "";

    /* renamed from: c */
    public String f4657c = null;

    /* renamed from: d */
    public final /* synthetic */ Context f4658d;

    /* renamed from: e */
    public final /* synthetic */ ArrayList f4659e;

    /* renamed from: f */
    public final /* synthetic */ HashMap f4660f;

    /* renamed from: g */
    public final /* synthetic */ SignalStrengthValues f4661g;

    /* renamed from: h */
    public final /* synthetic */ HashMap f4662h;

    public Fx2(Context context, ArrayList arrayList, HashMap hashMap, SignalStrengthValues signalStrengthValues, HashMap hashMap2) {
        this.f4658d = context;
        this.f4659e = arrayList;
        this.f4660f = hashMap;
        this.f4661g = signalStrengthValues;
        this.f4662h = hashMap2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Looper.prepare();
        Rx2.f13546d = new C9645Sj1(this, 4);
        C10381bz2.m10882t().getClass();
        C10381bz2.m10876A(this.f4658d).listen(Rx2.f13546d, FTPReply.PATHNAME_CREATED);
        Looper.loop();
    }
}
