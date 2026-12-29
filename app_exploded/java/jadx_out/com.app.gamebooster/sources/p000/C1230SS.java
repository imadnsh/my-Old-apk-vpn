package p000;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.os.SystemClock;
import androidx.media3.common.C1848C;
import com.ironsource.C5266r2;
import com.onesignal.common.AndroidUtils;
import com.onesignal.core.internal.application.impl.ViewTreeObserverOnGlobalLayoutListenerC5477a;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* renamed from: SS */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C1230SS implements InterfaceC10839ep0, InterfaceC9810Vl0 {

    /* renamed from: h */
    public static final a f13889h = new a(null);

    /* renamed from: a */
    public final InterfaceC9864Wl0 f13890a;

    /* renamed from: b */
    public final C7875pD f13891b;

    /* renamed from: c */
    public final InterfaceC13115sm0 f13892c;

    /* renamed from: d */
    public final InterfaceC9814Vn0 f13893d;

    /* renamed from: e */
    public final c f13894e;

    /* renamed from: f */
    public Long f13895f;

    /* renamed from: g */
    public final ArrayList f13896g;

    /* renamed from: SS$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* renamed from: SS$b */
    public static final class b {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ b[] $VALUES;
        public static final b COPIED;
        public static final b DISABLED;
        public static final b NO_ID;
        private final String wire;

        static {
            b bVar = new b("COPIED", 0, "copied");
            COPIED = bVar;
            b bVar2 = new b("NO_ID", 1, "no_id");
            NO_ID = bVar2;
            b bVar3 = new b("DISABLED", 2, C5266r2.f37147e);
            DISABLED = bVar3;
            b[] bVarArr = {bVar, bVar2, bVar3};
            $VALUES = bVarArr;
            $ENTRIES = LV1.m4405s(bVarArr);
        }

        private b(String str, int i, String str2) {
            this.wire = str2;
        }

        public static b valueOf(String str) {
            return (b) Enum.valueOf(b.class, str);
        }

        public static b[] values() {
            return (b[]) $VALUES.clone();
        }

        /* renamed from: a */
        public final String m6717a() {
            return this.wire;
        }
    }

    /* renamed from: SS$c */
    public static final class c extends EI0 implements InterfaceC13254te0 {

        /* renamed from: i */
        public static final c f13897i = new c();

        public c() {
            super(0);
        }

        @Override // p000.InterfaceC13254te0
        public final Object invoke() {
            return Long.valueOf(SystemClock.elapsedRealtime());
        }
    }

    public C1230SS(InterfaceC9864Wl0 interfaceC9864Wl0, C7875pD c7875pD, InterfaceC13115sm0 interfaceC13115sm0, InterfaceC9814Vn0 interfaceC9814Vn0) {
        AbstractC10379bz0.m10865q(interfaceC9864Wl0, "applicationService");
        AbstractC10379bz0.m10865q(c7875pD, "configModelStore");
        AbstractC10379bz0.m10865q(interfaceC13115sm0, "featureManager");
        AbstractC10379bz0.m10865q(interfaceC9814Vn0, "eventRecorder");
        this.f13890a = interfaceC9864Wl0;
        this.f13891b = c7875pD;
        this.f13892c = interfaceC13115sm0;
        this.f13893d = interfaceC9814Vn0;
        this.f13894e = c.f13897i;
        this.f13896g = new ArrayList();
    }

    /* renamed from: a */
    public final void m6715a(b bVar, String str) {
        Object invoke;
        LinkedHashMap m29439l0 = AbstractC10949fW0.m29439l0(new Pair("gesture.result", bVar.m6717a()));
        if (str != null) {
            m29439l0.put("gesture.push_subscription_id", str);
        }
        InterfaceC9814Vn0 interfaceC9814Vn0 = this.f13893d;
        EnumC10477cd1 enumC10477cd1 = EnumC10477cd1.DEVICE_GESTURE;
        C10641dd1 c10641dd1 = (C10641dd1) interfaceC9814Vn0;
        AbstractC10379bz0.m10865q(enumC10477cd1, "event");
        try {
            if (!enumC10477cd1.m11070a(c10641dd1.f43482a)) {
                c10641dd1.m28842b("dropped " + enumC10477cd1.m11072c() + ", " + enumC10477cd1.m11071b());
                return;
            }
            C11430iS0 c11430iS0 = new C11430iS0(EnumC11756kS0.INFO, enumC10477cd1.m11072c(), AbstractC10949fW0.m29442o0(m29439l0, new Pair("event.name", enumC10477cd1.m11072c())), null, Long.valueOf(System.currentTimeMillis() * C1848C.MICROS_PER_SECOND), 8, null);
            C13611vo1 c13611vo1 = c10641dd1.f43487f;
            C11293hd1 c11293hd1 = new C11293hd1(c10641dd1, enumC10477cd1, c11430iS0);
            synchronized (c13611vo1) {
                invoke = c11293hd1.invoke();
            }
            String str2 = (String) invoke;
            if (str2 != null) {
                c10641dd1.m28842b(str2);
            }
        } catch (Throwable th) {
            c10641dd1.m28844d("failed to record " + enumC10477cd1.m11072c() + ": " + th.getMessage());
        }
    }

    /* renamed from: b */
    public final void m6716b(String str, b bVar, String str2) {
        Context context = ((ViewTreeObserverOnGlobalLayoutListenerC5477a) this.f13890a).f38468e;
        AbstractC10379bz0.m10862n(context);
        Object systemService = context.getSystemService("clipboard");
        ClipboardManager clipboardManager = systemService instanceof ClipboardManager ? (ClipboardManager) systemService : null;
        if (clipboardManager == null) {
            PS0.m5640g("DeviceGestureDetector: clipboard service unavailable, nothing copied", null);
            return;
        }
        try {
            clipboardManager.setPrimaryClip(ClipData.newPlainText("OneSignal subscription ID", str));
            PS0.m5636c("DeviceGestureDetector: clipboard set, gesture result " + bVar.m6717a(), null);
            m6715a(bVar, str2);
        } catch (Exception e) {
            PS0.m5640g("DeviceGestureDetector: clipboard write failed, nothing copied", e);
        }
    }

    @Override // p000.InterfaceC9810Vl0
    /* renamed from: g */
    public final void mo3149g() {
        long longValue = ((Number) this.f13894e.invoke()).longValue();
        synchronized (this) {
            this.f13895f = Long.valueOf(longValue);
        }
    }

    @Override // p000.InterfaceC9810Vl0
    /* renamed from: p */
    public final void mo3150p(boolean z) {
        boolean z2;
        String str;
        if (z) {
            return;
        }
        long longValue = ((Number) this.f13894e.invoke()).longValue();
        synchronized (this) {
            try {
                Long l = this.f13895f;
                this.f13895f = null;
                z2 = false;
                if (l == null) {
                    str = null;
                } else if (longValue - l.longValue() < 250) {
                    str = "ignored a " + (longValue - l.longValue()) + "ms background blip (rotation filter)";
                } else {
                    this.f13896g.add(Long.valueOf(longValue));
                    AbstractC8539yz.m36248A0(this.f13896g, new C1293TS(longValue));
                    str = "cycle " + this.f13896g.size() + "/6 within the window (background " + (longValue - l.longValue()) + "ms)";
                    if (this.f13896g.size() >= 6) {
                        this.f13896g.clear();
                        z2 = true;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (str != null) {
            PS0.m5639f("DeviceGestureDetector: ".concat(str));
        }
        if (z2) {
            C7791oD c7791oD = (C7791oD) this.f13891b.m32482a();
            String pushSubscriptionId = c7791oD.getPushSubscriptionId();
            Boolean consentRequired = c7791oD.getConsentRequired();
            Boolean bool = Boolean.TRUE;
            if (AbstractC10379bz0.m10859k(consentRequired, bool) && !AbstractC10379bz0.m10859k(c7791oD.getConsentGiven(), bool)) {
                PS0.m5634a("DeviceGestureDetector: gesture detected but privacy consent is not granted", null);
                return;
            }
            if (((C12357o60) this.f13892c).m32942a(Z50.SDK_DEVICE_GESTURE_DISABLED)) {
                PS0.m5634a("DeviceGestureDetector: gesture detected but disabled remotely", null);
                m6715a(b.DISABLED, null);
                return;
            }
            if (pushSubscriptionId != null && pushSubscriptionId.length() != 0) {
                C11645jm0.f50358a.getClass();
                if (!C11645jm0.m31772b(pushSubscriptionId)) {
                    f13889h.getClass();
                    m6716b("os: ".concat(pushSubscriptionId), b.COPIED, pushSubscriptionId);
                    return;
                }
            }
            m6716b("os: no subscription ID yet", b.NO_ID, null);
        }
    }

    @Override // p000.InterfaceC10839ep0
    public final void start() {
        AndroidUtils androidUtils = AndroidUtils.f38450a;
        ViewTreeObserverOnGlobalLayoutListenerC5477a viewTreeObserverOnGlobalLayoutListenerC5477a = (ViewTreeObserverOnGlobalLayoutListenerC5477a) this.f13890a;
        Context context = viewTreeObserverOnGlobalLayoutListenerC5477a.f38468e;
        AbstractC10379bz0.m10862n(context);
        androidUtils.getClass();
        if (AndroidUtils.m24980b(context, "com.onesignal.subscriptionIdCopyDisabled")) {
            PS0.m5636c("DeviceGestureDetector: disabled by com.onesignal.subscriptionIdCopyDisabled in the manifest, not starting", null);
        } else {
            viewTreeObserverOnGlobalLayoutListenerC5477a.m24992b(this);
        }
    }
}
