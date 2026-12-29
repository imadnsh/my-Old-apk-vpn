.class public final Lcom/google/protobuf/h;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LoM1;


# instance fields
.field public final a:LZZ0;

.field public final b:Lcom/google/protobuf/k;

.field public final c:La50;


# direct methods
.method public constructor <init>(Lcom/google/protobuf/k;La50;LZZ0;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/google/protobuf/h;->b:Lcom/google/protobuf/k;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object p2, p0, Lcom/google/protobuf/h;->c:La50;

    iput-object p3, p0, Lcom/google/protobuf/h;->a:LZZ0;

    return-void
.end method


# virtual methods
.method public final a()Ljava/lang/Object;
    .locals 2

    iget-object v0, p0, Lcom/google/protobuf/h;->a:LZZ0;

    instance-of v1, v0, Lcom/google/protobuf/e;

    if-eqz v1, :cond_0

    check-cast v0, Lcom/google/protobuf/e;

    invoke-virtual {v0}, Lcom/google/protobuf/e;->newMutableInstance()Lcom/google/protobuf/e;

    move-result-object v0

    return-object v0

    :cond_0
    invoke-interface {v0}, LZZ0;->newBuilderForType()LYZ0;

    move-result-object v0

    invoke-interface {v0}, LYZ0;->buildPartial()LZZ0;

    move-result-object v0

    return-object v0
.end method

.method public final b(Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 1

    iget-object v0, p0, Lcom/google/protobuf/h;->b:Lcom/google/protobuf/k;

    invoke-static {v0, p1, p2}, Lcom/google/protobuf/i;->k(Lcom/google/protobuf/k;Ljava/lang/Object;Ljava/lang/Object;)V

    return-void
.end method

.method public final c(Ljava/lang/Object;)V
    .locals 2

    iget-object v0, p0, Lcom/google/protobuf/h;->b:Lcom/google/protobuf/k;

    check-cast v0, Lcom/google/protobuf/m;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-object v0, p1

    check-cast v0, Lcom/google/protobuf/e;

    iget-object v0, v0, Lcom/google/protobuf/e;->unknownFields:Lcom/google/protobuf/l;

    iget-boolean v1, v0, Lcom/google/protobuf/l;->e:Z

    if-eqz v1, :cond_0

    const/4 v1, 0x0

    iput-boolean v1, v0, Lcom/google/protobuf/l;->e:Z

    :cond_0
    iget-object v0, p0, Lcom/google/protobuf/h;->c:La50;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {p1}, LGD0;->s(Ljava/lang/Object;)V

    const/4 p1, 0x0

    throw p1
.end method

.method public final d(Ljava/lang/Object;)Z
    .locals 1

    iget-object v0, p0, Lcom/google/protobuf/h;->c:La50;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {p1}, LGD0;->s(Ljava/lang/Object;)V

    const/4 p1, 0x0

    throw p1
.end method

.method public final e(Ljava/lang/Object;LQ71;)V
    .locals 0

    iget-object p2, p0, Lcom/google/protobuf/h;->c:La50;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {p1}, LGD0;->s(Ljava/lang/Object;)V

    const/4 p1, 0x0

    throw p1
.end method

.method public final f(Ljava/lang/Object;Lcom/google/protobuf/d;LW40;)V
    .locals 0

    iget-object p2, p0, Lcom/google/protobuf/h;->b:Lcom/google/protobuf/k;

    invoke-virtual {p2, p1}, Lcom/google/protobuf/k;->a(Ljava/lang/Object;)Lcom/google/protobuf/l;

    iget-object p2, p0, Lcom/google/protobuf/h;->c:La50;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance p1, Ljava/lang/ClassCastException;

    invoke-direct {p1}, Ljava/lang/ClassCastException;-><init>()V

    throw p1
.end method

.method public final g(Lcom/google/protobuf/e;)I
    .locals 1

    iget-object v0, p0, Lcom/google/protobuf/h;->b:Lcom/google/protobuf/k;

    check-cast v0, Lcom/google/protobuf/m;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object p1, p1, Lcom/google/protobuf/e;->unknownFields:Lcom/google/protobuf/l;

    invoke-virtual {p1}, Lcom/google/protobuf/l;->hashCode()I

    move-result p1

    return p1
.end method

.method public final h(Lcom/google/protobuf/e;)I
    .locals 7

    iget-object v0, p0, Lcom/google/protobuf/h;->b:Lcom/google/protobuf/k;

    check-cast v0, Lcom/google/protobuf/m;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object p1, p1, Lcom/google/protobuf/e;->unknownFields:Lcom/google/protobuf/l;

    iget v0, p1, Lcom/google/protobuf/l;->d:I

    const/4 v1, -0x1

    if-eq v0, v1, :cond_0

    return v0

    :cond_0
    const/4 v0, 0x0

    move v1, v0

    :goto_0
    iget v2, p1, Lcom/google/protobuf/l;->a:I

    if-ge v0, v2, :cond_1

    iget-object v2, p1, Lcom/google/protobuf/l;->b:[I

    aget v2, v2, v0

    const/4 v3, 0x3

    ushr-int/2addr v2, v3

    iget-object v4, p1, Lcom/google/protobuf/l;->c:[Ljava/lang/Object;

    aget-object v4, v4, v0

    check-cast v4, Lus;

    const/4 v5, 0x1

    invoke-static {v5}, Ljz;->Q0(I)I

    move-result v5

    const/4 v6, 0x2

    mul-int/2addr v5, v6

    invoke-static {v6}, Ljz;->Q0(I)I

    move-result v6

    invoke-static {v2}, Ljz;->R0(I)I

    move-result v2

    add-int/2addr v2, v6

    add-int/2addr v2, v5

    invoke-static {v3, v4}, Ljz;->M0(ILus;)I

    move-result v3

    add-int/2addr v3, v2

    add-int/2addr v1, v3

    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_1
    iput v1, p1, Lcom/google/protobuf/l;->d:I

    return v1
.end method

.method public final i(Lcom/google/protobuf/e;Lcom/google/protobuf/e;)Z
    .locals 1

    iget-object v0, p0, Lcom/google/protobuf/h;->b:Lcom/google/protobuf/k;

    check-cast v0, Lcom/google/protobuf/m;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object p1, p1, Lcom/google/protobuf/e;->unknownFields:Lcom/google/protobuf/l;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object p2, p2, Lcom/google/protobuf/e;->unknownFields:Lcom/google/protobuf/l;

    invoke-virtual {p1, p2}, Lcom/google/protobuf/l;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_0

    const/4 p1, 0x0

    return p1

    :cond_0
    const/4 p1, 0x1

    return p1
.end method

.method public final j(Ljava/lang/Object;[BIILQh;)V
    .locals 0

    move-object p2, p1

    check-cast p2, Lcom/google/protobuf/e;

    iget-object p3, p2, Lcom/google/protobuf/e;->unknownFields:Lcom/google/protobuf/l;

    sget-object p4, Lcom/google/protobuf/l;->f:Lcom/google/protobuf/l;

    if-ne p3, p4, :cond_0

    new-instance p3, Lcom/google/protobuf/l;

    invoke-direct {p3}, Lcom/google/protobuf/l;-><init>()V

    iput-object p3, p2, Lcom/google/protobuf/e;->unknownFields:Lcom/google/protobuf/l;

    :cond_0
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance p1, Ljava/lang/ClassCastException;

    invoke-direct {p1}, Ljava/lang/ClassCastException;-><init>()V

    throw p1
.end method
