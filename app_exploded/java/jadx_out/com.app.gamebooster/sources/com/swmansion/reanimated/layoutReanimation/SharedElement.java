package com.swmansion.reanimated.layoutReanimation;

import android.view.View;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class SharedElement {
    public View sourceView;
    public Snapshot sourceViewSnapshot;
    public View targetView;
    public Snapshot targetViewSnapshot;

    public SharedElement(View view, Snapshot snapshot, View view2, Snapshot snapshot2) {
        this.sourceView = view;
        this.sourceViewSnapshot = snapshot;
        this.targetView = view2;
        this.targetViewSnapshot = snapshot2;
    }
}
