.class public final LNV1;
.super LLp2;
.source "SourceFile"


# static fields
.field public static final J:Landroid/view/animation/DecelerateInterpolator;

.field public static final K:Landroid/view/animation/AccelerateInterpolator;

.field public static final L:LKV1;

.field public static final M:LKV1;

.field public static final N:LLV1;

.field public static final O:LKV1;

.field public static final P:LKV1;

.field public static final Q:LLV1;


# instance fields
.field public final I:LMV1;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Landroid/view/animation/DecelerateInterpolator;

    invoke-direct {v0}, Landroid/view/animation/DecelerateInterpolator;-><init>()V

    sput-object v0, LNV1;->J:Landroid/view/animation/DecelerateInterpolator;

    new-instance v0, Landroid/view/animation/AccelerateInterpolator;

    invoke-direct {v0}, Landroid/view/animation/AccelerateInterpolator;-><init>()V

    sput-object v0, LNV1;->K:Landroid/view/animation/AccelerateInterpolator;

    new-instance v0, LKV1;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, LKV1;-><init>(I)V

    sput-object v0, LNV1;->L:LKV1;

    new-instance v0, LKV1;

    const/4 v1, 0x1

    invoke-direct {v0, v1}, LKV1;-><init>(I)V

    sput-object v0, LNV1;->M:LKV1;

    new-instance v0, LLV1;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, LLV1;-><init>(I)V

    sput-object v0, LNV1;->N:LLV1;

    new-instance v0, LKV1;

    const/4 v1, 0x2

    invoke-direct {v0, v1}, LKV1;-><init>(I)V

    sput-object v0, LNV1;->O:LKV1;

    new-instance v0, LKV1;

    const/4 v1, 0x3

    invoke-direct {v0, v1}, LKV1;-><init>(I)V

    sput-object v0, LNV1;->P:LKV1;

    new-instance v0, LLV1;

    const/4 v1, 0x1

    invoke-direct {v0, v1}, LLV1;-><init>(I)V

    sput-object v0, LNV1;->Q:LLV1;

    return-void
.end method

.method public constructor <init>(I)V
    .locals 2

    invoke-direct {p0}, LLp2;-><init>()V

    sget-object v0, LNV1;->Q:LLV1;

    iput-object v0, p0, LNV1;->I:LMV1;

    const/4 v1, 0x3

    if-eq p1, v1, :cond_5

    const/4 v1, 0x5

    if-eq p1, v1, :cond_4

    const/16 v1, 0x30

    if-eq p1, v1, :cond_3

    const/16 v1, 0x50

    if-eq p1, v1, :cond_2

    const v0, 0x800003

    if-eq p1, v0, :cond_1

    const v0, 0x800005

    if-ne p1, v0, :cond_0

    sget-object v0, LNV1;->P:LKV1;

    iput-object v0, p0, LNV1;->I:LMV1;

    goto :goto_0

    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string v0, "Invalid slide direction"

    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    sget-object v0, LNV1;->M:LKV1;

    iput-object v0, p0, LNV1;->I:LMV1;

    goto :goto_0

    :cond_2
    iput-object v0, p0, LNV1;->I:LMV1;

    goto :goto_0

    :cond_3
    sget-object v0, LNV1;->N:LLV1;

    iput-object v0, p0, LNV1;->I:LMV1;

    goto :goto_0

    :cond_4
    sget-object v0, LNV1;->O:LKV1;

    iput-object v0, p0, LNV1;->I:LMV1;

    goto :goto_0

    :cond_5
    sget-object v0, LNV1;->L:LKV1;

    iput-object v0, p0, LNV1;->I:LMV1;

    :goto_0
    new-instance v0, Ly80;

    const/4 v1, 0x2

    invoke-direct {v0, v1}, Ly80;-><init>(I)V

    iput p1, v0, Ly80;->b:I

    iput-object v0, p0, Lce2;->w:Ly80;

    return-void
.end method


