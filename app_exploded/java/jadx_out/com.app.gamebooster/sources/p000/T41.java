package p000;

import android.R;
import android.content.ClipData;
import android.content.SharedPreferences;
import android.content.res.AssetManager;
import android.graphics.Bitmap;
import android.graphics.Region;
import android.util.Log;
import android.view.ContentInfo;
import android.view.View;
import android.view.autofill.AutofillManager;
import android.view.inputmethod.InputMethodManager;
import androidx.datastore.core.CorruptionException;
import androidx.media3.common.ColorInfo;
import androidx.media3.common.ParserException;
import androidx.profileinstaller.ProfileInstallReceiver;
import com.adjust.sdk.OnDeeplinkResolvedListener;
import com.facebook.react.bridge.Callback;
import com.facebook.react.bridge.ReactInstanceManagerInspectorTarget;
import com.facebook.react.bridge.UiThreadUtil;
import io.sentry.android.core.AbstractC6925S;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.jvm.functions.Function1;
import org.apache.commons.net.nntp.NNTPReply;
import org.apache.commons.net.telnet.TelnetCommand;
import org.json.JSONObject;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public class T41 implements HZ0, OnDeeplinkResolvedListener, W01, InterfaceC8522yi, YH1, InterfaceC0549IJ, InterfaceC9469Pc1, InterfaceC1343UE, DU1, InterfaceC8000r3, InterfaceC8853Ds1, InterfaceC0030AS, Ln2, InterfaceC1674ZG {

    /* renamed from: c */
    public static final T41 f14373c = new T41(1, false);

    /* renamed from: a */
    public final /* synthetic */ int f14374a;

    /* renamed from: b */
    public Object f14375b;

    public /* synthetic */ T41(int i, boolean z) {
        this.f14374a = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0047 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object m6912k(p000.T41 r4, java.lang.String r5, boolean r6, p000.AbstractC0017AF r7) {
        /*
            boolean r0 = r7 instanceof p000.C11875l81
            if (r0 == 0) goto L13
            r0 = r7
            l81 r0 = (p000.C11875l81) r0
            int r1 = r0.f51380i
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f51380i = r1
            goto L18
        L13:
            l81 r0 = new l81
            r0.<init>(r4, r7)
        L18:
            java.lang.Object r7 = r0.f51378g
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r0.f51380i
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            java.lang.String r5 = r0.f51377f
            p000.AbstractC13426uh0.m34954S(r7)
            goto L43
        L29:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L31:
            p000.AbstractC13426uh0.m34954S(r7)
            java.lang.Object r4 = r4.f14375b
            O5 r4 = (p000.C0941O5) r4
            r0.f51377f = r5
            r0.f51380i = r3
            java.lang.Object r7 = r4.m5166s(r5, r6, r0)
            if (r7 != r1) goto L43
            return r1
        L43:
            el0 r7 = (p000.C10827el0) r7
            if (r7 != 0) goto L49
            r4 = 0
            return r4
        L49:
            g81 r4 = new g81
            double r0 = r7.f44379a
            java.lang.String r6 = r7.f44380b
            r4.<init>(r0, r5, r6)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.T41.m6912k(T41, java.lang.String, boolean, AF):java.lang.Object");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r1v2 Sn1, still in use, count: 2, list:
          (r1v2 Sn1) from 0x0096: PHI (r1v3 Sn1) = (r1v2 Sn1), (r1v4 Sn1) binds: [B:43:0x0087, B:46:0x009c] A[DONT_GENERATE, DONT_INLINE]
          (r1v2 Sn1) from 0x0072: MOVE (r4v7 Sn1) = (r1v2 Sn1)
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:162)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:127)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:91)
        	at jadx.core.utils.InsnRemover.addAndUnbind(InsnRemover.java:57)
        	at jadx.core.dex.visitors.ModVisitor.removeStep(ModVisitor.java:447)
        	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
        */
    /* renamed from: o */
    public static p000.C9653Sn1 m6913o(java.util.List r26, int r27, int r28, java.lang.String r29, java.lang.String r30) {
        /*
            Method dump skipped, instructions count: 433
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.T41.m6913o(java.util.List, int, int, java.lang.String, java.lang.String):Sn1");
    }

    /* renamed from: u */
    public static String m6914u(C9707Tn1 c9707Tn1) {
        AbstractC10379bz0.m10865q(c9707Tn1, "data");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("google", m6915v(c9707Tn1.f14985a));
        jSONObject.put("cloudflare", m6915v(c9707Tn1.f14986b));
        C9653Sn1 c9653Sn1 = c9707Tn1.f14987c;
        if (c9653Sn1 != null) {
            jSONObject.put("gateway", m6915v(c9653Sn1));
        } else {
            jSONObject.put("gateway", JSONObject.NULL);
        }
        String jSONObject2 = jSONObject.toString();
        AbstractC10379bz0.m10864p(jSONObject2, "toString(...)");
        return jSONObject2;
    }

    /* renamed from: v */
    public static JSONObject m6915v(C9653Sn1 c9653Sn1) {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("latency", c9653Sn1.f14126a);
        jSONObject.put("packetLoss", c9653Sn1.f14127b);
        jSONObject.put("jitter", c9653Sn1.f14128c);
        jSONObject.put("spikes", c9653Sn1.f14129d);
        jSONObject.put("isLatestSpike", c9653Sn1.f14130e);
        jSONObject.put("minLatency", c9653Sn1.f14131f);
        jSONObject.put("maxLatency", c9653Sn1.f14132g);
        jSONObject.put("packetsSent", c9653Sn1.f14133h);
        jSONObject.put("packetsReceived", c9653Sn1.f14134i);
        jSONObject.put("host", c9653Sn1.f14135j);
        jSONObject.put("protocol", c9653Sn1.f14136k);
        return jSONObject;
    }

    /* renamed from: A */
    public InterfaceC6464dx m6916A(C12220nF1 c12220nF1) {
        C10111aL0 c10111aL0;
        AbstractC10379bz0.m10865q(c12220nF1, "javaClass");
        C9576Rc0 m32659c = c12220nF1.m32659c();
        if (m32659c != null) {
            EnumC11422iO0[] enumC11422iO0Arr = EnumC11422iO0.f47096a;
        }
        Class<?> declaringClass = c12220nF1.f53079a.getDeclaringClass();
        C12220nF1 c12220nF12 = declaringClass != null ? new C12220nF1(declaringClass) : null;
        if (c12220nF12 != null) {
            InterfaceC6464dx m6916A = m6916A(c12220nF12);
            InterfaceC10139aZ0 mo4949M = m6916A != null ? m6916A.mo4949M() : null;
            InterfaceC8602zx mo388e = mo4949M != null ? mo4949M.mo388e(c12220nF1.m32661e(), T81.f14498h) : null;
            if (mo388e instanceof InterfaceC6464dx) {
                return (InterfaceC6464dx) mo388e;
            }
        } else if (m32659c != null && (c10111aL0 = (C10111aL0) AbstractC8207tz.m34797S0(Uv2.m7483R(((C10274bL0) this.f14375b).m10639c(m32659c.m6439b())))) != null) {
            C11090gL0 c11090gL0 = c10111aL0.f19965k.f52206d;
            c11090gL0.getClass();
            return c11090gL0.m29762v(c12220nF1.m32661e(), c12220nF1);
        }
        return null;
    }

    /* renamed from: B */
    public void mo6917B() {
        View view;
        View view2 = (View) this.f14375b;
        if (view2 == null) {
            return;
        }
        if (view2.isInEditMode() || view2.onCheckIsTextEditor()) {
            view2.requestFocus();
            view = view2;
        } else {
            view = view2.getRootView().findFocus();
        }
        if (view == null) {
            view = view2.getRootView().findViewById(R.id.content);
        }
        if (view == null || !view.hasWindowFocus()) {
            return;
        }
        view.post(new RunnableC13563vX1(view, 0));
    }

    @Override // p000.W01
    /* renamed from: G */
    public V01 mo8G(C1320Ts c1320Ts) {
        return new C8587zi(0, (AssetManager) this.f14375b, this);
    }

    @Override // p000.YH1
    /* renamed from: a */
    public void mo836a(Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        try {
            ((C8124so) this.f14375b).m34425a(bitmap);
        } finally {
            bitmap.recycle();
        }
    }

    @Override // p000.InterfaceC0549IJ
    /* renamed from: b */
    public void mo3443b() {
    }

    @Override // p000.HZ0
    /* renamed from: c */
    public void mo3228c(MenuC12588pZ0 menuC12588pZ0, boolean z) {
        if (menuC12588pZ0 instanceof T12) {
            ((T12) menuC12588pZ0).f14326z.mo6900k().m33300c(false);
        }
        HZ0 hz0 = ((C0672K3) this.f14375b).f7572e;
        if (hz0 != null) {
            hz0.mo3228c(menuC12588pZ0, z);
        }
    }

    @Override // p000.InterfaceC0549IJ
    /* renamed from: d */
    public Object mo3444d() {
        ByteBuffer byteBuffer = (ByteBuffer) this.f14375b;
        byteBuffer.position(0);
        return byteBuffer;
    }

    @Override // p000.InterfaceC8853Ds1
    /* renamed from: e */
    public void mo1666e() {
        Log.d("ProfileInstaller", "DIAGNOSTIC_PROFILE_IS_COMPRESSED");
    }

    @Override // p000.InterfaceC8853Ds1
    /* renamed from: f */
    public void mo1667f(int i, Object obj) {
        String str;
        switch (i) {
            case 1:
                str = "RESULT_INSTALL_SUCCESS";
                break;
            case 2:
                str = "RESULT_ALREADY_INSTALLED";
                break;
            case 3:
                str = "RESULT_UNSUPPORTED_ART_VERSION";
                break;
            case 4:
                str = "RESULT_NOT_WRITABLE";
                break;
            case 5:
                str = "RESULT_DESIRED_FORMAT_UNSUPPORTED";
                break;
            case 6:
                str = "RESULT_BASELINE_PROFILE_NOT_FOUND";
                break;
            case 7:
                str = "RESULT_IO_EXCEPTION";
                break;
            case 8:
                str = "RESULT_PARSE_EXCEPTION";
                break;
            case 9:
            default:
                str = "";
                break;
            case 10:
                str = "RESULT_INSTALL_SKIP_FILE_SUCCESS";
                break;
            case 11:
                str = "RESULT_DELETE_SKIP_FILE_SUCCESS";
                break;
        }
        if (i == 6 || i == 7 || i == 8) {
            AbstractC6925S.m30752i("ProfileInstaller", str, (Throwable) obj);
        } else {
            Log.d("ProfileInstaller", str);
        }
        ((ProfileInstallReceiver) this.f14375b).setResultCode(i);
    }

    @Override // p000.InterfaceC1343UE
    /* renamed from: g */
    public ContentInfo mo6918g() {
        return (ContentInfo) this.f14375b;
    }

    @Override // p000.InterfaceC1343UE
    public int getSource() {
        int source;
        source = ((ContentInfo) this.f14375b).getSource();
        return source;
    }

    @Override // p000.InterfaceC1343UE
    /* renamed from: h */
    public ClipData mo6919h() {
        ClipData clip;
        clip = ((ContentInfo) this.f14375b).getClip();
        return clip;
    }

    @Override // p000.InterfaceC8522yi
    /* renamed from: i */
    public InterfaceC8493yJ mo5157i(AssetManager assetManager, String str) {
        return new V60(assetManager, str, 1);
    }

    @Override // p000.InterfaceC1343UE
    /* renamed from: j */
    public int mo6920j() {
        int flags;
        flags = ((ContentInfo) this.f14375b).getFlags();
        return flags;
    }

    /* JADX WARN: Code restructure failed: missing block: B:140:0x0268, code lost:
    
        throw androidx.media3.common.ParserException.createForMalformedContainer("EBML lacing sample size out of range.", null);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void m6921l(int r25, int r26, p000.InterfaceC12520p50 r27) {
        /*
            Method dump skipped, instructions count: 796
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.T41.m6921l(int, int, p50):void");
    }

    @Override // p000.DU1
    public void lock() {
        ((ReentrantLock) this.f14375b).lock();
    }

    @Override // p000.InterfaceC1674ZG
    /* renamed from: m */
    public Object mo6922m(CorruptionException corruptionException) {
        return ((Function1) this.f14375b).invoke(corruptionException);
    }

    @Override // p000.InterfaceC8000r3
    /* renamed from: n */
    public boolean mo2634n(View view) {
        AbstractC7541kX abstractC7541kX = (AbstractC7541kX) this.f14375b;
        if (!AbstractC7541kX.m31972k(view) || abstractC7541kX.m31979f(view) == 2) {
            return false;
        }
        abstractC7541kX.m31975b(view);
        return true;
    }

    @Override // com.adjust.sdk.OnDeeplinkResolvedListener
    public void onDeeplinkResolved(String str) {
        Callback callback = (Callback) this.f14375b;
        if (callback != null) {
            callback.invoke(str);
        }
    }

    @Override // p000.InterfaceC0030AS
    public void onResume() {
        UiThreadUtil.assertOnUiThread();
        ReactInstanceManagerInspectorTarget reactInstanceManagerInspectorTarget = ((C12207nA1) this.f14375b).f52987q;
        if (reactInstanceManagerInspectorTarget != null) {
            reactInstanceManagerInspectorTarget.sendDebuggerResumeCommand();
        }
    }

    /* renamed from: p */
    public void m6923p(String str, Throwable th) {
        AbstractC10379bz0.m10865q(str, "message");
        m6927t(EnumC13878xS0.f60389e, str, th);
    }

    /* renamed from: q */
    public SharedPreferences m6924q() {
        if (((SharedPreferences) this.f14375b) == null) {
            this.f14375b = AbstractC10075a61.f19816h.getSharedPreferences("io.invertase.firebase", 0);
        }
        return (SharedPreferences) this.f14375b;
    }

    /* renamed from: r */
    public void mo6925r() {
        View view = (View) this.f14375b;
        if (view != null) {
            ((InputMethodManager) view.getContext().getSystemService("input_method")).hideSoftInputFromWindow(view.getWindowToken(), 0);
        }
    }

    /* renamed from: s */
    public void m6926s(int i, long j) {
        ZW0 zw0 = (ZW0) this.f14375b;
        if (i == 20529) {
            if (j == 0) {
                return;
            }
            throw ParserException.createForMalformedContainer("ContentEncodingOrder " + j + " not supported", null);
        }
        if (i == 20530) {
            if (j == 1) {
                return;
            }
            throw ParserException.createForMalformedContainer("ContentEncodingScope " + j + " not supported", null);
        }
        switch (i) {
            case MRAID_JS_WRITE_FAILED_VALUE:
                zw0.m8988f(i);
                zw0.f19387w.f18629d = (int) j;
                return;
            case PRIVACY_URL_ERROR_VALUE:
                zw0.m8988f(i);
                zw0.f19387w.f18622W = j == 1;
                return;
            case 155:
                zw0.f19345K = zw0.m8992m(j);
                return;
            case 159:
                zw0.m8988f(i);
                zw0.f19387w.f18615P = (int) j;
                return;
            case 176:
                zw0.m8988f(i);
                zw0.f19387w.f18638m = (int) j;
                return;
            case 179:
                zw0.m8987d(i);
                zw0.f19339E.add(zw0.m8992m(j));
                return;
            case 186:
                zw0.m8988f(i);
                zw0.f19387w.f18639n = (int) j;
                return;
            case 215:
                zw0.m8988f(i);
                zw0.f19387w.f18628c = (int) j;
                return;
            case NNTPReply.NEW_NEWSGROUP_LIST_FOLLOWS /* 231 */:
                zw0.f19338D = zw0.m8992m(j);
                return;
            case TelnetCommand.ABORT /* 238 */:
                zw0.f19352R = (int) j;
                return;
            case TelnetCommand.NOP /* 241 */:
                if (zw0.f19341G) {
                    return;
                }
                zw0.m8987d(i);
                zw0.f19340F.add(j);
                zw0.f19341G = true;
                return;
            case 251:
                zw0.f19353S = true;
                return;
            case 16871:
                zw0.m8988f(i);
                zw0.f19387w.f18632g = (int) j;
                return;
            case 16980:
                if (j == 3) {
                    return;
                }
                throw ParserException.createForMalformedContainer("ContentCompAlgo " + j + " not supported", null);
            case 17029:
                if (j < 1 || j > 2) {
                    throw ParserException.createForMalformedContainer("DocTypeReadVersion " + j + " not supported", null);
                }
                return;
            case 17143:
                if (j == 1) {
                    return;
                }
                throw ParserException.createForMalformedContainer("EBMLReadVersion " + j + " not supported", null);
            case 18401:
                if (j == 5) {
                    return;
                }
                throw ParserException.createForMalformedContainer("ContentEncAlgo " + j + " not supported", null);
            case 18408:
                if (j == 1) {
                    return;
                }
                throw ParserException.createForMalformedContainer("AESSettingsCipherMode " + j + " not supported", null);
            case 21420:
                zw0.f19390z = j + zw0.f19383s;
                return;
            case 21432:
                int i2 = (int) j;
                zw0.m8988f(i);
                if (i2 == 0) {
                    zw0.f19387w.f18649x = 0;
                    return;
                }
                if (i2 == 1) {
                    zw0.f19387w.f18649x = 2;
                    return;
                } else if (i2 == 3) {
                    zw0.f19387w.f18649x = 1;
                    return;
                } else {
                    if (i2 != 15) {
                        return;
                    }
                    zw0.f19387w.f18649x = 3;
                    return;
                }
            case 21680:
                zw0.m8988f(i);
                zw0.f19387w.f18641p = (int) j;
                return;
            case 21682:
                zw0.m8988f(i);
                zw0.f19387w.f18643r = (int) j;
                return;
            case 21690:
                zw0.m8988f(i);
                zw0.f19387w.f18642q = (int) j;
                return;
            case 21930:
                zw0.m8988f(i);
                zw0.f19387w.f18621V = j == 1;
                return;
            case 21938:
                zw0.m8988f(i);
                YW0 yw0 = zw0.f19387w;
                yw0.f18650y = true;
                yw0.f18640o = (int) j;
                return;
            case 21998:
                zw0.m8988f(i);
                zw0.f19387w.f18631f = (int) j;
                return;
            case 22186:
                zw0.m8988f(i);
                zw0.f19387w.f18618S = j;
                return;
            case 22203:
                zw0.m8988f(i);
                zw0.f19387w.f18619T = j;
                return;
            case 25188:
                zw0.m8988f(i);
                zw0.f19387w.f18616Q = (int) j;
                return;
            case 30114:
                zw0.f19354T = j;
                return;
            case 30321:
                zw0.m8988f(i);
                int i3 = (int) j;
                if (i3 == 0) {
                    zw0.f19387w.f18644s = 0;
                    return;
                }
                if (i3 == 1) {
                    zw0.f19387w.f18644s = 1;
                    return;
                } else if (i3 == 2) {
                    zw0.f19387w.f18644s = 2;
                    return;
                } else {
                    if (i3 != 3) {
                        return;
                    }
                    zw0.f19387w.f18644s = 3;
                    return;
                }
            case 2352003:
                zw0.m8988f(i);
                zw0.f19387w.f18630e = (int) j;
                return;
            case 2807729:
                zw0.f19384t = j;
                return;
            default:
                switch (i) {
                    case 21945:
                        zw0.m8988f(i);
                        int i4 = (int) j;
                        if (i4 == 1) {
                            zw0.f19387w.f18601B = 2;
                            return;
                        } else {
                            if (i4 != 2) {
                                return;
                            }
                            zw0.f19387w.f18601B = 1;
                            return;
                        }
                    case 21946:
                        zw0.m8988f(i);
                        int isoTransferCharacteristicsToColorTransfer = ColorInfo.isoTransferCharacteristicsToColorTransfer((int) j);
                        if (isoTransferCharacteristicsToColorTransfer != -1) {
                            zw0.f19387w.f18600A = isoTransferCharacteristicsToColorTransfer;
                            return;
                        }
                        return;
                    case 21947:
                        zw0.m8988f(i);
                        zw0.f19387w.f18650y = true;
                        int isoColorPrimariesToColorSpace = ColorInfo.isoColorPrimariesToColorSpace((int) j);
                        if (isoColorPrimariesToColorSpace != -1) {
                            zw0.f19387w.f18651z = isoColorPrimariesToColorSpace;
                            return;
                        }
                        return;
                    case 21948:
                        zw0.m8988f(i);
                        zw0.f19387w.f18602C = (int) j;
                        return;
                    case 21949:
                        zw0.m8988f(i);
                        zw0.f19387w.f18603D = (int) j;
                        return;
                    default:
                        return;
                }
        }
    }

    /* renamed from: t */
    public void m6927t(EnumC13878xS0 enumC13878xS0, String str, Throwable th) {
        EnumC13878xS0.f60386b.getClass();
        if (C10381bz2.m10881F(enumC13878xS0) >= 4) {
            Iterator it = ((List) this.f14375b).iterator();
            while (it.hasNext()) {
                ((AbstractC10451cS0) it.next()).mo2309a(enumC13878xS0, str, th);
            }
        }
    }

    public String toString() {
        switch (this.f14374a) {
            case 10:
                return "ContentInfoCompat{" + ((ContentInfo) this.f14375b) + "}";
            default:
                return super.toString();
        }
    }

    @Override // p000.DU1
    public void unlock() {
        ((ReentrantLock) this.f14375b).unlock();
    }

    @Override // p000.InterfaceC9469Pc1
    /* renamed from: w */
    public Object mo5470w() {
        Class cls = (Class) this.f14375b;
        try {
            return Qj2.f12635a.mo4474a(cls);
        } catch (Exception e) {
            throw new RuntimeException(AbstractC9327Mm1.m4811r("Unable to create instance of ", ". Registering an InstanceCreator or a TypeAdapter for this type, or adding a no-args constructor may fix this problem.", cls), e);
        }
    }

    @Override // p000.HZ0
    /* renamed from: x */
    public boolean mo3229x(MenuC12588pZ0 menuC12588pZ0) {
        C0672K3 c0672k3 = (C0672K3) this.f14375b;
        if (menuC12588pZ0 == c0672k3.f7570c) {
            return false;
        }
        c0672k3.f7592y = ((T12) menuC12588pZ0).f14325A.f59115a;
        HZ0 hz0 = c0672k3.f7572e;
        if (hz0 != null) {
            return hz0.mo3229x(menuC12588pZ0);
        }
        return false;
    }

    /* renamed from: y */
    public void m6928y(View view, int i, boolean z) {
        ((AutofillManager) this.f14375b).notifyViewVisibilityChanged(view, i, z);
    }

    /* renamed from: z */
    public void m6929z(Object obj, boolean z) {
        InterfaceC0993Os interfaceC0993Os = (InterfaceC0993Os) obj;
        C1320Ts c1320Ts = (C1320Ts) this.f14375b;
        synchronized (c1320Ts) {
            try {
                if (z) {
                    ((LinkedHashSet) c1320Ts.f15041e).add(interfaceC0993Os);
                } else {
                    ((LinkedHashSet) c1320Ts.f15041e).remove(interfaceC0993Os);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public /* synthetic */ T41(Object obj, int i) {
        this.f14374a = i;
        this.f14375b = obj;
    }

    public T41(int i) {
        this.f14374a = i;
        switch (i) {
            case 20:
                this.f14375b = new R01(500L);
                break;
            case 21:
                this.f14375b = new C0941O5(22);
                break;
            case 27:
                this.f14375b = new Region();
                break;
            default:
                this.f14375b = new ArrayList();
                break;
        }
    }

    public T41(TA1 ta1) {
        this.f14374a = 8;
        this.f14375b = new C0941O5(ta1, 9);
    }

    public T41(ContentInfo contentInfo) {
        this.f14374a = 10;
        contentInfo.getClass();
        this.f14375b = AbstractC1151RE.m6302r(contentInfo);
    }
}
