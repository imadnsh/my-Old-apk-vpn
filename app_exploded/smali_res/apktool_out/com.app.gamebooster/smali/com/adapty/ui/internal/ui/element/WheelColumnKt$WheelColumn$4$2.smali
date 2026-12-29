.class final Lcom/adapty/ui/internal/ui/element/WheelColumnKt$WheelColumn$4$2;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/ui/internal/ui/element/WheelColumnKt;->WheelColumn-VED5Zb4(Ljava/util/List;ILkotlin/jvm/functions/Function1;Lh11;ZFIJJLzz;Lv72;JLAS1;LIb0;JLXB;III)V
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
.field final synthetic $$dirty1:I

.field final synthetic $backgroundColor:Lzz;

.field final synthetic $fontFamily:LIb0;

.field final synthetic $fontSize:J

.field final synthetic $halfVisible:I

.field final synthetic $itemHeightDp:F

.field final synthetic $itemHeightPx:F

.field final synthetic $labels:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic $listState:LxM0;

.field final synthetic $selectedTextColor:J

.field final synthetic $textColor:J

.field final synthetic $textDecoration:Lv72;


# direct methods
.method public constructor <init>(Ljava/util/List;LxM0;FIFLzz;JJJLIb0;Lv72;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "LxM0;",
            "FIF",
            "Lzz;",
            "JJJ",
            "LIb0;",
            "Lv72;",
            "I)V"
        }
    .end annotation

    iput-object p1, p0, Lcom/adapty/ui/internal/ui/element/WheelColumnKt$WheelColumn$4$2;->$labels:Ljava/util/List;

    iput-object p2, p0, Lcom/adapty/ui/internal/ui/element/WheelColumnKt$WheelColumn$4$2;->$listState:LxM0;

    iput p3, p0, Lcom/adapty/ui/internal/ui/element/WheelColumnKt$WheelColumn$4$2;->$itemHeightPx:F

    iput p4, p0, Lcom/adapty/ui/internal/ui/element/WheelColumnKt$WheelColumn$4$2;->$halfVisible:I

    iput p5, p0, Lcom/adapty/ui/internal/ui/element/WheelColumnKt$WheelColumn$4$2;->$itemHeightDp:F

    iput-object p6, p0, Lcom/adapty/ui/internal/ui/element/WheelColumnKt$WheelColumn$4$2;->$backgroundColor:Lzz;

    iput-wide p7, p0, Lcom/adapty/ui/internal/ui/element/WheelColumnKt$WheelColumn$4$2;->$selectedTextColor:J

    iput-wide p9, p0, Lcom/adapty/ui/internal/ui/element/WheelColumnKt$WheelColumn$4$2;->$textColor:J

    iput-wide p11, p0, Lcom/adapty/ui/internal/ui/element/WheelColumnKt$WheelColumn$4$2;->$fontSize:J

    iput-object p13, p0, Lcom/adapty/ui/internal/ui/element/WheelColumnKt$WheelColumn$4$2;->$fontFamily:LIb0;

    iput-object p14, p0, Lcom/adapty/ui/internal/ui/element/WheelColumnKt$WheelColumn$4$2;->$textDecoration:Lv72;

    iput p15, p0, Lcom/adapty/ui/internal/ui/element/WheelColumnKt$WheelColumn$4$2;->$$dirty1:I

    const/4 p1, 0x1

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LqM0;

    invoke-virtual {p0, p1}, Lcom/adapty/ui/internal/ui/element/WheelColumnKt$WheelColumn$4$2;->invoke(LqM0;)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method

.method public final invoke(LqM0;)V
    .locals 20

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    const-string v2, "$this$LazyColumn"

    invoke-static {v1, v2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    iget-object v2, v0, Lcom/adapty/ui/internal/ui/element/WheelColumnKt$WheelColumn$4$2;->$labels:Ljava/util/List;

    invoke-interface {v2}, Ljava/util/List;->size()I

    move-result v2

    new-instance v3, Lcom/adapty/ui/internal/ui/element/WheelColumnKt$WheelColumn$4$2$1;

    iget-object v4, v0, Lcom/adapty/ui/internal/ui/element/WheelColumnKt$WheelColumn$4$2;->$listState:LxM0;

    iget v5, v0, Lcom/adapty/ui/internal/ui/element/WheelColumnKt$WheelColumn$4$2;->$itemHeightPx:F

    iget v6, v0, Lcom/adapty/ui/internal/ui/element/WheelColumnKt$WheelColumn$4$2;->$halfVisible:I

    iget v7, v0, Lcom/adapty/ui/internal/ui/element/WheelColumnKt$WheelColumn$4$2;->$itemHeightDp:F

    iget-object v8, v0, Lcom/adapty/ui/internal/ui/element/WheelColumnKt$WheelColumn$4$2;->$labels:Ljava/util/List;

    iget-object v9, v0, Lcom/adapty/ui/internal/ui/element/WheelColumnKt$WheelColumn$4$2;->$backgroundColor:Lzz;

    iget-wide v10, v0, Lcom/adapty/ui/internal/ui/element/WheelColumnKt$WheelColumn$4$2;->$selectedTextColor:J

    iget-wide v12, v0, Lcom/adapty/ui/internal/ui/element/WheelColumnKt$WheelColumn$4$2;->$textColor:J

    iget-wide v14, v0, Lcom/adapty/ui/internal/ui/element/WheelColumnKt$WheelColumn$4$2;->$fontSize:J

    move-object/from16 v16, v3

    iget-object v3, v0, Lcom/adapty/ui/internal/ui/element/WheelColumnKt$WheelColumn$4$2;->$fontFamily:LIb0;

    move-object/from16 v17, v3

    iget-object v3, v0, Lcom/adapty/ui/internal/ui/element/WheelColumnKt$WheelColumn$4$2;->$textDecoration:Lv72;

    move-object/from16 v18, v3

    iget v3, v0, Lcom/adapty/ui/internal/ui/element/WheelColumnKt$WheelColumn$4$2;->$$dirty1:I

    move-object/from16 v19, v18

    move/from16 v18, v3

    move-object/from16 v3, v16

    move-object/from16 v16, v17

    move-object/from16 v17, v19

    invoke-direct/range {v3 .. v18}, Lcom/adapty/ui/internal/ui/element/WheelColumnKt$WheelColumn$4$2$1;-><init>(LxM0;FIFLjava/util/List;Lzz;JJJLIb0;Lv72;I)V

    .line 3
    new-instance v4, LwB;

    const/4 v5, 0x1

    const v6, -0x56285583

    invoke-direct {v4, v3, v5, v6}, LwB;-><init>(Ljava/lang/Object;ZI)V

    .line 4
    invoke-static {v1, v2, v4}, LqM0;->n(LqM0;ILwB;)V

    return-void
.end method
