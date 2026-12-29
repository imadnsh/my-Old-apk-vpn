.class public final LEI1;
.super Lkw;
.source "SourceFile"


# virtual methods
.method public final a(Ljava/util/ArrayList;)V
    .locals 1

    const-string v0, "drawingOperations"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-boolean v0, p0, Lkw;->a:Z

    if-nez v0, :cond_0

    return-void

    :cond_0
    invoke-static {p1}, Ljava/util/Collections;->reverse(Ljava/util/List;)V

    return-void
.end method
