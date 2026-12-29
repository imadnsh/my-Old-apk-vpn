package com.applovin.shadow.okhttp3.internal.concurrent;

import kotlin.Metadata;
import p000.InterfaceC13254te0;

@Metadata(m32049d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016¨\u0006\u0004"}, m32050d2 = {"com/applovin/shadow/okhttp3/internal/concurrent/TaskQueue$schedule$2", "Lcom/applovin/shadow/okhttp3/internal/concurrent/Task;", "runOnce", "", "okhttp"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = 176)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class TaskQueue$schedule$2 extends Task {
    final /* synthetic */ InterfaceC13254te0 $block;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TaskQueue$schedule$2(String str, InterfaceC13254te0 interfaceC13254te0) {
        super(str, false, 2, null);
        this.$block = interfaceC13254te0;
    }

    @Override // com.applovin.shadow.okhttp3.internal.concurrent.Task
    public long runOnce() {
        return ((Number) this.$block.invoke()).longValue();
    }
}
