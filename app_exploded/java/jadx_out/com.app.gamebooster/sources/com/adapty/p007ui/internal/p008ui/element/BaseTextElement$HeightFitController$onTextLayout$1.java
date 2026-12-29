package com.adapty.p007ui.internal.p008ui.element;

import com.adapty.p007ui.internal.p008ui.element.BaseTextElement;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import p000.AbstractC10379bz0;
import p000.C10738e92;
import p000.C7945qE;
import p000.EI0;
import p000.S21;
import p000.Ti2;
import p000.Z82;

@Metadata(m32049d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m32050d2 = {"Le92;", "result", "LTi2;", "invoke", "(Le92;)V", "<anonymous>"}, m32051k = 3, m32052mv = {1, 8, 0})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class BaseTextElement$HeightFitController$onTextLayout$1 extends EI0 implements Function1 {
    final /* synthetic */ BaseTextElement.HeightFitController this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseTextElement$HeightFitController$onTextLayout$1(BaseTextElement.HeightFitController heightFitController) {
        super(1);
        this.this$0 = heightFitController;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((C10738e92) obj);
        return Ti2.f14964a;
    }

    public final void invoke(C10738e92 c10738e92) {
        int i;
        AbstractC10379bz0.m10865q(c10738e92, "result");
        Z82 z82 = c10738e92.f43865a;
        S21 s21 = c10738e92.f43866b;
        if (((Number) this.this$0.getMaxLines().getValue()).intValue() != this.this$0.getCap()) {
            int m33513h = C7945qE.m33513h(z82.f19058j);
            i = this.this$0.capturedWidth;
            if (m33513h != i) {
                this.this$0.idealBottoms = null;
                this.this$0.getMaxLines().setValue(Integer.valueOf(this.this$0.getCap()));
                return;
            }
            return;
        }
        BaseTextElement.HeightFitController heightFitController = this.this$0;
        int i2 = s21.f13602f;
        float[] fArr = new float[i2];
        for (int i3 = 0; i3 < i2; i3++) {
            fArr[i3] = s21.m6607b(i3);
        }
        heightFitController.idealBottoms = fArr;
        this.this$0.capturedWidth = C7945qE.m33513h(z82.f19058j);
    }
}
