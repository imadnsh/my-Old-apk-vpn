package p000;

import android.os.Parcel;
import java.nio.channels.SelectableChannel;
import java.nio.channels.SelectionKey;
import java.security.SecureRandom;

/* renamed from: tQ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C8170tQ {

    /* renamed from: a */
    public long f57687a;

    /* renamed from: b */
    public final Object f57688b;

    /* renamed from: c */
    public final Object f57689c;

    public C8170tQ(int i) {
        switch (i) {
            case 1:
                C6501eV c6501eV = new C6501eV();
                this.f57688b = new SecureRandom();
                this.f57687a = 200000000L;
                this.f57689c = c6501eV;
                break;
            default:
                EnumC13606vm2 enumC13606vm2 = EnumC13606vm2.f59334a;
                this.f57688b = new C13769wm2();
                this.f57689c = new C13769wm2();
                break;
        }
    }

    /* renamed from: c */
    public static void m34643c(SelectionKey selectionKey, C6698hV[] c6698hVArr) {
        Object attachment = selectionKey.attachment();
        if (attachment instanceof C6568fV) {
            C6568fV c6568fV = (C6568fV) attachment;
            c6698hVArr[c6568fV.f44998a] = new C6698hV(c6568fV.f44999b, false, null);
        }
        selectionKey.cancel();
        SelectableChannel channel = selectionKey.channel();
        if (channel == null) {
            return;
        }
        try {
            AbstractC8432xM.m35736v(channel);
        } catch (Exception unused) {
        }
    }

    /* renamed from: a */
    public void m34644a(long j, long j2) {
        ((C13769wm2) this.f57688b).m35507a(Float.intBitsToFloat((int) (j2 >> 32)), j);
        ((C13769wm2) this.f57689c).m35507a(Float.intBitsToFloat((int) (j2 & 4294967295L)), j);
    }

    /* JADX WARN: Code restructure failed: missing block: B:154:0x01d1, code lost:
    
        r6.close();
     */
    /* JADX WARN: Removed duplicated region for block: B:35:0x008e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.util.ArrayList m34645b(java.util.List r21) {
        /*
            Method dump skipped, instructions count: 566
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C8170tQ.m34645b(java.util.List):java.util.ArrayList");
    }

    public C8170tQ(Parcel parcel) {
        AbstractC10379bz0.m10865q(parcel, "parcel");
        byte[] bArr = new byte[parcel.readInt()];
        this.f57688b = bArr;
        parcel.readByteArray(bArr);
        String readString = parcel.readString();
        AbstractC10379bz0.m10862n(readString);
        this.f57689c = readString;
        this.f57687a = parcel.readLong();
    }
}
