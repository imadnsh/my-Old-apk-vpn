.class public final La8;
.super Lbl;
.source "SourceFile"

# interfaces
.implements LRa0;


# instance fields
.field public final a:LT41;

.field public final b:LTP1;

.field public final c:Landroidx/compose/ui/platform/AndroidComposeView;

.field public final d:LkE1;

.field public final e:Ljava/lang/String;

.field public final f:Landroid/graphics/Rect;

.field public final g:Landroid/view/autofill/AutofillId;

.field public final h:Lq31;

.field public i:Z


# direct methods
.method public constructor <init>(LT41;LTP1;Landroidx/compose/ui/platform/AndroidComposeView;LkE1;Ljava/lang/String;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, La8;->a:LT41;

    iput-object p2, p0, La8;->b:LTP1;

    iput-object p3, p0, La8;->c:Landroidx/compose/ui/platform/AndroidComposeView;

    iput-object p4, p0, La8;->d:LkE1;

    iput-object p5, p0, La8;->e:Ljava/lang/String;

    new-instance p1, Landroid/graphics/Rect;

    invoke-direct {p1}, Landroid/graphics/Rect;-><init>()V

    iput-object p1, p0, La8;->f:Landroid/graphics/Rect;

    const/4 p1, 0x1

    invoke-virtual {p3, p1}, Landroid/view/View;->setImportantForAutofill(I)V

    invoke-virtual {p3}, Landroid/view/View;->getAutofillId()Landroid/view/autofill/AutofillId;

    move-result-object p1

    if-eqz p1, :cond_0

    iput-object p1, p0, La8;->g:Landroid/view/autofill/AutofillId;

    new-instance p1, Lq31;

    invoke-direct {p1}, Lq31;-><init>()V

    iput-object p1, p0, La8;->h:Lq31;

    return-void

    :cond_0
    const-string p1, "Required value was null."

    invoke-static {p1}, LLz;->q(Ljava/lang/String;)Lkotlin/KotlinNothingValueException;

    move-result-object p1

    throw p1
.end method


# virtual methods
.method public final a(Ljb0;Ljb0;)V
    .locals 2

    if-eqz p1, :cond_1

    invoke-static {p1}, LIK1;->s0(LJQ;)Landroidx/compose/ui/node/LayoutNode;

    move-result-object p1

    if-eqz p1, :cond_1

    invoke-virtual {p1}, Landroidx/compose/ui/node/LayoutNode;->y()LKP1;

    move-result-object v0

    if-eqz v0, :cond_1

    iget-object v0, v0, LKP1;->a:LO31;

    sget-object v1, LJP1;->g:LXP1;

    invoke-virtual {v0, v1}, LO31;->b(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_0

    sget-object v1, LJP1;->h:LXP1;

    invoke-virtual {v0, v1}, LO31;->b(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    :cond_0
    iget p1, p1, Landroidx/compose/ui/node/LayoutNode;->b:I

    iget-object v0, p0, La8;->a:LT41;

    iget-object v0, v0, LT41;->b:Ljava/lang/Object;

    check-cast v0, Landroid/view/autofill/AutofillManager;

    iget-object v1, p0, La8;->c:Landroidx/compose/ui/platform/AndroidComposeView;

    invoke-virtual {v0, v1, p1}, Landroid/view/autofill/AutofillManager;->notifyViewExited(Landroid/view/View;I)V

    :cond_1
    if-eqz p2, :cond_4

    invoke-static {p2}, LIK1;->s0(LJQ;)Landroidx/compose/ui/node/LayoutNode;

    move-result-object p1

    if-eqz p1, :cond_4

    invoke-virtual {p1}, Landroidx/compose/ui/node/LayoutNode;->y()LKP1;

    move-result-object p2

    if-eqz p2, :cond_4

    iget-object p2, p2, LKP1;->a:LO31;

    sget-object v0, LJP1;->g:LXP1;

    invoke-virtual {p2, v0}, LO31;->b(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_3

    sget-object v0, LJP1;->h:LXP1;

    invoke-virtual {p2, v0}, LO31;->b(Ljava/lang/Object;)Z

    move-result p2

    if-eqz p2, :cond_2

    goto :goto_0

    :cond_2
    return-void

    :cond_3
    :goto_0
    iget p1, p1, Landroidx/compose/ui/node/LayoutNode;->b:I

    iget-object p2, p0, La8;->d:LkE1;

    iget-object p2, p2, LkE1;->a:LH9;

    new-instance v0, LY7;

    invoke-direct {v0, p0, p1}, LY7;-><init>(La8;I)V

    invoke-virtual {p2, p1, v0}, LH9;->y(ILIe0;)V

    :cond_4
    return-void
.end method
