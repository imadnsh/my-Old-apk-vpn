.class final Lcom/adapty/ui/internal/ui/element/WheelColumnKt$WheelColumn$1;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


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
        "Lkotlin/jvm/functions/Function2;"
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
.field final synthetic $$changed:I

.field final synthetic $$changed1:I

.field final synthetic $$default:I

.field final synthetic $backgroundColor:Lzz;

.field final synthetic $enabled:Z

.field final synthetic $fontFamily:LIb0;

.field final synthetic $fontSize:J

.field final synthetic $indicatorColor:J

.field final synthetic $indicatorShape:LAS1;

.field final synthetic $itemHeightDp:F

.field final synthetic $labels:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic $modifier:Lh11;

.field final synthetic $onSelectedIndexChange:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1;"
        }
    .end annotation
.end field

.field final synthetic $selectedIndex:I

.field final synthetic $selectedTextColor:J

.field final synthetic $textColor:J

.field final synthetic $textDecoration:Lv72;

.field final synthetic $visibleItems:I


# direct methods
.method public constructor <init>(Ljava/util/List;ILkotlin/jvm/functions/Function1;Lh11;ZFIJJLzz;Lv72;JLAS1;LIb0;JIII)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;I",
            "Lkotlin/jvm/functions/Function1;",
            "Lh11;",
            "ZFIJJ",
            "Lzz;",
            "Lv72;",
            "J",
            "LAS1;",
            "LIb0;",
            "JIII)V"
        }
    .end annotation

    iput-object p1, p0, Lcom/adapty/ui/internal/ui/element/WheelColumnKt$WheelColumn$1;->$labels:Ljava/util/List;

    iput p2, p0, Lcom/adapty/ui/internal/ui/element/WheelColumnKt$WheelColumn$1;->$selectedIndex:I

    iput-object p3, p0, Lcom/adapty/ui/internal/ui/element/WheelColumnKt$WheelColumn$1;->$onSelectedIndexChange:Lkotlin/jvm/functions/Function1;

    iput-object p4, p0, Lcom/adapty/ui/internal/ui/element/WheelColumnKt$WheelColumn$1;->$modifier:Lh11;

    iput-boolean p5, p0, Lcom/adapty/ui/internal/ui/element/WheelColumnKt$WheelColumn$1;->$enabled:Z

    iput p6, p0, Lcom/adapty/ui/internal/ui/element/WheelColumnKt$WheelColumn$1;->$itemHeightDp:F

    iput p7, p0, Lcom/adapty/ui/internal/ui/element/WheelColumnKt$WheelColumn$1;->$visibleItems:I

    iput-wide p8, p0, Lcom/adapty/ui/internal/ui/element/WheelColumnKt$WheelColumn$1;->$textColor:J

    iput-wide p10, p0, Lcom/adapty/ui/internal/ui/element/WheelColumnKt$WheelColumn$1;->$selectedTextColor:J

    iput-object p12, p0, Lcom/adapty/ui/internal/ui/element/WheelColumnKt$WheelColumn$1;->$backgroundColor:Lzz;

    iput-object p13, p0, Lcom/adapty/ui/internal/ui/element/WheelColumnKt$WheelColumn$1;->$textDecoration:Lv72;

    iput-wide p14, p0, Lcom/adapty/ui/internal/ui/element/WheelColumnKt$WheelColumn$1;->$indicatorColor:J

    move-object/from16 p1, p16

    iput-object p1, p0, Lcom/adapty/ui/internal/ui/element/WheelColumnKt$WheelColumn$1;->$indicatorShape:LAS1;

    move-object/from16 p1, p17

    iput-object p1, p0, Lcom/adapty/ui/internal/ui/element/WheelColumnKt$WheelColumn$1;->$fontFamily:LIb0;

    move-wide/from16 p1, p18

    iput-wide p1, p0, Lcom/adapty/ui/internal/ui/element/WheelColumnKt$WheelColumn$1;->$fontSize:J

    move/from16 p1, p20

    iput p1, p0, Lcom/adapty/ui/internal/ui/element/WheelColumnKt$WheelColumn$1;->$$changed:I

    move/from16 p1, p21

    iput p1, p0, Lcom/adapty/ui/internal/ui/element/WheelColumnKt$WheelColumn$1;->$$changed1:I

    move/from16 p1, p22

    iput p1, p0, Lcom/adapty/ui/internal/ui/element/WheelColumnKt$WheelColumn$1;->$$default:I

    const/4 p1, 0x2

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LXB;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    move-result p2

    invoke-virtual {p0, p1, p2}, Lcom/adapty/ui/internal/ui/element/WheelColumnKt$WheelColumn$1;->invoke(LXB;I)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method

