.class final Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$CompactPicker$3$2$1$1$1$2;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lte0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$CompactPicker$3$2;->invoke(LXB;I)V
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
.method public constructor <init>(Lkotlin/jvm/functions/Function1;JLxb2;LV31;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function1;",
            "J",
            "Lxb2;",
            "LV31;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$CompactPicker$3$2$1$1$1$2;->$onChange:Lkotlin/jvm/functions/Function1;

    iput-wide p2, p0, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$CompactPicker$3$2$1$1$1$2;->$currentMs:J

    iput-object p4, p0, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$CompactPicker$3$2$1$1$1$2;->$state:Lxb2;

    iput-object p5, p0, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$CompactPicker$3$2$1$1$1$2;->$timeDialogOpen$delegate:LV31;

    const/4 p1, 0x0

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$CompactPicker$3$2$1$1$1$2;->invoke()V

    sget-object v0, LTi2;->a:LTi2;

    return-object v0
.end method

.method public final invoke()V
    .locals 5

    .line 2
    iget-object v0, p0, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$CompactPicker$3$2$1$1$1$2;->$onChange:Lkotlin/jvm/functions/Function1;

    iget-wide v1, p0, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$CompactPicker$3$2$1$1$1$2;->$currentMs:J

    iget-object v3, p0, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$CompactPicker$3$2$1$1$1$2;->$state:Lxb2;

    invoke-interface {v3}, Lxb2;->h()I

    move-result v3

    iget-object v4, p0, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$CompactPicker$3$2$1$1$1$2;->$state:Lxb2;

    invoke-interface {v4}, Lxb2;->f()I

    move-result v4

    invoke-static {v1, v2, v3, v4}, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt;->access$replaceTime(JII)J

    move-result-wide v1

    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v1

    invoke-interface {v0, v1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 3
    iget-object v0, p0, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt$CompactPicker$3$2$1$1$1$2;->$timeDialogOpen$delegate:LV31;

    const/4 v1, 0x0

    invoke-static {v0, v1}, Lcom/adapty/ui/internal/ui/element/DateTimePickerElementKt;->access$CompactPicker_V_9fs2A$lambda$30(LV31;Z)V

    return-void
.end method
