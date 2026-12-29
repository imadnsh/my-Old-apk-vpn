.class public abstract LHf0;
.super LC1;
.source "SourceFile"


# instance fields
.field private final defaultInstance:Lcom/google/protobuf/e;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/protobuf/e;"
        }
    .end annotation
.end field

.field protected instance:Lcom/google/protobuf/e;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/protobuf/e;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/google/protobuf/e;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LHf0;->defaultInstance:Lcom/google/protobuf/e;

    invoke-virtual {p1}, Lcom/google/protobuf/e;->isMutable()Z

    move-result v0

    if-nez v0, :cond_0

    invoke-virtual {p1}, Lcom/google/protobuf/e;->newMutableInstance()Lcom/google/protobuf/e;

    move-result-object p1

    iput-object p1, p0, LHf0;->instance:Lcom/google/protobuf/e;

    return-void

    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string v0, "Default instance must be immutable."

    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method


# virtual methods
.method public bridge synthetic build()LZZ0;
    .locals 1

    .line 1
    invoke-virtual {p0}, LHf0;->build()Lcom/google/protobuf/e;

    move-result-object v0

    return-object v0
.end method

.method public final build()Lcom/google/protobuf/e;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/google/protobuf/e;"
        }
    .end annotation

    .line 2
    invoke-virtual {p0}, LHf0;->buildPartial()Lcom/google/protobuf/e;

    move-result-object v0

    .line 3
    invoke-virtual {v0}, Lcom/google/protobuf/e;->isInitialized()Z

    move-result v1

    if-eqz v1, :cond_0

    return-object v0

    .line 4
    :cond_0
    invoke-static {v0}, LC1;->newUninitializedMessageException(LZZ0;)Lcom/google/protobuf/UninitializedMessageException;

    move-result-object v0

    throw v0
.end method

.method public bridge synthetic buildPartial()LZZ0;
    .locals 1

    .line 1
    invoke-virtual {p0}, LHf0;->buildPartial()Lcom/google/protobuf/e;

    move-result-object v0

    return-object v0
.end method

.method public buildPartial()Lcom/google/protobuf/e;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/google/protobuf/e;"
        }
    .end annotation

    .line 2
    iget-object v0, p0, LHf0;->instance:Lcom/google/protobuf/e;

    invoke-virtual {v0}, Lcom/google/protobuf/e;->isMutable()Z

    move-result v0

    if-nez v0, :cond_0

    .line 3
    iget-object v0, p0, LHf0;->instance:Lcom/google/protobuf/e;

    return-object v0

    .line 4
    :cond_0
    iget-object v0, p0, LHf0;->instance:Lcom/google/protobuf/e;

    invoke-virtual {v0}, Lcom/google/protobuf/e;->makeImmutable()V

    .line 5
    iget-object v0, p0, LHf0;->instance:Lcom/google/protobuf/e;

    return-object v0
.end method

.method public final clear()LHf0;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LHf0;"
        }
    .end annotation

    .line 2
    iget-object v0, p0, LHf0;->defaultInstance:Lcom/google/protobuf/e;

    invoke-virtual {v0}, Lcom/google/protobuf/e;->isMutable()Z

    move-result v0

    if-nez v0, :cond_0

    .line 3
    iget-object v0, p0, LHf0;->defaultInstance:Lcom/google/protobuf/e;

    invoke-virtual {v0}, Lcom/google/protobuf/e;->newMutableInstance()Lcom/google/protobuf/e;

    move-result-object v0

    .line 4
    iput-object v0, p0, LHf0;->instance:Lcom/google/protobuf/e;

    return-object p0

    .line 5
    :cond_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    const-string v1, "Default instance must be immutable."

    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public bridge synthetic clear()LYZ0;
    .locals 1

    .line 1
    invoke-virtual {p0}, LHf0;->clear()LHf0;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic clone()LC1;
    .locals 1

    .line 1
    invoke-virtual {p0}, LHf0;->clone()LHf0;

    move-result-object v0

    return-object v0
.end method

.method public clone()LHf0;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LHf0;"
        }
    .end annotation

    .line 4
    invoke-virtual {p0}, LHf0;->getDefaultInstanceForType()Lcom/google/protobuf/e;

    move-result-object v0

    invoke-virtual {v0}, Lcom/google/protobuf/e;->newBuilderForType()LHf0;

    move-result-object v0

    .line 5
    invoke-virtual {p0}, LHf0;->buildPartial()Lcom/google/protobuf/e;

    move-result-object v1

    iput-object v1, v0, LHf0;->instance:Lcom/google/protobuf/e;

    return-object v0
.end method

