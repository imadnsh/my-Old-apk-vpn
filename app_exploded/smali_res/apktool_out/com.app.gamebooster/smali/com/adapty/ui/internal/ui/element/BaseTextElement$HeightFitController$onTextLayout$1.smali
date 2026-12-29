.class final Lcom/adapty/ui/internal/ui/element/BaseTextElement$HeightFitController$onTextLayout$1;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/ui/internal/ui/element/BaseTextElement$HeightFitController;-><init>(I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LEI0;",
        "Lkotlin/jvm/functions/Function1;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0003\u0010\u0004"
    }
    d2 = {
        "Le92;",
        "result",
        "LTi2;",
        "invoke",
        "(Le92;)V",
        "<anonymous>"
    }
    k = 0x3
    mv = {
        0x1,
        0x8,
        0x0
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/adapty/ui/internal/ui/element/BaseTextElement$HeightFitController;


# direct methods
.method public constructor <init>(Lcom/adapty/ui/internal/ui/element/BaseTextElement$HeightFitController;)V
    .locals 0

    iput-object p1, p0, Lcom/adapty/ui/internal/ui/element/BaseTextElement$HeightFitController$onTextLayout$1;->this$0:Lcom/adapty/ui/internal/ui/element/BaseTextElement$HeightFitController;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Le92;

    invoke-virtual {p0, p1}, Lcom/adapty/ui/internal/ui/element/BaseTextElement$HeightFitController$onTextLayout$1;->invoke(Le92;)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method

.method public final invoke(Le92;)V
    .locals 6

    const-string v0, "result"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p1, Le92;->a:LZ82;

    iget-object p1, p1, Le92;->b:LS21;

    .line 2
    iget-object v1, p0, Lcom/adapty/ui/internal/ui/element/BaseTextElement$HeightFitController$onTextLayout$1;->this$0:Lcom/adapty/ui/internal/ui/element/BaseTextElement$HeightFitController;

    invoke-virtual {v1}, Lcom/adapty/ui/internal/ui/element/BaseTextElement$HeightFitController;->getMaxLines()LV31;

    move-result-object v1

    invoke-interface {v1}, Ld02;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Number;

    invoke-virtual {v1}, Ljava/lang/Number;->intValue()I

    move-result v1

    iget-object v2, p0, Lcom/adapty/ui/internal/ui/element/BaseTextElement$HeightFitController$onTextLayout$1;->this$0:Lcom/adapty/ui/internal/ui/element/BaseTextElement$HeightFitController;

    invoke-virtual {v2}, Lcom/adapty/ui/internal/ui/element/BaseTextElement$HeightFitController;->getCap()I

    move-result v2

    if-ne v1, v2, :cond_1

    .line 3
    iget-object v1, p0, Lcom/adapty/ui/internal/ui/element/BaseTextElement$HeightFitController$onTextLayout$1;->this$0:Lcom/adapty/ui/internal/ui/element/BaseTextElement$HeightFitController;

    .line 4
    iget v2, p1, LS21;->f:I

    .line 5
    new-array v3, v2, [F

    const/4 v4, 0x0

    :goto_0
    if-ge v4, v2, :cond_0

    .line 6
    invoke-virtual {p1, v4}, LS21;->b(I)F

    move-result v5

    .line 7
    aput v5, v3, v4

    add-int/lit8 v4, v4, 0x1

    goto :goto_0

    :cond_0
    invoke-static {v1, v3}, Lcom/adapty/ui/internal/ui/element/BaseTextElement$HeightFitController;->access$setIdealBottoms$p(Lcom/adapty/ui/internal/ui/element/BaseTextElement$HeightFitController;[F)V

    .line 8
    iget-object p1, p0, Lcom/adapty/ui/internal/ui/element/BaseTextElement$HeightFitController$onTextLayout$1;->this$0:Lcom/adapty/ui/internal/ui/element/BaseTextElement$HeightFitController;

    .line 9
    iget-wide v0, v0, LZ82;->j:J

    .line 10
    invoke-static {v0, v1}, LqE;->h(J)I

    move-result v0

    invoke-static {p1, v0}, Lcom/adapty/ui/internal/ui/element/BaseTextElement$HeightFitController;->access$setCapturedWidth$p(Lcom/adapty/ui/internal/ui/element/BaseTextElement$HeightFitController;I)V

    return-void

    .line 11
    :cond_1
    iget-wide v0, v0, LZ82;->j:J

    .line 12
    invoke-static {v0, v1}, LqE;->h(J)I

    move-result p1

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/element/BaseTextElement$HeightFitController$onTextLayout$1;->this$0:Lcom/adapty/ui/internal/ui/element/BaseTextElement$HeightFitController;

    invoke-static {v0}, Lcom/adapty/ui/internal/ui/element/BaseTextElement$HeightFitController;->access$getCapturedWidth$p(Lcom/adapty/ui/internal/ui/element/BaseTextElement$HeightFitController;)I

    move-result v0

    if-eq p1, v0, :cond_2

    .line 13
    iget-object p1, p0, Lcom/adapty/ui/internal/ui/element/BaseTextElement$HeightFitController$onTextLayout$1;->this$0:Lcom/adapty/ui/internal/ui/element/BaseTextElement$HeightFitController;

    const/4 v0, 0x0

    invoke-static {p1, v0}, Lcom/adapty/ui/internal/ui/element/BaseTextElement$HeightFitController;->access$setIdealBottoms$p(Lcom/adapty/ui/internal/ui/element/BaseTextElement$HeightFitController;[F)V

    .line 14
    iget-object p1, p0, Lcom/adapty/ui/internal/ui/element/BaseTextElement$HeightFitController$onTextLayout$1;->this$0:Lcom/adapty/ui/internal/ui/element/BaseTextElement$HeightFitController;

    invoke-virtual {p1}, Lcom/adapty/ui/internal/ui/element/BaseTextElement$HeightFitController;->getMaxLines()LV31;

    move-result-object p1

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/element/BaseTextElement$HeightFitController$onTextLayout$1;->this$0:Lcom/adapty/ui/internal/ui/element/BaseTextElement$HeightFitController;

    invoke-virtual {v0}, Lcom/adapty/ui/internal/ui/element/BaseTextElement$HeightFitController;->getCap()I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-interface {p1, v0}, LV31;->setValue(Ljava/lang/Object;)V

    :cond_2
    return-void
.end method
