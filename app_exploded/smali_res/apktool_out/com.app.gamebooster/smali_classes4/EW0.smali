.class public final LEW0;
.super Landroidx/recyclerview/widget/LinearLayoutManager;
.source "SourceFile"


# instance fields
.field public final synthetic E:I

.field public final synthetic F:LHW0;


# direct methods
.method public constructor <init>(LHW0;II)V
    .locals 0

    iput-object p1, p0, LEW0;->F:LHW0;

    iput p3, p0, LEW0;->E:I

    invoke-direct {p0, p2}, Landroidx/recyclerview/widget/LinearLayoutManager;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final A0(Landroidx/recyclerview/widget/RecyclerView;I)V
    .locals 1

    new-instance v0, LJu;

    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object p1

    invoke-direct {v0, p1}, LJu;-><init>(Landroid/content/Context;)V

    iput p2, v0, Landroidx/recyclerview/widget/g;->a:I

    invoke-virtual {p0, v0}, Landroidx/recyclerview/widget/l;->B0(Landroidx/recyclerview/widget/g;)V

    return-void
.end method

.method public final D0(LJE1;[I)V
    .locals 3

    iget p1, p0, LEW0;->E:I

    const/4 v0, 0x1

    const/4 v1, 0x0

    iget-object v2, p0, LEW0;->F:LHW0;

    if-nez p1, :cond_0

    iget-object p1, v2, LHW0;->h:Landroidx/recyclerview/widget/RecyclerView;

    invoke-virtual {p1}, Landroid/view/View;->getWidth()I

    move-result p1

    aput p1, p2, v1

    iget-object p1, v2, LHW0;->h:Landroidx/recyclerview/widget/RecyclerView;

    invoke-virtual {p1}, Landroid/view/View;->getWidth()I

    move-result p1

    aput p1, p2, v0

    return-void

    :cond_0
    iget-object p1, v2, LHW0;->h:Landroidx/recyclerview/widget/RecyclerView;

    invoke-virtual {p1}, Landroid/view/View;->getHeight()I

    move-result p1

    aput p1, p2, v1

    iget-object p1, v2, LHW0;->h:Landroidx/recyclerview/widget/RecyclerView;

    invoke-virtual {p1}, Landroid/view/View;->getHeight()I

    move-result p1

    aput p1, p2, v0

    return-void
.end method
