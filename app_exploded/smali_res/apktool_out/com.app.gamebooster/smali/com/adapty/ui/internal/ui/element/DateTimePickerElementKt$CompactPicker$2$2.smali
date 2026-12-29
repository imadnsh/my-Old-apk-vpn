.class final Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$CompactPicker$2$2;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$CompactPicker$2;->invoke(LXB;I)V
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
.field final synthetic $currentMs:J

.field final synthetic $dateDialogOpen$delegate:LV31;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LV31;"
        }
    .end annotation
.end field

.field final synthetic $onChange:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1;"
        }
    .end annotation
.end field

.field final synthetic $state:LPL;


# direct methods
.method public constructor <init>(LPL;Lkotlin/jvm/functions/Function1;JLV31;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LPL;",
            "Lkotlin/jvm/functions/Function1;",
            "J",
            "LV31;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$CompactPicker$2$2;->$state:LPL;

    iput-object p2, p0, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$CompactPicker$2$2;->$onChange:Lkotlin/jvm/functions/Function1;

    iput-wide p3, p0, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$CompactPicker$2$2;->$currentMs:J

    iput-object p5, p0, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$CompactPicker$2$2;->$dateDialogOpen$delegate:LV31;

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

    invoke-virtual {p0, p1, p2}, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$CompactPicker$2$2;->invoke(LXB;I)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method

.method public final invoke(LXB;I)V
    .locals 20

    move-object/from16 v0, p0

    and-int/lit8 v1, p2, 0xb

    const/4 v2, 0x2

    if-ne v1, v2, :cond_1

    .line 2
    move-object/from16 v1, p1

    check-cast v1, LfC;

    invoke-virtual {v1}, LfC;->A()Z

    move-result v2

    if-nez v2, :cond_0

    goto :goto_0

    .line 3
    :cond_0
    invoke-virtual {v1}, LfC;->R()V

    return-void

    .line 4
    :cond_1
    :goto_0
    iget-object v1, v0, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$CompactPicker$2$2;->$state:LPL;

    iget-object v2, v0, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$CompactPicker$2$2;->$onChange:Lkotlin/jvm/functions/Function1;

    iget-wide v3, v0, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$CompactPicker$2$2;->$currentMs:J

    invoke-static {v3, v4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v3

    iget-object v9, v0, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$CompactPicker$2$2;->$dateDialogOpen$delegate:LV31;

    filled-new-array {v1, v2, v3, v9}, [Ljava/lang/Object;

    move-result-object v1

    iget-object v5, v0, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$CompactPicker$2$2;->$state:LPL;

    iget-object v6, v0, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$CompactPicker$2$2;->$onChange:Lkotlin/jvm/functions/Function1;

    iget-wide v7, v0, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$CompactPicker$2$2;->$currentMs:J

    const/4 v2, 0x0

    move v3, v2

    :goto_1
    const/4 v4, 0x4

    if-ge v2, v4, :cond_2

    .line 5
    aget-object v4, v1, v2

    move-object/from16 v10, p1

    check-cast v10, LfC;

    invoke-virtual {v10, v4}, LfC;->f(Ljava/lang/Object;)Z

    move-result v4

    or-int/2addr v3, v4

    add-int/lit8 v2, v2, 0x1

    goto :goto_1

    .line 6
    :cond_2
    move-object/from16 v1, p1

    check-cast v1, LfC;

    invoke-virtual {v1}, LfC;->L()Ljava/lang/Object;

    move-result-object v2

    if-nez v3, :cond_3

    .line 7
    sget-object v3, LWB;->a:LZ81;

    if-ne v2, v3, :cond_4

    .line 8
    :cond_3
    new-instance v4, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$CompactPicker$2$2$1$1;

    invoke-direct/range {v4 .. v9}, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$CompactPicker$2$2$1$1;-><init>(LPL;Lkotlin/jvm/functions/Function1;JLV31;)V

    .line 9
    invoke-virtual {v1, v4}, LfC;->j0(Ljava/lang/Object;)V

    move-object v2, v4

    .line 10
    :cond_4
    move-object v10, v2

    check-cast v10, Lte0;

    sget-object v2, Lcom/adapty/ui/internal/ui/element/ComposableSingletons$DateTimePickerElementKt;->INSTANCE:Lcom/adapty/ui/internal/ui/element/ComposableSingletons$DateTimePickerElementKt;

    invoke-virtual {v2}, Lcom/adapty/ui/internal/ui/element/ComposableSingletons$DateTimePickerElementKt;->getLambda-1$adapty_ui_release()LHe0;

    move-result-object v16

    const/high16 v18, 0x30000000

    const/16 v19, 0x1fe

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x0

    move-object/from16 v17, v1

    .line 11
    invoke-static/range {v10 .. v19}, LU51;->f(Lte0;Lh11;ZLAS1;LKr;Lrk1;LHe0;LXB;II)V

    return-void
.end method
