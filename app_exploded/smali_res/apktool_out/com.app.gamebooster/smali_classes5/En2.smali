.class public final LEn2;
.super Lyb;
.source "SourceFile"


# instance fields
.field public final A:Landroid/view/View;

.field public final B:Lv71;

.field public C:LsL1;

.field public D:Lkotlin/jvm/functions/Function1;

.field public E:Lkotlin/jvm/functions/Function1;

.field public F:Lkotlin/jvm/functions/Function1;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lkotlin/jvm/functions/Function1;LdC;LtL1;ILJj1;)V
    .locals 7

    invoke-interface {p2, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p2

    move-object v5, p2

    check-cast v5, Landroid/view/View;

    new-instance v4, Lv71;

    invoke-direct {v4}, Lv71;-><init>()V

    move-object v0, p0

    move-object v1, p1

    move-object v2, p3

    move v3, p5

    move-object v6, p6

    invoke-direct/range {v0 .. v6}, Lyb;-><init>(Landroid/content/Context;LdC;ILv71;Landroid/view/View;LJj1;)V

    iput-object v5, v0, LEn2;->A:Landroid/view/View;

    iput-object v4, v0, LEn2;->B:Lv71;

    const/4 p1, 0x0

    invoke-virtual {p0, p1}, Landroid/view/ViewGroup;->setClipChildren(Z)V

    invoke-static {v3}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object p1

    const/4 p2, 0x0

    if-eqz p4, :cond_0

    invoke-interface {p4, p1}, LtL1;->e(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p3

    goto :goto_0

    :cond_0
    move-object p3, p2

    :goto_0
    instance-of p5, p3, Landroid/util/SparseArray;

    if-eqz p5, :cond_1

    move-object p2, p3

    check-cast p2, Landroid/util/SparseArray;

    :cond_1
    if-eqz p2, :cond_2

    invoke-virtual {v5, p2}, Landroid/view/View;->restoreHierarchyState(Landroid/util/SparseArray;)V

    :cond_2
    if-eqz p4, :cond_3

    new-instance p2, Lxb;

    const/4 p3, 0x2

    invoke-direct {p2, p0, p3}, Lxb;-><init>(LEn2;I)V

    invoke-interface {p4, p1, p2}, LtL1;->a(Ljava/lang/String;Lte0;)LsL1;

    move-result-object p1

    invoke-direct {p0, p1}, LEn2;->setSavableRegistryEntry(LsL1;)V

    :cond_3
    sget-object p1, Li3;->w:Li3;

    iput-object p1, v0, LEn2;->D:Lkotlin/jvm/functions/Function1;

    iput-object p1, v0, LEn2;->E:Lkotlin/jvm/functions/Function1;

    iput-object p1, v0, LEn2;->F:Lkotlin/jvm/functions/Function1;

    return-void
.end method

.method public static final o(LEn2;)V
    .locals 1

    const/4 v0, 0x0

    invoke-direct {p0, v0}, LEn2;->setSavableRegistryEntry(LsL1;)V

    return-void
.end method

.method private final setSavableRegistryEntry(LsL1;)V
    .locals 1

    iget-object v0, p0, LEn2;->C:LsL1;

    if-eqz v0, :cond_0

    check-cast v0, LpI1;

    invoke-virtual {v0}, LpI1;->r()V

    :cond_0
    iput-object p1, p0, LEn2;->C:LsL1;

    return-void
.end method


# virtual methods
.method public final getDispatcher()Lv71;
    .locals 1

    iget-object v0, p0, LEn2;->B:Lv71;

    return-object v0
.end method

.method public final getReleaseBlock()Lkotlin/jvm/functions/Function1;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlin/jvm/functions/Function1;"
        }
    .end annotation

    iget-object v0, p0, LEn2;->F:Lkotlin/jvm/functions/Function1;

    return-object v0
.end method

.method public final getResetBlock()Lkotlin/jvm/functions/Function1;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlin/jvm/functions/Function1;"
        }
    .end annotation

    iget-object v0, p0, LEn2;->E:Lkotlin/jvm/functions/Function1;

    return-object v0
.end method

.method public bridge synthetic getSubCompositionView()Lo0;
    .locals 1

    const/4 v0, 0x0

    return-object v0
.end method

.method public final getUpdateBlock()Lkotlin/jvm/functions/Function1;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlin/jvm/functions/Function1;"
        }
    .end annotation

    iget-object v0, p0, LEn2;->D:Lkotlin/jvm/functions/Function1;

    return-object v0
.end method

.method public getViewRoot()Landroid/view/View;
    .locals 0

    return-object p0
.end method

.method public final setReleaseBlock(Lkotlin/jvm/functions/Function1;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function1;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, LEn2;->F:Lkotlin/jvm/functions/Function1;

    new-instance p1, Lxb;

    const/4 v0, 0x3

    invoke-direct {p1, p0, v0}, Lxb;-><init>(LEn2;I)V

    invoke-virtual {p0, p1}, Lyb;->setRelease(Lte0;)V

    return-void
.end method

.method public final setResetBlock(Lkotlin/jvm/functions/Function1;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function1;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, LEn2;->E:Lkotlin/jvm/functions/Function1;

    new-instance p1, Lxb;

    const/4 v0, 0x4

    invoke-direct {p1, p0, v0}, Lxb;-><init>(LEn2;I)V

    invoke-virtual {p0, p1}, Lyb;->setReset(Lte0;)V

    return-void
.end method

.method public final setUpdateBlock(Lkotlin/jvm/functions/Function1;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function1;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, LEn2;->D:Lkotlin/jvm/functions/Function1;

    new-instance p1, Lxb;

    const/4 v0, 0x5

    invoke-direct {p1, p0, v0}, Lxb;-><init>(LEn2;I)V

    invoke-virtual {p0, p1}, Lyb;->setUpdate(Lte0;)V

    return-void
.end method
