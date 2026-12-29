.class public final LuC1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LeF;
.implements LIN1;
.implements LIP1;


# instance fields
.field public final a:Lsz1;

.field public final b:Lcom/facebook/react/uimanager/events/EventDispatcher;

.field public final c:I

.field public d:I

.field public e:I


# direct methods
.method public constructor <init>(Lsz1;I)V
    .locals 0

    packed-switch p2, :pswitch_data_0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LuC1;->a:Lsz1;

    invoke-static {p1}, LLV1;->C(Landroid/view/View;)Lcom/facebook/react/bridge/ReactContext;

    move-result-object p2

    invoke-virtual {p1}, Landroid/view/View;->getId()I

    move-result p1

    invoke-static {p2, p1}, LLV1;->z(Lcom/facebook/react/bridge/ReactContext;I)Lcom/facebook/react/uimanager/events/EventDispatcher;

    move-result-object p1

    iput-object p1, p0, LuC1;->b:Lcom/facebook/react/uimanager/events/EventDispatcher;

    invoke-static {p2}, LLV1;->E(Landroid/content/Context;)I

    move-result p1

    iput p1, p0, LuC1;->c:I

    return-void

    :pswitch_0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LuC1;->a:Lsz1;

    invoke-static {p1}, LLV1;->C(Landroid/view/View;)Lcom/facebook/react/bridge/ReactContext;

    move-result-object p2

    invoke-virtual {p1}, Landroid/view/View;->getId()I

    move-result p1

    invoke-static {p2, p1}, LLV1;->z(Lcom/facebook/react/bridge/ReactContext;I)Lcom/facebook/react/uimanager/events/EventDispatcher;

    move-result-object p1

    iput-object p1, p0, LuC1;->b:Lcom/facebook/react/uimanager/events/EventDispatcher;

    invoke-static {p2}, LLV1;->E(Landroid/content/Context;)I

    move-result p1

    iput p1, p0, LuC1;->c:I

    return-void

    :pswitch_1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LuC1;->a:Lsz1;

    invoke-static {p1}, LLV1;->C(Landroid/view/View;)Lcom/facebook/react/bridge/ReactContext;

    move-result-object p2

    invoke-virtual {p1}, Landroid/view/View;->getId()I

    move-result p1

    invoke-static {p2, p1}, LLV1;->z(Lcom/facebook/react/bridge/ReactContext;I)Lcom/facebook/react/uimanager/events/EventDispatcher;

    move-result-object p1

    iput-object p1, p0, LuC1;->b:Lcom/facebook/react/uimanager/events/EventDispatcher;

    invoke-static {p2}, LLV1;->E(Landroid/content/Context;)I

    move-result p1

    iput p1, p0, LuC1;->c:I

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method


# virtual methods
.method public a(II)V
    .locals 10

    int-to-double v0, p1

    int-to-double p1, p2

    invoke-static {v0, v1, p1, p2}, Ljava/lang/Math;->min(DD)D

    move-result-wide v2

    double-to-int v7, v2

    invoke-static {v0, v1, p1, p2}, Ljava/lang/Math;->max(DD)D

    move-result-wide p1

    double-to-int v8, p1

    iget p1, p0, LuC1;->d:I

    if-ne p1, v7, :cond_1

    iget p1, p0, LuC1;->e:I

    if-eq p1, v8, :cond_0

    goto :goto_0

    :cond_0
    return-void

    :cond_1
    :goto_0
    iget-object p1, p0, LuC1;->b:Lcom/facebook/react/uimanager/events/EventDispatcher;

    if-eqz p1, :cond_2

    new-instance v4, LdF;

    iget-object p2, p0, LuC1;->a:Lsz1;

    invoke-virtual {p2}, Landroid/view/View;->getId()I

    move-result v6

    const/4 v9, 0x1

    iget v5, p0, LuC1;->c:I

    invoke-direct/range {v4 .. v9}, LdF;-><init>(IIIII)V

    invoke-interface {p1, v4}, Lcom/facebook/react/uimanager/events/EventDispatcher;->g(Ld20;)V

    :cond_2
    iput v7, p0, LuC1;->d:I

    iput v8, p0, LuC1;->e:I

    return-void
.end method
