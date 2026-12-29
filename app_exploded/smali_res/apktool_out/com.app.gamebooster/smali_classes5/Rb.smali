.class public final LRb;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LVb;


# instance fields
.field public final a:LOb;

.field public final b:LOb;


# direct methods
.method public constructor <init>(LOb;LOb;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LRb;->a:LOb;

    iput-object p2, p0, LRb;->b:LOb;

    return-void
.end method


# virtual methods
.method public final l0()Lxm;
    .locals 3

    new-instance v0, LEY1;

    iget-object v1, p0, LRb;->a:LOb;

    invoke-virtual {v1}, LOb;->F0()Ls90;

    move-result-object v1

    iget-object v2, p0, LRb;->b:LOb;

    invoke-virtual {v2}, LOb;->F0()Ls90;

    move-result-object v2

    invoke-direct {v0, v1, v2}, LEY1;-><init>(Ls90;Ls90;)V

    return-object v0
.end method

.method public final o0()Ljava/util/List;
    .locals 2

    new-instance v0, Ljava/lang/UnsupportedOperationException;

    const-string v1, "Cannot call getKeyframes on AnimatableSplitDimensionPathValue."

    invoke-direct {v0, v1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public final r0()Z
    .locals 1

    iget-object v0, p0, LRb;->a:LOb;

    invoke-virtual {v0}, LA;->r0()Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, LRb;->b:LOb;

    invoke-virtual {v0}, LA;->r0()Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method
