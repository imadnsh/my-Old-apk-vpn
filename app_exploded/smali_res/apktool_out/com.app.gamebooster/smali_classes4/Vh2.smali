.class public final LVh2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lai2;


# instance fields
.field public final synthetic a:I

.field public final b:I

.field public final c:Lcom/facebook/react/bridge/Callback;

.field public final synthetic d:Lei2;


# direct methods
.method public synthetic constructor <init>(Lei2;ILcom/facebook/react/bridge/Callback;I)V
    .locals 0

    iput p4, p0, LVh2;->a:I

    iput-object p1, p0, LVh2;->d:Lei2;

    iput p2, p0, LVh2;->b:I

    iput-object p3, p0, LVh2;->c:Lcom/facebook/react/bridge/Callback;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final execute()V
    .locals 8

    iget v0, p0, LVh2;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LVh2;->c:Lcom/facebook/react/bridge/Callback;

    const/4 v1, 0x0

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    iget-object v3, p0, LVh2;->d:Lei2;

    :try_start_0
    iget-object v4, v3, Lei2;->b:LN61;

    iget-object v3, v3, Lei2;->a:[I

    iget v5, p0, LVh2;->b:I

    invoke-virtual {v4, v5, v3}, LN61;->measure(I[I)V
    :try_end_0
    .catch Lcom/facebook/react/uimanager/NoSuchNativeViewException; {:try_start_0 .. :try_end_0} :catch_0

    aget v1, v3, v1

    int-to-float v1, v1

    invoke-static {v1}, Lth0;->W(F)F

    move-result v1

    const/4 v4, 0x1

    aget v4, v3, v4

    int-to-float v4, v4

    invoke-static {v4}, Lth0;->W(F)F

    move-result v4

    const/4 v5, 0x2

    aget v5, v3, v5

    int-to-float v5, v5

    invoke-static {v5}, Lth0;->W(F)F

    move-result v5

    const/4 v6, 0x3

    aget v3, v3, v6

    int-to-float v3, v3

    invoke-static {v3}, Lth0;->W(F)F

    move-result v3

    invoke-static {v5}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v5

    invoke-static {v3}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v3

    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v6

    invoke-static {v4}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v7

    move-object v4, v5

    move-object v5, v3

    move-object v3, v2

    filled-new-array/range {v2 .. v7}, [Ljava/lang/Object;

    move-result-object v1

    invoke-interface {v0, v1}, Lcom/facebook/react/bridge/Callback;->invoke([Ljava/lang/Object;)V

    goto :goto_0

    :catch_0
    new-array v1, v1, [Ljava/lang/Object;

    invoke-interface {v0, v1}, Lcom/facebook/react/bridge/Callback;->invoke([Ljava/lang/Object;)V

    :goto_0
    return-void

    :pswitch_0
    iget-object v0, p0, LVh2;->c:Lcom/facebook/react/bridge/Callback;

    iget-object v1, p0, LVh2;->d:Lei2;

    const/4 v2, 0x0

    :try_start_1
    iget-object v3, v1, Lei2;->b:LN61;

    iget-object v1, v1, Lei2;->a:[I

    iget v4, p0, LVh2;->b:I

    invoke-virtual {v3, v4, v1}, LN61;->measureInWindow(I[I)V
    :try_end_1
    .catch Lcom/facebook/react/uimanager/NoSuchNativeViewException; {:try_start_1 .. :try_end_1} :catch_1

    aget v2, v1, v2

    int-to-float v2, v2

    invoke-static {v2}, Lth0;->W(F)F

    move-result v2

    const/4 v3, 0x1

    aget v3, v1, v3

    int-to-float v3, v3

    invoke-static {v3}, Lth0;->W(F)F

    move-result v3

    const/4 v4, 0x2

    aget v4, v1, v4

    int-to-float v4, v4

    invoke-static {v4}, Lth0;->W(F)F

    move-result v4

    const/4 v5, 0x3

    aget v1, v1, v5

    int-to-float v1, v1

    invoke-static {v1}, Lth0;->W(F)F

    move-result v1

    invoke-static {v2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v2

    invoke-static {v3}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v3

    invoke-static {v4}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v4

    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v1

    filled-new-array {v2, v3, v4, v1}, [Ljava/lang/Object;

    move-result-object v1

    invoke-interface {v0, v1}, Lcom/facebook/react/bridge/Callback;->invoke([Ljava/lang/Object;)V

    goto :goto_1

    :catch_1
    new-array v1, v2, [Ljava/lang/Object;

    invoke-interface {v0, v1}, Lcom/facebook/react/bridge/Callback;->invoke([Ljava/lang/Object;)V

    :goto_1
    return-void

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
