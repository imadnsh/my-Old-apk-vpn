package p000;

import android.content.Context;
import com.speedchecker.android.sdk.Public.EDebug;
import com.speedchecker.android.sdk.Public.IVoIPTestListener;
import com.speedchecker.android.sdk.Public.PayloadType;
import com.speedchecker.android.sdk.Public.VoIPCallTaskResult;

/* renamed from: tw2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class RunnableC13310tw2 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ String f58083a;

    /* renamed from: b */
    public final /* synthetic */ int f58084b;

    /* renamed from: c */
    public final /* synthetic */ long f58085c;

    /* renamed from: d */
    public final /* synthetic */ PayloadType f58086d;

    /* renamed from: e */
    public final /* synthetic */ long f58087e;

    /* renamed from: f */
    public final /* synthetic */ Context f58088f;

    /* renamed from: g */
    public final /* synthetic */ IVoIPTestListener f58089g;

    public RunnableC13310tw2(Context context, String str, long j, int i, long j2, PayloadType payloadType, IVoIPTestListener iVoIPTestListener) {
        this.f58083a = str;
        this.f58084b = i;
        this.f58085c = j;
        this.f58086d = payloadType;
        this.f58087e = j2;
        this.f58088f = context;
        this.f58089g = iVoIPTestListener;
    }

    @Override // java.lang.Runnable
    public final void run() {
        long j = this.f58087e;
        VoIPCallTaskResult[] voIPCallTaskResultArr = {null};
        try {
            String str = "VOIP|serverIP=" + this.f58083a + "|callAttemptCount=" + this.f58084b + "|callDuration=" + this.f58085c + "|payloadTypeValue=" + this.f58086d.getValue() + "|sipTimeout=" + j + "|rtpTimeout=" + j;
            C13639vx2 c13639vx2 = new C13639vx2();
            System.currentTimeMillis();
            c13639vx2.f59415a = "PROBE|id=VOIP-UI-TEST<CMD>" + str;
            c13639vx2.f59416b = "logc";
            Context context = this.f58088f;
            C11254hL1 c11254hL1 = new C11254hL1();
            c11254hL1.f46235b = this;
            c11254hL1.f46234a = voIPCallTaskResultArr;
            AbstractC13968xy2.m35953b(context, c13639vx2, c11254hL1);
        } catch (Exception e) {
            EDebug.m27040l(e);
        }
        VoIPCallTaskResult voIPCallTaskResult = voIPCallTaskResultArr[0];
        IVoIPTestListener iVoIPTestListener = this.f58089g;
        if (voIPCallTaskResult != null) {
            if (iVoIPTestListener != null) {
                iVoIPTestListener.onResult(voIPCallTaskResult);
            }
        } else if (iVoIPTestListener != null) {
            iVoIPTestListener.onFatalError("Something went wrong. Result is empty.");
        }
    }
}
