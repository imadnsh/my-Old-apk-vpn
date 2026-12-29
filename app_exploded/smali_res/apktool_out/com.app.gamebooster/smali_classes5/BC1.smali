.class public final LBC1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/text/TextWatcher;


# instance fields
.field public final a:Lsz1;

.field public final b:Lcom/facebook/react/uimanager/events/EventDispatcher;

.field public final c:I

.field public d:Ljava/lang/String;


# direct methods
.method public constructor <init>(LS92;Lsz1;)V
    .locals 1

    const-string v0, "reactContext"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, LBC1;->a:Lsz1;

    invoke-virtual {p2}, Landroid/view/View;->getId()I

    move-result p2

    invoke-static {p1, p2}, LLV1;->z(Lcom/facebook/react/bridge/ReactContext;I)Lcom/facebook/react/uimanager/events/EventDispatcher;

    move-result-object p2

    iput-object p2, p0, LBC1;->b:Lcom/facebook/react/uimanager/events/EventDispatcher;

    invoke-static {p1}, LLV1;->E(Landroid/content/Context;)I

    move-result p1

    iput p1, p0, LBC1;->c:I

    return-void
.end method


# virtual methods
.method public final afterTextChanged(Landroid/text/Editable;)V
    .locals 1

    const-string v0, "s"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    return-void
.end method

.method public final beforeTextChanged(Ljava/lang/CharSequence;III)V
    .locals 0

    const-string p2, "s"

    invoke-static {p1, p2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, LBC1;->d:Ljava/lang/String;

    return-void
.end method

.method public final onTextChanged(Ljava/lang/CharSequence;III)V
    .locals 5

    const-string v0, "s"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, LBC1;->a:Lsz1;

    invoke-virtual {v0}, Lsz1;->getDisableTextDiffing$ReactAndroid_release()Z

    move-result v1

    if-eqz v1, :cond_0

    goto :goto_0

    :cond_0
    if-nez p4, :cond_1

    if-nez p3, :cond_1

    goto :goto_0

    :cond_1
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    add-int v2, p2, p4

    invoke-virtual {v1, p2, v2}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object v1

    const-string v2, "substring(...)"

    invoke-static {v1, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v3, p0, LBC1;->d:Ljava/lang/String;

    if-eqz v3, :cond_5

    add-int v4, p2, p3

    invoke-virtual {v3, p2, v4}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object p2

    invoke-static {p2, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    if-ne p4, p3, :cond_2

    invoke-virtual {v1, p2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-eqz p2, :cond_2

    goto :goto_0

    :cond_2
    invoke-virtual {v0}, Lsz1;->getStateWrapper()Lt02;

    move-result-object p2

    if-eqz p2, :cond_3

    new-instance p3, Lcom/facebook/react/bridge/WritableNativeMap;

    invoke-direct {p3}, Lcom/facebook/react/bridge/WritableNativeMap;-><init>()V

    iget p4, v0, Lsz1;->l:I

    add-int/lit8 p4, p4, 0x1

    iput p4, v0, Lsz1;->l:I

    const-string v1, "mostRecentEventCount"

    invoke-interface {p3, v1, p4}, Lcom/facebook/react/bridge/WritableMap;->putInt(Ljava/lang/String;I)V

    const-string p4, "opaqueCacheId"

    invoke-virtual {v0}, Landroid/view/View;->getId()I

    move-result v1

    invoke-interface {p3, p4, v1}, Lcom/facebook/react/bridge/WritableMap;->putInt(Ljava/lang/String;I)V

    invoke-interface {p2, p3}, Lt02;->updateState(Lcom/facebook/react/bridge/WritableMap;)V

    :cond_3
    iget-object p2, p0, LBC1;->b:Lcom/facebook/react/uimanager/events/EventDispatcher;

    if-eqz p2, :cond_4

    new-instance p3, LtC1;

    invoke-virtual {v0}, Landroid/view/View;->getId()I

    move-result p4

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    iget v1, v0, Lsz1;->l:I

    add-int/lit8 v1, v1, 0x1

    iput v1, v0, Lsz1;->l:I

    iget v0, p0, LBC1;->c:I

    invoke-direct {p3, v0, p4, p1, v1}, LtC1;-><init>(IILjava/lang/String;I)V

    invoke-interface {p2, p3}, Lcom/facebook/react/uimanager/events/EventDispatcher;->g(Ld20;)V

    :cond_4
    :goto_0
    return-void

    :cond_5
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "Required value was null."

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method
