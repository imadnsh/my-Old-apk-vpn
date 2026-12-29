package p000;

import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import com.facebook.react.views.progressbar.ReactProgressBarViewManager;
import com.speedchecker.android.sdk.Public.EDebug;
import com.speedchecker.android.sdk.Public.VoIPCallTaskResult;
import java.util.List;
import java.util.Locale;
import kotlin.NoWhenBranchMatchedException;

/* renamed from: Th1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C9695Th1 implements W01, InterfaceC13170t41, InterfaceC0128By, Aw2 {

    /* renamed from: a */
    public static C9695Th1 f14922a;

    /* renamed from: c */
    public static Ig2 m7066c(Eg2 eg2, OA0 oa0, HU1 hu1, AbstractC13206tI0 abstractC13206tI0) {
        AbstractC10379bz0.m10865q(oa0, ReactProgressBarViewManager.PROP_ATTR);
        AbstractC10379bz0.m10865q(hu1, "typeParameterUpperBoundEraser");
        if (!oa0.f10708c) {
            oa0 = OA0.m5181a(oa0, PA0.f11382a, false, null, null, 61);
        }
        int ordinal = oa0.f10707b.ordinal();
        if (ordinal != 0 && ordinal != 1) {
            if (ordinal == 2) {
                return new IZ1(abstractC13206tI0, Rl2.f13333c);
            }
            throw new NoWhenBranchMatchedException();
        }
        if (!eg2.mo1944s().f13338b) {
            return new IZ1(AbstractC0557IR.m3544e(eg2).m30018o(), Rl2.f13333c);
        }
        List parameters = abstractC13206tI0.mo362r0().getParameters();
        AbstractC10379bz0.m10864p(parameters, "getParameters(...)");
        return !parameters.isEmpty() ? new IZ1(abstractC13206tI0, Rl2.f13335e) : Ug2.m7398k(eg2, oa0);
    }

    /* renamed from: d */
    public static EnumC9749Uh1 m7067d(String str) {
        String lowerCase = str.toLowerCase(Locale.ROOT);
        AbstractC10379bz0.m10864p(lowerCase, "toLowerCase(...)");
        int hashCode = lowerCase.hashCode();
        if (hashCode == -1217487446) {
            if (lowerCase.equals("hidden")) {
                return EnumC9749Uh1.f15650c;
            }
            return null;
        }
        if (hashCode == -907680051) {
            if (lowerCase.equals("scroll")) {
                return EnumC9749Uh1.f15651d;
            }
            return null;
        }
        if (hashCode == 466743410 && lowerCase.equals("visible")) {
            return EnumC9749Uh1.f15649b;
        }
        return null;
    }

    @Override // p000.W01
    /* renamed from: G */
    public V01 mo8G(C1320Ts c1320Ts) {
        return new C12999s12(c1320Ts.m7115Q(Uri.class, AssetFileDescriptor.class), 0);
    }

    @Override // p000.Aw2
    /* renamed from: a */
    public void mo392a(int i) {
        EDebug.m27038l("ProbeCommands::GetVoIPResponse(): progress: " + i);
    }

    @Override // p000.InterfaceC0128By
    /* renamed from: b */
    public long mo943b() {
        return System.currentTimeMillis();
    }

    @Override // p000.InterfaceC13170t41
    public String getEventName() {
        return "topDidAppear";
    }

    @Override // p000.InterfaceC13170t41
    /* renamed from: h */
    public String mo7068h() {
        return "onDidAppear";
    }

    @Override // p000.Aw2
    /* renamed from: a */
    public void mo393a(VoIPCallTaskResult voIPCallTaskResult) {
    }
}
