package p000;

import android.content.ClipData;
import android.content.ClipboardManager;
import com.facebook.react.bridge.ReactApplicationContext;
import com.vungle.ads.internal.protos.Sdk;
import expo.modules.clipboard.ClipboardUnavailableException;
import kotlin.Metadata;

@Metadata(m32049d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0007B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b"}, m32050d2 = {"Lry;", "Ln11;", "<init>", "()V", "Lq11;", "a", "()Lq11;", "ly", "expo-clipboard_release"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* renamed from: ry */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C8071ry extends AbstractC12180n11 {

    /* renamed from: c */
    public final C13497v42 f56596c = AbstractC13019s81.m34078U(new C1399V7(this, 24));

    /* renamed from: d */
    public C7645ly f56597d;

    /* renamed from: d */
    public static final ClipData.Item m34042d(C8071ry c8071ry, ClipboardManager clipboardManager) {
        ClipData primaryClip = clipboardManager.getPrimaryClip();
        if (primaryClip != null) {
            if (primaryClip.getItemCount() <= 0) {
                primaryClip = null;
            }
            if (primaryClip != null) {
                return primaryClip.getItemAt(0);
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x01f9 A[Catch: all -> 0x0071, TryCatch #0 {all -> 0x0071, blocks: (B:3:0x002e, B:6:0x0057, B:7:0x0113, B:9:0x0131, B:10:0x014d, B:12:0x015e, B:13:0x0171, B:15:0x0181, B:18:0x01e5, B:20:0x01f9, B:22:0x025e, B:24:0x0288, B:25:0x02a3, B:27:0x02d0, B:28:0x02e2, B:30:0x0305, B:32:0x0376, B:37:0x0319, B:39:0x0325, B:40:0x032f, B:42:0x0337, B:43:0x0341, B:45:0x0349, B:46:0x0353, B:48:0x0359, B:49:0x0369, B:51:0x020b, B:53:0x0215, B:54:0x021f, B:56:0x0225, B:57:0x022f, B:59:0x0235, B:60:0x023f, B:62:0x0245, B:63:0x0253, B:64:0x0193, B:66:0x019b, B:67:0x01a5, B:69:0x01ab, B:70:0x01b5, B:72:0x01bb, B:73:0x01c5, B:75:0x01cb, B:76:0x01d9, B:78:0x0074, B:80:0x008d, B:81:0x00a2, B:83:0x00b2, B:84:0x00ca, B:86:0x00dc, B:87:0x00e4, B:89:0x00ea, B:90:0x00f2, B:92:0x00f8, B:93:0x0100, B:95:0x0106, B:96:0x010e), top: B:2:0x002e }] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0288 A[Catch: all -> 0x0071, TryCatch #0 {all -> 0x0071, blocks: (B:3:0x002e, B:6:0x0057, B:7:0x0113, B:9:0x0131, B:10:0x014d, B:12:0x015e, B:13:0x0171, B:15:0x0181, B:18:0x01e5, B:20:0x01f9, B:22:0x025e, B:24:0x0288, B:25:0x02a3, B:27:0x02d0, B:28:0x02e2, B:30:0x0305, B:32:0x0376, B:37:0x0319, B:39:0x0325, B:40:0x032f, B:42:0x0337, B:43:0x0341, B:45:0x0349, B:46:0x0353, B:48:0x0359, B:49:0x0369, B:51:0x020b, B:53:0x0215, B:54:0x021f, B:56:0x0225, B:57:0x022f, B:59:0x0235, B:60:0x023f, B:62:0x0245, B:63:0x0253, B:64:0x0193, B:66:0x019b, B:67:0x01a5, B:69:0x01ab, B:70:0x01b5, B:72:0x01bb, B:73:0x01c5, B:75:0x01cb, B:76:0x01d9, B:78:0x0074, B:80:0x008d, B:81:0x00a2, B:83:0x00b2, B:84:0x00ca, B:86:0x00dc, B:87:0x00e4, B:89:0x00ea, B:90:0x00f2, B:92:0x00f8, B:93:0x0100, B:95:0x0106, B:96:0x010e), top: B:2:0x002e }] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x02d0 A[Catch: all -> 0x0071, TryCatch #0 {all -> 0x0071, blocks: (B:3:0x002e, B:6:0x0057, B:7:0x0113, B:9:0x0131, B:10:0x014d, B:12:0x015e, B:13:0x0171, B:15:0x0181, B:18:0x01e5, B:20:0x01f9, B:22:0x025e, B:24:0x0288, B:25:0x02a3, B:27:0x02d0, B:28:0x02e2, B:30:0x0305, B:32:0x0376, B:37:0x0319, B:39:0x0325, B:40:0x032f, B:42:0x0337, B:43:0x0341, B:45:0x0349, B:46:0x0353, B:48:0x0359, B:49:0x0369, B:51:0x020b, B:53:0x0215, B:54:0x021f, B:56:0x0225, B:57:0x022f, B:59:0x0235, B:60:0x023f, B:62:0x0245, B:63:0x0253, B:64:0x0193, B:66:0x019b, B:67:0x01a5, B:69:0x01ab, B:70:0x01b5, B:72:0x01bb, B:73:0x01c5, B:75:0x01cb, B:76:0x01d9, B:78:0x0074, B:80:0x008d, B:81:0x00a2, B:83:0x00b2, B:84:0x00ca, B:86:0x00dc, B:87:0x00e4, B:89:0x00ea, B:90:0x00f2, B:92:0x00f8, B:93:0x0100, B:95:0x0106, B:96:0x010e), top: B:2:0x002e }] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0305 A[Catch: all -> 0x0071, TryCatch #0 {all -> 0x0071, blocks: (B:3:0x002e, B:6:0x0057, B:7:0x0113, B:9:0x0131, B:10:0x014d, B:12:0x015e, B:13:0x0171, B:15:0x0181, B:18:0x01e5, B:20:0x01f9, B:22:0x025e, B:24:0x0288, B:25:0x02a3, B:27:0x02d0, B:28:0x02e2, B:30:0x0305, B:32:0x0376, B:37:0x0319, B:39:0x0325, B:40:0x032f, B:42:0x0337, B:43:0x0341, B:45:0x0349, B:46:0x0353, B:48:0x0359, B:49:0x0369, B:51:0x020b, B:53:0x0215, B:54:0x021f, B:56:0x0225, B:57:0x022f, B:59:0x0235, B:60:0x023f, B:62:0x0245, B:63:0x0253, B:64:0x0193, B:66:0x019b, B:67:0x01a5, B:69:0x01ab, B:70:0x01b5, B:72:0x01bb, B:73:0x01c5, B:75:0x01cb, B:76:0x01d9, B:78:0x0074, B:80:0x008d, B:81:0x00a2, B:83:0x00b2, B:84:0x00ca, B:86:0x00dc, B:87:0x00e4, B:89:0x00ea, B:90:0x00f2, B:92:0x00f8, B:93:0x0100, B:95:0x0106, B:96:0x010e), top: B:2:0x002e }] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0319 A[Catch: all -> 0x0071, TryCatch #0 {all -> 0x0071, blocks: (B:3:0x002e, B:6:0x0057, B:7:0x0113, B:9:0x0131, B:10:0x014d, B:12:0x015e, B:13:0x0171, B:15:0x0181, B:18:0x01e5, B:20:0x01f9, B:22:0x025e, B:24:0x0288, B:25:0x02a3, B:27:0x02d0, B:28:0x02e2, B:30:0x0305, B:32:0x0376, B:37:0x0319, B:39:0x0325, B:40:0x032f, B:42:0x0337, B:43:0x0341, B:45:0x0349, B:46:0x0353, B:48:0x0359, B:49:0x0369, B:51:0x020b, B:53:0x0215, B:54:0x021f, B:56:0x0225, B:57:0x022f, B:59:0x0235, B:60:0x023f, B:62:0x0245, B:63:0x0253, B:64:0x0193, B:66:0x019b, B:67:0x01a5, B:69:0x01ab, B:70:0x01b5, B:72:0x01bb, B:73:0x01c5, B:75:0x01cb, B:76:0x01d9, B:78:0x0074, B:80:0x008d, B:81:0x00a2, B:83:0x00b2, B:84:0x00ca, B:86:0x00dc, B:87:0x00e4, B:89:0x00ea, B:90:0x00f2, B:92:0x00f8, B:93:0x0100, B:95:0x0106, B:96:0x010e), top: B:2:0x002e }] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x029f  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x020b A[Catch: all -> 0x0071, TryCatch #0 {all -> 0x0071, blocks: (B:3:0x002e, B:6:0x0057, B:7:0x0113, B:9:0x0131, B:10:0x014d, B:12:0x015e, B:13:0x0171, B:15:0x0181, B:18:0x01e5, B:20:0x01f9, B:22:0x025e, B:24:0x0288, B:25:0x02a3, B:27:0x02d0, B:28:0x02e2, B:30:0x0305, B:32:0x0376, B:37:0x0319, B:39:0x0325, B:40:0x032f, B:42:0x0337, B:43:0x0341, B:45:0x0349, B:46:0x0353, B:48:0x0359, B:49:0x0369, B:51:0x020b, B:53:0x0215, B:54:0x021f, B:56:0x0225, B:57:0x022f, B:59:0x0235, B:60:0x023f, B:62:0x0245, B:63:0x0253, B:64:0x0193, B:66:0x019b, B:67:0x01a5, B:69:0x01ab, B:70:0x01b5, B:72:0x01bb, B:73:0x01c5, B:75:0x01cb, B:76:0x01d9, B:78:0x0074, B:80:0x008d, B:81:0x00a2, B:83:0x00b2, B:84:0x00ca, B:86:0x00dc, B:87:0x00e4, B:89:0x00ea, B:90:0x00f2, B:92:0x00f8, B:93:0x0100, B:95:0x0106, B:96:0x010e), top: B:2:0x002e }] */
    @Override // p000.AbstractC12180n11
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final p000.C12672q11 mo438a() {
        /*
            Method dump skipped, instructions count: 975
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C8071ry.mo438a():q11");
    }

    /* renamed from: e */
    public final ClipboardManager m34043e() {
        Object systemService = m34044f().getSystemService("clipboard");
        ClipboardManager clipboardManager = systemService instanceof ClipboardManager ? (ClipboardManager) systemService : null;
        if (clipboardManager != null) {
            return clipboardManager;
        }
        throw new ClipboardUnavailableException();
    }

    /* renamed from: f */
    public final ReactApplicationContext m34044f() {
        ReactApplicationContext m30095b = m32571b().m30095b();
        if (m30095b != null) {
            return m30095b;
        }
        throw new IllegalArgumentException("React Application Context is null");
    }
}
