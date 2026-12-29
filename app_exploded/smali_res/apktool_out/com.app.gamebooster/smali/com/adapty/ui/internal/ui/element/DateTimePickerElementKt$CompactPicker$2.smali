.class final Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$CompactPicker$2;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt;->CompactPicker-V-9fs2A(JZZLjava/lang/Long;Ljava/lang/Long;JLkotlin/jvm/functions/Function1;LXB;I)V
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
.method public constructor <init>(LV31;LPL;Lkotlin/jvm/functions/Function1;J)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LV31;",
            "LPL;",
            "Lkotlin/jvm/functions/Function1;",
            "J)V"
        }
    .end annotation

    iput-object p1, p0, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$CompactPicker$2;->$dateDialogOpen$delegate:LV31;

    iput-object p2, p0, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$CompactPicker$2;->$state:LPL;

    iput-object p3, p0, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$CompactPicker$2;->$onChange:Lkotlin/jvm/functions/Function1;

    iput-wide p4, p0, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$CompactPicker$2;->$currentMs:J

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

    invoke-virtual {p0, p1, p2}, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$CompactPicker$2;->invoke(LXB;I)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method

.method public final invoke(LXB;I)V
    .locals 11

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

    .line 3
    :cond_0
    invoke-virtual {p2}, LfC;->R()V

    return-void

    .line 4
    :cond_1
    :goto_0
    iget-object p2, p0, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$CompactPicker$2;->$dateDialogOpen$delegate:LV31;

    .line 5
    move-object v9, p1

    check-cast v9, LfC;

    invoke-virtual {v9, p2}, LfC;->f(Ljava/lang/Object;)Z

    move-result p1

    .line 6
    invoke-virtual {v9}, LfC;->L()Ljava/lang/Object;

    move-result-object v0

    if-nez p1, :cond_2

    .line 7
    sget-object p1, LWB;->a:LZ81;

    if-ne v0, p1, :cond_3

    .line 8
    :cond_2
    new-instance v0, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$CompactPicker$2$1$1;

    invoke-direct {v0, p2}, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$CompactPicker$2$1$1;-><init>(LV31;)V

    .line 9
    invoke-virtual {v9, v0}, LfC;->j0(Ljava/lang/Object;)V

    .line 10
    :cond_3
    check-cast v0, Lte0;

    .line 11
    new-instance v1, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$CompactPicker$2$2;

    iget-object v2, p0, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$CompactPicker$2;->$state:LPL;

    iget-object v3, p0, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$CompactPicker$2;->$onChange:Lkotlin/jvm/functions/Function1;

    iget-wide v4, p0, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$CompactPicker$2;->$currentMs:J

    iget-object v6, p0, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$CompactPicker$2;->$dateDialogOpen$delegate:LV31;

    invoke-direct/range {v1 .. v6}, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$CompactPicker$2$2;-><init>(LPL;Lkotlin/jvm/functions/Function1;JLV31;)V

    const p1, -0x3bd5083a

    invoke-static {v9, p1, v1}, LFB1;->S(LXB;ILEI0;)LwB;

    move-result-object v1

    .line 12
    new-instance p1, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$CompactPicker$2$3;

    iget-object p2, p0, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$CompactPicker$2;->$dateDialogOpen$delegate:LV31;

    invoke-direct {p1, p2}, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$CompactPicker$2$3;-><init>(LV31;)V

    const p2, 0xaeace04

    invoke-static {v9, p2, p1}, LFB1;->S(LXB;ILEI0;)LwB;

    move-result-object v3

    .line 13
    new-instance p1, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$CompactPicker$2$4;

    iget-object p2, p0, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$CompactPicker$2;->$state:LPL;

    invoke-direct {p1, p2}, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$CompactPicker$2$4;-><init>(LPL;)V

    const p2, -0x5864d7f1

    invoke-static {v9, p2, p1}, LFB1;->S(LXB;ILEI0;)LwB;

    move-result-object v8

    const v10, 0x6000c30

    const/4 v2, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    .line 14
    invoke-static/range {v0 .. v10}, LaL;->a(Lte0;LwB;Lh11;Lkotlin/jvm/functions/Function2;LAS1;FLTK;LCT;LwB;LXB;I)V

    return-void
.end method
