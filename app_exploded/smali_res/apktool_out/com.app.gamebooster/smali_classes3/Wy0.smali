.class public abstract LWy0;
.super Lg11;
.source "SourceFile"

# interfaces
.implements LnJ0;


# instance fields
.field public final synthetic a:I


# direct methods
.method public synthetic constructor <init>(I)V
    .locals 0

    iput p1, p0, LWy0;->a:I

    invoke-direct {p0}, Lg11;-><init>()V

    return-void
.end method


# virtual methods
.method public maxIntrinsicHeight(LTy0;LSy0;I)I
    .locals 0

    iget p1, p0, LWy0;->a:I

    packed-switch p1, :pswitch_data_0

    invoke-interface {p2, p3}, LSy0;->c(I)I

    move-result p1

    return p1

    :pswitch_0
    invoke-interface {p2, p3}, LSy0;->c(I)I

    move-result p1

    return p1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public maxIntrinsicWidth(LTy0;LSy0;I)I
    .locals 0

    iget p1, p0, LWy0;->a:I

    packed-switch p1, :pswitch_data_0

    invoke-interface {p2, p3}, LSy0;->N(I)I

    move-result p1

    return p1

    :pswitch_0
    invoke-interface {p2, p3}, LSy0;->N(I)I

    move-result p1

    return p1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public measure-3p2s80s(LpX0;LiX0;J)LoX0;
    .locals 3

    invoke-virtual {p0, p2, p3, p4}, LWy0;->r0(LiX0;J)J

    move-result-wide v0

    invoke-virtual {p0}, LWy0;->s0()Z

    move-result v2

    if-eqz v2, :cond_0

    invoke-static {p3, p4, v0, v1}, LtE;->e(JJ)J

    move-result-wide v0

    :cond_0
    invoke-interface {p2, v0, v1}, LiX0;->P(J)Leo1;

    move-result-object p2

    iget p3, p2, Leo1;->a:I

    iget p4, p2, Leo1;->b:I

    new-instance v0, Lui;

    const/4 v1, 0x2

    invoke-direct {v0, p2, v1}, Lui;-><init>(Leo1;I)V

    sget-object p2, Lt00;->a:Lt00;

    invoke-interface {p1, p3, p4, p2, v0}, LpX0;->R(IILjava/util/Map;Lkotlin/jvm/functions/Function1;)LoX0;

    move-result-object p1

    return-object p1
.end method

.method public minIntrinsicHeight(LTy0;LSy0;I)I
    .locals 0

    iget p1, p0, LWy0;->a:I

    packed-switch p1, :pswitch_data_0

    invoke-interface {p2, p3}, LSy0;->E(I)I

    move-result p1

    return p1

    :pswitch_0
    invoke-interface {p2, p3}, LSy0;->E(I)I

    move-result p1

    return p1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public minIntrinsicWidth(LTy0;LSy0;I)I
    .locals 0

    iget p1, p0, LWy0;->a:I

    packed-switch p1, :pswitch_data_0

    invoke-interface {p2, p3}, LSy0;->L(I)I

    move-result p1

    return p1

    :pswitch_0
    invoke-interface {p2, p3}, LSy0;->L(I)I

    move-result p1

    return p1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public abstract r0(LiX0;J)J
.end method

.method public abstract s0()Z
.end method
