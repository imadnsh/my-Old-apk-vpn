.class public final synthetic Ll30;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:F


# direct methods
.method public synthetic constructor <init>(FI)V
    .locals 0

    iput p2, p0, Ll30;->a:I

    iput p1, p0, Ll30;->b:F

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    iget v0, p0, Ll30;->a:I

    packed-switch v0, :pswitch_data_0

    check-cast p1, Lcx0;

    const-string v0, "padding"

    iput-object v0, p1, Lcx0;->a:Ljava/lang/String;

    new-instance v0, LGV;

    iget v1, p0, Ll30;->b:F

    invoke-direct {v0, v1}, LGV;-><init>(F)V

    iput-object v0, p1, Lcx0;->b:Ljava/lang/Object;

    :goto_0
    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_0
    check-cast p1, Lvi0;

    const-string v0, "$this$graphicsLayer"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p1, LBI1;

    iget v0, p0, Ll30;->b:F

    invoke-virtual {p1, v0}, LBI1;->c(F)V

    goto :goto_0

    :pswitch_1
    check-cast p1, Lvi0;

    const-string v0, "$this$graphicsLayer"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p1, LBI1;

    iget v0, p0, Ll30;->b:F

    invoke-virtual {p1, v0}, LBI1;->c(F)V

    goto :goto_0

    :pswitch_2
    check-cast p1, Lvi0;

    const-string v0, "$this$graphicsLayer"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p1, LBI1;

    iget v0, p0, Ll30;->b:F

    invoke-virtual {p1, v0}, LBI1;->c(F)V

    goto :goto_0

    :pswitch_3
    check-cast p1, Lvi0;

    const-string v0, "$this$graphicsLayer"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p1, LBI1;

    iget v0, p0, Ll30;->b:F

    invoke-virtual {p1, v0}, LBI1;->c(F)V

    goto :goto_0

    :pswitch_4
    check-cast p1, Lvi0;

    const-string v0, "$this$graphicsLayer"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p1, LBI1;

    iget v0, p0, Ll30;->b:F

    invoke-virtual {p1, v0}, LBI1;->c(F)V

    goto :goto_0

    :pswitch_5
    check-cast p1, Lvi0;

    const-string v0, "$this$graphicsLayer"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p1, LBI1;

    iget v0, p0, Ll30;->b:F

    invoke-virtual {p1, v0}, LBI1;->c(F)V

    goto :goto_0

    :pswitch_6
    check-cast p1, Lvi0;

    const-string v0, "$this$graphicsLayer"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p1, LBI1;

    iget v0, p0, Ll30;->b:F

    invoke-virtual {p1, v0}, LBI1;->c(F)V

    goto :goto_0

    :pswitch_7
    check-cast p1, Lvi0;

    const-string v0, "$this$graphicsLayer"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p1, LBI1;

    iget v0, p0, Ll30;->b:F

    invoke-virtual {p1, v0}, LBI1;->c(F)V

    const v1, 0x3da3d70a    # 0.08f

    mul-float/2addr v0, v1

    const v1, 0x3f6b851f    # 0.92f

    add-float/2addr v0, v1

    invoke-virtual {p1, v0}, LBI1;->o(F)V

    invoke-virtual {p1, v0}, LBI1;->q(F)V

    goto/16 :goto_0

    :pswitch_8
    check-cast p1, Lvi0;

    const-string v0, "$this$graphicsLayer"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const v0, 0x3e6147ae    # 0.22f

    iget v1, p0, Ll30;->b:F

    mul-float/2addr v1, v0

    check-cast p1, LBI1;

    invoke-virtual {p1, v1}, LBI1;->c(F)V

    goto/16 :goto_0

    :pswitch_9
    check-cast p1, Lvi0;

    const-string v0, "$this$graphicsLayer"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p1, LBI1;

    iget v0, p0, Ll30;->b:F

    invoke-virtual {p1, v0}, LBI1;->c(F)V

    goto/16 :goto_0

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
