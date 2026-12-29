.class public final Lcom/ironsource/Va$d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ironsource/Va;->a(Lcom/ironsource/c3;Lcom/ironsource/w3;Ljava/lang/Long;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field final synthetic a:Lcom/ironsource/Va;

.field final synthetic b:Lcom/ironsource/c3;

.field final synthetic c:Lcom/ironsource/w3;

.field final synthetic d:Ljava/lang/Long;


# direct methods
.method public constructor <init>(Lcom/ironsource/Va;Lcom/ironsource/c3;Lcom/ironsource/w3;Ljava/lang/Long;)V
    .locals 0

    iput-object p1, p0, Lcom/ironsource/Va$d;->a:Lcom/ironsource/Va;

    iput-object p2, p0, Lcom/ironsource/Va$d;->b:Lcom/ironsource/c3;

    iput-object p3, p0, Lcom/ironsource/Va$d;->c:Lcom/ironsource/w3;

    iput-object p4, p0, Lcom/ironsource/Va$d;->d:Ljava/lang/Long;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method private static final a(Lcom/ironsource/Va;Lcom/ironsource/c3;Lcom/ironsource/w3;)V
    .locals 6

    const/4 v4, 0x4

    const/4 v5, 0x0

    const/4 v3, 0x0

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    .line 1
    invoke-static/range {v0 .. v5}, Lcom/ironsource/Va;->a(Lcom/ironsource/Va;Lcom/ironsource/c3;Lcom/ironsource/w3;ZILjava/lang/Object;)V

    return-void
.end method

.method private static final a(Lcom/ironsource/Va;Lcom/ironsource/c3;Ljava/lang/Long;)V
    .locals 1

    .line 2
    new-instance v0, Lcom/ironsource/Ya;

    invoke-direct {v0, p0, p1, p2}, Lcom/ironsource/Ya;-><init>(Lcom/ironsource/Va;Lcom/ironsource/c3;Ljava/lang/Long;)V

    .line 3
    invoke-virtual {p0, v0}, Lcom/ironsource/Va;->a(Lcom/ironsource/eb;)V

    return-void
.end method

.method public static synthetic b(Lcom/ironsource/Va;Lcom/ironsource/c3;Ljava/lang/Long;)V
    .locals 0

    invoke-static {p0, p1, p2}, Lcom/ironsource/Va$d;->a(Lcom/ironsource/Va;Lcom/ironsource/c3;Ljava/lang/Long;)V

    return-void
.end method

.method public static synthetic c(Lcom/ironsource/Va;Lcom/ironsource/c3;Lcom/ironsource/w3;)V
    .locals 0

    invoke-static {p0, p1, p2}, Lcom/ironsource/Va$d;->a(Lcom/ironsource/Va;Lcom/ironsource/c3;Lcom/ironsource/w3;)V

    return-void
.end method


# virtual methods
.method public onGlobalLayout()V
    .locals 6

    iget-object v0, p0, Lcom/ironsource/Va$d;->a:Lcom/ironsource/Va;

    invoke-virtual {v0}, Lcom/ironsource/Va;->j()Lcom/ironsource/n3;

    move-result-object v0

    invoke-virtual {v0}, Landroid/view/View;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    move-result-object v0

    invoke-virtual {v0}, Landroid/view/ViewTreeObserver;->isAlive()Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Lcom/ironsource/Va$d;->a:Lcom/ironsource/Va;

    invoke-virtual {v0}, Lcom/ironsource/Va;->j()Lcom/ironsource/n3;

    move-result-object v0

    invoke-virtual {v0}, Landroid/view/View;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    move-result-object v0

    invoke-virtual {v0, p0}, Landroid/view/ViewTreeObserver;->removeOnGlobalLayoutListener(Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;)V

    :cond_0
    iget-object v0, p0, Lcom/ironsource/Va$d;->a:Lcom/ironsource/Va;

    invoke-virtual {v0}, Lcom/ironsource/Va;->j()Lcom/ironsource/n3;

    move-result-object v0

    new-instance v1, Landroid/graphics/Rect;

    invoke-direct {v1}, Landroid/graphics/Rect;-><init>()V

    invoke-static {v0, v1}, Lcom/ironsource/Wg;->a(Landroid/view/View;Landroid/graphics/Rect;)Z

    move-result v0

    if-eqz v0, :cond_1

    iget-object v0, p0, Lcom/ironsource/Va$d;->a:Lcom/ironsource/Va;

    invoke-virtual {v0}, Lcom/ironsource/Va;->a()Lcom/ironsource/x0;

    move-result-object v0

    iget-object v1, p0, Lcom/ironsource/Va$d;->a:Lcom/ironsource/Va;

    iget-object v2, p0, Lcom/ironsource/Va$d;->b:Lcom/ironsource/c3;

    iget-object v3, p0, Lcom/ironsource/Va$d;->c:Lcom/ironsource/w3;

    new-instance v4, Ltl2;

    const/4 v5, 0x1

    invoke-direct {v4, v1, v2, v3, v5}, Ltl2;-><init>(Lcom/ironsource/Va;Lcom/ironsource/c3;Lcom/ironsource/w3;I)V

    invoke-virtual {v0, v4}, Lcom/ironsource/Kb;->a(Ljava/lang/Runnable;)V

    return-void

    :cond_1
    iget-object v0, p0, Lcom/ironsource/Va$d;->a:Lcom/ironsource/Va;

    invoke-virtual {v0}, Lcom/ironsource/Va;->a()Lcom/ironsource/x0;

    move-result-object v0

    iget-object v1, p0, Lcom/ironsource/Va$d;->a:Lcom/ironsource/Va;

    iget-object v2, p0, Lcom/ironsource/Va$d;->b:Lcom/ironsource/c3;

    iget-object v3, p0, Lcom/ironsource/Va$d;->d:Ljava/lang/Long;

    new-instance v4, Lul2;

    const/4 v5, 0x1

    invoke-direct {v4, v1, v2, v3, v5}, Lul2;-><init>(Lcom/ironsource/Va;Lcom/ironsource/c3;Ljava/lang/Long;I)V

    invoke-virtual {v0, v4}, Lcom/ironsource/Kb;->a(Ljava/lang/Runnable;)V

    return-void
.end method
