package p000;

import android.content.ClipData;
import android.content.ContentResolver;
import android.content.res.AssetManager;
import android.database.Cursor;
import android.graphics.Rect;
import android.net.Network;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Looper;
import android.provider.MediaStore;
import android.util.Log;
import android.view.ContentInfo;
import androidx.fragment.app.AbstractC1831x;
import androidx.fragment.app.C1808a;
import androidx.fragment.app.FragmentActivity;
import com.adjust.sdk.OnAmazonAdIdReadListener;
import com.facebook.fresco.animation.factory.AnimatedFactoryV2Impl;
import com.facebook.react.bridge.Callback;
import com.facebook.react.bridge.UiThreadUtil;
import com.ironsource.C5126m4;
import io.sentry.android.core.AbstractC6925S;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.concurrent.Executor;

/* renamed from: O5 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public class C0941O5 implements InterfaceC8762Ca2, OnAmazonAdIdReadListener, InterfaceC8247uc, W01, InterfaceC8522yi, InterfaceC1587Xy, InterfaceC1216SE, InterfaceC10955fZ0, InterfaceC8799Cs1, InterfaceC10988fk1, DO1 {

    /* renamed from: c */
    public static final C0941O5 f10637c = new C0941O5(new float[]{0.8951f, -0.7502f, 0.0389f, 0.2664f, 1.7135f, -0.0685f, -0.1614f, 0.0367f, 1.0296f}, 0);

    /* renamed from: d */
    public static final String[] f10638d = {"_data"};

    /* renamed from: a */
    public final /* synthetic */ int f10639a;

    /* renamed from: b */
    public final Object f10640b;

    public /* synthetic */ C0941O5(Object obj, int i) {
        this.f10639a = i;
        this.f10640b = obj;
    }

    /* renamed from: p */
    public static String m5146p(int i, int i2, String str) {
        return i + '-' + i2 + '-' + str;
    }

    /* renamed from: v */
    public static Object m5147v(C0941O5 c0941o5, String str, Network network, AbstractC0017AF abstractC0017AF, int i) {
        if ((i & 8) != 0) {
            network = null;
        }
        Network network2 = network;
        c0941o5.getClass();
        C0027AP c0027ap = AbstractC0624JU.f7176a;
        return AbstractC13263th0.m34711c0(ExecutorC0554IO.f6345b, new U71(network2, 1000, str, c0941o5, null), abstractC0017AF);
    }

    @Override // p000.InterfaceC10955fZ0
    /* renamed from: C */
    public void mo5148C(Object obj) {
        ((X81) this.f10640b).getClass();
    }

    @Override // p000.InterfaceC10955fZ0
    /* renamed from: E */
    public void mo5149E(Object obj) {
        ((X81) this.f10640b).getClass();
    }

    @Override // p000.W01
    /* renamed from: G */
    public V01 mo8G(C1320Ts c1320Ts) {
        return new C8587zi(0, (AssetManager) this.f10640b, this);
    }

    @Override // p000.InterfaceC1216SE
    /* renamed from: a */
    public void mo5150a(Uri uri) {
        ((ContentInfo.Builder) this.f10640b).setLinkUri(uri);
    }

    @Override // p000.InterfaceC8762Ca2
    /* renamed from: b */
    public Cursor mo1257b(Uri uri) {
        String lastPathSegment = uri.getLastPathSegment();
        return ((ContentResolver) this.f10640b).query(MediaStore.Video.Thumbnails.EXTERNAL_CONTENT_URI, f10638d, "kind = 1 AND video_id = ?", new String[]{lastPathSegment}, null);
    }

    @Override // p000.InterfaceC1216SE
    public C1406VE build() {
        ContentInfo build;
        build = ((ContentInfo.Builder) this.f10640b).build();
        return new C1406VE(new T41(build));
    }

    @Override // p000.InterfaceC10988fk1
    /* renamed from: c */
    public void mo5151c(boolean z) {
        UiThreadUtil.runOnUiThread(new RunnableC7710n(this, z, 5));
    }

    @Override // p000.InterfaceC1587Xy
    /* renamed from: d */
    public void mo5152d(BT1 bt1, Throwable th) {
        ((TA1) this.f10640b).getClass();
        AbstractC10379bz0.m10865q(bt1, "reference");
        Object m642a = bt1.m642a();
        AbstractC13498v50.m35075u("Fresco", "Finalized without closing: %x %x (type = %s).\nStack:\n%s", Integer.valueOf(System.identityHashCode(this)), Integer.valueOf(System.identityHashCode(bt1)), m642a != null ? m642a.getClass().getName() : "<value is null>", th == null ? "" : Log.getStackTraceString(th));
    }

    @Override // p000.InterfaceC10955fZ0
    /* renamed from: e */
    public void mo5153e(Object obj) {
        ((X81) this.f10640b).getClass();
    }

    @Override // p000.InterfaceC1216SE
    /* renamed from: f */
    public void mo5154f(int i) {
        ((ContentInfo.Builder) this.f10640b).setFlags(i);
    }

    @Override // p000.InterfaceC8247uc
    /* renamed from: g */
    public C8183tc mo5155g(C0173Cc c0173Cc, Rect rect) {
        AnimatedFactoryV2Impl animatedFactoryV2Impl = (AnimatedFactoryV2Impl) this.f10640b;
        if (animatedFactoryV2Impl.f26672g == null) {
            animatedFactoryV2Impl.f26672g = new Z81(11);
        }
        return new C8183tc(animatedFactoryV2Impl.f26672g, c0173Cc, rect, animatedFactoryV2Impl.f26669d);
    }

    @Override // p000.InterfaceC1587Xy
    /* renamed from: h */
    public void mo5156h() {
        ((TA1) this.f10640b).getClass();
    }

    @Override // p000.InterfaceC8522yi
    /* renamed from: i */
    public InterfaceC8493yJ mo5157i(AssetManager assetManager, String str) {
        return new V60(assetManager, str, 0);
    }

    /* renamed from: j */
    public void mo5158j(int i, C1592Y2 c1592y2, String str, Bundle bundle) {
    }

    /* renamed from: k */
    public void m5159k(C7632lo c7632lo, C1320Ts c1320Ts) {
        AbstractC1831x abstractC1831x = (AbstractC1831x) this.f10640b;
        if (abstractC1831x == null) {
            AbstractC6925S.m30751h("BiometricPromptCompat", "Unable to start authentication. Client fragment manager was null.");
            return;
        }
        if (abstractC1831x.m9855Q()) {
            AbstractC6925S.m30751h("BiometricPromptCompat", "Unable to start authentication. Called after onSaveInstanceState().");
            return;
        }
        AbstractC1831x abstractC1831x2 = (AbstractC1831x) this.f10640b;
        C6587fo c6587fo = (C6587fo) abstractC1831x2.m9848E("androidx.biometric.BiometricFragment");
        if (c6587fo == null) {
            c6587fo = new C6587fo();
            C1808a c1808a = new C1808a(abstractC1831x2);
            c1808a.mo9803c(0, c6587fo, "androidx.biometric.BiometricFragment", 1);
            c1808a.m9806h(true, true);
            abstractC1831x2.m9898z(true);
            abstractC1831x2.m9849G();
        }
        FragmentActivity activity = c6587fo.getActivity();
        if (activity == null) {
            AbstractC6925S.m30751h("BiometricFragment", "Not launching prompt. Client activity was null.");
            return;
        }
        C7914po c7914po = c6587fo.f45209b;
        c7914po.f55084c = c7632lo;
        int i = c7632lo.f51838f;
        if (i == 0) {
            i = c1320Ts != null ? 15 : 255;
        }
        if (Build.VERSION.SDK_INT < 30 && i == 15 && c1320Ts == null) {
            c7914po.f55085d = AbstractC12602pe0.m33376o();
        } else {
            c7914po.f55085d = c1320Ts;
        }
        if (c6587fo.m29634j()) {
            c6587fo.f45209b.f55089h = c6587fo.getString(2131951787);
        } else {
            c6587fo.f45209b.f55089h = null;
        }
        if (c6587fo.m29634j() && C0495HS.m3151A(activity).m3184p(255) != 0) {
            c6587fo.f45209b.f55092k = true;
            c6587fo.m29636l();
        } else if (c6587fo.f45209b.f55094m) {
            c6587fo.f45208a.postDelayed(new RunnableC6520eo(c6587fo), 600L);
        } else {
            c6587fo.m29641q();
        }
    }

    /* renamed from: l */
    public void m5160l() {
        AbstractC1831x abstractC1831x = (AbstractC1831x) this.f10640b;
        if (abstractC1831x == null) {
            AbstractC6925S.m30751h("BiometricPromptCompat", "Unable to start authentication. Client fragment manager was null.");
            return;
        }
        C6587fo c6587fo = (C6587fo) abstractC1831x.m9848E("androidx.biometric.BiometricFragment");
        if (c6587fo == null) {
            AbstractC6925S.m30751h("BiometricPromptCompat", "Unable to cancel authentication. BiometricFragment not found.");
        } else {
            c6587fo.m29632h(3);
        }
    }

    /* renamed from: m */
    public C1592Y2 mo5161m(int i) {
        return null;
    }

    /* renamed from: n */
    public C1592Y2 mo5162n(int i) {
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* renamed from: o */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object m5163o(java.lang.String r6, p000.AbstractC0017AF r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof p000.S71
            if (r0 == 0) goto L13
            r0 = r7
            S71 r0 = (p000.S71) r0
            int r1 = r0.f13670h
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f13670h = r1
            goto L18
        L13:
            S71 r0 = new S71
            r0.<init>(r5, r7)
        L18:
            java.lang.Object r7 = r0.f13668f
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r0.f13670h
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            p000.AbstractC13426uh0.m34954S(r7)
            goto L70
        L27:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L2f:
            p000.AbstractC13426uh0.m34954S(r7)
            java.lang.Object r7 = r5.f10640b
            v42 r7 = (p000.C13497v42) r7
            java.lang.Object r7 = r7.getValue()
            com.marsounjan.icmp4a.b r7 = (com.marsounjan.icmp4a.C5469b) r7
            r0.f13670h = r3
            r7.getClass()
            Dp0 r2 = new Dp0
            r2.<init>(r6)
            java.lang.Integer r6 = new java.lang.Integer
            r6.<init>(r3)
            int r3 = r6.intValue()
            if (r3 <= 0) goto La7
            com.marsounjan.icmp4a.a r3 = new com.marsounjan.icmp4a.a
            r4 = 0
            r3.<init>(r2, r7, r6, r4)
            st r6 = new st
            r7 = -2
            cr r2 = p000.EnumC6392cr.f42842a
            p00 r4 = p000.C12505p00.f54523a
            r6.<init>(r3, r4, r7, r2)
            AP r7 = p000.AbstractC0624JU.f7176a
            IO r7 = p000.ExecutorC0554IO.f6345b
            y90 r6 = p000.C90.m1055G(r6, r7)
            java.lang.Object r7 = p000.C90.m1051C(r6, r0)
            if (r7 != r1) goto L70
            return r1
        L70:
            Cp0 r7 = (p000.C8792Cp0) r7
            Cg2 r6 = r7.f2231f
            boolean r7 = r6 instanceof p000.C8738Bp0
            if (r7 == 0) goto L8b
            Bp0 r6 = (p000.C8738Bp0) r6
            long r6 = r6.f1310i
            double r6 = (double) r6
            r0 = 4621819117588971520(0x4024000000000000, double:10.0)
            double r6 = r6 * r0
            double r6 = java.lang.Math.rint(r6)
            double r6 = r6 / r0
            java.lang.Double r0 = new java.lang.Double
            r0.<init>(r6)
            return r0
        L8b:
            boolean r7 = r6 instanceof p000.AbstractC8684Ap0
            if (r7 == 0) goto La1
            java.lang.Exception r7 = new java.lang.Exception
            Ap0 r6 = (p000.AbstractC8684Ap0) r6
            java.lang.String r6 = r6.mo321t0()
            java.lang.String r0 = "Ping failed: "
            java.lang.String r6 = p000.AbstractC8323vk.m35202m(r0, r6)
            r7.<init>(r6)
            throw r7
        La1:
            kotlin.NoWhenBranchMatchedException r6 = new kotlin.NoWhenBranchMatchedException
            r6.<init>()
            throw r6
        La7:
            java.lang.IllegalArgumentException r6 = new java.lang.IllegalArgumentException
            java.lang.String r7 = "packet count must be null (infinite ping) or > 0"
            r6.<init>(r7)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C0941O5.m5163o(java.lang.String, AF):java.lang.Object");
    }

    @Override // com.adjust.sdk.OnAmazonAdIdReadListener
    public void onAmazonAdIdRead(String str) {
        Callback callback = (Callback) this.f10640b;
        if (callback != null) {
            callback.invoke(str);
        }
    }

    /* renamed from: q */
    public boolean mo5164q(int i, int i2, Bundle bundle) {
        return false;
    }

    /* renamed from: r */
    public synchronized void m5165r(C8774Cg0 c8774Cg0) {
        c8774Cg0.f2129b = null;
        c8774Cg0.f2130c = null;
        ((ArrayDeque) this.f10640b).offer(c8774Cg0);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(5:(2:3|(6:5|6|7|(1:(1:(4:11|12|13|14)(2:17|18))(2:19|20))(3:24|(2:26|(2:28|29))|30)|21|22))|7|(0)(0)|21|22) */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x006c, code lost:
    
        if (r10 == r1) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x003d, code lost:
    
        r8 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x005f, code lost:
    
        throw r8;
     */
    /* JADX WARN: Removed duplicated region for block: B:24:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    /* renamed from: s */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object m5166s(java.lang.String r8, boolean r9, p000.AbstractC0017AF r10) {
        /*
            r7 = this;
            boolean r0 = r10 instanceof p000.T71
            if (r0 == 0) goto L13
            r0 = r10
            T71 r0 = (p000.T71) r0
            int r1 = r0.f14446j
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f14446j = r1
            goto L18
        L13:
            T71 r0 = new T71
            r0.<init>(r7, r10)
        L18:
            java.lang.Object r10 = r0.f14444h
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r0.f14446j
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L3f
            if (r2 == r5) goto L35
            if (r2 != r4) goto L2d
            p000.AbstractC13426uh0.m34954S(r10)     // Catch: java.util.concurrent.CancellationException -> L2b java.lang.Exception -> L7d
            goto L6f
        L2b:
            r8 = move-exception
            goto L7e
        L2d:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L35:
            boolean r9 = r0.f14443g
            java.lang.String r8 = r0.f14442f
            p000.AbstractC13426uh0.m34954S(r10)     // Catch: java.util.concurrent.CancellationException -> L3d java.lang.Exception -> L60
            goto L51
        L3d:
            r8 = move-exception
            goto L5f
        L3f:
            p000.AbstractC13426uh0.m34954S(r10)
            if (r9 != 0) goto L60
            r0.f14442f = r8     // Catch: java.util.concurrent.CancellationException -> L3d java.lang.Exception -> L60
            r0.f14443g = r9     // Catch: java.util.concurrent.CancellationException -> L3d java.lang.Exception -> L60
            r0.f14446j = r5     // Catch: java.util.concurrent.CancellationException -> L3d java.lang.Exception -> L60
            java.lang.Object r10 = r7.m5163o(r8, r0)     // Catch: java.util.concurrent.CancellationException -> L3d java.lang.Exception -> L60
            if (r10 != r1) goto L51
            goto L6e
        L51:
            java.lang.Number r10 = (java.lang.Number) r10     // Catch: java.util.concurrent.CancellationException -> L3d java.lang.Exception -> L60
            double r5 = r10.doubleValue()     // Catch: java.util.concurrent.CancellationException -> L3d java.lang.Exception -> L60
            java.lang.String r10 = "ICMP"
            el0 r2 = new el0     // Catch: java.util.concurrent.CancellationException -> L3d java.lang.Exception -> L60
            r2.<init>(r5, r10)     // Catch: java.util.concurrent.CancellationException -> L3d java.lang.Exception -> L60
            return r2
        L5f:
            throw r8
        L60:
            r0.f14442f = r3     // Catch: java.util.concurrent.CancellationException -> L2b java.lang.Exception -> L7d
            r0.f14443g = r9     // Catch: java.util.concurrent.CancellationException -> L2b java.lang.Exception -> L7d
            r0.f14446j = r4     // Catch: java.util.concurrent.CancellationException -> L2b java.lang.Exception -> L7d
            r9 = 14
            java.lang.Object r10 = m5147v(r7, r8, r3, r0, r9)     // Catch: java.util.concurrent.CancellationException -> L2b java.lang.Exception -> L7d
            if (r10 != r1) goto L6f
        L6e:
            return r1
        L6f:
            java.lang.Number r10 = (java.lang.Number) r10     // Catch: java.util.concurrent.CancellationException -> L2b java.lang.Exception -> L7d
            double r8 = r10.doubleValue()     // Catch: java.util.concurrent.CancellationException -> L2b java.lang.Exception -> L7d
            java.lang.String r10 = "TCP"
            el0 r0 = new el0     // Catch: java.util.concurrent.CancellationException -> L2b java.lang.Exception -> L7d
            r0.<init>(r8, r10)     // Catch: java.util.concurrent.CancellationException -> L2b java.lang.Exception -> L7d
            r3 = r0
        L7d:
            return r3
        L7e:
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C0941O5.m5166s(java.lang.String, boolean, AF):java.lang.Object");
    }

    @Override // p000.InterfaceC1216SE
    public void setExtras(Bundle bundle) {
        ((ContentInfo.Builder) this.f10640b).setExtras(bundle);
    }

    /* renamed from: t */
    public synchronized boolean m5167t(int i) {
        if (i < 0) {
            return false;
        }
        int i2 = i / 8;
        int i3 = 1 << (i % 8);
        byte[] bArr = (byte[]) this.f10640b;
        byte b = bArr[i2];
        if ((b & i3) != 0) {
            return false;
        }
        bArr[i2] = (byte) (i3 | b);
        return true;
    }

    public String toString() {
        switch (this.f10639a) {
            case 0:
                return "Bradford";
            default:
                return super.toString();
        }
    }

    /* renamed from: u */
    public synchronized int m5168u(int i) {
        for (int i2 = 0; i2 < 16384; i2++) {
            try {
                if (m5167t(i)) {
                    return i;
                }
                i = (i + 1) % 16384;
            } catch (Throwable th) {
                throw th;
            }
        }
        synchronized (this) {
            int i3 = 0;
            while (true) {
                byte[] bArr = (byte[]) this.f10640b;
                if (i3 < bArr.length) {
                    bArr[i3] = 0;
                    i3++;
                } else {
                    m5167t(i);
                }
            }
        }
        return i;
    }

    public C0941O5(ArrayList arrayList) {
        this.f10639a = 19;
        this.f10640b = Collections.unmodifiableList(arrayList);
    }

    public C0941O5(U81 u81) {
        this.f10639a = 14;
        this.f10640b = new C6762iU(Boolean.FALSE, 1);
    }

    public C0941O5(int i) {
        this.f10639a = i;
        int i2 = 0;
        switch (i) {
            case 8:
                char[] cArr = AbstractC10992fl2.f45181a;
                this.f10640b = new ArrayDeque(0);
                break;
            case 12:
                this.f10640b = new byte[2048];
                break;
            case 13:
                this.f10640b = AbstractC12602pe0.m33375n(Looper.getMainLooper());
                break;
            case 17:
                this.f10640b = new HashMap();
                break;
            case 22:
                this.f10640b = AbstractC13019s81.m34078U(new R71(i2));
                break;
            case 27:
                this.f10640b = new LinkedHashMap();
                break;
            default:
                this.f10640b = new C1659Z2(this);
                break;
        }
    }

    public C0941O5(long[] jArr) {
        C13493v31 c13493v31;
        this.f10639a = 29;
        if (jArr != null) {
            long[] copyOf = Arrays.copyOf(jArr, jArr.length);
            c13493v31 = new C13493v31(copyOf.length);
            int i = c13493v31.f58827b;
            if (i >= 0) {
                if (copyOf.length != 0) {
                    int length = copyOf.length + i;
                    long[] jArr2 = c13493v31.f58826a;
                    if (jArr2.length < length) {
                        long[] copyOf2 = Arrays.copyOf(jArr2, Math.max(length, (jArr2.length * 3) / 2));
                        AbstractC10379bz0.m10864p(copyOf2, "copyOf(...)");
                        c13493v31.f58826a = copyOf2;
                    }
                    long[] jArr3 = c13493v31.f58826a;
                    int i2 = c13493v31.f58827b;
                    if (i != i2) {
                        AbstractC7626li.m32290i0(jArr3, jArr3, copyOf.length + i, i, i2);
                    }
                    AbstractC7626li.m32290i0(copyOf, jArr3, i, 0, copyOf.length);
                    c13493v31.f58827b += copyOf.length;
                }
            } else {
                FB1.m2133G0("");
                throw null;
            }
        } else {
            c13493v31 = new C13493v31(16);
        }
        this.f10640b = c13493v31;
    }

    public C0941O5(ClipData clipData, int i) {
        this.f10639a = 11;
        this.f10640b = AbstractC1151RE.m6301q(clipData, i);
    }

    public C0941O5(FragmentActivity fragmentActivity, Executor executor, AbstractC0677K8 abstractC0677K8) {
        this.f10639a = 7;
        if (executor != null) {
            AbstractC1831x supportFragmentManager = fragmentActivity.getSupportFragmentManager();
            C13286to2 viewModelStore = fragmentActivity.getViewModelStore();
            InterfaceC12960ro2 defaultViewModelProviderFactory = fragmentActivity.getDefaultViewModelProviderFactory();
            AbstractC8161tH defaultViewModelCreationExtras = fragmentActivity.getDefaultViewModelCreationExtras();
            AbstractC10379bz0.m10865q(viewModelStore, C5126m4.i.f35951X);
            AbstractC10379bz0.m10865q(defaultViewModelProviderFactory, "factory");
            AbstractC10379bz0.m10865q(defaultViewModelCreationExtras, "defaultCreationExtras");
            RQ1 rq1 = new RQ1(viewModelStore, defaultViewModelProviderFactory, defaultViewModelCreationExtras);
            XD0 m34068K = AbstractC13019s81.m34068K(C7914po.class);
            String mo8167h = m34068K.mo8167h();
            if (mo8167h != null) {
                C7914po c7914po = (C7914po) rq1.m6389g("androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(mo8167h), m34068K);
                this.f10640b = supportFragmentManager;
                c7914po.f55082a = executor;
                c7914po.f55083b = abstractC0677K8;
                return;
            }
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        throw new IllegalArgumentException("Executor must not be null.");
    }
}
