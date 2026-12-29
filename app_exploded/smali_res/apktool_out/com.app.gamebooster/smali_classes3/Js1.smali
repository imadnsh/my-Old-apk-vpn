.class public final LJs1;
.super LYJ0;
.source "SourceFile"

# interfaces
.implements Law2;


# instance fields
.field public final A:Landroid/util/SparseIntArray;

.field public final B:Ljava/util/HashSet;

.field public C:Ljava/lang/String;

.field public final z:Landroid/util/SparseIntArray;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    sget-object v0, LYM0;->a:[LYM0;

    return-void
.end method

.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, LYJ0;-><init>()V

    new-instance v0, Landroid/util/SparseIntArray;

    invoke-direct {v0}, Landroid/util/SparseIntArray;-><init>()V

    iput-object v0, p0, LJs1;->z:Landroid/util/SparseIntArray;

    new-instance v0, Landroid/util/SparseIntArray;

    invoke-direct {v0}, Landroid/util/SparseIntArray;-><init>()V

    iput-object v0, p0, LJs1;->A:Landroid/util/SparseIntArray;

    new-instance v0, Ljava/util/HashSet;

    invoke-direct {v0}, Ljava/util/HashSet;-><init>()V

    iput-object v0, p0, LJs1;->B:Ljava/util/HashSet;

    invoke-virtual {p0, p0}, LfC1;->D(Law2;)V

    const-string v0, "Normal"

    iput-object v0, p0, LJs1;->C:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public final g(Lcom/facebook/yoga/YogaNodeJNIBase;FLbw2;FLbw2;)J
    .locals 2

    sget-object p1, Lcom/facebook/react/views/progressbar/ReactProgressBarViewManager;->Companion:LvB1;

    iget-object p2, p0, LJs1;->C:Ljava/lang/String;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {p2}, LvB1;->b(Ljava/lang/String;)I

    move-result p1

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p2

    iget-object p3, p0, LJs1;->B:Ljava/util/HashSet;

    invoke-virtual {p3, p2}, Ljava/util/HashSet;->contains(Ljava/lang/Object;)Z

    move-result p2

    iget-object p4, p0, LJs1;->A:Landroid/util/SparseIntArray;

    iget-object p5, p0, LJs1;->z:Landroid/util/SparseIntArray;

    if-nez p2, :cond_0

    iget-object p2, p0, LfC1;->d:LS92;

    invoke-static {p2}, LR81;->m(Ljava/lang/Object;)V

    invoke-static {p1, p2}, LvB1;->a(ILandroid/content/Context;)Landroid/widget/ProgressBar;

    move-result-object p2

    const/4 v0, -0x2

    const/4 v1, 0x0

    invoke-static {v0, v1}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    move-result v0

    invoke-virtual {p2, v0, v0}, Landroid/view/View;->measure(II)V

    invoke-virtual {p2}, Landroid/view/View;->getMeasuredHeight()I

    move-result v0

    invoke-virtual {p5, p1, v0}, Landroid/util/SparseIntArray;->put(II)V

    invoke-virtual {p2}, Landroid/view/View;->getMeasuredWidth()I

    move-result p2

    invoke-virtual {p4, p1, p2}, Landroid/util/SparseIntArray;->put(II)V

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p2

    invoke-virtual {p3, p2}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    :cond_0
    invoke-virtual {p4, p1}, Landroid/util/SparseIntArray;->get(I)I

    move-result p2

    invoke-virtual {p5, p1}, Landroid/util/SparseIntArray;->get(I)I

    move-result p1

    int-to-float p2, p2

    int-to-float p1, p1

    invoke-static {p2, p1}, Lhp2;->b(FF)J

    move-result-wide p1

    return-wide p1
.end method

.method public final setStyle(Ljava/lang/String;)V
    .locals 0
    .annotation runtime LwB1;
        name = "styleAttr"
    .end annotation

    if-nez p1, :cond_0

    const-string p1, "Normal"

    :cond_0
    iput-object p1, p0, LJs1;->C:Ljava/lang/String;

    return-void
.end method
