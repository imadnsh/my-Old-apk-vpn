.class public final synthetic Lkn;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lte0;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Lk92;


# direct methods
.method public synthetic constructor <init>(Lk92;I)V
    .locals 0

    iput p2, p0, Lkn;->a:I

    iput-object p1, p0, Lkn;->b:Lk92;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 3

    iget v0, p0, Lkn;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, Lkn;->b:Lk92;

    iget-object v1, v0, Lk92;->b:Lwd;

    iget-object v0, v0, Lk92;->a:LOl1;

    invoke-virtual {v0}, LOl1;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Le92;

    if-eqz v0, :cond_0

    iget-object v0, v0, Le92;->a:LZ82;

    if-eqz v0, :cond_0

    iget-object v0, v0, LZ82;->a:Lwd;

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    invoke-static {v1, v0}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    return-object v0

    :pswitch_0
    iget-object v0, p0, Lkn;->b:Lk92;

    if-eqz v0, :cond_1

    new-instance v1, Lkn;

    const/4 v2, 0x2

    invoke-direct {v1, v0, v2}, Lkn;-><init>(Lk92;I)V

    invoke-virtual {v1}, Lkn;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    goto :goto_1

    :cond_1
    const/4 v0, 0x0

    :goto_1
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    return-object v0

    :pswitch_1
    iget-object v0, p0, Lkn;->b:Lk92;

    if-eqz v0, :cond_2

    new-instance v1, Lkn;

    const/4 v2, 0x2

    invoke-direct {v1, v0, v2}, Lkn;-><init>(Lk92;I)V

    invoke-virtual {v1}, Lkn;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    goto :goto_2

    :cond_2
    const/4 v0, 0x0

    :goto_2
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    return-object v0

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
