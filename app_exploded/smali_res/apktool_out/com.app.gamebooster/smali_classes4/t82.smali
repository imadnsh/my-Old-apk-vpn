.class public final synthetic Lt82;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:LcR;

.field public final synthetic c:LV31;


# direct methods
.method public synthetic constructor <init>(LcR;LV31;I)V
    .locals 0

    iput p3, p0, Lt82;->a:I

    iput-object p1, p0, Lt82;->b:LcR;

    iput-object p2, p0, Lt82;->c:LV31;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    iget v0, p0, Lt82;->a:I

    packed-switch v0, :pswitch_data_0

    check-cast p1, LJV;

    iget-wide v0, p1, LJV;->a:J

    invoke-static {v0, v1}, LJV;->b(J)F

    move-result v0

    iget-object v1, p0, Lt82;->b:LcR;

    invoke-interface {v1, v0}, LcR;->G(F)I

    move-result v0

    iget-wide v2, p1, LJV;->a:J

    invoke-static {v2, v3}, LJV;->a(J)F

    move-result p1

    invoke-interface {v1, p1}, LcR;->G(F)I

    move-result p1

    int-to-long v0, v0

    const/16 v2, 0x20

    shl-long/2addr v0, v2

    int-to-long v2, p1

    const-wide v4, 0xffffffffL

    and-long/2addr v2, v4

    or-long/2addr v0, v2

    new-instance p1, LGx0;

    invoke-direct {p1, v0, v1}, LGx0;-><init>(J)V

    iget-object v0, p0, Lt82;->c:LV31;

    invoke-interface {v0, p1}, LV31;->setValue(Ljava/lang/Object;)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_0
    check-cast p1, Lte0;

    new-instance v0, LZV;

    const/4 v1, 0x5

    invoke-direct {v0, p1, v1}, LZV;-><init>(Lte0;I)V

    new-instance p1, Lt82;

    const/4 v1, 0x1

    iget-object v2, p0, Lt82;->b:LcR;

    iget-object v3, p0, Lt82;->c:LV31;

    invoke-direct {p1, v2, v3, v1}, Lt82;-><init>(LcR;LV31;I)V

    invoke-static {}, LiV0;->a()Z

    move-result v1

    if-eqz v1, :cond_2

    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v2, 0x1c

    if-ne v1, v2, :cond_0

    sget-object v1, Lzo1;->b:Lzo1;

    goto :goto_0

    :cond_0
    sget-object v1, Lzo1;->c:Lzo1;

    :goto_0
    invoke-static {}, LiV0;->a()Z

    move-result v2

    if-eqz v2, :cond_1

    new-instance v2, LeV0;

    invoke-direct {v2, v0, p1, v1}, LeV0;-><init>(LZV;Lt82;Lxo1;)V

    goto :goto_1

    :cond_1
    sget-object v2, Le11;->a:Le11;

    :goto_1
    return-object v2

    :cond_2
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    const-string v0, "Magnifier is only supported on API level 28 and higher."

    invoke-direct {p1, v0}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    throw p1

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
