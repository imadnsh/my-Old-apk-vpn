.class public final Lrz0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lhw;


# static fields
.field public static final b:Lrz0;

.field public static final c:Lrz0;


# instance fields
.field public final synthetic a:I


# direct methods
.method static synthetic constructor <clinit>()V
    .locals 2

    new-instance v0, Lrz0;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lrz0;-><init>(I)V

    sput-object v0, Lrz0;->b:Lrz0;

    new-instance v0, Lrz0;

    const/4 v1, 0x1

    invoke-direct {v0, v1}, Lrz0;-><init>(I)V

    sput-object v0, Lrz0;->c:Lrz0;

    return-void
.end method

.method public synthetic constructor <init>(I)V
    .locals 0

    iput p1, p0, Lrz0;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(LoA0;)Ljava/lang/String;
    .locals 1

    iget v0, p0, Lrz0;->a:I

    packed-switch v0, :pswitch_data_0

    invoke-static {p0, p1}, LGz0;->R(Lhw;LoA0;)Ljava/lang/String;

    move-result-object p1

    return-object p1

    :pswitch_0
    invoke-static {p0, p1}, LGz0;->R(Lhw;LoA0;)Ljava/lang/String;

    move-result-object p1

    return-object p1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final b(LoA0;)Z
    .locals 5

    iget v0, p0, Lrz0;->a:I

    packed-switch v0, :pswitch_data_0

    invoke-virtual {p1}, LYe0;->z()Ljava/util/List;

    move-result-object p1

    const-string v0, "getValueParameters(...)"

    invoke-static {p1, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p1, Ljava/lang/Iterable;

    instance-of v0, p1, Ljava/util/Collection;

    if-eqz v0, :cond_0

    move-object v0, p1

    check-cast v0, Ljava/util/Collection;

    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_0

    goto :goto_1

    :cond_0
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_2

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LMl2;

    invoke-static {v0}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-static {v0}, LIR;->a(LMl2;)Z

    move-result v1

    if-nez v1, :cond_1

    iget-object v0, v0, LMl2;->k:LtI0;

    if-nez v0, :cond_1

    goto :goto_0

    :cond_1
    const/4 p1, 0x0

    goto :goto_2

    :cond_2
    :goto_1
    const/4 p1, 0x1

    :goto_2
    return p1

    :pswitch_0
    invoke-virtual {p1}, LYe0;->z()Ljava/util/List;

    move-result-object p1

    const/4 v0, 0x1

    invoke-interface {p1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LMl2;

    sget-object v0, LQF1;->d:Lxh1;

    invoke-static {p1}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-static {p1}, LIR;->j(LlM;)Ls11;

    move-result-object v1

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v0, LFZ1;->R:Lkx;

    invoke-static {v1, v0}, Lqh2;->H(Ls11;Lkx;)Ldx;

    move-result-object v0

    if-nez v0, :cond_3

    const/4 v0, 0x0

    goto :goto_3

    :cond_3
    sget-object v1, Ldg2;->b:LhJ1;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v1, Ldg2;->c:Ldg2;

    new-instance v2, LIZ1;

    invoke-interface {v0}, Lzx;->o()Lig2;

    move-result-object v3

    invoke-interface {v3}, Lig2;->getParameters()Ljava/util/List;

    move-result-object v3

    const-string v4, "getParameters(...)"

    invoke-static {v3, v4}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v3}, Ltz;->j1(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v3

    const-string v4, "single(...)"

    invoke-static {v3, v4}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v3, LEg2;

    invoke-direct {v2, v3}, LIZ1;-><init>(LEg2;)V

    invoke-static {v2}, LUv2;->R(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v2

    invoke-static {v1, v0, v2}, Lje0;->P(Ldg2;Ldx;Ljava/util/List;)LKU1;

    move-result-object v0

    :goto_3
    const/4 v1, 0x0

    if-eqz v0, :cond_4

    check-cast p1, LQl2;

    invoke-virtual {p1}, LQl2;->getType()LtI0;

    move-result-object p1

    const-string v2, "getType(...)"

    invoke-static {p1, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {p1, v1}, LUg2;->g(LtI0;Z)Llk2;

    move-result-object p1

    sget-object v1, LvI0;->a:LL81;

    invoke-virtual {v1, v0, p1}, LL81;->b(LtI0;LtI0;)Z

    move-result v1

    :cond_4
    return v1

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final getDescription()Ljava/lang/String;
    .locals 1

    iget v0, p0, Lrz0;->a:I

    packed-switch v0, :pswitch_data_0

    const-string v0, "should not have varargs or parameters with default values"

    return-object v0

    :pswitch_0
    const-string v0, "second parameter must be of type KProperty<*> or its supertype"

    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
