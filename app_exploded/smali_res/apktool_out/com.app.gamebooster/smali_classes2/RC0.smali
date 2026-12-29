.class public final LRC0;
.super Ljava/lang/Object;

# interfaces
.implements Lte0;


# instance fields
.field public final synthetic a:I

.field public final b:LTC0;


# direct methods
.method public synthetic constructor <init>(LTC0;I)V
    .locals 0

    iput p2, p0, LRC0;->a:I

    iput-object p1, p0, LRC0;->b:LTC0;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 4

    iget v0, p0, LRC0;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LRC0;->b:LTC0;

    iget-object v0, v0, LTC0;->a:Lt11;

    iget-object v0, v0, Lt11;->e:LhI0;

    invoke-virtual {v0}, LhI0;->e()LKU1;

    move-result-object v0

    return-object v0

    :pswitch_0
    iget-object v0, p0, LRC0;->b:LTC0;

    iget-object v0, v0, LTC0;->a:Lt11;

    iget-object v0, v0, Lt11;->e:LhI0;

    const-string v1, ""

    const-string v2, "WARNING"

    const-string v3, "This member is not fully supported by Kotlin compiler, so it may be absent or have different signature in next major version"

    invoke-static {v0, v3, v1, v2}, LRd;->a(LhI0;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lsr;

    move-result-object v0

    invoke-static {v0}, LUv2;->R(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v1

    if-eqz v1, :cond_0

    sget-object v0, LW81;->c:LTd;

    goto :goto_0

    :cond_0
    new-instance v1, LWd;

    const/4 v2, 0x0

    invoke-direct {v1, v0, v2}, LWd;-><init>(Ljava/util/List;I)V

    move-object v0, v1

    :goto_0
    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
