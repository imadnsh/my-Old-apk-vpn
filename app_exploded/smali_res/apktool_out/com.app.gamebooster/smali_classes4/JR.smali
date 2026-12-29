.class public final LJR;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:LO3;

.field public final synthetic b:I


# direct methods
.method public constructor <init>(LO3;I)V
    .locals 0

    iput p2, p0, LJR;->b:I

    const-string p2, "delegate"

    invoke-static {p1, p2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LJR;->a:LO3;

    return-void
.end method


# virtual methods
.method public final a(LDD1;LqM;LlM;)Z
    .locals 5

    iget v0, p0, LJR;->b:I

    packed-switch v0, :pswitch_data_0

    if-eqz p3, :cond_0

    invoke-static {p1, p2, p3}, LkA0;->b(LDD1;LqM;LlM;)Z

    move-result p1

    return p1

    :cond_0
    const/4 p1, 0x3

    new-array p1, p1, [Ljava/lang/Object;

    const/4 p2, 0x0

    const/4 p3, 0x1

    const-string v0, "from"

    aput-object v0, p1, p2

    const-string p2, "kotlin/reflect/jvm/internal/impl/load/java/JavaDescriptorVisibilities$3"

    aput-object p2, p1, p3

    const/4 p2, 0x2

    const-string p3, "isVisible"

    aput-object p3, p1, p2

    const-string p2, "Argument for @NotNull parameter \'%s\' of %s.%s must not be null"

    invoke-static {p2, p1}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    new-instance p2, Ljava/lang/IllegalArgumentException;

    invoke-direct {p2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p2

    :pswitch_0
    if-eqz p3, :cond_1

    invoke-static {p1, p2, p3}, LkA0;->b(LDD1;LqM;LlM;)Z

    move-result p1

    return p1

    :cond_1
    const/4 p1, 0x3

    new-array p1, p1, [Ljava/lang/Object;

    const/4 p2, 0x0

    const/4 p3, 0x1

    const-string v0, "from"

    aput-object v0, p1, p2

    const-string p2, "kotlin/reflect/jvm/internal/impl/load/java/JavaDescriptorVisibilities$2"

    aput-object p2, p1, p3

    const/4 p2, 0x2

    const-string p3, "isVisible"

    aput-object p3, p1, p2

    const-string p2, "Argument for @NotNull parameter \'%s\' of %s.%s must not be null"

    invoke-static {p2, p1}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    new-instance p2, Ljava/lang/IllegalArgumentException;

    invoke-direct {p2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p2

    :pswitch_1
    if-eqz p3, :cond_2

    invoke-static {p2, p3}, LkA0;->c(LqM;LlM;)Z

    move-result p1

    return p1

    :cond_2
    const/4 p1, 0x3

    new-array p1, p1, [Ljava/lang/Object;

    const/4 p2, 0x0

    const/4 p3, 0x2

    const/4 v0, 0x1

    const-string v1, "from"

    aput-object v1, p1, p2

    const-string p2, "kotlin/reflect/jvm/internal/impl/load/java/JavaDescriptorVisibilities$1"

    aput-object p2, p1, v0

    const-string p2, "isVisible"

    aput-object p2, p1, p3

    const-string p2, "Argument for @NotNull parameter \'%s\' of %s.%s must not be null"

    invoke-static {p2, p1}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    new-instance p2, Ljava/lang/IllegalArgumentException;

    invoke-direct {p2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p2

    :pswitch_2
    if-eqz p3, :cond_3

    const/4 p1, 0x0

    return p1

    :cond_3
    const/4 p1, 0x3

    new-array p1, p1, [Ljava/lang/Object;

    const/4 p2, 0x0

    const/4 p3, 0x1

    const-string v0, "from"

    aput-object v0, p1, p2

    const-string p2, "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$9"

    aput-object p2, p1, p3

    const/4 p2, 0x2

    const-string p3, "isVisible"

    aput-object p3, p1, p2

    const-string p2, "Argument for @NotNull parameter \'%s\' of %s.%s must not be null"

    invoke-static {p2, p1}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    new-instance p2, Ljava/lang/IllegalArgumentException;

    invoke-direct {p2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p2

    :pswitch_3
    if-eqz p3, :cond_4

    const/4 p1, 0x0

    return p1

    :cond_4
    const/4 p1, 0x3

    new-array p1, p1, [Ljava/lang/Object;

    const/4 p2, 0x0

    const/4 p3, 0x1

    const-string v0, "from"

    aput-object v0, p1, p2

    const-string p2, "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$8"

    aput-object p2, p1, p3

    const/4 p2, 0x2

    const-string p3, "isVisible"

    aput-object p3, p1, p2

    const-string p2, "Argument for @NotNull parameter \'%s\' of %s.%s must not be null"

    invoke-static {p2, p1}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    new-instance p2, Ljava/lang/IllegalArgumentException;

    invoke-direct {p2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p2

    :pswitch_4
    if-nez p3, :cond_5

    const/4 p1, 0x3

    new-array p1, p1, [Ljava/lang/Object;

    const/4 p2, 0x0

    const/4 p3, 0x1

    const-string v0, "from"

    aput-object v0, p1, p2

    const-string p2, "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$7"

    aput-object p2, p1, p3

    const/4 p2, 0x2

    const-string p3, "isVisible"

    aput-object p3, p1, p2

    const-string p2, "Argument for @NotNull parameter \'%s\' of %s.%s must not be null"

    invoke-static {p2, p1}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    new-instance p2, Ljava/lang/IllegalArgumentException;

    invoke-direct {p2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p2

    :cond_5
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "Visibility is unknown yet"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :pswitch_5
    if-nez p3, :cond_6

    const/4 p1, 0x3

    new-array p1, p1, [Ljava/lang/Object;

    const/4 p2, 0x0

    const/4 p3, 0x1

    const-string v0, "from"

    aput-object v0, p1, p2

    const-string p2, "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$6"

    aput-object p2, p1, p3

    const/4 p2, 0x2

    const-string p3, "isVisible"

    aput-object p3, p1, p2

    const-string p2, "Argument for @NotNull parameter \'%s\' of %s.%s must not be null"

    invoke-static {p2, p1}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    new-instance p2, Ljava/lang/IllegalArgumentException;

    invoke-direct {p2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p2

    :cond_6
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "This method shouldn\'t be invoked for LOCAL visibility"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :pswitch_6
    const/4 p1, 0x1

    if-eqz p3, :cond_7

    return p1

    :cond_7
    const/4 p1, 0x3

    new-array p1, p1, [Ljava/lang/Object;

    const/4 p2, 0x0

    const/4 p3, 0x1

    const-string v0, "from"

    aput-object v0, p1, p2

    const-string p2, "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$5"

    aput-object p2, p1, p3

    const/4 p2, 0x2

    const-string p3, "isVisible"

    aput-object p3, p1, p2

    const-string p2, "Argument for @NotNull parameter \'%s\' of %s.%s must not be null"

    invoke-static {p2, p1}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    new-instance p2, Ljava/lang/IllegalArgumentException;

    invoke-direct {p2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p2

    :pswitch_7
    const/4 p1, 0x1

    if-eqz p3, :cond_9

    invoke-static {p2}, LGR;->d(LlM;)Ls11;

    move-result-object p2

    invoke-static {p3}, LGR;->d(LlM;)Ls11;

    move-result-object p3

    invoke-interface {p3, p2}, Ls11;->q(Ls11;)Z

    move-result p2

    if-nez p2, :cond_8

    const/4 p1, 0x0

    goto :goto_0

    :cond_8
    sget-object p2, LKR;->n:LG11;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    :goto_0
    return p1

    :cond_9
    const/4 p1, 0x3

    new-array p1, p1, [Ljava/lang/Object;

    const/4 p2, 0x0

    const/4 p3, 0x1

    const-string v0, "from"

    aput-object v0, p1, p2

    const-string p2, "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$4"

    aput-object p2, p1, p3

    const/4 p2, 0x2

    const-string p3, "isVisible"

    aput-object p3, p1, p2

    const-string p2, "Argument for @NotNull parameter \'%s\' of %s.%s must not be null"

    invoke-static {p2, p1}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    new-instance p2, Ljava/lang/IllegalArgumentException;

    invoke-direct {p2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p2

    :pswitch_8
    const/4 v0, 0x1

    if-eqz p3, :cond_15

    const-class v1, Ldx;

    invoke-static {p2, v1, v0}, LGR;->i(LlM;Ljava/lang/Class;Z)LlM;

    move-result-object v2

    check-cast v2, Ldx;

    const/4 v3, 0x0

    invoke-static {p3, v1, v3}, LGR;->i(LlM;Ljava/lang/Class;Z)LlM;

    move-result-object p3

    check-cast p3, Ldx;

    if-nez p3, :cond_a

    goto :goto_2

    :cond_a
    if-eqz v2, :cond_b

    invoke-static {v2}, LGR;->l(LlM;)Z

    move-result v4

    if-eqz v4, :cond_b

    invoke-static {v2, v1, v0}, LGR;->i(LlM;Ljava/lang/Class;Z)LlM;

    move-result-object v2

    check-cast v2, Ldx;

    if-eqz v2, :cond_b

    invoke-interface {p3}, Ldx;->h()LKU1;

    move-result-object v4

    invoke-interface {v2}, Ldx;->a()Ldx;

    move-result-object v2

    invoke-static {v4, v2}, LGR;->q(LtI0;LlM;)Z

    move-result v2

    if-eqz v2, :cond_b

    goto :goto_4

    :cond_b
    instance-of v2, p2, Lmt;

    if-eqz v2, :cond_c

    move-object v2, p2

    check-cast v2, Lmt;

    invoke-static {v2}, LGR;->s(Lmt;)Lmt;

    move-result-object v2

    goto :goto_1

    :cond_c
    move-object v2, p2

    :goto_1
    invoke-static {v2, v1, v0}, LGR;->i(LlM;Ljava/lang/Class;Z)LlM;

    move-result-object v1

    check-cast v1, Ldx;

    if-nez v1, :cond_d

    :goto_2
    move v0, v3

    goto :goto_4

    :cond_d
    invoke-interface {p3}, Ldx;->h()LKU1;

    move-result-object v3

    invoke-interface {v1}, Ldx;->a()Ldx;

    move-result-object v1

    invoke-static {v3, v1}, LGR;->q(LtI0;LlM;)Z

    move-result v1

    if-eqz v1, :cond_13

    sget-object v1, LKR;->m:LV81;

    if-ne p1, v1, :cond_e

    goto :goto_3

    :cond_e
    instance-of v1, v2, Lmt;

    if-nez v1, :cond_f

    goto :goto_4

    :cond_f
    instance-of v1, v2, LzE;

    if-eqz v1, :cond_10

    goto :goto_4

    :cond_10
    sget-object v1, LKR;->l:LU81;

    if-ne p1, v1, :cond_11

    goto :goto_4

    :cond_11
    sget-object v1, LKR;->k:LyV0;

    if-eq p1, v1, :cond_13

    if-nez p1, :cond_12

    goto :goto_3

    :cond_12
    invoke-interface {p1}, LDD1;->getType()LtI0;

    move-result-object v1

    invoke-static {v1, p3}, LGR;->q(LtI0;LlM;)Z

    move-result v2

    if-nez v2, :cond_14

    invoke-virtual {v1}, LtI0;->v0()Llk2;

    :cond_13
    :goto_3
    invoke-interface {p3}, LlM;->f()LlM;

    move-result-object p3

    invoke-virtual {p0, p1, p2, p3}, LJR;->a(LDD1;LqM;LlM;)Z

    move-result v0

    :cond_14
    :goto_4
    return v0

    :cond_15
    const/4 p1, 0x3

    new-array p1, p1, [Ljava/lang/Object;

    const/4 p2, 0x0

    const/4 p3, 0x2

    const/4 v0, 0x1

    const-string v1, "from"

    aput-object v1, p1, p2

    const-string p2, "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$3"

    aput-object p2, p1, v0

    const-string p2, "isVisible"

    aput-object p2, p1, p3

    const-string p2, "Argument for @NotNull parameter \'%s\' of %s.%s must not be null"

    invoke-static {p2, p1}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    new-instance p2, Ljava/lang/IllegalArgumentException;

    invoke-direct {p2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p2

    :pswitch_9
    const/4 v0, 0x1

    if-eqz p3, :cond_19

    sget-object v1, LKR;->a:LJR;

    invoke-virtual {v1, p1, p2, p3}, LJR;->a(LDD1;LqM;LlM;)Z

    move-result p3

    if-eqz p3, :cond_18

    sget-object p3, LKR;->l:LU81;

    if-ne p1, p3, :cond_16

    goto :goto_6

    :cond_16
    sget-object p3, LKR;->k:LyV0;

    if-ne p1, p3, :cond_17

    goto :goto_5

    :cond_17
    const-class p3, Ldx;

    invoke-static {p2, p3, v0}, LGR;->i(LlM;Ljava/lang/Class;Z)LlM;

    move-result-object p2

    if-eqz p2, :cond_18

    instance-of p3, p1, Lzs0;

    if-eqz p3, :cond_18

    check-cast p1, Lzs0;

    iget-object p1, p1, Lzs0;->a:Ldx;

    invoke-interface {p1}, Ldx;->a()Ldx;

    move-result-object p1

    invoke-interface {p2}, LlM;->a()LlM;

    move-result-object p2

    invoke-virtual {p1, p2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    goto :goto_6

    :cond_18
    :goto_5
    const/4 v0, 0x0

    :goto_6
    return v0

    :cond_19
    const/4 p1, 0x3

    new-array p1, p1, [Ljava/lang/Object;

    const/4 p2, 0x0

    const/4 p3, 0x1

    const-string v0, "from"

    aput-object v0, p1, p2

    const-string p2, "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$2"

    aput-object p2, p1, p3

    const/4 p2, 0x2

    const-string p3, "isVisible"

    aput-object p3, p1, p2

    const-string p2, "Argument for @NotNull parameter \'%s\' of %s.%s must not be null"

    invoke-static {p2, p1}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    new-instance p2, Ljava/lang/IllegalArgumentException;

    invoke-direct {p2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p2

    :pswitch_a
    if-eqz p3, :cond_22

    invoke-static {p2}, LGR;->r(LlM;)Z

    move-result p1

    if-eqz p1, :cond_1a

    invoke-static {p3}, LGR;->f(LlM;)LyV0;

    move-result-object p1

    sget-object v0, LyV0;->y:LyV0;

    if-eq p1, v0, :cond_1a

    invoke-static {p2, p3}, LKR;->d(LqM;LlM;)Z

    move-result p1

    goto :goto_a

    :cond_1a
    instance-of p1, p2, LzE;

    if-eqz p1, :cond_1b

    move-object p1, p2

    check-cast p1, LzE;

    invoke-interface {p1}, LzE;->f()LAx;

    :cond_1b
    if-eqz p2, :cond_1d

    invoke-interface {p2}, LlM;->f()LlM;

    move-result-object p2

    instance-of p1, p2, Ldx;

    if-eqz p1, :cond_1c

    invoke-static {p2}, LGR;->l(LlM;)Z

    move-result p1

    if-eqz p1, :cond_1d

    :cond_1c
    instance-of p1, p2, LUj1;

    if-eqz p1, :cond_1b

    :cond_1d
    if-nez p2, :cond_1e

    goto :goto_9

    :cond_1e
    :goto_7
    if-eqz p3, :cond_21

    if-ne p2, p3, :cond_1f

    goto :goto_8

    :cond_1f
    instance-of p1, p3, LUj1;

    if-eqz p1, :cond_20

    instance-of p1, p2, LUj1;

    if-eqz p1, :cond_21

    move-object p1, p2

    check-cast p1, LUj1;

    check-cast p1, LVj1;

    iget-object p1, p1, LVj1;->f:LRc0;

    move-object v0, p3

    check-cast v0, LUj1;

    check-cast v0, LVj1;

    iget-object v0, v0, LVj1;->f:LRc0;

    invoke-virtual {p1, v0}, LRc0;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_21

    invoke-static {p3}, LGR;->d(LlM;)Ls11;

    move-result-object p1

    invoke-static {p2}, LGR;->d(LlM;)Ls11;

    move-result-object p2

    invoke-virtual {p1, p2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_21

    :goto_8
    const/4 p1, 0x1

    goto :goto_a

    :cond_20
    invoke-interface {p3}, LlM;->f()LlM;

    move-result-object p3

    goto :goto_7

    :cond_21
    :goto_9
    const/4 p1, 0x0

    :goto_a
    return p1

    :cond_22
    const/4 p1, 0x3

    new-array p1, p1, [Ljava/lang/Object;

    const/4 p2, 0x0

    const/4 p3, 0x2

    const/4 v0, 0x1

    const-string v1, "from"

    aput-object v1, p1, p2

    const-string p2, "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$1"

    aput-object p2, p1, v0

    const-string p2, "isVisible"

    aput-object p2, p1, p3

    const-string p2, "Argument for @NotNull parameter \'%s\' of %s.%s must not be null"

    invoke-static {p2, p1}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    new-instance p2, Ljava/lang/IllegalArgumentException;

    invoke-direct {p2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p2

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final toString()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, LJR;->a:LO3;

    invoke-virtual {v0}, LO3;->d()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
