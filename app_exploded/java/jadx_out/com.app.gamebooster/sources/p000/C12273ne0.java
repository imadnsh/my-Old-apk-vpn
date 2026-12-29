package p000;

import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.net.Uri;
import android.text.TextUtils;
import android.util.SparseArray;
import androidx.media3.common.C1848C;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.GlUtil;
import androidx.media3.common.util.TimedValueQueue;
import androidx.media3.common.util.Util;
import androidx.media3.datasource.HttpDataSource$InvalidResponseCodeException;
import androidx.media3.exoplayer.drm.MediaDrmCallbackException;
import com.ironsource.C3597R5;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/* renamed from: ne0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C12273ne0 implements InterfaceC8528yo {

    /* renamed from: a */
    public boolean f53350a;

    /* renamed from: b */
    public Object f53351b;

    /* renamed from: c */
    public Object f53352c;

    /* renamed from: d */
    public Object f53353d;

    public C12273ne0(C1320Ts c1320Ts, boolean z) {
        this.f53351b = c1320Ts;
        this.f53350a = z;
        this.f53352c = new SparseArray();
    }

    /* renamed from: c */
    public static void m32777c(float[] fArr, float[] fArr2) {
        GlUtil.setToIdentity(fArr);
        float f = fArr2[10];
        float f2 = fArr2[8];
        float sqrt = (float) Math.sqrt((f2 * f2) + (f * f));
        float f3 = fArr2[10] / sqrt;
        fArr[0] = f3;
        float f4 = fArr2[8];
        fArr[2] = f4 / sqrt;
        fArr[8] = (-f4) / sqrt;
        fArr[10] = f3;
    }

    /* renamed from: e */
    public static byte[] m32778e(C8498yO c8498yO, String str, byte[] bArr, Map map) {
        Map map2;
        List list;
        I02 i02 = new I02(c8498yO.createDataSource());
        Map map3 = Collections.EMPTY_MAP;
        Uri parse = Uri.parse(str);
        Assertions.checkStateNotNull(parse, "The uri must be set.");
        C1221SJ c1221sj = new C1221SJ(parse, 0L, 2, bArr, map, 0L, -1L, null, 1);
        int i = 0;
        int i2 = 0;
        while (true) {
            try {
                C1021PJ c1021pj = new C1021PJ(i02, c1221sj);
                try {
                    byte[] m31813b = AbstractC7497js.m31813b(c1021pj);
                    Util.closeQuietly(c1021pj);
                    return m31813b;
                } catch (HttpDataSource$InvalidResponseCodeException e) {
                    try {
                        int i3 = e.f21181d;
                        String str2 = null;
                        if ((i3 == 307 || i3 == 308) && i2 < 5 && (map2 = e.f21182e) != null && (list = (List) map2.get("Location")) != null && !list.isEmpty()) {
                            str2 = (String) list.get(i);
                        }
                        if (str2 == null) {
                            throw e;
                        }
                        i2++;
                        C1156RJ m6675a = c1221sj.m6675a();
                        m6675a.f13025a = Uri.parse(str2);
                        c1221sj = m6675a.m6325a();
                        Util.closeQuietly(c1021pj);
                    } catch (Throwable th) {
                        Util.closeQuietly(c1021pj);
                        throw th;
                    }
                }
            } catch (Exception e2) {
                i02.f6151a.getResponseHeaders();
                throw new MediaDrmCallbackException(e2);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x043c  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0420  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0222  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x032b  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0364  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x036e A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0379 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0419  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0435  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0479 A[Catch: Exception -> 0x0483, TryCatch #4 {Exception -> 0x0483, blocks: (B:92:0x0471, B:94:0x0479, B:96:0x047d), top: B:91:0x0471 }] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void m32779a(java.net.InetAddress r52, int r53, com.speedchecker.android.sdk.Public.PayloadType r54, int r55, long r56, long r58) {
        /*
            Method dump skipped, instructions count: 1166
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C12273ne0.m32779a(java.net.InetAddress, int, com.speedchecker.android.sdk.Public.PayloadType, int, long, long):void");
    }

    /* renamed from: b */
    public void m32780b() {
        C8440xU.m35755c((C8440xU) this.f53353d, this, false);
    }

    @Override // p000.InterfaceC8528yo
    public synchronized void clear() {
        try {
            C0025AN.m164h((C0025AN) this.f53353d);
            this.f53353d = null;
            int size = ((SparseArray) this.f53352c).size();
            for (int i = 0; i < size; i++) {
                C0025AN.m164h((C0025AN) ((SparseArray) this.f53352c).valueAt(i));
            }
            ((SparseArray) this.f53352c).clear();
        } catch (Throwable th) {
            throw th;
        }
    }

    /* renamed from: d */
    public byte[] m32781d(UUID uuid, Q30 q30) {
        String str = q30.f12174b;
        if (this.f53350a || TextUtils.isEmpty(str)) {
            str = (String) this.f53352c;
        }
        if (TextUtils.isEmpty(str)) {
            Map map = Collections.EMPTY_MAP;
            Uri uri = Uri.EMPTY;
            Assertions.checkStateNotNull(uri, "The uri must be set.");
            new C1221SJ(uri, 0L, 1, null, map, 0L, -1L, null, 0);
            throw new MediaDrmCallbackException(new IllegalStateException("No license URL"));
        }
        HashMap hashMap = new HashMap();
        UUID uuid2 = C1848C.PLAYREADY_UUID;
        hashMap.put("Content-Type", uuid2.equals(uuid) ? "text/xml" : C1848C.CLEARKEY_UUID.equals(uuid) ? C3597R5.f29669M : "application/octet-stream");
        if (uuid2.equals(uuid)) {
            hashMap.put("SOAPAction", "http://schemas.microsoft.com/DRM/2007/03/protocols/AcquireLicense");
        }
        synchronized (((HashMap) this.f53353d)) {
            hashMap.putAll((HashMap) this.f53353d);
        }
        return m32778e((C8498yO) this.f53351b, str, q30.f12173a, hashMap);
    }

    /* renamed from: f */
    public byte[] m32782f(R30 r30) {
        return m32778e((C8498yO) this.f53351b, r30.f12875b + "&signedRequest=" + Util.fromUtf8Bytes(r30.f12874a), null, Collections.EMPTY_MAP);
    }

    /* renamed from: g */
    public File m32783g() {
        File file;
        synchronized (((C8440xU) this.f53353d)) {
            try {
                C8371wU c8371wU = (C8371wU) this.f53351b;
                if (c8371wU.f59753f != this) {
                    throw new IllegalStateException();
                }
                if (!c8371wU.f59752e) {
                    ((boolean[]) this.f53352c)[0] = true;
                }
                file = c8371wU.f59751d[0];
                ((C8440xU) this.f53353d).f60399a.mkdirs();
            } catch (Throwable th) {
                throw th;
            }
        }
        return file;
    }

    @Override // p000.InterfaceC8528yo
    /* renamed from: h */
    public synchronized boolean mo8822h(int i) {
        boolean containsKey;
        C1320Ts c1320Ts = (C1320Ts) this.f53351b;
        InterfaceC1942bH interfaceC1942bH = (InterfaceC1942bH) c1320Ts.f15039c;
        C8516yc c8516yc = new C8516yc((C1629Yc) c1320Ts.f15038b, i);
        ZU0 zu0 = (ZU0) interfaceC1942bH;
        synchronized (zu0) {
            try {
                C0473H9 c0473h9 = (C0473H9) zu0.f19293c;
                synchronized (c0473h9) {
                    containsKey = ((LinkedHashMap) c0473h9.f5505d).containsKey(c8516yc);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return containsKey;
    }

    @Override // p000.InterfaceC8528yo
    /* renamed from: i */
    public synchronized void mo8823i(int i, C0025AN c0025an) {
        C0025AN c0025an2;
        AbstractC10379bz0.m10865q(c0025an, "bitmapReference");
        try {
            C13296ts0 c13296ts0 = C13296ts0.f58034d;
            int i2 = C0091BN.f1010i;
            c0025an2 = C0025AN.m161D(new C0091BN(c0025an, c13296ts0, 0, 0));
            if (c0025an2 == null) {
                C0025AN.m164h(c0025an2);
                return;
            }
            try {
                C1320Ts c1320Ts = (C1320Ts) this.f53351b;
                C0025AN m8975c = ((ZU0) ((InterfaceC1942bH) c1320Ts.f15039c)).m8975c(new C8516yc((C1629Yc) c1320Ts.f15038b, i), c0025an2, (T41) c1320Ts.f15040d);
                if (C0025AN.m160C(m8975c)) {
                    C0025AN.m164h((C0025AN) ((SparseArray) this.f53352c).get(i));
                    ((SparseArray) this.f53352c).put(i, m8975c);
                    AbstractC13498v50.m35067m(C12273ne0.class, "cachePreparedFrame(%d) cached. Pending frames: %s", Integer.valueOf(i), (SparseArray) this.f53352c);
                }
                c0025an2.close();
            } catch (Throwable th) {
                th = th;
                C0025AN.m164h(c0025an2);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            c0025an2 = null;
        }
    }

    @Override // p000.InterfaceC8528yo
    /* renamed from: j */
    public synchronized C0025AN mo8824j() {
        return TA1.m6948g(C0025AN.m163g((C0025AN) this.f53353d));
    }

    /* renamed from: k */
    public int[] m32784k() {
        synchronized (this) {
            try {
                if (!this.f53350a) {
                    return null;
                }
                long[] jArr = (long[]) this.f53351b;
                int length = jArr.length;
                int i = 0;
                int i2 = 0;
                while (i < length) {
                    int i3 = i2 + 1;
                    int i4 = 1;
                    boolean z = jArr[i] > 0;
                    boolean[] zArr = (boolean[]) this.f53352c;
                    if (z != zArr[i2]) {
                        int[] iArr = (int[]) this.f53353d;
                        if (!z) {
                            i4 = 2;
                        }
                        iArr[i2] = i4;
                    } else {
                        ((int[]) this.f53353d)[i2] = 0;
                    }
                    zArr[i2] = z;
                    i++;
                    i2 = i3;
                }
                this.f53350a = false;
                return (int[]) ((int[]) this.f53353d).clone();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p000.InterfaceC8528yo
    /* renamed from: l */
    public synchronized C0025AN mo8825l() {
        if (!this.f53350a) {
            return null;
        }
        return TA1.m6948g(((C1320Ts) this.f53351b).m7125a0());
    }

    @Override // p000.InterfaceC8528yo
    /* renamed from: m */
    public synchronized void mo8826m(int i, C0025AN c0025an) {
        C0025AN c0025an2;
        AbstractC10379bz0.m10865q(c0025an, "bitmapReference");
        m32787q(i);
        try {
            C13296ts0 c13296ts0 = C13296ts0.f58034d;
            int i2 = C0091BN.f1010i;
            c0025an2 = C0025AN.m161D(new C0091BN(c0025an, c13296ts0, 0, 0));
            if (c0025an2 != null) {
                try {
                    C0025AN.m164h((C0025AN) this.f53353d);
                    C1320Ts c1320Ts = (C1320Ts) this.f53351b;
                    this.f53353d = ((ZU0) ((InterfaceC1942bH) c1320Ts.f15039c)).m8975c(new C8516yc((C1629Yc) c1320Ts.f15038b, i), c0025an2, (T41) c1320Ts.f15040d);
                } catch (Throwable th) {
                    th = th;
                    C0025AN.m164h(c0025an2);
                    throw th;
                }
            }
            C0025AN.m164h(c0025an2);
        } catch (Throwable th2) {
            th = th2;
            c0025an2 = null;
        }
    }

    /* renamed from: n */
    public boolean m32785n(C8314vc c8314vc) {
        C8183tc c8183tc = (C8183tc) this.f53351b;
        return c8314vc.f59194a == 0 && c8314vc.f59195b == 0 && c8314vc.f59196c == c8183tc.f57844d.width() && c8314vc.f59197d == c8183tc.f57844d.height();
    }

    /* renamed from: o */
    public boolean m32786o(int i) {
        if (i != 0) {
            C8314vc[] c8314vcArr = ((C8183tc) this.f53351b).f57847g;
            C8314vc c8314vc = c8314vcArr[i];
            C8314vc c8314vc2 = c8314vcArr[i - 1];
            c8314vc.getClass();
            if (c8314vc2.f59198e != 2 || !m32785n(c8314vc2)) {
                return false;
            }
        }
        return true;
    }

    @Override // p000.InterfaceC8528yo
    /* renamed from: p */
    public synchronized C0025AN mo8827p(int i) {
        C1320Ts c1320Ts;
        c1320Ts = (C1320Ts) this.f53351b;
        return TA1.m6948g(((ZU0) ((InterfaceC1942bH) c1320Ts.f15039c)).get(new C8516yc((C1629Yc) c1320Ts.f15038b, i)));
    }

    /* renamed from: q */
    public synchronized void m32787q(int i) {
        C0025AN c0025an = (C0025AN) ((SparseArray) this.f53352c).get(i);
        if (c0025an != null) {
            ((SparseArray) this.f53352c).delete(i);
            c0025an.close();
            AbstractC13498v50.m35067m(C12273ne0.class, "removePreparedReference(%d) removed. Pending frames: %s", Integer.valueOf(i), (SparseArray) this.f53352c);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x00d7, code lost:
    
        r7 = r2;
     */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x008d  */
    /* renamed from: r */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void m32788r(int r17, android.graphics.Bitmap r18) {
        /*
            Method dump skipped, instructions count: 283
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C12273ne0.m32788r(int, android.graphics.Bitmap):void");
    }

    public C12273ne0(int i, boolean z) {
        switch (i) {
            case 7:
                this.f53351b = new Object();
                this.f53352c = new ArrayList();
                this.f53353d = new ArrayList();
                this.f53350a = true;
                break;
            default:
                this.f53351b = new float[16];
                this.f53352c = new float[16];
                this.f53353d = new TimedValueQueue();
                break;
        }
    }

    public C12273ne0(C8183tc c8183tc, boolean z, C13132sr2 c13132sr2) {
        this.f53351b = c8183tc;
        this.f53352c = c13132sr2;
        this.f53350a = z;
        Paint paint = new Paint();
        this.f53353d = paint;
        paint.setColor(0);
        paint.setStyle(Paint.Style.FILL);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC));
    }

    public C12273ne0(C8440xU c8440xU, C8371wU c8371wU) {
        this.f53353d = c8440xU;
        this.f53351b = c8371wU;
        this.f53352c = c8371wU.f59752e ? null : new boolean[c8440xU.f60405g];
    }
}
