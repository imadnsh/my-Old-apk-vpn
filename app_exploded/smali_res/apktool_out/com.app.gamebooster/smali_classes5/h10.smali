.class public final Lh10;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic i:I

.field public final synthetic j:Z

.field public final synthetic k:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(ZLjava/lang/Object;I)V
    .locals 0

    iput p3, p0, Lh10;->i:I

    iput-boolean p1, p0, Lh10;->j:Z

    iput-object p2, p0, Lh10;->k:Ljava/lang/Object;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    iget v0, p0, Lh10;->i:I

    const/4 v1, 0x1

    iget-object v2, p0, Lh10;->k:Ljava/lang/Object;

    iget-boolean v3, p0, Lh10;->j:Z

    sget-object v4, LTi2;->a:LTi2;

    packed-switch v0, :pswitch_data_0

    check-cast p1, LYP1;

    if-nez v3, :cond_0

    sget-object v0, LWP1;->a:[LqF0;

    sget-object v0, LUP1;->i:LXP1;

    invoke-interface {p1, v0, v4}, LYP1;->a(LXP1;Ljava/lang/Object;)V

    :cond_0
    new-instance v0, LTV1;

    check-cast v2, LbW1;

    invoke-direct {v0, v2, v1}, LTV1;-><init>(LbW1;I)V

    sget-object v1, LWP1;->a:[LqF0;

    sget-object v1, LJP1;->i:LXP1;

    new-instance v2, Lz2;

    const/4 v3, 0x0

    invoke-direct {v2, v3, v0}, Lz2;-><init>(Ljava/lang/String;LGe0;)V

    invoke-interface {p1, v1, v2}, LYP1;->a(LXP1;Ljava/lang/Object;)V

    return-object v4

    :pswitch_0
    check-cast p1, Lvi0;

    if-nez v3, :cond_1

    check-cast v2, Lte0;

    invoke-interface {v2}, Lte0;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_1

    goto :goto_0

    :cond_1
    const/4 v1, 0x0

    :goto_0
    check-cast p1, LBI1;

    invoke-virtual {p1, v1}, LBI1;->k(Z)V

    return-object v4

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
