package p000;

import android.R;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.SharedPreferences;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.ColorSpace;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.hardware.fingerprint.FingerprintManager;
import android.os.Build;
import android.os.Bundle;
import android.os.LocaleList;
import android.os.Looper;
import android.os.RemoteException;
import android.os.SystemClock;
import android.os.Trace;
import android.util.SparseArray;
import androidx.appcompat.app.AppCompatActivity;
import androidx.compose.p003ui.node.LayoutNode;
import androidx.fragment.app.FragmentActivity;
import androidx.media3.common.C1848C;
import androidx.media3.common.PlaybackParameters;
import androidx.media3.common.audio.AudioProcessor;
import androidx.media3.common.audio.AudioProcessorChain;
import androidx.media3.common.audio.SonicAudioProcessor;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;
import androidx.startup.StartupException;
import com.android.installreferrer.api.InstallReferrerClient;
import com.android.installreferrer.api.InstallReferrerStateListener;
import com.facebook.common.file.FileUtils$RenameException;
import com.facebook.imagepipeline.platform.PreverificationHelper;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.common.DebugServerException;
import com.ironsource.C5126m4;
import com.unity3d.services.UnityAdsConstants;
import io.sentry.android.core.AbstractC6925S;
import io.sentry.config.AbstractC7152a;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import javax.inject.Provider;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function2;

