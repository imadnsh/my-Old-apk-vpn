package com.applovin.mediation.nativeAds.adPlacer;

import com.applovin.impl.sdk.C2803p;
import java.util.Set;
import java.util.TreeSet;
import p000.AbstractC8323vk;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class MaxAdPlacerSettings {
    public static final int MIN_REPEATING_INTERVAL = 2;

    /* renamed from: a */
    private final String f26511a;

    /* renamed from: b */
    private String f26512b;

    /* renamed from: c */
    private final Set f26513c = new TreeSet();

    /* renamed from: d */
    private int f26514d = 0;

    /* renamed from: e */
    private int f26515e = 256;

    /* renamed from: f */
    private int f26516f = 4;

    public MaxAdPlacerSettings(String str) {
        this.f26511a = str;
    }

    public void addFixedPosition(int i) {
        this.f26513c.add(Integer.valueOf(i));
    }

    public String getAdUnitId() {
        return this.f26511a;
    }

    public Set<Integer> getFixedPositions() {
        return this.f26513c;
    }

    public int getMaxAdCount() {
        return this.f26515e;
    }

    public int getMaxPreloadedAdCount() {
        return this.f26516f;
    }

    public String getPlacement() {
        return this.f26512b;
    }

    public int getRepeatingInterval() {
        return this.f26514d;
    }

    public boolean hasValidPositioning() {
        return !this.f26513c.isEmpty() || isRepeatingEnabled();
    }

    public boolean isRepeatingEnabled() {
        return this.f26514d >= 2;
    }

    public void resetFixedPositions() {
        this.f26513c.clear();
    }

    public void setMaxAdCount(int i) {
        this.f26515e = i;
    }

    public void setMaxPreloadedAdCount(int i) {
        this.f26516f = i;
    }

    public void setPlacement(String str) {
        this.f26512b = str;
    }

    public void setRepeatingInterval(int i) {
        if (i >= 2) {
            this.f26514d = i;
            C2803p.m15045g("MaxAdPlacerSettings", "Repeating interval set to " + i);
            return;
        }
        this.f26514d = 0;
        C2803p.m15048j("MaxAdPlacerSettings", "Repeating interval has been disabled, since it has been set to " + i + ", which is less than minimum value of 2");
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("MaxAdPlacerSettings{adUnitId='");
        sb.append(this.f26511a);
        sb.append("', fixedPositions=");
        sb.append(this.f26513c);
        sb.append(", repeatingInterval=");
        sb.append(this.f26514d);
        sb.append(", maxAdCount=");
        sb.append(this.f26515e);
        sb.append(", maxPreloadedAdCount=");
        return AbstractC8323vk.m35204o(sb, this.f26516f, '}');
    }
}
