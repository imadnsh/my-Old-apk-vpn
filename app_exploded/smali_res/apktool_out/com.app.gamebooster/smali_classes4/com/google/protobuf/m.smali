.class public final Lcom/google/protobuf/m;
.super Lcom/google/protobuf/k;
.source "SourceFile"


# virtual methods
.method public final a(Ljava/lang/Object;)Lcom/google/protobuf/l;
    .locals 2

    check-cast p1, Lcom/google/protobuf/e;

    iget-object v0, p1, Lcom/google/protobuf/e;->unknownFields:Lcom/google/protobuf/l;

    sget-object v1, Lcom/google/protobuf/l;->f:Lcom/google/protobuf/l;

    if-ne v0, v1, :cond_0

    new-instance v0, Lcom/google/protobuf/l;

    invoke-direct {v0}, Lcom/google/protobuf/l;-><init>()V

    iput-object v0, p1, Lcom/google/protobuf/e;->unknownFields:Lcom/google/protobuf/l;

    :cond_0
    return-object v0
.end method
