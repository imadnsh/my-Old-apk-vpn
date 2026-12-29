.class final Lcom/adapty/ui/internal/ui/element/SectionElement$renderSection$2$1;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/ui/internal/ui/element/SectionElement;->renderSection(LHe0;LXB;I)V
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
.field final synthetic $duration:Ljava/lang/Integer;

.field final synthetic $easing:LNY;


# direct methods
.method public constructor <init>(Ljava/lang/Integer;LNY;)V
    .locals 0

    iput-object p1, p0, Lcom/adapty/ui/internal/ui/element/SectionElement$renderSection$2$1;->$duration:Ljava/lang/Integer;

    iput-object p2, p0, Lcom/adapty/ui/internal/ui/element/SectionElement$renderSection$2$1;->$easing:LNY;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Lkc;)LfF;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkc;",
            ")",
            "LfF;"
        }
    .end annotation

    const-string v0, "$this$AnimatedContent"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    iget-object p1, p0, Lcom/adapty/ui/internal/ui/element/SectionElement$renderSection$2$1;->$duration:Ljava/lang/Integer;

    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result p1

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/element/SectionElement$renderSection$2$1;->$easing:LNY;

    const/4 v1, 0x0

    const/4 v2, 0x2

    invoke-static {p1, v1, v0, v2}, LK8;->A0(IILNY;I)Llf2;

    move-result-object p1

    invoke-static {p1, v2}, Lj10;->d(Llf2;I)Lo10;

    move-result-object p1

    .line 3
    iget-object v0, p0, Lcom/adapty/ui/internal/ui/element/SectionElement$renderSection$2$1;->$duration:Ljava/lang/Integer;

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    iget-object v3, p0, Lcom/adapty/ui/internal/ui/element/SectionElement$renderSection$2$1;->$easing:LNY;

    invoke-static {v0, v1, v3, v2}, LK8;->A0(IILNY;I)Llf2;

    move-result-object v0

    invoke-static {v0, v2}, Lj10;->e(Llf2;I)LP30;

    move-result-object v0

    .line 4
    sget v1, Lfc;->b:I

    .line 5
    new-instance v1, LfF;

    invoke-direct {v1, p1, v0}, LfF;-><init>(Lo10;LP30;)V

    return-object v1
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lkc;

    invoke-virtual {p0, p1}, Lcom/adapty/ui/internal/ui/element/SectionElement$renderSection$2$1;->invoke(Lkc;)LfF;

    move-result-object p1

    return-object p1
.end method