.method public final invoke(LXB;I)V
    .locals 26

    move-object/from16 v0, p0

    .line 2
    iget-object v1, v0, Lcom/adapty/ui/internal/ui/element/WheelColumnKt$WheelColumn$1;->$labels:Ljava/util/List;

    iget v2, v0, Lcom/adapty/ui/internal/ui/element/WheelColumnKt$WheelColumn$1;->$selectedIndex:I

    iget-object v3, v0, Lcom/adapty/ui/internal/ui/element/WheelColumnKt$WheelColumn$1;->$onSelectedIndexChange:Lkotlin/jvm/functions/Function1;

    iget-object v4, v0, Lcom/adapty/ui/internal/ui/element/WheelColumnKt$WheelColumn$1;->$modifier:Lh11;

    iget-boolean v5, v0, Lcom/adapty/ui/internal/ui/element/WheelColumnKt$WheelColumn$1;->$enabled:Z

    iget v6, v0, Lcom/adapty/ui/internal/ui/element/WheelColumnKt$WheelColumn$1;->$itemHeightDp:F

    iget v7, v0, Lcom/adapty/ui/internal/ui/element/WheelColumnKt$WheelColumn$1;->$visibleItems:I

    iget-wide v8, v0, Lcom/adapty/ui/internal/ui/element/WheelColumnKt$WheelColumn$1;->$textColor:J

    iget-wide v10, v0, Lcom/adapty/ui/internal/ui/element/WheelColumnKt$WheelColumn$1;->$selectedTextColor:J

    iget-object v12, v0, Lcom/adapty/ui/internal/ui/element/WheelColumnKt$WheelColumn$1;->$backgroundColor:Lzz;

    iget-object v13, v0, Lcom/adapty/ui/internal/ui/element/WheelColumnKt$WheelColumn$1;->$textDecoration:Lv72;

    iget-wide v14, v0, Lcom/adapty/ui/internal/ui/element/WheelColumnKt$WheelColumn$1;->$indicatorColor:J

    move-object/from16 v16, v1

    iget-object v1, v0, Lcom/adapty/ui/internal/ui/element/WheelColumnKt$WheelColumn$1;->$indicatorShape:LAS1;

    move-object/from16 v17, v1

    iget-object v1, v0, Lcom/adapty/ui/internal/ui/element/WheelColumnKt$WheelColumn$1;->$fontFamily:LIb0;

    move-object/from16 v19, v1

    move/from16 v18, v2

    iget-wide v1, v0, Lcom/adapty/ui/internal/ui/element/WheelColumnKt$WheelColumn$1;->$fontSize:J

    move-wide/from16 v20, v1

    iget v1, v0, Lcom/adapty/ui/internal/ui/element/WheelColumnKt$WheelColumn$1;->$$changed:I

    or-int/lit8 v1, v1, 0x1

    invoke-static {v1}, LCg2;->r0(I)I

    move-result v1

    iget v2, v0, Lcom/adapty/ui/internal/ui/element/WheelColumnKt$WheelColumn$1;->$$changed1:I

    invoke-static {v2}, LCg2;->r0(I)I

    move-result v22

    iget v2, v0, Lcom/adapty/ui/internal/ui/element/WheelColumnKt$WheelColumn$1;->$$default:I

    move/from16 v23, v2

    move/from16 v2, v18

    move-wide/from16 v24, v20

    move-object/from16 v20, p1

    move/from16 v21, v1

    move-object/from16 v1, v16

    move-object/from16 v16, v17

    move-object/from16 v17, v19

    move-wide/from16 v18, v24

    invoke-static/range {v1 .. v23}, Lcom/adapty/ui/internal/ui/element/WheelColumnKt;->WheelColumn-VED5Zb4(Ljava/util/List;ILkotlin/jvm/functions/Function1;Lh11;ZFIJJLzz;Lv72;JLAS1;LIb0;JLXB;III)V

    return-void
.end method
