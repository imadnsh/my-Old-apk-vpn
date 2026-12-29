package p000;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.os.ParcelFileDescriptor;
import android.telephony.SubscriptionManager;
import android.telephony.TelephonyManager;
import android.util.Log;
import androidx.datastore.core.CorruptionException;
import androidx.media3.common.PlaybackException;
import com.speedchecker.android.sdk.Models.Passive.PState;
import com.unity3d.services.UnityAdsConstants;
import expo.modules.kotlin.types.folly.FollyDynamicExtensionConverter;
import io.sentry.android.core.AbstractC6925S;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.InputStream;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.SocketTimeoutException;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import org.json.JSONObject;

/* renamed from: bz2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C10381bz2 implements X80, InterfaceC6424dJ, GN0, InterfaceC8325vm, InterfaceC1382Ur, InterfaceC2003cF, InterfaceC6697hU, Cl2, InterfaceC13169t40, InterfaceC10240b70, InterfaceC11192gy0, InterfaceC1674ZG {

    /* renamed from: b */
    public static C10381bz2 f22190b;

    /* renamed from: h */
    public static final C10381bz2 f22196h;

    /* renamed from: j */
    public static final C12732qP1 f22198j;

    /* renamed from: a */
    public final /* synthetic */ int f22201a;

    /* renamed from: c */
    public static final C1058Ps f22191c = new C1058Ps(9);

    /* renamed from: d */
    public static final byte[] f22192d = {-85, -51, 1, 0, 0, 1, 0, 0, 0, 0, 0, 0, 6, 103, 111, 111, 103, 108, 101, 3, 99, 111, 109, 0, 0, 1, 0, 1};

    /* renamed from: e */
    public static final C10381bz2 f22193e = new C10381bz2(3);

    /* renamed from: f */
    public static final C10381bz2 f22194f = new C10381bz2(4);

    /* renamed from: g */
    public static final C10381bz2 f22195g = new C10381bz2(5);

    /* renamed from: i */
    public static final C10381bz2 f22197i = new C10381bz2(8);

    /* renamed from: k */
    public static final C12732qP1 f22199k = new C12732qP1(7);

    /* renamed from: l */
    public static final C10856eu2 f22200l = new C10856eu2();

    static {
        int i = 6;
        f22196h = new C10381bz2(i);
        f22198j = new C12732qP1(i);
    }

    public /* synthetic */ C10381bz2(int i) {
        this.f22201a = i;
    }

    /* renamed from: A */
    public static TelephonyManager m10876A(Context context) {
        return m10886x(context).createForSubscriptionId(m10877B().intValue());
    }

    /* renamed from: B */
    public static Integer m10877B() {
        return Integer.valueOf(SubscriptionManager.getDefaultDataSubscriptionId());
    }

    /* renamed from: C */
    public static JSONObject m10878C(Context context) {
        try {
            JSONObject jSONObject = new JSONObject();
            for (PState pState : PState.getPStatePerSIMList(context)) {
                pState.generateNewState(context);
                pState.fillJson(jSONObject, true);
            }
            return jSONObject;
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: D */
    public static N01 m10879D(EnumC12159mu1 enumC12159mu1) {
        int i = enumC12159mu1 == null ? -1 : AbstractC9775Uu1.f15854a[enumC12159mu1.ordinal()];
        return i != 1 ? i != 2 ? i != 3 ? i != 4 ? N01.f9825b : N01.f9826c : N01.f9828e : N01.f9827d : N01.f9825b;
    }

    /* renamed from: E */
    public static boolean m10880E(String str) {
        try {
            InetAddress byName = InetAddress.getByName(str);
            DatagramSocket datagramSocket = new DatagramSocket();
            try {
                datagramSocket.setSoTimeout(PlaybackException.ERROR_CODE_VIDEO_FRAME_PROCESSOR_INIT_FAILED);
                datagramSocket.send(new DatagramPacket(f22192d, 28, byName, 53));
                datagramSocket.receive(new DatagramPacket(new byte[512], 512));
                datagramSocket.close();
                return true;
            } finally {
            }
        } catch (SocketTimeoutException unused) {
            Log.i("DnsUdpProbe", "DNS server " + str + " did not answer within 7000ms");
            return false;
        } catch (Exception e) {
            AbstractC6925S.m30769z("DnsUdpProbe", "DNS UDP probe to " + str + " failed: " + e.getMessage());
            return false;
        }
    }

    /* renamed from: F */
    public static int m10881F(EnumC13878xS0 enumC13878xS0) {
        switch (enumC13878xS0.ordinal()) {
            case 0:
            case 1:
            case 2:
            case 3:
                return 3;
            case 4:
                return 4;
            case 5:
                return 5;
            case 6:
                return 6;
            case 7:
                return 7;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    /* renamed from: t */
    public static C10381bz2 m10882t() {
        if (f22190b == null) {
            synchronized (C10381bz2.class) {
                try {
                    if (f22190b == null) {
                        f22190b = new C10381bz2(0);
                    }
                } finally {
                }
            }
        }
        return f22190b;
    }

    /* renamed from: u */
    public static Integer m10883u(Context context) {
        if (context == null) {
            return null;
        }
        return Integer.valueOf(m10886x(context.getApplicationContext()).getPhoneCount());
    }

    /* renamed from: v */
    public static boolean m10884v(List list) {
        HashSet m10885w = m10885w();
        HashSet hashSet = new HashSet();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            hashSet.add(Integer.valueOf(((PState) it.next()).subscriptionId));
        }
        return !m10885w.equals(hashSet);
    }

    /* renamed from: w */
    public static HashSet m10885w() {
        HashSet hashSet = new HashSet();
        hashSet.add(Integer.valueOf(SubscriptionManager.getDefaultDataSubscriptionId()));
        hashSet.add(Integer.valueOf(SubscriptionManager.getDefaultSubscriptionId()));
        hashSet.add(Integer.valueOf(SubscriptionManager.getDefaultSmsSubscriptionId()));
        hashSet.add(Integer.valueOf(SubscriptionManager.getDefaultVoiceSubscriptionId()));
        hashSet.remove(-1);
        return hashSet;
    }

    /* renamed from: x */
    public static TelephonyManager m10886x(Context context) {
        return (TelephonyManager) context.getSystemService("phone");
    }

    /* renamed from: y */
    public static Integer m10887y() {
        return Integer.valueOf(SubscriptionManager.getDefaultSubscriptionId());
    }

    /* renamed from: z */
    public static C10381bz2 m10888z(int i, Context context) {
        AbstractC12776qh2.m33651n(i != 0, "Cannot create a CalendarItemStyle with a styleResId of 0");
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(i, AbstractC9615Rv1.f13498s);
        Rect rect = new Rect(obtainStyledAttributes.getDimensionPixelOffset(0, 0), obtainStyledAttributes.getDimensionPixelOffset(2, 0), obtainStyledAttributes.getDimensionPixelOffset(1, 0), obtainStyledAttributes.getDimensionPixelOffset(3, 0));
        AbstractC1609YI.m8529k(context, obtainStyledAttributes, 4);
        AbstractC1609YI.m8529k(context, obtainStyledAttributes, 9);
        AbstractC1609YI.m8529k(context, obtainStyledAttributes, 7);
        obtainStyledAttributes.getDimensionPixelSize(8, 0);
        DS1.m1514e(context, obtainStyledAttributes.getResourceId(5, 0), obtainStyledAttributes.getResourceId(6, 0)).m1190a();
        obtainStyledAttributes.recycle();
        C10381bz2 c10381bz2 = new C10381bz2(14);
        AbstractC12776qh2.m33654p(rect.left);
        AbstractC12776qh2.m33654p(rect.top);
        AbstractC12776qh2.m33654p(rect.right);
        AbstractC12776qh2.m33654p(rect.bottom);
        return c10381bz2;
    }

    @Override // p000.InterfaceC1382Ur
    /* renamed from: a */
    public Class mo7430a() {
        switch (this.f22201a) {
            case 13:
                return InputStream.class;
            default:
                return ParcelFileDescriptor.class;
        }
    }

    @Override // p000.InterfaceC10240b70
    /* renamed from: b */
    public void mo10555b(Object obj) {
        ((ParcelFileDescriptor) obj).close();
    }

    @Override // p000.InterfaceC2003cF
    /* renamed from: c */
    public long mo6958c(long j, long j2) {
        float intBitsToFloat = Float.intBitsToFloat((int) (j2 >> 32)) / Float.intBitsToFloat((int) (j >> 32));
        float intBitsToFloat2 = Float.intBitsToFloat((int) (j2 & 4294967295L)) / Float.intBitsToFloat((int) (j & 4294967295L));
        long floatToRawIntBits = (Float.floatToRawIntBits(intBitsToFloat) << 32) | (Float.floatToRawIntBits(intBitsToFloat2) & 4294967295L);
        int i = QL1.f12418a;
        return floatToRawIntBits;
    }

    @Override // p000.InterfaceC11192gy0
    public Object convert(Object obj) {
        EnumC10534cw0 enumC10534cw0;
        switch (((Integer) obj).intValue()) {
            case 0:
                enumC10534cw0 = EnumC10534cw0.CAPABILITY_UNSPECIFIED;
                break;
            case 1:
                enumC10534cw0 = EnumC10534cw0.CAPABILITY_WORK_MANAGER;
                break;
            case 2:
                enumC10534cw0 = EnumC10534cw0.CAPABILITY_WORK_MANAGER_DATABASE_IMPL;
                break;
            case 3:
                enumC10534cw0 = EnumC10534cw0.CAPABILITY_ANDROIDX_STARTUP_PROVIDER;
                break;
            case 4:
                enumC10534cw0 = EnumC10534cw0.CAPABILITY_CRONET;
                break;
            case 5:
                enumC10534cw0 = EnumC10534cw0.CAPABILITY_CRONET_FALLBACK_PROVIDER;
                break;
            case 6:
                enumC10534cw0 = EnumC10534cw0.CAPABILITY_OKHTTP3;
                break;
            case 7:
                enumC10534cw0 = EnumC10534cw0.CAPABILITY_PLAY_SERVICES_BASE;
                break;
            case 8:
                enumC10534cw0 = EnumC10534cw0.CAPABILITY_OMID;
                break;
            case 9:
                enumC10534cw0 = EnumC10534cw0.CAPABILITY_INSTALL_REFERRER;
                break;
            case 10:
                enumC10534cw0 = EnumC10534cw0.CAPABILITY_APP_SET_ID;
                break;
            case 11:
                enumC10534cw0 = EnumC10534cw0.CAPABILITY_FIREBASE_INSTALLATIONS;
                break;
            case 12:
                enumC10534cw0 = EnumC10534cw0.CAPABILITY_BILLING_CLIENT;
                break;
            case 13:
                enumC10534cw0 = EnumC10534cw0.CAPABILITY_AD_QUALITY;
                break;
            default:
                enumC10534cw0 = null;
                break;
        }
        return enumC10534cw0 == null ? EnumC10534cw0.UNRECOGNIZED : enumC10534cw0;
    }

    @Override // p000.InterfaceC6697hU
    /* renamed from: d */
    public File mo10889d(KF0 kf0) {
        return null;
    }

    @Override // p000.InterfaceC8325vm
    /* renamed from: e */
    public boolean mo4558e(float f) {
        throw new IllegalStateException("not implemented");
    }

    @Override // p000.InterfaceC8325vm
    /* renamed from: f */
    public RG0 mo4559f() {
        throw new IllegalStateException("not implemented");
    }

    @Override // p000.Cl2
    /* renamed from: g */
    public int mo1386g(Object obj) {
        return ((C11607jZ0) obj).m31624p();
    }

    @Override // p000.InterfaceC8325vm
    /* renamed from: h */
    public boolean mo4560h(float f) {
        return false;
    }

    @Override // p000.GN0
    /* renamed from: i */
    public void mo2571i(VN0 vn0) {
        vn0.onStart();
    }

    @Override // p000.InterfaceC8325vm
    public boolean isEmpty() {
        return true;
    }

    @Override // p000.InterfaceC6697hU
    /* renamed from: j */
    public void mo10890j(KF0 kf0, C0495HS c0495hs) {
    }

    @Override // p000.InterfaceC1382Ur
    /* renamed from: k */
    public Object mo7431k(byte[] bArr) {
        return new ByteArrayInputStream(bArr);
    }

    @Override // p000.InterfaceC8325vm
    /* renamed from: l */
    public float mo4561l() {
        return UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
    }

    @Override // p000.InterfaceC1674ZG
    /* renamed from: m */
    public Object mo6922m(CorruptionException corruptionException) {
        throw corruptionException;
    }

    @Override // p000.GN0
    /* renamed from: n */
    public void mo2572n(VN0 vn0) {
    }

    @Override // p000.InterfaceC6424dJ
    /* renamed from: o */
    public Iterable mo5464o(Object obj) {
        int i = C12231nL0.f53129p;
        Collection mo1042b = ((InterfaceC6464dx) obj).mo2811o().mo1042b();
        AbstractC10379bz0.m10864p(mo1042b, "getSupertypes(...)");
        return new C7755ni(AbstractC13386uQ1.m34899p0(AbstractC8207tz.m34787I0(mo1042b), C10.f1529s), 3);
    }

    @Override // p000.InterfaceC10240b70
    /* renamed from: p */
    public Object mo10556p(File file) {
        return ParcelFileDescriptor.open(file, 268435456);
    }

    @Override // p000.InterfaceC13169t40
    /* renamed from: q */
    public Object mo6961q(Object obj) {
        switch (this.f22201a) {
            case 21:
                byte[] bArr = (byte[]) obj;
                if (bArr != null) {
                    return FollyDynamicExtensionConverter.f44530a.put(bArr);
                }
                return null;
            default:
                return obj;
        }
    }

    @Override // p000.InterfaceC8325vm
    /* renamed from: r */
    public float mo4562r() {
        return 1.0f;
    }

    @Override // p000.X80
    /* renamed from: s */
    public AbstractC13206tI0 mo8133s(C8803Cu1 c8803Cu1, String str, KU1 ku1, KU1 ku12) {
        AbstractC10379bz0.m10865q(c8803Cu1, "proto");
        AbstractC10379bz0.m10865q(str, "flexibleId");
        AbstractC10379bz0.m10865q(ku1, "lowerBound");
        AbstractC10379bz0.m10865q(ku12, "upperBound");
        return !str.equals("kotlin.jvm.PlatformType") ? X10.m8101c(W10.f16661m, str, ku1.toString(), ku12.toString()) : c8803Cu1.m5309j(ED0.f3239g) ? new C12334ny1(ku1, ku12) : AbstractC11621je0.m31696y(ku1, ku12);
    }
}
