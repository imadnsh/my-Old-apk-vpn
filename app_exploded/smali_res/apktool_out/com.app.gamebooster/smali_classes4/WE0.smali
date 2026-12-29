.class public final LWE0;
.super Ljava/lang/Object;

# interfaces
.implements Lte0;


# instance fields
.field public final synthetic a:I

.field public final b:LYE0;


# direct methods
.method public synthetic constructor <init>(LYE0;I)V
    .locals 0

    iput p2, p0, LWE0;->a:I

    iput-object p1, p0, LWE0;->b:LYE0;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 8

    iget v0, p0, LWE0;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LWE0;->b:LYE0;

    invoke-virtual {v0}, LYE0;->a()Lsl1;

    move-result-object v1

    iget v2, v0, LYE0;->b:I

    iget-object v0, v0, LYE0;->a:LWD0;

    instance-of v3, v1, LhK0;

    if-eqz v3, :cond_1

    invoke-virtual {v0}, LWD0;->p()Lmt;

    move-result-object v3

    invoke-static {v3}, Lil2;->g(Lkt;)LhK0;

    move-result-object v3

    invoke-static {v3, v1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_1

    invoke-virtual {v0}, LWD0;->p()Lmt;

    move-result-object v3

    invoke-interface {v3}, Lmt;->b()I

    move-result v3

    const/4 v4, 0x2

    if-ne v3, v4, :cond_1

    invoke-virtual {v0}, LWD0;->p()Lmt;

    move-result-object v0

    invoke-interface {v0}, LlM;->f()LlM;

    move-result-object v0

    const-string v2, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor"

    invoke-static {v0, v2}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, Ldx;

    invoke-static {v0}, Lil2;->k(Ldx;)Ljava/lang/Class;

    move-result-object v0

    if-eqz v0, :cond_0

    goto/16 :goto_2

    :cond_0
    new-instance v0, LpI0;

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "Cannot determine receiver Java type of inherited declaration: "

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, LpI0;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_1
    invoke-virtual {v0}, LWD0;->m()LAt;

    move-result-object v1

    instance-of v3, v1, Lzl2;

    const-string v4, "Expected at least 1 type for compound type"

    const/4 v5, 0x0

    const/4 v6, 0x1

    if-eqz v3, :cond_5

    invoke-virtual {v0}, LWD0;->s()Z

    move-result v0

    if-eqz v0, :cond_2

    check-cast v1, Lzl2;

    add-int/2addr v2, v6

    invoke-virtual {v1, v2}, Lzl2;->d(I)LBx0;

    move-result-object v0

    invoke-virtual {v1, v5}, Lzl2;->d(I)LBx0;

    move-result-object v2

    iget v2, v2, Lzx0;->b:I

    add-int/2addr v2, v6

    iget-object v1, v1, Lzl2;->b:LAt;

    invoke-interface {v1}, LAt;->a()Ljava/util/List;

    move-result-object v1

    new-instance v3, LBx0;

    iget v7, v0, Lzx0;->a:I

    sub-int/2addr v7, v2

    iget v0, v0, Lzx0;->b:I

    sub-int/2addr v0, v2

    invoke-direct {v3, v7, v0, v6}, Lzx0;-><init>(III)V

    invoke-static {v1, v3}, Ltz;->m1(Ljava/util/List;LBx0;)Ljava/util/List;

    move-result-object v0

    goto :goto_0

    :cond_2
    check-cast v1, Lzl2;

    invoke-virtual {v1, v2}, Lzl2;->d(I)LBx0;

    move-result-object v0

    iget-object v1, v1, Lzl2;->b:LAt;

    invoke-interface {v1}, LAt;->a()Ljava/util/List;

    move-result-object v1

    invoke-static {v1, v0}, Ltz;->m1(Ljava/util/List;LBx0;)Ljava/util/List;

    move-result-object v0

    :goto_0
    check-cast v0, Ljava/util/Collection;

    new-array v1, v5, [Ljava/lang/reflect/Type;

    invoke-interface {v0, v1}, Ljava/util/Collection;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Ljava/lang/reflect/Type;

    array-length v1, v0

    invoke-static {v0, v1}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Ljava/lang/reflect/Type;

    array-length v1, v0

    if-eqz v1, :cond_4

    if-eq v1, v6, :cond_3

    new-instance v1, LXE0;

    invoke-direct {v1, v0}, LXE0;-><init>([Ljava/lang/reflect/Type;)V

    :goto_1
    move-object v0, v1

    goto :goto_2

    :cond_3
    invoke-static {v0}, Lli;->J0([Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/reflect/Type;

    goto :goto_2

    :cond_4
    new-instance v0, LqI0;

    invoke-direct {v0, v4}, Ljava/lang/Error;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_5
    instance-of v0, v1, Lyl2;

    if-eqz v0, :cond_8

    check-cast v1, Lyl2;

    iget-object v0, v1, Lyl2;->d:Ljava/util/ArrayList;

    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/Collection;

    new-array v1, v5, [Ljava/lang/Class;

    invoke-interface {v0, v1}, Ljava/util/Collection;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Ljava/lang/Class;

    array-length v1, v0

    invoke-static {v0, v1}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Ljava/lang/reflect/Type;

    array-length v1, v0

    if-eqz v1, :cond_7

    if-eq v1, v6, :cond_6

    new-instance v1, LXE0;

    invoke-direct {v1, v0}, LXE0;-><init>([Ljava/lang/reflect/Type;)V

    goto :goto_1

    :cond_6
    invoke-static {v0}, Lli;->J0([Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/reflect/Type;

    goto :goto_2

    :cond_7
    new-instance v0, LqI0;

    invoke-direct {v0, v4}, Ljava/lang/Error;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_8
    invoke-interface {v1}, LAt;->a()Ljava/util/List;

    move-result-object v0

    invoke-interface {v0, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/reflect/Type;

    :goto_2
    return-object v0

    :pswitch_0
    iget-object v0, p0, LWE0;->b:LYE0;

    invoke-virtual {v0}, LYE0;->a()Lsl1;

    move-result-object v0

    invoke-static {v0}, Lil2;->d(Lrd;)Ljava/util/List;

    move-result-object v0

    return-object v0

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
