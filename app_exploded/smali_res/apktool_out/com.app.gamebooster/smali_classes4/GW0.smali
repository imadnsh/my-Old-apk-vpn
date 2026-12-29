.class public final LGW0;
.super Landroidx/recyclerview/widget/RecyclerView$OnScrollListener;
.source "SourceFile"


# instance fields
.field public final synthetic a:Lcom/google/android/material/datepicker/d;

.field public final synthetic b:LHW0;


# direct methods
.method public constructor <init>(LHW0;Lcom/google/android/material/datepicker/d;)V
    .locals 0

    iput-object p1, p0, LGW0;->b:LHW0;

    iput-object p2, p0, LGW0;->a:Lcom/google/android/material/datepicker/d;

    invoke-direct {p0}, Landroidx/recyclerview/widget/RecyclerView$OnScrollListener;-><init>()V

    return-void
.end method


# virtual methods
.method public final onScrollStateChanged(Landroidx/recyclerview/widget/RecyclerView;I)V
    .locals 2

    if-nez p2, :cond_2

    iget-object p2, p0, LGW0;->b:LHW0;

    iget-object v0, p2, LHW0;->o:LPk1;

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    iget-object v1, p2, LHW0;->h:Landroidx/recyclerview/widget/RecyclerView;

    invoke-virtual {v1}, Landroidx/recyclerview/widget/RecyclerView;->getLayoutManager()Landroidx/recyclerview/widget/l;

    move-result-object v1

    check-cast v1, Landroidx/recyclerview/widget/LinearLayoutManager;

    invoke-virtual {v0, v1}, LPk1;->c(Landroidx/recyclerview/widget/l;)Landroid/view/View;

    move-result-object v0

    if-eqz v0, :cond_1

    invoke-virtual {p1, v0}, Landroidx/recyclerview/widget/RecyclerView;->getChildAdapterPosition(Landroid/view/View;)I

    move-result p1

    const/4 v0, -0x1

    if-eq p1, v0, :cond_1

    iget-object v0, p0, LGW0;->a:Lcom/google/android/material/datepicker/d;

    invoke-virtual {v0, p1}, Lcom/google/android/material/datepicker/d;->a(I)LQ11;

    move-result-object v1

    iput-object v1, p2, LHW0;->d:LQ11;

    iget-object v1, p2, LHW0;->m:Lcom/google/android/material/button/MaterialButton;

    invoke-virtual {v0, p1}, Lcom/google/android/material/datepicker/d;->a(I)LQ11;

    move-result-object v0

    invoke-virtual {v0}, LQ11;->c()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    invoke-virtual {p2, p1}, LHW0;->n(I)V

    :cond_1
    invoke-virtual {p2}, LHW0;->m()V

    :cond_2
    :goto_0
    return-void
.end method

.method public final onScrolled(Landroidx/recyclerview/widget/RecyclerView;II)V
    .locals 1

    iget-object p1, p0, LGW0;->b:LHW0;

    if-gez p2, :cond_0

    iget-object p2, p1, LHW0;->h:Landroidx/recyclerview/widget/RecyclerView;

    invoke-virtual {p2}, Landroidx/recyclerview/widget/RecyclerView;->getLayoutManager()Landroidx/recyclerview/widget/l;

    move-result-object p2

    check-cast p2, Landroidx/recyclerview/widget/LinearLayoutManager;

    invoke-virtual {p2}, Landroidx/recyclerview/widget/LinearLayoutManager;->N0()I

    move-result p2

    goto :goto_0

    :cond_0
    iget-object p2, p1, LHW0;->h:Landroidx/recyclerview/widget/RecyclerView;

    invoke-virtual {p2}, Landroidx/recyclerview/widget/RecyclerView;->getLayoutManager()Landroidx/recyclerview/widget/l;

    move-result-object p2

    check-cast p2, Landroidx/recyclerview/widget/LinearLayoutManager;

    invoke-virtual {p2}, Landroidx/recyclerview/widget/LinearLayoutManager;->O0()I

    move-result p2

    :goto_0
    iget-object p3, p1, LHW0;->o:LPk1;

    iget-object v0, p0, LGW0;->a:Lcom/google/android/material/datepicker/d;

    if-nez p3, :cond_1

    invoke-virtual {v0, p2}, Lcom/google/android/material/datepicker/d;->a(I)LQ11;

    move-result-object p3

    iput-object p3, p1, LHW0;->d:LQ11;

    :cond_1
    iget-object p3, p1, LHW0;->m:Lcom/google/android/material/button/MaterialButton;

    invoke-virtual {v0, p2}, Lcom/google/android/material/datepicker/d;->a(I)LQ11;

    move-result-object v0

    invoke-virtual {v0}, LQ11;->c()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p3, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    invoke-virtual {p1, p2}, LHW0;->n(I)V

    return-void
.end method
