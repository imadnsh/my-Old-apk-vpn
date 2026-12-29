.class final Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$CompactPicker$3;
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

.field final synthetic $onChange:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1;"
        }
    .end annotation
.end field

.field final synthetic $state:Lxb2;

.field final synthetic $timeDialogOpen$delegate:LV31;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LV31;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(LV31;Lxb2;Lkotlin/jvm/functions/Function1;J)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LV31;",
            "Lxb2;",
            "Lkotlin/jvm/functions/Function1;",
            "J)V"
        }
    .end annotation

    iput-object p1, p0, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$CompactPicker$3;->$timeDialogOpen$delegate:LV31;

    iput-object p2, p0, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$CompactPicker$3;->$state:Lxb2;

    iput-object p3, p0, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$CompactPicker$3;->$onChange:Lkotlin/jvm/functions/Function1;

    iput-wide p4, p0, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$CompactPicker$3;->$currentMs:J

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

    invoke-virtual {p0, p1, p2}, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$CompactPicker$3;->invoke(LXB;I)V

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

    .line 3
    :cond_0
    invoke-virtual {p2}, LfC;->R()V

    return-void

    .line 4
    :cond_1
    :goto_0
    iget-object p2, p0, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$CompactPicker$3;->$timeDialogOpen$delegate:LV31;

    .line 5
    move-object v3, p1

    check-cast v3, LfC;

    invoke-virtual {v3, p2}, LfC;->f(Ljava/lang/Object;)Z

    move-result p1

    .line 6
    invoke-virtual {v3}, LfC;->L()Ljava/lang/Object;

    move-result-object v0

    if-nez p1, :cond_2

    .line 7
    sget-object p1, LWB;->a:LZ81;

    if-ne v0, p1, :cond_3

    .line 8
    :cond_2
    new-instance v0, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$CompactPicker$3$1$1;

    invoke-direct {v0, p2}, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$CompactPicker$3$1$1;-><init>(LV31;)V

    .line 9
    invoke-virtual {v3, v0}, LfC;->j0(Ljava/lang/Object;)V

    .line 10
    :cond_3
    check-cast v0, Lte0;

    .line 11
    new-instance v4, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$CompactPicker$3$2;

    iget-object v5, p0, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$CompactPicker$3;->$state:Lxb2;

    iget-object v6, p0, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$CompactPicker$3;->$timeDialogOpen$delegate:LV31;

    iget-object v7, p0, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$CompactPicker$3;->$onChange:Lkotlin/jvm/functions/Function1;

    iget-wide v8, p0, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$CompactPicker$3;->$currentMs:J

    invoke-direct/range {v4 .. v9}, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$CompactPicker$3$2;-><init>(Lxb2;LV31;Lkotlin/jvm/functions/Function1;J)V

    const p1, 0x657d4098

    invoke-static {v3, p1, v4}, LFB1;->S(LXB;ILEI0;)LwB;

    move-result-object v2

    const/16 v4, 0x180

    const/4 v5, 0x2

    const/4 v1, 0x0

    invoke-static/range {v0 .. v5}, LU51;->b(Lte0;LCT;LwB;LXB;II)V

    return-void
.end method
