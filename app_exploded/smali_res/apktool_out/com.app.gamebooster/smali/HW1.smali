.class public final synthetic LHW1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:F

.field public final synthetic c:LVE1;

.field public final synthetic d:LFN1;

.field public final synthetic e:Lkotlin/jvm/functions/Function1;


# direct methods
.method public synthetic constructor <init>(FLVE1;LFN1;Lkotlin/jvm/functions/Function1;I)V
    .locals 0

    iput p5, p0, LHW1;->a:I

    iput p1, p0, LHW1;->b:F

    iput-object p2, p0, LHW1;->c:LVE1;

    iput-object p3, p0, LHW1;->d:LFN1;

    iput-object p4, p0, LHW1;->e:Lkotlin/jvm/functions/Function1;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    iget v0, p0, LHW1;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LHW1;->d:LFN1;

    check-cast p1, Lhd;

    iget-object v1, p1, Lhd;->e:LOl1;

    invoke-virtual {v1}, LOl1;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Number;

    invoke-virtual {v1}, Ljava/lang/Number;->floatValue()F

    move-result v1

    iget v2, p0, LHW1;->b:F

    invoke-static {v1, v2}, LKW1;->d(FF)F

    move-result v1

    iget-object v2, p0, LHW1;->c:LVE1;

    iget v3, v2, LVE1;->a:F

    sub-float v3, v1, v3

    :try_start_0
    invoke-interface {v0, v3}, LFN1;->a(F)F

    move-result v0
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    invoke-virtual {p1}, Lhd;->a()V

    const/4 v0, 0x0

    :goto_0
    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v4

    iget-object v5, p0, LHW1;->e:Lkotlin/jvm/functions/Function1;

    invoke-interface {v5, v4}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    sub-float/2addr v3, v0

    invoke-static {v3}, Ljava/lang/Math;->abs(F)F

    move-result v3

    const/high16 v4, 0x3f000000    # 0.5f

    cmpl-float v3, v3, v4

    if-gtz v3, :cond_0

    iget-object v3, p1, Lhd;->e:LOl1;

    invoke-virtual {v3}, LOl1;->getValue()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Number;

    invoke-virtual {v3}, Ljava/lang/Number;->floatValue()F

    move-result v3

    cmpg-float v1, v1, v3

    if-nez v1, :cond_0

    goto :goto_1

    :cond_0
    invoke-virtual {p1}, Lhd;->a()V

    :goto_1
    iget p1, v2, LVE1;->a:F

    add-float/2addr p1, v0

    iput p1, v2, LVE1;->a:F

    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_0
    check-cast p1, Lhd;

    iget-object v0, p1, Lhd;->e:LOl1;

    invoke-virtual {v0}, LOl1;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Number;

    invoke-virtual {v1}, Ljava/lang/Number;->floatValue()F

    move-result v1

    invoke-static {v1}, Ljava/lang/Math;->abs(F)F

    move-result v1

    iget v2, p0, LHW1;->b:F

    invoke-static {v2}, Ljava/lang/Math;->abs(F)F

    move-result v3

    cmpl-float v1, v1, v3

    iget-object v3, p0, LHW1;->c:LVE1;

    iget-object v4, p0, LHW1;->d:LFN1;

    iget-object v5, p0, LHW1;->e:Lkotlin/jvm/functions/Function1;

    if-ltz v1, :cond_1

    invoke-virtual {v0}, LOl1;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Number;

    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    move-result v0

    invoke-static {v0, v2}, LKW1;->d(FF)F

    move-result v0

    iget v1, v3, LVE1;->a:F

    sub-float v1, v0, v1

    invoke-static {p1, v4, v5, v1}, LKW1;->c(Lhd;LFN1;Lkotlin/jvm/functions/Function1;F)V

    invoke-virtual {p1}, Lhd;->a()V

    iput v0, v3, LVE1;->a:F

    goto :goto_2

    :cond_1
    invoke-virtual {v0}, LOl1;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Number;

    invoke-virtual {v1}, Ljava/lang/Number;->floatValue()F

    move-result v1

    iget v2, v3, LVE1;->a:F

    sub-float/2addr v1, v2

    invoke-static {p1, v4, v5, v1}, LKW1;->c(Lhd;LFN1;Lkotlin/jvm/functions/Function1;F)V

    invoke-virtual {v0}, LOl1;->getValue()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/Number;

    invoke-virtual {p1}, Ljava/lang/Number;->floatValue()F

    move-result p1

    iput p1, v3, LVE1;->a:F

    :goto_2
    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
