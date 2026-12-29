.class public final LDW0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic a:I

.field public final b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(LHW0;Lcom/google/android/material/datepicker/d;I)V
    .locals 0

    .line 1
    iput p3, p0, LDW0;->a:I

    iput-object p1, p0, LDW0;->c:Ljava/lang/Object;

    iput-object p2, p0, LDW0;->b:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>(Lvc2;)V
    .locals 3

    const/4 v0, 0x2

    iput v0, p0, LDW0;->a:I

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LDW0;->c:Ljava/lang/Object;

    .line 3
    new-instance v0, LC3;

    iget-object v1, p1, Lvc2;->a:Landroidx/appcompat/widget/Toolbar;

    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v1

    iget-object p1, p1, Lvc2;->h:Ljava/lang/CharSequence;

    .line 4
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    const/16 v2, 0x1000

    .line 5
    iput v2, v0, LC3;->e:I

    .line 6
    iput v2, v0, LC3;->g:I

    const/4 v2, 0x0

    .line 7
    iput-object v2, v0, LC3;->l:Landroid/content/res/ColorStateList;

    .line 8
    iput-object v2, v0, LC3;->m:Landroid/graphics/PorterDuff$Mode;

    const/4 v2, 0x0

    .line 9
    iput-boolean v2, v0, LC3;->n:Z

    .line 10
    iput-boolean v2, v0, LC3;->o:Z

    const/16 v2, 0x10

    .line 11
    iput v2, v0, LC3;->p:I

    .line 12
    iput-object v1, v0, LC3;->i:Landroid/content/Context;

    .line 13
    iput-object p1, v0, LC3;->a:Ljava/lang/CharSequence;

    .line 14
    iput-object v0, p0, LDW0;->b:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 3

    iget p1, p0, LDW0;->a:I

    packed-switch p1, :pswitch_data_0

    iget-object p1, p0, LDW0;->c:Ljava/lang/Object;

    check-cast p1, Lvc2;

    iget-object v0, p1, Lvc2;->k:Landroid/view/Window$Callback;

    if-eqz v0, :cond_0

    iget-boolean p1, p1, Lvc2;->l:Z

    if-eqz p1, :cond_0

    iget-object p1, p0, LDW0;->b:Ljava/lang/Object;

    check-cast p1, LC3;

    const/4 v1, 0x0

    invoke-interface {v0, v1, p1}, Landroid/view/Window$Callback;->onMenuItemSelected(ILandroid/view/MenuItem;)Z

    :cond_0
    return-void

    :pswitch_0
    iget-object p1, p0, LDW0;->c:Ljava/lang/Object;

    check-cast p1, LHW0;

    iget-object v0, p1, LHW0;->h:Landroidx/recyclerview/widget/RecyclerView;

    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView;->getLayoutManager()Landroidx/recyclerview/widget/l;

    move-result-object v0

    check-cast v0, Landroidx/recyclerview/widget/LinearLayoutManager;

    invoke-virtual {v0}, Landroidx/recyclerview/widget/LinearLayoutManager;->O0()I

    move-result v0

    iget-object v1, p0, LDW0;->b:Ljava/lang/Object;

    check-cast v1, Lcom/google/android/material/datepicker/d;

    const/4 v2, 0x1

    iput v2, v1, Lcom/google/android/material/datepicker/d;->n:I

    sub-int/2addr v0, v2

    invoke-virtual {v1, v0}, Lcom/google/android/material/datepicker/d;->a(I)LQ11;

    move-result-object v0

    invoke-virtual {p1, v0}, LHW0;->j(LQ11;)V

    return-void

    :pswitch_1
    iget-object p1, p0, LDW0;->c:Ljava/lang/Object;

    check-cast p1, LHW0;

    iget-object v0, p1, LHW0;->h:Landroidx/recyclerview/widget/RecyclerView;

    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView;->getLayoutManager()Landroidx/recyclerview/widget/l;

    move-result-object v0

    check-cast v0, Landroidx/recyclerview/widget/LinearLayoutManager;

    invoke-virtual {v0}, Landroidx/recyclerview/widget/LinearLayoutManager;->N0()I

    move-result v0

    iget-object v1, p0, LDW0;->b:Ljava/lang/Object;

    check-cast v1, Lcom/google/android/material/datepicker/d;

    const/4 v2, 0x2

    iput v2, v1, Lcom/google/android/material/datepicker/d;->n:I

    add-int/lit8 v0, v0, 0x1

    invoke-virtual {v1, v0}, Lcom/google/android/material/datepicker/d;->a(I)LQ11;

    move-result-object v0

    invoke-virtual {p1, v0}, LHW0;->j(LQ11;)V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
