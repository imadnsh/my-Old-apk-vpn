package p000;

import android.view.accessibility.AccessibilityEvent;
import kotlin.jvm.functions.Function1;

/* renamed from: B8 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0076B8 extends EI0 implements Function1 {

    /* renamed from: i */
    public final /* synthetic */ int f871i;

    /* renamed from: j */
    public final /* synthetic */ ViewOnAttachStateChangeListenerC0141C8 f872j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0076B8(ViewOnAttachStateChangeListenerC0141C8 viewOnAttachStateChangeListenerC0141C8, int i) {
        super(1);
        this.f871i = i;
        this.f872j = viewOnAttachStateChangeListenerC0141C8;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f871i) {
            case 0:
                ViewOnAttachStateChangeListenerC0141C8 viewOnAttachStateChangeListenerC0141C8 = this.f872j;
                return Boolean.valueOf(viewOnAttachStateChangeListenerC0141C8.f1628d.getParent().requestSendAccessibilityEvent(viewOnAttachStateChangeListenerC0141C8.f1628d, (AccessibilityEvent) obj));
            default:
                EN1 en1 = (EN1) obj;
                if (en1.f3320b.contains(en1)) {
                    ViewOnAttachStateChangeListenerC0141C8 viewOnAttachStateChangeListenerC0141C82 = this.f872j;
                    C9321Mj1 snapshotObserver = viewOnAttachStateChangeListenerC0141C82.f1628d.getSnapshotObserver();
                    snapshotObserver.f9584a.m32751c(en1, viewOnAttachStateChangeListenerC0141C82.f1627N, new C6539f3(3, en1, viewOnAttachStateChangeListenerC0141C82));
                }
                return Ti2.f14964a;
        }
    }
}
