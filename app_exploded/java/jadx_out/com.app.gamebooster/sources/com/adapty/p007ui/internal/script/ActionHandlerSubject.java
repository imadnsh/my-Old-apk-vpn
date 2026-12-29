package com.adapty.p007ui.internal.script;

import android.os.Looper;
import com.adapty.p007ui.internal.utils.UtilsKt;
import com.adapty.utils.AdaptyLogLevel;
import com.vungle.ads.internal.protos.Sdk;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import p000.AbstractC10379bz0;
import p000.InterfaceC13254te0;

@Metadata(m32049d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\u0007\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\t\u0010\u0003J\u0017\u0010\f\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u000e\u0010\u0003J\u0017\u0010\u000f\u001a\u00020\u00052\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000f\u0010\rJ\u000f\u0010\u0010\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0010\u0010\u0011J!\u0010\u0013\u001a\u00020\u00052\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00050\u0012¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0015\u001a\u00020\u0005¢\u0006\u0004\b\u0015\u0010\u0003R&\u0010\u0017\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00050\u00120\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u001c\u0010\u001a\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001d\u001a\u00020\u001c8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, m32050d2 = {"Lcom/adapty/ui/internal/script/ActionHandlerSubject;", "", "<init>", "()V", "Lkotlin/Function0;", "LTi2;", "action", "executeOnMain", "(Lte0;)V", "drainQueueIfNeeded", "Lcom/adapty/ui/internal/script/ActionHandler;", "handler", "drainQueue", "(Lcom/adapty/ui/internal/script/ActionHandler;)V", "clearQueue", "setHandler", "getHandler", "()Lcom/adapty/ui/internal/script/ActionHandler;", "Lkotlin/Function1;", "execute", "(Lkotlin/jvm/functions/Function1;)V", "reset", "Ljava/util/concurrent/LinkedBlockingQueue;", "actionQueue", "Ljava/util/concurrent/LinkedBlockingQueue;", "Ljava/util/concurrent/atomic/AtomicReference;", "handlerRef", "Ljava/util/concurrent/atomic/AtomicReference;", "", "MAX_QUEUE_SIZE", "I", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
final class ActionHandlerSubject {
    private final LinkedBlockingQueue<Function1> actionQueue = new LinkedBlockingQueue<>();
    private final AtomicReference<ActionHandler> handlerRef = new AtomicReference<>();
    private final int MAX_QUEUE_SIZE = 100;

    private final void clearQueue() {
        this.actionQueue.clear();
    }

    private final void drainQueue(ActionHandler handler) {
        ArrayList arrayList = new ArrayList();
        this.actionQueue.drainTo(arrayList);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            try {
                executeOnMain(new ActionHandlerSubject$drainQueue$1$1((Function1) it.next(), handler));
            } catch (Exception e) {
                UtilsKt.log(AdaptyLogLevel.ERROR, new ActionHandlerSubject$drainQueue$1$2(e));
            }
        }
    }

    private final void drainQueueIfNeeded() {
        ActionHandler actionHandler = this.handlerRef.get();
        if (actionHandler == null || this.actionQueue.isEmpty()) {
            return;
        }
        drainQueue(actionHandler);
    }

    private final void executeOnMain(final InterfaceC13254te0 action) {
        if (AbstractC10379bz0.m10859k(Looper.getMainLooper().getThread(), Thread.currentThread())) {
            action.invoke();
        } else {
            com.adapty.internal.utils.UtilsKt.runOnMain(new Runnable() { // from class: com.adapty.ui.internal.script.a
                @Override // java.lang.Runnable
                public final void run() {
                    ActionHandlerSubject.executeOnMain$lambda$0(InterfaceC13254te0.this);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void executeOnMain$lambda$0(InterfaceC13254te0 interfaceC13254te0) {
        AbstractC10379bz0.m10865q(interfaceC13254te0, "$action");
        interfaceC13254te0.invoke();
    }

    public final void execute(Function1 action) {
        AbstractC10379bz0.m10865q(action, "action");
        ActionHandler actionHandler = this.handlerRef.get();
        if (actionHandler != null) {
            executeOnMain(new ActionHandlerSubject$execute$1(action, actionHandler));
            drainQueueIfNeeded();
        } else if (this.actionQueue.size() >= this.MAX_QUEUE_SIZE) {
            UtilsKt.log(AdaptyLogLevel.WARN, ActionHandlerSubject$execute$2.INSTANCE);
        } else {
            this.actionQueue.offer(action);
            drainQueueIfNeeded();
        }
    }

    public final ActionHandler getHandler() {
        return this.handlerRef.get();
    }

    public final void reset() {
        clearQueue();
    }

    public final void setHandler(ActionHandler handler) {
        ActionHandler andSet = this.handlerRef.getAndSet(handler);
        if (handler != null && andSet == null) {
            drainQueue(handler);
        } else {
            if (handler != null || andSet == null) {
                return;
            }
            clearQueue();
        }
    }
}
