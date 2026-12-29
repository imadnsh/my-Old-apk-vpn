.class public final LD42;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:LC42;

.field public final b:Ljava/util/ArrayList;

.field public c:LSw0;

.field public d:LSw0;

.field public e:I


# direct methods
.method public constructor <init>(Landroid/view/ViewGroup;)V
    .locals 4

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, LD42;->b:Ljava/util/ArrayList;

    sget-object v0, LSw0;->e:LSw0;

    iput-object v0, p0, LD42;->c:LSw0;

    iput-object v0, p0, LD42;->d:LSw0;

    invoke-virtual {p1}, Landroid/view/View;->getBackground()Landroid/graphics/drawable/Drawable;

    move-result-object v0

    instance-of v1, v0, Landroid/graphics/drawable/ColorDrawable;

    const/4 v2, 0x0

    if-eqz v1, :cond_0

    check-cast v0, Landroid/graphics/drawable/ColorDrawable;

    invoke-virtual {v0}, Landroid/graphics/drawable/ColorDrawable;->getColor()I

    move-result v0

    goto :goto_0

    :cond_0
    move v0, v2

    :goto_0
    iput v0, p0, LD42;->e:I

    new-instance v0, LC42;

    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v1

    invoke-direct {v0, p0, v1, p1}, LC42;-><init>(LD42;Landroid/content/Context;Landroid/view/ViewGroup;)V

    iput-object v0, p0, LD42;->a:LC42;

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, Landroid/view/View;->setWillNotDraw(Z)V

    new-instance v1, LFb;

    const/4 v3, 0x6

    invoke-direct {v1, p0, v3}, LFb;-><init>(Ljava/lang/Object;I)V

    sget-object v3, Lxn2;->a:Ljava/util/WeakHashMap;

    invoke-static {v0, v1}, Lpn2;->m(Landroid/view/View;LLd1;)V

    new-instance v1, LZM1;

    invoke-direct {v1, p0}, LZM1;-><init>(LD42;)V

    invoke-static {v0, v1}, Lxn2;->s(Landroid/view/View;Lnt2;)V

    invoke-virtual {p1, v0, v2}, Landroid/view/ViewGroup;->addView(Landroid/view/View;I)V

    return-void
.end method
