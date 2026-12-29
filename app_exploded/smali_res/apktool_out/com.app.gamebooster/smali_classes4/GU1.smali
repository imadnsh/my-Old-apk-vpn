.class public final LGU1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lr3;
.implements LrC0;
.implements LLB0;
.implements Lqd;


# instance fields
.field public final a:Ljava/lang/Object;


# direct methods
.method public constructor <init>(I)V
    .locals 0

    sparse-switch p1, :sswitch_data_0

    .line 2
    new-instance p1, Lf91;

    .line 3
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 4
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 5
    iput-object p1, p0, LGU1;->a:Ljava/lang/Object;

    return-void

    .line 6
    :sswitch_0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 p1, 0x2

    new-array p1, p1, [I

    iput-object p1, p0, LGU1;->a:Ljava/lang/Object;

    return-void

    .line 7
    :sswitch_1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    new-instance p1, Landroid/util/SparseArray;

    invoke-direct {p1}, Landroid/util/SparseArray;-><init>()V

    iput-object p1, p0, LGU1;->a:Ljava/lang/Object;

    return-void

    :sswitch_data_0
    .sparse-switch
        0x3 -> :sswitch_1
        0x7 -> :sswitch_0
    .end sparse-switch
.end method

.method public constructor <init>(Lcom/app/gamebooster/MainActivity;)V
    .locals 2

    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x1f

    if-lt v0, v1, :cond_0

    new-instance v0, LnY1;

    invoke-direct {v0, p1}, LnY1;-><init>(Lcom/app/gamebooster/MainActivity;)V

    goto :goto_0

    .line 11
    :cond_0
    new-instance v0, LjG0;

    invoke-direct {v0, p1}, LjG0;-><init>(Lcom/app/gamebooster/MainActivity;)V

    .line 12
    :goto_0
    iput-object v0, p0, LGU1;->a:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, LGU1;->a:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a(Landroid/view/View;)Lorg/json/JSONObject;
    .locals 4

    iget-object v0, p0, LGU1;->a:Ljava/lang/Object;

    check-cast v0, [I

    const/4 v1, 0x0

    if-nez p1, :cond_0

    invoke-static {v1, v1, v1, v1}, LUx2;->a(IIII)Lorg/json/JSONObject;

    move-result-object p1

    return-object p1

    :cond_0
    invoke-virtual {p1}, Landroid/view/View;->getWidth()I

    move-result v2

    invoke-virtual {p1}, Landroid/view/View;->getHeight()I

    move-result v3

    invoke-virtual {p1, v0}, Landroid/view/View;->getLocationOnScreen([I)V

    aget p1, v0, v1

    const/4 v1, 0x1

    aget v0, v0, v1

    invoke-static {p1, v0, v2, v3}, LUx2;->a(IIII)Lorg/json/JSONObject;

    move-result-object p1

    return-object p1
.end method

.method public b(LPB0;Ljava/lang/reflect/Type;)Ljava/lang/Object;
    .locals 2

    iget-object v0, p0, LGU1;->a:Ljava/lang/Object;

    check-cast v0, LDe2;

    iget-object v0, v0, LDe2;->c:LTi0;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {p2}, LRg2;->get(Ljava/lang/reflect/Type;)LRg2;

    move-result-object p2

    if-nez p1, :cond_0

    const/4 p1, 0x0

    return-object p1

    :cond_0
    new-instance v1, LCC0;

    invoke-direct {v1, p1}, LCC0;-><init>(LPB0;)V

    invoke-virtual {v0, v1, p2}, LTi0;->b(LpC0;LRg2;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public c(Ljava/lang/Object;)LPB0;
    .locals 3

    iget-object v0, p0, LGU1;->a:Ljava/lang/Object;

    check-cast v0, LDe2;

    iget-object v0, v0, LDe2;->c:LTi0;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    if-nez p1, :cond_0

    sget-object p1, LcC0;->a:LcC0;

    return-object p1

    :cond_0
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v1

    new-instance v2, LEC0;

    invoke-direct {v2}, LEC0;-><init>()V

    invoke-virtual {v0, p1, v1, v2}, LTi0;->l(Ljava/lang/Object;Ljava/lang/reflect/Type;LHC0;)V

    invoke-virtual {v2}, LEC0;->i0()LPB0;

    move-result-object p1

    return-object p1
.end method

.method public get(I)Ll90;
    .locals 0

    iget-object p1, p0, LGU1;->a:Ljava/lang/Object;

    check-cast p1, Ll90;

    return-object p1
.end method

.method public n(Landroid/view/View;)Z
    .locals 4

    iget-object v0, p0, LGU1;->a:Ljava/lang/Object;

    check-cast v0, Lcom/google/android/material/behavior/SwipeDismissBehavior;

    invoke-virtual {v0, p1}, Lcom/google/android/material/behavior/SwipeDismissBehavior;->s(Landroid/view/View;)Z

    move-result v1

    const/4 v2, 0x0

    if-eqz v1, :cond_4

    invoke-virtual {p1}, Landroid/view/View;->getLayoutDirection()I

    move-result v1

    const/4 v3, 0x1

    if-ne v1, v3, :cond_0

    move v2, v3

    :cond_0
    iget v0, v0, Lcom/google/android/material/behavior/SwipeDismissBehavior;->d:I

    if-nez v0, :cond_1

    if-nez v2, :cond_2

    :cond_1
    if-ne v0, v3, :cond_3

    if-nez v2, :cond_3

    :cond_2
    invoke-virtual {p1}, Landroid/view/View;->getWidth()I

    move-result v0

    neg-int v0, v0

    goto :goto_0

    :cond_3
    invoke-virtual {p1}, Landroid/view/View;->getWidth()I

    move-result v0

    :goto_0
    sget-object v1, Lxn2;->a:Ljava/util/WeakHashMap;

    invoke-virtual {p1, v0}, Landroid/view/View;->offsetLeftAndRight(I)V

    const/4 v0, 0x0

    invoke-virtual {p1, v0}, Landroid/view/View;->setAlpha(F)V

    return v3

    :cond_4
    return v2
.end method
