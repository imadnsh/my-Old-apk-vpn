.class public final Lcom/google/protobuf/d;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Ldz;

.field public b:I

.field public c:I

.field public d:I


# direct methods
.method public constructor <init>(Ldz;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    iput v0, p0, Lcom/google/protobuf/d;->d:I

    const-string v0, "input"

    invoke-static {p1, v0}, Lny0;->a(Ljava/lang/Object;Ljava/lang/String;)V

    iput-object p1, p0, Lcom/google/protobuf/d;->a:Ldz;

    iput-object p0, p1, Ldz;->b:Lcom/google/protobuf/d;

    return-void
.end method

.method public static y(I)V
    .locals 0

    and-int/lit8 p0, p0, 0x3

    if-nez p0, :cond_0

    return-void

    :cond_0
    invoke-static {}, Lcom/google/protobuf/InvalidProtocolBufferException;->f()Lcom/google/protobuf/InvalidProtocolBufferException;

    move-result-object p0

    throw p0
.end method

.method public static z(I)V
    .locals 0

    and-int/lit8 p0, p0, 0x7

    if-nez p0, :cond_0

    return-void

    :cond_0
    invoke-static {}, Lcom/google/protobuf/InvalidProtocolBufferException;->f()Lcom/google/protobuf/InvalidProtocolBufferException;

    move-result-object p0

    throw p0
.end method


# virtual methods
.method public final a()I
    .locals 2

    iget v0, p0, Lcom/google/protobuf/d;->d:I

    if-eqz v0, :cond_0

    iput v0, p0, Lcom/google/protobuf/d;->b:I

    const/4 v0, 0x0

    iput v0, p0, Lcom/google/protobuf/d;->d:I

    goto :goto_0

    :cond_0
    iget-object v0, p0, Lcom/google/protobuf/d;->a:Ldz;

    invoke-virtual {v0}, Ldz;->z()I

    move-result v0

    iput v0, p0, Lcom/google/protobuf/d;->b:I

    :goto_0
    iget v0, p0, Lcom/google/protobuf/d;->b:I

    if-eqz v0, :cond_2

    iget v1, p0, Lcom/google/protobuf/d;->c:I

    if-ne v0, v1, :cond_1

    goto :goto_1

    :cond_1
    ushr-int/lit8 v0, v0, 0x3

    return v0

    :cond_2
    :goto_1
    const v0, 0x7fffffff

    return v0
.end method

.method public final b(Ljava/lang/Object;LoM1;LW40;)V
    .locals 2

    iget v0, p0, Lcom/google/protobuf/d;->c:I

    iget v1, p0, Lcom/google/protobuf/d;->b:I

    ushr-int/lit8 v1, v1, 0x3

    shl-int/lit8 v1, v1, 0x3

    or-int/lit8 v1, v1, 0x4

    iput v1, p0, Lcom/google/protobuf/d;->c:I

    :try_start_0
    invoke-interface {p2, p1, p0, p3}, LoM1;->f(Ljava/lang/Object;Lcom/google/protobuf/d;LW40;)V

    iget p1, p0, Lcom/google/protobuf/d;->b:I

    iget p2, p0, Lcom/google/protobuf/d;->c:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-ne p1, p2, :cond_0

    iput v0, p0, Lcom/google/protobuf/d;->c:I

    return-void

    :cond_0
    :try_start_1
    invoke-static {}, Lcom/google/protobuf/InvalidProtocolBufferException;->f()Lcom/google/protobuf/InvalidProtocolBufferException;

    move-result-object p1

    throw p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :catchall_0
    move-exception p1

    iput v0, p0, Lcom/google/protobuf/d;->c:I

    throw p1
.end method

.method public final c(Ljava/lang/Object;LoM1;LW40;)V
    .locals 4

    iget-object v0, p0, Lcom/google/protobuf/d;->a:Ldz;

    invoke-virtual {v0}, Ldz;->A()I

    move-result v1

    iget v2, v0, Ldz;->a:I

    const/16 v3, 0x64

    if-ge v2, v3, :cond_0

    invoke-virtual {v0, v1}, Ldz;->i(I)I

    move-result v1

    iget v2, v0, Ldz;->a:I

    add-int/lit8 v2, v2, 0x1

    iput v2, v0, Ldz;->a:I

    invoke-interface {p2, p1, p0, p3}, LoM1;->f(Ljava/lang/Object;Lcom/google/protobuf/d;LW40;)V

    const/4 p1, 0x0

    invoke-virtual {v0, p1}, Ldz;->a(I)V

    iget p1, v0, Ldz;->a:I

    add-int/lit8 p1, p1, -0x1

    iput p1, v0, Ldz;->a:I

    invoke-virtual {v0, v1}, Ldz;->h(I)V

    return-void

    :cond_0
    new-instance p1, Lcom/google/protobuf/InvalidProtocolBufferException;

    const-string p2, "Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit."

    invoke-direct {p1, p2}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public final d(Ljava/util/List;)V
    .locals 3

    instance-of v0, p1, Lpp;

    const/4 v1, 0x2

    iget-object v2, p0, Lcom/google/protobuf/d;->a:Ldz;

    if-eqz v0, :cond_4

    move-object v0, p1

    check-cast v0, Lpp;

    iget p1, p0, Lcom/google/protobuf/d;->b:I

    and-int/lit8 p1, p1, 0x7

    if-eqz p1, :cond_2

    if-ne p1, v1, :cond_1

    invoke-virtual {v2}, Ldz;->A()I

    move-result p1

    invoke-virtual {v2}, Ldz;->d()I

    move-result v1

    add-int/2addr v1, p1

    :cond_0
    invoke-virtual {v2}, Ldz;->j()Z

    move-result p1

    invoke-virtual {v0, p1}, Lpp;->b(Z)V

    invoke-virtual {v2}, Ldz;->d()I

    move-result p1

    if-lt p1, v1, :cond_0

    invoke-virtual {p0, v1}, Lcom/google/protobuf/d;->v(I)V

    return-void

    :cond_1
    invoke-static {}, Lcom/google/protobuf/InvalidProtocolBufferException;->c()Lcom/google/protobuf/InvalidProtocolBufferException$InvalidWireTypeException;

    move-result-object p1

    throw p1

    :cond_2
    invoke-virtual {v2}, Ldz;->j()Z

    move-result p1

    invoke-virtual {v0, p1}, Lpp;->b(Z)V

    invoke-virtual {v2}, Ldz;->e()Z

    move-result p1

    if-eqz p1, :cond_3

    goto :goto_0

    :cond_3
    invoke-virtual {v2}, Ldz;->z()I

    move-result p1

    iget v1, p0, Lcom/google/protobuf/d;->b:I

    if-eq p1, v1, :cond_2

    iput p1, p0, Lcom/google/protobuf/d;->d:I

    return-void

    :cond_4
    iget v0, p0, Lcom/google/protobuf/d;->b:I

    and-int/lit8 v0, v0, 0x7

    if-eqz v0, :cond_7

    if-ne v0, v1, :cond_6

    invoke-virtual {v2}, Ldz;->A()I

    move-result v0

    invoke-virtual {v2}, Ldz;->d()I

    move-result v1

    add-int/2addr v1, v0

    :cond_5
    invoke-virtual {v2}, Ldz;->j()Z

    move-result v0

    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    invoke-virtual {v2}, Ldz;->d()I

    move-result v0

    if-lt v0, v1, :cond_5

    invoke-virtual {p0, v1}, Lcom/google/protobuf/d;->v(I)V

    return-void

    :cond_6
    invoke-static {}, Lcom/google/protobuf/InvalidProtocolBufferException;->c()Lcom/google/protobuf/InvalidProtocolBufferException$InvalidWireTypeException;

    move-result-object p1

    throw p1

    :cond_7
    invoke-virtual {v2}, Ldz;->j()Z

    move-result v0

    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    invoke-virtual {v2}, Ldz;->e()Z

    move-result v0

    if-eqz v0, :cond_8

    :goto_0
    return-void

    :cond_8
    invoke-virtual {v2}, Ldz;->z()I

    move-result v0

    iget v1, p0, Lcom/google/protobuf/d;->b:I

    if-eq v0, v1, :cond_7

    iput v0, p0, Lcom/google/protobuf/d;->d:I

    return-void
.end method

.method public final e()Lus;
    .locals 1

    const/4 v0, 0x2

    invoke-virtual {p0, v0}, Lcom/google/protobuf/d;->w(I)V

    iget-object v0, p0, Lcom/google/protobuf/d;->a:Ldz;

    invoke-virtual {v0}, Ldz;->k()Lrs;

    move-result-object v0

    return-object v0
.end method

.method public final f(Ljava/util/List;)V
    .locals 2

    iget v0, p0, Lcom/google/protobuf/d;->b:I

    and-int/lit8 v0, v0, 0x7

    const/4 v1, 0x2

    if-ne v0, v1, :cond_2

    :cond_0
    invoke-virtual {p0}, Lcom/google/protobuf/d;->e()Lus;

    move-result-object v0

    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    iget-object v0, p0, Lcom/google/protobuf/d;->a:Ldz;

    invoke-virtual {v0}, Ldz;->e()Z

    move-result v1

    if-eqz v1, :cond_1

    return-void

    :cond_1
    invoke-virtual {v0}, Ldz;->z()I

    move-result v0

    iget v1, p0, Lcom/google/protobuf/d;->b:I

    if-eq v0, v1, :cond_0

    iput v0, p0, Lcom/google/protobuf/d;->d:I

    return-void

    :cond_2
    invoke-static {}, Lcom/google/protobuf/InvalidProtocolBufferException;->c()Lcom/google/protobuf/InvalidProtocolBufferException$InvalidWireTypeException;

    move-result-object p1

    throw p1
.end method

.method public final g(Ljava/util/List;)V
    .locals 6

    instance-of v0, p1, LsV;

    const/4 v1, 0x2

    const/4 v2, 0x1

    iget-object v3, p0, Lcom/google/protobuf/d;->a:Ldz;

    if-eqz v0, :cond_4

    move-object v0, p1

    check-cast v0, LsV;

    iget p1, p0, Lcom/google/protobuf/d;->b:I

    and-int/lit8 p1, p1, 0x7

    if-eq p1, v2, :cond_2

    if-ne p1, v1, :cond_1

    invoke-virtual {v3}, Ldz;->A()I

    move-result p1

    invoke-static {p1}, Lcom/google/protobuf/d;->z(I)V

    invoke-virtual {v3}, Ldz;->d()I

    move-result v1

    add-int/2addr v1, p1

    :cond_0
    invoke-virtual {v3}, Ldz;->l()D

    move-result-wide v4

    invoke-virtual {v0, v4, v5}, LsV;->b(D)V

    invoke-virtual {v3}, Ldz;->d()I

    move-result p1

    if-lt p1, v1, :cond_0

    goto :goto_0

    :cond_1
    invoke-static {}, Lcom/google/protobuf/InvalidProtocolBufferException;->c()Lcom/google/protobuf/InvalidProtocolBufferException$InvalidWireTypeException;

    move-result-object p1

    throw p1

    :cond_2
    invoke-virtual {v3}, Ldz;->l()D

    move-result-wide v1

    invoke-virtual {v0, v1, v2}, LsV;->b(D)V

    invoke-virtual {v3}, Ldz;->e()Z

    move-result p1

    if-eqz p1, :cond_3

    goto :goto_0

    :cond_3
    invoke-virtual {v3}, Ldz;->z()I

    move-result p1

    iget v1, p0, Lcom/google/protobuf/d;->b:I

    if-eq p1, v1, :cond_2

    iput p1, p0, Lcom/google/protobuf/d;->d:I

    return-void

    :cond_4
    iget v0, p0, Lcom/google/protobuf/d;->b:I

    and-int/lit8 v0, v0, 0x7

    if-eq v0, v2, :cond_7

    if-ne v0, v1, :cond_6

    invoke-virtual {v3}, Ldz;->A()I

    move-result v0

    invoke-static {v0}, Lcom/google/protobuf/d;->z(I)V

    invoke-virtual {v3}, Ldz;->d()I

    move-result v1

    add-int/2addr v1, v0

    :cond_5
    invoke-virtual {v3}, Ldz;->l()D

    move-result-wide v4

    invoke-static {v4, v5}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v0

    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    invoke-virtual {v3}, Ldz;->d()I

    move-result v0

    if-lt v0, v1, :cond_5

    goto :goto_0

    :cond_6
    invoke-static {}, Lcom/google/protobuf/InvalidProtocolBufferException;->c()Lcom/google/protobuf/InvalidProtocolBufferException$InvalidWireTypeException;

    move-result-object p1

    throw p1

    :cond_7
    invoke-virtual {v3}, Ldz;->l()D

    move-result-wide v0

    invoke-static {v0, v1}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v0

    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    invoke-virtual {v3}, Ldz;->e()Z

    move-result v0

    if-eqz v0, :cond_8

    :goto_0
    return-void

    :cond_8
    invoke-virtual {v3}, Ldz;->z()I

    move-result v0

    iget v1, p0, Lcom/google/protobuf/d;->b:I

    if-eq v0, v1, :cond_7

    iput v0, p0, Lcom/google/protobuf/d;->d:I

    return-void
.end method

.method public final h(Ljava/util/List;)V
    .locals 3

    instance-of v0, p1, Lpx0;

    const/4 v1, 0x2

    iget-object v2, p0, Lcom/google/protobuf/d;->a:Ldz;

    if-eqz v0, :cond_4

    move-object v0, p1

    check-cast v0, Lpx0;

    iget p1, p0, Lcom/google/protobuf/d;->b:I

    and-int/lit8 p1, p1, 0x7

    if-eqz p1, :cond_2

    if-ne p1, v1, :cond_1

    invoke-virtual {v2}, Ldz;->A()I

    move-result p1

    invoke-virtual {v2}, Ldz;->d()I

    move-result v1

    add-int/2addr v1, p1

    :cond_0
    invoke-virtual {v2}, Ldz;->m()I

    move-result p1

    invoke-virtual {v0, p1}, Lpx0;->b(I)V

    invoke-virtual {v2}, Ldz;->d()I

    move-result p1

    if-lt p1, v1, :cond_0

    invoke-virtual {p0, v1}, Lcom/google/protobuf/d;->v(I)V

    return-void

    :cond_1
    invoke-static {}, Lcom/google/protobuf/InvalidProtocolBufferException;->c()Lcom/google/protobuf/InvalidProtocolBufferException$InvalidWireTypeException;

    move-result-object p1

    throw p1

    :cond_2
    invoke-virtual {v2}, Ldz;->m()I

    move-result p1

    invoke-virtual {v0, p1}, Lpx0;->b(I)V

    invoke-virtual {v2}, Ldz;->e()Z

    move-result p1

    if-eqz p1, :cond_3

    goto :goto_0

    :cond_3
    invoke-virtual {v2}, Ldz;->z()I

    move-result p1

    iget v1, p0, Lcom/google/protobuf/d;->b:I

    if-eq p1, v1, :cond_2

    iput p1, p0, Lcom/google/protobuf/d;->d:I

    return-void

    :cond_4
    iget v0, p0, Lcom/google/protobuf/d;->b:I

    and-int/lit8 v0, v0, 0x7

    if-eqz v0, :cond_7

    if-ne v0, v1, :cond_6

    invoke-virtual {v2}, Ldz;->A()I

    move-result v0

    invoke-virtual {v2}, Ldz;->d()I

    move-result v1

    add-int/2addr v1, v0

    :cond_5
    invoke-virtual {v2}, Ldz;->m()I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    invoke-virtual {v2}, Ldz;->d()I

    move-result v0

    if-lt v0, v1, :cond_5

    invoke-virtual {p0, v1}, Lcom/google/protobuf/d;->v(I)V

    return-void

    :cond_6
    invoke-static {}, Lcom/google/protobuf/InvalidProtocolBufferException;->c()Lcom/google/protobuf/InvalidProtocolBufferException$InvalidWireTypeException;

    move-result-object p1

    throw p1

    :cond_7
    invoke-virtual {v2}, Ldz;->m()I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    invoke-virtual {v2}, Ldz;->e()Z

    move-result v0

    if-eqz v0, :cond_8

    :goto_0
    return-void

    :cond_8
    invoke-virtual {v2}, Ldz;->z()I

    move-result v0

    iget v1, p0, Lcom/google/protobuf/d;->b:I

    if-eq v0, v1, :cond_7

    iput v0, p0, Lcom/google/protobuf/d;->d:I

    return-void
.end method

.method public final i(LAu2;Ljava/lang/Class;LW40;)Ljava/lang/Object;
    .locals 5

    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    move-result p1

    const/4 v0, 0x2

    const/4 v1, 0x5

    const/4 v2, 0x1

    const/4 v3, 0x0

    iget-object v4, p0, Lcom/google/protobuf/d;->a:Ldz;

    packed-switch p1, :pswitch_data_0

    :pswitch_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "unsupported field type."

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    :pswitch_1
    invoke-virtual {p0, v3}, Lcom/google/protobuf/d;->w(I)V

    invoke-virtual {v4}, Ldz;->w()J

    move-result-wide p1

    invoke-static {p1, p2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object p1

    return-object p1

    :pswitch_2
    invoke-virtual {p0, v3}, Lcom/google/protobuf/d;->w(I)V

    invoke-virtual {v4}, Ldz;->v()I

    move-result p1

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    return-object p1

    :pswitch_3
    invoke-virtual {p0, v2}, Lcom/google/protobuf/d;->w(I)V

    invoke-virtual {v4}, Ldz;->u()J

    move-result-wide p1

    invoke-static {p1, p2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object p1

    return-object p1

    :pswitch_4
    invoke-virtual {p0, v1}, Lcom/google/protobuf/d;->w(I)V

    invoke-virtual {v4}, Ldz;->t()I

    move-result p1

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    return-object p1

    :pswitch_5
    invoke-virtual {p0, v3}, Lcom/google/protobuf/d;->w(I)V

    invoke-virtual {v4}, Ldz;->m()I

    move-result p1

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    return-object p1

    :pswitch_6
    invoke-virtual {p0, v3}, Lcom/google/protobuf/d;->w(I)V

    invoke-virtual {v4}, Ldz;->A()I

    move-result p1

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    return-object p1

    :pswitch_7
    invoke-virtual {p0}, Lcom/google/protobuf/d;->e()Lus;

    move-result-object p1

    return-object p1

    :pswitch_8
    invoke-virtual {p0, v0}, Lcom/google/protobuf/d;->w(I)V

    sget-object p1, LYu1;->c:LYu1;

    invoke-virtual {p1, p2}, LYu1;->a(Ljava/lang/Class;)LoM1;

    move-result-object p1

    invoke-interface {p1}, LoM1;->a()Ljava/lang/Object;

    move-result-object p2

    invoke-virtual {p0, p2, p1, p3}, Lcom/google/protobuf/d;->c(Ljava/lang/Object;LoM1;LW40;)V

    invoke-interface {p1, p2}, LoM1;->c(Ljava/lang/Object;)V

    return-object p2

    :pswitch_9
    invoke-virtual {p0, v0}, Lcom/google/protobuf/d;->w(I)V

    invoke-virtual {v4}, Ldz;->y()Ljava/lang/String;

    move-result-object p1

    return-object p1

    :pswitch_a
    invoke-virtual {p0, v3}, Lcom/google/protobuf/d;->w(I)V

    invoke-virtual {v4}, Ldz;->j()Z

    move-result p1

    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    return-object p1

    :pswitch_b
    invoke-virtual {p0, v1}, Lcom/google/protobuf/d;->w(I)V

    invoke-virtual {v4}, Ldz;->n()I

    move-result p1

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    return-object p1

    :pswitch_c
    invoke-virtual {p0, v2}, Lcom/google/protobuf/d;->w(I)V

    invoke-virtual {v4}, Ldz;->o()J

    move-result-wide p1

    invoke-static {p1, p2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object p1

    return-object p1

    :pswitch_d
    invoke-virtual {p0, v3}, Lcom/google/protobuf/d;->w(I)V

    invoke-virtual {v4}, Ldz;->q()I

    move-result p1

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    return-object p1

    :pswitch_e
    invoke-virtual {p0, v3}, Lcom/google/protobuf/d;->w(I)V

    invoke-virtual {v4}, Ldz;->B()J

    move-result-wide p1

    invoke-static {p1, p2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object p1

    return-object p1

    :pswitch_f
    invoke-virtual {p0, v3}, Lcom/google/protobuf/d;->w(I)V

    invoke-virtual {v4}, Ldz;->r()J

    move-result-wide p1

    invoke-static {p1, p2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object p1

    return-object p1

    :pswitch_10
    invoke-virtual {p0, v1}, Lcom/google/protobuf/d;->w(I)V

    invoke-virtual {v4}, Ldz;->p()F

    move-result p1

    invoke-static {p1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object p1

    return-object p1

    :pswitch_11
    invoke-virtual {p0, v2}, Lcom/google/protobuf/d;->w(I)V

    invoke-virtual {v4}, Ldz;->l()D

    move-result-wide p1

    invoke-static {p1, p2}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object p1

    return-object p1

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_0
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
    .end packed-switch
.end method

.method public final j(Ljava/util/List;)V
    .locals 5

    instance-of v0, p1, Lpx0;

    const/4 v1, 0x5

    const/4 v2, 0x2

    iget-object v3, p0, Lcom/google/protobuf/d;->a:Ldz;

    if-eqz v0, :cond_5

    move-object v0, p1

    check-cast v0, Lpx0;

    iget p1, p0, Lcom/google/protobuf/d;->b:I

    and-int/lit8 p1, p1, 0x7

    if-eq p1, v2, :cond_3

    if-ne p1, v1, :cond_2

    :cond_0
    invoke-virtual {v3}, Ldz;->n()I

    move-result p1

    invoke-virtual {v0, p1}, Lpx0;->b(I)V

    invoke-virtual {v3}, Ldz;->e()Z

    move-result p1

    if-eqz p1, :cond_1

    goto/16 :goto_0

    :cond_1
    invoke-virtual {v3}, Ldz;->z()I

    move-result p1

    iget v1, p0, Lcom/google/protobuf/d;->b:I

    if-eq p1, v1, :cond_0

    iput p1, p0, Lcom/google/protobuf/d;->d:I

    return-void

    :cond_2
    invoke-static {}, Lcom/google/protobuf/InvalidProtocolBufferException;->c()Lcom/google/protobuf/InvalidProtocolBufferException$InvalidWireTypeException;

    move-result-object p1

    throw p1

    :cond_3
    invoke-virtual {v3}, Ldz;->A()I

    move-result p1

    invoke-static {p1}, Lcom/google/protobuf/d;->y(I)V

    invoke-virtual {v3}, Ldz;->d()I

    move-result v1

    add-int v4, v1, p1

    :cond_4
    invoke-virtual {v3}, Ldz;->n()I

    move-result p1

    invoke-virtual {v0, p1}, Lpx0;->b(I)V

    invoke-virtual {v3}, Ldz;->d()I

    move-result p1

    if-lt p1, v4, :cond_4

    goto :goto_0

    :cond_5
    iget v0, p0, Lcom/google/protobuf/d;->b:I

    and-int/lit8 v0, v0, 0x7

    if-eq v0, v2, :cond_9

    if-ne v0, v1, :cond_8

    :cond_6
    invoke-virtual {v3}, Ldz;->n()I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    invoke-virtual {v3}, Ldz;->e()Z

    move-result v0

    if-eqz v0, :cond_7

    goto :goto_0

    :cond_7
    invoke-virtual {v3}, Ldz;->z()I

    move-result v0

    iget v1, p0, Lcom/google/protobuf/d;->b:I

    if-eq v0, v1, :cond_6

    iput v0, p0, Lcom/google/protobuf/d;->d:I

    return-void

    :cond_8
    invoke-static {}, Lcom/google/protobuf/InvalidProtocolBufferException;->c()Lcom/google/protobuf/InvalidProtocolBufferException$InvalidWireTypeException;

    move-result-object p1

    throw p1

    :cond_9
    invoke-virtual {v3}, Ldz;->A()I

    move-result v0

    invoke-static {v0}, Lcom/google/protobuf/d;->y(I)V

    invoke-virtual {v3}, Ldz;->d()I

    move-result v1

    add-int/2addr v1, v0

    :cond_a
    invoke-virtual {v3}, Ldz;->n()I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    invoke-virtual {v3}, Ldz;->d()I

    move-result v0

    if-lt v0, v1, :cond_a

    :goto_0
    return-void
.end method

.method public final k(Ljava/util/List;)V
    .locals 6

    instance-of v0, p1, LwT0;

    const/4 v1, 0x2

    const/4 v2, 0x1

    iget-object v3, p0, Lcom/google/protobuf/d;->a:Ldz;

    if-eqz v0, :cond_4

    move-object v0, p1

    check-cast v0, LwT0;

    iget p1, p0, Lcom/google/protobuf/d;->b:I

    and-int/lit8 p1, p1, 0x7

    if-eq p1, v2, :cond_2

    if-ne p1, v1, :cond_1

    invoke-virtual {v3}, Ldz;->A()I

    move-result p1

    invoke-static {p1}, Lcom/google/protobuf/d;->z(I)V

    invoke-virtual {v3}, Ldz;->d()I

    move-result v1

    add-int/2addr v1, p1

    :cond_0
    invoke-virtual {v3}, Ldz;->o()J

    move-result-wide v4

    invoke-virtual {v0, v4, v5}, LwT0;->b(J)V

    invoke-virtual {v3}, Ldz;->d()I

    move-result p1

    if-lt p1, v1, :cond_0

    goto :goto_0

    :cond_1
    invoke-static {}, Lcom/google/protobuf/InvalidProtocolBufferException;->c()Lcom/google/protobuf/InvalidProtocolBufferException$InvalidWireTypeException;

    move-result-object p1

    throw p1

    :cond_2
    invoke-virtual {v3}, Ldz;->o()J

    move-result-wide v1

    invoke-virtual {v0, v1, v2}, LwT0;->b(J)V

    invoke-virtual {v3}, Ldz;->e()Z

    move-result p1

    if-eqz p1, :cond_3

    goto :goto_0

    :cond_3
    invoke-virtual {v3}, Ldz;->z()I

    move-result p1

    iget v1, p0, Lcom/google/protobuf/d;->b:I

    if-eq p1, v1, :cond_2

    iput p1, p0, Lcom/google/protobuf/d;->d:I

    return-void

    :cond_4
    iget v0, p0, Lcom/google/protobuf/d;->b:I

    and-int/lit8 v0, v0, 0x7

    if-eq v0, v2, :cond_7

    if-ne v0, v1, :cond_6

    invoke-virtual {v3}, Ldz;->A()I

    move-result v0

    invoke-static {v0}, Lcom/google/protobuf/d;->z(I)V

    invoke-virtual {v3}, Ldz;->d()I

    move-result v1

    add-int/2addr v1, v0

    :cond_5
    invoke-virtual {v3}, Ldz;->o()J

    move-result-wide v4

    invoke-static {v4, v5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    invoke-virtual {v3}, Ldz;->d()I

    move-result v0

    if-lt v0, v1, :cond_5

    goto :goto_0

    :cond_6
    invoke-static {}, Lcom/google/protobuf/InvalidProtocolBufferException;->c()Lcom/google/protobuf/InvalidProtocolBufferException$InvalidWireTypeException;

    move-result-object p1

    throw p1

    :cond_7
    invoke-virtual {v3}, Ldz;->o()J

    move-result-wide v0

    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    invoke-virtual {v3}, Ldz;->e()Z

    move-result v0

    if-eqz v0, :cond_8

    :goto_0
    return-void

    :cond_8
    invoke-virtual {v3}, Ldz;->z()I

    move-result v0

    iget v1, p0, Lcom/google/protobuf/d;->b:I

    if-eq v0, v1, :cond_7

    iput v0, p0, Lcom/google/protobuf/d;->d:I

    return-void
.end method

.method public final l(Ljava/util/List;)V
    .locals 5

    instance-of v0, p1, Lo90;

    const/4 v1, 0x5

    const/4 v2, 0x2

    iget-object v3, p0, Lcom/google/protobuf/d;->a:Ldz;

    if-eqz v0, :cond_5

    move-object v0, p1

    check-cast v0, Lo90;

    iget p1, p0, Lcom/google/protobuf/d;->b:I

    and-int/lit8 p1, p1, 0x7

    if-eq p1, v2, :cond_3

    if-ne p1, v1, :cond_2

    :cond_0
    invoke-virtual {v3}, Ldz;->p()F

    move-result p1

    invoke-virtual {v0, p1}, Lo90;->b(F)V

    invoke-virtual {v3}, Ldz;->e()Z

    move-result p1

    if-eqz p1, :cond_1

    goto/16 :goto_0

    :cond_1
    invoke-virtual {v3}, Ldz;->z()I

    move-result p1

    iget v1, p0, Lcom/google/protobuf/d;->b:I

    if-eq p1, v1, :cond_0

    iput p1, p0, Lcom/google/protobuf/d;->d:I

    return-void

    :cond_2
    invoke-static {}, Lcom/google/protobuf/InvalidProtocolBufferException;->c()Lcom/google/protobuf/InvalidProtocolBufferException$InvalidWireTypeException;

    move-result-object p1

    throw p1

    :cond_3
    invoke-virtual {v3}, Ldz;->A()I

    move-result p1

    invoke-static {p1}, Lcom/google/protobuf/d;->y(I)V

    invoke-virtual {v3}, Ldz;->d()I

    move-result v1

    add-int v4, v1, p1

    :cond_4
    invoke-virtual {v3}, Ldz;->p()F

    move-result p1

    invoke-virtual {v0, p1}, Lo90;->b(F)V

    invoke-virtual {v3}, Ldz;->d()I

    move-result p1

    if-lt p1, v4, :cond_4

    goto :goto_0

    :cond_5
    iget v0, p0, Lcom/google/protobuf/d;->b:I

    and-int/lit8 v0, v0, 0x7

    if-eq v0, v2, :cond_9

    if-ne v0, v1, :cond_8

    :cond_6
    invoke-virtual {v3}, Ldz;->p()F

    move-result v0

    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v0

    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    invoke-virtual {v3}, Ldz;->e()Z

    move-result v0

    if-eqz v0, :cond_7

    goto :goto_0

    :cond_7
    invoke-virtual {v3}, Ldz;->z()I

    move-result v0

    iget v1, p0, Lcom/google/protobuf/d;->b:I

    if-eq v0, v1, :cond_6

    iput v0, p0, Lcom/google/protobuf/d;->d:I

    return-void

    :cond_8
    invoke-static {}, Lcom/google/protobuf/InvalidProtocolBufferException;->c()Lcom/google/protobuf/InvalidProtocolBufferException$InvalidWireTypeException;

    move-result-object p1

    throw p1

    :cond_9
    invoke-virtual {v3}, Ldz;->A()I

    move-result v0

    invoke-static {v0}, Lcom/google/protobuf/d;->y(I)V

    invoke-virtual {v3}, Ldz;->d()I

    move-result v1

    add-int/2addr v1, v0

    :cond_a
    invoke-virtual {v3}, Ldz;->p()F

    move-result v0

    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v0

    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    invoke-virtual {v3}, Ldz;->d()I

    move-result v0

    if-lt v0, v1, :cond_a

    :goto_0
    return-void
.end method

.method public final m(Ljava/util/List;)V
    .locals 3

    instance-of v0, p1, Lpx0;

    const/4 v1, 0x2

    iget-object v2, p0, Lcom/google/protobuf/d;->a:Ldz;

    if-eqz v0, :cond_4

    move-object v0, p1

    check-cast v0, Lpx0;

    iget p1, p0, Lcom/google/protobuf/d;->b:I

    and-int/lit8 p1, p1, 0x7

    if-eqz p1, :cond_2

    if-ne p1, v1, :cond_1

    invoke-virtual {v2}, Ldz;->A()I

    move-result p1

    invoke-virtual {v2}, Ldz;->d()I

    move-result v1

    add-int/2addr v1, p1

    :cond_0
    invoke-virtual {v2}, Ldz;->q()I

    move-result p1

    invoke-virtual {v0, p1}, Lpx0;->b(I)V

    invoke-virtual {v2}, Ldz;->d()I

    move-result p1

    if-lt p1, v1, :cond_0

    invoke-virtual {p0, v1}, Lcom/google/protobuf/d;->v(I)V

    return-void

    :cond_1
    invoke-static {}, Lcom/google/protobuf/InvalidProtocolBufferException;->c()Lcom/google/protobuf/InvalidProtocolBufferException$InvalidWireTypeException;

    move-result-object p1

    throw p1

    :cond_2
    invoke-virtual {v2}, Ldz;->q()I

    move-result p1

    invoke-virtual {v0, p1}, Lpx0;->b(I)V

    invoke-virtual {v2}, Ldz;->e()Z

    move-result p1

    if-eqz p1, :cond_3

    goto :goto_0

    :cond_3
    invoke-virtual {v2}, Ldz;->z()I

    move-result p1

    iget v1, p0, Lcom/google/protobuf/d;->b:I

    if-eq p1, v1, :cond_2

    iput p1, p0, Lcom/google/protobuf/d;->d:I

    return-void

    :cond_4
    iget v0, p0, Lcom/google/protobuf/d;->b:I

    and-int/lit8 v0, v0, 0x7

    if-eqz v0, :cond_7

    if-ne v0, v1, :cond_6

    invoke-virtual {v2}, Ldz;->A()I

    move-result v0

    invoke-virtual {v2}, Ldz;->d()I

    move-result v1

    add-int/2addr v1, v0

    :cond_5
    invoke-virtual {v2}, Ldz;->q()I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    invoke-virtual {v2}, Ldz;->d()I

    move-result v0

    if-lt v0, v1, :cond_5

    invoke-virtual {p0, v1}, Lcom/google/protobuf/d;->v(I)V

    return-void

    :cond_6
    invoke-static {}, Lcom/google/protobuf/InvalidProtocolBufferException;->c()Lcom/google/protobuf/InvalidProtocolBufferException$InvalidWireTypeException;

    move-result-object p1

    throw p1

    :cond_7
    invoke-virtual {v2}, Ldz;->q()I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    invoke-virtual {v2}, Ldz;->e()Z

    move-result v0

    if-eqz v0, :cond_8

    :goto_0
    return-void

    :cond_8
    invoke-virtual {v2}, Ldz;->z()I

    move-result v0

    iget v1, p0, Lcom/google/protobuf/d;->b:I

    if-eq v0, v1, :cond_7

    iput v0, p0, Lcom/google/protobuf/d;->d:I

    return-void
.end method

.method public final n(Ljava/util/List;)V
    .locals 5

    instance-of v0, p1, LwT0;

    const/4 v1, 0x2

    iget-object v2, p0, Lcom/google/protobuf/d;->a:Ldz;

    if-eqz v0, :cond_4

    move-object v0, p1

    check-cast v0, LwT0;

    iget p1, p0, Lcom/google/protobuf/d;->b:I

    and-int/lit8 p1, p1, 0x7

    if-eqz p1, :cond_2

    if-ne p1, v1, :cond_1

    invoke-virtual {v2}, Ldz;->A()I

    move-result p1

    invoke-virtual {v2}, Ldz;->d()I

    move-result v1

    add-int/2addr v1, p1

    :cond_0
    invoke-virtual {v2}, Ldz;->r()J

    move-result-wide v3

    invoke-virtual {v0, v3, v4}, LwT0;->b(J)V

    invoke-virtual {v2}, Ldz;->d()I

    move-result p1

    if-lt p1, v1, :cond_0

    invoke-virtual {p0, v1}, Lcom/google/protobuf/d;->v(I)V

    return-void

    :cond_1
    invoke-static {}, Lcom/google/protobuf/InvalidProtocolBufferException;->c()Lcom/google/protobuf/InvalidProtocolBufferException$InvalidWireTypeException;

    move-result-object p1

    throw p1

    :cond_2
    invoke-virtual {v2}, Ldz;->r()J

    move-result-wide v3

    invoke-virtual {v0, v3, v4}, LwT0;->b(J)V

    invoke-virtual {v2}, Ldz;->e()Z

    move-result p1

    if-eqz p1, :cond_3

    goto :goto_0

    :cond_3
    invoke-virtual {v2}, Ldz;->z()I

    move-result p1

    iget v1, p0, Lcom/google/protobuf/d;->b:I

    if-eq p1, v1, :cond_2

    iput p1, p0, Lcom/google/protobuf/d;->d:I

    return-void

    :cond_4
    iget v0, p0, Lcom/google/protobuf/d;->b:I

    and-int/lit8 v0, v0, 0x7

    if-eqz v0, :cond_7

    if-ne v0, v1, :cond_6

    invoke-virtual {v2}, Ldz;->A()I

    move-result v0

    invoke-virtual {v2}, Ldz;->d()I

    move-result v1

    add-int/2addr v1, v0

    :cond_5
    invoke-virtual {v2}, Ldz;->r()J

    move-result-wide v3

    invoke-static {v3, v4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    invoke-virtual {v2}, Ldz;->d()I

    move-result v0

    if-lt v0, v1, :cond_5

    invoke-virtual {p0, v1}, Lcom/google/protobuf/d;->v(I)V

    return-void

    :cond_6
    invoke-static {}, Lcom/google/protobuf/InvalidProtocolBufferException;->c()Lcom/google/protobuf/InvalidProtocolBufferException$InvalidWireTypeException;

    move-result-object p1

    throw p1

    :cond_7
    invoke-virtual {v2}, Ldz;->r()J

    move-result-wide v0

    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    invoke-virtual {v2}, Ldz;->e()Z

    move-result v0

    if-eqz v0, :cond_8

    :goto_0
    return-void

    :cond_8
    invoke-virtual {v2}, Ldz;->z()I

    move-result v0

    iget v1, p0, Lcom/google/protobuf/d;->b:I

    if-eq v0, v1, :cond_7

    iput v0, p0, Lcom/google/protobuf/d;->d:I

    return-void
.end method

.method public final o(Ljava/util/List;)V
    .locals 5

    instance-of v0, p1, Lpx0;

    const/4 v1, 0x5

    const/4 v2, 0x2

    iget-object v3, p0, Lcom/google/protobuf/d;->a:Ldz;

    if-eqz v0, :cond_5

    move-object v0, p1

    check-cast v0, Lpx0;

    iget p1, p0, Lcom/google/protobuf/d;->b:I

    and-int/lit8 p1, p1, 0x7

    if-eq p1, v2, :cond_3

    if-ne p1, v1, :cond_2

    :cond_0
    invoke-virtual {v3}, Ldz;->t()I

    move-result p1

    invoke-virtual {v0, p1}, Lpx0;->b(I)V

    invoke-virtual {v3}, Ldz;->e()Z

    move-result p1

    if-eqz p1, :cond_1

    goto/16 :goto_0

    :cond_1
    invoke-virtual {v3}, Ldz;->z()I

    move-result p1

    iget v1, p0, Lcom/google/protobuf/d;->b:I

    if-eq p1, v1, :cond_0

    iput p1, p0, Lcom/google/protobuf/d;->d:I

    return-void

    :cond_2
    invoke-static {}, Lcom/google/protobuf/InvalidProtocolBufferException;->c()Lcom/google/protobuf/InvalidProtocolBufferException$InvalidWireTypeException;

    move-result-object p1

    throw p1

    :cond_3
    invoke-virtual {v3}, Ldz;->A()I

    move-result p1

    invoke-static {p1}, Lcom/google/protobuf/d;->y(I)V

    invoke-virtual {v3}, Ldz;->d()I

    move-result v1

    add-int v4, v1, p1

    :cond_4
    invoke-virtual {v3}, Ldz;->t()I

    move-result p1

    invoke-virtual {v0, p1}, Lpx0;->b(I)V

    invoke-virtual {v3}, Ldz;->d()I

    move-result p1

    if-lt p1, v4, :cond_4

    goto :goto_0

    :cond_5
    iget v0, p0, Lcom/google/protobuf/d;->b:I

    and-int/lit8 v0, v0, 0x7

    if-eq v0, v2, :cond_9

    if-ne v0, v1, :cond_8

    :cond_6
    invoke-virtual {v3}, Ldz;->t()I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    invoke-virtual {v3}, Ldz;->e()Z

    move-result v0

    if-eqz v0, :cond_7

    goto :goto_0

    :cond_7
    invoke-virtual {v3}, Ldz;->z()I

    move-result v0

    iget v1, p0, Lcom/google/protobuf/d;->b:I

    if-eq v0, v1, :cond_6

    iput v0, p0, Lcom/google/protobuf/d;->d:I

    return-void

    :cond_8
    invoke-static {}, Lcom/google/protobuf/InvalidProtocolBufferException;->c()Lcom/google/protobuf/InvalidProtocolBufferException$InvalidWireTypeException;

    move-result-object p1

    throw p1

    :cond_9
    invoke-virtual {v3}, Ldz;->A()I

    move-result v0

    invoke-static {v0}, Lcom/google/protobuf/d;->y(I)V

    invoke-virtual {v3}, Ldz;->d()I

    move-result v1

    add-int/2addr v1, v0

    :cond_a
    invoke-virtual {v3}, Ldz;->t()I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    invoke-virtual {v3}, Ldz;->d()I

    move-result v0

    if-lt v0, v1, :cond_a

    :goto_0
    return-void
.end method

.method public final p(Ljava/util/List;)V
    .locals 6

    instance-of v0, p1, LwT0;

    const/4 v1, 0x2

    const/4 v2, 0x1

    iget-object v3, p0, Lcom/google/protobuf/d;->a:Ldz;

    if-eqz v0, :cond_4

    move-object v0, p1

    check-cast v0, LwT0;

    iget p1, p0, Lcom/google/protobuf/d;->b:I

    and-int/lit8 p1, p1, 0x7

    if-eq p1, v2, :cond_2

    if-ne p1, v1, :cond_1

    invoke-virtual {v3}, Ldz;->A()I

    move-result p1

    invoke-static {p1}, Lcom/google/protobuf/d;->z(I)V

    invoke-virtual {v3}, Ldz;->d()I

    move-result v1

    add-int/2addr v1, p1

    :cond_0
    invoke-virtual {v3}, Ldz;->u()J

    move-result-wide v4

    invoke-virtual {v0, v4, v5}, LwT0;->b(J)V

    invoke-virtual {v3}, Ldz;->d()I

    move-result p1

    if-lt p1, v1, :cond_0

    goto :goto_0

    :cond_1
    invoke-static {}, Lcom/google/protobuf/InvalidProtocolBufferException;->c()Lcom/google/protobuf/InvalidProtocolBufferException$InvalidWireTypeException;

    move-result-object p1

    throw p1

    :cond_2
    invoke-virtual {v3}, Ldz;->u()J

    move-result-wide v1

    invoke-virtual {v0, v1, v2}, LwT0;->b(J)V

    invoke-virtual {v3}, Ldz;->e()Z

    move-result p1

    if-eqz p1, :cond_3

    goto :goto_0

    :cond_3
    invoke-virtual {v3}, Ldz;->z()I

    move-result p1

    iget v1, p0, Lcom/google/protobuf/d;->b:I

    if-eq p1, v1, :cond_2

    iput p1, p0, Lcom/google/protobuf/d;->d:I

    return-void

    :cond_4
    iget v0, p0, Lcom/google/protobuf/d;->b:I

    and-int/lit8 v0, v0, 0x7

    if-eq v0, v2, :cond_7

    if-ne v0, v1, :cond_6

    invoke-virtual {v3}, Ldz;->A()I

    move-result v0

    invoke-static {v0}, Lcom/google/protobuf/d;->z(I)V

    invoke-virtual {v3}, Ldz;->d()I

    move-result v1

    add-int/2addr v1, v0

    :cond_5
    invoke-virtual {v3}, Ldz;->u()J

    move-result-wide v4

    invoke-static {v4, v5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    invoke-virtual {v3}, Ldz;->d()I

    move-result v0

    if-lt v0, v1, :cond_5

    goto :goto_0

    :cond_6
    invoke-static {}, Lcom/google/protobuf/InvalidProtocolBufferException;->c()Lcom/google/protobuf/InvalidProtocolBufferException$InvalidWireTypeException;

    move-result-object p1

    throw p1

    :cond_7
    invoke-virtual {v3}, Ldz;->u()J

    move-result-wide v0

    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    invoke-virtual {v3}, Ldz;->e()Z

    move-result v0

    if-eqz v0, :cond_8

    :goto_0
    return-void

    :cond_8
    invoke-virtual {v3}, Ldz;->z()I

    move-result v0

    iget v1, p0, Lcom/google/protobuf/d;->b:I

    if-eq v0, v1, :cond_7

    iput v0, p0, Lcom/google/protobuf/d;->d:I

    return-void
.end method

.method public final q(Ljava/util/List;)V
    .locals 3

    instance-of v0, p1, Lpx0;

    const/4 v1, 0x2

    iget-object v2, p0, Lcom/google/protobuf/d;->a:Ldz;

    if-eqz v0, :cond_4

    move-object v0, p1

    check-cast v0, Lpx0;

    iget p1, p0, Lcom/google/protobuf/d;->b:I

    and-int/lit8 p1, p1, 0x7

    if-eqz p1, :cond_2

    if-ne p1, v1, :cond_1

    invoke-virtual {v2}, Ldz;->A()I

    move-result p1

    invoke-virtual {v2}, Ldz;->d()I

    move-result v1

    add-int/2addr v1, p1

    :cond_0
    invoke-virtual {v2}, Ldz;->v()I

    move-result p1

    invoke-virtual {v0, p1}, Lpx0;->b(I)V

    invoke-virtual {v2}, Ldz;->d()I

    move-result p1

    if-lt p1, v1, :cond_0

    invoke-virtual {p0, v1}, Lcom/google/protobuf/d;->v(I)V

    return-void

    :cond_1
    invoke-static {}, Lcom/google/protobuf/InvalidProtocolBufferException;->c()Lcom/google/protobuf/InvalidProtocolBufferException$InvalidWireTypeException;

    move-result-object p1

    throw p1

    :cond_2
    invoke-virtual {v2}, Ldz;->v()I

    move-result p1

    invoke-virtual {v0, p1}, Lpx0;->b(I)V

    invoke-virtual {v2}, Ldz;->e()Z

    move-result p1

    if-eqz p1, :cond_3

    goto :goto_0

    :cond_3
    invoke-virtual {v2}, Ldz;->z()I

    move-result p1

    iget v1, p0, Lcom/google/protobuf/d;->b:I

    if-eq p1, v1, :cond_2

    iput p1, p0, Lcom/google/protobuf/d;->d:I

    return-void

    :cond_4
    iget v0, p0, Lcom/google/protobuf/d;->b:I

    and-int/lit8 v0, v0, 0x7

    if-eqz v0, :cond_7

    if-ne v0, v1, :cond_6

    invoke-virtual {v2}, Ldz;->A()I

    move-result v0

    invoke-virtual {v2}, Ldz;->d()I

    move-result v1

    add-int/2addr v1, v0

    :cond_5
    invoke-virtual {v2}, Ldz;->v()I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    invoke-virtual {v2}, Ldz;->d()I

    move-result v0

    if-lt v0, v1, :cond_5

    invoke-virtual {p0, v1}, Lcom/google/protobuf/d;->v(I)V

    return-void

    :cond_6
    invoke-static {}, Lcom/google/protobuf/InvalidProtocolBufferException;->c()Lcom/google/protobuf/InvalidProtocolBufferException$InvalidWireTypeException;

    move-result-object p1

    throw p1

    :cond_7
    invoke-virtual {v2}, Ldz;->v()I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    invoke-virtual {v2}, Ldz;->e()Z

    move-result v0

    if-eqz v0, :cond_8

    :goto_0
    return-void

    :cond_8
    invoke-virtual {v2}, Ldz;->z()I

    move-result v0

    iget v1, p0, Lcom/google/protobuf/d;->b:I

    if-eq v0, v1, :cond_7

    iput v0, p0, Lcom/google/protobuf/d;->d:I

    return-void
.end method

.method public final r(Ljava/util/List;)V
    .locals 5

    instance-of v0, p1, LwT0;

    const/4 v1, 0x2

    iget-object v2, p0, Lcom/google/protobuf/d;->a:Ldz;

    if-eqz v0, :cond_4

    move-object v0, p1

    check-cast v0, LwT0;

    iget p1, p0, Lcom/google/protobuf/d;->b:I

    and-int/lit8 p1, p1, 0x7

    if-eqz p1, :cond_2

    if-ne p1, v1, :cond_1

    invoke-virtual {v2}, Ldz;->A()I

    move-result p1

    invoke-virtual {v2}, Ldz;->d()I

    move-result v1

    add-int/2addr v1, p1

    :cond_0
    invoke-virtual {v2}, Ldz;->w()J

    move-result-wide v3

    invoke-virtual {v0, v3, v4}, LwT0;->b(J)V

    invoke-virtual {v2}, Ldz;->d()I

    move-result p1

    if-lt p1, v1, :cond_0

    invoke-virtual {p0, v1}, Lcom/google/protobuf/d;->v(I)V

    return-void

    :cond_1
    invoke-static {}, Lcom/google/protobuf/InvalidProtocolBufferException;->c()Lcom/google/protobuf/InvalidProtocolBufferException$InvalidWireTypeException;

    move-result-object p1

    throw p1

    :cond_2
    invoke-virtual {v2}, Ldz;->w()J

    move-result-wide v3

    invoke-virtual {v0, v3, v4}, LwT0;->b(J)V

    invoke-virtual {v2}, Ldz;->e()Z

    move-result p1

    if-eqz p1, :cond_3

    goto :goto_0

    :cond_3
    invoke-virtual {v2}, Ldz;->z()I

    move-result p1

    iget v1, p0, Lcom/google/protobuf/d;->b:I

    if-eq p1, v1, :cond_2

    iput p1, p0, Lcom/google/protobuf/d;->d:I

    return-void

    :cond_4
    iget v0, p0, Lcom/google/protobuf/d;->b:I

    and-int/lit8 v0, v0, 0x7

    if-eqz v0, :cond_7

    if-ne v0, v1, :cond_6

    invoke-virtual {v2}, Ldz;->A()I

    move-result v0

    invoke-virtual {v2}, Ldz;->d()I

    move-result v1

    add-int/2addr v1, v0

    :cond_5
    invoke-virtual {v2}, Ldz;->w()J

    move-result-wide v3

    invoke-static {v3, v4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    invoke-virtual {v2}, Ldz;->d()I

    move-result v0

    if-lt v0, v1, :cond_5

    invoke-virtual {p0, v1}, Lcom/google/protobuf/d;->v(I)V

    return-void

    :cond_6
    invoke-static {}, Lcom/google/protobuf/InvalidProtocolBufferException;->c()Lcom/google/protobuf/InvalidProtocolBufferException$InvalidWireTypeException;

    move-result-object p1

    throw p1

    :cond_7
    invoke-virtual {v2}, Ldz;->w()J

    move-result-wide v0

    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    invoke-virtual {v2}, Ldz;->e()Z

    move-result v0

    if-eqz v0, :cond_8

    :goto_0
    return-void

    :cond_8
    invoke-virtual {v2}, Ldz;->z()I

    move-result v0

    iget v1, p0, Lcom/google/protobuf/d;->b:I

    if-eq v0, v1, :cond_7

    iput v0, p0, Lcom/google/protobuf/d;->d:I

    return-void
.end method

.method public final s(Ljava/util/List;Z)V
    .locals 4

    iget v0, p0, Lcom/google/protobuf/d;->b:I

    and-int/lit8 v0, v0, 0x7

    const/4 v1, 0x2

    if-ne v0, v1, :cond_5

    instance-of v0, p1, LKM0;

    iget-object v2, p0, Lcom/google/protobuf/d;->a:Ldz;

    if-eqz v0, :cond_2

    if-nez p2, :cond_2

    move-object v0, p1

    check-cast v0, LKM0;

    :cond_0
    invoke-virtual {p0}, Lcom/google/protobuf/d;->e()Lus;

    move-result-object p1

    invoke-interface {v0, p1}, LKM0;->g0(Lus;)V

    invoke-virtual {v2}, Ldz;->e()Z

    move-result p1

    if-eqz p1, :cond_1

    goto :goto_1

    :cond_1
    invoke-virtual {v2}, Ldz;->z()I

    move-result p1

    iget p2, p0, Lcom/google/protobuf/d;->b:I

    if-eq p1, p2, :cond_0

    iput p1, p0, Lcom/google/protobuf/d;->d:I

    return-void

    :cond_2
    if-eqz p2, :cond_3

    invoke-virtual {p0, v1}, Lcom/google/protobuf/d;->w(I)V

    invoke-virtual {v2}, Ldz;->y()Ljava/lang/String;

    move-result-object v0

    goto :goto_0

    :cond_3
    invoke-virtual {p0, v1}, Lcom/google/protobuf/d;->w(I)V

    invoke-virtual {v2}, Ldz;->x()Ljava/lang/String;

    move-result-object v0

    :goto_0
    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    invoke-virtual {v2}, Ldz;->e()Z

    move-result v0

    if-eqz v0, :cond_4

    :goto_1
    return-void

    :cond_4
    invoke-virtual {v2}, Ldz;->z()I

    move-result v0

    iget v3, p0, Lcom/google/protobuf/d;->b:I

    if-eq v0, v3, :cond_2

    iput v0, p0, Lcom/google/protobuf/d;->d:I

    return-void

    :cond_5
    invoke-static {}, Lcom/google/protobuf/InvalidProtocolBufferException;->c()Lcom/google/protobuf/InvalidProtocolBufferException$InvalidWireTypeException;

    move-result-object p1

    throw p1
.end method

.method public final t(Ljava/util/List;)V
    .locals 3

    instance-of v0, p1, Lpx0;

    const/4 v1, 0x2

    iget-object v2, p0, Lcom/google/protobuf/d;->a:Ldz;

    if-eqz v0, :cond_4

    move-object v0, p1

    check-cast v0, Lpx0;

    iget p1, p0, Lcom/google/protobuf/d;->b:I

    and-int/lit8 p1, p1, 0x7

    if-eqz p1, :cond_2

    if-ne p1, v1, :cond_1

    invoke-virtual {v2}, Ldz;->A()I

    move-result p1

    invoke-virtual {v2}, Ldz;->d()I

    move-result v1

    add-int/2addr v1, p1

    :cond_0
    invoke-virtual {v2}, Ldz;->A()I

    move-result p1

    invoke-virtual {v0, p1}, Lpx0;->b(I)V

    invoke-virtual {v2}, Ldz;->d()I

    move-result p1

    if-lt p1, v1, :cond_0

    invoke-virtual {p0, v1}, Lcom/google/protobuf/d;->v(I)V

    return-void

    :cond_1
    invoke-static {}, Lcom/google/protobuf/InvalidProtocolBufferException;->c()Lcom/google/protobuf/InvalidProtocolBufferException$InvalidWireTypeException;

    move-result-object p1

    throw p1

    :cond_2
    invoke-virtual {v2}, Ldz;->A()I

    move-result p1

    invoke-virtual {v0, p1}, Lpx0;->b(I)V

    invoke-virtual {v2}, Ldz;->e()Z

    move-result p1

    if-eqz p1, :cond_3

    goto :goto_0

    :cond_3
    invoke-virtual {v2}, Ldz;->z()I

    move-result p1

    iget v1, p0, Lcom/google/protobuf/d;->b:I

    if-eq p1, v1, :cond_2

    iput p1, p0, Lcom/google/protobuf/d;->d:I

    return-void

    :cond_4
    iget v0, p0, Lcom/google/protobuf/d;->b:I

    and-int/lit8 v0, v0, 0x7

    if-eqz v0, :cond_7

    if-ne v0, v1, :cond_6

    invoke-virtual {v2}, Ldz;->A()I

    move-result v0

    invoke-virtual {v2}, Ldz;->d()I

    move-result v1

    add-int/2addr v1, v0

    :cond_5
    invoke-virtual {v2}, Ldz;->A()I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    invoke-virtual {v2}, Ldz;->d()I

    move-result v0

    if-lt v0, v1, :cond_5

    invoke-virtual {p0, v1}, Lcom/google/protobuf/d;->v(I)V

    return-void

    :cond_6
    invoke-static {}, Lcom/google/protobuf/InvalidProtocolBufferException;->c()Lcom/google/protobuf/InvalidProtocolBufferException$InvalidWireTypeException;

    move-result-object p1

    throw p1

    :cond_7
    invoke-virtual {v2}, Ldz;->A()I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    invoke-virtual {v2}, Ldz;->e()Z

    move-result v0

    if-eqz v0, :cond_8

    :goto_0
    return-void

    :cond_8
    invoke-virtual {v2}, Ldz;->z()I

    move-result v0

    iget v1, p0, Lcom/google/protobuf/d;->b:I

    if-eq v0, v1, :cond_7

    iput v0, p0, Lcom/google/protobuf/d;->d:I

    return-void
.end method

.method public final u(Ljava/util/List;)V
    .locals 5

    instance-of v0, p1, LwT0;

    const/4 v1, 0x2

    iget-object v2, p0, Lcom/google/protobuf/d;->a:Ldz;

    if-eqz v0, :cond_4

    move-object v0, p1

    check-cast v0, LwT0;

    iget p1, p0, Lcom/google/protobuf/d;->b:I

    and-int/lit8 p1, p1, 0x7

    if-eqz p1, :cond_2

    if-ne p1, v1, :cond_1

    invoke-virtual {v2}, Ldz;->A()I

    move-result p1

    invoke-virtual {v2}, Ldz;->d()I

    move-result v1

    add-int/2addr v1, p1

    :cond_0
    invoke-virtual {v2}, Ldz;->B()J

    move-result-wide v3

    invoke-virtual {v0, v3, v4}, LwT0;->b(J)V

    invoke-virtual {v2}, Ldz;->d()I

    move-result p1

    if-lt p1, v1, :cond_0

    invoke-virtual {p0, v1}, Lcom/google/protobuf/d;->v(I)V

    return-void

    :cond_1
    invoke-static {}, Lcom/google/protobuf/InvalidProtocolBufferException;->c()Lcom/google/protobuf/InvalidProtocolBufferException$InvalidWireTypeException;

    move-result-object p1

    throw p1

    :cond_2
    invoke-virtual {v2}, Ldz;->B()J

    move-result-wide v3

    invoke-virtual {v0, v3, v4}, LwT0;->b(J)V

    invoke-virtual {v2}, Ldz;->e()Z

    move-result p1

    if-eqz p1, :cond_3

    goto :goto_0

    :cond_3
    invoke-virtual {v2}, Ldz;->z()I

    move-result p1

    iget v1, p0, Lcom/google/protobuf/d;->b:I

    if-eq p1, v1, :cond_2

    iput p1, p0, Lcom/google/protobuf/d;->d:I

    return-void

    :cond_4
    iget v0, p0, Lcom/google/protobuf/d;->b:I

    and-int/lit8 v0, v0, 0x7

    if-eqz v0, :cond_7

    if-ne v0, v1, :cond_6

    invoke-virtual {v2}, Ldz;->A()I

    move-result v0

    invoke-virtual {v2}, Ldz;->d()I

    move-result v1

    add-int/2addr v1, v0

    :cond_5
    invoke-virtual {v2}, Ldz;->B()J

    move-result-wide v3

    invoke-static {v3, v4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    invoke-virtual {v2}, Ldz;->d()I

    move-result v0

    if-lt v0, v1, :cond_5

    invoke-virtual {p0, v1}, Lcom/google/protobuf/d;->v(I)V

    return-void

    :cond_6
    invoke-static {}, Lcom/google/protobuf/InvalidProtocolBufferException;->c()Lcom/google/protobuf/InvalidProtocolBufferException$InvalidWireTypeException;

    move-result-object p1

    throw p1

    :cond_7
    invoke-virtual {v2}, Ldz;->B()J

    move-result-wide v0

    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    invoke-virtual {v2}, Ldz;->e()Z

    move-result v0

    if-eqz v0, :cond_8

    :goto_0
    return-void

    :cond_8
    invoke-virtual {v2}, Ldz;->z()I

    move-result v0

    iget v1, p0, Lcom/google/protobuf/d;->b:I

    if-eq v0, v1, :cond_7

    iput v0, p0, Lcom/google/protobuf/d;->d:I

    return-void
.end method

.method public final v(I)V
    .locals 1

    iget-object v0, p0, Lcom/google/protobuf/d;->a:Ldz;

    invoke-virtual {v0}, Ldz;->d()I

    move-result v0

    if-ne v0, p1, :cond_0

    return-void

    :cond_0
    invoke-static {}, Lcom/google/protobuf/InvalidProtocolBufferException;->g()Lcom/google/protobuf/InvalidProtocolBufferException;

    move-result-object p1

    throw p1
.end method

.method public final w(I)V
    .locals 1

    iget v0, p0, Lcom/google/protobuf/d;->b:I

    and-int/lit8 v0, v0, 0x7

    if-ne v0, p1, :cond_0

    return-void

    :cond_0
    invoke-static {}, Lcom/google/protobuf/InvalidProtocolBufferException;->c()Lcom/google/protobuf/InvalidProtocolBufferException$InvalidWireTypeException;

    move-result-object p1

    throw p1
.end method

.method public final x()Z
    .locals 3

    iget-object v0, p0, Lcom/google/protobuf/d;->a:Ldz;

    invoke-virtual {v0}, Ldz;->e()Z

    move-result v1

    if-nez v1, :cond_1

    iget v1, p0, Lcom/google/protobuf/d;->b:I

    iget v2, p0, Lcom/google/protobuf/d;->c:I

    if-ne v1, v2, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {v0, v1}, Ldz;->C(I)Z

    move-result v0

    return v0

    :cond_1
    :goto_0
    const/4 v0, 0x0

    return v0
.end method
