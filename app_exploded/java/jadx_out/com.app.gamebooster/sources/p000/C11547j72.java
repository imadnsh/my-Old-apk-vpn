package p000;

import android.app.ActivityOptions;
import android.app.PendingIntent;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.view.textclassifier.TextClassification;
import com.safedk.android.utils.Logger;
import com.unity3d.services.core.p020di.UnityAdsModule;
import com.unity3d.services.core.properties.ApplicationContextProvider;
import io.sentry.android.core.AbstractC6925S;
import java.io.File;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;
import org.apache.commons.p027io.FilenameUtils;

/* renamed from: j72, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final /* synthetic */ class C11547j72 implements InterfaceC13254te0 {

    /* renamed from: a */
    public final /* synthetic */ int f49814a;

    /* renamed from: b */
    public final /* synthetic */ Object f49815b;

    /* renamed from: c */
    public final /* synthetic */ Object f49816c;

    public /* synthetic */ C11547j72(int i, Object obj, Object obj2) {
        this.f49814a = i;
        this.f49815b = obj;
        this.f49816c = obj2;
    }

    public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p1) {
        Logger.m26786d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        p0.startActivity(p1);
    }

    /* JADX WARN: Type inference failed for: r4v3, types: [P32, kotlin.jvm.functions.Function1] */
    @Override // p000.InterfaceC13254te0
    public final Object invoke() {
        ActivityOptions pendingIntentBackgroundActivityStartMode;
        long j;
        long j2;
        C10901f92 m29106d;
        C10768eN0 c10768eN0;
        C8380wd c8380wd;
        MO0 mo0;
        File provideByteStringDataStore$lambda$8;
        int i = this.f49814a;
        Ti2 ti2 = Ti2.f14964a;
        Object obj = this.f49816c;
        Object obj2 = this.f49815b;
        switch (i) {
            case 0:
                Context context = (Context) obj2;
                TextClassification textClassification = (TextClassification) obj;
                String text = textClassification.getText();
                PendingIntent activity = PendingIntent.getActivity(context, text != null ? text.hashCode() : 0, textClassification.getIntent(), 201326592);
                if (Build.VERSION.SDK_INT >= 34) {
                    try {
                        pendingIntentBackgroundActivityStartMode = ActivityOptions.makeBasic().setPendingIntentBackgroundActivityStartMode(1);
                        activity.send(pendingIntentBackgroundActivityStartMode.toBundle());
                    } catch (PendingIntent.CanceledException e) {
                        AbstractC6925S.m30751h("TextClassification", "error sending pendingIntent: " + activity + " error: " + e);
                    }
                } else {
                    activity.send();
                }
                return ti2;
            case 1:
                AbstractC13263th0.m34687G((InterfaceC1218SG) obj2, null, EnumC1408VG.f16170d, new C13998y82((P32) obj, null), 1);
                return ti2;
            case 2:
                C12694q82 c12694q82 = (C12694q82) obj2;
                long j3 = ((C9024Gx0) ((V31) obj).getValue()).f5379a;
                C13089sd1 m33486i = c12694q82.m33486i();
                if (m33486i != null) {
                    long j4 = m33486i.f57104a;
                    C8380wd m33490m = c12694q82.m33490m();
                    if (m33490m != null && m33490m.f59823b.length() != 0) {
                        EnumC11473ij0 enumC11473ij0 = (EnumC11473ij0) c12694q82.f55352r.getValue();
                        int i2 = enumC11473ij0 == null ? -1 : AbstractC13020s82.f56727a[enumC11473ij0.ordinal()];
                        if (i2 != -1) {
                            if (i2 == 1 || i2 == 2) {
                                long j5 = c12694q82.m33491n().f883b;
                                int i3 = C13512v92.f58876c;
                                j2 = j5 >> 32;
                            } else {
                                if (i2 != 3) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                long j6 = c12694q82.m33491n().f883b;
                                int i4 = C13512v92.f58876c;
                                j2 = j6 & 4294967295L;
                            }
                            int i5 = (int) j2;
                            C10768eN0 c10768eN02 = c12694q82.f55338d;
                            if (c10768eN02 != null && (m29106d = c10768eN02.m29106d()) != null && (c10768eN0 = c12694q82.f55338d) != null && (c8380wd = c10768eN0.f44047a.f60920a) != null) {
                                int m29587r = C10987fk0.m29587r(c12694q82.f55336b.mo238N(i5), 0, c8380wd.f59823b.length());
                                float intBitsToFloat = Float.intBitsToFloat((int) (m29106d.m29311d(j4) >> 32));
                                C10738e92 c10738e92 = m29106d.f44681a;
                                S21 s21 = c10738e92.f43866b;
                                int m6609d = s21.m6609d(m29587r);
                                float m29014e = c10738e92.m29014e(m6609d);
                                float m29015f = c10738e92.m29015f(m6609d);
                                float m29585q = C10987fk0.m29585q(intBitsToFloat, Math.min(m29014e, m29015f), Math.max(m29014e, m29015f));
                                if (C9024Gx0.m2832a(j3, 0L) || Math.abs(intBitsToFloat - m29585q) <= ((int) (j3 >> 32)) / 2) {
                                    float m6611f = s21.m6611f(m6609d);
                                    j = (Float.floatToRawIntBits(m29585q) << 32) | (Float.floatToRawIntBits(((s21.m6607b(m6609d) - m6611f) / 2) + m6611f) & 4294967295L);
                                    return new C13089sd1(j);
                                }
                            }
                        }
                    }
                }
                j = 9205357640488583168L;
                return new C13089sd1(j);
            case 3:
                C7819ob c7819ob = (C7819ob) obj;
                LO0 lo0 = (LO0) ((C8315vd) obj2).f59219a;
                if (lo0 instanceof KO0) {
                    ((KO0) lo0).getClass();
                    try {
                        String str = ((KO0) lo0).f7889a;
                        c7819ob.getClass();
                        try {
                            safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(c7819ob.f54077a, new Intent("android.intent.action.VIEW", Uri.parse(str)));
                        } catch (ActivityNotFoundException e2) {
                            throw new IllegalArgumentException(AbstractC9327Mm1.m4803j(FilenameUtils.EXTENSION_SEPARATOR, "Can't open ", str), e2);
                        }
                    } catch (IllegalArgumentException unused) {
                    }
                } else if ((lo0 instanceof JO0) && (mo0 = ((JO0) lo0).f7088c) != null) {
                    mo0.onClick(lo0);
                }
                return ti2;
            case 4:
                provideByteStringDataStore$lambda$8 = UnityAdsModule.provideByteStringDataStore$lambda$8((ApplicationContextProvider) obj2, (String) obj);
                return provideByteStringDataStore$lambda$8;
            default:
                Ms2 ms2 = (Ms2) obj2;
                try {
                    AbstractC9028Gz0.f5412j.m33748a(ms2.f9712a, "/v1/events/batch", ms2.f9713b, (String) obj);
                } catch (Throwable th) {
                    AbstractC13426uh0.m34972o(th);
                }
                return ti2;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ C11547j72(InterfaceC1218SG interfaceC1218SG, Function1 function1) {
        this.f49814a = 1;
        this.f49815b = interfaceC1218SG;
        this.f49816c = (P32) function1;
    }

    public /* synthetic */ C11547j72(C11716k92 c11716k92, C8315vd c8315vd, C7819ob c7819ob) {
        this.f49814a = 3;
        this.f49815b = c8315vd;
        this.f49816c = c7819ob;
    }
}
