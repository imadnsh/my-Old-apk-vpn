package p000;

import android.database.ContentObserver;
import android.net.Uri;
import android.os.Handler;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.modules.accessibilityinfo.AccessibilityInfoModule;

/* renamed from: I2 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0532I2 extends ContentObserver {

    /* renamed from: a */
    public final /* synthetic */ int f6157a;

    /* renamed from: b */
    public final /* synthetic */ AccessibilityInfoModule f6158b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0532I2(AccessibilityInfoModule accessibilityInfoModule, Handler handler, int i) {
        super(handler);
        this.f6157a = i;
        this.f6158b = accessibilityInfoModule;
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z) {
        switch (this.f6157a) {
            case 0:
                onChange(z, null);
                break;
            default:
                onChange(z, null);
                break;
        }
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z, Uri uri) {
        ReactApplicationContext reactApplicationContext;
        ReactApplicationContext reactApplicationContext2;
        switch (this.f6157a) {
            case 0:
                AccessibilityInfoModule accessibilityInfoModule = this.f6158b;
                reactApplicationContext = accessibilityInfoModule.getReactApplicationContext();
                if (reactApplicationContext.hasActiveReactInstance()) {
                    accessibilityInfoModule.updateAndSendReduceMotionChangeEvent();
                    break;
                }
                break;
            default:
                AccessibilityInfoModule accessibilityInfoModule2 = this.f6158b;
                reactApplicationContext2 = accessibilityInfoModule2.getReactApplicationContext();
                if (reactApplicationContext2.hasActiveReactInstance()) {
                    accessibilityInfoModule2.updateAndSendHighTextContrastChangeEvent();
                    break;
                }
                break;
        }
    }
}
