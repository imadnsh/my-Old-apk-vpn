.class public final LAo2;
.super Landroidx/recyclerview/widget/LinearLayoutManager;
.source "SourceFile"


# instance fields
.field public final synthetic E:LGo2;


# direct methods
.method public constructor <init>(LGo2;)V
    .locals 0

    iput-object p1, p0, LAo2;->E:LGo2;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, Landroidx/recyclerview/widget/LinearLayoutManager;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final D0(LJE1;[I)V
    .locals 3

    iget-object v0, p0, LAo2;->E:LGo2;

    invoke-virtual {v0}, LGo2;->getOffscreenPageLimit()I

    move-result v1

    const/4 v2, -0x1

    if-ne v1, v2, :cond_0

    invoke-super {p0, p1, p2}, Landroidx/recyclerview/widget/LinearLayoutManager;->D0(LJE1;[I)V

    return-void

    :cond_0
    invoke-virtual {v0}, LGo2;->getPageSize()I

    move-result p1

    mul-int/2addr p1, v1

    const/4 v0, 0x0

    aput p1, p2, v0

    const/4 v0, 0x1

    aput p1, p2, v0

    return-void
.end method

.method public final V(Landroidx/recyclerview/widget/m;LJE1;LY2;)V
    .locals 0

    invoke-super {p0, p1, p2, p3}, Landroidx/recyclerview/widget/l;->V(Landroidx/recyclerview/widget/m;LJE1;LY2;)V

    iget-object p1, p0, LAo2;->E:LGo2;

    iget-object p1, p1, LGo2;->t:LRQ1;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    return-void
.end method

.method public final X(Landroidx/recyclerview/widget/m;LJE1;Landroid/view/View;LY2;)V
    .locals 3

    iget-object p1, p0, LAo2;->E:LGo2;

    iget-object p1, p1, LGo2;->t:LRQ1;

    iget-object p1, p1, LRQ1;->d:Ljava/lang/Object;

    check-cast p1, LGo2;

    invoke-virtual {p1}, LGo2;->getOrientation()I

    move-result p2

    const/4 v0, 0x0

    const/4 v1, 0x1

    if-ne p2, v1, :cond_0

    iget-object p2, p1, LGo2;->g:LAo2;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {p3}, Landroidx/recyclerview/widget/l;->H(Landroid/view/View;)I

    move-result p2

    goto :goto_0

    :cond_0
    move p2, v0

    :goto_0
    invoke-virtual {p1}, LGo2;->getOrientation()I

    move-result v2

    if-nez v2, :cond_1

    iget-object p1, p1, LGo2;->g:LAo2;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {p3}, Landroidx/recyclerview/widget/l;->H(Landroid/view/View;)I

    move-result p1

    goto :goto_1

    :cond_1
    move p1, v0

    :goto_1
    invoke-static {p2, v1, p1, v1, v0}, LOw2;->v(IIIIZ)LOw2;

    move-result-object p1

    invoke-virtual {p4, p1}, LY2;->q(LOw2;)V

    return-void
.end method

.method public final i0(Landroidx/recyclerview/widget/m;LJE1;ILandroid/os/Bundle;)Z
    .locals 1

    iget-object v0, p0, LAo2;->E:LGo2;

    iget-object v0, v0, LGo2;->t:LRQ1;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-super {p0, p1, p2, p3, p4}, Landroidx/recyclerview/widget/l;->i0(Landroidx/recyclerview/widget/m;LJE1;ILandroid/os/Bundle;)Z

    move-result p1

    return p1
.end method

.method public final n0(Landroidx/recyclerview/widget/RecyclerView;Landroid/view/View;Landroid/graphics/Rect;ZZ)Z
    .locals 0

    const/4 p1, 0x0

    return p1
.end method
