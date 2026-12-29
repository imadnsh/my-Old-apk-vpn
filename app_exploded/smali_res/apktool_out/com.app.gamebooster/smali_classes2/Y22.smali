.class public final LY22;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lo50;


# instance fields
.field public final a:Lo50;

.field public final b:LRP;

.field public c:LZ22;


# direct methods
.method public constructor <init>(Lo50;LRP;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LY22;->a:Lo50;

    iput-object p2, p0, LY22;->b:LRP;

    return-void
.end method


# virtual methods
.method public final a(Lp50;LE80;)I
    .locals 1

    iget-object v0, p0, LY22;->a:Lo50;

    invoke-interface {v0, p1, p2}, Lo50;->a(Lp50;LE80;)I

    move-result p1

    return p1
.end method

.method public final b(Lp50;)Z
    .locals 1

    iget-object v0, p0, LY22;->a:Lo50;

    invoke-interface {v0, p1}, Lo50;->b(Lp50;)Z

    move-result p1

    return p1
.end method

.method public final c(JJ)V
    .locals 3

    iget-object v0, p0, LY22;->c:LZ22;

    if-eqz v0, :cond_1

    iget-object v0, v0, LZ22;->c:Landroid/util/SparseArray;

    const/4 v1, 0x0

    :goto_0
    invoke-virtual {v0}, Landroid/util/SparseArray;->size()I

    move-result v2

    if-ge v1, v2, :cond_1

    invoke-virtual {v0, v1}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, La32;

    iget-object v2, v2, La32;->g:LX22;

    if-eqz v2, :cond_0

    invoke-interface {v2}, LX22;->reset()V

    :cond_0
    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_1
    iget-object v0, p0, LY22;->a:Lo50;

    invoke-interface {v0, p1, p2, p3, p4}, Lo50;->c(JJ)V

    return-void
.end method

.method public final e()Lo50;
    .locals 1

    iget-object v0, p0, LY22;->a:Lo50;

    return-object v0
.end method

.method public final l(Lr50;)V
    .locals 2

    new-instance v0, LZ22;

    iget-object v1, p0, LY22;->b:LRP;

    invoke-direct {v0, p1, v1}, LZ22;-><init>(Lr50;LRP;)V

    iput-object v0, p0, LY22;->c:LZ22;

    iget-object p1, p0, LY22;->a:Lo50;

    invoke-interface {p1, v0}, Lo50;->l(Lr50;)V

    return-void
.end method

.method public final release()V
    .locals 1

    iget-object v0, p0, LY22;->a:Lo50;

    invoke-interface {v0}, Lo50;->release()V

    return-void
.end method
