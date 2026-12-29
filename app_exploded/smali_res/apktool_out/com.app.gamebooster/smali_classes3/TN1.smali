.class public final synthetic LTN1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lte0;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:LcO1;


# direct methods
.method public synthetic constructor <init>(LcO1;I)V
    .locals 0

    iput p2, p0, LTN1;->a:I

    iput-object p1, p0, LTN1;->b:LcO1;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 5

    iget v0, p0, LTN1;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LTN1;->b:LcO1;

    iget-object v0, v0, LcO1;->B:Ljb0;

    move-object v1, v0

    check-cast v1, Lg11;

    invoke-virtual {v1}, Lg11;->getNode()Lg11;

    move-result-object v1

    invoke-virtual {v1}, Lg11;->isAttached()Z

    move-result v1

    const/4 v2, 0x0

    if-nez v1, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {v0}, Ljb0;->w0()Leb0;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    move-result v3

    if-eqz v3, :cond_2

    const/4 v4, 0x1

    if-eq v3, v4, :cond_2

    const/4 v4, 0x2

    if-eq v3, v4, :cond_2

    const/4 v0, 0x3

    if-ne v3, v0, :cond_1

    goto :goto_0

    :cond_1
    new-instance v0, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {v0}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw v0

    :cond_2
    invoke-virtual {v1}, Leb0;->a()Z

    move-result v1

    if-eqz v1, :cond_3

    invoke-virtual {v0, v2}, Ljb0;->u0(LYI0;)LiE1;

    move-result-object v2

    goto :goto_0

    :cond_3
    invoke-static {v0}, LIK1;->t0(LJQ;)LJj1;

    move-result-object v1

    invoke-interface {v1}, LJj1;->getFocusOwner()LTa0;

    move-result-object v1

    check-cast v1, LVa0;

    invoke-virtual {v1}, LVa0;->f()Ljb0;

    move-result-object v1

    if-eqz v1, :cond_4

    invoke-static {v0}, LIK1;->r0(LJQ;)Lk91;

    move-result-object v0

    invoke-virtual {v1, v0}, Ljb0;->u0(LYI0;)LiE1;

    move-result-object v2

    :cond_4
    :goto_0
    return-object v2

    :pswitch_0
    iget-object v0, p0, LTN1;->b:LcO1;

    invoke-virtual {v0}, Lg11;->isAttached()Z

    move-result v0

    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
