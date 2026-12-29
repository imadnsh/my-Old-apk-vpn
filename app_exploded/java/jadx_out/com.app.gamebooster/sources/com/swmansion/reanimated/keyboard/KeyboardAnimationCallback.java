package com.swmansion.reanimated.keyboard;

import java.util.Iterator;
import java.util.List;
import p000.AbstractC12320nt2;
import p000.C12157mt2;
import p000.C13464ut2;
import p000.Qt2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class KeyboardAnimationCallback extends AbstractC12320nt2 {
    private static final int CONTENT_TYPE_MASK = 8;
    private final boolean mIsNavigationBarTranslucent;
    private final Keyboard mKeyboard;
    private final NotifyAboutKeyboardChangeFunction mNotifyAboutKeyboardChange;

    public KeyboardAnimationCallback(Keyboard keyboard, NotifyAboutKeyboardChangeFunction notifyAboutKeyboardChangeFunction, boolean z) {
        super(1);
        this.mNotifyAboutKeyboardChange = notifyAboutKeyboardChangeFunction;
        this.mIsNavigationBarTranslucent = z;
        this.mKeyboard = keyboard;
    }

    private static boolean isKeyboardAnimation(C13464ut2 c13464ut2) {
        return (c13464ut2.f58704a.mo34464d() & CONTENT_TYPE_MASK) != 0;
    }

    @Override // p000.AbstractC12320nt2
    public void onEnd(C13464ut2 c13464ut2) {
        if (isKeyboardAnimation(c13464ut2)) {
            this.mKeyboard.onAnimationEnd();
            this.mNotifyAboutKeyboardChange.call();
        }
    }

    @Override // p000.AbstractC12320nt2
    public Qt2 onProgress(Qt2 qt2, List<C13464ut2> list) {
        Iterator<C13464ut2> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            if (isKeyboardAnimation(it.next())) {
                this.mKeyboard.updateHeight(qt2, this.mIsNavigationBarTranslucent);
                this.mNotifyAboutKeyboardChange.call();
                break;
            }
        }
        return qt2;
    }

    @Override // p000.AbstractC12320nt2
    public C12157mt2 onStart(C13464ut2 c13464ut2, C12157mt2 c12157mt2) {
        if (!isKeyboardAnimation(c13464ut2)) {
            return c12157mt2;
        }
        this.mKeyboard.onAnimationStart();
        this.mNotifyAboutKeyboardChange.call();
        return c12157mt2;
    }
}
