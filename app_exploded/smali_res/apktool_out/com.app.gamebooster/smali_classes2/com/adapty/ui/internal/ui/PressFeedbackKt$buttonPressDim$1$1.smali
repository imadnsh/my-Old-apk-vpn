.class final Lcom/adapty/ui/internal/ui/PressFeedbackKt$buttonPressDim$1$1;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/ui/internal/ui/PressFeedbackKt;->buttonPressDim(Lh11;LSx0;LXB;I)Lh11;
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
    k = 0x3
    mv = {
        0x1,
        0x8,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field final synthetic $alpha$delegate:Ld02;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ld02;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Ld02;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ld02;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lcom/adapty/ui/internal/ui/PressFeedbackKt$buttonPressDim$1$1;->$alpha$delegate:Ld02;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lvi0;

    invoke-virtual {p0, p1}, Lcom/adapty/ui/internal/ui/PressFeedbackKt$buttonPressDim$1$1;->invoke(Lvi0;)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method

.method public final invoke(Lvi0;)V
    .locals 3

    const-string v0, "$this$graphicsLayer"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    iget-object v0, p0, Lcom/adapty/ui/internal/ui/PressFeedbackKt$buttonPressDim$1$1;->$alpha$delegate:Ld02;

    invoke-static {v0}, Lcom/adapty/ui/internal/ui/PressFeedbackKt;->access$buttonPressDim$lambda$1(Ld02;)F

    move-result v0

    check-cast p1, LBI1;

    invoke-virtual {p1, v0}, LBI1;->c(F)V

    .line 3
    iget v0, p1, LBI1;->o:I

    const/4 v1, 0x2

    if-ne v0, v1, :cond_0

    return-void

    .line 4
    :cond_0
    iget v0, p1, LBI1;->a:I

    const v2, 0x8000

    or-int/2addr v0, v2

    iput v0, p1, LBI1;->a:I

    .line 5
    iput v1, p1, LBI1;->o:I

    return-void
.end method
