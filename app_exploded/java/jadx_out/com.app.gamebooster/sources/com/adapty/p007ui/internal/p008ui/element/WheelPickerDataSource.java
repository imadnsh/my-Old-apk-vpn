package com.adapty.p007ui.internal.p008ui.element;

import com.adapty.internal.utils.InternalAdaptyApi;
import com.adapty.p007ui.internal.text.StringId;
import com.applovin.sdk.AppLovinMediationProvider;
import com.google.firebase.messaging.Constants;
import com.vungle.ads.internal.protos.Sdk;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC10379bz0;
import p000.AbstractC8207tz;
import p000.AbstractC8272uz;

@Metadata(m32049d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0004\u0007\b\t\nB\u0007\b\u0004¢\u0006\u0002\u0010\u0002J\u0013\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H ¢\u0006\u0002\b\u0006\u0082\u0001\u0004\u000b\f\r\u000e¨\u0006\u000f"}, m32050d2 = {"Lcom/adapty/ui/internal/ui/element/WheelPickerDataSource;", "", "()V", "generateItems", "", "Lcom/adapty/ui/internal/ui/element/WheelPickerItem;", "generateItems$adapty_ui_release", "Items", "Range", "RangeWithFormat", "StringList", "Lcom/adapty/ui/internal/ui/element/WheelPickerDataSource$Items;", "Lcom/adapty/ui/internal/ui/element/WheelPickerDataSource$Range;", "Lcom/adapty/ui/internal/ui/element/WheelPickerDataSource$RangeWithFormat;", "Lcom/adapty/ui/internal/ui/element/WheelPickerDataSource$StringList;", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
@InternalAdaptyApi
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public abstract class WheelPickerDataSource {
    public static final int $stable = 0;

    @Metadata(m32049d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001:\u0001\u000bB\u0013\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\u0010\u0005J\u0013\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0003H\u0010¢\u0006\u0002\b\nR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\f"}, m32050d2 = {"Lcom/adapty/ui/internal/ui/element/WheelPickerDataSource$Items;", "Lcom/adapty/ui/internal/ui/element/WheelPickerDataSource;", "items", "", "Lcom/adapty/ui/internal/ui/element/WheelPickerDataSource$Items$Item;", "(Ljava/util/List;)V", "getItems", "()Ljava/util/List;", "generateItems", "Lcom/adapty/ui/internal/ui/element/WheelPickerItem;", "generateItems$adapty_ui_release", "Item", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class Items extends WheelPickerDataSource {
        private final List<Item> items;

        @Metadata(m32049d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\u0002\u0010\u0005R\u0013\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\n"}, m32050d2 = {"Lcom/adapty/ui/internal/ui/element/WheelPickerDataSource$Items$Item;", "", "value", "stringId", "Lcom/adapty/ui/internal/text/StringId;", "(Ljava/lang/Object;Lcom/adapty/ui/internal/text/StringId;)V", "getStringId", "()Lcom/adapty/ui/internal/text/StringId;", "getValue", "()Ljava/lang/Object;", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
        public static final class Item {
            private final StringId stringId;
            private final Object value;

            public Item(Object obj, StringId stringId) {
                AbstractC10379bz0.m10865q(obj, "value");
                this.value = obj;
                this.stringId = stringId;
            }

            public final StringId getStringId() {
                return this.stringId;
            }

            public final Object getValue() {
                return this.value;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Items(List<Item> list) {
            super(null);
            AbstractC10379bz0.m10865q(list, "items");
            this.items = list;
        }

        @Override // com.adapty.p007ui.internal.p008ui.element.WheelPickerDataSource
        public List<WheelPickerItem> generateItems$adapty_ui_release() {
            List<Item> list = this.items;
            ArrayList arrayList = new ArrayList(AbstractC8272uz.m35021t0(list, 10));
            for (Item item : list) {
                arrayList.add(new WheelPickerItem(item.getValue(), item.getValue().toString(), item.getStringId()));
            }
            return arrayList;
        }

        public final List<Item> getItems() {
            return this.items;
        }
    }

    @Metadata(m32049d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006J\u0013\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0010¢\u0006\u0002\b\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\b¨\u0006\u000f"}, m32050d2 = {"Lcom/adapty/ui/internal/ui/element/WheelPickerDataSource$Range;", "Lcom/adapty/ui/internal/ui/element/WheelPickerDataSource;", "min", "", AppLovinMediationProvider.MAX, "step", "(DDD)V", "getMax", "()D", "getMin", "getStep", "generateItems", "", "Lcom/adapty/ui/internal/ui/element/WheelPickerItem;", "generateItems$adapty_ui_release", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class Range extends WheelPickerDataSource {
        private final double max;
        private final double min;
        private final double step;

        public Range(double d, double d2, double d3) {
            super(null);
            this.min = d;
            this.max = d2;
            this.step = d3;
        }

        @Override // com.adapty.p007ui.internal.p008ui.element.WheelPickerDataSource
        public List<WheelPickerItem> generateItems$adapty_ui_release() {
            ArrayList arrayList = new ArrayList();
            double d = this.step;
            boolean z = d == ((double) ((long) d));
            double d2 = this.min;
            while (d2 <= (this.step / 2.0d) + this.max) {
                arrayList.add(new WheelPickerItem(z ? Long.valueOf((long) d2) : Double.valueOf(d2), z ? String.valueOf((long) d2) : String.valueOf(d2), null, 4, null));
                d2 += this.step;
            }
            return arrayList;
        }

        public final double getMax() {
            return this.max;
        }

        public final double getMin() {
            return this.min;
        }

        public final double getStep() {
            return this.step;
        }
    }

    @Metadata(m32049d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0013B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0002\u0010\tJ\u0013\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\u0007H\u0010¢\u0006\u0002\b\u0012R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\r¨\u0006\u0014"}, m32050d2 = {"Lcom/adapty/ui/internal/ui/element/WheelPickerDataSource$RangeWithFormat;", "Lcom/adapty/ui/internal/ui/element/WheelPickerDataSource;", "min", "", AppLovinMediationProvider.MAX, "step", "formatItemsDesc", "", "Lcom/adapty/ui/internal/ui/element/WheelPickerDataSource$RangeWithFormat$FormatItem;", "(DDDLjava/util/List;)V", "getFormatItemsDesc", "()Ljava/util/List;", "getMax", "()D", "getMin", "getStep", "generateItems", "Lcom/adapty/ui/internal/ui/element/WheelPickerItem;", "generateItems$adapty_ui_release", "FormatItem", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class RangeWithFormat extends WheelPickerDataSource {
        private final List<FormatItem> formatItemsDesc;
        private final double max;
        private final double min;
        private final double step;

        @Metadata(m32049d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, m32050d2 = {"Lcom/adapty/ui/internal/ui/element/WheelPickerDataSource$RangeWithFormat$FormatItem;", "", Constants.MessagePayloadKeys.FROM, "", "stringId", "Lcom/adapty/ui/internal/text/StringId;", "(DLcom/adapty/ui/internal/text/StringId;)V", "getFrom", "()D", "getStringId", "()Lcom/adapty/ui/internal/text/StringId;", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
        public static final class FormatItem {
            private final double from;
            private final StringId stringId;

            public FormatItem(double d, StringId stringId) {
                AbstractC10379bz0.m10865q(stringId, "stringId");
                this.from = d;
                this.stringId = stringId;
            }

            public final double getFrom() {
                return this.from;
            }

            public final StringId getStringId() {
                return this.stringId;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RangeWithFormat(double d, double d2, double d3, List<FormatItem> list) {
            super(null);
            AbstractC10379bz0.m10865q(list, "formatItemsDesc");
            this.min = d;
            this.max = d2;
            this.step = d3;
            this.formatItemsDesc = list;
        }

        @Override // com.adapty.p007ui.internal.p008ui.element.WheelPickerDataSource
        public List<WheelPickerItem> generateItems$adapty_ui_release() {
            StringId stringId;
            Object obj;
            ArrayList arrayList = new ArrayList();
            double d = this.step;
            boolean z = d == ((double) ((long) d));
            double d2 = this.min;
            while (d2 <= (this.step / 2.0d) + this.max) {
                Object valueOf = z ? Long.valueOf((long) d2) : Double.valueOf(d2);
                String valueOf2 = z ? String.valueOf((long) d2) : String.valueOf(d2);
                Iterator<T> it = this.formatItemsDesc.iterator();
                while (true) {
                    stringId = null;
                    if (!it.hasNext()) {
                        obj = null;
                        break;
                    }
                    obj = it.next();
                    if (d2 >= ((FormatItem) obj).getFrom()) {
                        break;
                    }
                }
                FormatItem formatItem = (FormatItem) obj;
                if (formatItem == null) {
                    formatItem = (FormatItem) AbstractC8207tz.m34806b1(this.formatItemsDesc);
                }
                if (formatItem != null) {
                    stringId = formatItem.getStringId();
                }
                arrayList.add(new WheelPickerItem(valueOf, valueOf2, stringId));
                d2 += this.step;
            }
            return arrayList;
        }

        public final List<FormatItem> getFormatItemsDesc() {
            return this.formatItemsDesc;
        }

        public final double getMax() {
            return this.max;
        }

        public final double getMin() {
            return this.min;
        }

        public final double getStep() {
            return this.step;
        }
    }

    @Metadata(m32049d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u0013\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\u0010\u0005J\u0013\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0003H\u0010¢\u0006\u0002\b\nR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u000b"}, m32050d2 = {"Lcom/adapty/ui/internal/ui/element/WheelPickerDataSource$StringList;", "Lcom/adapty/ui/internal/ui/element/WheelPickerDataSource;", "items", "", "", "(Ljava/util/List;)V", "getItems", "()Ljava/util/List;", "generateItems", "Lcom/adapty/ui/internal/ui/element/WheelPickerItem;", "generateItems$adapty_ui_release", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class StringList extends WheelPickerDataSource {
        private final List<String> items;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public StringList(List<String> list) {
            super(null);
            AbstractC10379bz0.m10865q(list, "items");
            this.items = list;
        }

        @Override // com.adapty.p007ui.internal.p008ui.element.WheelPickerDataSource
        public List<WheelPickerItem> generateItems$adapty_ui_release() {
            List<String> list = this.items;
            ArrayList arrayList = new ArrayList(AbstractC8272uz.m35021t0(list, 10));
            for (String str : list) {
                arrayList.add(new WheelPickerItem(str, str, null, 4, null));
            }
            return arrayList;
        }

        public final List<String> getItems() {
            return this.items;
        }
    }

    public /* synthetic */ WheelPickerDataSource(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public abstract List<WheelPickerItem> generateItems$adapty_ui_release();

    private WheelPickerDataSource() {
    }
}
