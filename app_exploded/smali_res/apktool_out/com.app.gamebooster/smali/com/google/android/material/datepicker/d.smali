.class public final Lcom/google/android/material/datepicker/d;
.super Landroidx/recyclerview/widget/j;
.source "SourceFile"


# instance fields
.field public final i:Ldt;

.field public final j:Lsr2;

.field public final k:LOw2;

.field public final l:I

.field public m:LQ11;

.field public n:I


# direct methods
.method public constructor <init>(Landroid/view/ContextThemeWrapper;Ldt;Lsr2;LOw2;)V
    .locals 5

    invoke-direct {p0}, Landroidx/recyclerview/widget/j;-><init>()V

    const/4 v0, 0x0

    iput v0, p0, Lcom/google/android/material/datepicker/d;->n:I

    iget-object v1, p2, Ldt;->a:LQ11;

    iget-object v2, p2, Ldt;->b:LQ11;

    iget-object v3, p2, Ldt;->d:LQ11;

    iget-object v1, v1, LQ11;->a:Ljava/util/Calendar;

    iget-object v4, v3, LQ11;->a:Ljava/util/Calendar;

    invoke-virtual {v1, v4}, Ljava/util/Calendar;->compareTo(Ljava/util/Calendar;)I

    move-result v1

    if-gtz v1, :cond_2

    iget-object v1, v3, LQ11;->a:Ljava/util/Calendar;

    iget-object v2, v2, LQ11;->a:Ljava/util/Calendar;

    invoke-virtual {v1, v2}, Ljava/util/Calendar;->compareTo(Ljava/util/Calendar;)I

    move-result v1

    if-gtz v1, :cond_1

    sget v1, LR11;->d:I

    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v2

    const v4, 0x7f0703a8

    invoke-virtual {v2, v4}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    move-result v2

    mul-int/2addr v2, v1

    const v1, 0x101020d

    invoke-static {v1, p1}, LNW0;->k(ILandroid/content/Context;)Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object p1

    invoke-virtual {p1, v4}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    move-result v0

    :cond_0
    add-int/2addr v2, v0

    iput v2, p0, Lcom/google/android/material/datepicker/d;->l:I

    iput-object p2, p0, Lcom/google/android/material/datepicker/d;->i:Ldt;

    iput-object p3, p0, Lcom/google/android/material/datepicker/d;->j:Lsr2;

    iput-object p4, p0, Lcom/google/android/material/datepicker/d;->k:LOw2;

    iput-object v3, p0, Lcom/google/android/material/datepicker/d;->m:LQ11;

    const/4 p1, 0x1

    invoke-virtual {p0, p1}, Landroidx/recyclerview/widget/j;->setHasStableIds(Z)V

    return-void

    :cond_1
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "currentPage cannot be after lastPage"

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "firstPage cannot be after currentPage"

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method


# virtual methods
.method public final a(I)LQ11;
    .locals 2

    iget-object v0, p0, Lcom/google/android/material/datepicker/d;->i:Ldt;

    iget-object v0, v0, Ldt;->a:LQ11;

    iget-object v0, v0, LQ11;->a:Ljava/util/Calendar;

    invoke-static {v0}, LSk2;->a(Ljava/util/Calendar;)Ljava/util/Calendar;

    move-result-object v0

    const/4 v1, 0x2

    invoke-virtual {v0, v1, p1}, Ljava/util/Calendar;->add(II)V

    new-instance p1, LQ11;

    invoke-direct {p1, v0}, LQ11;-><init>(Ljava/util/Calendar;)V

    return-object p1
.end method

.method public final b(LQ11;)I
    .locals 1

    iget-object v0, p0, Lcom/google/android/material/datepicker/d;->i:Ldt;

    iget-object v0, v0, Ldt;->a:LQ11;

    invoke-virtual {v0, p1}, LQ11;->d(LQ11;)I

    move-result p1

    return p1
.end method

.method public final getItemCount()I
    .locals 1

    iget-object v0, p0, Lcom/google/android/material/datepicker/d;->i:Ldt;

    iget v0, v0, Ldt;->g:I

    return v0
.end method

