package com.applovin.impl.mediation;

import com.applovin.mediation.MaxSegment;
import com.applovin.mediation.MaxSegmentCollection;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public class MaxSegmentCollectionImpl implements MaxSegmentCollection {

    /* renamed from: a */
    private final List f24829a;

    /* renamed from: b */
    private final Map f24830b;

    public static class BuilderImpl implements MaxSegmentCollection.Builder {

        /* renamed from: a */
        private final List f24831a = new ArrayList();

        @Override // com.applovin.mediation.MaxSegmentCollection.Builder
        public MaxSegmentCollection.Builder addSegment(MaxSegment maxSegment) {
            this.f24831a.add(maxSegment);
            return this;
        }

        @Override // com.applovin.mediation.MaxSegmentCollection.Builder
        public MaxSegmentCollection build() {
            return new MaxSegmentCollectionImpl(this);
        }
    }

    public Map<String, List<Integer>> getJsonData() {
        return this.f24830b;
    }

    @Override // com.applovin.mediation.MaxSegmentCollection
    public List<MaxSegment> getSegments() {
        return this.f24829a;
    }

    public String toString() {
        return "MaxSegmentColletionImpl{segments=" + this.f24829a + "}";
    }

    private MaxSegmentCollectionImpl(BuilderImpl builderImpl) {
        List<MaxSegment> list = builderImpl.f24831a;
        this.f24829a = list;
        this.f24830b = new HashMap();
        for (MaxSegment maxSegment : list) {
            this.f24830b.put("segment_" + maxSegment.getKey(), maxSegment.getValues());
        }
    }
}
