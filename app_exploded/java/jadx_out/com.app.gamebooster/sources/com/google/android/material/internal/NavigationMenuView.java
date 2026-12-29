package com.google.android.material.internal;

import android.content.Context;
import android.util.AttributeSet;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import p000.LZ0;
import p000.MenuC12588pZ0;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public class NavigationMenuView extends RecyclerView implements LZ0 {
    public NavigationMenuView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        setLayoutManager(new LinearLayoutManager(1));
    }

    @Override // p000.LZ0
    /* renamed from: a */
    public final void mo4441a(MenuC12588pZ0 menuC12588pZ0) {
    }

    public int getWindowAnimations() {
        return 0;
    }
}
