.class public final LPi0;
.super Lpf2;
.source "SourceFile"


# instance fields
.field public final synthetic a:I


# direct methods
.method public synthetic constructor <init>(I)V
    .locals 0

    iput p1, p0, LPi0;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final read(LpC0;)Ljava/lang/Object;
    .locals 2

    iget v0, p0, LPi0;->a:I

    packed-switch v0, :pswitch_data_0

    invoke-virtual {p1}, LpC0;->skipValue()V

    const/4 p1, 0x0

    return-object p1

    :pswitch_0
    invoke-virtual {p1}, LpC0;->peek()LtC0;

    move-result-object v0

    sget-object v1, LtC0;->i:LtC0;

    if-ne v0, v1, :cond_0

    invoke-virtual {p1}, LpC0;->nextNull()V

    const/4 p1, 0x0

    goto :goto_0

    :cond_0
    invoke-virtual {p1}, LpC0;->nextDouble()D

    move-result-wide v0

    double-to-float p1, v0

    invoke-static {p1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object p1

    :goto_0
    return-object p1

    :pswitch_1
    invoke-virtual {p1}, LpC0;->peek()LtC0;

    move-result-object v0

    sget-object v1, LtC0;->i:LtC0;

    if-ne v0, v1, :cond_1

    invoke-virtual {p1}, LpC0;->nextNull()V

    const/4 p1, 0x0

    goto :goto_1

    :cond_1
    invoke-virtual {p1}, LpC0;->nextDouble()D

    move-result-wide v0

    invoke-static {v0, v1}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object p1

    :goto_1
    return-object p1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public toString()Ljava/lang/String;
    .locals 1

    iget v0, p0, LPi0;->a:I

    packed-switch v0, :pswitch_data_0

    invoke-super {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0

    :pswitch_0
    const-string v0, "AnonymousOrNonStaticLocalClassAdapter"

    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x2
        :pswitch_0
    .end packed-switch
.end method

.method public final write(LHC0;Ljava/lang/Object;)V
    .locals 3

    iget v0, p0, LPi0;->a:I

    packed-switch v0, :pswitch_data_0

    invoke-virtual {p1}, LHC0;->i()LHC0;

    return-void

    :pswitch_0
    check-cast p2, Ljava/lang/Number;

    if-nez p2, :cond_0

    invoke-virtual {p1}, LHC0;->i()LHC0;

    goto :goto_1

    :cond_0
    invoke-virtual {p2}, Ljava/lang/Number;->floatValue()F

    move-result v0

    float-to-double v1, v0

    invoke-static {v1, v2}, LTi0;->a(D)V

    instance-of v1, p2, Ljava/lang/Float;

    if-eqz v1, :cond_1

    goto :goto_0

    :cond_1
    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object p2

    :goto_0
    invoke-virtual {p1, p2}, LHC0;->M(Ljava/lang/Number;)V

    :goto_1
    return-void

    :pswitch_1
    check-cast p2, Ljava/lang/Number;

    if-nez p2, :cond_2

    invoke-virtual {p1}, LHC0;->i()LHC0;

    goto :goto_2

    :cond_2
    invoke-virtual {p2}, Ljava/lang/Number;->doubleValue()D

    move-result-wide v0

    invoke-static {v0, v1}, LTi0;->a(D)V

    invoke-virtual {p1, v0, v1}, LHC0;->G(D)V

    :goto_2
    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
