package io.sentry.android.replay.viewhierarchy;

import io.sentry.AbstractC7429z2;
import io.sentry.android.replay.AbstractC7041A;
import java.lang.ref.WeakReference;
import p000.AbstractC10379bz0;
import p000.AbstractC13019s81;
import p000.JP1;
import p000.KP1;
import p000.O31;
import p000.OM0;
import p000.UP1;

/* renamed from: io.sentry.android.replay.viewhierarchy.b */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public abstract class AbstractC7107b {

    /* renamed from: a */
    public static final Object f48546a = AbstractC13019s81.m34079V(OM0.f10863c, C7106a.f48545i);

    /* renamed from: b */
    public static boolean f48547b;

    /* renamed from: c */
    public static WeakReference f48548c;

    /* renamed from: a */
    public static boolean m30950a(KP1 kp1, boolean z, AbstractC7429z2 abstractC7429z2) {
        String str;
        if (kp1 != null) {
            Object m5135g = kp1.f7900a.m5135g(AbstractC7041A.f48302a);
            r0 = (String) (m5135g != null ? m5135g : null);
        }
        if (AbstractC10379bz0.m10859k(r0, "unmask")) {
            abstractC7429z2.mo30659d();
            return false;
        }
        if (AbstractC10379bz0.m10859k(r0, "mask")) {
            abstractC7429z2.mo30659d();
            return true;
        }
        if (z) {
            str = "android.widget.ImageView";
        } else {
            if (kp1 != null) {
                O31 o31 = kp1.f7900a;
                if (o31.m5131c(UP1.f15394B) || o31.m5131c(JP1.f7115k) || o31.m5131c(UP1.f15398F)) {
                    str = "android.widget.TextView";
                }
            }
            str = "android.view.View";
        }
        if (abstractC7429z2.f49535b.contains(str)) {
            return false;
        }
        return abstractC7429z2.f49534a.contains(str);
    }

    /* JADX WARN: Code restructure failed: missing block: B:184:0x0257, code lost:
    
        r5 = r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0223, code lost:
    
        if (r0.f7900a.m5131c(p000.UP1.f15423o) == false) goto L77;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x0247, code lost:
    
        if (r0.f7900a.m5131c(p000.JP1.f7115k) == true) goto L91;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x0255, code lost:
    
        if (r0.f7900a.m5131c(p000.UP1.f15398F) == r9) goto L91;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x0264, code lost:
    
        if (r0.f7900a.m5131c(p000.UP1.f15394B) == r9) goto L98;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:111:0x032d  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0344  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0354 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0362  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x04f2  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x04fa A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0370  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0348  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x03a1  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x024a  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x0491 A[DONT_GENERATE, FINALLY_INSNS] */
    /* JADX WARN: Removed duplicated region for block: B:204:0x04aa A[DONT_GENERATE, FINALLY_INSNS] */
    /* JADX WARN: Removed duplicated region for block: B:213:0x04de A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0219  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x023e  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x024d  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x025c  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x026b  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0062 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x027c  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x029f  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x02ba  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0063  */
    /* JADX WARN: Type inference failed for: r14v0, types: [java.lang.Object, kotlin.Lazy] */
    /* JADX WARN: Type inference failed for: r15v16 */
    /* JADX WARN: Type inference failed for: r15v2 */
    /* JADX WARN: Type inference failed for: r15v22 */
    /* JADX WARN: Type inference failed for: r15v3, types: [boolean] */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v14, types: [boolean] */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r8v22 */
    /* JADX WARN: Type inference failed for: r8v23 */
    /* JADX WARN: Type inference failed for: r8v4, types: [YI0] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void m30951b(androidx.compose.p003ui.node.LayoutNode r31, io.sentry.android.replay.viewhierarchy.AbstractC7112g r32, boolean r33, io.sentry.AbstractC7429z2 r34, io.sentry.ILogger r35) {
        /*
            Method dump skipped, instructions count: 1296
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.sentry.android.replay.viewhierarchy.AbstractC7107b.m30951b(androidx.compose.ui.node.LayoutNode, io.sentry.android.replay.viewhierarchy.g, boolean, io.sentry.z2, io.sentry.ILogger):void");
    }
}
