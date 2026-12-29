.class final Lcom/adapty/ui/internal/ui/element/WheelColumnKt$WheelColumn$4$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/compose/ui/input/pointer/PointerInputEventHandler;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/ui/internal/ui/element/WheelColumnKt;->WheelColumn-VED5Zb4(Ljava/util/List;ILkotlin/jvm/functions/Function1;Lh11;ZFIJJLzz;Lv72;JLAS1;LIb0;JLXB;III)V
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
.field final synthetic $centeredIndex$delegate:Ld02;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ld02;"
        }
    .end annotation
.end field

.field final synthetic $coroutineScope:LSG;

.field final synthetic $labelsLastIndexState:Ld02;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ld02;"
        }
    .end annotation
.end field

.field final synthetic $listState:LxM0;


# direct methods
.method public constructor <init>(LxM0;LSG;Ld02;Ld02;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LxM0;",
            "LSG;",
            "Ld02;",
            "Ld02;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lcom/adapty/ui/internal/ui/element/WheelColumnKt$WheelColumn$4$1;->$listState:LxM0;

    iput-object p2, p0, Lcom/adapty/ui/internal/ui/element/WheelColumnKt$WheelColumn$4$1;->$coroutineScope:LSG;

    iput-object p3, p0, Lcom/adapty/ui/internal/ui/element/WheelColumnKt$WheelColumn$4$1;->$labelsLastIndexState:Ld02;

    iput-object p4, p0, Lcom/adapty/ui/internal/ui/element/WheelColumnKt$WheelColumn$4$1;->$centeredIndex$delegate:Ld02;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke(LYp1;LyF;)Ljava/lang/Object;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LYp1;",
            "LyF;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    new-instance v0, Lcom/adapty/ui/internal/ui/element/WheelColumnKt$WheelColumn$4$1$invoke$2;

    iget-object v1, p0, Lcom/adapty/ui/internal/ui/element/WheelColumnKt$WheelColumn$4$1;->$listState:LxM0;

    iget-object v2, p0, Lcom/adapty/ui/internal/ui/element/WheelColumnKt$WheelColumn$4$1;->$coroutineScope:LSG;

    iget-object v3, p0, Lcom/adapty/ui/internal/ui/element/WheelColumnKt$WheelColumn$4$1;->$labelsLastIndexState:Ld02;

    iget-object v4, p0, Lcom/adapty/ui/internal/ui/element/WheelColumnKt$WheelColumn$4$1;->$centeredIndex$delegate:Ld02;

    const/4 v5, 0x0

    invoke-direct/range {v0 .. v5}, Lcom/adapty/ui/internal/ui/element/WheelColumnKt$WheelColumn$4$1$invoke$2;-><init>(LxM0;LSG;Ld02;Ld02;LyF;)V

    invoke-static {p1, v0, p2}, LU51;->n(LYp1;Lkotlin/jvm/functions/Function2;LyF;)Ljava/lang/Object;

    move-result-object p1

    sget-object p2, LTG;->a:LTG;

    if-ne p1, p2, :cond_0

    return-object p1

    :cond_0
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
