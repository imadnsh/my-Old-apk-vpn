.class public final synthetic Lg40;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:LV31;

.field public final synthetic c:LV31;


# direct methods
.method public synthetic constructor <init>(LV31;LV31;I)V
    .locals 0

    iput p3, p0, Lg40;->a:I

    iput-object p1, p0, Lg40;->b:LV31;

    iput-object p2, p0, Lg40;->c:LV31;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    iget v0, p0, Lg40;->a:I

    packed-switch v0, :pswitch_data_0

    check-cast p1, Ljava/lang/String;

    const-string v0, "error"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x0

    iget-object v1, p0, Lg40;->b:LV31;

    invoke-static {v1, v0}, Ls81;->e(LV31;Z)V

    iget-object v0, p0, Lg40;->c:LV31;

    invoke-interface {v0, p1}, LV31;->setValue(Ljava/lang/Object;)V

    :goto_0
    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_0
    check-cast p1, LYI0;

    const-string v0, "coordinates"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {p1}, LYI0;->T()LYI0;

    move-result-object v0

    const-wide/16 v1, 0x0

    if-eqz v0, :cond_0

    invoke-interface {v0, p1, v1, v2}, LYI0;->x(LYI0;J)J

    move-result-wide v1

    :cond_0
    const/16 v0, 0x20

    shr-long v3, v1, v0

    long-to-int v3, v3

    invoke-static {v3}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v3

    float-to-int v3, v3

    const-wide v4, 0xffffffffL

    and-long/2addr v1, v4

    long-to-int v1, v1

    invoke-static {v1}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v1

    float-to-int v1, v1

    int-to-long v2, v3

    shl-long/2addr v2, v0

    int-to-long v0, v1

    and-long/2addr v0, v4

    or-long/2addr v0, v2

    new-instance v2, Lyx0;

    invoke-direct {v2, v0, v1}, Lyx0;-><init>(J)V

    iget-object v0, p0, Lg40;->b:LV31;

    invoke-interface {v0, v2}, LV31;->setValue(Ljava/lang/Object;)V

    invoke-interface {p1}, LYI0;->o()J

    move-result-wide v0

    new-instance p1, LGx0;

    invoke-direct {p1, v0, v1}, LGx0;-><init>(J)V

    iget-object v0, p0, Lg40;->c:LV31;

    invoke-interface {v0, p1}, LV31;->setValue(Ljava/lang/Object;)V

    goto :goto_0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
