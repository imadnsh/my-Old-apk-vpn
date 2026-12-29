.class public final LUh2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lai2;


# instance fields
.field public final a:I

.field public final b:F

.field public final c:F

.field public final d:Lcom/facebook/react/bridge/Callback;

.field public final synthetic e:Lei2;


# direct methods
.method public constructor <init>(Lei2;IFFLcom/facebook/react/bridge/Callback;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LUh2;->e:Lei2;

    iput p2, p0, LUh2;->a:I

    iput p3, p0, LUh2;->b:F

    iput p4, p0, LUh2;->c:F

    iput-object p5, p0, LUh2;->d:Lcom/facebook/react/bridge/Callback;

    return-void
.end method


# virtual methods
.method public final execute()V
    .locals 10

    iget v0, p0, LUh2;->a:I

    iget-object v1, p0, LUh2;->d:Lcom/facebook/react/bridge/Callback;

    iget-object v2, p0, LUh2;->e:Lei2;

    const/4 v3, 0x0

    :try_start_0
    iget-object v4, v2, Lei2;->b:LN61;

    iget-object v5, v2, Lei2;->b:LN61;

    iget-object v2, v2, Lei2;->a:[I

    invoke-virtual {v4, v0, v2}, LN61;->measure(I[I)V
    :try_end_0
    .catch Lcom/facebook/react/uimanager/IllegalViewOperationException; {:try_start_0 .. :try_end_0} :catch_1

    aget v4, v2, v3

    int-to-float v4, v4

    const/4 v6, 0x1

    aget v7, v2, v6

    int-to-float v7, v7

    iget v8, p0, LUh2;->b:F

    iget v9, p0, LUh2;->c:F

    invoke-virtual {v5, v0, v8, v9}, LN61;->findTargetTagForTouch(IFF)I

    move-result v0

    :try_start_1
    invoke-virtual {v5, v0, v2}, LN61;->measure(I[I)V
    :try_end_1
    .catch Lcom/facebook/react/uimanager/IllegalViewOperationException; {:try_start_1 .. :try_end_1} :catch_0

    aget v3, v2, v3

    int-to-float v3, v3

    sub-float/2addr v3, v4

    invoke-static {v3}, Lth0;->W(F)F

    move-result v3

    aget v4, v2, v6

    int-to-float v4, v4

    sub-float/2addr v4, v7

    invoke-static {v4}, Lth0;->W(F)F

    move-result v4

    const/4 v5, 0x2

    aget v5, v2, v5

    int-to-float v5, v5

    invoke-static {v5}, Lth0;->W(F)F

    move-result v5

    const/4 v6, 0x3

    aget v2, v2, v6

    int-to-float v2, v2

    invoke-static {v2}, Lth0;->W(F)F

    move-result v2

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-static {v3}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v3

    invoke-static {v4}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v4

    invoke-static {v5}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v5

    invoke-static {v2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v2

    filled-new-array {v0, v3, v4, v5, v2}, [Ljava/lang/Object;

    move-result-object v0

    invoke-interface {v1, v0}, Lcom/facebook/react/bridge/Callback;->invoke([Ljava/lang/Object;)V

    return-void

    :catch_0
    new-array v0, v3, [Ljava/lang/Object;

    invoke-interface {v1, v0}, Lcom/facebook/react/bridge/Callback;->invoke([Ljava/lang/Object;)V

    return-void

    :catch_1
    new-array v0, v3, [Ljava/lang/Object;

    invoke-interface {v1, v0}, Lcom/facebook/react/bridge/Callback;->invoke([Ljava/lang/Object;)V

    return-void
.end method
