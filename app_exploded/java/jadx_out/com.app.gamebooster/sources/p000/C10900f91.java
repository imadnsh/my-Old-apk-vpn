package p000;

import androidx.compose.p003ui.node.LayoutNode;
import androidx.media3.exoplayer.video.VideoSink$VideoSinkException;
import com.speedchecker.android.sdk.Public.EDebug;
import java.text.BreakIterator;
import java.util.Locale;

/* renamed from: f91, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C10900f91 implements InterfaceC11063g91, InterfaceC8091sH, InterfaceC13170t41, InterfaceC12421oX1, InterfaceC10998fn2, InterfaceC11067gA2 {
    /* renamed from: e */
    public static String m29307e(String str, J92 j92) {
        AbstractC10379bz0.m10865q(str, "text");
        int i = j92 == null ? -1 : K92.f7710a[j92.ordinal()];
        if (i == 1) {
            Locale locale = Locale.getDefault();
            AbstractC10379bz0.m10864p(locale, "getDefault(...)");
            String upperCase = str.toUpperCase(locale);
            AbstractC10379bz0.m10864p(upperCase, "toUpperCase(...)");
            return upperCase;
        }
        if (i == 2) {
            Locale locale2 = Locale.getDefault();
            AbstractC10379bz0.m10864p(locale2, "getDefault(...)");
            String lowerCase = str.toLowerCase(locale2);
            AbstractC10379bz0.m10864p(lowerCase, "toLowerCase(...)");
            return lowerCase;
        }
        if (i != 3) {
            return str;
        }
        BreakIterator wordInstance = BreakIterator.getWordInstance();
        wordInstance.setText(str);
        StringBuilder sb = new StringBuilder(str.length());
        int first = wordInstance.first();
        int next = wordInstance.next();
        while (true) {
            int i2 = next;
            int i3 = first;
            first = i2;
            if (first == -1) {
                String sb2 = sb.toString();
                AbstractC10379bz0.m10862n(sb2);
                return sb2;
            }
            String substring = str.substring(i3, first);
            AbstractC10379bz0.m10864p(substring, "substring(...)");
            if (substring.length() > 0) {
                char upperCase2 = Character.toUpperCase(substring.charAt(0));
                String substring2 = substring.substring(1);
                AbstractC10379bz0.m10864p(substring2, "substring(...)");
                substring = upperCase2 + substring2;
            }
            sb.append(substring);
            next = wordInstance.next();
        }
    }

    @Override // p000.InterfaceC11063g91
    /* renamed from: a */
    public boolean mo29006a(AbstractC11039g11 abstractC11039g11) {
        return false;
    }

    @Override // p000.InterfaceC10998fn2
    /* renamed from: b */
    public void mo5894b() {
    }

    @Override // p000.InterfaceC11063g91
    /* renamed from: c */
    public int mo29007c() {
        return 8;
    }

    @Override // p000.InterfaceC11067gA2
    /* renamed from: d */
    public void mo11151d(int i, Object obj) {
        if (i == 300) {
            EDebug.m27038l("BaseProbe::initUPnP:Error: " + obj);
        }
    }

    @Override // p000.InterfaceC11063g91
    /* renamed from: g */
    public void mo29008g(LayoutNode layoutNode, long j, C11802kk0 c11802kk0, int i, boolean z) {
        AbstractC11715k91 outerCoordinator$ui = layoutNode.getOuterCoordinator$ui();
        BI1 bi1 = AbstractC11715k91.f50636M;
        layoutNode.getOuterCoordinator$ui().m31864Z0(AbstractC11715k91.f50640Q, outerCoordinator$ui.m31858R0(j), c11802kk0, 1, z);
    }

    @Override // p000.InterfaceC13170t41
    public String getEventName() {
        return "topWillDisappear";
    }

    @Override // p000.InterfaceC13170t41
    /* renamed from: h */
    public String mo7068h() {
        return "onWillDisappear";
    }

    @Override // p000.InterfaceC10998fn2
    /* renamed from: i */
    public void mo5898i(VideoSink$VideoSinkException videoSink$VideoSinkException) {
    }

    @Override // p000.InterfaceC10998fn2
    /* renamed from: j */
    public void mo5899j() {
    }

    @Override // p000.InterfaceC11063g91
    /* renamed from: k */
    public boolean mo29009k(LayoutNode layoutNode) {
        KP1 m9511y = layoutNode.m9511y();
        boolean z = false;
        if (m9511y != null && m9511y.f7903d) {
            z = true;
        }
        return !z;
    }
}
