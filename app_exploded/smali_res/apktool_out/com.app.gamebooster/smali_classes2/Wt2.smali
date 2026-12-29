.class public final LWt2;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:LVt2;


# direct methods
.method public constructor <init>(Landroid/view/Window;Landroid/view/View;)V
    .locals 2

    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    new-instance v0, LzX1;

    invoke-direct {v0, p2}, LzX1;-><init>(Landroid/view/View;)V

    .line 9
    sget p2, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x23

    if-lt p2, v1, :cond_0

    .line 10
    new-instance p2, LUt2;

    .line 11
    invoke-direct {p2, p1, v0}, LTt2;-><init>(Landroid/view/Window;LzX1;)V

    .line 12
    iput-object p2, p0, LWt2;->a:LVt2;

    return-void

    :cond_0
    const/16 v1, 0x1e

    if-lt p2, v1, :cond_1

    .line 13
    new-instance p2, LTt2;

    invoke-direct {p2, p1, v0}, LTt2;-><init>(Landroid/view/Window;LzX1;)V

    iput-object p2, p0, LWt2;->a:LVt2;

    return-void

    .line 14
    :cond_1
    new-instance p2, LRt2;

    .line 15
    invoke-direct {p2, p1, v0}, LRt2;-><init>(Landroid/view/Window;LzX1;)V

    .line 16
    iput-object p2, p0, LWt2;->a:LVt2;

    return-void
.end method

.method public constructor <init>(Landroid/view/WindowInsetsController;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x23

    if-lt v0, v1, :cond_0

    .line 3
    new-instance v0, LUt2;

    new-instance v1, LzX1;

    invoke-direct {v1, p1}, LzX1;-><init>(Landroid/view/WindowInsetsController;)V

    .line 4
    invoke-direct {v0, p1, v1}, LTt2;-><init>(Landroid/view/WindowInsetsController;LzX1;)V

    .line 5
    iput-object v0, p0, LWt2;->a:LVt2;

    return-void

    .line 6
    :cond_0
    new-instance v0, LTt2;

    new-instance v1, LzX1;

    invoke-direct {v1, p1}, LzX1;-><init>(Landroid/view/WindowInsetsController;)V

    invoke-direct {v0, p1, v1}, LTt2;-><init>(Landroid/view/WindowInsetsController;LzX1;)V

    iput-object v0, p0, LWt2;->a:LVt2;

    return-void
.end method


# virtual methods
.method public final a(I)V
    .locals 1

    iget-object v0, p0, LWt2;->a:LVt2;

    invoke-virtual {v0, p1}, LVt2;->i(I)V

    return-void
.end method

.method public final b(Z)V
    .locals 1

    iget-object v0, p0, LWt2;->a:LVt2;

    invoke-virtual {v0, p1}, LVt2;->m(Z)V

    return-void
.end method

.method public final c(I)V
    .locals 1

    iget-object v0, p0, LWt2;->a:LVt2;

    invoke-virtual {v0, p1}, LVt2;->o(I)V

    return-void
.end method
