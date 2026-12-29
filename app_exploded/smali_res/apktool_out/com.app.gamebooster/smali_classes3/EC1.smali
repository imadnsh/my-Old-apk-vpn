.class public final LEC1;
.super LUy1;
.source "SourceFile"


# static fields
.field public static final c0:Landroid/text/TextPaint;


# instance fields
.field public a0:Landroid/text/SpannableStringBuilder;

.field public b0:Z


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Landroid/text/TextPaint;

    const/4 v1, 0x1

    invoke-direct {v0, v1}, Landroid/text/TextPaint;-><init>(I)V

    sput-object v0, LEC1;->c0:Landroid/text/TextPaint;

    return-void
.end method

.method public constructor <init>(LLC1;)V
    .locals 2

    invoke-direct {p0, p1}, LUy1;-><init>(LLC1;)V

    new-instance p1, LDC1;

    invoke-direct {p1, p0}, LDC1;-><init>(LEC1;)V

    new-instance v0, LDC1;

    invoke-direct {v0, p0}, LDC1;-><init>(LEC1;)V

    invoke-virtual {p0, p1}, LfC1;->D(Law2;)V

    iget-object p1, p0, LfC1;->u:Lcom/facebook/yoga/YogaNodeJNIBase;

    iput-object v0, p1, Lcom/facebook/yoga/YogaNodeJNIBase;->e:LDC1;

    iget-wide v0, p1, Lcom/facebook/yoga/YogaNodeJNIBase;->f:J

    const/4 p1, 0x1

    invoke-static {v0, v1, p1}, Lcom/facebook/yoga/YogaNative;->jni_YGNodeSetHasBaselineFuncJNI(JZ)V

    return-void
.end method


