.class public final LZ22;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lr50;


# instance fields
.field public final a:Lr50;

.field public final b:LRP;

.field public final c:Landroid/util/SparseArray;


# direct methods
.method public constructor <init>(Lr50;LRP;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LZ22;->a:Lr50;

    iput-object p2, p0, LZ22;->b:LRP;

    new-instance p1, Landroid/util/SparseArray;

    invoke-direct {p1}, Landroid/util/SparseArray;-><init>()V

    iput-object p1, p0, LZ22;->c:Landroid/util/SparseArray;

    return-void
.end method


# virtual methods
.method public final h(LVO1;)V
    .locals 1

    iget-object v0, p0, LZ22;->a:Lr50;

    invoke-interface {v0, p1}, Lr50;->h(LVO1;)V

    return-void
.end method

.method public final k()V
    .locals 1

    iget-object v0, p0, LZ22;->a:Lr50;

    invoke-interface {v0}, Lr50;->k()V

    return-void
.end method

.method public final n(II)LYc2;
    .locals 3

    const/4 v0, 0x3

    iget-object v1, p0, LZ22;->a:Lr50;

    if-eq p2, v0, :cond_0

    invoke-interface {v1, p1, p2}, Lr50;->n(II)LYc2;

    move-result-object p1

    return-object p1

    :cond_0
    iget-object v0, p0, LZ22;->c:Landroid/util/SparseArray;

    invoke-virtual {v0, p1}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, La32;

    if-eqz v2, :cond_1

    return-object v2

    :cond_1
    new-instance v2, La32;

    invoke-interface {v1, p1, p2}, Lr50;->n(II)LYc2;

    move-result-object p2

    iget-object v1, p0, LZ22;->b:LRP;

    invoke-direct {v2, p2, v1}, La32;-><init>(LYc2;LRP;)V

    invoke-virtual {v0, p1, v2}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    return-object v2
.end method