.method public bridge synthetic clone()LYZ0;
    .locals 1

    .line 2
    invoke-virtual {p0}, LHf0;->clone()LHf0;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic clone()Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/CloneNotSupportedException;
        }
    .end annotation

    .line 3
    invoke-virtual {p0}, LHf0;->clone()LHf0;

    move-result-object v0

    return-object v0
.end method

.method public final copyOnWrite()V
    .locals 1

    iget-object v0, p0, LHf0;->instance:Lcom/google/protobuf/e;

    invoke-virtual {v0}, Lcom/google/protobuf/e;->isMutable()Z

    move-result v0

    if-nez v0, :cond_0

    invoke-virtual {p0}, LHf0;->copyOnWriteInternal()V

    :cond_0
    return-void
.end method

.method public copyOnWriteInternal()V
    .locals 3

    iget-object v0, p0, LHf0;->defaultInstance:Lcom/google/protobuf/e;

    invoke-virtual {v0}, Lcom/google/protobuf/e;->newMutableInstance()Lcom/google/protobuf/e;

    move-result-object v0

    iget-object v1, p0, LHf0;->instance:Lcom/google/protobuf/e;

    sget-object v2, LYu1;->c:LYu1;

    invoke-virtual {v2, v0}, LYu1;->b(Ljava/lang/Object;)LoM1;

    move-result-object v2

    invoke-interface {v2, v0, v1}, LoM1;->b(Ljava/lang/Object;Ljava/lang/Object;)V

    iput-object v0, p0, LHf0;->instance:Lcom/google/protobuf/e;

    return-void
.end method

.method public bridge synthetic getDefaultInstanceForType()LZZ0;
    .locals 1

    .line 1
    invoke-virtual {p0}, LHf0;->getDefaultInstanceForType()Lcom/google/protobuf/e;

    move-result-object v0

    return-object v0
.end method

.method public getDefaultInstanceForType()Lcom/google/protobuf/e;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/google/protobuf/e;"
        }
    .end annotation

    .line 2
    iget-object v0, p0, LHf0;->defaultInstance:Lcom/google/protobuf/e;

    return-object v0
.end method

.method public bridge synthetic internalMergeFrom(LE1;)LC1;
    .locals 0

    .line 1
    check-cast p1, Lcom/google/protobuf/e;

    invoke-virtual {p0, p1}, LHf0;->internalMergeFrom(Lcom/google/protobuf/e;)LHf0;

    move-result-object p1

    return-object p1
.end method

.method public internalMergeFrom(Lcom/google/protobuf/e;)LHf0;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/google/protobuf/e;",
            ")",
            "LHf0;"
        }
    .end annotation

    .line 2
    invoke-virtual {p0, p1}, LHf0;->mergeFrom(Lcom/google/protobuf/e;)LHf0;

    move-result-object p1

    return-object p1
.end method

.method public final isInitialized()Z
    .locals 2

    iget-object v0, p0, LHf0;->instance:Lcom/google/protobuf/e;

    const/4 v1, 0x0

    invoke-static {v0, v1}, Lcom/google/protobuf/e;->isInitialized(Lcom/google/protobuf/e;Z)Z

    move-result v0

    return v0
.end method

