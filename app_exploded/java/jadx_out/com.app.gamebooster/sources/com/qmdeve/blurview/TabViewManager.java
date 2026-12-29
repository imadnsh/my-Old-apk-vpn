package com.qmdeve.blurview;

import android.graphics.Canvas;
import android.view.MotionEvent;
import com.qmdeve.blurview.widget.BlurBottomNavigationView;
import java.util.List;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class TabViewManager {
    private final BlurBottomNavigationView mNavigationView;

    public TabViewManager(BlurBottomNavigationView blurBottomNavigationView) {
        this.mNavigationView = blurBottomNavigationView;
    }

    public void drawTabs(Canvas canvas, List<TabView> list, int i, int i2) {
        if (list.isEmpty()) {
            return;
        }
        int width = this.mNavigationView.getWidth() / list.size();
        int i3 = 0;
        while (i3 < list.size()) {
            list.get(i3).draw(canvas, i3 * width, 0, width, i2, i3 == i, this.mNavigationView.getSelectedColor(), this.mNavigationView.getUnselectedColor(), this.mNavigationView.getTextSize(), this.mNavigationView.isTextBold());
            i3++;
        }
    }

    public boolean handleTouchEvent(MotionEvent motionEvent, List<TabView> list, int i) {
        if (motionEvent.getAction() == 1) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            if (y <= i) {
                int i2 = 0;
                while (true) {
                    if (i2 >= list.size()) {
                        break;
                    }
                    int i3 = i;
                    if (list.get(i2).contains(x, y, list.size(), this.mNavigationView.getWidth(), i3)) {
                        this.mNavigationView.setSelectedTab(i2);
                        break;
                    }
                    i2++;
                    i = i3;
                }
            }
        }
        return true;
    }
}