# virtual methods
.method public final K(Landroid/text/SpannableStringBuilder;FLbw2;)Landroid/text/Layout;
    .locals 12

    iget-object v0, p0, LUy1;->A:LU62;

    invoke-virtual {v0}, LU62;->a()I

    move-result v0

    int-to-float v0, v0

    sget-object v2, LEC1;->c0:Landroid/text/TextPaint;

    invoke-virtual {v2, v0}, Landroid/graphics/Paint;->setTextSize(F)V

    invoke-static {p1, v2}, Landroid/text/BoringLayout;->isBoring(Ljava/lang/CharSequence;Landroid/text/TextPaint;)Landroid/text/BoringLayout$Metrics;

    move-result-object v7

    if-nez v7, :cond_0

    invoke-static {p1, v2}, Landroid/text/Layout;->getDesiredWidth(Ljava/lang/CharSequence;Landroid/text/TextPaint;)F

    move-result v0

    goto :goto_0

    :cond_0
    const/high16 v0, 0x7fc00000    # Float.NaN

    :goto_0
    sget-object v1, Lbw2;->a:Lbw2;

    const/4 v3, 0x0

    const/4 v4, 0x1

    const/4 v5, 0x0

    if-eq p3, v1, :cond_2

    cmpg-float p3, p2, v3

    if-gez p3, :cond_1

    goto :goto_1

    :cond_1
    move p3, v5

    goto :goto_2

    :cond_2
    :goto_1
    move p3, v4

    :goto_2
    iget v1, p0, LUy1;->I:I

    iget-object v6, p0, LfC1;->u:Lcom/facebook/yoga/YogaNodeJNIBase;

    invoke-virtual {v6}, Lcom/facebook/yoga/YogaNodeJNIBase;->a()LZv2;

    move-result-object v6

    sget-object v8, LZv2;->c:LZv2;

    const/4 v9, 0x3

    const/4 v10, 0x5

    if-ne v6, v8, :cond_5

    if-eq v1, v9, :cond_4

    if-eq v1, v10, :cond_3

    goto :goto_3

    :cond_3
    move v1, v9

    goto :goto_3

    :cond_4
    move v1, v10

    :cond_5
    :goto_3
    if-eq v1, v4, :cond_8

    if-eq v1, v9, :cond_7

    if-eq v1, v10, :cond_6

    sget-object v1, Landroid/text/Layout$Alignment;->ALIGN_NORMAL:Landroid/text/Layout$Alignment;

    :goto_4
    move-object v4, v1

    goto :goto_5

    :cond_6
    sget-object v1, Landroid/text/Layout$Alignment;->ALIGN_OPPOSITE:Landroid/text/Layout$Alignment;

    goto :goto_4

    :cond_7
    sget-object v1, Landroid/text/Layout$Alignment;->ALIGN_NORMAL:Landroid/text/Layout$Alignment;

    goto :goto_4

    :cond_8
    sget-object v1, Landroid/text/Layout$Alignment;->ALIGN_CENTER:Landroid/text/Layout$Alignment;

    goto :goto_4

    :goto_5
    const-string v1, "build(...)"

    const/16 v6, 0x1c

    const-string v8, "setHyphenationFrequency(...)"

    const/high16 v9, 0x3f800000    # 1.0f

    if-nez v7, :cond_b

    if-nez p3, :cond_9

    invoke-static {v0}, Lbp2;->c(F)Z

    move-result v10

    if-nez v10, :cond_b

    cmpg-float v10, v0, p2

    if-gtz v10, :cond_b

    :cond_9
    float-to-double p2, v0

    invoke-static {p2, p3}, Ljava/lang/Math;->ceil(D)D

    move-result-wide p2

    double-to-int p2, p2

    invoke-virtual {p1}, Landroid/text/SpannableStringBuilder;->length()I

    move-result p3

    invoke-static {p1, v5, p3, v2, p2}, Landroid/text/StaticLayout$Builder;->obtain(Ljava/lang/CharSequence;IILandroid/text/TextPaint;I)Landroid/text/StaticLayout$Builder;

    move-result-object p1

    invoke-virtual {p1, v4}, Landroid/text/StaticLayout$Builder;->setAlignment(Landroid/text/Layout$Alignment;)Landroid/text/StaticLayout$Builder;

    move-result-object p1

    invoke-virtual {p1, v3, v9}, Landroid/text/StaticLayout$Builder;->setLineSpacing(FF)Landroid/text/StaticLayout$Builder;

    move-result-object p1

    iget-boolean p2, p0, LUy1;->R:Z

    invoke-virtual {p1, p2}, Landroid/text/StaticLayout$Builder;->setIncludePad(Z)Landroid/text/StaticLayout$Builder;

    move-result-object p1

    iget p2, p0, LUy1;->J:I

    invoke-virtual {p1, p2}, Landroid/text/StaticLayout$Builder;->setBreakStrategy(I)Landroid/text/StaticLayout$Builder;

    move-result-object p1

    invoke-virtual {p1, v5}, Landroid/text/StaticLayout$Builder;->setHyphenationFrequency(I)Landroid/text/StaticLayout$Builder;

    move-result-object p1

    invoke-static {p1, v8}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    sget p2, Landroid/os/Build$VERSION;->SDK_INT:I

    iget p3, p0, LUy1;->K:I

    invoke-virtual {p1, p3}, Landroid/text/StaticLayout$Builder;->setJustificationMode(I)Landroid/text/StaticLayout$Builder;

    if-lt p2, v6, :cond_a

    invoke-static {p1}, LFo1;->y(Landroid/text/StaticLayout$Builder;)V

    :cond_a
    invoke-virtual {p1}, Landroid/text/StaticLayout$Builder;->build()Landroid/text/StaticLayout;

    move-result-object p1

    invoke-static {p1, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    return-object p1

    :cond_b
    if-eqz v7, :cond_d

    if-nez p3, :cond_c

    iget p3, v7, Landroid/text/BoringLayout$Metrics;->width:I

    int-to-float p3, p3

    cmpg-float p3, p3, p2

    if-gtz p3, :cond_d

    :cond_c
    iget p2, v7, Landroid/text/BoringLayout$Metrics;->width:I

    int-to-double p2, p2

    const-wide/16 v0, 0x0

    invoke-static {p2, p3, v0, v1}, Ljava/lang/Math;->max(DD)D

    move-result-wide p2

    double-to-int v3, p2

    const/4 v6, 0x0

    iget-boolean v8, p0, LUy1;->R:Z

    const/high16 v5, 0x3f800000    # 1.0f

    move-object v1, p1

    invoke-static/range {v1 .. v8}, Landroid/text/BoringLayout;->make(Ljava/lang/CharSequence;Landroid/text/TextPaint;ILandroid/text/Layout$Alignment;FFLandroid/text/BoringLayout$Metrics;Z)Landroid/text/BoringLayout;

    move-result-object p1

    const-string p2, "make(...)"

    invoke-static {p1, p2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    return-object p1

    :cond_d
    sget p3, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v0, 0x1d

    if-le p3, v0, :cond_e

    float-to-double v10, p2

    invoke-static {v10, v11}, Ljava/lang/Math;->ceil(D)D

    move-result-wide v10

    double-to-float p2, v10

    :cond_e
    invoke-virtual {p1}, Landroid/text/SpannableStringBuilder;->length()I

    move-result v0

    float-to-int p2, p2

    invoke-static {p1, v5, v0, v2, p2}, Landroid/text/StaticLayout$Builder;->obtain(Ljava/lang/CharSequence;IILandroid/text/TextPaint;I)Landroid/text/StaticLayout$Builder;

    move-result-object p1

    invoke-virtual {p1, v4}, Landroid/text/StaticLayout$Builder;->setAlignment(Landroid/text/Layout$Alignment;)Landroid/text/StaticLayout$Builder;

    move-result-object p1

    invoke-virtual {p1, v3, v9}, Landroid/text/StaticLayout$Builder;->setLineSpacing(FF)Landroid/text/StaticLayout$Builder;

    move-result-object p1

    iget-boolean p2, p0, LUy1;->R:Z

    invoke-virtual {p1, p2}, Landroid/text/StaticLayout$Builder;->setIncludePad(Z)Landroid/text/StaticLayout$Builder;

    move-result-object p1

    iget p2, p0, LUy1;->J:I

    invoke-virtual {p1, p2}, Landroid/text/StaticLayout$Builder;->setBreakStrategy(I)Landroid/text/StaticLayout$Builder;

    move-result-object p1

    invoke-virtual {p1, v5}, Landroid/text/StaticLayout$Builder;->setHyphenationFrequency(I)Landroid/text/StaticLayout$Builder;

    move-result-object p1

    invoke-static {p1, v8}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    iget p2, p0, LUy1;->K:I

    invoke-virtual {p1, p2}, Landroid/text/StaticLayout$Builder;->setJustificationMode(I)Landroid/text/StaticLayout$Builder;

    if-lt p3, v6, :cond_f

    invoke-static {p1}, LFo1;->y(Landroid/text/StaticLayout$Builder;)V

    :cond_f
    invoke-virtual {p1}, Landroid/text/StaticLayout$Builder;->build()Landroid/text/StaticLayout;

    move-result-object p1

    invoke-static {p1, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    return-object p1
.end method

.method public final d()Ljava/util/ArrayList;
    .locals 6

    iget-object v0, p0, LUy1;->Z:Ljava/util/HashMap;

    const/4 v1, 0x0

    if-eqz v0, :cond_5

    invoke-interface {v0}, Ljava/util/Map;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_0

    goto :goto_2

    :cond_0
    iget-object v0, p0, LEC1;->a0:Landroid/text/SpannableStringBuilder;

    if-eqz v0, :cond_4

    invoke-virtual {v0}, Landroid/text/SpannableStringBuilder;->length()I

    move-result v2

    const-class v3, LI82;

    const/4 v4, 0x0

    invoke-virtual {v0, v4, v2, v3}, Landroid/text/SpannableStringBuilder;->getSpans(IILjava/lang/Class;)[Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [LI82;

    new-instance v2, Ljava/util/ArrayList;

    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    invoke-static {v0}, LpY0;->y([Ljava/lang/Object;)Li1;

    move-result-object v0

    :goto_0
    invoke-virtual {v0}, Li1;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_3

    invoke-virtual {v0}, Li1;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LI82;

    iget-object v4, p0, LUy1;->Z:Ljava/util/HashMap;

    if-eqz v4, :cond_1

    iget v3, v3, LI82;->a:I

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    invoke-interface {v4, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LeC1;

    goto :goto_1

    :cond_1
    move-object v3, v1

    :goto_1
    if-eqz v3, :cond_2

    move-object v4, v3

    check-cast v4, LfC1;

    const/high16 v5, 0x7fc00000    # Float.NaN

    invoke-virtual {v4, v5, v5}, LfC1;->j(FF)V

    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_2
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "Child is null"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_3
    return-object v2

    :cond_4
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "Spannable element has not been prepared in onBeforeLayout"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_5
    :goto_2
    return-object v1
.end method

.method public final f(LO61;)V
    .locals 2

    const-string v0, "nativeViewHierarchyOptimizer"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x0

    const/4 v1, 0x1

    invoke-virtual {p0, p0, v0, v1, p1}, LUy1;->J(LUy1;Ljava/lang/String;ZLO61;)Landroid/text/SpannableStringBuilder;

    move-result-object p1

    iput-object p1, p0, LEC1;->a0:Landroid/text/SpannableStringBuilder;

    invoke-virtual {p0}, LEC1;->t()V

    return-void
.end method

.method public final setShouldNotifyOnTextLayout(Z)V
    .locals 0
    .annotation runtime LwB1;
        name = "onTextLayout"
    .end annotation

    iput-boolean p1, p0, LEC1;->b0:Z

    return-void
.end method

.method public final t()V
    .locals 0

    invoke-super {p0}, LfC1;->t()V

    invoke-virtual {p0}, LfC1;->k()V

    return-void
.end method

.method public final u(Lei2;)V
    .locals 12

    const-string v0, "uiViewOperationQueue"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v2, p0, LEC1;->a0:Landroid/text/SpannableStringBuilder;

    if-nez v2, :cond_0

    return-void

    :cond_0
    new-instance v1, LFC1;

    iget-boolean v4, p0, LUy1;->Y:Z

    const/4 v0, 0x4

    invoke-virtual {p0, v0}, LfC1;->p(I)F

    move-result v5

    const/4 v0, 0x1

    invoke-virtual {p0, v0}, LfC1;->p(I)F

    move-result v6

    const/4 v0, 0x5

    invoke-virtual {p0, v0}, LfC1;->p(I)F

    move-result v7

    const/4 v3, 0x3

    invoke-virtual {p0, v3}, LfC1;->p(I)F

    move-result v8

    iget v9, p0, LUy1;->I:I

    iget-object v10, p0, LfC1;->u:Lcom/facebook/yoga/YogaNodeJNIBase;

    invoke-virtual {v10}, Lcom/facebook/yoga/YogaNodeJNIBase;->a()LZv2;

    move-result-object v10

    sget-object v11, LZv2;->c:LZv2;

    if-ne v10, v11, :cond_3

    if-eq v9, v3, :cond_2

    if-eq v9, v0, :cond_1

    goto :goto_0

    :cond_1
    move v9, v3

    goto :goto_0

    :cond_2
    move v9, v0

    :cond_3
    :goto_0
    iget v10, p0, LUy1;->J:I

    iget v11, p0, LUy1;->K:I

    const/4 v3, -0x1

    invoke-direct/range {v1 .. v11}, LFC1;-><init>(Landroid/text/Spannable;IZFFFFIII)V

    iget v0, p0, LfC1;->a:I

    iget-object v2, p1, Lei2;->h:Ljava/util/ArrayList;

    new-instance v3, Lci2;

    const/4 v4, 0x1

    invoke-direct {v3, p1, v0, v1, v4}, Lci2;-><init>(Lei2;ILjava/lang/Object;I)V

    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    return-void
.end method
