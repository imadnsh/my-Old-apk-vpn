package p000;

import androidx.media3.common.C1848C;
import androidx.media3.common.MimeTypes;
import androidx.media3.common.text.Cue;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.ParsableByteArray;
import com.vungle.ads.internal.protos.Sdk;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.apache.commons.net.ftp.FTPReply;
import org.apache.commons.net.nntp.NNTPReply;
import org.apache.commons.net.telnet.TelnetCommand;

/* renamed from: Uu */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1385Uu extends AbstractC1983bv {

    /* renamed from: i */
    public final int f15835i;

    /* renamed from: j */
    public final int f15836j;

    /* renamed from: k */
    public final int f15837k;

    /* renamed from: l */
    public final long f15838l;

    /* renamed from: o */
    public List f15841o;

    /* renamed from: p */
    public List f15842p;

    /* renamed from: q */
    public int f15843q;

    /* renamed from: r */
    public int f15844r;

    /* renamed from: s */
    public boolean f15845s;

    /* renamed from: t */
    public boolean f15846t;

    /* renamed from: u */
    public byte f15847u;

    /* renamed from: v */
    public byte f15848v;

    /* renamed from: x */
    public boolean f15850x;

    /* renamed from: y */
    public long f15851y;

    /* renamed from: z */
    public static final int[] f15833z = {11, 1, 3, 12, 14, 5, 7, 9};

    /* renamed from: A */
    public static final int[] f15826A = {0, 4, 8, 12, 16, 20, 24, 28};

    /* renamed from: B */
    public static final int[] f15827B = {-1, -16711936, -16776961, -16711681, -65536, -256, -65281};

    /* renamed from: C */
    public static final int[] f15828C = {32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 225, 43, 44, 45, 46, 47, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, 62, 63, 64, 65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 91, 233, 93, TelnetCommand.SUSP, TelnetCommand.BREAK, 250, 97, 98, 99, 100, 101, 102, 103, 104, 105, Sdk.SDKError.Reason.INVALID_REQUEST_BUILDER_ERROR_VALUE, 107, 108, 109, 110, 111, 112, 113, Sdk.SDKError.Reason.ASSET_WRITE_ERROR_VALUE, Sdk.SDKError.Reason.INVALID_INDEX_URL_VALUE, Sdk.SDKError.Reason.GZIP_ENCODE_ERROR_VALUE, Sdk.SDKError.Reason.ASSET_FAILED_STATUS_CODE_VALUE, Sdk.SDKError.Reason.PROTOBUF_SERIALIZATION_ERROR_VALUE, 119, 120, Sdk.SDKError.Reason.TPAT_ERROR_VALUE, Sdk.SDKError.Reason.INVALID_ADS_ENDPOINT_VALUE, NNTPReply.NEW_NEWSGROUP_LIST_FOLLOWS, TelnetCommand.f54355EC, Sdk.SDKError.Reason.INVALID_JSON_BID_PAYLOAD_VALUE, TelnetCommand.NOP, 9632};

    /* renamed from: D */
    public static final int[] f15829D = {174, 176, 189, 191, 8482, 162, 163, 9834, Sdk.SDKError.Reason.AD_LOAD_FAIL_EMPTY_BID_PAYLOAD_VALUE, 32, 232, 226, FTPReply.SECURITY_DATA_EXCHANGE_COMPLETE, TelnetCommand.ABORT, TelnetCommand.f54358IP, 251};

    /* renamed from: E */
    public static final int[] f15830E = {193, 201, 211, Sdk.SDKError.Reason.MRAID_JS_DOES_NOT_EXIST_VALUE, 220, TelnetCommand.WONT, 8216, 161, 42, 39, 8212, 169, 8480, 8226, 8220, 8221, 192, 194, NNTPReply.DEBUG_OUTPUT, 200, 202, 203, 235, 206, 207, TelnetCommand.EOR, 212, Sdk.SDKError.Reason.AD_RESPONSE_TIMED_OUT_VALUE, TelnetCommand.f54357GA, Sdk.SDKError.Reason.MRAID_JS_COPY_FAILED_VALUE, 171, 187};

    /* renamed from: F */
    public static final int[] f15831F = {195, 227, 205, 204, TelnetCommand.EOF, Sdk.SDKError.Reason.AD_NOT_LOADED_VALUE, 242, 213, TelnetCommand.f54352AO, 123, 125, 92, 94, 95, Sdk.SDKError.Reason.INVALID_LOG_ERROR_ENDPOINT_VALUE, 126, 196, 228, 214, TelnetCommand.AYT, 223, 165, 164, 9474, 197, FTPReply.ENTERING_EPSV_MODE, Sdk.SDKError.Reason.AD_RESPONSE_INVALID_TEMPLATE_TYPE_VALUE, TelnetCommand.f54356EL, 9484, 9488, 9492, 9496};

    /* renamed from: G */
    public static final boolean[] f15832G = {false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false};

    /* renamed from: h */
    public final ParsableByteArray f15834h = new ParsableByteArray();

    /* renamed from: m */
    public final ArrayList f15839m = new ArrayList();

    /* renamed from: n */
    public C1322Tu f15840n = new C1322Tu(0, 4);

    /* renamed from: w */
    public int f15849w = 0;

    public C1385Uu(String str, int i) {
        Assertions.checkArgument(true);
        this.f15838l = 16000000L;
        this.f15835i = MimeTypes.APPLICATION_MP4CEA608.equals(str) ? 2 : 3;
        if (i == 1) {
            this.f15837k = 0;
            this.f15836j = 0;
        } else if (i == 2) {
            this.f15837k = 1;
            this.f15836j = 0;
        } else if (i == 3) {
            this.f15837k = 0;
            this.f15836j = 1;
        } else if (i != 4) {
            Log.m10132w("Cea608Decoder", "Invalid channel. Defaulting to CC1.");
            this.f15837k = 0;
            this.f15836j = 0;
        } else {
            this.f15837k = 1;
            this.f15836j = 1;
        }
        m7453l(0);
        m7452k();
        this.f15850x = true;
        this.f15851y = C1848C.TIME_UNSET;
    }

    @Override // p000.AbstractC1983bv
    /* renamed from: f */
    public final C6397cv mo7447f() {
        List list = this.f15841o;
        this.f15842p = list;
        return new C6397cv((List) Assertions.checkNotNull(list));
    }

    @Override // p000.AbstractC1983bv, p000.InterfaceC0489HM
    public final void flush() {
        super.flush();
        this.f15841o = null;
        this.f15842p = null;
        m7453l(0);
        this.f15844r = 4;
        this.f15840n.f15074h = 4;
        m7452k();
        this.f15845s = false;
        this.f15846t = false;
        this.f15847u = (byte) 0;
        this.f15848v = (byte) 0;
        this.f15849w = 0;
        this.f15850x = true;
        this.f15851y = C1848C.TIME_UNSET;
    }

    /* JADX WARN: Removed duplicated region for block: B:160:0x0081 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0088 A[SYNTHETIC] */
    @Override // p000.AbstractC1983bv
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void mo7448g(p000.C1716Zu r15) {
        /*
            Method dump skipped, instructions count: 680
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C1385Uu.mo7448g(Zu):void");
    }

    @Override // p000.AbstractC1983bv, p000.InterfaceC0489HM
    /* renamed from: h */
    public final C1918av mo3061b() {
        C1918av c1918av;
        C1918av mo3061b = super.mo3061b();
        if (mo3061b != null) {
            return mo3061b;
        }
        long j = this.f15838l;
        if (j == C1848C.TIME_UNSET) {
            return null;
        }
        long j2 = this.f15851y;
        if (j2 == C1848C.TIME_UNSET || this.f22143e - j2 < j || (c1918av = (C1918av) this.f22140b.pollFirst()) == null) {
            return null;
        }
        this.f15841o = Collections.EMPTY_LIST;
        this.f15851y = C1848C.TIME_UNSET;
        C6397cv mo7447f = mo7447f();
        long j3 = this.f22143e;
        c1918av.f7874c = j3;
        c1918av.f21573e = mo7447f;
        c1918av.f21574f = j3;
        return c1918av;
    }

    @Override // p000.AbstractC1983bv
    /* renamed from: i */
    public final boolean mo7450i() {
        return this.f15841o != this.f15842p;
    }

    /* renamed from: j */
    public final ArrayList m7451j() {
        ArrayList arrayList = this.f15839m;
        int size = arrayList.size();
        ArrayList arrayList2 = new ArrayList(size);
        int i = 2;
        for (int i2 = 0; i2 < size; i2++) {
            Cue m7161c = ((C1322Tu) arrayList.get(i2)).m7161c(Integer.MIN_VALUE);
            arrayList2.add(m7161c);
            if (m7161c != null) {
                i = Math.min(i, m7161c.positionAnchor);
            }
        }
        ArrayList arrayList3 = new ArrayList(size);
        for (int i3 = 0; i3 < size; i3++) {
            Cue cue = (Cue) arrayList2.get(i3);
            if (cue != null) {
                if (cue.positionAnchor != i) {
                    cue = (Cue) Assertions.checkNotNull(((C1322Tu) arrayList.get(i3)).m7161c(i));
                }
                arrayList3.add(cue);
            }
        }
        return arrayList3;
    }

    /* renamed from: k */
    public final void m7452k() {
        C1322Tu c1322Tu = this.f15840n;
        c1322Tu.f15073g = this.f15843q;
        c1322Tu.f15067a.clear();
        c1322Tu.f15068b.clear();
        c1322Tu.f15069c.setLength(0);
        c1322Tu.f15070d = 15;
        c1322Tu.f15071e = 0;
        c1322Tu.f15072f = 0;
        ArrayList arrayList = this.f15839m;
        arrayList.clear();
        arrayList.add(this.f15840n);
    }

    /* renamed from: l */
    public final void m7453l(int i) {
        int i2 = this.f15843q;
        if (i2 == i) {
            return;
        }
        this.f15843q = i;
        if (i != 3) {
            m7452k();
            if (i2 == 3 || i == 1 || i == 0) {
                this.f15841o = Collections.EMPTY_LIST;
                return;
            }
            return;
        }
        int i3 = 0;
        while (true) {
            ArrayList arrayList = this.f15839m;
            if (i3 >= arrayList.size()) {
                return;
            }
            ((C1322Tu) arrayList.get(i3)).f15073g = i;
            i3++;
        }
    }

    @Override // p000.AbstractC1983bv, p000.InterfaceC0489HM
    public final void release() {
    }
}