# virtual methods
.method public final Q(Landroid/view/ViewGroup;Landroid/view/View;Lne2;Lne2;)Landroid/animation/ObjectAnimator;
    .locals 10

    if-nez p4, :cond_0

    const/4 p1, 0x0

    return-object p1

    :cond_0
    iget-object p3, p4, Lne2;->a:Ljava/util/HashMap;

    const-string v0, "android:slide:screenPosition"

    invoke-virtual {p3, v0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p3

    check-cast p3, [I

    invoke-virtual {p2}, Landroid/view/View;->getTranslationX()F

    move-result v6

    invoke-virtual {p2}, Landroid/view/View;->getTranslationY()F

    move-result v7

    iget-object v0, p0, LNV1;->I:LMV1;

    invoke-interface {v0, p1, p2}, LMV1;->f(Landroid/view/ViewGroup;Landroid/view/View;)F

    move-result v4

    iget-object v0, p0, LNV1;->I:LMV1;

    invoke-interface {v0, p1, p2}, LMV1;->d(Landroid/view/ViewGroup;Landroid/view/View;)F

    move-result v5

    const/4 p1, 0x0

    aget v2, p3, p1

    const/4 p1, 0x1

    aget v3, p3, p1

    sget-object v8, LNV1;->J:Landroid/view/animation/DecelerateInterpolator;

    move-object v9, p0

    move-object v0, p2

    move-object v1, p4

    invoke-static/range {v0 .. v9}, Lbz0;->y(Landroid/view/View;Lne2;IIFFFFLandroid/animation/TimeInterpolator;LNV1;)Landroid/animation/ObjectAnimator;

    move-result-object p1

    return-object p1
.end method

.method public final R(Landroid/view/ViewGroup;Landroid/view/View;Lne2;Lne2;)Landroid/animation/ObjectAnimator;
    .locals 10

    if-nez p3, :cond_0

    const/4 p1, 0x0

    return-object p1

    :cond_0
    iget-object p4, p3, Lne2;->a:Ljava/util/HashMap;

    const-string v0, "android:slide:screenPosition"

    invoke-virtual {p4, v0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p4

    check-cast p4, [I

    invoke-virtual {p2}, Landroid/view/View;->getTranslationX()F

    move-result v4

    invoke-virtual {p2}, Landroid/view/View;->getTranslationY()F

    move-result v5

    iget-object v0, p0, LNV1;->I:LMV1;

    invoke-interface {v0, p1, p2}, LMV1;->f(Landroid/view/ViewGroup;Landroid/view/View;)F

    move-result v6

    iget-object v0, p0, LNV1;->I:LMV1;

    invoke-interface {v0, p1, p2}, LMV1;->d(Landroid/view/ViewGroup;Landroid/view/View;)F

    move-result v7

    const/4 p1, 0x0

    aget v2, p4, p1

    const/4 p1, 0x1

    aget v3, p4, p1

    sget-object v8, LNV1;->K:Landroid/view/animation/AccelerateInterpolator;

    move-object v9, p0

    move-object v0, p2

    move-object v1, p3

    invoke-static/range {v0 .. v9}, Lbz0;->y(Landroid/view/View;Lne2;IIFFFFLandroid/animation/TimeInterpolator;LNV1;)Landroid/animation/ObjectAnimator;

    move-result-object p1

    return-object p1
.end method

.method public final d(Lne2;)V
    .locals 2

    invoke-static {p1}, LLp2;->O(Lne2;)V

    iget-object v0, p1, Lne2;->b:Landroid/view/View;

    const/4 v1, 0x2

    new-array v1, v1, [I

    invoke-virtual {v0, v1}, Landroid/view/View;->getLocationOnScreen([I)V

    iget-object p1, p1, Lne2;->a:Ljava/util/HashMap;

    const-string v0, "android:slide:screenPosition"

    invoke-virtual {p1, v0, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method

.method public final g(Lne2;)V
    .locals 2

    invoke-static {p1}, LLp2;->O(Lne2;)V

    iget-object v0, p1, Lne2;->b:Landroid/view/View;

    const/4 v1, 0x2

    new-array v1, v1, [I

    invoke-virtual {v0, v1}, Landroid/view/View;->getLocationOnScreen([I)V

    iget-object p1, p1, Lne2;->a:Ljava/util/HashMap;

    const-string v0, "android:slide:screenPosition"

    invoke-virtual {p1, v0, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method

.method public final u()Z
    .locals 1

    const/4 v0, 0x1

    return v0
.end method
