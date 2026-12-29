.class final Lcom/adapty/ui/internal/ui/element/PagerElement$slideToPage$1;
.super LAF;
.source "SourceFile"


# annotations
.annotation runtime LdM;
    c = "com.adapty.ui.internal.ui.element.PagerElement"
    f = "PagerElement.kt"
    l = {
        0x170,
        0x171,
        0x174
    }
    m = "slideToPage"
.end annotation

.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/ui/internal/ui/element/PagerElement;->slideToPage(LXk1;ILcom/adapty/ui/internal/ui/attributes/Transition;ZLyF;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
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
.field I$0:I

.field L$0:Ljava/lang/Object;

.field label:I

.field synthetic result:Ljava/lang/Object;

.field final synthetic this$0:Lcom/adapty/ui/internal/ui/element/PagerElement;


# direct methods
.method public constructor <init>(Lcom/adapty/ui/internal/ui/element/PagerElement;LyF;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adapty/ui/internal/ui/element/PagerElement;",
            "LyF;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lcom/adapty/ui/internal/ui/element/PagerElement$slideToPage$1;->this$0:Lcom/adapty/ui/internal/ui/element/PagerElement;

    invoke-direct {p0, p2}, LAF;-><init>(LyF;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    iput-object p1, p0, Lcom/adapty/ui/internal/ui/element/PagerElement$slideToPage$1;->result:Ljava/lang/Object;

    iget p1, p0, Lcom/adapty/ui/internal/ui/element/PagerElement$slideToPage$1;->label:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, Lcom/adapty/ui/internal/ui/element/PagerElement$slideToPage$1;->label:I

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/element/PagerElement$slideToPage$1;->this$0:Lcom/adapty/ui/internal/ui/element/PagerElement;

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v1, 0x0

    const/4 v2, 0x0

    move-object v5, p0

    invoke-static/range {v0 .. v5}, Lcom/adapty/ui/internal/ui/element/PagerElement;->access$slideToPage(Lcom/adapty/ui/internal/ui/element/PagerElement;LXk1;ILcom/adapty/ui/internal/ui/attributes/Transition;ZLyF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
