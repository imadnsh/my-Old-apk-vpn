package p000;

import android.media.ResourceBusyException;
import android.media.UnsupportedSchemeException;
import android.os.Handler;
import android.os.Looper;
import androidx.media3.common.C1848C;
import androidx.media3.common.DrmInitData;
import androidx.media3.common.Format;
import androidx.media3.common.MimeTypes;
import androidx.media3.common.PlaybackException;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.Util;
import androidx.media3.exoplayer.drm.DefaultDrmSessionManager$MissingSchemeDataException;
import androidx.media3.exoplayer.drm.DrmSession$DrmSessionException;
import androidx.media3.exoplayer.drm.UnsupportedDrmException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.UUID;

/* renamed from: aO */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C1748aO implements InterfaceC8308vX {

    /* renamed from: b */
    public final UUID f20007b;

    /* renamed from: c */
    public final C9848Wd0 f20008c;

    /* renamed from: d */
    public final C12273ne0 f20009d;

    /* renamed from: e */
    public final HashMap f20010e;

    /* renamed from: f */
    public final boolean f20011f;

    /* renamed from: g */
    public final int[] f20012g;

    /* renamed from: h */
    public final boolean f20013h;

    /* renamed from: i */
    public final C10251bA2 f20014i;

    /* renamed from: j */
    public final C1550XO f20015j;

    /* renamed from: k */
    public final K71 f20016k;

    /* renamed from: l */
    public final long f20017l;

    /* renamed from: m */
    public final ArrayList f20018m;

    /* renamed from: n */
    public final Set f20019n;

    /* renamed from: o */
    public final Set f20020o;

    /* renamed from: p */
    public int f20021p;

    /* renamed from: q */
    public S30 f20022q;

    /* renamed from: r */
    public C1484WN f20023r;

    /* renamed from: s */
    public C1484WN f20024s;

    /* renamed from: t */
    public Looper f20025t;

    /* renamed from: u */
    public Handler f20026u;

    /* renamed from: v */
    public byte[] f20027v;

    /* renamed from: w */
    public C13451up1 f20028w;

    /* renamed from: x */
    public volatile HandlerC1549XN f20029x;

    public C1748aO(UUID uuid, C9848Wd0 c9848Wd0, C12273ne0 c12273ne0, HashMap hashMap, boolean z, int[] iArr, boolean z2, C1550XO c1550xo) {
        Assertions.checkNotNull(uuid);
        Assertions.checkArgument(!C1848C.COMMON_PSSH_UUID.equals(uuid), "Use C.CLEARKEY_UUID instead");
        this.f20007b = uuid;
        this.f20008c = c9848Wd0;
        this.f20009d = c12273ne0;
        this.f20010e = hashMap;
        this.f20011f = z;
        this.f20012g = iArr;
        this.f20013h = z2;
        this.f20015j = c1550xo;
        this.f20014i = new C10251bA2(10);
        this.f20016k = new K71(this, 11);
        this.f20018m = new ArrayList();
        this.f20019n = Collections.newSetFromMap(new IdentityHashMap());
        this.f20020o = Collections.newSetFromMap(new IdentityHashMap());
        this.f20017l = 300000L;
    }

    /* renamed from: f */
    public static boolean m9249f(C1484WN c1484wn) {
        c1484wn.m7920m();
        if (c1484wn.f16904o != 1) {
            return false;
        }
        Throwable cause = ((DrmSession$DrmSessionException) Assertions.checkNotNull(c1484wn.getError())).getCause();
        return (cause instanceof ResourceBusyException) || AbstractC12586pY0.m33295w(cause);
    }

    /* renamed from: i */
    public static ArrayList m9250i(DrmInitData drmInitData, UUID uuid, boolean z) {
        ArrayList arrayList = new ArrayList(drmInitData.schemeDataCount);
        for (int i = 0; i < drmInitData.schemeDataCount; i++) {
            DrmInitData.SchemeData schemeData = drmInitData.get(i);
            if ((schemeData.matches(uuid) || (C1848C.CLEARKEY_UUID.equals(uuid) && schemeData.matches(C1848C.COMMON_PSSH_UUID))) && (schemeData.data != null || z)) {
                arrayList.add(schemeData);
            }
        }
        return arrayList;
    }

    @Override // p000.InterfaceC8308vX
    /* renamed from: a */
    public final InterfaceC8242uX mo9251a(C8030rX c8030rX, Format format) {
        Assertions.checkState(this.f20021p > 0);
        Assertions.checkStateNotNull(this.f20025t);
        C1681ZN c1681zn = new C1681ZN(this, c8030rX);
        ((Handler) Assertions.checkNotNull(this.f20026u)).post(new RunnableC1614YN(0, c1681zn, format));
        return c1681zn;
    }

    @Override // p000.InterfaceC8308vX
    /* renamed from: b */
    public final void mo9252b(Looper looper, C13451up1 c13451up1) {
        synchronized (this) {
            try {
                Looper looper2 = this.f20025t;
                if (looper2 == null) {
                    this.f20025t = looper;
                    this.f20026u = new Handler(looper);
                } else {
                    Assertions.checkState(looper2 == looper);
                    Assertions.checkNotNull(this.f20026u);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f20028w = c13451up1;
    }

    @Override // p000.InterfaceC8308vX
    /* renamed from: c */
    public final InterfaceC7815oX mo9253c(C8030rX c8030rX, Format format) {
        m9259k(false);
        Assertions.checkState(this.f20021p > 0);
        Assertions.checkStateNotNull(this.f20025t);
        return m9255e(this.f20025t, c8030rX, format, true);
    }

    @Override // p000.InterfaceC8308vX
    /* renamed from: d */
    public final int mo9254d(Format format) {
        m9259k(false);
        int mo6623g = ((S30) Assertions.checkNotNull(this.f20022q)).mo6623g();
        DrmInitData drmInitData = format.drmInitData;
        if (drmInitData == null) {
            if (Util.linearSearch(this.f20012g, MimeTypes.getTrackType(format.sampleMimeType)) == -1) {
                return 0;
            }
        } else if (this.f20027v == null) {
            UUID uuid = this.f20007b;
            if (m9250i(drmInitData, uuid, true).isEmpty()) {
                if (drmInitData.schemeDataCount == 1 && drmInitData.get(0).matches(C1848C.COMMON_PSSH_UUID)) {
                    Log.m10132w("DefaultDrmSessionMgr", "DrmInitData only contains common PSSH SchemeData. Assuming support for: " + uuid);
                }
                return 1;
            }
            String str = drmInitData.schemeType;
            if (str != null && !C1848C.CENC_TYPE_cenc.equals(str) && (!C1848C.CENC_TYPE_cbcs.equals(str) ? C1848C.CENC_TYPE_cbc1.equals(str) || C1848C.CENC_TYPE_cens.equals(str) : Util.SDK_INT < 25)) {
                return 1;
            }
        }
        return mo6623g;
    }

    /* renamed from: e */
    public final InterfaceC7815oX m9255e(Looper looper, C8030rX c8030rX, Format format, boolean z) {
        ArrayList arrayList;
        if (this.f20029x == null) {
            this.f20029x = new HandlerC1549XN(this, looper);
        }
        DrmInitData drmInitData = format.drmInitData;
        C1484WN c1484wn = null;
        if (drmInitData == null) {
            int trackType = MimeTypes.getTrackType(format.sampleMimeType);
            S30 s30 = (S30) Assertions.checkNotNull(this.f20022q);
            if ((s30.mo6623g() == 2 && C9794Vd0.f16381c) || Util.linearSearch(this.f20012g, trackType) == -1 || s30.mo6623g() == 1) {
                return null;
            }
            C1484WN c1484wn2 = this.f20023r;
            if (c1484wn2 == null) {
                C11663js0 c11663js0 = AbstractC12315ns0.f53588b;
                C1484WN m9257h = m9257h(C11081gG1.f45491e, true, null, z);
                this.f20018m.add(m9257h);
                this.f20023r = m9257h;
            } else {
                c1484wn2.mo6570e(null);
            }
            return this.f20023r;
        }
        if (this.f20027v == null) {
            arrayList = m9250i((DrmInitData) Assertions.checkNotNull(drmInitData), this.f20007b, false);
            if (arrayList.isEmpty()) {
                DefaultDrmSessionManager$MissingSchemeDataException defaultDrmSessionManager$MissingSchemeDataException = new DefaultDrmSessionManager$MissingSchemeDataException("Media does not support uuid: " + this.f20007b);
                Log.m10129e("DefaultDrmSessionMgr", "DRM error", defaultDrmSessionManager$MissingSchemeDataException);
                if (c8030rX != null) {
                    c8030rX.m33833d(defaultDrmSessionManager$MissingSchemeDataException);
                }
                return new S10(new DrmSession$DrmSessionException(defaultDrmSessionManager$MissingSchemeDataException, PlaybackException.ERROR_CODE_DRM_CONTENT_ERROR));
            }
        } else {
            arrayList = null;
        }
        if (this.f20011f) {
            Iterator it = this.f20018m.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                C1484WN c1484wn3 = (C1484WN) it.next();
                if (Util.areEqual(c1484wn3.f16890a, arrayList)) {
                    c1484wn = c1484wn3;
                    break;
                }
            }
        } else {
            c1484wn = this.f20024s;
        }
        if (c1484wn != null) {
            c1484wn.mo6570e(c8030rX);
            return c1484wn;
        }
        C1484WN m9257h2 = m9257h(arrayList, false, c8030rX, z);
        if (!this.f20011f) {
            this.f20024s = m9257h2;
        }
        this.f20018m.add(m9257h2);
        return m9257h2;
    }

    /* renamed from: g */
    public final C1484WN m9256g(List list, boolean z, C8030rX c8030rX) {
        Assertions.checkNotNull(this.f20022q);
        boolean z2 = this.f20013h | z;
        C1484WN c1484wn = new C1484WN(this.f20007b, this.f20022q, this.f20014i, this.f20016k, list, z2, z, this.f20027v, this.f20010e, this.f20009d, (Looper) Assertions.checkNotNull(this.f20025t), this.f20015j, (C13451up1) Assertions.checkNotNull(this.f20028w));
        c1484wn.mo6570e(c8030rX);
        if (this.f20017l != C1848C.TIME_UNSET) {
            c1484wn.mo6570e(null);
        }
        return c1484wn;
    }

    /* renamed from: h */
    public final C1484WN m9257h(List list, boolean z, C8030rX c8030rX, boolean z2) {
        C1484WN m9256g = m9256g(list, z, c8030rX);
        boolean m9249f = m9249f(m9256g);
        long j = this.f20017l;
        Set set = this.f20020o;
        if (m9249f && !set.isEmpty()) {
            AbstractC13434uj2 it = AbstractC13622vs0.m35233o(set).iterator();
            while (it.hasNext()) {
                ((InterfaceC7815oX) it.next()).mo6569d(null);
            }
            m9256g.mo6569d(c8030rX);
            if (j != C1848C.TIME_UNSET) {
                m9256g.mo6569d(null);
            }
            m9256g = m9256g(list, z, c8030rX);
        }
        if (m9249f(m9256g) && z2) {
            Set set2 = this.f20019n;
            if (!set2.isEmpty()) {
                AbstractC13434uj2 it2 = AbstractC13622vs0.m35233o(set2).iterator();
                while (it2.hasNext()) {
                    ((C1681ZN) it2.next()).release();
                }
                if (!set.isEmpty()) {
                    AbstractC13434uj2 it3 = AbstractC13622vs0.m35233o(set).iterator();
                    while (it3.hasNext()) {
                        ((InterfaceC7815oX) it3.next()).mo6569d(null);
                    }
                }
                m9256g.mo6569d(c8030rX);
                if (j != C1848C.TIME_UNSET) {
                    m9256g.mo6569d(null);
                }
                return m9256g(list, z, c8030rX);
            }
        }
        return m9256g;
    }

    /* renamed from: j */
    public final void m9258j() {
        if (this.f20022q != null && this.f20021p == 0 && this.f20018m.isEmpty() && this.f20019n.isEmpty()) {
            ((S30) Assertions.checkNotNull(this.f20022q)).release();
            this.f20022q = null;
        }
    }

    /* renamed from: k */
    public final void m9259k(boolean z) {
        if (z && this.f20025t == null) {
            Log.m10133w("DefaultDrmSessionMgr", "DefaultDrmSessionManager accessed before setPlayer(), possibly on the wrong thread.", new IllegalStateException());
            return;
        }
        if (Thread.currentThread() != ((Looper) Assertions.checkNotNull(this.f20025t)).getThread()) {
            Log.m10133w("DefaultDrmSessionMgr", "DefaultDrmSessionManager accessed on the wrong thread.\nCurrent thread: " + Thread.currentThread().getName() + "\nExpected thread: " + this.f20025t.getThread().getName(), new IllegalStateException());
        }
    }

    @Override // p000.InterfaceC8308vX
    public final void prepare() {
        S30 c1494wx;
        m9259k(true);
        int i = this.f20021p;
        this.f20021p = i + 1;
        if (i != 0) {
            return;
        }
        if (this.f20022q == null) {
            UUID uuid = this.f20007b;
            getClass();
            try {
                try {
                    try {
                        c1494wx = new C10010Zd0(uuid);
                    } catch (Exception e) {
                        throw new UnsupportedDrmException(e);
                    }
                } catch (UnsupportedSchemeException e2) {
                    throw new UnsupportedDrmException(e2);
                }
            } catch (UnsupportedDrmException unused) {
                Log.m10128e("FrameworkMediaDrm", "Failed to instantiate a FrameworkMediaDrm for uuid: " + uuid + ".");
                c1494wx = new C1494WX();
            }
            this.f20022q = c1494wx;
            c1494wx.mo6621e(new T41(this, 11));
            return;
        }
        if (this.f20017l == C1848C.TIME_UNSET) {
            return;
        }
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.f20018m;
            if (i2 >= arrayList.size()) {
                return;
            }
            ((C1484WN) arrayList.get(i2)).mo6570e(null);
            i2++;
        }
    }

    @Override // p000.InterfaceC8308vX
    public final void release() {
        m9259k(true);
        int i = this.f20021p - 1;
        this.f20021p = i;
        if (i != 0) {
            return;
        }
        if (this.f20017l != C1848C.TIME_UNSET) {
            ArrayList arrayList = new ArrayList(this.f20018m);
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                ((C1484WN) arrayList.get(i2)).mo6569d(null);
            }
        }
        AbstractC13434uj2 it = AbstractC13622vs0.m35233o(this.f20019n).iterator();
        while (it.hasNext()) {
            ((C1681ZN) it.next()).release();
        }
        m9258j();
    }
}
