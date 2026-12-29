package p000;

import android.os.Bundle;
import com.google.firebase.messaging.Constants;
import com.speedchecker.android.sdk.Public.EDebug;
import com.speedchecker.android.sdk.Public.PayloadType;
import com.speedchecker.android.sdk.Public.VoIPCallResult;
import com.speedchecker.android.sdk.Public.VoIPCallTaskResult;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Objects;
import java.util.Random;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class Hw2 {

    /* renamed from: a */
    public final String f6094a;

    /* renamed from: b */
    public final int f6095b;

    /* renamed from: c */
    public final int f6096c;

    /* renamed from: d */
    public final long f6097d;

    /* renamed from: e */
    public final long f6098e;

    /* renamed from: f */
    public final int f6099f;

    /* renamed from: g */
    public final long f6100g;

    /* renamed from: h */
    public final String f6101h;

    /* renamed from: i */
    public final String f6102i;

    /* renamed from: j */
    public final String f6103j;

    /* renamed from: k */
    public int f6104k = 0;

    /* renamed from: l */
    public int f6105l = 0;

    /* renamed from: m */
    public final PayloadType f6106m;

    public Hw2(Bundle bundle) {
        String string = bundle.getString("server_address", null);
        this.f6094a = string == null ? "159.223.21.76" : string;
        String string2 = bundle.getString("port_sip", null);
        int parseInt = string2 != null ? Integer.parseInt(string2) : 50002;
        this.f6095b = parseInt;
        String string3 = bundle.getString("port_rtp", null);
        this.f6096c = string3 != null ? Integer.parseInt(string3) : 50001;
        String string4 = bundle.getString("sip_timeout_ms", null);
        this.f6097d = string4 != null ? Long.parseLong(string4) : 10000L;
        String string5 = bundle.getString("rtp_timeout_ms", null);
        this.f6098e = string5 != null ? Long.parseLong(string5) : 10000L;
        String string6 = bundle.getString("count");
        this.f6099f = string6 != null ? Integer.parseInt(string6) : 3;
        String string7 = bundle.getString("call_duration_ms");
        this.f6100g = string7 != null ? Long.parseLong(string7) : 2000L;
        String string8 = bundle.getString("param_payload_type_value");
        this.f6106m = PayloadType.getByCodecValue(string8 != null ? Integer.parseInt(string8) : AbstractC12664py2.f55239a);
        String string9 = bundle.getString("to");
        if (string9 == null) {
            String m33459a = AbstractC12664py2.m33459a();
            string9 = AbstractC13186t92.m34592j(m33459a, " <sip:", m33459a, "@home>");
        }
        this.f6101h = string9;
        String string10 = bundle.getString(Constants.MessagePayloadKeys.FROM);
        if (string10 == null) {
            String m33459a2 = AbstractC12664py2.m33459a();
            string10 = AbstractC13186t92.m34592j(m33459a2, " <sip:", m33459a2, "@home>");
        }
        this.f6102i = string10;
        String string11 = bundle.getString("via");
        if (string11 == null) {
            string11 = "SIP/2.0/UDP random." + AbstractC12664py2.m33459a() + ".domain:" + parseInt;
        }
        this.f6103j = string11;
    }

    /* renamed from: b */
    public static String m3378b(DatagramSocket datagramSocket) {
        try {
            DatagramPacket datagramPacket = new DatagramPacket(new byte[1024], 1024);
            datagramSocket.receive(datagramPacket);
            return new String(datagramPacket.getData()).trim();
        } catch (Exception e) {
            EDebug.m27040l(e);
            return null;
        }
    }

    /* renamed from: c */
    public static HashMap m3379c(Hw2 hw2, long j, PayloadType payloadType, String str) {
        HashMap hashMap = new HashMap();
        try {
            C12273ne0 c12273ne0 = new C12273ne0();
            c12273ne0.f53350a = false;
            C9750Ui0 c9750Ui0 = new C9750Ui0();
            C14224zc0 c14224zc0 = C14224zc0.f61902e;
            Objects.requireNonNull(c14224zc0);
            c9750Ui0.f15670j = c14224zc0;
            c12273ne0.f53351b = c9750Ui0.m7402a();
            HashMap hashMap2 = new HashMap();
            c12273ne0.f53352c = hashMap2;
            c12273ne0.m32779a(InetAddress.getByName(str), hw2.f6096c, payloadType, new Random().nextInt(Integer.MAX_VALUE), j, hw2.f6098e);
            return hashMap2;
        } catch (Exception e) {
            hashMap.put("ERROR", e.getMessage());
            EDebug.m27040l(e);
            return hashMap;
        }
    }

    /* renamed from: d */
    public static void m3380d(DatagramSocket datagramSocket, InetAddress inetAddress, int i, String str) {
        EDebug.m27038l("VoIPCallTask::sendMessage -> " + str);
        try {
            byte[] bytes = str.getBytes();
            datagramSocket.send(new DatagramPacket(bytes, bytes.length, inetAddress, i));
        } catch (Exception e) {
            EDebug.m27040l(e);
        }
    }

    /* renamed from: a */
    public final VoIPCallTaskResult m3381a(Aw2 aw2) {
        long j = this.f6097d;
        int i = this.f6099f;
        VoIPCallTaskResult voIPCallTaskResult = new VoIPCallTaskResult();
        try {
            voIPCallTaskResult.setTaskCallAttemptCount(i);
            voIPCallTaskResult.setTaskCallDuration(this.f6100g);
            voIPCallTaskResult.setTaskRtpTimeout(this.f6098e);
            voIPCallTaskResult.setTaskSipTimeout(j);
            voIPCallTaskResult.setTaskPayloadType(this.f6106m);
            ArrayList arrayList = new ArrayList();
            aw2.mo392a(0);
            for (int i2 = 0; i2 < i; i2++) {
                VoIPCallResult voIPCallResult = new VoIPCallResult();
                voIPCallResult.setId(i2);
                CountDownLatch countDownLatch = new CountDownLatch(1);
                new Thread(new RunnableC12495ow2(this, voIPCallResult, countDownLatch)).start();
                if (!countDownLatch.await(j, TimeUnit.MILLISECONDS)) {
                    voIPCallResult.setResultState(VoIPCallResult.VoIPCallResultState.TIMEOUT);
                }
                arrayList.add(voIPCallResult);
                int i3 = (int) (((i2 + 1.0f) / i) * 100.0f);
                if (i3 < 100) {
                    aw2.mo392a(i3);
                }
            }
            voIPCallTaskResult.setCallCompletionSuccessCount(this.f6105l);
            voIPCallTaskResult.setCallSetupSuccessCount(this.f6104k);
            voIPCallTaskResult.setCallResultList(new ArrayList(arrayList));
            aw2.mo392a(100);
            aw2.mo393a(voIPCallTaskResult);
            return voIPCallTaskResult;
        } catch (Exception e) {
            EDebug.m27040l(e);
            return voIPCallTaskResult;
        }
    }
}
