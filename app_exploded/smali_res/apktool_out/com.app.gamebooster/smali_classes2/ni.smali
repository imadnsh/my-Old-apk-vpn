.class public final Lni;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Iterable;
.implements LwE0;


# instance fields
.field public final synthetic a:I

.field public final b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    iput p2, p0, Lni;->a:I

    iput-object p1, p0, Lni;->b:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final iterator()Ljava/util/Iterator;
    .locals 3

    iget v0, p0, Lni;->a:I

    packed-switch v0, :pswitch_data_0

    new-instance v0, Li1;

    iget-object v1, p0, Lni;->b:Ljava/lang/Object;

    check-cast v1, Lt10;

    invoke-direct {v0, v1}, Li1;-><init>(Lt10;)V

    return-object v0

    :pswitch_0
    iget-object v0, p0, Lni;->b:Ljava/lang/Object;

    check-cast v0, LpQ1;

    invoke-interface {v0}, LpQ1;->iterator()Ljava/util/Iterator;

    move-result-object v0

    return-object v0

    :pswitch_1
    new-instance v0, Li1;

    iget-object v1, p0, Lni;->b:Ljava/lang/Object;

    check-cast v1, Ljava/util/List;

    const/4 v2, 0x3

    invoke-direct {v0, v1, v2}, Li1;-><init>(Ljava/lang/Object;I)V

    return-object v0

    :pswitch_2
    new-instance v0, LFX;

    iget-object v1, p0, Lni;->b:Ljava/lang/Object;

    check-cast v1, Lte0;

    invoke-interface {v1}, Lte0;->invoke()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/util/Iterator;

    invoke-direct {v0, v1}, LFX;-><init>(Ljava/util/Iterator;)V

    return-object v0

    :pswitch_3
    iget-object v0, p0, Lni;->b:Ljava/lang/Object;

    check-cast v0, [Ljava/lang/Object;

    invoke-static {v0}, LpY0;->y([Ljava/lang/Object;)Li1;

    move-result-object v0

    return-object v0

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