/* renamed from: HS */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0495HS implements InterfaceC12304no1, InterfaceC8521yh, InstallReferrerStateListener, Provider, AudioProcessorChain, InterfaceC7959qS, InterfaceC0968OW {

    /* renamed from: d */
    public static volatile C0495HS f5786d;

    /* renamed from: e */
    public static final Object f5787e = new Object();

    /* renamed from: f */
    public static final Object f5788f = new Object();

    /* renamed from: g */
    public static final XP0 f5789g = new XP0(0, C1848C.TIME_UNSET, false);

    /* renamed from: h */
    public static final XP0 f5790h = new XP0(2, C1848C.TIME_UNSET, false);

    /* renamed from: i */
    public static final XP0 f5791i = new XP0(3, C1848C.TIME_UNSET, false);

    /* renamed from: j */
    public static final byte[] f5792j = {-1, -39};

    /* renamed from: a */
    public Object f5793a;

    /* renamed from: b */
    public Object f5794b;

    /* renamed from: c */
    public Object f5795c;

    public /* synthetic */ C0495HS(Object obj, Object obj2, Object obj3) {
        this.f5793a = obj;
        this.f5794b = obj2;
        this.f5795c = obj3;
    }

    /* renamed from: A */
    public static C0495HS m3151A(ContextWrapper contextWrapper) {
        C6781io c6781io = new C6781io(contextWrapper);
        C0495HS c0495hs = new C0495HS();
        c0495hs.f5793a = c6781io;
        int i = Build.VERSION.SDK_INT;
        Context context = c6781io.f47334a;
        c0495hs.f5794b = i >= 29 ? AbstractC6652go.m29840b(context) : null;
        c0495hs.f5795c = i <= 29 ? new C0077B9(context, 2) : null;
        return c0495hs;
    }

    /* renamed from: E */
    public static BitmapFactory.Options m3152E(F00 f00, Bitmap.Config config) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inSampleSize = f00.f3899g;
        options.inJustDecodeBounds = true;
        options.inDither = true;
        boolean z = config == Bitmap.Config.HARDWARE;
        if (!z) {
            options.inPreferredConfig = config;
        }
        options.inMutable = true;
        BitmapFactory.decodeStream(f00.m2056i(), null, options);
        if (options.outWidth == -1 || options.outHeight == -1) {
            throw new IllegalArgumentException();
        }
        if (z) {
            options.inPreferredConfig = config;
        }
        options.inJustDecodeBounds = false;
        return options;
    }

    /* renamed from: F */
    public static C0495HS m3153F(Context context) {
        if (f5786d == null) {
            synchronized (f5787e) {
                try {
                    if (f5786d == null) {
                        C0495HS c0495hs = new C0495HS();
                        c0495hs.f5795c = context.getApplicationContext();
                        c0495hs.f5794b = new HashSet();
                        c0495hs.f5793a = new HashMap();
                        f5786d = c0495hs;
                    }
                } finally {
                }
            }
        }
        return f5786d;
    }

    /* renamed from: Q */
    public static void m3154Q(File file, File file2) {
        if (file2.isDirectory() && !file2.delete()) {
            AbstractC6925S.m30751h("AtomicFile", "Failed to delete file which is a directory " + file2);
        }
        if (file.renameTo(file2)) {
            return;
        }
        AbstractC6925S.m30751h("AtomicFile", "Failed to rename " + file + " to " + file2);
    }

    /* renamed from: B */
    public InterfaceC8202tu m3155B() {
        return ((C8333vu) this.f5795c).f59385a.f58707c;
    }

    /* renamed from: C */
    public JQ0 m3156C() {
        LocaleList localeList = LocaleList.getDefault();
        synchronized (((C10900f91) this.f5795c)) {
            try {
                JQ0 jq0 = (JQ0) this.f5794b;
                if (jq0 != null && localeList == ((LocaleList) this.f5793a)) {
                    return jq0;
                }
                int size = localeList.size();
                ArrayList arrayList = new ArrayList(size);
                for (int i = 0; i < size; i++) {
                    arrayList.add(new IQ0(localeList.get(i)));
                }
                JQ0 jq02 = new JQ0(arrayList);
                this.f5793a = localeList;
                this.f5794b = jq02;
                return jq02;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: D */
    public long m3157D() {
        C6756iO c6756iO = (C6756iO) this.f5795c;
        if (c6756iO != null) {
            return c6756iO.f47092d;
        }
        return -1L;
    }

    /* renamed from: G */
    public long m3158G() {
        return ((C8333vu) this.f5795c).f59385a.f58708d;
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0059, code lost:
    
        if (r1.f47092d != r11) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x005c, code lost:
    
        r0 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0083, code lost:
    
        if (r1.f47092d != r11) goto L23;
     */
    /* renamed from: H */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void m3159H(p000.InterfaceC0955OJ r8, android.net.Uri r9, java.util.Map r10, long r11, long r13, p000.C10362bt1 r15) {
        /*
            Method dump skipped, instructions count: 214
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C0495HS.m3159H(OJ, android.net.Uri, java.util.Map, long, long, bt1):void");
    }

    /* renamed from: I */
    public boolean m3160I() {
        return ((HandlerC10611dQ0) this.f5794b) != null;
    }

    /* renamed from: J */
    public boolean m3161J() {
        return !(((FX1) ((K71) this.f5793a).f7670b).isEmpty() && ((FX1) ((K71) this.f5795c).f7670b).isEmpty() && ((FX1) ((K71) this.f5794b).f7670b).isEmpty());
    }

    /* renamed from: K */
    public boolean m3162K(int i, C1671ZD c1671zd, C7662mE c7662mE) {
        C1574Xm c1574Xm = (C1574Xm) this.f5794b;
        int[] iArr = c7662mE.f52267p0;
        int[] iArr2 = c7662mE.f52271t;
        c1574Xm.f17977a = iArr[0];
        c1574Xm.f17978b = iArr[1];
        c1574Xm.f17979c = c7662mE.m32431q();
        c1574Xm.f17980d = c7662mE.m32427k();
        c1574Xm.f17985i = false;
        c1574Xm.f17986j = i;
        boolean z = c1574Xm.f17977a == 3;
        boolean z2 = c1574Xm.f17978b == 3;
        boolean z3 = z && c7662mE.f52232W > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        boolean z4 = z2 && c7662mE.f52232W > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        if (z3 && iArr2[0] == 4) {
            c1574Xm.f17977a = 1;
        }
        if (z4 && iArr2[1] == 4) {
            c1574Xm.f17978b = 1;
        }
        c1671zd.m8860b(c7662mE, c1574Xm);
        c7662mE.m32418O(c1574Xm.f17981e);
        c7662mE.m32415L(c1574Xm.f17982f);
        c7662mE.f52214E = c1574Xm.f17984h;
        c7662mE.m32412I(c1574Xm.f17983g);
        c1574Xm.f17986j = 0;
        return c1574Xm.f17985i;
    }

    /* renamed from: L */
    public void m3163L(DebugServerException debugServerException) {
        AbstractC0622JS abstractC0622JS = (AbstractC0622JS) this.f5793a;
        C0495HS c0495hs = abstractC0622JS.f7144d;
        if (c0495hs != null) {
            UiThreadUtil.runOnUiThread(new RunnableC7512k5(c0495hs, 25));
        }
        abstractC0622JS.f7160t = false;
        AbstractC13498v50.m35063i("ReactNative", "Unable to download JS bundle", debugServerException);
        UiThreadUtil.runOnUiThread(new RunnableC1614YN(5, debugServerException, abstractC0622JS));
        ((C9785Uz1) this.f5795c).f15937d.m34851d(debugServerException);
    }

    /* renamed from: M */
    public void m3164M(String str, Integer num, Integer num2) {
        C0495HS c0495hs = ((AbstractC0622JS) this.f5793a).f7144d;
        if (c0495hs != null) {
            UiThreadUtil.runOnUiThread(new RunnableC1397V5(num, num2, c0495hs, str, 3));
        }
    }

    /* renamed from: N */
    public void m3165N(AbstractC0392G abstractC0392G, C13366uG1 c13366uG1) {
        Exception exc;
        int i;
        int i2;
        C12349o31 c12349o31 = (C12349o31) this.f5793a;
        int i3 = c12349o31.f53714b;
        E31 e31 = (E31) this.f5794b;
        E31 e312 = new E31();
        int i4 = 0;
        int i5 = 0;
        while (i4 < i3) {
            int i6 = i4 + 1;
            try {
                try {
                    switch (c12349o31.m32902c(i4)) {
                        case 0:
                            abstractC0392G.mo252r();
                            i4 = i6;
                        case 1:
                            int i7 = i5 + 1;
                            abstractC0392G.mo248n(e31.m1773f(i5));
                            i5 = i7;
                            i4 = i6;
                        case 2:
                            int i8 = i4 + 2;
                            i4 += 3;
                            abstractC0392G.mo240d(c12349o31.m32902c(i6), c12349o31.m32902c(i8));
                        case 3:
                            int i9 = i4 + 2;
                            try {
                                i = i4 + 3;
                            } catch (Exception e) {
                                exc = e;
                                i4 = i9;
                            }
                            try {
                                i4 += 4;
                                abstractC0392G.mo239c(c12349o31.m32902c(i6), c12349o31.m32902c(i9), c12349o31.m32902c(i));
                            } catch (Exception e2) {
                                exc = e2;
                                i4 = i;
                                throw new C0605JB(e31, e312, c12349o31, i4 - 1, exc);
                            }
                        case 4:
                            abstractC0392G.m2470b();
                            i4 = i6;
                        case 5:
                            i4 += 2;
                            i2 = i5 + 1;
                            abstractC0392G.mo247m(c12349o31.m32902c(i6), e31.m1773f(i5));
                            i5 = i2;
                        case 6:
                            i4 += 2;
                            try {
                                i2 = i5 + 1;
                                abstractC0392G.mo242f(c12349o31.m32902c(i6), e31.m1773f(i5));
                                i5 = i2;
                            } catch (Exception e3) {
                                exc = e3;
                                throw new C0605JB(e31, e312, c12349o31, i4 - 1, exc);
                            }
                        case 7:
                            int i10 = i5 + 1;
                            Object m1773f = e31.m1773f(i5);
                            AbstractC10379bz0.m10863o(m1773f, "null cannot be cast to non-null type @[ExtensionFunctionType] kotlin.Function2<kotlin.Any?, kotlin.Any?, kotlin.Unit>");
                            Cg2.m1340p(2, m1773f);
                            i5 += 2;
                            abstractC0392G.mo241e(e31.m1773f(i10), (Function2) m1773f);
                            i4 = i6;
                        case 8:
                            Object obj = abstractC0392G.f4719d;
                            if (obj instanceof InterfaceC0476HB) {
                                InterfaceC0476HB interfaceC0476HB = (InterfaceC0476HB) obj;
                                if (c13366uG1.f58321f.m8115k(interfaceC0476HB)) {
                                    interfaceC0476HB.mo3008a();
                                }
                            }
                            e312.m1768a(obj);
                            abstractC0392G.mo249o();
                            i4 = i6;
                        default:
                            i4 = i6;
                    }
                } catch (Exception e4) {
                    exc = e4;
                    i4 = i6;
                }
            } catch (Throwable th) {
                abstractC0392G.mo35496g();
                throw th;
            }
        }
        if (i5 != e31.f3112b) {
            AbstractC6613gC.m29747a("Applier operation size mismatch");
        }
        e31.m1771d();
        c12349o31.f53714b = 0;
        abstractC0392G.mo35496g();
    }

    /* renamed from: O */
    public synchronized void m3166O(C1447Vq c1447Vq) {
        try {
            C1447Vq c1447Vq2 = c1447Vq.f16500a;
            C1447Vq c1447Vq3 = c1447Vq.f16503d;
            if (c1447Vq2 != null) {
                c1447Vq2.f16503d = c1447Vq3;
            }
            if (c1447Vq3 != null) {
                c1447Vq3.f16500a = c1447Vq2;
            }
            c1447Vq.f16500a = null;
            c1447Vq.f16503d = null;
            if (c1447Vq == ((C1447Vq) this.f5794b)) {
                this.f5794b = c1447Vq3;
            }
            if (c1447Vq == ((C1447Vq) this.f5795c)) {
                this.f5795c = c1447Vq2;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* renamed from: P */
    public void m3167P(InterfaceC11263hQ0 interfaceC11263hQ0) {
        ExecutorService executorService = (ExecutorService) this.f5793a;
        HandlerC10611dQ0 handlerC10611dQ0 = (HandlerC10611dQ0) this.f5794b;
        if (handlerC10611dQ0 != null) {
            handlerC10611dQ0.m28818a(true);
        }
        if (interfaceC11263hQ0 != null) {
            executorService.execute(new RunnableC1464W3(interfaceC11263hQ0, 23));
        }
        executorService.shutdown();
    }

    /* renamed from: R */
    public void m3168R(String str) {
        if (str == null) {
            throw new NullPointerException("Null backendName");
        }
        this.f5793a = str;
    }

    /* renamed from: S */
    public void m3169S(InterfaceC8202tu interfaceC8202tu) {
        ((C8333vu) this.f5795c).f59385a.f58707c = interfaceC8202tu;
    }

    /* renamed from: T */
    public void m3170T(InterfaceC2015cR interfaceC2015cR) {
        ((C8333vu) this.f5795c).f59385a.f58705a = interfaceC2015cR;
    }

    /* renamed from: U */
    public void m3171U(EnumC10270bJ0 enumC10270bJ0) {
        ((C8333vu) this.f5795c).f59385a.f58706b = enumC10270bJ0;
    }

    /* renamed from: V */
    public void m3172V(long j) {
        ((C8333vu) this.f5795c).f59385a.f58708d = j;
    }

    /* renamed from: W */
    public void m3173W(C7725nE c7725nE, int i, int i2, int i3) {
        c7725nE.getClass();
        int i4 = c7725nE.f52239b0;
        int i5 = c7725nE.f52241c0;
        c7725nE.f52239b0 = 0;
        c7725nE.f52241c0 = 0;
        c7725nE.m32418O(i2);
        c7725nE.m32415L(i3);
        if (i4 < 0) {
            c7725nE.f52239b0 = 0;
        } else {
            c7725nE.f52239b0 = i4;
        }
        if (i5 < 0) {
            c7725nE.f52241c0 = 0;
        } else {
            c7725nE.f52241c0 = i5;
        }
        C7725nE c7725nE2 = (C7725nE) this.f5795c;
        c7725nE2.f53064t0 = i;
        c7725nE2.m32656U();
    }

    /* renamed from: X */
    public long m3174X(InterfaceC10774eQ0 interfaceC10774eQ0, InterfaceC10447cQ0 interfaceC10447cQ0, int i) {
        Looper looper = (Looper) Assertions.checkStateNotNull(Looper.myLooper());
        this.f5795c = null;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        HandlerC10611dQ0 handlerC10611dQ0 = new HandlerC10611dQ0(this, looper, interfaceC10774eQ0, interfaceC10447cQ0, i, elapsedRealtime);
        Assertions.checkState(((HandlerC10611dQ0) this.f5794b) == null);
        this.f5794b = handlerC10611dQ0;
        handlerC10611dQ0.f43356e = null;
        ((ExecutorService) this.f5793a).execute((Runnable) Assertions.checkNotNull(handlerC10611dQ0));
        return elapsedRealtime;
    }

    /* renamed from: Y */
    public FileOutputStream m3175Y() {
        File file = (File) this.f5794b;
        File file2 = (File) this.f5795c;
        if (file2.exists()) {
            m3154Q(file2, (File) this.f5793a);
        }
        try {
            return AbstractC7152a.m31041k(new FileOutputStream(file), file);
        } catch (FileNotFoundException unused) {
            if (!file.getParentFile().mkdirs()) {
                throw new IOException(AbstractC8432xM.m35718d(file, "Failed to create directory for "));
            }
            try {
                return AbstractC7152a.m31041k(new FileOutputStream(file), file);
            } catch (FileNotFoundException e) {
                throw new IOException(AbstractC8432xM.m35718d(file, "Failed to create new file "), e);
            }
        }
    }

    /* renamed from: Z */
    public void m3176Z(C7725nE c7725nE) {
        ArrayList arrayList = (ArrayList) this.f5793a;
        arrayList.clear();
        int size = c7725nE.f53061q0.size();
        for (int i = 0; i < size; i++) {
            C7662mE c7662mE = (C7662mE) c7725nE.f53061q0.get(i);
            int[] iArr = c7662mE.f52267p0;
            if (iArr[0] == 3 || iArr[1] == 3) {
                arrayList.add(c7662mE);
            }
        }
        c7725nE.f53063s0.f49994b = true;
    }

    @Override // p000.InterfaceC12304no1
    /* renamed from: a */
    public C0025AN mo3177a(F00 f00, Bitmap.Config config) {
        BitmapFactory.Options m3152E = m3152E(f00, config);
        boolean z = m3152E.inPreferredConfig != Bitmap.Config.ARGB_8888;
        try {
            InputStream m2056i = f00.m2056i();
            m2056i.getClass();
            return m3189v(m2056i, m3152E, null);
        } catch (RuntimeException e) {
            if (z) {
                return mo3177a(f00, Bitmap.Config.ARGB_8888);
            }
            throw e;
        }
    }

    /* renamed from: a0 */
    public void m3178a0(C8585zg c8585zg) {
        File file = (File) this.f5794b;
        try {
            FileOutputStream m31041k = AbstractC7152a.m31041k(new FileOutputStream(file), file);
            try {
                C2005cH c2005cH = new C2005cH(m31041k);
                c2005cH.f22356a = 0L;
                F00 f00 = (F00) c8585zg.f61926b;
                C7841or c7841or = (C7841or) c8585zg.f61927c;
                AbstractC10379bz0.m10862n(f00);
                InputStream m2056i = f00.m2056i();
                if (m2056i == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                c7841or.f54313c.m28903u(m2056i, c2005cH);
                c2005cH.flush();
                long j = c2005cH.f22356a;
                m31041k.close();
                if (file.length() == j) {
                    return;
                }
                long length = file.length();
                StringBuilder m4815v = AbstractC9327Mm1.m4815v(j, "File was not written completely. Expected: ", ", found: ");
                m4815v.append(length);
                throw new C1092QN(m4815v.toString());
            } catch (Throwable th) {
                m31041k.close();
                throw th;
            }
        } catch (FileNotFoundException e) {
            U81 u81 = ((C1160RN) this.f5795c).f13072d;
            int i = C1160RN.f13068g;
            u81.getClass();
            throw e;
        }
    }

    @Override // androidx.media3.common.audio.AudioProcessorChain
    public PlaybackParameters applyPlaybackParameters(PlaybackParameters playbackParameters) {
        SonicAudioProcessor sonicAudioProcessor = (SonicAudioProcessor) this.f5795c;
        sonicAudioProcessor.setSpeed(playbackParameters.speed);
        sonicAudioProcessor.setPitch(playbackParameters.pitch);
        return playbackParameters;
    }

    @Override // androidx.media3.common.audio.AudioProcessorChain
    public boolean applySkipSilenceEnabled(boolean z) {
        ((C10130aU1) this.f5794b).f20081g = z;
        return z;
    }

    @Override // p000.InterfaceC0968OW
    /* renamed from: b */
    public Drawable mo3179b(InterfaceC1458Vy interfaceC1458Vy) {
        try {
            AbstractC12602pe0.m33331F();
            if (interfaceC1458Vy instanceof InterfaceC1654Yy) {
                InterfaceC1654Yy interfaceC1654Yy = (InterfaceC1654Yy) interfaceC1458Vy;
                BitmapDrawable bitmapDrawable = new BitmapDrawable((Resources) this.f5793a, ((C0091BN) interfaceC1654Yy).f1012e);
                if ((((C0091BN) interfaceC1654Yy).f1014g == 0 || ((C0091BN) interfaceC1654Yy).f1014g == -1) && (((C0091BN) interfaceC1654Yy).f1015h == 1 || ((C0091BN) interfaceC1654Yy).f1015h == 0)) {
                    return bitmapDrawable;
                }
                return new C9207Kg1(bitmapDrawable, ((C0091BN) interfaceC1654Yy).f1014g, ((C0091BN) interfaceC1654Yy).f1015h);
            }
            InterfaceC0968OW interfaceC0968OW = (InterfaceC0968OW) this.f5794b;
            if (interfaceC0968OW != null && interfaceC0968OW.mo3181j(interfaceC1458Vy)) {
                return ((InterfaceC0968OW) this.f5794b).mo3179b(interfaceC1458Vy);
            }
            InterfaceC0968OW interfaceC0968OW2 = (InterfaceC0968OW) this.f5795c;
            if (interfaceC0968OW2 != null && interfaceC0968OW2.mo3181j(interfaceC1458Vy)) {
                return ((InterfaceC0968OW) this.f5795c).mo3179b(interfaceC1458Vy);
            }
            AbstractC12602pe0.m33331F();
            return null;
        } finally {
            AbstractC12602pe0.m33331F();
        }
    }

    @Override // p000.InterfaceC8521yh
    /* renamed from: c */
    public void mo239c(int i, int i2, int i3) {
        C12349o31 c12349o31 = (C12349o31) this.f5793a;
        c12349o31.m32900a(3);
        c12349o31.m32900a(i);
        c12349o31.m32900a(i2);
        c12349o31.m32900a(i3);
    }

    @Override // p000.InterfaceC8521yh
    /* renamed from: d */
    public void mo240d(int i, int i2) {
        C12349o31 c12349o31 = (C12349o31) this.f5793a;
        c12349o31.m32900a(2);
        c12349o31.m32900a(i);
        c12349o31.m32900a(i2);
    }

    @Override // p000.InterfaceC8521yh
    /* renamed from: e */
    public void mo241e(Object obj, Function2 function2) {
        ((C12349o31) this.f5793a).m32900a(7);
        E31 e31 = (E31) this.f5794b;
        e31.m1768a(function2);
        e31.m1768a(obj);
    }

    @Override // p000.InterfaceC8521yh
    /* renamed from: f */
    public void mo242f(int i, Object obj) {
        C12349o31 c12349o31 = (C12349o31) this.f5793a;
        c12349o31.m32900a(6);
        c12349o31.m32900a(i);
        ((E31) this.f5794b).m1768a(obj);
    }

    @Override // javax.inject.Provider
    public Object get() {
        return ((AbstractC0515Hm) this.f5795c).getModule((String) this.f5793a, (ReactApplicationContext) this.f5794b);
    }

    @Override // androidx.media3.common.audio.AudioProcessorChain
    public AudioProcessor[] getAudioProcessors() {
        return (AudioProcessor[]) this.f5793a;
    }

    @Override // androidx.media3.common.audio.AudioProcessorChain
    public long getMediaDuration(long j) {
        SonicAudioProcessor sonicAudioProcessor = (SonicAudioProcessor) this.f5795c;
        return sonicAudioProcessor.isActive() ? sonicAudioProcessor.getMediaDuration(j) : j;
    }

    @Override // androidx.media3.common.audio.AudioProcessorChain
    public long getSkippedOutputFrameCount() {
        return ((C10130aU1) this.f5794b).f20083i;
    }

    @Override // p000.InterfaceC8521yh
    /* renamed from: h */
    public Object mo243h() {
        return this.f5795c;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0043  */
    @Override // p000.InterfaceC12304no1
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public p000.C0025AN mo3180i(p000.F00 r6, android.graphics.Bitmap.Config r7, int r8, android.graphics.ColorSpace r9) {
        /*
            r5 = this;
            AN r0 = r6.f3893a
            er0 r1 = r6.f3894b
            er0 r2 = p000.AbstractC0225DO.f2634a
            r3 = 0
            r4 = 1
            if (r1 == r2) goto L10
            er0 r2 = p000.AbstractC0225DO.f2645l
            if (r1 == r2) goto L10
        Le:
            r0 = r4
            goto L32
        L10:
            r0.getClass()
            java.lang.Object r0 = r0.m169p()
            jZ0 r0 = (p000.C11607jZ0) r0
            r1 = 2
            if (r8 >= r1) goto L1e
        L1c:
            r0 = r3
            goto L32
        L1e:
            int r1 = r8 + (-2)
            byte r1 = r0.m31622h(r1)
            r2 = -1
            if (r1 != r2) goto L1c
            int r1 = r8 + (-1)
            byte r0 = r0.m31622h(r1)
            r1 = -39
            if (r0 != r1) goto L1c
            goto Le
        L32:
            android.graphics.BitmapFactory$Options r7 = m3152E(r6, r7)
            java.io.InputStream r1 = r6.m2056i()
            r1.getClass()
            int r2 = r6.m2057p()
            if (r2 <= r8) goto L49
            kO0 r2 = new kO0
            r2.<init>(r1, r8)
            r1 = r2
        L49:
            if (r0 != 0) goto L53
            v52 r0 = new v52
            byte[] r2 = p000.C0495HS.f5792j
            r0.<init>(r1, r2)
            r1 = r0
        L53:
            android.graphics.Bitmap$Config r0 = r7.inPreferredConfig
            android.graphics.Bitmap$Config r2 = android.graphics.Bitmap.Config.ARGB_8888
            if (r0 == r2) goto L5a
            r3 = r4
        L5a:
            AN r6 = r5.m3189v(r1, r7, r9)     // Catch: java.lang.Throwable -> L67 java.lang.RuntimeException -> L69
            r1.close()     // Catch: java.io.IOException -> L62
            return r6
        L62:
            r7 = move-exception
            r7.printStackTrace()
            return r6
        L67:
            r6 = move-exception
            goto L7c
        L69:
            r7 = move-exception
            if (r3 == 0) goto L7b
            android.graphics.Bitmap$Config r7 = android.graphics.Bitmap.Config.ARGB_8888     // Catch: java.lang.Throwable -> L67
            AN r6 = r5.mo3180i(r6, r7, r8, r9)     // Catch: java.lang.Throwable -> L67
            r1.close()     // Catch: java.io.IOException -> L76
            goto L7a
        L76:
            r7 = move-exception
            r7.printStackTrace()
        L7a:
            return r6
        L7b:
            throw r7     // Catch: java.lang.Throwable -> L67
        L7c:
            r1.close()     // Catch: java.io.IOException -> L80
            goto L84
        L80:
            r7 = move-exception
            r7.printStackTrace()
        L84:
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C0495HS.mo3180i(F00, android.graphics.Bitmap$Config, int, android.graphics.ColorSpace):AN");
    }

    @Override // p000.InterfaceC0968OW
    /* renamed from: j */
    public boolean mo3181j(InterfaceC1458Vy interfaceC1458Vy) {
        return true;
    }

    /* renamed from: k */
    public void m3182k(LayoutNode layoutNode, EnumC11684jz0 enumC11684jz0) {
        K71 k71 = (K71) this.f5793a;
        K71 k712 = (K71) this.f5794b;
        K71 k713 = (K71) this.f5795c;
        int ordinal = enumC11684jz0.ordinal();
        if (ordinal == 0) {
            k71.m3987n(layoutNode);
            k713.m3987n(layoutNode);
            return;
        }
        if (ordinal == 1) {
            k712.m3987n(layoutNode);
            k713.m3987n(layoutNode);
            return;
        }
        if (ordinal == 2) {
            if (layoutNode.f20671i != null) {
                k713.m3987n(layoutNode);
                return;
            } else {
                k71.m3987n(layoutNode);
                return;
            }
        }
        if (ordinal != 3) {
            throw new NoWhenBranchMatchedException();
        }
        if (layoutNode.f20671i != null) {
            k713.m3987n(layoutNode);
        } else {
            k712.m3987n(layoutNode);
        }
    }

    /* renamed from: l */
    public C1572Xk m3183l() {
        String str = ((String) this.f5793a) == null ? " backendName" : "";
        if (((EnumC10196as1) this.f5795c) == null) {
            str = str.concat(" priority");
        }
        if (str.isEmpty()) {
            return new C1572Xk((String) this.f5793a, (byte[]) this.f5794b, (EnumC10196as1) this.f5795c);
        }
        throw new IllegalStateException("Missing required properties:".concat(str));
    }

    @Override // p000.InterfaceC8521yh
    /* renamed from: m */
    public void mo247m(int i, Object obj) {
        C12349o31 c12349o31 = (C12349o31) this.f5793a;
        c12349o31.m32900a(5);
        c12349o31.m32900a(i);
        ((E31) this.f5794b).m1768a(obj);
    }

    @Override // p000.InterfaceC8521yh
    /* renamed from: n */
    public void mo248n(Object obj) {
        ((C12349o31) this.f5793a).m32900a(1);
        ((E31) this.f5794b).m1768a(obj);
    }

    @Override // p000.InterfaceC8521yh
    /* renamed from: o */
    public void mo249o() {
        ((C12349o31) this.f5793a).m32900a(8);
    }

    @Override // com.android.installreferrer.api.InstallReferrerStateListener
    public void onInstallReferrerServiceDisconnected() {
        ((InterfaceC11830kt1) this.f5795c).reject("ERR_APPLICATION_INSTALL_REFERRER_SERVICE_DISCONNECTED", "Connection to install referrer service was lost.", null);
    }

    @Override // com.android.installreferrer.api.InstallReferrerStateListener
    public void onInstallReferrerSetupFinished(int i) {
        StringBuilder sb = (StringBuilder) this.f5794b;
        InstallReferrerClient installReferrerClient = (InstallReferrerClient) this.f5793a;
        InterfaceC11830kt1 interfaceC11830kt1 = (InterfaceC11830kt1) this.f5795c;
        if (i == 0) {
            try {
                sb.append(installReferrerClient.getInstallReferrer().getInstallReferrer());
                String sb2 = sb.toString();
                AbstractC10379bz0.m10864p(sb2, "toString(...)");
                interfaceC11830kt1.resolve(sb2);
            } catch (RemoteException e) {
                interfaceC11830kt1.reject("ERR_APPLICATION_INSTALL_REFERRER_REMOTE_EXCEPTION", "RemoteException getting install referrer information. This may happen if the process hosting the remote object is no longer available.", e);
                return;
            }
        } else if (i == 1) {
            interfaceC11830kt1.reject("ERR_APPLICATION_INSTALL_REFERRER", "General error retrieving the install referrer: response code " + i, null);
        } else if (i != 2) {
            interfaceC11830kt1.reject("ERR_APPLICATION_INSTALL_REFERRER", "General error retrieving the install referrer: response code " + i, null);
        } else {
            interfaceC11830kt1.reject("ERR_APPLICATION_INSTALL_REFERRER_UNAVAILABLE", "The current Play Store app doesn't provide the installation referrer API, or the Play Store may not be installed.", null);
        }
        installReferrerClient.endConnection();
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00d7 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:74:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00b8 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00ac  */
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public int m3184p(int r11) {
        /*
            Method dump skipped, instructions count: 312
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C0495HS.m3184p(int):int");
    }

    /* renamed from: q */
    public int m3185q() {
        C0077B9 c0077b9 = (C0077B9) this.f5795c;
        if (c0077b9 == null) {
            AbstractC6925S.m30751h("BiometricManager", "Failure in canAuthenticate(). FingerprintManager was null.");
            return 1;
        }
        Context context = c0077b9.f886b;
        FingerprintManager m453d = C0077B9.m453d(context);
        if (m453d == null || !m453d.isHardwareDetected()) {
            return 12;
        }
        FingerprintManager m453d2 = C0077B9.m453d(context);
        return (m453d2 == null || !m453d2.hasEnrolledFingerprints()) ? 11 : 0;
    }

    @Override // p000.InterfaceC8521yh
    /* renamed from: r */
    public void mo252r() {
        ((C12349o31) this.f5793a).m32900a(0);
    }

    /* renamed from: s */
    public void m3186s() {
        ((HandlerC10611dQ0) Assertions.checkStateNotNull((HandlerC10611dQ0) this.f5794b)).m28818a(false);
    }

    /* renamed from: t */
    public P60 m3187t() {
        C1160RN c1160rn = (C1160RN) this.f5795c;
        c1160rn.f13073e.getClass();
        long currentTimeMillis = System.currentTimeMillis();
        File m6362i = c1160rn.m6362i((String) this.f5793a);
        try {
            H02.m2919T((File) this.f5794b, m6362i);
            if (m6362i.exists()) {
                m6362i.setLastModified(currentTimeMillis);
            }
            return new P60(m6362i);
        } catch (FileUtils$RenameException e) {
            e.getCause();
            U81 u81 = c1160rn.f13072d;
            int i = C1160RN.f13068g;
            u81.getClass();
            throw e;
        }
    }

    /* renamed from: u */
    public boolean m3188u(LayoutNode layoutNode) {
        return !(layoutNode.f20671i == null) && (((FX1) ((K71) this.f5793a).f7670b).contains(layoutNode) || ((FX1) ((K71) this.f5794b).f7670b).contains(layoutNode));
    }

    /* renamed from: v */
    public C0025AN m3189v(InputStream inputStream, BitmapFactory.Options options, ColorSpace colorSpace) {
        Bitmap bitmap;
        Y81 y81 = C0025AN.f204f;
        InterfaceC13291tq1 interfaceC13291tq1 = (InterfaceC13291tq1) this.f5795c;
        InterfaceC0580Io interfaceC0580Io = (InterfaceC0580Io) this.f5793a;
        int i = options.outWidth;
        int i2 = options.outHeight;
        PreverificationHelper preverificationHelper = (PreverificationHelper) this.f5794b;
        if (preverificationHelper == null || !preverificationHelper.shouldUseHardwareBitmapConfig(options.inPreferredConfig)) {
            Bitmap.Config config = options.outConfig;
            if (config == null) {
                config = Bitmap.Config.ARGB_8888;
            }
            bitmap = (Bitmap) interfaceC0580Io.get(AbstractC0922No.m5034c(i, i2, config));
            if (bitmap == null) {
                throw new NullPointerException("BitmapPool.get returned null");
            }
        } else {
            options.inMutable = false;
            bitmap = null;
        }
        options.inBitmap = bitmap;
        if (colorSpace == null) {
            colorSpace = ColorSpace.get(ColorSpace.Named.SRGB);
        }
        options.inPreferredColorSpace = colorSpace;
        ByteBuffer byteBuffer = (ByteBuffer) interfaceC13291tq1.mo3940b();
        if (byteBuffer == null) {
            C6769ib c6769ib = C8166tM.f57674a;
            byteBuffer = ByteBuffer.allocate(16384);
        }
        try {
            try {
                options.inTempStorage = byteBuffer.array();
                Bitmap decodeStream = BitmapFactory.decodeStream(inputStream, null, options);
                interfaceC13291tq1.mo3939a(byteBuffer);
                if (bitmap == null || bitmap == decodeStream) {
                    return C0025AN.m162G(decodeStream, interfaceC0580Io, y81);
                }
                interfaceC0580Io.mo836a(bitmap);
                if (decodeStream != null) {
                    decodeStream.recycle();
                }
                throw new IllegalStateException();
            } catch (IllegalArgumentException e) {
                if (bitmap != null) {
                    interfaceC0580Io.mo836a(bitmap);
                }
                try {
                    inputStream.reset();
                    Bitmap decodeStream2 = BitmapFactory.decodeStream(inputStream);
                    if (decodeStream2 == null) {
                        throw e;
                    }
                    C0025AN m162G = C0025AN.m162G(decodeStream2, C10084a91.m9223l(), y81);
                    interfaceC13291tq1.mo3939a(byteBuffer);
                    return m162G;
                } catch (IOException unused) {
                    throw e;
                }
            } catch (RuntimeException e2) {
                if (bitmap != null) {
                    interfaceC0580Io.mo836a(bitmap);
                }
                throw e2;
            }
        } catch (Throwable th) {
            interfaceC13291tq1.mo3939a(byteBuffer);
            throw th;
        }
    }

    /* renamed from: w */
    public void m3190w(Bundle bundle) {
        HashSet hashSet = (HashSet) this.f5794b;
        String string = ((Context) this.f5795c).getString(2131951679);
        if (bundle != null) {
            try {
                HashSet hashSet2 = new HashSet();
                for (String str : bundle.keySet()) {
                    if (string.equals(bundle.getString(str, null))) {
                        Class<?> cls = Class.forName(str);
                        if (InterfaceC12327nw0.class.isAssignableFrom(cls)) {
                            hashSet.add(cls);
                        }
                    }
                }
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    m3191x((Class) it.next(), hashSet2);
                }
            } catch (ClassNotFoundException e) {
                throw new StartupException(e);
            }
        }
    }

    /* renamed from: x */
    public Object m3191x(Class cls, HashSet hashSet) {
        Object obj;
        HashMap hashMap = (HashMap) this.f5793a;
        if (AbstractC13263th0.m34686F()) {
            try {
                AbstractC13263th0.m34717h(cls.getSimpleName());
            } catch (Throwable th) {
                Trace.endSection();
                throw th;
            }
        }
        if (hashSet.contains(cls)) {
            throw new IllegalStateException("Cannot initialize " + cls.getName() + ". Cycle detected.");
        }
        if (hashMap.containsKey(cls)) {
            obj = hashMap.get(cls);
        } else {
            hashSet.add(cls);
            try {
                InterfaceC12327nw0 interfaceC12327nw0 = (InterfaceC12327nw0) cls.getDeclaredConstructor(null).newInstance(null);
                List<Class> dependencies = interfaceC12327nw0.dependencies();
                if (!dependencies.isEmpty()) {
                    for (Class cls2 : dependencies) {
                        if (!hashMap.containsKey(cls2)) {
                            m3191x(cls2, hashSet);
                        }
                    }
                }
                obj = interfaceC12327nw0.create((Context) this.f5795c);
                hashSet.remove(cls);
                hashMap.put(cls, obj);
            } catch (Throwable th2) {
                throw new StartupException(th2);
            }
        }
        Trace.endSection();
        return obj;
    }

    /* renamed from: y */
    public void m3192y(FileOutputStream fileOutputStream) {
        File file = (File) this.f5794b;
        if (fileOutputStream == null) {
            return;
        }
        try {
            fileOutputStream.getFD().sync();
        } catch (IOException unused) {
            AbstractC6925S.m30751h("AtomicFile", "Failed to sync file output stream");
        }
        try {
            fileOutputStream.close();
        } catch (IOException e) {
            AbstractC6925S.m30752i("AtomicFile", "Failed to close file output stream", e);
        }
        if (file.delete()) {
            return;
        }
        AbstractC6925S.m30751h("AtomicFile", "Failed to delete new file " + file);
    }

    /* renamed from: z */
    public void m3193z(FileOutputStream fileOutputStream) {
        if (fileOutputStream == null) {
            return;
        }
        try {
            fileOutputStream.getFD().sync();
        } catch (IOException unused) {
            AbstractC6925S.m30751h("AtomicFile", "Failed to sync file output stream");
        }
        try {
            fileOutputStream.close();
        } catch (IOException e) {
            AbstractC6925S.m30752i("AtomicFile", "Failed to close file output stream", e);
        }
        m3154Q((File) this.f5794b, (File) this.f5793a);
    }

    public /* synthetic */ C0495HS(Object obj, boolean z) {
        this.f5793a = obj;
    }

    public C0495HS(FragmentActivity fragmentActivity, ReactApplicationContext reactApplicationContext, String str) {
        AbstractC10379bz0.m10865q(str, C5126m4.i.f35925G0);
        this.f5793a = fragmentActivity;
        Executor m29045N = AbstractC6490eM.m29045N(reactApplicationContext);
        AbstractC10379bz0.m10864p(m29045N, "getMainExecutor(...)");
        this.f5794b = m29045N;
        C7558ko c7558ko = new C7558ko();
        c7558ko.f51145c = str;
        c7558ko.f51148f = reactApplicationContext.getString(R.string.cancel);
        this.f5795c = c7558ko.m32046b();
    }

    public C0495HS(AppCompatActivity appCompatActivity) {
        SharedPreferences sharedPreferences = appCompatActivity.getSharedPreferences("expo.modules.kotlin.PersistentDataManager", 0);
        AbstractC10379bz0.m10864p(sharedPreferences, "getSharedPreferences(...)");
        this.f5793a = sharedPreferences;
        this.f5794b = new Bundle();
        this.f5795c = AbstractC13019s81.m34078U(new C6552fG(this, 2));
    }

    public C0495HS(int i) {
        switch (i) {
            case 9:
                this.f5793a = new YU0(16);
                long[] jArr = XL1.f17624a;
                this.f5794b = new O31();
                this.f5795c = new C10900f91();
                break;
            case 17:
                this.f5793a = new SparseArray();
                break;
            case 29:
                this.f5793a = new K71(12);
                this.f5794b = new K71(12);
                this.f5795c = new K71(12);
                break;
            default:
                this.f5795c = new C10900f91();
                break;
        }
    }

    public C0495HS(File file) {
        this.f5793a = file;
        this.f5794b = new File(file.getPath() + ".new");
        this.f5795c = new File(file.getPath() + ".bak");
    }

    public C0495HS(C7764no c7764no) {
        this.f5795c = c7764no;
    }

    public C0495HS(String str) {
        this.f5793a = Util.newSingleThreadExecutor("ExoPlayer:Loader:".concat(str));
    }
}
