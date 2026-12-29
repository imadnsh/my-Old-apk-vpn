package p000;

import com.safedk.android.analytics.brandsafety.C5626m;
import com.speedchecker.android.sdk.Public.EDebug;
import com.speedchecker.android.sdk.Public.RtpResult;
import com.speedchecker.android.sdk.Public.VoIPCallResult;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.util.HashMap;
import java.util.concurrent.CountDownLatch;

/* renamed from: ow2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class RunnableC12495ow2 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ VoIPCallResult f54434a;

    /* renamed from: b */
    public final /* synthetic */ CountDownLatch f54435b;

    /* renamed from: c */
    public final /* synthetic */ Hw2 f54436c;

    public RunnableC12495ow2(Hw2 hw2, VoIPCallResult voIPCallResult, CountDownLatch countDownLatch) {
        this.f54436c = hw2;
        this.f54434a = voIPCallResult;
        this.f54435b = countDownLatch;
    }

    @Override // java.lang.Runnable
    public final void run() {
        CountDownLatch countDownLatch = this.f54435b;
        VoIPCallResult voIPCallResult = this.f54434a;
        Hw2 hw2 = this.f54436c;
        int i = hw2.f6095b;
        String str = hw2.f6103j;
        String str2 = hw2.f6101h;
        String str3 = hw2.f6102i;
        String str4 = hw2.f6094a;
        String str5 = "VoIPCallTask::SIP response #2: ";
        try {
            try {
                InetAddress byName = InetAddress.getByName(str4);
                DatagramSocket datagramSocket = new DatagramSocket();
                datagramSocket.setSoTimeout((int) hw2.f6097d);
                long currentTimeMillis = System.currentTimeMillis();
                C12169mx2 c12169mx2 = new C12169mx2(1, 0);
                HashMap hashMap = (HashMap) c12169mx2.f1b;
                hashMap.put("FROM", str3);
                hashMap.put("TO", str2);
                hashMap.put("VIA", str);
                Hw2.m3380d(datagramSocket, byName, i, c12169mx2.m13v0());
                C12169mx2 m4563a = Ls2.m4563a(Hw2.m3378b(datagramSocket));
                EDebug.m27038l("VoIPCallTask::SIP response #1: " + m4563a);
                try {
                    if (m4563a == null || !AbstractC0804Lz.m4584a(1, m4563a.f52842d)) {
                        throw new Exception("responseTrying == null OR not Trying");
                    }
                    C12169mx2 m4563a2 = Ls2.m4563a(Hw2.m3378b(datagramSocket));
                    EDebug.m27038l("VoIPCallTask::SIP response #2: " + m4563a2);
                    if (m4563a2 == null || !AbstractC0804Lz.m4584a(2, m4563a2.f52842d)) {
                        throw new Exception("responseRinging == null OR not Ringing");
                    }
                    voIPCallResult.setCallSetupTime(Long.valueOf(System.currentTimeMillis() - currentTimeMillis));
                    C12169mx2 m4563a3 = Ls2.m4563a(Hw2.m3378b(datagramSocket));
                    EDebug.m27038l("VoIPCallTask::SIP response #3: " + m4563a3);
                    if (m4563a3 == null || !AbstractC0804Lz.m4584a(3, m4563a3.f52842d)) {
                        throw new Exception("responseOkBeforeCall == null OR not OkBeforeCall");
                    }
                    hw2.f6104k++;
                    HashMap m3379c = Hw2.m3379c(hw2, hw2.f6100g, hw2.f6106m, str4);
                    if (m3379c.containsKey("DL")) {
                        voIPCallResult.setDownloadRtpResult((RtpResult) m3379c.get("DL"));
                    }
                    if (m3379c.containsKey("UL")) {
                        voIPCallResult.setUploadRtpResult((RtpResult) m3379c.get("UL"));
                    }
                    if (m3379c.containsKey("ERROR")) {
                        StringBuilder sb = new StringBuilder();
                        sb.append(m3379c.get("ERROR"));
                        sb.append(C5626m.f40461ad);
                        voIPCallResult.appendErrorMessages(sb.toString());
                    }
                    C12169mx2 c12169mx22 = new C12169mx2(3, 0);
                    HashMap hashMap2 = (HashMap) c12169mx22.f1b;
                    hashMap2.put("FROM", str3);
                    hashMap2.put("TO", str2);
                    hashMap2.put("VIA", str);
                    Hw2.m3380d(datagramSocket, byName, i, c12169mx22.m13v0());
                    C12169mx2 m4563a4 = Ls2.m4563a(Hw2.m3378b(datagramSocket));
                    EDebug.m27038l("VoIPCallTask::SIP response #4: " + m4563a4);
                    if (m4563a4 == null || !AbstractC0804Lz.m4584a(3, m4563a4.f52842d)) {
                        throw new Exception("responseOk == null OR not Ok");
                    }
                    hw2.f6105l++;
                    voIPCallResult.setResultState(VoIPCallResult.VoIPCallResultState.OK);
                    countDownLatch.countDown();
                } catch (Exception e) {
                    e = e;
                    EDebug.m27040l(e);
                    voIPCallResult.appendErrorMessages(e.getMessage() + str5);
                    voIPCallResult.setResultState(VoIPCallResult.VoIPCallResultState.ERROR);
                    countDownLatch.countDown();
                }
            } catch (Throwable th) {
                countDownLatch.countDown();
                throw th;
            }
        } catch (Exception e2) {
            e = e2;
            str5 = C5626m.f40461ad;
        }
    }
}
