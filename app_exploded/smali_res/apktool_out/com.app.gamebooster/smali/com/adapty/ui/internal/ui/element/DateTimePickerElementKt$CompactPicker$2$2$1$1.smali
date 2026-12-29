.class final Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$CompactPicker$2$2$1$1;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lte0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$CompactPicker$2$2;->invoke(LXB;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LEI0;",
        "Lte0;"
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

    iput-object p1, p0, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$CompactPicker$2$2$1$1;->$state:LPL;

    iput-object p2, p0, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$CompactPicker$2$2$1$1;->$onChange:Lkotlin/jvm/functions/Function1;

    iput-wide p3, p0, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$CompactPicker$2$2$1$1;->$currentMs:J

    iput-object p5, p0, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$CompactPicker$2$2$1$1;->$dateDialogOpen$delegate:LV31;

    const/4 p1, 0x0

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$CompactPicker$2$2$1$1;->invoke()V

    sget-object v0, LTi2;->a:LTi2;

    return-object v0
.end method

.method public final invoke()V
    .locals 6

    .line 2
    iget-object v0, p0, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$CompactPicker$2$2$1$1;->$state:LPL;

    check-cast v0, LQL;

    invoke-virtual {v0}, LQL;->b()Ljava/lang/Long;

    move-result-object v0

    if-eqz v0, :cond_0

    iget-object v1, p0, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$CompactPicker$2$2$1$1;->$onChange:Lkotlin/jvm/functions/Function1;

    iget-wide v2, p0, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$CompactPicker$2$2$1$1;->$currentMs:J

    invoke-virtual {v0}, Ljava/lang/Number;->longValue()J

    move-result-wide v4

    invoke-static {v4, v5, v2, v3}, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt;->access$combineDateAndTime(JJ)J

    move-result-wide v2

    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    invoke-interface {v1, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 3
    :cond_0
    iget-object v0, p0, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$CompactPicker$2$2$1$1;->$dateDialogOpen$delegate:LV31;

    const/4 v1, 0x0

    invoke-static {v0, v1}, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt;->access$CompactPicker_V_9fs2A$lambda$27(LV31;Z)V

    return-void
.end method
