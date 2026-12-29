.class public final Landroidx/glance/appwidget/protobuf/d;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Lcz;

.field public b:I

.field public c:I

.field public d:I


# direct methods
.method public constructor <init>(Lcz;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    iput v0, p0, Landroidx/glance/appwidget/protobuf/d;->d:I

    sget-object v0, Lmy0;->a:Ljava/nio/charset/Charset;

    iput-object p1, p0, Landroidx/glance/appwidget/protobuf/d;->a:Lcz;

    iput-object p0, p1, Lcz;->b:Ljava/lang/Object;

    return-void
.end method

.method public static w(I)V
    .locals 1

    and-int/lit8 p0, p0, 0x3

    if-nez p0, :cond_0

    return-void

    :cond_0
    new-instance p0, Landroidx/glance/appwidget/protobuf/InvalidProtocolBufferException;

    const-string v0, "Failed to parse the message."

    invoke-direct {p0, v0}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    throw p0
.end method

.method public static x(I)V
    .locals 1

    and-int/lit8 p0, p0, 0x7

    if-nez p0, :cond_0

    return-void

    :cond_0
    new-instance p0, Landroidx/glance/appwidget/protobuf/InvalidProtocolBufferException;

    const-string v0, "Failed to parse the message."

    invoke-direct {p0, v0}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    throw p0
.end method


# virtual methods
.method public final a()I
    .locals 2

    iget v0, p0, Landroidx/glance/appwidget/protobuf/d;->d:I

    if-eqz v0, :cond_0

    iput v0, p0, Landroidx/glance/appwidget/protobuf/d;->b:I

    const/4 v0, 0x0

    iput v0, p0, Landroidx/glance/appwidget/protobuf/d;->d:I

    goto :goto_0

    :cond_0
    iget-object v0, p0, Landroidx/glance/appwidget/protobuf/d;->a:Lcz;

    invoke-virtual {v0}, Lcz;->v()I

    move-result v0

    iput v0, p0, Landroidx/glance/appwidget/protobuf/d;->b:I

    :goto_0
    iget v0, p0, Landroidx/glance/appwidget/protobuf/d;->b:I

    if-eqz v0, :cond_2

    iget v1, p0, Landroidx/glance/appwidget/protobuf/d;->c:I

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

.method public final b(Ljava/lang/Object;LnM1;LV40;)V
    .locals 2

    iget v0, p0, Landroidx/glance/appwidget/protobuf/d;->c:I

    iget v1, p0, Landroidx/glance/appwidget/protobuf/d;->b:I

    ushr-int/lit8 v1, v1, 0x3

    shl-int/lit8 v1, v1, 0x3

    or-int/lit8 v1, v1, 0x4

    iput v1, p0, Landroidx/glance/appwidget/protobuf/d;->c:I

    :try_start_0
    invoke-interface {p2, p1, p0, p3}, LnM1;->g(Ljava/lang/Object;Landroidx/glance/appwidget/protobuf/d;LV40;)V

    iget p1, p0, Landroidx/glance/appwidget/protobuf/d;->b:I

    iget p2, p0, Landroidx/glance/appwidget/protobuf/d;->c:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-ne p1, p2, :cond_0

    iput v0, p0, Landroidx/glance/appwidget/protobuf/d;->c:I

    return-void

    :cond_0
    :try_start_1
    new-instance p1, Landroidx/glance/appwidget/protobuf/InvalidProtocolBufferException;

    const-string p2, "Failed to parse the message."

    invoke-direct {p1, p2}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    throw p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :catchall_0
    move-exception p1

    iput v0, p0, Landroidx/glance/appwidget/protobuf/d;->c:I

    throw p1
.end method

.method public final c(Ljava/lang/Object;LnM1;LV40;)V
    .locals 4

    iget-object v0, p0, Landroidx/glance/appwidget/protobuf/d;->a:Lcz;

    invoke-virtual {v0}, Lcz;->w()I

    move-result v1

    iget v2, v0, Lcz;->a:I

    const/16 v3, 0x64

    if-ge v2, v3, :cond_0

    invoke-virtual {v0, v1}, Lcz;->e(I)I

    move-result v1

    iget v2, v0, Lcz;->a:I

    add-int/lit8 v2, v2, 0x1

    iput v2, v0, Lcz;->a:I

    invoke-interface {p2, p1, p0, p3}, LnM1;->g(Ljava/lang/Object;Landroidx/glance/appwidget/protobuf/d;LV40;)V

    const/4 p1, 0x0

    invoke-virtual {v0, p1}, Lcz;->a(I)V

    iget p1, v0, Lcz;->a:I

    add-int/lit8 p1, p1, -0x1

    iput p1, v0, Lcz;->a:I

    invoke-virtual {v0, v1}, Lcz;->d(I)V

    return-void

    :cond_0
    new-instance p1, Landroidx/glance/appwidget/protobuf/InvalidProtocolBufferException;

    const-string p2, "Protocol message had too many levels of nesting.  May be malicious.  Use CodedInputStream.setRecursionLimit() to increase the depth limit."

    invoke-direct {p1, p2}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public final d(Ljava/util/List;)V
    .locals 3

    instance-of v0, p1, Lop;

    const/4 v1, 0x2

    iget-object v2, p0, Landroidx/glance/appwidget/protobuf/d;->a:Lcz;

    if-eqz v0, :cond_3

    if-nez p1, :cond_2

    iget p1, p0, Landroidx/glance/appwidget/protobuf/d;->b:I

    and-int/lit8 p1, p1, 0x7

    const/4 v0, 0x0

    if-eqz p1, :cond_1

    if-eq p1, v1, :cond_0

    invoke-static {}, Landroidx/glance/appwidget/protobuf/InvalidProtocolBufferException;->b()Landroidx/glance/appwidget/protobuf/InvalidProtocolBufferException$InvalidWireTypeException;

    move-result-object p1

    throw p1

    :cond_0
    invoke-virtual {v2}, Lcz;->w()I

    invoke-virtual {v2}, Lcz;->f()Z

    throw v0

    :cond_1
    invoke-virtual {v2}, Lcz;->f()Z

    throw v0

    :cond_2
    new-instance p1, Ljava/lang/ClassCastException;

    invoke-direct {p1}, Ljava/lang/ClassCastException;-><init>()V

    throw p1

    :cond_3
    iget v0, p0, Landroidx/glance/appwidget/protobuf/d;->b:I

    and-int/lit8 v0, v0, 0x7

    if-eqz v0, :cond_6

    if-ne v0, v1, :cond_5

    invoke-virtual {v2}, Lcz;->w()I

    move-result v0

    invoke-virtual {v2}, Lcz;->b()I

    move-result v1

    add-int/2addr v1, v0

    :cond_4
    invoke-virtual {v2}, Lcz;->f()Z

    move-result v0

    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    invoke-virtual {v2}, Lcz;->b()I

    move-result v0

    if-lt v0, v1, :cond_4

    invoke-virtual {p0, v1}, Landroidx/glance/appwidget/protobuf/d;->u(I)V

    return-void

    :cond_5
    invoke-static {}, Landroidx/glance/appwidget/protobuf/InvalidProtocolBufferException;->b()Landroidx/glance/appwidget/protobuf/InvalidProtocolBufferException$InvalidWireTypeException;

    move-result-object p1

    throw p1

    :cond_6
    invoke-virtual {v2}, Lcz;->f()Z

    move-result v0

    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    invoke-virtual {v2}, Lcz;->c()Z

    move-result v0

    if-eqz v0, :cond_7

    return-void

    :cond_7
    invoke-virtual {v2}, Lcz;->v()I

    move-result v0

    iget v1, p0, Landroidx/glance/appwidget/protobuf/d;->b:I

    if-eq v0, v1, :cond_6

    iput v0, p0, Landroidx/glance/appwidget/protobuf/d;->d:I

    return-void
.end method

.method public final e()Lqs;
    .locals 1

    const/4 v0, 0x2

    invoke-virtual {p0, v0}, Landroidx/glance/appwidget/protobuf/d;->v(I)V

    iget-object v0, p0, Landroidx/glance/appwidget/protobuf/d;->a:Lcz;

    invoke-virtual {v0}, Lcz;->g()Lqs;

    move-result-object v0

    return-object v0
.end method

.method public final f(Ljava/util/List;)V
    .locals 2

    iget v0, p0, Landroidx/glance/appwidget/protobuf/d;->b:I

    and-int/lit8 v0, v0, 0x7

    const/4 v1, 0x2

    if-ne v0, v1, :cond_2

    :cond_0
    invoke-virtual {p0}, Landroidx/glance/appwidget/protobuf/d;->e()Lqs;

    move-result-object v0

    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    iget-object v0, p0, Landroidx/glance/appwidget/protobuf/d;->a:Lcz;

    invoke-virtual {v0}, Lcz;->c()Z

    move-result v1

    if-eqz v1, :cond_1

    return-void

    :cond_1
    invoke-virtual {v0}, Lcz;->v()I

    move-result v0

    iget v1, p0, Landroidx/glance/appwidget/protobuf/d;->b:I

    if-eq v0, v1, :cond_0

    iput v0, p0, Landroidx/glance/appwidget/protobuf/d;->d:I

    return-void

    :cond_2
    invoke-static {}, Landroidx/glance/appwidget/protobuf/InvalidProtocolBufferException;->b()Landroidx/glance/appwidget/protobuf/InvalidProtocolBufferException$InvalidWireTypeException;

    move-result-object p1

    throw p1
.end method

.method public final g(Ljava/util/List;)V
    .locals 6

    instance-of v0, p1, LrV;

    const/4 v1, 0x2

    const/4 v2, 0x1

    iget-object v3, p0, Landroidx/glance/appwidget/protobuf/d;->a:Lcz;

    if-eqz v0, :cond_3

    if-nez p1, :cond_2

    iget p1, p0, Landroidx/glance/appwidget/protobuf/d;->b:I

    and-int/lit8 p1, p1, 0x7

    const/4 v0, 0x0

    if-eq p1, v2, :cond_1

    if-eq p1, v1, :cond_0

    invoke-static {}, Landroidx/glance/appwidget/protobuf/InvalidProtocolBufferException;->b()Landroidx/glance/appwidget/protobuf/InvalidProtocolBufferException$InvalidWireTypeException;

    move-result-object p1

    throw p1

    :cond_0
    invoke-virtual {v3}, Lcz;->w()I

    move-result p1

    invoke-static {p1}, Landroidx/glance/appwidget/protobuf/d;->x(I)V

    invoke-virtual {v3}, Lcz;->i()D

    throw v0

    :cond_1
    invoke-virtual {v3}, Lcz;->i()D

    throw v0

    :cond_2
    new-instance p1, Ljava/lang/ClassCastException;

    invoke-direct {p1}, Ljava/lang/ClassCastException;-><init>()V

    throw p1

    :cond_3
    iget v0, p0, Landroidx/glance/appwidget/protobuf/d;->b:I

    and-int/lit8 v0, v0, 0x7

    if-eq v0, v2, :cond_6

    if-ne v0, v1, :cond_5

    invoke-virtual {v3}, Lcz;->w()I

    move-result v0

    invoke-static {v0}, Landroidx/glance/appwidget/protobuf/d;->x(I)V

    invoke-virtual {v3}, Lcz;->b()I

    move-result v1

    add-int/2addr v1, v0

    :cond_4
    invoke-virtual {v3}, Lcz;->i()D

    move-result-wide v4

    invoke-static {v4, v5}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v0

    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    invoke-virtual {v3}, Lcz;->b()I

    move-result v0

    if-lt v0, v1, :cond_4

    goto :goto_0

    :cond_5
    invoke-static {}, Landroidx/glance/appwidget/protobuf/InvalidProtocolBufferException;->b()Landroidx/glance/appwidget/protobuf/InvalidProtocolBufferException$InvalidWireTypeException;

    move-result-object p1

    throw p1

    :cond_6
    invoke-virtual {v3}, Lcz;->i()D

    move-result-wide v0

    invoke-static {v0, v1}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v0

    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    invoke-virtual {v3}, Lcz;->c()Z

    move-result v0

    if-eqz v0, :cond_7

    :goto_0
    return-void

    :cond_7
    invoke-virtual {v3}, Lcz;->v()I

    move-result v0

    iget v1, p0, Landroidx/glance/appwidget/protobuf/d;->b:I

    if-eq v0, v1, :cond_6

    iput v0, p0, Landroidx/glance/appwidget/protobuf/d;->d:I

    return-void
.end method

.method public final h(Ljava/util/List;)V
    .locals 3

    instance-of v0, p1, Lox0;

    const/4 v1, 0x2

    iget-object v2, p0, Landroidx/glance/appwidget/protobuf/d;->a:Lcz;

    if-eqz v0, :cond_3

    if-nez p1, :cond_2

    iget p1, p0, Landroidx/glance/appwidget/protobuf/d;->b:I

    and-int/lit8 p1, p1, 0x7

    const/4 v0, 0x0

    if-eqz p1, :cond_1

    if-eq p1, v1, :cond_0

    invoke-static {}, Landroidx/glance/appwidget/protobuf/InvalidProtocolBufferException;->b()Landroidx/glance/appwidget/protobuf/InvalidProtocolBufferException$InvalidWireTypeException;

    move-result-object p1

    throw p1

    :cond_0
    invoke-virtual {v2}, Lcz;->w()I

    invoke-virtual {v2}, Lcz;->j()I

    throw v0

    :cond_1
    invoke-virtual {v2}, Lcz;->j()I

    throw v0

    :cond_2
    new-instance p1, Ljava/lang/ClassCastException;

    invoke-direct {p1}, Ljava/lang/ClassCastException;-><init>()V

    throw p1

    :cond_3
    iget v0, p0, Landroidx/glance/appwidget/protobuf/d;->b:I

    and-int/lit8 v0, v0, 0x7

    if-eqz v0, :cond_6

    if-ne v0, v1, :cond_5

    invoke-virtual {v2}, Lcz;->w()I

    move-result v0

    invoke-virtual {v2}, Lcz;->b()I

    move-result v1

    add-int/2addr v1, v0

    :cond_4
    invoke-virtual {v2}, Lcz;->j()I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    invoke-virtual {v2}, Lcz;->b()I

    move-result v0

    if-lt v0, v1, :cond_4

    invoke-virtual {p0, v1}, Landroidx/glance/appwidget/protobuf/d;->u(I)V

    return-void

    :cond_5
    invoke-static {}, Landroidx/glance/appwidget/protobuf/InvalidProtocolBufferException;->b()Landroidx/glance/appwidget/protobuf/InvalidProtocolBufferException$InvalidWireTypeException;

    move-result-object p1

    throw p1

    :cond_6
    invoke-virtual {v2}, Lcz;->j()I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    invoke-virtual {v2}, Lcz;->c()Z

    move-result v0

    if-eqz v0, :cond_7

    return-void

    :cond_7
    invoke-virtual {v2}, Lcz;->v()I

    move-result v0

    iget v1, p0, Landroidx/glance/appwidget/protobuf/d;->b:I

    if-eq v0, v1, :cond_6

    iput v0, p0, Landroidx/glance/appwidget/protobuf/d;->d:I

    return-void
.end method

.method public final i(Ljava/util/List;)V
    .locals 4

    instance-of v0, p1, Lox0;

    const/4 v1, 0x5

    const/4 v2, 0x2

    iget-object v3, p0, Landroidx/glance/appwidget/protobuf/d;->a:Lcz;

    if-eqz v0, :cond_3

    if-nez p1, :cond_2

    iget p1, p0, Landroidx/glance/appwidget/protobuf/d;->b:I

    and-int/lit8 p1, p1, 0x7

    const/4 v0, 0x0

    if-eq p1, v2, :cond_1

    if-eq p1, v1, :cond_0

    invoke-static {}, Landroidx/glance/appwidget/protobuf/InvalidProtocolBufferException;->b()Landroidx/glance/appwidget/protobuf/InvalidProtocolBufferException$InvalidWireTypeException;

    move-result-object p1

    throw p1

    :cond_0
    invoke-virtual {v3}, Lcz;->k()I

    throw v0

    :cond_1
    invoke-virtual {v3}, Lcz;->w()I

    move-result p1

    invoke-static {p1}, Landroidx/glance/appwidget/protobuf/d;->w(I)V

    invoke-virtual {v3}, Lcz;->k()I

    throw v0

    :cond_2
    new-instance p1, Ljava/lang/ClassCastException;

    invoke-direct {p1}, Ljava/lang/ClassCastException;-><init>()V

    throw p1

    :cond_3
    iget v0, p0, Landroidx/glance/appwidget/protobuf/d;->b:I

    and-int/lit8 v0, v0, 0x7

    if-eq v0, v2, :cond_7

    if-ne v0, v1, :cond_6

    :cond_4
    invoke-virtual {v3}, Lcz;->k()I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    invoke-virtual {v3}, Lcz;->c()Z

    move-result v0

    if-eqz v0, :cond_5

    goto :goto_0

    :cond_5
    invoke-virtual {v3}, Lcz;->v()I

    move-result v0

    iget v1, p0, Landroidx/glance/appwidget/protobuf/d;->b:I

    if-eq v0, v1, :cond_4

    iput v0, p0, Landroidx/glance/appwidget/protobuf/d;->d:I

    return-void

    :cond_6
    invoke-static {}, Landroidx/glance/appwidget/protobuf/InvalidProtocolBufferException;->b()Landroidx/glance/appwidget/protobuf/InvalidProtocolBufferException$InvalidWireTypeException;

    move-result-object p1

    throw p1

    :cond_7
    invoke-virtual {v3}, Lcz;->w()I

    move-result v0

    invoke-static {v0}, Landroidx/glance/appwidget/protobuf/d;->w(I)V

    invoke-virtual {v3}, Lcz;->b()I

    move-result v1

    add-int/2addr v1, v0

    :cond_8
    invoke-virtual {v3}, Lcz;->k()I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    invoke-virtual {v3}, Lcz;->b()I

    move-result v0

    if-lt v0, v1, :cond_8

    :goto_0
    return-void
.end method

.method public final j(Ljava/util/List;)V
    .locals 6

    instance-of v0, p1, LvT0;

    const/4 v1, 0x2

    const/4 v2, 0x1

    iget-object v3, p0, Landroidx/glance/appwidget/protobuf/d;->a:Lcz;

    if-eqz v0, :cond_3

    if-nez p1, :cond_2

    iget p1, p0, Landroidx/glance/appwidget/protobuf/d;->b:I

    and-int/lit8 p1, p1, 0x7

    const/4 v0, 0x0

    if-eq p1, v2, :cond_1

    if-eq p1, v1, :cond_0

    invoke-static {}, Landroidx/glance/appwidget/protobuf/InvalidProtocolBufferException;->b()Landroidx/glance/appwidget/protobuf/InvalidProtocolBufferException$InvalidWireTypeException;

    move-result-object p1

    throw p1

    :cond_0
    invoke-virtual {v3}, Lcz;->w()I

    move-result p1

    invoke-static {p1}, Landroidx/glance/appwidget/protobuf/d;->x(I)V

    invoke-virtual {v3}, Lcz;->l()J

    throw v0

    :cond_1
    invoke-virtual {v3}, Lcz;->l()J

    throw v0

    :cond_2
    new-instance p1, Ljava/lang/ClassCastException;

    invoke-direct {p1}, Ljava/lang/ClassCastException;-><init>()V

    throw p1

    :cond_3
    iget v0, p0, Landroidx/glance/appwidget/protobuf/d;->b:I

    and-int/lit8 v0, v0, 0x7

    if-eq v0, v2, :cond_6

    if-ne v0, v1, :cond_5

    invoke-virtual {v3}, Lcz;->w()I

    move-result v0

    invoke-static {v0}, Landroidx/glance/appwidget/protobuf/d;->x(I)V

    invoke-virtual {v3}, Lcz;->b()I

    move-result v1

    add-int/2addr v1, v0

    :cond_4
    invoke-virtual {v3}, Lcz;->l()J

    move-result-wide v4

    invoke-static {v4, v5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    invoke-virtual {v3}, Lcz;->b()I

    move-result v0

    if-lt v0, v1, :cond_4

    goto :goto_0

    :cond_5
    invoke-static {}, Landroidx/glance/appwidget/protobuf/InvalidProtocolBufferException;->b()Landroidx/glance/appwidget/protobuf/InvalidProtocolBufferException$InvalidWireTypeException;

    move-result-object p1

    throw p1

    :cond_6
    invoke-virtual {v3}, Lcz;->l()J

    move-result-wide v0

    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    invoke-virtual {v3}, Lcz;->c()Z

    move-result v0

    if-eqz v0, :cond_7

    :goto_0
    return-void

    :cond_7
    invoke-virtual {v3}, Lcz;->v()I

    move-result v0

    iget v1, p0, Landroidx/glance/appwidget/protobuf/d;->b:I

    if-eq v0, v1, :cond_6

    iput v0, p0, Landroidx/glance/appwidget/protobuf/d;->d:I

    return-void
.end method

.method public final k(Ljava/util/List;)V
    .locals 4

    instance-of v0, p1, Ln90;

    const/4 v1, 0x5

    const/4 v2, 0x2

    iget-object v3, p0, Landroidx/glance/appwidget/protobuf/d;->a:Lcz;

    if-eqz v0, :cond_3

    if-nez p1, :cond_2

    iget p1, p0, Landroidx/glance/appwidget/protobuf/d;->b:I

    and-int/lit8 p1, p1, 0x7

    const/4 v0, 0x0

    if-eq p1, v2, :cond_1

    if-eq p1, v1, :cond_0

    invoke-static {}, Landroidx/glance/appwidget/protobuf/InvalidProtocolBufferException;->b()Landroidx/glance/appwidget/protobuf/InvalidProtocolBufferException$InvalidWireTypeException;

    move-result-object p1

    throw p1

    :cond_0
    invoke-virtual {v3}, Lcz;->m()F

    throw v0

    :cond_1
    invoke-virtual {v3}, Lcz;->w()I

    move-result p1

    invoke-static {p1}, Landroidx/glance/appwidget/protobuf/d;->w(I)V

    invoke-virtual {v3}, Lcz;->m()F

    throw v0

    :cond_2
    new-instance p1, Ljava/lang/ClassCastException;

    invoke-direct {p1}, Ljava/lang/ClassCastException;-><init>()V

    throw p1

    :cond_3
    iget v0, p0, Landroidx/glance/appwidget/protobuf/d;->b:I

    and-int/lit8 v0, v0, 0x7

    if-eq v0, v2, :cond_7

    if-ne v0, v1, :cond_6

    :cond_4
    invoke-virtual {v3}, Lcz;->m()F

    move-result v0

    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v0

    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    invoke-virtual {v3}, Lcz;->c()Z

    move-result v0

    if-eqz v0, :cond_5

    goto :goto_0

    :cond_5
    invoke-virtual {v3}, Lcz;->v()I

    move-result v0

    iget v1, p0, Landroidx/glance/appwidget/protobuf/d;->b:I

    if-eq v0, v1, :cond_4

    iput v0, p0, Landroidx/glance/appwidget/protobuf/d;->d:I

    return-void

    :cond_6
    invoke-static {}, Landroidx/glance/appwidget/protobuf/InvalidProtocolBufferException;->b()Landroidx/glance/appwidget/protobuf/InvalidProtocolBufferException$InvalidWireTypeException;

    move-result-object p1

    throw p1

    :cond_7
    invoke-virtual {v3}, Lcz;->w()I

    move-result v0

    invoke-static {v0}, Landroidx/glance/appwidget/protobuf/d;->w(I)V

    invoke-virtual {v3}, Lcz;->b()I

    move-result v1

    add-int/2addr v1, v0

    :cond_8
    invoke-virtual {v3}, Lcz;->m()F

    move-result v0

    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v0

    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    invoke-virtual {v3}, Lcz;->b()I

    move-result v0

    if-lt v0, v1, :cond_8

    :goto_0
    return-void
.end method

.method public final l(Ljava/util/List;)V
    .locals 3

    instance-of v0, p1, Lox0;

    const/4 v1, 0x2

    iget-object v2, p0, Landroidx/glance/appwidget/protobuf/d;->a:Lcz;

    if-eqz v0, :cond_3

    if-nez p1, :cond_2

    iget p1, p0, Landroidx/glance/appwidget/protobuf/d;->b:I

    and-int/lit8 p1, p1, 0x7

    const/4 v0, 0x0

    if-eqz p1, :cond_1

    if-eq p1, v1, :cond_0

    invoke-static {}, Landroidx/glance/appwidget/protobuf/InvalidProtocolBufferException;->b()Landroidx/glance/appwidget/protobuf/InvalidProtocolBufferException$InvalidWireTypeException;

    move-result-object p1

    throw p1

    :cond_0
    invoke-virtual {v2}, Lcz;->w()I

    invoke-virtual {v2}, Lcz;->n()I

    throw v0

    :cond_1
    invoke-virtual {v2}, Lcz;->n()I

    throw v0

    :cond_2
    new-instance p1, Ljava/lang/ClassCastException;

    invoke-direct {p1}, Ljava/lang/ClassCastException;-><init>()V

    throw p1

    :cond_3
    iget v0, p0, Landroidx/glance/appwidget/protobuf/d;->b:I

    and-int/lit8 v0, v0, 0x7

    if-eqz v0, :cond_6

    if-ne v0, v1, :cond_5

    invoke-virtual {v2}, Lcz;->w()I

    move-result v0

    invoke-virtual {v2}, Lcz;->b()I

    move-result v1

    add-int/2addr v1, v0

    :cond_4
    invoke-virtual {v2}, Lcz;->n()I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    invoke-virtual {v2}, Lcz;->b()I

    move-result v0

    if-lt v0, v1, :cond_4

    invoke-virtual {p0, v1}, Landroidx/glance/appwidget/protobuf/d;->u(I)V

    return-void

    :cond_5
    invoke-static {}, Landroidx/glance/appwidget/protobuf/InvalidProtocolBufferException;->b()Landroidx/glance/appwidget/protobuf/InvalidProtocolBufferException$InvalidWireTypeException;

    move-result-object p1

    throw p1

    :cond_6
    invoke-virtual {v2}, Lcz;->n()I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    invoke-virtual {v2}, Lcz;->c()Z

    move-result v0

    if-eqz v0, :cond_7

    return-void

    :cond_7
    invoke-virtual {v2}, Lcz;->v()I

    move-result v0

    iget v1, p0, Landroidx/glance/appwidget/protobuf/d;->b:I

    if-eq v0, v1, :cond_6

    iput v0, p0, Landroidx/glance/appwidget/protobuf/d;->d:I

    return-void
.end method

.method public final m(Ljava/util/List;)V
    .locals 5

    instance-of v0, p1, LvT0;

    const/4 v1, 0x2

    iget-object v2, p0, Landroidx/glance/appwidget/protobuf/d;->a:Lcz;

    if-eqz v0, :cond_3

    if-nez p1, :cond_2

    iget p1, p0, Landroidx/glance/appwidget/protobuf/d;->b:I

    and-int/lit8 p1, p1, 0x7

    const/4 v0, 0x0

    if-eqz p1, :cond_1

    if-eq p1, v1, :cond_0

    invoke-static {}, Landroidx/glance/appwidget/protobuf/InvalidProtocolBufferException;->b()Landroidx/glance/appwidget/protobuf/InvalidProtocolBufferException$InvalidWireTypeException;

    move-result-object p1

    throw p1

    :cond_0
    invoke-virtual {v2}, Lcz;->w()I

    invoke-virtual {v2}, Lcz;->o()J

    throw v0

    :cond_1
    invoke-virtual {v2}, Lcz;->o()J

    throw v0

    :cond_2
    new-instance p1, Ljava/lang/ClassCastException;

    invoke-direct {p1}, Ljava/lang/ClassCastException;-><init>()V

    throw p1

    :cond_3
    iget v0, p0, Landroidx/glance/appwidget/protobuf/d;->b:I

    and-int/lit8 v0, v0, 0x7

    if-eqz v0, :cond_6

    if-ne v0, v1, :cond_5

    invoke-virtual {v2}, Lcz;->w()I

    move-result v0

    invoke-virtual {v2}, Lcz;->b()I

    move-result v1

    add-int/2addr v1, v0

    :cond_4
    invoke-virtual {v2}, Lcz;->o()J

    move-result-wide v3

    invoke-static {v3, v4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    invoke-virtual {v2}, Lcz;->b()I

    move-result v0

    if-lt v0, v1, :cond_4

    invoke-virtual {p0, v1}, Landroidx/glance/appwidget/protobuf/d;->u(I)V

    return-void

    :cond_5
    invoke-static {}, Landroidx/glance/appwidget/protobuf/InvalidProtocolBufferException;->b()Landroidx/glance/appwidget/protobuf/InvalidProtocolBufferException$InvalidWireTypeException;

    move-result-object p1

    throw p1

    :cond_6
    invoke-virtual {v2}, Lcz;->o()J

    move-result-wide v0

    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    invoke-virtual {v2}, Lcz;->c()Z

    move-result v0

    if-eqz v0, :cond_7

    return-void

    :cond_7
    invoke-virtual {v2}, Lcz;->v()I

    move-result v0

    iget v1, p0, Landroidx/glance/appwidget/protobuf/d;->b:I

    if-eq v0, v1, :cond_6

    iput v0, p0, Landroidx/glance/appwidget/protobuf/d;->d:I

    return-void
.end method

.method public final n(Ljava/util/List;)V
    .locals 4

    instance-of v0, p1, Lox0;

    const/4 v1, 0x5

    const/4 v2, 0x2

    iget-object v3, p0, Landroidx/glance/appwidget/protobuf/d;->a:Lcz;

    if-eqz v0, :cond_3

    if-nez p1, :cond_2

    iget p1, p0, Landroidx/glance/appwidget/protobuf/d;->b:I

    and-int/lit8 p1, p1, 0x7

    const/4 v0, 0x0

    if-eq p1, v2, :cond_1

    if-eq p1, v1, :cond_0

    invoke-static {}, Landroidx/glance/appwidget/protobuf/InvalidProtocolBufferException;->b()Landroidx/glance/appwidget/protobuf/InvalidProtocolBufferException$InvalidWireTypeException;

    move-result-object p1

    throw p1

    :cond_0
    invoke-virtual {v3}, Lcz;->p()I

    throw v0

    :cond_1
    invoke-virtual {v3}, Lcz;->w()I

    move-result p1

    invoke-static {p1}, Landroidx/glance/appwidget/protobuf/d;->w(I)V

    invoke-virtual {v3}, Lcz;->p()I

    throw v0

    :cond_2
    new-instance p1, Ljava/lang/ClassCastException;

    invoke-direct {p1}, Ljava/lang/ClassCastException;-><init>()V

    throw p1

    :cond_3
    iget v0, p0, Landroidx/glance/appwidget/protobuf/d;->b:I

    and-int/lit8 v0, v0, 0x7

    if-eq v0, v2, :cond_7

    if-ne v0, v1, :cond_6

    :cond_4
    invoke-virtual {v3}, Lcz;->p()I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    invoke-virtual {v3}, Lcz;->c()Z

    move-result v0

    if-eqz v0, :cond_5

    goto :goto_0

    :cond_5
    invoke-virtual {v3}, Lcz;->v()I

    move-result v0

    iget v1, p0, Landroidx/glance/appwidget/protobuf/d;->b:I

    if-eq v0, v1, :cond_4

    iput v0, p0, Landroidx/glance/appwidget/protobuf/d;->d:I

    return-void

    :cond_6
    invoke-static {}, Landroidx/glance/appwidget/protobuf/InvalidProtocolBufferException;->b()Landroidx/glance/appwidget/protobuf/InvalidProtocolBufferException$InvalidWireTypeException;

    move-result-object p1

    throw p1

    :cond_7
    invoke-virtual {v3}, Lcz;->w()I

    move-result v0

    invoke-static {v0}, Landroidx/glance/appwidget/protobuf/d;->w(I)V

    invoke-virtual {v3}, Lcz;->b()I

    move-result v1

    add-int/2addr v1, v0

    :cond_8
    invoke-virtual {v3}, Lcz;->p()I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    invoke-virtual {v3}, Lcz;->b()I

    move-result v0

    if-lt v0, v1, :cond_8

    :goto_0
    return-void
.end method

.method public final o(Ljava/util/List;)V
    .locals 6

    instance-of v0, p1, LvT0;

    const/4 v1, 0x2

    const/4 v2, 0x1

    iget-object v3, p0, Landroidx/glance/appwidget/protobuf/d;->a:Lcz;

    if-eqz v0, :cond_3

    if-nez p1, :cond_2

    iget p1, p0, Landroidx/glance/appwidget/protobuf/d;->b:I

    and-int/lit8 p1, p1, 0x7

    const/4 v0, 0x0

    if-eq p1, v2, :cond_1

    if-eq p1, v1, :cond_0

    invoke-static {}, Landroidx/glance/appwidget/protobuf/InvalidProtocolBufferException;->b()Landroidx/glance/appwidget/protobuf/InvalidProtocolBufferException$InvalidWireTypeException;

    move-result-object p1

    throw p1

    :cond_0
    invoke-virtual {v3}, Lcz;->w()I

    move-result p1

    invoke-static {p1}, Landroidx/glance/appwidget/protobuf/d;->x(I)V

    invoke-virtual {v3}, Lcz;->q()J

    throw v0

    :cond_1
    invoke-virtual {v3}, Lcz;->q()J

    throw v0

    :cond_2
    new-instance p1, Ljava/lang/ClassCastException;

    invoke-direct {p1}, Ljava/lang/ClassCastException;-><init>()V

    throw p1

    :cond_3
    iget v0, p0, Landroidx/glance/appwidget/protobuf/d;->b:I

    and-int/lit8 v0, v0, 0x7

    if-eq v0, v2, :cond_6

    if-ne v0, v1, :cond_5

    invoke-virtual {v3}, Lcz;->w()I

    move-result v0

    invoke-static {v0}, Landroidx/glance/appwidget/protobuf/d;->x(I)V

    invoke-virtual {v3}, Lcz;->b()I

    move-result v1

    add-int/2addr v1, v0

    :cond_4
    invoke-virtual {v3}, Lcz;->q()J

    move-result-wide v4

    invoke-static {v4, v5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    invoke-virtual {v3}, Lcz;->b()I

    move-result v0

    if-lt v0, v1, :cond_4

    goto :goto_0

    :cond_5
    invoke-static {}, Landroidx/glance/appwidget/protobuf/InvalidProtocolBufferException;->b()Landroidx/glance/appwidget/protobuf/InvalidProtocolBufferException$InvalidWireTypeException;

    move-result-object p1

    throw p1

    :cond_6
    invoke-virtual {v3}, Lcz;->q()J

    move-result-wide v0

    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    invoke-virtual {v3}, Lcz;->c()Z

    move-result v0

    if-eqz v0, :cond_7

    :goto_0
    return-void

    :cond_7
    invoke-virtual {v3}, Lcz;->v()I

    move-result v0

    iget v1, p0, Landroidx/glance/appwidget/protobuf/d;->b:I

    if-eq v0, v1, :cond_6

    iput v0, p0, Landroidx/glance/appwidget/protobuf/d;->d:I

    return-void
.end method

.method public final p(Ljava/util/List;)V
    .locals 3

    instance-of v0, p1, Lox0;

    const/4 v1, 0x2

    iget-object v2, p0, Landroidx/glance/appwidget/protobuf/d;->a:Lcz;

    if-eqz v0, :cond_3

    if-nez p1, :cond_2

    iget p1, p0, Landroidx/glance/appwidget/protobuf/d;->b:I

    and-int/lit8 p1, p1, 0x7

    const/4 v0, 0x0

    if-eqz p1, :cond_1

    if-eq p1, v1, :cond_0

    invoke-static {}, Landroidx/glance/appwidget/protobuf/InvalidProtocolBufferException;->b()Landroidx/glance/appwidget/protobuf/InvalidProtocolBufferException$InvalidWireTypeException;

    move-result-object p1

    throw p1

    :cond_0
    invoke-virtual {v2}, Lcz;->w()I

    invoke-virtual {v2}, Lcz;->r()I

    throw v0

    :cond_1
    invoke-virtual {v2}, Lcz;->r()I

    throw v0

    :cond_2
    new-instance p1, Ljava/lang/ClassCastException;

    invoke-direct {p1}, Ljava/lang/ClassCastException;-><init>()V

    throw p1

    :cond_3
    iget v0, p0, Landroidx/glance/appwidget/protobuf/d;->b:I

    and-int/lit8 v0, v0, 0x7

    if-eqz v0, :cond_6

    if-ne v0, v1, :cond_5

    invoke-virtual {v2}, Lcz;->w()I

    move-result v0

    invoke-virtual {v2}, Lcz;->b()I

    move-result v1

    add-int/2addr v1, v0

    :cond_4
    invoke-virtual {v2}, Lcz;->r()I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    invoke-virtual {v2}, Lcz;->b()I

    move-result v0

    if-lt v0, v1, :cond_4

    invoke-virtual {p0, v1}, Landroidx/glance/appwidget/protobuf/d;->u(I)V

    return-void

    :cond_5
    invoke-static {}, Landroidx/glance/appwidget/protobuf/InvalidProtocolBufferException;->b()Landroidx/glance/appwidget/protobuf/InvalidProtocolBufferException$InvalidWireTypeException;

    move-result-object p1

    throw p1

    :cond_6
    invoke-virtual {v2}, Lcz;->r()I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    invoke-virtual {v2}, Lcz;->c()Z

    move-result v0

    if-eqz v0, :cond_7

    return-void

    :cond_7
    invoke-virtual {v2}, Lcz;->v()I

    move-result v0

    iget v1, p0, Landroidx/glance/appwidget/protobuf/d;->b:I

    if-eq v0, v1, :cond_6

    iput v0, p0, Landroidx/glance/appwidget/protobuf/d;->d:I

    return-void
.end method

.method public final q(Ljava/util/List;)V
    .locals 5

    instance-of v0, p1, LvT0;

    const/4 v1, 0x2

    iget-object v2, p0, Landroidx/glance/appwidget/protobuf/d;->a:Lcz;

    if-eqz v0, :cond_3

    if-nez p1, :cond_2

    iget p1, p0, Landroidx/glance/appwidget/protobuf/d;->b:I

    and-int/lit8 p1, p1, 0x7

    const/4 v0, 0x0

    if-eqz p1, :cond_1

    if-eq p1, v1, :cond_0

    invoke-static {}, Landroidx/glance/appwidget/protobuf/InvalidProtocolBufferException;->b()Landroidx/glance/appwidget/protobuf/InvalidProtocolBufferException$InvalidWireTypeException;

    move-result-object p1

    throw p1

    :cond_0
    invoke-virtual {v2}, Lcz;->w()I

    invoke-virtual {v2}, Lcz;->s()J

    throw v0

    :cond_1
    invoke-virtual {v2}, Lcz;->s()J

    throw v0

    :cond_2
    new-instance p1, Ljava/lang/ClassCastException;

    invoke-direct {p1}, Ljava/lang/ClassCastException;-><init>()V

    throw p1

    :cond_3
    iget v0, p0, Landroidx/glance/appwidget/protobuf/d;->b:I

    and-int/lit8 v0, v0, 0x7

    if-eqz v0, :cond_6

    if-ne v0, v1, :cond_5

    invoke-virtual {v2}, Lcz;->w()I

    move-result v0

    invoke-virtual {v2}, Lcz;->b()I

    move-result v1

    add-int/2addr v1, v0

    :cond_4
    invoke-virtual {v2}, Lcz;->s()J

    move-result-wide v3

    invoke-static {v3, v4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    invoke-virtual {v2}, Lcz;->b()I

    move-result v0

    if-lt v0, v1, :cond_4

    invoke-virtual {p0, v1}, Landroidx/glance/appwidget/protobuf/d;->u(I)V

    return-void

    :cond_5
    invoke-static {}, Landroidx/glance/appwidget/protobuf/InvalidProtocolBufferException;->b()Landroidx/glance/appwidget/protobuf/InvalidProtocolBufferException$InvalidWireTypeException;

    move-result-object p1

    throw p1

    :cond_6
    invoke-virtual {v2}, Lcz;->s()J

    move-result-wide v0

    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    invoke-virtual {v2}, Lcz;->c()Z

    move-result v0

    if-eqz v0, :cond_7

    return-void

    :cond_7
    invoke-virtual {v2}, Lcz;->v()I

    move-result v0

    iget v1, p0, Landroidx/glance/appwidget/protobuf/d;->b:I

    if-eq v0, v1, :cond_6

    iput v0, p0, Landroidx/glance/appwidget/protobuf/d;->d:I

    return-void
.end method

.method public final r(Ljava/util/List;Z)V
    .locals 4

    iget v0, p0, Landroidx/glance/appwidget/protobuf/d;->b:I

    and-int/lit8 v0, v0, 0x7

    const/4 v1, 0x2

    if-ne v0, v1, :cond_5

    instance-of v0, p1, LJM0;

    iget-object v2, p0, Landroidx/glance/appwidget/protobuf/d;->a:Lcz;

    if-eqz v0, :cond_2

    if-nez p2, :cond_2

    move-object v0, p1

    check-cast v0, LJM0;

    :cond_0
    invoke-virtual {p0}, Landroidx/glance/appwidget/protobuf/d;->e()Lqs;

    move-result-object p1

    invoke-interface {v0, p1}, LJM0;->I(Lqs;)V

    invoke-virtual {v2}, Lcz;->c()Z

    move-result p1

    if-eqz p1, :cond_1

    goto :goto_1

    :cond_1
    invoke-virtual {v2}, Lcz;->v()I

    move-result p1

    iget p2, p0, Landroidx/glance/appwidget/protobuf/d;->b:I

    if-eq p1, p2, :cond_0

    iput p1, p0, Landroidx/glance/appwidget/protobuf/d;->d:I

    return-void

    :cond_2
    if-eqz p2, :cond_3

    invoke-virtual {p0, v1}, Landroidx/glance/appwidget/protobuf/d;->v(I)V

    invoke-virtual {v2}, Lcz;->u()Ljava/lang/String;

    move-result-object v0

    goto :goto_0

    :cond_3
    invoke-virtual {p0, v1}, Landroidx/glance/appwidget/protobuf/d;->v(I)V

    invoke-virtual {v2}, Lcz;->t()Ljava/lang/String;

    move-result-object v0

    :goto_0
    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    invoke-virtual {v2}, Lcz;->c()Z

    move-result v0

    if-eqz v0, :cond_4

    :goto_1
    return-void

    :cond_4
    invoke-virtual {v2}, Lcz;->v()I

    move-result v0

    iget v3, p0, Landroidx/glance/appwidget/protobuf/d;->b:I

    if-eq v0, v3, :cond_2

    iput v0, p0, Landroidx/glance/appwidget/protobuf/d;->d:I

    return-void

    :cond_5
    invoke-static {}, Landroidx/glance/appwidget/protobuf/InvalidProtocolBufferException;->b()Landroidx/glance/appwidget/protobuf/InvalidProtocolBufferException$InvalidWireTypeException;

    move-result-object p1

    throw p1
.end method

.method public final s(Ljava/util/List;)V
    .locals 3

    instance-of v0, p1, Lox0;

    const/4 v1, 0x2

    iget-object v2, p0, Landroidx/glance/appwidget/protobuf/d;->a:Lcz;

    if-eqz v0, :cond_3

    if-nez p1, :cond_2

    iget p1, p0, Landroidx/glance/appwidget/protobuf/d;->b:I

    and-int/lit8 p1, p1, 0x7

    const/4 v0, 0x0

    if-eqz p1, :cond_1

    if-eq p1, v1, :cond_0

    invoke-static {}, Landroidx/glance/appwidget/protobuf/InvalidProtocolBufferException;->b()Landroidx/glance/appwidget/protobuf/InvalidProtocolBufferException$InvalidWireTypeException;

    move-result-object p1

    throw p1

    :cond_0
    invoke-virtual {v2}, Lcz;->w()I

    invoke-virtual {v2}, Lcz;->w()I

    throw v0

    :cond_1
    invoke-virtual {v2}, Lcz;->w()I

    throw v0

    :cond_2
    new-instance p1, Ljava/lang/ClassCastException;

    invoke-direct {p1}, Ljava/lang/ClassCastException;-><init>()V

    throw p1

    :cond_3
    iget v0, p0, Landroidx/glance/appwidget/protobuf/d;->b:I

    and-int/lit8 v0, v0, 0x7

    if-eqz v0, :cond_6

    if-ne v0, v1, :cond_5

    invoke-virtual {v2}, Lcz;->w()I

    move-result v0

    invoke-virtual {v2}, Lcz;->b()I

    move-result v1

    add-int/2addr v1, v0

    :cond_4
    invoke-virtual {v2}, Lcz;->w()I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    invoke-virtual {v2}, Lcz;->b()I

    move-result v0

    if-lt v0, v1, :cond_4

    invoke-virtual {p0, v1}, Landroidx/glance/appwidget/protobuf/d;->u(I)V

    return-void

    :cond_5
    invoke-static {}, Landroidx/glance/appwidget/protobuf/InvalidProtocolBufferException;->b()Landroidx/glance/appwidget/protobuf/InvalidProtocolBufferException$InvalidWireTypeException;

    move-result-object p1

    throw p1

    :cond_6
    invoke-virtual {v2}, Lcz;->w()I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    invoke-virtual {v2}, Lcz;->c()Z

    move-result v0

    if-eqz v0, :cond_7

    return-void

    :cond_7
    invoke-virtual {v2}, Lcz;->v()I

    move-result v0

    iget v1, p0, Landroidx/glance/appwidget/protobuf/d;->b:I

    if-eq v0, v1, :cond_6

    iput v0, p0, Landroidx/glance/appwidget/protobuf/d;->d:I

    return-void
.end method

.method public final t(Ljava/util/List;)V
    .locals 5

    instance-of v0, p1, LvT0;

    const/4 v1, 0x2

    iget-object v2, p0, Landroidx/glance/appwidget/protobuf/d;->a:Lcz;

    if-eqz v0, :cond_3

    if-nez p1, :cond_2

    iget p1, p0, Landroidx/glance/appwidget/protobuf/d;->b:I

    and-int/lit8 p1, p1, 0x7

    const/4 v0, 0x0

    if-eqz p1, :cond_1

    if-eq p1, v1, :cond_0

    invoke-static {}, Landroidx/glance/appwidget/protobuf/InvalidProtocolBufferException;->b()Landroidx/glance/appwidget/protobuf/InvalidProtocolBufferException$InvalidWireTypeException;

    move-result-object p1

    throw p1

    :cond_0
    invoke-virtual {v2}, Lcz;->w()I

    invoke-virtual {v2}, Lcz;->x()J

    throw v0

    :cond_1
    invoke-virtual {v2}, Lcz;->x()J

    throw v0

    :cond_2
    new-instance p1, Ljava/lang/ClassCastException;

    invoke-direct {p1}, Ljava/lang/ClassCastException;-><init>()V

    throw p1

    :cond_3
    iget v0, p0, Landroidx/glance/appwidget/protobuf/d;->b:I

    and-int/lit8 v0, v0, 0x7

    if-eqz v0, :cond_6

    if-ne v0, v1, :cond_5

    invoke-virtual {v2}, Lcz;->w()I

    move-result v0

    invoke-virtual {v2}, Lcz;->b()I

    move-result v1

    add-int/2addr v1, v0

    :cond_4
    invoke-virtual {v2}, Lcz;->x()J

    move-result-wide v3

    invoke-static {v3, v4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    invoke-virtual {v2}, Lcz;->b()I

    move-result v0

    if-lt v0, v1, :cond_4

    invoke-virtual {p0, v1}, Landroidx/glance/appwidget/protobuf/d;->u(I)V

    return-void

    :cond_5
    invoke-static {}, Landroidx/glance/appwidget/protobuf/InvalidProtocolBufferException;->b()Landroidx/glance/appwidget/protobuf/InvalidProtocolBufferException$InvalidWireTypeException;

    move-result-object p1

    throw p1

    :cond_6
    invoke-virtual {v2}, Lcz;->x()J

    move-result-wide v0

    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    invoke-virtual {v2}, Lcz;->c()Z

    move-result v0

    if-eqz v0, :cond_7

    return-void

    :cond_7
    invoke-virtual {v2}, Lcz;->v()I

    move-result v0

    iget v1, p0, Landroidx/glance/appwidget/protobuf/d;->b:I

    if-eq v0, v1, :cond_6

    iput v0, p0, Landroidx/glance/appwidget/protobuf/d;->d:I

    return-void
.end method

.method public final u(I)V
    .locals 1

    iget-object v0, p0, Landroidx/glance/appwidget/protobuf/d;->a:Lcz;

    invoke-virtual {v0}, Lcz;->b()I

    move-result v0

    if-ne v0, p1, :cond_0

    return-void

    :cond_0
    invoke-static {}, Landroidx/glance/appwidget/protobuf/InvalidProtocolBufferException;->e()Landroidx/glance/appwidget/protobuf/InvalidProtocolBufferException;

    move-result-object p1

    throw p1
.end method

.method public final v(I)V
    .locals 1

    iget v0, p0, Landroidx/glance/appwidget/protobuf/d;->b:I

    and-int/lit8 v0, v0, 0x7

    if-ne v0, p1, :cond_0

    return-void

    :cond_0
    invoke-static {}, Landroidx/glance/appwidget/protobuf/InvalidProtocolBufferException;->b()Landroidx/glance/appwidget/protobuf/InvalidProtocolBufferException$InvalidWireTypeException;

    move-result-object p1

    throw p1
.end method
