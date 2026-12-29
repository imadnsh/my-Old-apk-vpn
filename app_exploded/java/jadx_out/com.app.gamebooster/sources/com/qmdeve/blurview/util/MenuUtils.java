package com.qmdeve.blurview.util;

import android.content.Context;
import android.content.res.XmlResourceParser;
import android.util.Log;
import com.ironsource.C5126m4;
import io.sentry.android.core.AbstractC6925S;
import java.util.ArrayList;
import java.util.List;
import p000.AbstractC0804Lz;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class MenuUtils {
    private static final String ANDROID_NAMESPACE = "http://schemas.android.com/apk/res/android";

    public static class MenuItem {
        private String icon;

        /* renamed from: id */
        private String f38527id;
        private String showAsAction;
        private String title;

        public String getIcon() {
            return this.icon;
        }

        public String getId() {
            return this.f38527id;
        }

        public String getTitle() {
            return this.title;
        }

        public void setIcon(String str) {
            this.icon = str;
        }

        public void setId(String str) {
            this.f38527id = str;
        }

        public void setTitle(String str) {
            this.title = str;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("MenuItem{id='");
            sb.append(this.f38527id);
            sb.append("', title='");
            sb.append(this.title);
            sb.append("', icon='");
            sb.append(this.icon);
            sb.append("', showAsAction='");
            return AbstractC0804Lz.m4595l(this.showAsAction, "'}", sb);
        }
    }

    public static List<MenuItem> parseMenu(Context context, int i) {
        ArrayList arrayList = new ArrayList();
        if (i == 0) {
            AbstractC6925S.m30751h("MenuUtils", "Invalid menu resource ID: 0");
            return arrayList;
        }
        try {
            XmlResourceParser xml = context.getResources().getXml(i);
            MenuItem menuItem = null;
            for (int eventType = xml.getEventType(); eventType != 1; eventType = xml.next()) {
                String name = xml.getName();
                if (eventType != 2) {
                    if (eventType == 3 && "item".equals(name) && menuItem != null) {
                        arrayList.add(menuItem);
                        Log.d("MenuUtils", "Added menu item: " + menuItem);
                        menuItem = null;
                    }
                } else if ("item".equals(name)) {
                    menuItem = new MenuItem();
                    int attributeResourceValue = xml.getAttributeResourceValue(ANDROID_NAMESPACE, C5126m4.i.f35925G0, 0);
                    if (attributeResourceValue != 0) {
                        menuItem.setTitle(context.getResources().getString(attributeResourceValue));
                    } else {
                        menuItem.setTitle(xml.getAttributeValue(ANDROID_NAMESPACE, C5126m4.i.f35925G0));
                    }
                    int attributeResourceValue2 = xml.getAttributeResourceValue(ANDROID_NAMESPACE, C5126m4.i.f35933K0, 0);
                    if (attributeResourceValue2 != 0) {
                        menuItem.setIcon(context.getResources().getResourceName(attributeResourceValue2));
                    } else {
                        menuItem.setIcon(xml.getAttributeValue(ANDROID_NAMESPACE, C5126m4.i.f35933K0));
                    }
                    menuItem.setId(xml.getAttributeValue(ANDROID_NAMESPACE, "id"));
                }
            }
        } catch (Exception e) {
            AbstractC6925S.m30752i("MenuUtils", "Error parsing menu XML with resource ID: " + i, e);
        }
        Log.d("MenuUtils", "Parsed " + arrayList.size() + " menu items");
        return arrayList;
    }
}