.method public final getItemId(I)J
    .locals 3

    iget-object v0, p0, Lcom/google/android/material/datepicker/d;->i:Ldt;

    iget-object v0, v0, Ldt;->a:LQ11;

    iget-object v0, v0, LQ11;->a:Ljava/util/Calendar;

    invoke-static {v0}, LSk2;->a(Ljava/util/Calendar;)Ljava/util/Calendar;

    move-result-object v0

    const/4 v1, 0x2

    invoke-virtual {v0, v1, p1}, Ljava/util/Calendar;->add(II)V

    const/4 p1, 0x5

    const/4 v2, 0x1

    invoke-virtual {v0, p1, v2}, Ljava/util/Calendar;->set(II)V

    invoke-static {v0}, LSk2;->a(Ljava/util/Calendar;)Ljava/util/Calendar;

    move-result-object v0

    invoke-virtual {v0, v1}, Ljava/util/Calendar;->get(I)I

    invoke-virtual {v0, v2}, Ljava/util/Calendar;->get(I)I

    const/4 v1, 0x7

    invoke-virtual {v0, v1}, Ljava/util/Calendar;->getMaximum(I)I

    invoke-virtual {v0, p1}, Ljava/util/Calendar;->getActualMaximum(I)I

    invoke-virtual {v0}, Ljava/util/Calendar;->getTimeInMillis()J

    invoke-virtual {v0}, Ljava/util/Calendar;->getTimeInMillis()J

    move-result-wide v0

    return-wide v0
.end method

.method public final onBindViewHolder(Landroidx/recyclerview/widget/q;I)V
    .locals 3

    check-cast p1, Lcom/google/android/material/datepicker/c;

    iget-object v0, p0, Lcom/google/android/material/datepicker/d;->i:Ldt;

    iget-object v1, v0, Ldt;->a:LQ11;

    iget-object v1, v1, LQ11;->a:Ljava/util/Calendar;

    invoke-static {v1}, LSk2;->a(Ljava/util/Calendar;)Ljava/util/Calendar;

    move-result-object v1

    const/4 v2, 0x2

    invoke-virtual {v1, v2, p2}, Ljava/util/Calendar;->add(II)V

    new-instance p2, LQ11;

    invoke-direct {p2, v1}, LQ11;-><init>(Ljava/util/Calendar;)V

    iget-object v1, p1, Lcom/google/android/material/datepicker/c;->b:Landroid/widget/TextView;

    invoke-virtual {p2}, LQ11;->c()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object p1, p1, Lcom/google/android/material/datepicker/c;->c:Lcom/google/android/material/datepicker/MaterialCalendarGridView;

    const v1, 0x7f0a021e

    invoke-virtual {p1, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p1

    check-cast p1, Lcom/google/android/material/datepicker/MaterialCalendarGridView;

    invoke-virtual {p1}, Lcom/google/android/material/datepicker/MaterialCalendarGridView;->a()LR11;

    move-result-object v1

    if-eqz v1, :cond_0

    invoke-virtual {p1}, Lcom/google/android/material/datepicker/MaterialCalendarGridView;->a()LR11;

    move-result-object v1

    iget-object v1, v1, LR11;->a:LQ11;

    invoke-virtual {p2, v1}, LQ11;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-virtual {p1}, Landroid/view/View;->invalidate()V

    invoke-virtual {p1}, Lcom/google/android/material/datepicker/MaterialCalendarGridView;->a()LR11;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 p1, 0x0

    throw p1

    :cond_0
    new-instance p1, LR11;

    invoke-direct {p1, p2, v0}, LR11;-><init>(LQ11;Ldt;)V

    const/4 p1, 0x0

    throw p1
.end method

.method public final onCreateViewHolder(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/q;
    .locals 2

    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object p2

    invoke-static {p2}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    move-result-object p2

    const v0, 0x7f0d02cb

    const/4 v1, 0x0

    invoke-virtual {p2, v0, p1, v1}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    move-result-object p2

    check-cast p2, Landroid/widget/LinearLayout;

    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object p1

    const v0, 0x101020d

    invoke-static {v0, p1}, LNW0;->k(ILandroid/content/Context;)Z

    move-result p1

    if-eqz p1, :cond_0

    new-instance p1, LAE1;

    const/4 v0, -0x1

    iget v1, p0, Lcom/google/android/material/datepicker/d;->l:I

    invoke-direct {p1, v0, v1}, LAE1;-><init>(II)V

    invoke-virtual {p2, p1}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    new-instance p1, Lcom/google/android/material/datepicker/c;

    const/4 v0, 0x1

    invoke-direct {p1, p2, v0}, Lcom/google/android/material/datepicker/c;-><init>(Landroid/widget/LinearLayout;Z)V

    return-object p1

    :cond_0
    new-instance p1, Lcom/google/android/material/datepicker/c;

    invoke-direct {p1, p2, v1}, Lcom/google/android/material/datepicker/c;-><init>(Landroid/widget/LinearLayout;Z)V

    return-object p1
.end method
