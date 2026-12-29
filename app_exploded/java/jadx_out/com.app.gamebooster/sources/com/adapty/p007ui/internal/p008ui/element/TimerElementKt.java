package com.adapty.p007ui.internal.p008ui.element;

import com.adapty.p007ui.AdaptyUI;
import com.adapty.p007ui.internal.p008ui.element.TimerElement;
import com.adapty.p007ui.internal.text.ConverterSpec;
import com.adapty.p007ui.internal.text.StringId;
import com.adapty.p007ui.internal.text.TagConverter;
import com.adapty.p007ui.internal.text.TagValueSource;
import com.adapty.p007ui.internal.utils.StringSource;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.AbstractC10949fW0;

@Metadata(m32049d1 = {"\u00008\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u001a$\u0010\u0005\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u00072\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\n0\tH\u0002\u001a\u0018\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u000fH\u0002\u001a$\u0010\u0010\u001a\u00020\u00012\u0006\u0010\r\u001a\u00020\f2\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\n0\tH\u0002\u001a\u0010\u0010\u0011\u001a\u00020\u00012\u0006\u0010\u0012\u001a\u00020\u0013H\u0002\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082D¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0082D¢\u0006\u0002\n\u0000\"\u000e\u0010\u0003\u001a\u00020\u0004X\u0080T¢\u0006\u0002\n\u0000¨\u0006\u0014"}, m32050d2 = {"DEFAULT_TIMER_TICK_RATE", "", "FALLBACK_BINDING_TICK_RATE", "TIMER_TAG", "", "computeUpdatesPerSecond", "format", "Lcom/adapty/ui/internal/ui/element/TimerElement$Format;", "texts", "", "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$TextItem;", "injectTimerTag", "Lcom/adapty/ui/internal/text/StringId;", "stringId", "secondsLeft", "", "inspectFormatItemUpdateRate", "inspectRichTextUpdateRate", "richText", "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$RichText;", "adapty-ui_release"}, m32051k = 2, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class TimerElementKt {
    private static final int DEFAULT_TIMER_TICK_RATE = 1;
    private static final int FALLBACK_BINDING_TICK_RATE = 1;
    public static final String TIMER_TAG = "TIMER";

    /* JADX INFO: Access modifiers changed from: private */
    public static final int computeUpdatesPerSecond(TimerElement.Format format, Map<String, AdaptyUI.FlowConfiguration.TextItem> map) {
        int i = DEFAULT_TIMER_TICK_RATE;
        Iterator<TimerElement.FormatItem> it = format.getFormatItemsDesc().iterator();
        while (it.hasNext()) {
            int inspectFormatItemUpdateRate = inspectFormatItemUpdateRate(it.next().getStringId(), map);
            if (inspectFormatItemUpdateRate > i) {
                i = inspectFormatItemUpdateRate;
            }
        }
        return i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final StringId injectTimerTag(StringId stringId, double d) {
        if (!(stringId instanceof StringId.Str)) {
            return stringId;
        }
        StringId.Str str = (StringId.Str) stringId;
        Map<String, TagValueSource> tagValues$adapty_ui_release = str.getTagValues$adapty_ui_release();
        LinkedHashMap m29450w0 = tagValues$adapty_ui_release != null ? AbstractC10949fW0.m29450w0(tagValues$adapty_ui_release) : new LinkedHashMap();
        m29450w0.put(TIMER_TAG, new TagValueSource.Literal(Double.valueOf(d), null, 2, 0 == true ? 1 : 0));
        return new StringId.Str(str.getSource(), m29450w0);
    }

    private static final int inspectFormatItemUpdateRate(StringId stringId, Map<String, AdaptyUI.FlowConfiguration.TextItem> map) {
        if (!(stringId instanceof StringId.Str)) {
            return DEFAULT_TIMER_TICK_RATE;
        }
        StringSource source = ((StringId.Str) stringId).getSource();
        if (!(source instanceof StringSource.Value)) {
            return FALLBACK_BINDING_TICK_RATE;
        }
        AdaptyUI.FlowConfiguration.TextItem textItem = map.get(((StringSource.Value) source).getValue());
        if (textItem == null) {
            return DEFAULT_TIMER_TICK_RATE;
        }
        int inspectRichTextUpdateRate = inspectRichTextUpdateRate(textItem.getValue());
        AdaptyUI.FlowConfiguration.RichText fallback = textItem.getFallback();
        return Math.max(inspectRichTextUpdateRate, fallback != null ? inspectRichTextUpdateRate(fallback) : DEFAULT_TIMER_TICK_RATE);
    }

    private static final int inspectRichTextUpdateRate(AdaptyUI.FlowConfiguration.RichText richText) {
        String converterName;
        int i = DEFAULT_TIMER_TICK_RATE;
        for (AdaptyUI.FlowConfiguration.RichText.Item item : richText.getItems$adapty_ui_release()) {
            if (item instanceof AdaptyUI.FlowConfiguration.RichText.Item.Tag) {
                AdaptyUI.FlowConfiguration.RichText.Item.Tag tag = (AdaptyUI.FlowConfiguration.RichText.Item.Tag) item;
                if (AbstractC10379bz0.m10859k(tag.getTag(), TIMER_TAG) && (converterName = tag.getConverterName()) != null) {
                    TagConverter fromJson = TagConverter.INSTANCE.fromJson(new ConverterSpec(converterName, tag.getConverterParams$adapty_ui_release()));
                    TagConverter.Timer timer = fromJson instanceof TagConverter.Timer ? (TagConverter.Timer) fromJson : null;
                    if (timer != null && timer.getUpdatesPerSecond() > i) {
                        i = timer.getUpdatesPerSecond();
                    }
                }
            }
        }
        return i;
    }
}
