.class public final LGn2;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:LTC1;

.field public b:I

.field public c:[I


# direct methods
.method public constructor <init>(LTC1;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LGn2;->a:LTC1;

    return-void
.end method


# virtual methods
.method public final a(II)I
    .locals 6

    iget-object v0, p0, LGn2;->c:[I

    if-eqz v0, :cond_1

    array-length v1, v0

    if-ge p2, v1, :cond_0

    aget v1, v0, p2

    if-lt v1, p1, :cond_1

    :cond_0
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    filled-new-array {v1, v2}, [Ljava/lang/Object;

    move-result-object v1

    const-string v2, "ReactNative"

    const-string v3, "getChildDrawingOrder index out of bounds! Please check any custom view manipulations you may have done. childCount = %d, index = %d"

    invoke-static {v2, v3, v1}, Lv50;->u(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Object;)V

    invoke-virtual {p0}, LGn2;->b()V

    :cond_1
    if-nez v0, :cond_4

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    const/4 v1, 0x0

    move v2, v1

    :goto_0
    iget-object v3, p0, LGn2;->a:LTC1;

    if-ge v2, p1, :cond_2

    invoke-virtual {v3, v2}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    move-result-object v3

    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_2
    new-instance v2, LNQ1;

    const/4 v4, 0x6

    invoke-direct {v2, v4}, LNQ1;-><init>(I)V

    new-instance v4, LNA;

    const/4 v5, 0x5

    invoke-direct {v4, v2, v5}, LNA;-><init>(Ljava/lang/Object;I)V

    invoke-static {v0, v4}, Lxz;->w0(Ljava/util/List;Ljava/util/Comparator;)V

    new-array v2, p1, [I

    :goto_1
    if-ge v1, p1, :cond_3

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v4

    const-string v5, "get(...)"

    invoke-static {v4, v5}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v4, Landroid/view/View;

    invoke-virtual {v3, v4}, Landroid/view/ViewGroup;->indexOfChild(Landroid/view/View;)I

    move-result v4

    aput v4, v2, v1

    add-int/lit8 v1, v1, 0x1

    goto :goto_1

    :cond_3
    iput-object v2, p0, LGn2;->c:[I

    move-object v0, v2

    :cond_4
    aget p1, v0, p2

    return p1
.end method

.method public final b()V
    .locals 5

    const/4 v0, 0x0

    iput v0, p0, LGn2;->b:I

    iget-object v1, p0, LGn2;->a:LTC1;

    invoke-virtual {v1}, Landroid/view/ViewGroup;->getChildCount()I

    move-result v2

    :goto_0
    if-ge v0, v2, :cond_1

    invoke-virtual {v1, v0}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    move-result-object v3

    sget-object v4, Lcom/facebook/react/uimanager/ViewGroupManager;->Companion:LHn2;

    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v3}, LHn2;->a(Landroid/view/View;)Ljava/lang/Integer;

    move-result-object v3

    if-eqz v3, :cond_0

    iget v3, p0, LGn2;->b:I

    add-int/lit8 v3, v3, 0x1

    iput v3, p0, LGn2;->b:I

    :cond_0
    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_1
    const/4 v0, 0x0

    iput-object v0, p0, LGn2;->c:[I

    return-void
.end method
