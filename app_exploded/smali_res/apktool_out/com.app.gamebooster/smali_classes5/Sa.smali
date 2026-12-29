.class public final synthetic LSa;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lte0;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:LYa;

.field public final synthetic c:Lc72;


# direct methods
.method public synthetic constructor <init>(LYa;Lc72;I)V
    .locals 0

    iput p3, p0, LSa;->a:I

    iput-object p1, p0, LSa;->b:LYa;

    iput-object p2, p0, LSa;->c:Lc72;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 6

    iget v0, p0, LSa;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LSa;->b:LYa;

    iget-object v0, v0, LYa;->c:Lte0;

    invoke-interface {v0}, Lte0;->invoke()Ljava/lang/Object;

    move-result-object v0

    move-object v1, v0

    check-cast v1, LYI0;

    invoke-interface {v1}, LYI0;->k()Z

    move-result v1

    if-eqz v1, :cond_0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    check-cast v0, LYI0;

    if-nez v0, :cond_1

    sget-object v0, LiE1;->e:LiE1;

    goto :goto_1

    :cond_1
    iget-object v1, p0, LSa;->c:Lc72;

    invoke-interface {v1, v0}, Lc72;->M(LYI0;)LiE1;

    move-result-object v1

    const-wide/16 v2, 0x0

    invoke-interface {v0, v2, v3}, LYI0;->W(J)J

    move-result-wide v2

    invoke-virtual {v1, v2, v3}, LiE1;->i(J)LiE1;

    move-result-object v0

    :goto_1
    return-object v0

    :pswitch_0
    iget-object v0, p0, LSa;->b:LYa;

    iget-object v1, v0, LYa;->g:LTa;

    new-instance v2, LSa;

    const/4 v3, 0x2

    iget-object v4, p0, LSa;->c:Lc72;

    invoke-direct {v2, v0, v4, v3}, LSa;-><init>(LYa;Lc72;I)V

    new-instance v3, LYE1;

    invoke-direct {v3}, Ljava/lang/Object;-><init>()V

    iget-object v0, v0, LYa;->e:LnX1;

    new-instance v4, LV9;

    const/4 v5, 0x1

    invoke-direct {v4, v5, v3, v2}, LV9;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    const-string v2, "positioner"

    invoke-virtual {v0, v2, v1, v4}, LnX1;->c(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Lte0;)V

    iget-object v0, v3, LYE1;->a:Ljava/lang/Object;

    if-eqz v0, :cond_2

    check-cast v0, LiE1;

    return-object v0

    :cond_2
    const-string v0, "result"

    invoke-static {v0}, Lbz0;->d0(Ljava/lang/String;)V

    const/4 v0, 0x0

    throw v0

    :pswitch_1
    iget-object v0, p0, LSa;->b:LYa;

    iget-object v1, v0, LYa;->f:LTa;

    new-instance v2, LV7;

    const/16 v3, 0x10

    iget-object v4, p0, LSa;->c:Lc72;

    invoke-direct {v2, v4, v3}, LV7;-><init>(Ljava/lang/Object;I)V

    new-instance v3, LYE1;

    invoke-direct {v3}, Ljava/lang/Object;-><init>()V

    iget-object v0, v0, LYa;->e:LnX1;

    new-instance v4, LV9;

    const/4 v5, 0x1

    invoke-direct {v4, v5, v3, v2}, LV9;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    const-string v2, "dataBuilder"

    invoke-virtual {v0, v2, v1, v4}, LnX1;->c(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Lte0;)V

    iget-object v0, v3, LYE1;->a:Ljava/lang/Object;

    if-eqz v0, :cond_3

    check-cast v0, Lb72;

    return-object v0

    :cond_3
    const-string v0, "result"

    invoke-static {v0}, Lbz0;->d0(Ljava/lang/String;)V

    const/4 v0, 0x0

    throw v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
