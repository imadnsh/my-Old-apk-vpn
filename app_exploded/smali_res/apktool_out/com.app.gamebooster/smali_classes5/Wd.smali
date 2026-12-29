.class public final LWd;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LUd;


# instance fields
.field public final synthetic a:I

.field public final b:Ljava/lang/Object;


# direct methods
.method public constructor <init>(LRc0;)V
    .locals 1

    const/4 v0, 0x2

    iput v0, p0, LWd;->a:I

    const-string v0, "fqNameToMatch"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LWd;->b:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/util/List;I)V
    .locals 0

    .line 1
    iput p2, p0, LWd;->a:I

    iput-object p1, p0, LWd;->b:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>([LUd;)V
    .locals 1

    const/4 v0, 0x1

    iput v0, p0, LWd;->a:I

    .line 2
    invoke-static {p1}, Lli;->P0([Ljava/lang/Object;)Ljava/util/List;

    move-result-object p1

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, LWd;->b:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final M(LRc0;)Z
    .locals 2

    iget v0, p0, LWd;->a:I

    packed-switch v0, :pswitch_data_0

    invoke-static {p0, p1}, LeM;->T(LUd;LRc0;)Z

    move-result p1

    return p1

    :pswitch_0
    const-string v0, "fqName"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, LWd;->b:Ljava/lang/Object;

    check-cast v0, Ljava/util/List;

    check-cast v0, Ljava/lang/Iterable;

    invoke-static {v0}, Ltz;->I0(Ljava/lang/Iterable;)Loi;

    move-result-object v0

    iget-object v0, v0, Loi;->b:Ljava/lang/Object;

    check-cast v0, Ljava/lang/Iterable;

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LUd;

    invoke-interface {v1, p1}, LUd;->M(LRc0;)Z

    move-result v1

    if-eqz v1, :cond_0

    const/4 p1, 0x1

    goto :goto_0

    :cond_1
    const/4 p1, 0x0

    :goto_0
    return p1

    :pswitch_1
    invoke-static {p0, p1}, LeM;->T(LUd;LRc0;)Z

    move-result p1

    return p1

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final Q(LRc0;)LId;
    .locals 3

    iget v0, p0, LWd;->a:I

    packed-switch v0, :pswitch_data_0

    const-string v0, "fqName"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, LWd;->b:Ljava/lang/Object;

    check-cast v0, LRc0;

    invoke-virtual {p1, v0}, LRc0;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_0

    sget-object p1, Lb10;->a:Lb10;

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    return-object p1

    :pswitch_0
    const-string v0, "fqName"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, LWd;->b:Ljava/lang/Object;

    check-cast v0, Ljava/util/List;

    check-cast v0, Ljava/lang/Iterable;

    invoke-static {v0}, Ltz;->I0(Ljava/lang/Iterable;)Loi;

    move-result-object v0

    new-instance v1, LiC;

    const/4 v2, 0x0

    invoke-direct {v1, p1, v2}, LiC;-><init>(LRc0;I)V

    invoke-static {v0, v1}, LuQ1;->p0(LpQ1;Lkotlin/jvm/functions/Function1;)LU70;

    move-result-object p1

    invoke-static {p1}, LuQ1;->j0(LpQ1;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LId;

    return-object p1

    :pswitch_1
    invoke-static {p0, p1}, LeM;->D(LUd;LRc0;)LId;

    move-result-object p1

    return-object p1

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final isEmpty()Z
    .locals 3

    iget v0, p0, LWd;->a:I

    packed-switch v0, :pswitch_data_0

    const/4 v0, 0x0

    return v0

    :pswitch_0
    iget-object v0, p0, LWd;->b:Ljava/lang/Object;

    check-cast v0, Ljava/util/List;

    check-cast v0, Ljava/lang/Iterable;

    instance-of v1, v0, Ljava/util/Collection;

    const/4 v2, 0x1

    if-eqz v1, :cond_0

    move-object v1, v0

    check-cast v1, Ljava/util/Collection;

    invoke-interface {v1}, Ljava/util/Collection;->isEmpty()Z

    move-result v1

    if-eqz v1, :cond_0

    goto :goto_0

    :cond_0
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_2

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LUd;

    invoke-interface {v1}, LUd;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_1

    const/4 v2, 0x0

    :cond_2
    :goto_0
    return v2

    :pswitch_1
    iget-object v0, p0, LWd;->b:Ljava/lang/Object;

    check-cast v0, Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    return v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final iterator()Ljava/util/Iterator;
    .locals 4

    iget v0, p0, LWd;->a:I

    packed-switch v0, :pswitch_data_0

    sget-object v0, Lq00;->a:Lq00;

    return-object v0

    :pswitch_0
    iget-object v0, p0, LWd;->b:Ljava/lang/Object;

    check-cast v0, Ljava/util/List;

    check-cast v0, Ljava/lang/Iterable;

    invoke-static {v0}, Ltz;->I0(Ljava/lang/Iterable;)Loi;

    move-result-object v0

    sget-object v1, LHd;->o:LHd;

    new-instance v2, LU80;

    sget-object v3, LxQ1;->b:LxQ1;

    invoke-direct {v2, v0, v1, v3}, LU80;-><init>(LpQ1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V

    new-instance v0, LMX;

    invoke-direct {v0, v2}, LMX;-><init>(LU80;)V

    return-object v0

    :pswitch_1
    iget-object v0, p0, LWd;->b:Ljava/lang/Object;

    check-cast v0, Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    return-object v0

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public toString()Ljava/lang/String;
    .locals 1

    iget v0, p0, LWd;->a:I

    packed-switch v0, :pswitch_data_0

    invoke-super {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0

    :pswitch_0
    iget-object v0, p0, LWd;->b:Ljava/lang/Object;

    check-cast v0, Ljava/util/List;

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
