.class public final LAW;
.super Landroid/widget/RelativeLayout;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LAW$a;,
        LAW$b;
    }
.end annotation


# static fields
.field public static final e:I

.field public static final f:I


# instance fields
.field public a:LBW;

.field public final b:LDn2;

.field public c:Z

.field public d:LAW$b;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, LAW$a;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, LAW$a;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    sget-object v0, Lip2;->a:Lip2;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/16 v0, 0x1c

    invoke-static {v0}, Lip2;->a(I)I

    move-result v0

    sput v0, LAW;->e:I

    const/16 v0, 0x40

    invoke-static {v0}, Lip2;->a(I)I

    move-result v0

    sput v0, LAW;->f:I

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;)V
    .locals 2

    invoke-direct {p0, p1}, Landroid/widget/RelativeLayout;-><init>(Landroid/content/Context;)V

    const/4 p1, 0x0

    invoke-virtual {p0, p1}, Landroid/view/ViewGroup;->setClipChildren(Z)V

    new-instance p1, LCW;

    invoke-direct {p1, p0}, LCW;-><init>(LAW;)V

    new-instance v0, LDn2;

    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v1

    invoke-direct {v0, v1, p0, p1}, LDn2;-><init>(Landroid/content/Context;Landroid/view/ViewGroup;Lqh2;)V

    iget p1, v0, LDn2;->b:I

    int-to-float p1, p1

    const/high16 v1, 0x3f800000    # 1.0f

    mul-float/2addr v1, p1

    float-to-int p1, v1

    iput p1, v0, LDn2;->b:I

    iput-object v0, p0, LAW;->b:LDn2;

    return-void
.end method


# virtual methods
.method public final computeScroll()V
    .locals 1

    invoke-super {p0}, Landroid/view/View;->computeScroll()V

    iget-object v0, p0, LAW;->b:LDn2;

    invoke-static {v0}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {v0}, LDn2;->g()Z

    move-result v0

    if-eqz v0, :cond_0

    sget-object v0, Lxn2;->a:Ljava/util/WeakHashMap;

    invoke-virtual {p0}, Landroid/view/View;->postInvalidateOnAnimation()V

    :cond_0
    return-void
.end method

.method public final onInterceptTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 3

    const-string v0, "event"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-boolean v0, p0, LAW;->c:Z

    if-eqz v0, :cond_0

    const/4 p1, 0x1

    return p1

    :cond_0
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getAction()I

    move-result v0

    const/4 v1, 0x0

    if-eqz v0, :cond_1

    const/4 v2, 0x5

    if-eq v0, v2, :cond_1

    goto :goto_0

    :cond_1
    iget-object v0, p0, LAW;->a:LBW;

    if-eqz v0, :cond_2

    check-cast v0, Lzt0;

    iget-object v0, v0, Lzt0;->a:Lst0;

    iput-boolean v1, v0, Lst0;->p:Z

    :cond_2
    :goto_0
    iget-object v0, p0, LAW;->b:LDn2;

    invoke-static {v0}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {v0, p1}, LDn2;->j(Landroid/view/MotionEvent;)V

    return v1
.end method

.method public final setListener(LBW;)V
    .locals 0

    iput-object p1, p0, LAW;->a:LBW;

    return-void
.end method

.method public final setParams(LAW$b;)V
    .locals 3

    const-string v0, "params"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iput-object p1, p0, LAW;->d:LAW$b;

    iget v0, p1, LAW$b;->e:I

    iget v1, p1, LAW$b;->a:I

    add-int/2addr v0, v1

    invoke-static {}, Landroid/content/res/Resources;->getSystem()Landroid/content/res/Resources;

    move-result-object v1

    invoke-virtual {v1}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object v1

    iget v1, v1, Landroid/util/DisplayMetrics;->heightPixels:I

    iget v2, p1, LAW$b;->e:I

    sub-int/2addr v1, v2

    iget v2, p1, LAW$b;->a:I

    sub-int/2addr v1, v2

    add-int/2addr v1, v0

    sget v0, LAW;->f:I

    add-int/2addr v1, v0

    iput v1, p1, LAW$b;->i:I

    sget-object v0, Lip2;->a:Lip2;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/16 v0, 0xbb8

    invoke-static {v0}, Lip2;->a(I)I

    move-result v0

    iput v0, p1, LAW$b;->h:I

    iget v1, p1, LAW$b;->f:I

    if-nez v1, :cond_0

    iget v1, p1, LAW$b;->e:I

    neg-int v1, v1

    sget v2, LAW;->e:I

    sub-int/2addr v1, v2

    iput v1, p1, LAW$b;->i:I

    neg-int v0, v0

    iput v0, p1, LAW$b;->h:I

    div-int/lit8 v1, v1, 0x3

    iput v1, p1, LAW$b;->j:I

    return-void

    :cond_0
    iget v0, p1, LAW$b;->e:I

    div-int/lit8 v0, v0, 0x3

    iget v1, p1, LAW$b;->b:I

    mul-int/lit8 v1, v1, 0x2

    add-int/2addr v1, v0

    iput v1, p1, LAW$b;->j:I

    return-void
.end method
