package com.applovin.impl;

import androidx.media3.common.MimeTypes;
import com.applovin.impl.sdk.C2782l;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.json.JSONObject;

/* renamed from: com.applovin.impl.y7 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public abstract class AbstractC2864y7 {

    /* renamed from: f */
    private static final List f26395f = Arrays.asList(MimeTypes.VIDEO_MP4, "video/webm", MimeTypes.VIDEO_H263, MimeTypes.VIDEO_MATROSKA);

    /* renamed from: a */
    private final C2782l f26396a;

    /* renamed from: c */
    private final JSONObject f26398c;

    /* renamed from: d */
    private final JSONObject f26399d;

    /* renamed from: b */
    protected List f26397b = new ArrayList();

    /* renamed from: e */
    private final long f26400e = System.currentTimeMillis();

    public AbstractC2864y7(JSONObject jSONObject, JSONObject jSONObject2, C2782l c2782l) {
        this.f26396a = c2782l;
        this.f26398c = jSONObject;
        this.f26399d = jSONObject2;
    }

    /* renamed from: a */
    public List m15814a() {
        return this.f26397b;
    }

    /* renamed from: b */
    public JSONObject m15815b() {
        return this.f26398c;
    }

    /* renamed from: c */
    public long m15816c() {
        return this.f26400e;
    }

    /* renamed from: d */
    public int m15817d() {
        return this.f26397b.size();
    }

    /* renamed from: e */
    public JSONObject m15818e() {
        return this.f26399d;
    }

    /* renamed from: f */
    public List m15819f() {
        List<String> explode = CollectionUtils.explode(JsonUtils.getString(this.f26398c, "vast_preferred_video_types", null));
        return !explode.isEmpty() ? explode : f26395f;
    }

    /* renamed from: g */
    public int m15820g() {
        return AbstractC2817t7.m15207c(JsonUtils.getInt(this.f26398c, "video_completion_percent", -1));
    }
}
