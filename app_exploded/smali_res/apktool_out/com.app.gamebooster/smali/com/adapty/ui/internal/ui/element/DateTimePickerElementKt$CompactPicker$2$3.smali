.class final Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$CompactPicker$2$3;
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
.field final synthetic $dateDialogOpen$delegate:LV31;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LV31;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(LV31;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LV31;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$CompactPicker$2$3;->$dateDialogOpen$delegate:LV31;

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

    invoke-virtual {p0, p1, p2}, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$CompactPicker$2$3;->invoke(LXB;I)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method

.method public final invoke(LXB;I)V
    .locals 10

    and-int/lit8 p2, p2, 0xb

    const/4 v0, 0x2

    if-ne p2, v0, :cond_1

    .line 2
    move-object p2, p1

    check-cast p2, LfC;

    invoke-virtual {p2}, LfC;->A()Z

    move-result v0

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {p2}, LfC;->R()V

    return-void

    :cond_1
    :goto_0
    iget-object p2, p0, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$CompactPicker$2$3;->$dateDialogOpen$delegate:LV31;

    .line 3
    move-object v7, p1

    check-cast v7, LfC;

    invoke-virtual {v7, p2}, LfC;->f(Ljava/lang/Object;)Z

    move-result p1

    .line 4
    invoke-virtual {v7}, LfC;->L()Ljava/lang/Object;

    move-result-object v0

    if-nez p1, :cond_2

    .line 5
    sget-object p1, LWB;->a:LZ81;

    if-ne v0, p1, :cond_3

    .line 6
    :cond_2
    new-instance v0, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$CompactPicker$2$3$1$1;

    invoke-direct {v0, p2}, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$CompactPicker$2$3$1$1;-><init>(LV31;)V

    .line 7
    invoke-virtual {v7, v0}, LfC;->j0(Ljava/lang/Object;)V

    .line 8
    :cond_3
    check-cast v0, Lte0;

    sget-object p1, Lcom/adapty/ui/internal/ui/element/ComposableSingletons$DateTimePickerElementKt;->INSTANCE:Lcom/adapty/ui/internal/ui/element/ComposableSingletons$DateTimePickerElementKt;

    invoke-virtual {p1}, Lcom/adapty/ui/internal/ui/element/ComposableSingletons$DateTimePickerElementKt;->getLambda-2$adapty_ui_release()LHe0;

    move-result-object v6

    const/high16 v8, 0x30000000

    const/16 v9, 0x1fe

    const/4 v1, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    .line 9
    invoke-static/range {v0 .. v9}, LU51;->f(Lte0;Lh11;ZLAS1;LKr;Lrk1;LHe0;LXB;II)V

    return-void
.end method
