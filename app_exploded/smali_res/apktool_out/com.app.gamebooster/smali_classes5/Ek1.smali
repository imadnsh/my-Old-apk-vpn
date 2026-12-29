.class public final synthetic LEk1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lte0;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:LXk1;

.field public final synthetic c:LSG;


# direct methods
.method public synthetic constructor <init>(LXk1;LSG;I)V
    .locals 0

    iput p3, p0, LEk1;->a:I

    iput-object p1, p0, LEk1;->b:LXk1;

    iput-object p2, p0, LEk1;->c:LSG;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 4

    iget v0, p0, LEk1;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LEk1;->b:LXk1;

    invoke-virtual {v0}, LXk1;->d()Z

    move-result v1

    if-eqz v1, :cond_0

    new-instance v1, LGk1;

    const/4 v2, 0x0

    invoke-direct {v1, v0, v2}, LGk1;-><init>(LXk1;LyF;)V

    const/4 v0, 0x3

    iget-object v3, p0, LEk1;->c:LSG;

    invoke-static {v3, v2, v2, v1, v0}, Lth0;->G(LSG;LHG;LVG;Lkotlin/jvm/functions/Function2;I)LzZ1;

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    return-object v0

    :pswitch_0
    iget-object v0, p0, LEk1;->b:LXk1;

    invoke-virtual {v0}, LXk1;->c()Z

    move-result v1

    if-eqz v1, :cond_1

    new-instance v1, LFk1;

    const/4 v2, 0x0

    invoke-direct {v1, v0, v2}, LFk1;-><init>(LXk1;LyF;)V

    const/4 v0, 0x3

    iget-object v3, p0, LEk1;->c:LSG;

    invoke-static {v3, v2, v2, v1, v0}, Lth0;->G(LSG;LHG;LVG;Lkotlin/jvm/functions/Function2;I)LzZ1;

    const/4 v0, 0x1

    goto :goto_1

    :cond_1
    const/4 v0, 0x0

    :goto_1
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    return-object v0

    :pswitch_1
    iget-object v0, p0, LEk1;->b:LXk1;

    invoke-virtual {v0}, LXk1;->d()Z

    move-result v1

    if-eqz v1, :cond_2

    new-instance v1, LGk1;

    const/4 v2, 0x0

    invoke-direct {v1, v0, v2}, LGk1;-><init>(LXk1;LyF;)V

    const/4 v0, 0x3

    iget-object v3, p0, LEk1;->c:LSG;

    invoke-static {v3, v2, v2, v1, v0}, Lth0;->G(LSG;LHG;LVG;Lkotlin/jvm/functions/Function2;I)LzZ1;

    const/4 v0, 0x1

    goto :goto_2

    :cond_2
    const/4 v0, 0x0

    :goto_2
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    return-object v0

    :pswitch_2
    iget-object v0, p0, LEk1;->b:LXk1;

    invoke-virtual {v0}, LXk1;->c()Z

    move-result v1

    if-eqz v1, :cond_3

    new-instance v1, LFk1;

    const/4 v2, 0x0

    invoke-direct {v1, v0, v2}, LFk1;-><init>(LXk1;LyF;)V

    const/4 v0, 0x3

    iget-object v3, p0, LEk1;->c:LSG;

    invoke-static {v3, v2, v2, v1, v0}, Lth0;->G(LSG;LHG;LVG;Lkotlin/jvm/functions/Function2;I)LzZ1;

    const/4 v0, 0x1

    goto :goto_3

    :cond_3
    const/4 v0, 0x0

    :goto_3
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