.method public bridge synthetic mergeFrom(Ldz;LW40;)LC1;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, LHf0;->mergeFrom(Ldz;LW40;)LHf0;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic mergeFrom([BII)LC1;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/protobuf/InvalidProtocolBufferException;
        }
    .end annotation

    .line 2
    invoke-virtual {p0, p1, p2, p3}, LHf0;->mergeFrom([BII)LHf0;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic mergeFrom([BIILW40;)LC1;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/protobuf/InvalidProtocolBufferException;
        }
    .end annotation

    .line 3
    invoke-virtual {p0, p1, p2, p3, p4}, LHf0;->mergeFrom([BIILW40;)LHf0;

    move-result-object p1

    return-object p1
.end method

.method public mergeFrom(Lcom/google/protobuf/e;)LHf0;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/google/protobuf/e;",
            ")",
            "LHf0;"
        }
    .end annotation

    .line 7
    invoke-virtual {p0}, LHf0;->getDefaultInstanceForType()Lcom/google/protobuf/e;

    move-result-object v0

    invoke-virtual {v0, p1}, Lcom/google/protobuf/e;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    return-object p0

    .line 8
    :cond_0
    invoke-virtual {p0}, LHf0;->copyOnWrite()V

    .line 9
    iget-object v0, p0, LHf0;->instance:Lcom/google/protobuf/e;

    .line 10
    sget-object v1, LYu1;->c:LYu1;

    .line 11
    invoke-virtual {v1, v0}, LYu1;->b(Ljava/lang/Object;)LoM1;

    move-result-object v1

    invoke-interface {v1, v0, p1}, LoM1;->b(Ljava/lang/Object;Ljava/lang/Object;)V

    return-object p0
.end method

.method public mergeFrom(Ldz;LW40;)LHf0;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ldz;",
            "LW40;",
            ")",
            "LHf0;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 19
    invoke-virtual {p0}, LHf0;->copyOnWrite()V

    .line 20
    :try_start_0
    sget-object v0, LYu1;->c:LYu1;

    .line 21
    iget-object v1, p0, LHf0;->instance:Lcom/google/protobuf/e;

    invoke-virtual {v0, v1}, LYu1;->b(Ljava/lang/Object;)LoM1;

    move-result-object v0

    iget-object v1, p0, LHf0;->instance:Lcom/google/protobuf/e;

    .line 22
    iget-object v2, p1, Ldz;->b:Lcom/google/protobuf/d;

    if-eqz v2, :cond_0

    goto :goto_0

    .line 23
    :cond_0
    new-instance v2, Lcom/google/protobuf/d;

    invoke-direct {v2, p1}, Lcom/google/protobuf/d;-><init>(Ldz;)V

    .line 24
    :goto_0
    invoke-interface {v0, v1, v2, p2}, LoM1;->f(Ljava/lang/Object;Lcom/google/protobuf/d;LW40;)V
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    return-object p0

    :catch_0
    move-exception p1

    .line 25
    invoke-virtual {p1}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    move-result-object p2

    instance-of p2, p2, Ljava/io/IOException;

    if-eqz p2, :cond_1

    .line 26
    invoke-virtual {p1}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    move-result-object p1

    check-cast p1, Ljava/io/IOException;

    throw p1

    .line 27
    :cond_1
    throw p1
.end method

.method public mergeFrom([BII)LHf0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([BII)",
            "LHf0;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/protobuf/InvalidProtocolBufferException;
        }
    .end annotation

    .line 18
    invoke-static {}, LW40;->a()LW40;

    move-result-object v0

    invoke-virtual {p0, p1, p2, p3, v0}, LHf0;->mergeFrom([BIILW40;)LHf0;

    move-result-object p1

    return-object p1
.end method

.method public mergeFrom([BIILW40;)LHf0;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([BII",
            "LW40;",
            ")",
            "LHf0;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/protobuf/InvalidProtocolBufferException;
        }
    .end annotation

    .line 12
    invoke-virtual {p0}, LHf0;->copyOnWrite()V

    .line 13
    :try_start_0
    sget-object v0, LYu1;->c:LYu1;

    .line 14
    iget-object v1, p0, LHf0;->instance:Lcom/google/protobuf/e;

    invoke-virtual {v0, v1}, LYu1;->b(Ljava/lang/Object;)LoM1;

    move-result-object v2

    iget-object v3, p0, LHf0;->instance:Lcom/google/protobuf/e;

    add-int v6, p2, p3

    new-instance v7, LQh;

    invoke-direct {v7, p4}, LQh;-><init>(LW40;)V

    move-object v4, p1

    move v5, p2

    invoke-interface/range {v2 .. v7}, LoM1;->j(Ljava/lang/Object;[BIILQh;)V
    :try_end_0
    .catch Lcom/google/protobuf/InvalidProtocolBufferException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/IndexOutOfBoundsException; {:try_start_0 .. :try_end_0} :catch_2
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    return-object p0

    :catch_0
    move-exception v0

    move-object p1, v0

    goto :goto_0

    :catch_1
    move-exception v0

    move-object p1, v0

    goto :goto_1

    .line 15
    :goto_0
    new-instance p2, Ljava/lang/RuntimeException;

    const-string p3, "Reading from byte array should not throw IOException."

    invoke-direct {p2, p3, p1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw p2

    .line 16
    :catch_2
    invoke-static {}, Lcom/google/protobuf/InvalidProtocolBufferException;->g()Lcom/google/protobuf/InvalidProtocolBufferException;

    move-result-object p1

    throw p1

    .line 17
    :goto_1
    throw p1
.end method

.method public bridge synthetic mergeFrom(Ldz;LW40;)LYZ0;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 4
    invoke-virtual {p0, p1, p2}, LHf0;->mergeFrom(Ldz;LW40;)LHf0;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic mergeFrom([BII)LYZ0;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/protobuf/InvalidProtocolBufferException;
        }
    .end annotation

    .line 5
    invoke-virtual {p0, p1, p2, p3}, LHf0;->mergeFrom([BII)LHf0;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic mergeFrom([BIILW40;)LYZ0;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/protobuf/InvalidProtocolBufferException;
        }
    .end annotation

    .line 6
    invoke-virtual {p0, p1, p2, p3, p4}, LHf0;->mergeFrom([BIILW40;)LHf0;

    move-result-object p1

    return-object p1
.end method
