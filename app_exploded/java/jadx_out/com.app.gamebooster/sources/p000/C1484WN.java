package p000;

import android.media.DeniedByServerException;
import android.media.NotProvisionedException;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.SystemClock;
import androidx.media3.common.C1848C;
import androidx.media3.common.PlaybackException;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.CopyOnWriteMultiset;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.Util;
import androidx.media3.exoplayer.drm.DefaultDrmSessionManager$MissingSchemeDataException;
import androidx.media3.exoplayer.drm.DrmSession$DrmSessionException;
import androidx.media3.exoplayer.drm.KeysExpiredException;
import androidx.media3.exoplayer.drm.UnsupportedDrmException;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;

/* renamed from: WN */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1484WN implements InterfaceC7815oX {

    /* renamed from: a */
    public final List f16890a;

    /* renamed from: b */
    public final S30 f16891b;

    /* renamed from: c */
    public final C10251bA2 f16892c;

    /* renamed from: d */
    public final K71 f16893d;

    /* renamed from: e */
    public final boolean f16894e;

    /* renamed from: f */
    public final boolean f16895f;

    /* renamed from: g */
    public final HashMap f16896g;

    /* renamed from: h */
    public final CopyOnWriteMultiset f16897h;

    /* renamed from: i */
    public final C1550XO f16898i;

    /* renamed from: j */
    public final C13451up1 f16899j;

    /* renamed from: k */
    public final C12273ne0 f16900k;

    /* renamed from: l */
    public final UUID f16901l;

    /* renamed from: m */
    public final Looper f16902m;

    /* renamed from: n */
    public final HandlerC1415VN f16903n;

    /* renamed from: o */
    public int f16904o;

    /* renamed from: p */
    public int f16905p;

    /* renamed from: q */
    public HandlerThread f16906q;

    /* renamed from: r */
    public HandlerC1288TN f16907r;

    /* renamed from: s */
    public InterfaceC0410GH f16908s;

    /* renamed from: t */
    public DrmSession$DrmSessionException f16909t;

    /* renamed from: u */
    public byte[] f16910u;

    /* renamed from: v */
    public byte[] f16911v;

    /* renamed from: w */
    public Q30 f16912w;

    /* renamed from: x */
    public R30 f16913x;

    public C1484WN(UUID uuid, S30 s30, C10251bA2 c10251bA2, K71 k71, List list, boolean z, boolean z2, byte[] bArr, HashMap hashMap, C12273ne0 c12273ne0, Looper looper, C1550XO c1550xo, C13451up1 c13451up1) {
        this.f16901l = uuid;
        this.f16892c = c10251bA2;
        this.f16893d = k71;
        this.f16891b = s30;
        this.f16894e = z;
        this.f16895f = z2;
        if (bArr != null) {
            this.f16911v = bArr;
            this.f16890a = null;
        } else {
            this.f16890a = Collections.unmodifiableList((List) Assertions.checkNotNull(list));
        }
        this.f16896g = hashMap;
        this.f16900k = c12273ne0;
        this.f16897h = new CopyOnWriteMultiset();
        this.f16898i = c1550xo;
        this.f16899j = c13451up1;
        this.f16904o = 2;
        this.f16902m = looper;
        this.f16903n = new HandlerC1415VN(this, looper);
    }

    @Override // p000.InterfaceC7815oX
    /* renamed from: a */
    public final UUID mo6566a() {
        m7920m();
        return this.f16901l;
    }

    @Override // p000.InterfaceC7815oX
    /* renamed from: b */
    public final boolean mo6567b() {
        m7920m();
        return this.f16894e;
    }

    @Override // p000.InterfaceC7815oX
    /* renamed from: c */
    public final InterfaceC0410GH mo6568c() {
        m7920m();
        return this.f16908s;
    }

    @Override // p000.InterfaceC7815oX
    /* renamed from: d */
    public final void mo6569d(C8030rX c8030rX) {
        m7920m();
        int i = this.f16905p;
        if (i <= 0) {
            Log.m10128e("DefaultDrmSession", "release() called on a session that's already fully released.");
            return;
        }
        int i2 = i - 1;
        this.f16905p = i2;
        if (i2 == 0) {
            this.f16904o = 0;
            ((HandlerC1415VN) Util.castNonNull(this.f16903n)).removeCallbacksAndMessages(null);
            HandlerC1288TN handlerC1288TN = (HandlerC1288TN) Util.castNonNull(this.f16907r);
            synchronized (handlerC1288TN) {
                handlerC1288TN.removeCallbacksAndMessages(null);
                handlerC1288TN.f14669a = true;
            }
            this.f16907r = null;
            ((HandlerThread) Util.castNonNull(this.f16906q)).quit();
            this.f16906q = null;
            this.f16908s = null;
            this.f16909t = null;
            this.f16912w = null;
            this.f16913x = null;
            byte[] bArr = this.f16910u;
            if (bArr != null) {
                this.f16891b.mo6626j(bArr);
                this.f16910u = null;
            }
        }
        if (c8030rX != null) {
            this.f16897h.remove(c8030rX);
            if (this.f16897h.count(c8030rX) == 0) {
                c8030rX.m33834e();
            }
        }
        K71 k71 = this.f16893d;
        int i3 = this.f16905p;
        C1748aO c1748aO = (C1748aO) k71.f7670b;
        if (i3 == 1 && c1748aO.f20021p > 0 && c1748aO.f20017l != C1848C.TIME_UNSET) {
            c1748aO.f20020o.add(this);
            ((Handler) Assertions.checkNotNull(c1748aO.f20026u)).postAtTime(new RunnableC7512k5(this, 27), this, SystemClock.uptimeMillis() + c1748aO.f20017l);
        } else if (i3 == 0) {
            c1748aO.f20018m.remove(this);
            if (c1748aO.f20023r == this) {
                c1748aO.f20023r = null;
            }
            if (c1748aO.f20024s == this) {
                c1748aO.f20024s = null;
            }
            C10251bA2 c10251bA2 = c1748aO.f20014i;
            HashSet hashSet = (HashSet) c10251bA2.f21691a;
            hashSet.remove(this);
            if (((C1484WN) c10251bA2.f21692b) == this) {
                c10251bA2.f21692b = null;
                if (!hashSet.isEmpty()) {
                    C1484WN c1484wn = (C1484WN) hashSet.iterator().next();
                    c10251bA2.f21692b = c1484wn;
                    c1484wn.f16913x = c1484wn.f16891b.mo6618b();
                    HandlerC1288TN handlerC1288TN2 = (HandlerC1288TN) Util.castNonNull(c1484wn.f16907r);
                    Object checkNotNull = Assertions.checkNotNull(c1484wn.f16913x);
                    handlerC1288TN2.getClass();
                    handlerC1288TN2.obtainMessage(1, new C1352UN(YP0.f18562b.getAndIncrement(), true, SystemClock.elapsedRealtime(), checkNotNull)).sendToTarget();
                }
            }
            if (c1748aO.f20017l != C1848C.TIME_UNSET) {
                ((Handler) Assertions.checkNotNull(c1748aO.f20026u)).removeCallbacksAndMessages(this);
                c1748aO.f20020o.remove(this);
            }
        }
        c1748aO.m9258j();
    }

    @Override // p000.InterfaceC7815oX
    /* renamed from: e */
    public final void mo6570e(C8030rX c8030rX) {
        m7920m();
        if (this.f16905p < 0) {
            Log.m10128e("DefaultDrmSession", "Session reference count less than zero: " + this.f16905p);
            this.f16905p = 0;
        }
        CopyOnWriteMultiset copyOnWriteMultiset = this.f16897h;
        if (c8030rX != null) {
            copyOnWriteMultiset.add(c8030rX);
        }
        int i = this.f16905p + 1;
        this.f16905p = i;
        if (i == 1) {
            Assertions.checkState(this.f16904o == 2);
            HandlerThread handlerThread = new HandlerThread("ExoPlayer:DrmRequestHandler");
            this.f16906q = handlerThread;
            handlerThread.start();
            this.f16907r = new HandlerC1288TN(this, this.f16906q.getLooper());
            if (m7918k()) {
                m7914g(true);
            }
        } else if (c8030rX != null && m7915h() && copyOnWriteMultiset.count(c8030rX) == 1) {
            c8030rX.m33832c(this.f16904o);
        }
        C1748aO c1748aO = (C1748aO) this.f16893d.f7670b;
        if (c1748aO.f20017l != C1848C.TIME_UNSET) {
            c1748aO.f20020o.remove(this);
            ((Handler) Assertions.checkNotNull(c1748aO.f20026u)).removeCallbacksAndMessages(this);
        }
    }

    @Override // p000.InterfaceC7815oX
    /* renamed from: f */
    public final boolean mo6571f(String str) {
        m7920m();
        return this.f16891b.mo6629m(str, (byte[]) Assertions.checkStateNotNull(this.f16910u));
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:39|40|41|(6:43|44|45|46|(1:48)|50)|53|44|45|46|(0)|50) */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0078 A[Catch: NumberFormatException -> 0x007c, TRY_LEAVE, TryCatch #3 {NumberFormatException -> 0x007c, blocks: (B:46:0x0070, B:48:0x0078), top: B:45:0x0070 }] */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m7914g(boolean r10) {
        /*
            r9 = this;
            boolean r0 = r9.f16895f
            if (r0 == 0) goto L6
            goto Le6
        L6:
            byte[] r0 = r9.f16910u
            java.lang.Object r0 = androidx.media3.common.util.Util.castNonNull(r0)
            byte[] r0 = (byte[]) r0
            byte[] r1 = r9.f16911v
            if (r1 != 0) goto L17
            r1 = 1
            r9.m7919l(r1, r0, r10)
            return
        L17:
            int r1 = r9.f16904o
            r2 = 4
            if (r1 == r2) goto L30
            r1 = 1
            S30 r3 = r9.f16891b     // Catch: java.lang.NoSuchMethodError -> L27 java.lang.Exception -> L29
            byte[] r4 = r9.f16910u     // Catch: java.lang.NoSuchMethodError -> L27 java.lang.Exception -> L29
            byte[] r5 = r9.f16911v     // Catch: java.lang.NoSuchMethodError -> L27 java.lang.Exception -> L29
            r3.mo6620d(r4, r5)     // Catch: java.lang.NoSuchMethodError -> L27 java.lang.Exception -> L29
            goto L2e
        L27:
            r3 = move-exception
            goto L2a
        L29:
            r3 = move-exception
        L2a:
            r9.m7916i(r1, r3)
            r1 = 0
        L2e:
            if (r1 == 0) goto Le6
        L30:
            java.util.UUID r1 = androidx.media3.common.C1848C.WIDEVINE_UUID
            java.util.UUID r3 = r9.f16901l
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L40
            r3 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            goto L9d
        L40:
            r9.m7920m()
            byte[] r1 = r9.f16910u
            r3 = 0
            if (r1 != 0) goto L4a
            r1 = r3
            goto L50
        L4a:
            S30 r4 = r9.f16891b
            java.util.Map r1 = r4.mo6617a(r1)
        L50:
            if (r1 != 0) goto L53
            goto L83
        L53:
            android.util.Pair r3 = new android.util.Pair
            java.lang.String r4 = "LicenseDurationRemaining"
            r5 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            java.lang.Object r4 = r1.get(r4)     // Catch: java.lang.NumberFormatException -> L69
            java.lang.String r4 = (java.lang.String) r4     // Catch: java.lang.NumberFormatException -> L69
            if (r4 == 0) goto L69
            long r7 = java.lang.Long.parseLong(r4)     // Catch: java.lang.NumberFormatException -> L69
            goto L6a
        L69:
            r7 = r5
        L6a:
            java.lang.Long r4 = java.lang.Long.valueOf(r7)
            java.lang.String r7 = "PlaybackDurationRemaining"
            java.lang.Object r1 = r1.get(r7)     // Catch: java.lang.NumberFormatException -> L7c
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.NumberFormatException -> L7c
            if (r1 == 0) goto L7c
            long r5 = java.lang.Long.parseLong(r1)     // Catch: java.lang.NumberFormatException -> L7c
        L7c:
            java.lang.Long r1 = java.lang.Long.valueOf(r5)
            r3.<init>(r4, r1)
        L83:
            java.lang.Object r1 = androidx.media3.common.util.Assertions.checkNotNull(r3)
            android.util.Pair r1 = (android.util.Pair) r1
            java.lang.Object r3 = r1.first
            java.lang.Long r3 = (java.lang.Long) r3
            long r3 = r3.longValue()
            java.lang.Object r1 = r1.second
            java.lang.Long r1 = (java.lang.Long) r1
            long r5 = r1.longValue()
            long r3 = java.lang.Math.min(r3, r5)
        L9d:
            r5 = 60
            int r1 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            r5 = 2
            if (r1 > 0) goto Lbb
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Offline license has expired or will expire soon. Remaining seconds: "
            r1.<init>(r2)
            r1.append(r3)
            java.lang.String r1 = r1.toString()
            java.lang.String r2 = "DefaultDrmSession"
            androidx.media3.common.util.Log.m10126d(r2, r1)
            r9.m7919l(r5, r0, r10)
            return
        Lbb:
            r0 = 0
            int r10 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r10 > 0) goto Lca
            androidx.media3.exoplayer.drm.KeysExpiredException r10 = new androidx.media3.exoplayer.drm.KeysExpiredException
            r10.<init>()
            r9.m7916i(r5, r10)
            return
        Lca:
            r9.f16904o = r2
            androidx.media3.common.util.CopyOnWriteMultiset r10 = r9.f16897h
            java.util.Set r10 = r10.elementSet()
            java.util.Iterator r10 = r10.iterator()
        Ld6:
            boolean r0 = r10.hasNext()
            if (r0 == 0) goto Le6
            java.lang.Object r0 = r10.next()
            rX r0 = (p000.C8030rX) r0
            r0.m33831b()
            goto Ld6
        Le6:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C1484WN.m7914g(boolean):void");
    }

    @Override // p000.InterfaceC7815oX
    public final DrmSession$DrmSessionException getError() {
        m7920m();
        if (this.f16904o == 1) {
            return this.f16909t;
        }
        return null;
    }

    @Override // p000.InterfaceC7815oX
    public final int getState() {
        m7920m();
        return this.f16904o;
    }

    /* renamed from: h */
    public final boolean m7915h() {
        int i = this.f16904o;
        return i == 3 || i == 4;
    }

    /* renamed from: i */
    public final void m7916i(int i, Throwable th) {
        int i2;
        int i3 = Util.SDK_INT;
        if (i3 < 21 || !AbstractC8443xX.m35771a(th)) {
            if (i3 < 23 || !AbstractC8511yX.m36111a(th)) {
                if (!(th instanceof NotProvisionedException) && !AbstractC12586pY0.m33294v(th)) {
                    if (th instanceof DeniedByServerException) {
                        i2 = PlaybackException.ERROR_CODE_DRM_DEVICE_REVOKED;
                    } else if (th instanceof UnsupportedDrmException) {
                        i2 = PlaybackException.ERROR_CODE_DRM_SCHEME_UNSUPPORTED;
                    } else if (th instanceof DefaultDrmSessionManager$MissingSchemeDataException) {
                        i2 = PlaybackException.ERROR_CODE_DRM_CONTENT_ERROR;
                    } else if (th instanceof KeysExpiredException) {
                        i2 = PlaybackException.ERROR_CODE_DRM_LICENSE_EXPIRED;
                    } else if (i != 1) {
                        if (i == 2) {
                            i2 = PlaybackException.ERROR_CODE_DRM_LICENSE_ACQUISITION_FAILED;
                        } else if (i != 3) {
                            throw new IllegalArgumentException();
                        }
                    }
                }
                i2 = 6002;
            }
            i2 = 6006;
        } else {
            i2 = AbstractC8443xX.m35772b(th);
        }
        this.f16909t = new DrmSession$DrmSessionException(th, i2);
        Log.m10129e("DefaultDrmSession", "DRM session error", th);
        if (th instanceof Exception) {
            Iterator it = this.f16897h.elementSet().iterator();
            while (it.hasNext()) {
                ((C8030rX) it.next()).m33833d((Exception) th);
            }
        } else {
            if (!(th instanceof Error)) {
                throw new IllegalStateException("Unexpected Throwable subclass", th);
            }
            if (!AbstractC12586pY0.m33295w(th) && !AbstractC12586pY0.m33294v(th)) {
                throw ((Error) th);
            }
        }
        if (this.f16904o != 4) {
            this.f16904o = 1;
        }
    }

    /* renamed from: j */
    public final void m7917j(boolean z, Throwable th) {
        if ((th instanceof NotProvisionedException) || AbstractC12586pY0.m33294v(th)) {
            this.f16892c.m10607S(this);
        } else {
            m7916i(z ? 1 : 2, th);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x004f  */
    /* renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean m7918k() {
        /*
            r5 = this;
            bA2 r0 = r5.f16892c
            S30 r1 = r5.f16891b
            boolean r2 = r5.m7915h()
            r3 = 1
            if (r2 == 0) goto Lc
            return r3
        Lc:
            byte[] r2 = r1.mo6619c()     // Catch: java.lang.NoSuchMethodError -> L42 java.lang.Exception -> L44 android.media.NotProvisionedException -> L53
            r5.f16910u = r2     // Catch: java.lang.NoSuchMethodError -> L42 java.lang.Exception -> L44 android.media.NotProvisionedException -> L53
            up1 r4 = r5.f16899j     // Catch: java.lang.NoSuchMethodError -> L42 java.lang.Exception -> L44 android.media.NotProvisionedException -> L53
            r1.mo6624h(r2, r4)     // Catch: java.lang.NoSuchMethodError -> L42 java.lang.Exception -> L44 android.media.NotProvisionedException -> L53
            byte[] r2 = r5.f16910u     // Catch: java.lang.NoSuchMethodError -> L42 java.lang.Exception -> L44 android.media.NotProvisionedException -> L53
            GH r1 = r1.mo6625i(r2)     // Catch: java.lang.NoSuchMethodError -> L42 java.lang.Exception -> L44 android.media.NotProvisionedException -> L53
            r5.f16908s = r1     // Catch: java.lang.NoSuchMethodError -> L42 java.lang.Exception -> L44 android.media.NotProvisionedException -> L53
            r1 = 3
            r5.f16904o = r1     // Catch: java.lang.NoSuchMethodError -> L42 java.lang.Exception -> L44 android.media.NotProvisionedException -> L53
            androidx.media3.common.util.CopyOnWriteMultiset r2 = r5.f16897h     // Catch: java.lang.NoSuchMethodError -> L42 java.lang.Exception -> L44 android.media.NotProvisionedException -> L53
            java.util.Set r2 = r2.elementSet()     // Catch: java.lang.NoSuchMethodError -> L42 java.lang.Exception -> L44 android.media.NotProvisionedException -> L53
            java.util.Iterator r2 = r2.iterator()     // Catch: java.lang.NoSuchMethodError -> L42 java.lang.Exception -> L44 android.media.NotProvisionedException -> L53
        L2c:
            boolean r4 = r2.hasNext()     // Catch: java.lang.NoSuchMethodError -> L42 java.lang.Exception -> L44 android.media.NotProvisionedException -> L53
            if (r4 == 0) goto L3c
            java.lang.Object r4 = r2.next()     // Catch: java.lang.NoSuchMethodError -> L42 java.lang.Exception -> L44 android.media.NotProvisionedException -> L53
            rX r4 = (p000.C8030rX) r4     // Catch: java.lang.NoSuchMethodError -> L42 java.lang.Exception -> L44 android.media.NotProvisionedException -> L53
            r4.m33832c(r1)     // Catch: java.lang.NoSuchMethodError -> L42 java.lang.Exception -> L44 android.media.NotProvisionedException -> L53
            goto L2c
        L3c:
            byte[] r1 = r5.f16910u     // Catch: java.lang.NoSuchMethodError -> L42 java.lang.Exception -> L44 android.media.NotProvisionedException -> L53
            androidx.media3.common.util.Assertions.checkNotNull(r1)     // Catch: java.lang.NoSuchMethodError -> L42 java.lang.Exception -> L44 android.media.NotProvisionedException -> L53
            return r3
        L42:
            r1 = move-exception
            goto L45
        L44:
            r1 = move-exception
        L45:
            boolean r2 = p000.AbstractC12586pY0.m33294v(r1)
            if (r2 == 0) goto L4f
            r0.m10607S(r5)
            goto L56
        L4f:
            r5.m7916i(r3, r1)
            goto L56
        L53:
            r0.m10607S(r5)
        L56:
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C1484WN.m7918k():boolean");
    }

    /* renamed from: l */
    public final void m7919l(int i, byte[] bArr, boolean z) {
        try {
            this.f16912w = this.f16891b.mo6628l(bArr, this.f16890a, i, this.f16896g);
            HandlerC1288TN handlerC1288TN = (HandlerC1288TN) Util.castNonNull(this.f16907r);
            Object checkNotNull = Assertions.checkNotNull(this.f16912w);
            handlerC1288TN.getClass();
            handlerC1288TN.obtainMessage(2, new C1352UN(YP0.f18562b.getAndIncrement(), z, SystemClock.elapsedRealtime(), checkNotNull)).sendToTarget();
        } catch (Exception | NoSuchMethodError e) {
            m7917j(true, e);
        }
    }

    /* renamed from: m */
    public final void m7920m() {
        Thread currentThread = Thread.currentThread();
        Looper looper = this.f16902m;
        if (currentThread != looper.getThread()) {
            Log.m10133w("DefaultDrmSession", "DefaultDrmSession accessed on the wrong thread.\nCurrent thread: " + Thread.currentThread().getName() + "\nExpected thread: " + looper.getThread().getName(), new IllegalStateException());
        }
    }
}
